package com.nexter.application.posts

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.nexter.application.R
import com.nexter.application.common.Constant
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.posts.models.CommentsListModel
import com.nexter.application.posts.models.NewPostsModel
import com.nexter.application.posts.models.PostsModel
import com.nexter.application.posts.viewmodels.CommentViewModel
import com.nexter.application.posts.viewmodels.CommentsListViewModel
import com.nexter.application.retrofit.UserNetwork
import kotlinx.android.synthetic.main.fragment_post_detail.*


class PostDetailFragment(var postsActivity: PostsActivity, var postsModel: PostsModel.Datum) :
    Fragment() {
    private lateinit var commentViewModel: CommentViewModel
    private lateinit var postDetailViewModel: CommentsListViewModel
    lateinit var commentsListAdapter: CommentsListAdapter
    var user_id = ""
    var reply_id = ""
    var commentable_id = ""
    var reply_name = ""
    var type = "normal"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_post_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)



        initViews()

        getPostDetail(postsModel.id.toString())

        setClicks()
    }

    private fun getPostDetail(id: String) {
        postDetailViewModel.postDetail(id)
        postDetailViewModel.postDetailResponse.observe(postsActivity) {
            when (it) {
                is BaseResponse.Loading -> {
                    postsActivity.showProgress()
                }

                is BaseResponse.Success -> {
                    postsActivity.dismissProgress()
                    postsuccessResponse(it.data)
                }

                is BaseResponse.Error -> {
                    postsActivity.dismissProgress()
                }
                else -> {
                    postsActivity.dismissProgress()
                }
            }
        }
    }

    private fun postsuccessResponse(data: CommentsListModel?) {

        txtComments.text = data!!.data!!.size.toString() + " Comments"
        commentsListAdapter = CommentsListAdapter(postsActivity, data.data, this@PostDetailFragment)
        commentsRecylerview.adapter = commentsListAdapter

        user_id = data.data!!.get(0).userId.toString()

    }

    fun setReplyData(userName: String, id: String?, comment_id: Int?) {

        type = "reply"
        reply_id = id.toString()
        reply_name = userName
        commentable_id = comment_id.toString()
        val imm: InputMethodManager? = postsActivity.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager?
        imm!!.toggleSoftInput(InputMethodManager.SHOW_FORCED, 0)

        edtComment.hint = "Replying to $userName..."


    }

    private fun initViews() {
        commentViewModel = ViewModelProvider(this)[CommentViewModel::class.java]
        postDetailViewModel = ViewModelProvider(this)[CommentsListViewModel::class.java]

        if (postsModel.postImages!!.isNotEmpty()) {
            Glide.with(postsActivity).load(Constant.BASEURL + postsModel.postImages!![0].itemName)

                .centerCrop()
                .error(R.drawable.img_camp_dummy)

                .into(imgPostDeatil)

        }


        txtPostDetailHeading.text = postsModel.title
        txtPostDeatilDesc.text = postsModel.description


    }

    private fun setClicks() {
        imgSend.setOnClickListener {

            if (Validation()) {

                if (type.equals("reply")){
                    commentViewModel.commentSend(edtComment.text.toString(), reply_id, UserNetwork.sharePref.getString(Constant.USERNAME, "").toString(), commentable_id)

                    Log.e("send_comment", "reply: " + edtComment.text.toString() + ", id: " + reply_id + ", user: " + reply_name+ ", name - " +UserNetwork.sharePref.getString(Constant.USERNAME, "").toString())
                }else{
                    commentViewModel.commentSend(edtComment.text.toString(), postsModel.id.toString(), UserNetwork.sharePref.getString(Constant.USERNAME, "").toString(), "")
                    Log.e("send_comment", "setClicks: " + edtComment.text.toString() + "id: " + postsModel.id.toString() + "user: " + postsModel.user.toString() + "user_id: " + user_id  +",+"+UserNetwork.sharePref.getString(Constant.USERNAME, "").toString())

                }


                commentViewModel.commentResponse.observe(postsActivity) {
                    when (it) {
                        is BaseResponse.Loading -> {
                            postsActivity.showProgress()
                        }

                        is BaseResponse.Success -> {
                            postsActivity.dismissProgress()
                            successResponse(it.data)
                        }

                        is BaseResponse.Error -> {
                            postsActivity.dismissProgress()
                        }
                        else -> {
                            postsActivity.dismissProgress()
                        }
                    }
                }
            }
        }
    }

    private fun successResponse(data: NewPostsModel?) {

//        postsActivity.ToastMsg("Comment Added")

        commentsListAdapter.notifyDataSetChanged()
        edtComment.text.clear()
        edtComment.hint = "Write your Comment here"
        type = "normal"
        getPostDetail(postsModel.id.toString())


    }


    private fun Validation(): Boolean {

        if (edtComment.text.toString().equals("")) {
            postsActivity.ToastMsg("Enter comment")
            return false
        }


        return true
    }

}