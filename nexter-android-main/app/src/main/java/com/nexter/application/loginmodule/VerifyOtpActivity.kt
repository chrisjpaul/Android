package com.nexter.application.loginmodule

import android.content.DialogInterface
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.ViewModelProvider
import com.nexter.application.Activities.BaseActivity
import com.nexter.application.Activities.ResetPasswordActivity
import com.nexter.application.R
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.viewmodels.LoginViewModel
import com.nexter.application.loginmodule.viewmodels.ResetPasswordViewModel
import com.nexter.application.loginmodule.viewmodels.VerifyPinViewModel
import com.nexter.application.profile.videmodels.UpdateProfileViewModel
import kotlinx.android.synthetic.main.verify_otp_password.*

class VerifyOtpActivity : BaseActivity() {

    private lateinit var verifyPinViewModel: VerifyPinViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.verify_otp_password)
        initViewss()

        setClicks()
    }

    private fun initViewss() {
        verifyPinViewModel = ViewModelProvider(this)[VerifyPinViewModel::class.java]


        verifyPinViewModel.forgotResponse.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showProgress()
                }

                is BaseResponse.Success -> {
                    if (it.data!!.success == true){
                        ToastMsg(it.data!!.message!!)
                        startActivity(Intent(this,ResetPasswordActivity::class.java).putExtra("extra",intent.getStringExtra("extra")!!))
                    } else{
                        ToastMsg(it.data!!.message!!)

                    }
                    dismissProgress()
                }

                is BaseResponse.Error -> {
                    dismissProgress()
                    ToastMsg("Invalid token")

                }
                else -> {
                    dismissProgress()
                }
            }
        }
    }


    fun showdialog() {
        val builder: AlertDialog.Builder = AlertDialog.Builder(this)
        builder.setTitle("Reset Your  Password")

        val input = EditText(this)
        input.hint = "Enter New Password"
        input.inputType = InputType.TYPE_CLASS_TEXT
        builder.setView(input)

        builder.setPositiveButton("Reset", DialogInterface.OnClickListener { dialog, which ->
            var m_Text = input.text.toString()

            if (input.text.toString() == "") {
                Toast.makeText(this,
                    "Please enter password",
                    Toast.LENGTH_SHORT
                ).show()
                showdialog()
            } else if (input.text.toString().length < 8) {
                Toast.makeText(
                    this,
                    "Password must have 8 character",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
            }
        })


        builder.setNegativeButton(
            "Cancel",
            DialogInterface.OnClickListener { dialog, which -> dialog.cancel() })

        builder.show()

    }

    private fun setClicks() {
        txtConfirm.setOnClickListener {
            if (simpleOtpView.text.toString().length == 6) {

                verifyPinViewModel.verifyPin(
                    intent.getStringExtra("extra")!!,
                    simpleOtpView.text.toString()
                )


            }


        }


    }


}
