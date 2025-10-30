package com.example.scrollablelist

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class places(
    @StringRes val stringResourceId: Int,
    @DrawableRes val imageResourceId: Int
)
