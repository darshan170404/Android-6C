package com.nikhilmaru.carebuddy;

import android.content.Context;
import android.content.SharedPreferences;

public class UserManager {
    private static final String PREF_NAME = "UserPrefs";
    private static final String KEY_NAME = "Name";
    private static final String KEY_AGE = "Age";
    private static final String KEY_GENDER = "Gender";
    private static final String KEY_CONTACT = "Contact";

    private SharedPreferences prefs;

    public UserManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveUser(String name, String age, String gender, String contact) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_NAME, name);
        editor.putString(KEY_AGE, age);
        editor.putString(KEY_GENDER, gender);
        editor.putString(KEY_CONTACT, contact);
        editor.apply();
    }

    public String getName() {
        return prefs.getString(KEY_NAME, "User Name");
    }

    public String getAge() {
        return prefs.getString(KEY_AGE, "N/A");
    }

    public String getGender() {
        return prefs.getString(KEY_GENDER, "N/A");
    }

    public String getContact() {
        return prefs.getString(KEY_CONTACT, "N/A");
    }
}
