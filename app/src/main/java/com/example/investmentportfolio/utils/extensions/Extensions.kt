package com.example.investmentportfolio.utils.extensions

import android.os.SystemClock
import android.view.View

fun View.setOnSingleClickListener(
    interval: Long = 1000L,
    onClick: (View) -> Unit
) {
    var lastClickTime = 0L

    setOnClickListener { view ->
        val currentTime = SystemClock.elapsedRealtime()
        if (currentTime - lastClickTime >= interval) {
            lastClickTime = currentTime
            onClick(view)
        }
    }
}