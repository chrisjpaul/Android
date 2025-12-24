package com.nexter.application.loginmodule

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import com.nexter.application.Activities.BaseActivity
import com.nexter.application.R
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.viewmodels.ForgotModel
import com.nexter.application.loginmodule.viewmodels.ForgotPasswordViewModel
import com.nexter.application.loginmodule.viewmodels.RegisterViewModel
import kotlinx.android.synthetic.main.activity_forgot_password.*
import kotlinx.android.synthetic.main.activity_forgot_password.edtEmail
import kotlinx.android.synthetic.main.activity_forgot_password.imgBack
import kotlinx.android.synthetic.main.signup_screen.*

class ForgotPasswordActivity : BaseActivity() {
    private lateinit var forgotViewModel: ForgotPasswordViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)
        forgotViewModel = ViewModelProvider(this)[ForgotPasswordViewModel::class.java]

        setClicks()

        forgotViewModel.forgotResponse.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showProgress()
                }

                is BaseResponse.Success -> {

                    //    finish()
                    dismissProgress()
                    successReponse(it.data)
                }

                is BaseResponse.Error -> {
                    dismissProgress()

                    processError(it.msg)
                }
                else -> {
                    dismissProgress()
                }
            }
        }

    }

    private fun processError(msg: String?) {
        ToastMsg(msg!!)

    }

    private fun successReponse(data: ForgotModel?) {
        if (data!!.success == true){
            ToastMsg(data!!.message!!)
            passIntentWithFinish(this,VerifyOtpActivity::class.java,edtEmail.text.toString())
        }else{
            ToastMsg(data!!.message!!)

        }



    }

    private fun setClicks() {

        imgBack.setOnClickListener {
            finish()
        }


        txtForgot.setOnClickListener {
            if (Validation()) {
                forgotViewModel.forgotPassword(
                    edtEmail.text.toString()
                )
            }
        }


    }

    private fun Validation(): Boolean {

        if (edtEmail.text.toString().equals("")) {
            ToastMsg("Please enter email")
            return false
        }


        return true
    }

}