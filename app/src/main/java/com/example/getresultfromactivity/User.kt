package com.example.getresultfromactivity

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    val lastName: String,
    val firstName: String,
    val middleName: String
) : Parcelable