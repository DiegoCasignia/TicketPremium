package com.monster.util;

import android.app.AlertDialog;
import android.content.Context;

public class DialogUtils {
    
    public static void showInfo(Context context, String titulo, String mensaje) {
        new AlertDialog.Builder(context)
            .setTitle(titulo)
            .setMessage(mensaje)
            .setPositiveButton("OK", null)
            .show();
    }
    
    public static void showError(Context context, String mensaje) {
        new AlertDialog.Builder(context)
            .setTitle("Error")
            .setMessage(mensaje)
            .setPositiveButton("OK", null)
            .setIcon(android.R.drawable.ic_dialog_alert)
            .show();
    }
    
    public static void showSuccess(Context context, String mensaje) {
        new AlertDialog.Builder(context)
            .setTitle("Éxito")
            .setMessage(mensaje)
            .setPositiveButton("OK", null)
            .setIcon(android.R.drawable.ic_dialog_info)
            .show();
    }
}