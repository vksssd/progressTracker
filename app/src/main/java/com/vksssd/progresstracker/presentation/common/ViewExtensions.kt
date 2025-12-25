package com.vksssd.progresstracker.presentation.common

import androidx.fragment.app.Fragment
import android.view.View
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar


fun View.visible(){
    visibility = View.VISIBLE
}

fun View.gone(){
    visibility = View.GONE
}

fun View.invisible(){
    visibility = View.INVISIBLE
}

fun View.isVisible() : Boolean = visibility == View.VISIBLE



fun Fragment.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    // Now this will correctly resolve to the Fragment's context
    Toast.makeText(requireContext(), message, duration).show()
}

fun Fragment.showSnackBar(
    message: String,
    duration: Int = Snackbar.LENGTH_SHORT,
    actionText: String? = null,
    action: (() -> Unit)? = null
) {
    // The 'view' property is available on AndroidX Fragments
    view?.let { view ->
        val snackbar = Snackbar.make(view, message, duration)
        if (actionText != null && action != null) {
            snackbar.setAction(actionText) { action() }
        }
        snackbar.show()
    }
}


inline fun View.doIfVisible(block: () -> Unit){
    if(isVisible()) block()
}
