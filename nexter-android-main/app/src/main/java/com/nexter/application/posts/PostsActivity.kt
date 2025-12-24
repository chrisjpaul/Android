package com.nexter.application.posts

import android.os.Bundle
import com.nexter.application.Activities.BaseActivity
import com.nexter.application.R
import com.nexter.application.posts.models.PostsModel
import kotlinx.android.synthetic.main.activity_posts.*

class PostsActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_posts)

        firstView()
        setClicks()

    }

    private fun setClicks() {
        imgback.setOnClickListener {

            finish()
        }
    }

    private fun firstView() {

        if (intent.getStringExtra("extra").equals("from_post_list")) {

            var model = intent.getSerializableExtra("model")

            replaceFragment(PostDetailFragment(this, intent.getSerializableExtra("model") as PostsModel.Datum),
                R.id.framePostList, false, true, null)

        } else {
//            replaceFragment(PostsListFragment(this), R.id.framePostList, false, true, null)

        }


    }
}