package com.nexter.application.posts

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nexter.application.Activities.DashboardActivity
import com.nexter.application.R
import com.nexter.application.campaign.MyView
import com.nexter.application.common.Constant
import com.nexter.application.posts.models.PostsModel


class PostListAdapter(var context: DashboardActivity, var data: List<PostsModel.Datum>?) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {


        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.posts_list_adapter, parent, false)
        return FirstView(
            view
        )
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        var view = holder as FirstView

        view.txtPostDesc.text = data!![position].description
        view.txtPostTitle.text = data!![position].title

        if (data!![position].postImages!!.isNotEmpty()) {
            Glide.with(context).load(Constant.BASEURL + data!![position].postImages!![0].itemName)

                .centerCrop()
                .error(R.drawable.img_camp_dummy).into(view.imgPost)


        }
        holder.itemView.setOnClickListener {

            var intent = Intent(context, PostsActivity::class.java)
            intent.putExtra("extra", "from_post_list")

            intent.putExtra("model", data!![position])

            context.startActivity(intent)

//            context.passIntentToNextActivity(context, PostsActivity::class.java, "from_post_list")


        }

    }

    override fun getItemCount(): Int {
        return data!!.size
    }


}

class FirstView(view: View?) : RecyclerView.ViewHolder(view!!) {

    var txtPostDesc = view!!.findViewById<TextView>(R.id.txtPostDesc)
    var txtPostTitle = view!!.findViewById<TextView>(R.id.txtPostTitle)
    var imgPost = view!!.findViewById<ImageView>(R.id.imgPost)

}
