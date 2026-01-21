package com.brians.myplus.data

import android.app.ProgressDialog
import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.brians.myplus.Models.User
import com.brians.myplus.ui.theme.navigation.HOME_SCREEN_URL
import com.brians.myplus.ui.theme.navigation.LOGIN_URL
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class AuthViewModel (var navController: NavHostController, var context: Context){

    //    the variable that controls the authentication is as follows;
    val mAuth: FirebaseAuth
    val progress: ProgressDialog

    init{
        mAuth = FirebaseAuth.getInstance()
        progress = ProgressDialog(context)
        progress.setTitle("Loading")
        progress.setMessage("Please wait...")
    }

    fun register(name: String, email: String, password: String){
        progress.show()
        mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener {
            var userId = mAuth.currentUser!!.uid
//            proceed to store the data to the database
            var user = User(name, email, password, userId)
            var userRef = FirebaseDatabase.getInstance().getReference().child("Users/$userId")
            userRef.setValue(user).addOnCompleteListener {
                progress.dismiss()
                if (it.isSuccessful){
                    Toast.makeText(context, "$name registered successfully", Toast.LENGTH_SHORT).show()

                }else{
                    Toast.makeText(context, "User registration failed", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    fun login (email: String, password: String){

        progress.show()
        mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener {
            progress.dismiss()
            if (it.isSuccessful){
                Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
                navController.navigate(HOME_SCREEN_URL)
            }else{
                Toast.makeText(context, "Login failed", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun logout(){
        mAuth.signOut()
        navController.navigate(LOGIN_URL)
    }

    fun isLoggedIn(): Boolean{
        return mAuth.currentUser!= null
    }

}

