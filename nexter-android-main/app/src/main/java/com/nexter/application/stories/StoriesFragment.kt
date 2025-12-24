package com.nexter.application.stories

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.nexter.application.R
import com.nexter.application.loginmodule.repository.BaseResponse
import kotlinx.android.synthetic.main.fragment_stories2.*

class StoriesFragment(var storiesActivity: StoriesActivity) : Fragment() {

    private lateinit var allStoryViewModel: AllStoriesListViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_stories2, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews()

    }

    private fun initViews() {
        allStoryViewModel = ViewModelProvider(this)[AllStoriesListViewModel::class.java]

        allStoryViewModel.storiesList()
        allStoryViewModel.campaignResponse.observe(storiesActivity) {
            when (it) {
                is BaseResponse.Loading -> {
                    storiesActivity.showProgress()
                }

                is BaseResponse.Success -> {
                    storiesActivity.dismissProgress()

                    recyclerStoryList.adapter=StoriesListAdapter(storiesActivity,it.data!!.data)

                }

                is BaseResponse.Error -> {
                }
                else -> {
                    storiesActivity.dismissProgress()
                }
            }
        }
    }


}
