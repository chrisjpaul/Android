package com.nexter.application.campaign

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nexter.application.Activities.DashboardActivity
import com.nexter.application.R
import com.nexter.application.campaign.models.CampaignListModel
import com.nexter.application.common.Constant
import java.text.DecimalFormat
import java.text.NumberFormat
import java.util.*
import kotlin.math.roundToInt

class CampaignListAdapter(
    var context: DashboardActivity,
    var campaignList: List<CampaignListModel.Community>
) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.campaign_list_adapter, parent, false)
        return FirstView(
            view
        )
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {

        val view = holder as FirstView
        val longval = campaignList[position].amount!!

        val formatter = NumberFormat.getInstance(Locale.US) as DecimalFormat
        formatter.applyPattern("#,###,###,###")
        val formattedString: String = formatter.format(longval.toFloat())

        //setting text after format to EditText

        //setting text after format to EditText
        view.txtCampAmt.text = "$" + formattedString


        view.txtHead.text = campaignList[position].title
        view.txtCampDesc.text = campaignList[position].description
        view.txtCampByUser.text = "By :" + campaignList[position].user!!.name
        Glide.with(context).load(Constant.BASEURL + campaignList[position].image)
            .fitCenter()
            .into(view.imgCampaign)

        if (campaignList[position].receivedPercentage != null)
        {
            holder.fundProgress.progress = (campaignList[position].receivedPercentage as Double).roundToInt()

        }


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

class FirstView(view: View?) : RecyclerView.ViewHolder(view!!) {

    var imgCampaign: ImageView = view!!.findViewById(R.id.imgCampaign)
    var txtHead: TextView = view!!.findViewById(R.id.txtHead)
    var txtCampByUser: TextView = view!!.findViewById(R.id.txtCampByUser)
    var txtCampAmt: TextView = view!!.findViewById(R.id.txtCampAmt)
    var txtCampDesc: TextView = view!!.findViewById(R.id.txtCampDesc)
    var fundProgress: ProgressBar = view!!.findViewById(R.id.fundProgress)

}
