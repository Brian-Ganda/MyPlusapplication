package com.brians.myplus.Models

class Profile{

    var profilePic: String = ""
    var name: String = ""
    var email: String = ""
    var phone: String = ""
    var country: String = ""


    constructor(profilePic:String, name:String,email:String, phone: String,country:String){
        this.profilePic = profilePic
        this.name = name
        this.email = email
        this.phone = phone
        this.country = country
    }

}