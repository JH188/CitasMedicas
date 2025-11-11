package com.example.citasmedicas;

import org.json.JSONException;
import org.json.JSONObject;

public class Appointment {
    public String doctor;
    public String especialidad;
    public String experiencia;   // ej: "10 AÑOS"
    public String fechaIso;      // ej: "2025-06-18"
    public String imagen;        // nombre del drawable: "doctor1"

    public Appointment(String doctor, String especialidad, String experiencia,
                       String fechaIso, String imagen) {
        this.doctor = doctor;
        this.especialidad = especialidad;
        this.experiencia = experiencia;
        this.fechaIso = fechaIso;
        this.imagen = imagen;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("doctor", doctor);
        o.put("especialidad", especialidad);
        o.put("experiencia", experiencia);
        o.put("fechaIso", fechaIso);
        o.put("imagen", imagen);
        return o;
    }

    public static Appointment fromJson(JSONObject o) throws JSONException {
        return new Appointment(
                o.optString("doctor",""),
                o.optString("especialidad",""),
                o.optString("experiencia",""),
                o.optString("fechaIso",""),
                o.optString("imagen","doctor1")
        );
    }
}
