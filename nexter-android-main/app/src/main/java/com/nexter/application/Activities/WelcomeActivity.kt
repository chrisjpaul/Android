package com.nexter.application.Activities

import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import com.nexter.application.R
import com.nexter.application.common.Constant
import com.nexter.application.loginmodule.LoginActivity
import com.nexter.application.loginmodule.SignupActivity
import com.nexter.application.loginmodule.models.LoginModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.viewmodels.GuestUserModel
import com.nexter.application.loginmodule.viewmodels.LoginViewModel
import kotlinx.android.synthetic.main.activity_welcome.*
import kotlinx.android.synthetic.main.activity_welcome.txtLogin
import kotlinx.android.synthetic.main.login_screen.*


class WelcomeActivity : BaseActivity() {

    private lateinit var guestViewModel: GuestUserModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)
        setClicks()

        guestViewModel = ViewModelProvider(this)[GuestUserModel::class.java]
    }

    private fun setClicks() {


        txtGuestUser.setOnClickListener {


            guestViewModel.guestUser()


            guestViewModel.loginResponse.observe(this) {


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

        txtLogin.setOnClickListener {

            passIntentToNextActivity(this, LoginActivity::class.java, "")

        }


        txtSignup.setOnClickListener {

            passIntentToNextActivity(this, SignupActivity::class.java, "")

        }
    }

    private fun processError(msg: String?) {


    }

    private fun processLogin(model: LoginModel?) {


        if (model!!.statusCode == 200) {
         //   ToastMsg(model.message.toString())

            sharePref.saveString(Constant.TOKEN, model.data!!.token)
            sharePref.saveString(Constant.USERNAME, model.data!!.user!!.name.toString())
            sharePref.saveString(Constant.USERID, model.data!!.user!!.id?.toString())

            sharePref.saveString(Constant.USERTYPE, "Guest")

            passIntentToNextActivity(this, DashboardActivity::class.java, "")
        } else {

            ToastMsg(model.message.toString())

        }

    }
}