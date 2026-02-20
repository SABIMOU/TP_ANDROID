package fr.mastersid.stackoverflow.util

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper

/**
 * TP5/TP6 : Extension de Context pour obtenir l'Activity parente
 * Nécessaire pour shouldShowRequestPermissionRationale
 */
fun Context.getActivity(): Activity {
    var currentContext = this
    while (currentContext is ContextWrapper) {
        if (currentContext is Activity) {
            return currentContext
        }
        currentContext = currentContext.baseContext
    }
    throw IllegalStateException("Permissions should be called in the context of an Activity")
}
