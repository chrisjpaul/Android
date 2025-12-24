package com.nexter.application.Activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nexter.application.R
import com.nexter.application.common.Constant
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.viewmodels.ChangePasswordViewModel
import kotlinx.android.synthetic.main.activity_change_password.*
import kotlinx.android.synthetic.main.signup_screen.edtConfirmPassword
import kotlinx.android.synthetic.main.signup_screen.edtPassword

class ChangePasswordActivity : BaseActivity() {

    private lateinit var viewModel: ChangePasswordViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_password)
        viewModel = ViewModelProvider(this)[ChangePasswordViewModel::class.java]

        setClicks()

        viewModel.successReponse.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showProgress()
                }

                is BaseResponse.Success -> {
                    dismissProgress()
                    if (it.data!!.status == 200){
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

    private fun setClicks() {

        // Initially hide the password
        edtCurrentPassword.transformationMethod = PasswordTransformationMethod.getInstance()
        edtPassword.transformationMethod = PasswordTransformationMethod.getInstance()
        edtConfirmPassword.transformationMethod = PasswordTransformationMethod.getInstance()

        var isCurrentPasswordVisible = false
        var isPasswordVisible = false
        var isConfirmPasswordVisible = false



        txtCurrentShow.setOnClickListener {
            isCurrentPasswordVisible = !isCurrentPasswordVisible
            if (isCurrentPasswordVisible) {
                // Show password
                edtCurrentPassword.transformationMethod = null
                txtCurrentShow.text = "Hide"
            } else {
                // Hide password
                edtCurrentPassword.transformationMethod = PasswordTransformationMethod.getInstance()
                txtCurrentShow.text = "Show"
            }
        }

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

        txtSubmit.setOnClickListener {
            if (validation()) {
                viewModel.changePassoword(
                    edtCurrentPassword.text.toString(),
                    edtPassword.text.toString(),
                    edtConfirmPassword.text.toString()
                )

            }
        }
    }

    private fun validation(): Boolean {

        if (edtCurrentPassword.text!!.toString().isEmpty()) {
            ToastMsg("Enter current password")
            return false
        }
        else if (edtCurrentPassword.text.toString().length < 6) {
            ToastMsg("The password must be at least 6 characters.")
            return false
        }
        else if (edtPassword.text!!.toString().isEmpty()) {
            ToastMsg("Enter new password")
            return false
        }
        else if (edtPassword.text.toString().length < 6) {
            ToastMsg("The password must be at least 6 characters.")
            return false
        }
        else if (edtConfirmPassword.text!!.toString().isEmpty()) {
            ToastMsg("Enter confirm password")
            return false
        }
        else if (edtConfirmPassword.text.toString().length < 6) {
            ToastMsg("The confirm password must be at least 6 characters.")
            return false
        }
        else if (edtConfirmPassword.text.toString() != edtPassword.text.toString() ) {
            ToastMsg("Password and confirm password doesn't match.")
            return false
        }
        return true
    }

}