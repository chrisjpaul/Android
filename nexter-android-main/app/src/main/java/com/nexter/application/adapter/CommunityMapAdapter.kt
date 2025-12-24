package com.nexter.application.adapter


import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nexter.application.Activities.CommunityDetailMapActivity
import com.nexter.application.Activities.CommunityMapActivity
import com.nexter.application.R
import com.nexter.application.common.Constant


class CommunityMapAdapter(
    var context: CommunityMapActivity,
    var communities: List<CommunityModel.UserCompaign>?
) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {


        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.community_map_list_adapter, parent, false)
        return FirstViews(
            view
        )
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {

        var view = holder as FirstViews

        Glide.with(context).load(Constant.BASEURL+communities!![position].image)
            .centerCrop()

            .error(R.drawable.soup_icon)
            .into(view.img)

        view.txtDesc.text = communities!![position].description
        view.txtAddress.text = communities!![position].address
        view.txtTitel.text = communities!![position].title

        holder.itemView.setOnClickListener {

            var intent=Intent(context,CommunityDetailMapActivity::class.java)

            intent.putExtra("community_model",communities!![position])
            context.startActivity(intent)

//            context.passIntentToNextActivity(context, CommunityDetailMapActivity::class.java, "")

        }

    }

    override fun getItemCount(): Int {
        return communities!!.size
    }


}

class FirstViews(view: View?) : RecyclerView.ViewHolder(view!!) {

    var img: ImageView = view!!.findViewById(R.id.img)
    var txtTitel: TextView = view!!.findViewById(R.id.txtTitel)
    var txtAddress: TextView = view!!.findViewById(R.id.txtAddress)
    var txtDesc: TextView = view!!.findViewById(R.id.txtDesc)
}


