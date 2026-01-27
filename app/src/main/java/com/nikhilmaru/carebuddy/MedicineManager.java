package com.nikhilmaru.carebuddy;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;

public class MedicineManager {
    private static final String PREF_NAME = "MedicinePrefs";
    private static final String KEY_MEDICINES = "Medicines";

    public static void saveMedicine(Context context, Medicine medicine) {
        ArrayList<Medicine> list = getMedicines(context);
        list.add(medicine);
        saveList(context, list);
    }

    public static void deleteMedicine(Context context, int index) {
        ArrayList<Medicine> list = getMedicines(context);
        if (index >= 0 && index < list.size()) {
            list.remove(index);
            saveList(context, list);
        }
    }

    public static ArrayList<Medicine> getMedicines(Context context) {
        ArrayList<Medicine> list = new ArrayList<>();
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_MEDICINES, null);

        if (json != null) {
            try {
                JSONArray array = new JSONArray(json);
                for (int i = 0; i < array.length(); i++) {
                    JSONObject obj = array.getJSONObject(i);
                    String name = obj.getString("name");
                    String time = obj.getString("time");
                    String dosage = obj.getString("dosage");
                    String frequency = obj.optString("frequency", "Daily");
                    list.add(new Medicine(name, time, dosage, frequency));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    private static void saveList(Context context, ArrayList<Medicine> list) {
        JSONArray array = new JSONArray();
        for (Medicine m : list) {
            JSONObject obj = new JSONObject();
            try {
                obj.put("name", m.getName());
                obj.put("time", m.getTime());
                obj.put("dosage", m.getDosage());
                obj.put("frequency", m.getFrequency());
                array.put(obj);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_MEDICINES, array.toString()).apply();
    }
}
