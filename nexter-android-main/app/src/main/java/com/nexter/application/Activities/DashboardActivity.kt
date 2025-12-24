package com.nexter.application.Activities

import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.gson.JsonElement

import com.nexter.application.R
import com.nexter.application.campaign.CampaignPostListFragment
import com.nexter.application.common.Constant
import com.nexter.application.fragments.ComunnityFragment
import com.nexter.application.profile.fragment.ProfileFragment
import com.nexter.application.posts.PostsListFragment
import com.nexter.application.retrofit.UserNetwork
import kotlinx.android.synthetic.main.activity_dashboard.*
import retrofit2.Call


class DashboardActivity : BaseActivity() {

    var bookingStatus: Call<JsonElement>? = null

    companion object {

        var appointmentId = ""
        var doctorId = ""
    }

    var doubleBackToExitPressedOnce = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)
        firstView()
        handleBottomNavClick()

        Log.e("token", "onCreate: "+ UserNetwork.sharePref.getString(Constant.TOKEN, "").toString())
        clicks()


    }

    private fun clicks() {
        imgLogout.setOnClickListener {
            commonAlertDialog("Do you want to logout?", "Alert", "logout")

        }

//        imgLogout.setOnClickListener {
//            Toast.makeText(this, "clicked", Toast.LENGTH_SHORT).show()
//            commonAlertDialog("Do you want to logout?", "Alert", "logout")
//
//        }
    }


    private fun setAppointmentData() {

    }

    private fun handleBottomNavClick() {
        bottom_navigation.setOnNavigationItemSelectedListener {
                when (it.itemId) {
                    R.id.community_nav -> {
                        txtTitle.setText("Community")
                        replaceFragment(ComunnityFragment(this), R.id.frameDashBoard, false, true, null)

                      true
                    }

                    R.id.donate_nav -> {
                        txtTitle.setText("All Campaign")
                        replaceFragment(
                            CampaignPostListFragment(this),
                            R.id.frameDashBoard,
                            false,
                            true,
                            null
                        )
                        true
                    }


                    R.id.posts_nav -> {
                        txtTitle.setText("Posts")
                        replaceFragment(
                            PostsListFragment(this),
                            R.id.frameDashBoard,
                            false,
                            true,
                            null
                        )
                        true
                    }

                    R.id.profile_nav -> {
                        txtTitle.setText("")

                        replaceFragment(ProfileFragment(this), R.id.frameDashBoard, false, true, null)
                        true
                    }


                    else -> false
                }
                true
            }


/*
        bubbleTabBar.addBubbleListener { id ->

            when (id) {
                R.id.community_nav -> {

                    replaceFragment(
                        ComunnityFragment(this),
                        R.id.frameDashBoard,
                        false,
                        true,
                        null
                    )

                    true
                }

                R.id.donate_nav -> {
                    replaceFragment(
                        CampaignPostListFragment(this),
                        R.id.frameDashBoard,
                        false,
                        true,
                        null
                    )
                    true
                }


                R.id.posts_nav -> {
                    replaceFragment(
                        PostsListFragment(this),
                        R.id.frameDashBoard,
                        false,
                        true,
                        null
                    )
                    true
                }

                R.id.profile_nav -> {
                    replaceFragment(
                        ProfileFragment(this),
                        R.id.frameDashBoard,
                        false,
                        true,
                        null
                    )
                    true
                }


                else -> false
            }

        }
*/

        }


    private fun firstView() {

        replaceFragment(
            ComunnityFragment(this),
            R.id.frameDashBoard,
            false,
            true,
            null
        )

    }

    fun goBackFragment() {
        fragmentManager.popBackStack()
        // bubbleTabBar.setSelected(0)
    }

    fun hideBottomNav() {
        //  bubbleTabBar.visibility = View.INVISIBLE
    }

    /*fun showBottomNav() {
        bubbleTabBar.visibility = View.VISIBLE
    }*/

    override fun onBackPressed() {
        //  showBottomNav()

        val fragment = supportFragmentManager.findFragmentById(R.id.frameDashBoard)
        if (fragment is ComunnityFragment) {


            if (doubleBackToExitPressedOnce) {
                super.onBackPressed()
                return
            } else {
                this.doubleBackToExitPressedOnce = true
                ToastMsg("Please click BACK again to exit")

                Handler().postDelayed(Runnable { doubleBackToExitPressedOnce = false }, 2000)
            }
        } else {
            bottom_navigation.selectedItemId = R.id.community_nav;
            replaceFragment(ComunnityFragment(this), R.id.frameDashBoard, false, true, null)
        }

    }


    fun statusDialog(alertMsg: String) {

        val builder1 =
            AlertDialog.Builder(this)
        builder1.setMessage(alertMsg)
        builder1.setCancelable(false)

        builder1.setPositiveButton(
            "Yes"
        ) { dialog, id ->

//            this.finish()
            setAppointmentData()
            dialog.dismiss()


        }

        builder1.setNegativeButton(
            "No"
        ) { dialog, id ->

            dialog.dismiss()
//            this.finish()


        }


        val alert11 = builder1.create()
        alert11.show()

    }


}