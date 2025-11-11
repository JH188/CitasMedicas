// app/src/main/java/com/example/citasmedicas/AppointmentStore.java
package com.example.citasmedicas;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class AppointmentStore {
    private static final String PREF = "appointments_db";

    private static SharedPreferences prefs(Context ctx) {
        return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    private static String keyList(String dni) { return "list_" + dni; }

    public static void add(Context ctx, String dni, Appointment a) {
        try {
            JSONArray arr = getArray(ctx, dni);
            arr.put(a.toJson());
            prefs(ctx).edit().putString(keyList(dni), arr.toString()).apply();
        } catch (JSONException ignored) {}
    }

    public static ArrayList<Appointment> getAll(Context ctx, String dni) {
        ArrayList<Appointment> out = new ArrayList<>();
        try {
            JSONArray arr = getArray(ctx, dni);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                out.add(Appointment.fromJson(o));
            }
        } catch (JSONException ignored) {}
        return out;
    }

    /** Reemplaza la última cita guardada del usuario por una nueva (para reprogramar). */
    public static void replaceLast(Context ctx, String dni, Appointment newAppt) {
        try {
            org.json.JSONArray arr = getArray(ctx, dni);
            if (arr.length() == 0) return;
            arr.put(arr.length() - 1, newAppt.toJson());
            prefs(ctx).edit().putString(keyList(dni), arr.toString()).apply();
        } catch (org.json.JSONException ignored) {}
    }


    private static JSONArray getArray(Context ctx, String dni) {
        String raw = prefs(ctx).getString(keyList(dni), "[]");
        try {
            return new JSONArray(raw);
        } catch (JSONException e) {
            return new JSONArray();
        }
    }

    public static void clear(Context ctx, String dni) {
        prefs(ctx).edit().remove(keyList(dni)).apply();
    }
}
