package com.nexter.application.Activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import com.bumptech.glide.Glide
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.nexter.application.R
import kotlinx.android.synthetic.main.activity_community_detail_map.*
import java.util.*
import CommunityModel
import com.nexter.application.common.Constant


class CommunityDetailMapActivity : BaseActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap
    lateinit var community_model: CommunityModel.UserCompaign
    var lat = ""
    var lang = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_community_detail_map)
        community_model =
            intent.getSerializableExtra("community_model") as CommunityModel.UserCompaign

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.detailMap) as SupportMapFragment
        mapFragment.getMapAsync(this)

        setClicks()

        setDetail()

    }

    private fun setClicks() {

        txtGetDirection.setOnClickListener {

            val gmmIntentUri = Uri.parse("google.navigation:q=" + lat + "," + lang)
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            startActivity(mapIntent)


        }

        imgClose.setOnClickListener {
            finish()
        }
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap



        val lat = community_model.lat.toString()
        val long = community_model.long.toString()
        val lats: Double? = lat.toDouble()
        val longs: Double? = long.toDouble()
        val sydney = LatLng(lats!!, longs!!)
        mMap.addMarker(

            MarkerOptions()
                .position(sydney)
                .anchor(0.5f, 0.5f)

                .title("")
        )
        mMap.moveCamera(CameraUpdateFactory.newLatLng(sydney))
        mMap.animateCamera( CameraUpdateFactory.zoomTo( 17.0f ) );

    }

    private fun setDetail() {


        lat = community_model.lat?.toString()!!
        lang = community_model.long?.toString()!!
        Glide.with(this).load(Constant.BASEURL+community_model.image)
            .centerCrop()
            .error(R.drawable.soup_icon)
            .into(img)
        txtTitel.text = community_model.title
        txtHeading.text = community_model.title
        txtAddress.text = community_model.address

    }

}