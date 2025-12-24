package com.nexter.application.adapter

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
import com.nexter.application.campaign.CampaignMainActivity
import com.nexter.application.common.Constant


class CommunityListAdapter(
    var context: DashboardActivity,
    var communities: List<CommunityModel.UserCompaign>?,
    var dashboardActivity: DashboardActivity
) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {


        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.community_list_adapter, parent, false)
        return FirstView(
            view
        )
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        var mView = holder as FirstView

        mView.txtDesc.text = communities!![position].description
        mView.txtHeading.text = communities!![position].title
        Glide.with(dashboardActivity).load(Constant.BASEURL+communities!![position].image)
            .centerCrop()

            .error(R.drawable.img_camp_dummy)
            .into(mView.cmtImg)

        holder.itemView.setOnClickListener {
            val intent = Intent(context, CampaignMainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP

            intent.putExtra("extra", "from_community")
            intent.putExtra("model", communities!![position])
            context.startActivity(intent)
//            context.passIntentToNextActivity(context, CampaignMainActivity::class.java, "from_list")


        }



    }

    override fun getItemCount(): Int {
        return communities!!.size
    }

    class FirstView(view: View?) : RecyclerView.ViewHolder(view!!) {
        var txtDesc: TextView = view!!.findViewById(R.id.txtDesc)
        var txtHeading: TextView = view!!.findViewById(R.id.txtHeading)
        var cmtImg: ImageView = view!!.findViewById(R.id.cmtImg)

    }
}




