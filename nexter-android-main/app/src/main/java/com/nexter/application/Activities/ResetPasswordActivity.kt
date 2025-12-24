package com.nexter.application.Activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import androidx.lifecycle.ViewModelProvider
import com.nexter.application.R
import com.nexter.application.loginmodule.LoginActivity
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.viewmodels.ResetPasswordViewModel
import kotlinx.android.synthetic.main.activity_reset_password.*


class ResetPasswordActivity : BaseActivity() {

    private lateinit var resetPassViewModel: ResetPasswordViewModel
    var email = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reset_password)
        email = intent.getStringExtra("extra")!!
        initViewss()

        edtEmail.setText(email.toString())
        setOnClick()
        txtSubmit.setOnClickListener {
            if (validation()){
                resetPassViewModel.resetPass(intent.getStringExtra("extra")!!, edtPassword.text.toString(), edtConfirmPassword.text.toString())
            }

        }


    }

    private fun setOnClick() {


        edtPassword.transformationMethod = PasswordTransformationMethod.getInstance()
        edtConfirmPassword.transformationMethod = PasswordTransformationMethod.getInstance()

        var isPasswordVisible = false
        var isConfirmPasswordVisible = false



        txtShow.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                // Show password
                edtPassword.transformationMethod = null
                txtShow.text = "Hide"
            } else {
                // Hide password
                edtPassword.transformationMethod = PasswordTransformationMethod.getInstance()
                txtShow.text = "Show"
            }
        }

        txtConfirmShow.setOnClickListener {

            isConfirmPasswordVisible = !isConfirmPasswordVisible
            if (isConfirmPasswordVisible) {
                // Show password
                edtConfirmPassword.transformationMethod = null
                txtConfirmShow.text = "Hide"

            } else {
                // Hide password
                edtConfirmPassword.transformationMethod = PasswordTransformationMethod.getInstance()
                txtConfirmShow.text = "Show"
            }



        }

        imgBack.setOnClickListener {

            finish()
        }
    }

    private fun initViewss() {
        resetPassViewModel = ViewModelProvider(this)[ResetPasswordViewModel::class.java]

        resetPassViewModel.forgotResponse.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showProgress()
                }

                is BaseResponse.Success -> {
                    if (it.data!!.success == true){
                        ToastMsg(it.data!!.message!!)
                        passIntentWithFinish(this, LoginActivity::class.java, "")
                    } else{
                        ToastMsg(it.data!!.message!!)

                    }
                    dismissProgress()

                }

                is BaseResponse.Error -> {
                }
                else -> {
                    dismissProgress()
                }
            }
        }

    }
    private fun validation(): Boolean {

        if (edtPassword.text!!.toString().isEmpty()) {
            ToastMsg("Enter new password")
            return false
        }
        else if (edtPassword.text.toString().length < 8) {
            ToastMsg("The password must be at least 8 characters.")
            return false
        }
        else if (edtConfirmPassword.text!!.toString().isEmpty()) {
            ToastMsg("Enter confirm password")
            return false
        }
        else if (edtConfirmPassword.text.toString().length < 8) {
            ToastMsg("The confirm password must be at least 8 characters.")
            return false
        }
        else if (edtConfirmPassword.text.toString() != edtPassword.text.toString() ) {
            ToastMsg("Password and confirm password doesn't match.")
            return false
        }
        return true
    }


}