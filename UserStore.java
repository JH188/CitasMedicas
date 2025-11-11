// app/src/main/java/com/example/citasmedicas/UserStore.java
package com.example.citasmedicas;

import android.content.Context;
import android.content.SharedPreferences;

public class UserStore {

    private static final String PREF = "users_db";
    private static final String KEY_CURRENT_DNI = "current_user_dni";   // sesión

    private static SharedPreferences prefs(Context ctx) {
        return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    // ----- claves por usuario (DNI = id) -----
    private static String kName(String dni)  { return "name_"  + dni; }
    private static String kPass(String dni)  { return "pass_"  + dni; }

    // ===== CRUD USUARIO =====
    public static boolean userExists(Context ctx, String dni) {
        return prefs(ctx).contains(kName(dni)) && prefs(ctx).contains(kPass(dni));
    }

    public static void registerUser(Context ctx, String dni, String nombre, String password) {
        prefs(ctx).edit()
                .putString(kName(dni), nombre)
                .putString(kPass(dni), password)
                .apply();
    }

    public static boolean validate(Context ctx, String dni, String password) {
        String saved = prefs(ctx).getString(kPass(dni), null);
        return saved != null && saved.equals(password);
    }

    public static String getName(Context ctx, String dni) {
        return prefs(ctx).getString(kName(dni), "");
    }

    public static void setName(Context ctx, String dni, String nombre) {
        prefs(ctx).edit().putString(kName(dni), nombre).apply();
    }

    public static void setPassword(Context ctx, String dni, String password) {
        prefs(ctx).edit().putString(kPass(dni), password).apply();
    }

    public static void deleteUser(Context ctx, String dni) {
        prefs(ctx).edit()
                .remove(kName(dni))
                .remove(kPass(dni))
                .apply();
        // si borras tu cuenta y eras el usuario actual, limpia sesión
        String current = getCurrentUserDni(ctx);
        if (current != null && current.equals(dni)) {
            clearSession(ctx);
        }
    }

    // ===== SESIÓN PERSISTENTE =====
    public static void setSession(Context ctx, String dni) {
        prefs(ctx).edit().putString(KEY_CURRENT_DNI, dni).apply();
    }

    public static String getCurrentUserDni(Context ctx) {
        return prefs(ctx).getString(KEY_CURRENT_DNI, null);
    }

    public static boolean hasSession(Context ctx) {
        return getCurrentUserDni(ctx) != null && userExists(ctx, getCurrentUserDni(ctx));
    }

    public static void clearSession(Context ctx) {
        prefs(ctx).edit().remove(KEY_CURRENT_DNI).apply();
    }
}
