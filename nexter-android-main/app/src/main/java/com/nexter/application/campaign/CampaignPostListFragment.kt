package com.nexter.application.campaign

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.nexter.application.Activities.DashboardActivity
import com.nexter.application.R
import com.nexter.application.campaign.models.CampaignListModel
import com.nexter.application.campaign.viewmodel.CampaignListViewModel
import com.nexter.application.campaign.viewmodel.SearchCampaignViewModel
import com.nexter.application.common.Constant
import com.nexter.application.loginmodule.repository.BaseResponse
import kotlinx.android.synthetic.main.fragment_campaign_post_list.edtSearch
import kotlinx.android.synthetic.main.fragment_campaign_post_list.floatAddCampaign
import kotlinx.android.synthetic.main.fragment_campaign_post_list.imgSearch
import kotlinx.android.synthetic.main.fragment_campaign_post_list.recyclerCampaignList
import kotlinx.android.synthetic.main.fragment_campaign_post_list.recyclerSearchCampaignList
import kotlinx.android.synthetic.main.fragment_campaign_post_list.swipeRefreshLayout
import kotlinx.android.synthetic.main.fragment_campaign_post_list.txtNoCamp


class CampaignPostListFragment(var dashBoardActivity: DashboardActivity) : Fragment() {
    private lateinit var campaignListViewModel: CampaignListViewModel
    private lateinit var campaignSearchViewModel: SearchCampaignViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_campaign_post_list, container, false)
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)



        initViews()

        setClicks()

    }

    private fun initViews() {


        edtSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {

                Log.e("Rssb text 1", s.toString())
                try {
                    if (s.toString() == "") {
                        campaignListViewModel.campaignList()
                        campaignListViewModel.campaignResponse.observe(dashBoardActivity) {
                            when (it) {
                                is BaseResponse.Loading -> {
                                    dashBoardActivity.showProgress()
                                }

                                is BaseResponse.Success -> {
                                    dashBoardActivity.dismissProgress()
                                    successResponse(it.data)
                                }

                                is BaseResponse.Error -> {
                                }

                                else -> {
                                    dashBoardActivity.dismissProgress()
                                }
                            }
                        }
                    }

                } catch (nfe: NumberFormatException) {
                    nfe.printStackTrace()
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                Log.e("Rssb text 2", s.toString())

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

                Log.e("Rssb text 3", s.toString())


            }
        })

        campaignListViewModel = ViewModelProvider(this)[CampaignListViewModel::class.java]
        campaignSearchViewModel = ViewModelProvider(this)[SearchCampaignViewModel::class.java]

        campaignListViewModel.campaignList()
        campaignListViewModel.campaignResponse.observe(dashBoardActivity) {
            when (it) {
                is BaseResponse.Loading -> {
                    dashBoardActivity.showProgress()
                }

                is BaseResponse.Success -> {
                    dashBoardActivity.dismissProgress()
                    successResponse(it.data)
                }

                is BaseResponse.Error -> {
                }

                else -> {
                    dashBoardActivity.dismissProgress()
                }
            }
        }
    }

    private fun successResponse(model: CampaignListModel?) {

        if (model!!.communities!!.isNotEmpty()) {
            recyclerCampaignList.visibility = View.VISIBLE
            recyclerSearchCampaignList.visibility = View.GONE
            txtNoCamp.visibility = View.GONE

            recyclerCampaignList.adapter =
                CampaignListAdapter(dashBoardActivity, model.communities!!)

        } else {

            txtNoCamp.visibility = View.VISIBLE
            recyclerCampaignList.visibility = View.GONE
            recyclerSearchCampaignList.visibility = View.GONE
        }


    }

    private fun setClicks() {

        imgSearch.setOnClickListener {


            if (edtSearch.text.toString() == "") {

                dashBoardActivity.ToastMsg("Enter keyword to search")
            } else {

                campaignSearchViewModel.campaignSearchList(edtSearch.text.toString())
                campaignSearchViewModel.campaignResponse.observe(dashBoardActivity) {
                    when (it) {
                        is BaseResponse.Loading -> {
                            dashBoardActivity.showProgress()
                        }

                        is BaseResponse.Success -> {
                            dashBoardActivity.dismissProgress()

                            if (it.data!!.searchCampaign!!.isNotEmpty()) {
                                recyclerCampaignList.visibility = View.GONE
                                recyclerSearchCampaignList.visibility = View.VISIBLE
                                txtNoCamp.visibility = View.GONE


                                recyclerSearchCampaignList.adapter = SearchCampaignListAdapter(
                                    dashBoardActivity, it.data.searchCampaign!!
                                )
                            } else {

                                txtNoCamp.visibility = View.VISIBLE
                                recyclerCampaignList.visibility = View.GONE
                                recyclerSearchCampaignList.visibility = View.GONE
                            }


                        }

                        is BaseResponse.Error -> {
                        }

                        else -> {
                            dashBoardActivity.dismissProgress()
                        }
                    }
                }

            }
        }
        swipeRefreshLayout.setOnRefreshListener {

            swipeRefreshLayout.isRefreshing = false

            initViews()

        }


        if (dashBoardActivity.sharePref.getString(Constant.USERTYPE, "").equals("Guest")) {
            floatAddCampaign.visibility = View.GONE
        } else {
            if (dashBoardActivity.sharePref.getString(Constant.User_Stripe_Id, "").equals("")) {
                floatAddCampaign.visibility = View.GONE
            } else {

                floatAddCampaign.visibility = View.VISIBLE

            }

            floatAddCampaign.setOnClickListener {

                if (dashBoardActivity.sharePref.getString(Constant.USERTYPE, "").equals("Guest")) {
                    dashBoardActivity.commonAlertDialog("If you want to add a campaign, you need to register / login in our application")
                } else {
                    if (dashBoardActivity.sharePref.getString(Constant.User_Stripe_Id, "")
                            .equals("")
                    ) {
                        dashBoardActivity.stripeIdAlert("If you want to add a campaign, you need to add your stripe ID")


                    } else {
                        dashBoardActivity.passIntentToNextActivity(
                            dashBoardActivity, AddCampActivity::class.java, ""
                        )
                    }

//            dashBoardActivity.passIntentToNextActivity(dashBoardActivity, CampaignMainActivity::class.java, "")

                }

            }
        }
    }

            override fun onResume() {
                super.onResume()
                setClicks()
            }


        }
