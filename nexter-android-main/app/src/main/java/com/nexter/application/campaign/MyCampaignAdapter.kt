package com.nexter.application.campaign

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nexter.application.Activities.DashboardActivity
import com.nexter.application.R
import com.nexter.application.profile.models.MycampaignModel

class MyCampaignAdapter(
    var context: DashboardActivity,
    var campaignList: List<MycampaignModel.UserCompaign>
) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {


        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.my_campaign_list_adapter, parent, false)
        return MyView(
            view
        )
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {


        var view = holder as MyView


//        var percentage = (count.toDouble() / totalCount) * 100


        view.txtHead.text = campaignList[position].title
        view.txtCampDesc.text = campaignList[position].description
        view.txtCampAmt.text = "$" + campaignList[position].amount
        view.txtCampByUser.text = "By :" + campaignList[position].user!!.name

        holder.itemView.setOnClickListener {
            val intent = Intent(context, CampaignMainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP

            intent.putExtra("extra", "from_list")
            intent.putExtra("camp_id", campaignList[position].id.toString())
            context.startActivity(intent)

//            context.passIntentToNextActivity(context, CampaignMainActivity::class.java, "from_list")


        }

    }

    override fun getItemCount(): Int {
        return campaignList.size
    }


}

class MyView(view: View?) : RecyclerView.ViewHolder(view!!) {


    var imgCampaign: ImageView = view!!.findViewById(R.id.imgCampaign)
    var txtHead: TextView = view!!.findViewById(R.id.txtHead)
    var txtCampByUser: TextView = view!!.findViewById(R.id.txtCampByUser)
    var txtCampAmt: TextView = view!!.findViewById(R.id.txtAmt)
    var txtCampDesc: TextView = view!!.findViewById(R.id.txtCampDesc)
}
