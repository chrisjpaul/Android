/*
package com.nexter.application.campaign

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.widget.Autocomplete
import com.google.android.libraries.places.widget.AutocompleteActivity
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode
import com.nexter.application.R
import com.nexter.application.campaign.viewmodel.AddCampaignViewModel
import com.nexter.application.loginmodule.repository.BaseResponse
import kotlinx.android.synthetic.main.activity_update_profile.*
import kotlinx.android.synthetic.main.fragment_add_campaign.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class AddCampaignFragment(var campaignMainActivity: CampaignMainActivity) : Fragment() {
    private var selectedImageFile: File? = null
    private lateinit var addcampViewModel: AddCampaignViewModel
    var selectedDate = ""
    var currentDate = ""
    var AUTOCOMPLETE_REQUEST_CODE = 44
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_add_campaign, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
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
                campaignMainActivity,
                { view, year, monthOfYear, dayOfMonth ->
                    selectedDate =
                        (dayOfMonth.toString() + "-" + (monthOfYear + 1) + "-" + year)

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

            campaignMainActivity.checkPermission = campaignMainActivity
            campaignMainActivity.requestImagespermission("from_campaign")
        }
        backBtn.setOnClickListener {
            campaignMainActivity.finish()
        }

        edtAddress.setOnClickListener {

            if (!Places.isInitialized()) {
                Places.initialize(
                    requireContext(),
                    "AIzaSyBaON7U16VfvT1RGON4giNwsZqY5ezDD1E",
                    Locale.US
                )
            }


            val fields = listOf(Place.Field.ID, Place.Field.NAME, Place.Field.LAT_LNG)

            // Start the autocomplete intent.
            val intent = Autocomplete.IntentBuilder(AutocompleteActivityMode.OVERLAY, fields)
                .build(requireContext())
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
                        body, spinType.selectedItemId.toString(),"",""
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
                        body, spinType.selectedItemId.toString(),"",""
                    )

                }

                addcampViewModel.addCampResponse.observe(campaignMainActivity) {
                    when (it) {
                        is BaseResponse.Loading -> {
                            campaignMainActivity.showProgress()
                        }

                        is BaseResponse.Success -> {
                            campaignMainActivity.dismissProgress()
                            successResponse(it.data)
                        }

                        is BaseResponse.Error -> {
                            campaignMainActivity.dismissProgress()

                        }
                        else -> {
                            campaignMainActivity.dismissProgress()
                        }
                    }
                }
            }
        }
    }

    private fun successResponse(data: AddCampModel?) {

        campaignMainActivity.ToastMsg("New Campaign Created Successfully")
        campaignMainActivity.finish()

    }


    private fun Validation(): Boolean {
        if (edtTitle.text.toString() == "") {

            campaignMainActivity.ToastMsg("Enter title")

            return false

        } else if (edtDesc.text.toString().equals("")) {
            campaignMainActivity.ToastMsg("Enter description")

            return false
        } else if (edtAmt.text.toString().equals("")) {
            campaignMainActivity.ToastMsg("Enter amount")
            return false
        } else if (selectedDate.equals("")) {

            campaignMainActivity.ToastMsg("Choose end date")
            return false
        }


        return true
    }

    fun setCropperResult(resultUri: Uri?) {
        if (resultUri != null) {

            uploadImage.visibility = View.VISIBLE


            Glide.with(this).load(resultUri).into(uploadImage)
            selectedImageFile = File(campaignMainActivity.getRealPathFromURI(resultUri)!!)
        }
    }




    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)



            when (resultCode) {
                Activity.RESULT_OK -> {


                    if (requestCode == AUTOCOMPLETE_REQUEST_CODE) {


                        data?.let {



                            val place = Autocomplete.getPlaceFromIntent(data)

                            val latlong = "${place.latLng?.latitude!!}::${place.latLng?.longitude!!}"
                            edtAddress.setText(place.address)

                        }

                    }
                }
                AutocompleteActivity.RESULT_ERROR -> {
                    data?.let {
                        val status = Autocomplete.getStatusFromIntent(data)
                    }
                }
                Activity.RESULT_CANCELED -> {
                }

            }
            return

        }


}*/
