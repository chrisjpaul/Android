package com.nexter.application.posts

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nexter.application.R
import com.nexter.application.posts.models.CommentsListModel
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit



class CommentsListAdapter(
    var context: PostsActivity,
    var list: List<CommentsListModel.Datum>?,
    var postDetailFragment: PostDetailFragment
) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {


        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.comments_list_adapter, parent, false)
        return FirstViews(
            view
        )
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {

//        holder.itemView.setOnClickListener {
//
//            context.passIntentToNextActivity(context, PostsActivity::class.java, "from_post_list")
//
//
//        }



        val view = holder as FirstViews

        view.txtComment.text = list!![position].comment
        view.txtReply.text = "Reply " + list!![position].replies!!.size.toString()
        view.txtTimeAgo.text = covertTimeToText(list!![position].createdAt)
        view.txtPostedBy.text ="Posted By:\n"+ list!![position].name


        if (list!![position].replies!!.isNotEmpty())
        {

            view.reyclerviewReply.adapter=RepliesListAdapter(context, list!![position].replies)
        }

        view.txtReply.setOnClickListener {

            postDetailFragment.setReplyData(list!![position].name!!,list!![position].postId,list!![position].id,)
        }
    }

    override fun getItemCount(): Int {
        return list!!.size
    }


    fun covertTimeToText(dataDate: String?): String? {
        var convTime: String? = null
        val prefix = ""
        val suffix = "Ago"
        try {
//            2023-02-05T16:50:59.000000Z

            val dateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss")
            val pasTime = dateFormat.parse(dataDate)
            val nowTime = Date()
            val dateDiff = nowTime.time - pasTime.time
            val second = TimeUnit.MILLISECONDS.toSeconds(dateDiff)
            val minute = TimeUnit.MILLISECONDS.toMinutes(dateDiff)
            val hour = TimeUnit.MILLISECONDS.toHours(dateDiff)
            val day = TimeUnit.MILLISECONDS.toDays(dateDiff)
            if (second < 60) {
                convTime = "$second Seconds $suffix"
            } else if (minute < 60) {
                convTime = "$minute Minutes $suffix"
            } else if (hour < 24) {
                convTime = "$hour Hours $suffix"
            } else if (day >= 7) {
                convTime = if (day > 360) {
                    (day / 360).toString() + " Years " + suffix
                } else if (day > 30) {
                    (day / 30).toString() + " Months " + suffix
                } else {
                    (day / 7).toString() + " Week " + suffix
                }
            } else if (day < 7) {
                convTime = "$day Days $suffix"
            }
            Log.e("Conv", convTime!!)
        } catch (e: ParseException) {
            e.printStackTrace()
            Log.e("ConvTimeE", e.message!!)
        }
        return convTime
    }


}

class FirstViews(view: View?) : RecyclerView.ViewHolder(view!!) {
    var txtReply: TextView = view!!.findViewById(R.id.txtReply)
    var txtComment: TextView = view!!.findViewById(R.id.txtComment)
    var txtPostedBy: TextView = view!!.findViewById(R.id.txtPostedBy)
    var txtTimeAgo: TextView = view!!.findViewById(R.id.txtTimeAgo)
    var reyclerviewReply: RecyclerView = view!!.findViewById(R.id.reyclerviewReply)


}
