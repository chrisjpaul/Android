package com.nexter.application.loginmodule

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import androidx.lifecycle.ViewModelProvider
import com.nexter.application.Activities.BaseActivity
import com.nexter.application.Activities.DashboardActivity
import com.nexter.application.R
import com.nexter.application.common.Constant
import com.nexter.application.loginmodule.models.LoginModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.viewmodels.LoginViewModel
import kotlinx.android.synthetic.main.login_screen.*

class LoginActivity : BaseActivity() {
    private lateinit var loginViewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login_screen)

        initViewss()
        setClicks()

    }

    private fun initViewss() {
        loginViewModel = ViewModelProvider(this)[LoginViewModel::class.java]


        loginViewModel.loginResponse.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showProgress()
                }

                is BaseResponse.Success -> {
                    dismissProgress()
                    processLogin(it.data)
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

    private fun processError(msg: String?) {

        ToastMsg(msg.toString())
    }

    private fun processLogin(model: LoginModel?) {

        if (model!!.statusCode == 200) {
            ToastMsg(model.message.toString())
            sharePref.saveString(Constant.TOKEN, model.data!!.token)
            sharePref.saveString(Constant.USERNAME, model.data!!.user!!.name.toString())
            sharePref.saveString(Constant.USERID, model.data!!.user!!.id?.toString())
            sharePref.saveString(Constant.USERTYPE, "User")
            sharePref.saveString(Constant.User_Stripe_Id, model.data!!.user!!.stripeId)

            passIntentToNextActivity(this, DashboardActivity::class.java, "")
        } else {

            ToastMsg(model.message.toString())

        }

    }

    private fun setClicks() {


        // Initially hide the password
        edtPassword.transformationMethod = PasswordTransformationMethod.getInstance()
        var isPasswordVisible = false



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

        imgBack.setOnClickListener {

            finish()
        }

        txtForgot.setOnClickListener {

            passIntentToNextActivity(this, ForgotPasswordActivity::class.java, "")

        }
        txtLogin.setOnClickListener {
            if (Validation()) {
                loginViewModel.loginUser(
                    edtEmail.text.toString(),
                    edtPassword.text.toString(),
                    "xyzzzz"
                )
            }

        }
    }


    private fun Validation(): Boolean {

        if (edtEmail.text.toString() == "") {
            ToastMsg("Please enter email")
            return false
        }
        else if (!isValidEmail(edtEmail.text.toString())) {
            ToastMsg("Please enter valid email address")
            return false
        }
        else if (edtPassword.text.toString() == "") {
            ToastMsg("Enter password")
            return false
        }

        else if (edtPassword.text.toString().length < 6) {
            ToastMsg("The password must be at least 6 characters.")
            return false
        }
        return true
    }

}