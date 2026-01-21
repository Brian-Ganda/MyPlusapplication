package com.brians.myplus.Models



class Donations {
    var selectedProject: String = ""
    var donationAmount: String = ""
    var cardNumber: String = ""
    var cvv: String = ""
    var expiryDate: String = ""


    constructor(selectedProject:String, donationAmount:String, cvv:String, cardNumber: String,expiryDate: String){
        this.selectedProject = selectedProject
        this.donationAmount = donationAmount
        this.cardNumber = cardNumber
        this.cvv = cvv
        this.expiryDate = expiryDate
    }

}



















































































































