package com.nexter.application.Activities

import android.app.AlertDialog
import android.content.DialogInterface
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.nexter.application.R
import com.nexter.application.common.Constant
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.viewmodels.ChangePasswordViewModel
import com.nexter.application.loginmodule.viewmodels.DeleteAccountViewModel
import com.nexter.application.profile.models.ProfileModel
import com.nexter.application.profile.videmodels.UpdateProfileViewModel
import com.sueep.Interfaces.CheckPermissionInterface
import kotlinx.android.synthetic.main.activity_update_profile.*
import kotlinx.android.synthetic.main.activity_update_profile.edtEmail
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class UpdateProfileActivity : BaseActivity() {
    private var selectedImageFile: File? = null
    private lateinit var updateProfileViewModel: UpdateProfileViewModel
    private lateinit var deleteAccountViewModel: DeleteAccountViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_update_profile)

        deleteAccountViewModel = ViewModelProvider(this)[DeleteAccountViewModel::class.java]

        setClicks()
        setData()
        deleteAccountViewModel.successReponse.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showProgress()
                }

                is BaseResponse.Success -> {
                    dismissProgress()
                    if (it.data!!.status){
                        sharePref.clear()
                        passIntentWithFinish(this, SplashActivity::class.java, "")
                        ToastMsg(it.data!!.message.toString())
                        finish()
                    }
                    else{
                        ToastMsg(it.data!!.message.toString())

                    }

                }

                is BaseResponse.Error -> {
                    dismissProgress()
                    ToastMsg(it.msg.toString())
                }

                else -> {
                    dismissProgress()
                }
            }
        }

    }

    private fun setData() {
        var data = intent.getSerializableExtra("extra_model") as ProfileModel

        edtEmail.setText(data.data!!.email)
        edtUsername.setText(data.data!!.name)

        Glide.with(this).load(Constant.BASEURL + data.data!!.image)
            .centerCrop()

            .error(R.drawable.dummy_user)
            .into(imgUser)
    }

    private fun setClicks() {
        imgBack.setOnClickListener {
            finish()
        }

        txtChangePassoword.setOnClickListener {
            startActivity(Intent(this,ChangePasswordActivity::class.java))
        }

        txtUpdate.setOnClickListener {
            updateProfileViewModel = ViewModelProvider(this)[UpdateProfileViewModel::class.java]

            if (Validation()) {
                var body: MultipartBody.Part? = null
                if (selectedImageFile != null) {
                    val requestBody: RequestBody = selectedImageFile!!.asRequestBody("multipart/form-data".toMediaTypeOrNull())
                    body = MultipartBody.Part.createFormData("image", selectedImageFile!!.name, requestBody)


                    updateProfileViewModel.updateProfile(
                        edtUsername.text.toString(),
                        "",
                        body,
                        sharePref.getString(Constant.USERID, "").toString()
                    )
                } else {
                    val requestBody: RequestBody = "".toRequestBody("multipart/form-data".toMediaTypeOrNull())
                    body = MultipartBody.Part.createFormData("image", "", requestBody)

                    updateProfileViewModel.updateProfile(
                        edtUsername.text.toString(),
                        "",
                        body,
                        sharePref.getString(Constant.USERID, "").toString()
                    )

                }

                updateProfileViewModel.updateProfileResponse.observe(this) {
                    when (it) {
                        is BaseResponse.Loading -> {
                            showProgress()
                        }

                        is BaseResponse.Success -> {

                            ToastMsg("Profile updated successfully")
                            finish()
                            dismissProgress()
                            successReponse(it.data)
                        }

                        is BaseResponse.Error -> {
                            processError(it.msg)
                        }
                        else -> {
                            dismissProgress()
                        }
                    }
                }
            }

        }
        imgUpdate.setOnClickListener {

            checkPermission = this
            requestImagespermission("from_profile")
        }


        txtDeletedAccount.setOnClickListener {
            openDialog()
//            deleteAccountViewModel.deleteAccount()
        }

    }
    private fun openDialog() {
        val dialogBuilder = AlertDialog.Builder(this)
        dialogBuilder.setTitle("Delete?")
        dialogBuilder.setMessage(" Are you sure want to delete this Account.")


        // Set positive button action (e.g., OK button)
        dialogBuilder.setPositiveButton("Delete") { _: DialogInterface, _: Int ->
            deleteAccountViewModel.deleteAccount()
        }

        // Set negative button action (e.g., Cancel button)
        dialogBuilder.setNegativeButton("Cancel") { _: DialogInterface, _: Int ->
            // Handle Cancel button click here
        }
        val alertDialog = dialogBuilder.create()

        alertDialog.show()
    }


    private fun processError(msg: String?) {

        Toast.makeText(this, ""+msg, Toast.LENGTH_SHORT).show()
    }

    private fun successReponse(data: ProfileModel?) {

    }

    fun setCropperResult(resultUri: Uri?) {
        if (resultUri != null) {
            Glide.with(this).load(resultUri).into(imgUser)
            selectedImageFile = File(getRealPathFromURI(resultUri)!!)
            Log.e("image is ", selectedImageFile.toString())
        }
    }

    private fun Validation(): Boolean {

        if (edtUsername.text.toString().equals("")) {
            ToastMsg("Enter name")
            return false
        } else if (edtEmail.text.toString().equals("")) {

            ToastMsg("Enter email")

            return false
        } else if (!isValidEmail(edtEmail.text.toString())) {
            ToastMsg("Enter valid email id")
            return false
        }

        return true
    }

}