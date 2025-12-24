package com.nexter.application.fragments

import CommunityModel
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.location.Location
import android.location.LocationManager
import android.location.LocationRequest
import android.os.Bundle
import android.os.Looper
import android.provider.Settings
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat.getSystemService
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest.PRIORITY_HIGH_ACCURACY
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.nexter.application.Activities.CommunityMapActivity
import com.nexter.application.Activities.DashboardActivity
import com.nexter.application.R
import com.nexter.application.adapter.CommunityListAdapter
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.viewmodels.CommunityViewModel
import com.sueep.Interfaces.CheckPermissionInterface
import kotlinx.android.synthetic.main.fragment_comunnity.*

class ComunnityFragment(var dashboardActivity: DashboardActivity) : Fragment(),
    CheckPermissionInterface {

    private lateinit var communityViewModel: CommunityViewModel
    private lateinit var fusedLocationProviderClient: FusedLocationProviderClient
    lateinit var manager: LocationManager
    var LAT: Double = 0.0
    var LNG: Double = 0.0
    private var locationPermissionGranted: Boolean = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_comunnity, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        manager = dashboardActivity.getSystemService(Context.LOCATION_SERVICE) as LocationManager


        setClicks()




        if (manager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
            dashboardActivity.checkPermission = this
            dashboardActivity.requestLocationpermission()

        } else {
            buildAlertMessageNoGps()

        }


        //  communityApi()
    }

    private fun communityApi() {
        try {
            communityViewModel = ViewModelProvider(this)[CommunityViewModel::class.java]

            communityViewModel.homeCommunity(LAT.toString(), LNG.toString())
            communityViewModel.communityResponse.observe(dashboardActivity) {
                when (it) {
                    is BaseResponse.Loading -> {
                        dashboardActivity.showProgress()
                    }

                    is BaseResponse.Success -> {
                        dashboardActivity.dismissProgress()
                        successResponse(it.data)
                    }

                    is BaseResponse.Error -> {
                    }
                    else -> {
                        dashboardActivity.dismissProgress()
                    }
                }
            }

        } catch (ae: Exception) {

            ae.printStackTrace()
        }


    }

    private fun successResponse(model: CommunityModel?) {
        recyclerCommunityList.adapter =
            CommunityListAdapter(dashboardActivity, model!!.userCompaigns, dashboardActivity)
    }

    private fun setClicks() {


        swipeRefreshLayout.setOnRefreshListener {


            if (LAT != 0.0) {

                swipeRefreshLayout.isRefreshing = false
                communityApi()

            }

        }


        viewCommunity.setOnClickListener {


            dashboardActivity.passIntentToNextActivity(
                dashboardActivity,
                CommunityMapActivity::class.java,
                ""
            )


        }
    }


    @SuppressLint("MissingPermission")
    private fun updateLatLng() {

        try {

            if (locationPermissionGranted)

                fusedLocationProviderClient =
                    LocationServices.getFusedLocationProviderClient(dashboardActivity)

            if (manager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {

                fusedLocationProviderClient.lastLocation
                    .addOnSuccessListener { location: Location? ->

                        if (location != null) {
                            LAT = location.latitude
                            LNG = location.longitude
                            communityApi()

                        } else {

                            requestNewLocationData()
                        }

                    }

            } else {
                buildAlertMessageNoGps()

            }


        } catch (ae: Exception) {
            ae.printStackTrace()
        }

    }

    private val mLocationCallback = object : LocationCallback() {
        override fun onLocationResult(locationResult: LocationResult) {

            LAT = locationResult.lastLocation!!.latitude
            LNG = locationResult.lastLocation!!.longitude

            communityApi()
        }
    }

    @SuppressLint("MissingPermission")
    private fun requestNewLocationData() {
        val mLocationRequest = com.google.android.gms.location.LocationRequest()
//        mLocationRequest.priority = LocationRequest.PRIORITY_HIGH_ACCURACY
        mLocationRequest.interval = 0
        mLocationRequest.fastestInterval = 0
        mLocationRequest.numUpdates = 1
        fusedLocationProviderClient =
            LocationServices.getFusedLocationProviderClient(dashboardActivity)

        fusedLocationProviderClient.requestLocationUpdates(
            mLocationRequest, mLocationCallback,
            Looper.myLooper()
        )


    }

    private fun buildAlertMessageNoGps() {
        val builder = AlertDialog.Builder(dashboardActivity)
        builder.setMessage("Your GPS seems to be disabled, do you want to enable it?")
            .setCancelable(false)
            .setPositiveButton("Yes") { dialog, id ->
                startActivityForResult(
                    Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS),
                    54
                )
            }
            .setNegativeButton("No") { dialog, id -> dialog.cancel() }
        val alert = builder.create()
        alert.show()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 54) {


            dashboardActivity.checkPermission = this
            dashboardActivity.requestLocationpermission()

        }
    }

    override fun OnPermissionAccepted() {
        locationPermissionGranted = true


        updateLatLng()

        requestNewLocationData()


    }


}