package com.nexter.application.campaign

import android.annotation.SuppressLint
import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.widget.Autocomplete
import com.google.android.libraries.places.widget.AutocompleteActivity
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode
import com.nexter.application.Activities.BaseActivity
import com.nexter.application.R
import com.nexter.application.campaign.viewmodel.AddCampaignViewModel
import com.nexter.application.loginmodule.repository.BaseResponse
import kotlinx.android.synthetic.main.activity_add_camp.*
import kotlinx.android.synthetic.main.fragment_add_campaign.*

import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class AddCampActivity : BaseActivity() {


    private var selectedImageFile: File? = null
    private lateinit var addcampViewModel: AddCampaignViewModel
    var selectedDate = ""
    var currentDate = ""
    var AUTOCOMPLETE_REQUEST_CODE = 44
    var strLat = ""
    var strLng = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_camp)

        initViewsss()

    }

    private fun initViewsss() {
        addcampViewModel = ViewModelProvider(this)[AddCampaignViewModel::class.java]
        currentDate = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date())

        setClicks()
    }


    private fun setClicks() {


        txtDate.setOnClickListener {

            val c = Calendar.getInstance()

            val year = c.get(Calendar.YEAR)
            val month = c.get(Calendar.MONTH)
            val day = c.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                this,
                { view, year, monthOfYear, dayOfMonth ->
                    selectedDate =
                        (dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year)

                    txtDate.text = selectedDate
                },

                year,
                month,
                day
            )
            datePickerDialog.datePicker.minDate = c.timeInMillis

            datePickerDialog.show()
        }


        uploadDoc.setOnClickListener {

            checkPermission = this
            requestImagespermission("from_campaign")
        }
        backBtn.setOnClickListener {
            finish()
        }

        edtAddress.setOnClickListener {

            if (!Places.isInitialized()) {
                Places.initialize(
                    this,
                    "AIzaSyBaON7U16VfvT1RGON4giNwsZqY5ezDD1E",
                    Locale.US
                )
            }


            val fields = listOf(Place.Field.ID, Place.Field.NAME, Place.Field.LAT_LNG)

            // Start the autocomplete intent.
            val intent = Autocomplete.IntentBuilder(AutocompleteActivityMode.OVERLAY, fields)
                .build(this)
            startActivityForResult(intent, AUTOCOMPLETE_REQUEST_CODE)


        }

        txtSave.setOnClickListener {

            if (Validation()) {

                var body:
                        MultipartBody.Part? = null

                if (selectedImageFile != null) {

                    val requestBody: RequestBody =
                        selectedImageFile!!.asRequestBody("multipart/form-data".toMediaTypeOrNull())
                    body =
                        MultipartBody.Part.createFormData(
                            "image",
                            selectedImageFile!!.name,
                            requestBody
                        )


                    addcampViewModel.addCampAPi(
                        edtTitle.text.toString(),
                        edtDesc.text.toString(),
                        edtAmt.text.toString(),
                        currentDate,
                        selectedDate,
                        body, spinType.selectedItemId.toString(), strLat, strLng
                    )
                } else {
                    val requestBody: RequestBody =
                        "".toRequestBody("multipart/form-data".toMediaTypeOrNull())
                    body =
                        MultipartBody.Part.createFormData(
                            "image",
                            "",
                            requestBody
                        )

                    addcampViewModel.addCampAPi(
                        edtTitle.text.toString(),
                        edtDesc.text.toString(),
                        edtAmt.text.toString(),
                        currentDate,
                        selectedDate,
                        body, spinType.selectedItemId.toString(), strLat, strLng
                    )

                }

                addcampViewModel.addCampResponse.observe(this) {
                    when (it) {
                        is BaseResponse.Loading -> {
                            showProgress()
                        }

                        is BaseResponse.Success -> {
                            dismissProgress()
                            successResponse(it.data)
                        }

                        is BaseResponse.Error -> {
                            dismissProgress()

                        }
                        else -> {
                            dismissProgress()
                        }
                    }
                }
            }
        }
    }

    private fun successResponse(data: AddCampModel?) {

        ToastMsg("New Campaign Created Successfully")
        finish()

    }


    private fun Validation(): Boolean {
        if (edtTitle.text.toString() == "") {

            ToastMsg("Enter title")

            return false

        } else if (edtDesc.text.toString().equals("")) {
            ToastMsg("Enter description")

            return false
        }

        else if (edtAmt.text.toString().equals("")) {
            ToastMsg("Enter amount")
            return false
        }

        else if (edtAddress.text.toString().equals("")) {
            ToastMsg("Enter adress")
            return false
        }  else if (selectedDate == "") {

            ToastMsg("Choose end date")
            return false
        }


        return true
    }

    fun setCropperResult(resultUri: Uri?) {
        if (resultUri != null) {

            uploadImage.visibility = View.VISIBLE


            Glide.with(this).load(resultUri).into(uploadImage)
            selectedImageFile = File(getRealPathFromURI(resultUri)!!)
        }
    }


    fun setLatLng(lat:String,lng:String,address:String) {
     edtAddress.setText(address)
        strLat=lat
        strLng=lng
    }



}