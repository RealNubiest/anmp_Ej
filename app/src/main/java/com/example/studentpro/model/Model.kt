package com.example.studentpro.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Student(
    var id: String,
    @SerializedName("student_name")
    var name: String,
    @SerializedName("birth_of_date")
    var bod:String,
    var Phone:String,
    @SerializedName("photo_url")
    var photoUrl:String
): Serializable