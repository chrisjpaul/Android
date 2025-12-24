package com.nexter.application.posts

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.nexter.application.Activities.DashboardActivity
import com.nexter.application.R
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.posts.models.PostsModel
import com.nexter.application.posts.viewmodels.PostsViewModel
import kotlinx.android.synthetic.main.fragment_posts_list.*
import kotlinx.android.synthetic.main.fragment_posts_list.swipeRefreshLayout

class PostsListFragment(var postsActivity: DashboardActivity) : Fragment() {

    private lateinit var postViewModel: PostsViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_posts_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews()

        setClicks()
    }

    private fun setClicks() {
        swipeRefreshLayout.setOnRefreshListener {

            swipeRefreshLayout.isRefreshing = false

            initViews()
        }
    }

    private fun initViews() {
        postViewModel = ViewModelProvider(this)[PostsViewModel::class.java]

        postViewModel.postsList()
        postViewModel.postResponse.observe(postsActivity) {
            when (it) {
                is BaseResponse.Loading -> {
                    postsActivity.showProgress()
                }

                is BaseResponse.Success -> {
                    postsActivity.dismissProgress()
                    successResponse(it.data)
                }

                is BaseResponse.Error -> {
                }
                else -> {
                    postsActivity.dismissProgress()
                }
            }
        }
    }

    private fun successResponse(model: PostsModel?) {
        if (model!!.data!!.isNotEmpty())
        {
            recyclerPostList.adapter = PostListAdapter(postsActivity,model!!.data)

        }

    }
}