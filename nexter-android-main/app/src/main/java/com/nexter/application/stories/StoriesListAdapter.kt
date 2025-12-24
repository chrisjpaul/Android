package com.nexter.application.stories

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nexter.application.R
import com.nexter.application.campaign.MyView
import com.nexter.application.common.Constant
import com.nexter.application.posts.PostsActivity
import com.nexter.application.posts.PostsListFragment
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit


class StoriesListAdapter(var context: StoriesActivity, var data: List<AllStoryModel.Datum>?) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {


        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.stories_list_adapter, parent, false)
        return FirstView(
            view
        )
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {

        val viewHold = holder as FirstView

        holder.itemView.setOnClickListener {
//            context.startActivity(Intent(context, PostsActivity::class.java).putExtra("from_post_list",data.toString()))
//            context.passIntentToNextActivity(context, PostsActivity::class.java, "from_post_list")

        }
        viewHold.txtTime.text = covertTimeToText(data!![position].createdAt)
        viewHold.txtName.text = data!![position].user!!.name
        viewHold.txtStory.text = data!![position].message

        Glide.with(context!!).load(Constant.BASEURL+data!![position].user!!.image)
            .error(R.drawable.dummy_user)
            .into(viewHold.imgUser)

    }

    override fun getItemCount(): Int {
        return data!!.size
    }


}

fun covertTimeToText(dataDate: String?): String? {
    var convTime: String? = null
    val prefix = ""
    val suffix = "Ago"
    try {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSSSS'Z'")
        val pasTime = dateFormat.parse(dataDate)
        val nowTime = Date()
        val dateDiff = nowTime.time - pasTime.time
        val second = TimeUnit.MILLISECONDS.toSeconds(dateDiff)
        val minute = TimeUnit.MILLISECONDS.toMinutes(dateDiff)
        val hour = TimeUnit.MILLISECONDS.toHours(dateDiff)
        val day = TimeUnit.MILLISECONDS.toDays(dateDiff)
        if (hour < 24) {
//                convTime = hour + " Hours "+suffix;
            convTime = "Today"
        } else if (hour < 48) {
            convTime = "Yesterday"
        } else {
            val dateFormat1 = SimpleDateFormat("yyyy-MM-dd")
            var date: Date? =
                null //You will get date object relative to server/client timezone wherever it is parsed
            date = try {
                dateFormat1.parse(dataDate)
            } catch (e: ParseException) {
                throw RuntimeException(e)
            }
            val formatter1: DateFormat =
                SimpleDateFormat("MMMM dd,yyyy") //If you need time just put specific format for time like 'HH:mm:ss'
            val dateStr = formatter1.format(date)
            convTime = dateStr
            /* SimpleDateFormat dateFormat1 = new SimpleDateFormat("MMMM dd,yyyy");
                Date pasTime1 = dateFormat1.parse(dataDate);
                convTime=pasTime1.toString();*/
        }
    } catch (e: ParseException) {
        e.printStackTrace()
        Log.e("ConvTimeE", e.message!!)
    }
    return convTime
}


class FirstView(view: View?) : RecyclerView.ViewHolder(view!!) {


    var txtTime: TextView = view!!.findViewById(R.id.txtTime)
    var imgUser: ImageView = view!!.findViewById(R.id.imgUser)
    var txtStory: TextView = view!!.findViewById(R.id.txtStory)
    var txtName: TextView = view!!.findViewById(R.id.txtName)

}
