package com.nexter.application.Activities

import CommunityModel
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.location.Location
import android.location.LocationManager
import android.os.Build
import android.os.Bundle
import android.os.Looper
import android.provider.Settings
import android.view.View
import android.view.ViewTreeObserver.OnGlobalLayoutListener
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import com.nexter.application.R
import com.nexter.application.adapter.CommunityMapAdapter
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.viewmodels.CommunityViewModel
import com.sueep.Interfaces.CheckPermissionInterface
import kotlinx.android.synthetic.main.maps_bottom_sheet.*


class CommunityMapActivity : BaseActivity(), OnMapReadyCallback, CheckPermissionInterface {

    private lateinit var fusedLocationProviderClient: FusedLocationProviderClient
    lateinit var manager: LocationManager
    var LAT: Double = 0.0
    var LNG: Double = 0.0
    private var locationPermissionGranted: Boolean = false
    private lateinit var mMap: GoogleMap
    private lateinit var communityViewModel: CommunityViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_community_map)
        manager = getSystemService(Context.LOCATION_SERVICE) as LocationManager


        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)




        setClicks()


        if (manager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
            checkPermission = this
            requestLocationpermission()

        } else {
            buildAlertMessageNoGps()

        }

    }

    private fun setClicks() {

    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        /* val sydney = LatLng(-34.0, 151.0)
         mMap.addMarker(
             MarkerOptions()
                 .position(sydney)
                 .title("Marker in Sydney")
         )
         mMap.moveCamera(CameraUpdateFactory.newLatLng(sydney))*/
    }


    private fun communityApi() {
        communityViewModel = ViewModelProvider(this)[CommunityViewModel::class.java]

        communityViewModel.homeCommunity(LAT.toString(), LNG.toString())
        communityViewModel.communityResponse.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showProgress()
                }

                is BaseResponse.Success -> {
                    dismissProgress()
                    successResponse(it.data)
                }

                is BaseResponse.Error -> {
                }
                else -> {
                    dismissProgress()
                }
            }
        }
    }

    private fun successResponse(data: CommunityModel?) {





        recylerMapCommunity.adapter = CommunityMapAdapter(this, data!!.userCompaigns)
        for (i in 0 until data.userCompaigns!!.size) {
            createMarker(
                data.userCompaigns!![i].lat.toString().toDouble(),
                data.userCompaigns!![i].long.toString().toDouble() , "", "",
            )
            mMap.animateCamera( CameraUpdateFactory.zoomTo( 17.0f ) );


            val mapView: View? = supportFragmentManager.findFragmentById(com.nexter.application.R.id.map)!!.view
            if (mapView!!.getViewTreeObserver().isAlive()) {
                mapView!!.getViewTreeObserver()
                    .addOnGlobalLayoutListener(object : OnGlobalLayoutListener {
                        @SuppressLint("NewApi")
                        override fun onGlobalLayout() {
                            val bld = LatLngBounds.Builder()
                            for (i in 0 until  data.userCompaigns!!.size) {
                                var lat = 40.161854
                                var long = 31.916785

                                if (data.userCompaigns!![i].lat != null){
                                   lat = data.userCompaigns!![i].lat.toString().toDouble()

                                }else if ( data.userCompaigns!![i].long != null){
                                    long = data.userCompaigns!![i].long.toString().toDouble()
                                }
                                val ll = LatLng(lat.toDouble(), long.toDouble())
                                bld.include(ll)
                            }
                            val bounds = bld.build()
                            mMap.moveCamera(CameraUpdateFactory.newLatLngBounds(bounds, 70))
                            mapView!!.getViewTreeObserver().removeGlobalOnLayoutListener(this)
                        }
                    })
            }


           /* val bld = LatLngBounds.Builder()

            val ll = LatLng(
                data.userCompaigns!![i].lat.toString().toDouble(),
                data.userCompaigns!![i].long.toString().toDouble()
            )

            bld.include(ll);


            val bounds: LatLngBounds = bld.build()

            mMap.moveCamera(CameraUpdateFactory.newLatLngBounds(bounds, 70));*/
        }


    }

    @SuppressLint("MissingPermission")
    private fun updateLatLng() {

        try {

            if (locationPermissionGranted)

                fusedLocationProviderClient =
                    LocationServices.getFusedLocationProviderClient(this)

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
            LocationServices.getFusedLocationProviderClient(this)

        fusedLocationProviderClient.requestLocationUpdates(
            mLocationRequest, mLocationCallback,
            Looper.myLooper()
        )


    }

    private fun buildAlertMessageNoGps() {
        val builder = AlertDialog.Builder(this)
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

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 54) {


            checkPermission = this
            requestLocationpermission()

        }
    }

    override fun OnPermissionAccepted() {
        locationPermissionGranted = true


        updateLatLng()

        requestNewLocationData()


    }

    protected fun createMarker(
        latitude: Double,
        longitude: Double,
        title: String?,
        snippet: String?,
    ): Marker? {


        return mMap.addMarker(
            MarkerOptions()
                .position(LatLng(latitude, longitude))
                .anchor(0.5f, 0.5f)
                .title(title)
                .snippet(snippet)


        )




//        mMap.moveCamera(CameraUpdateFactory.newLatLng(sydney))

    }
}