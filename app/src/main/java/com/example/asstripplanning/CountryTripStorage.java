package com.example.asstripplanning;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CountryTripStorage {

    private static final String PREF_NAME = "trip_planning_data";
    private static final String KEY_TRIPS_JSON = "trips_json";

    private final SharedPreferences prefs;

    public CountryTripStorage(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    // Create a new empty journey that we use when adding
    public CountryTrip createEmptyTrip() {
        return new CountryTrip(
                UUID.randomUUID().toString(),
                "",
                "",
                "",
                "",
                "Plane",
                false,
                false,
                0.0,
                ""
        );
    }

    // Read all trips
    public List<CountryTrip> loadTrips() {
        List<CountryTrip> trips = new ArrayList<>();
        String json = prefs.getString(KEY_TRIPS_JSON, null);
        if (json == null || json.isEmpty()) {
            return trips;
        }

        try {
            JSONArray arr = new JSONArray(json);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                CountryTrip t = new CountryTrip(
                        o.getString("id"),
                        o.getString("countryName"),
                        o.getString("fromCity"),
                        o.getString("toCity"),
                        o.getString("travelDate"),
                        o.getString("travelType"),
                        o.getBoolean("roundTrip"),
                        o.getBoolean("includeHotel"),
                        o.getDouble("price"),
                        o.getString("notes")
                );
                trips.add(t);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return trips;
    }

    // Save all trips
    private void saveTrips(List<CountryTrip> trips) {
        JSONArray arr = new JSONArray();
        try {
            for (CountryTrip t : trips) {
                JSONObject o = new JSONObject();
                o.put("id", t.getId());
                o.put("countryName", t.getCountryName());
                o.put("fromCity", t.getFromCity());
                o.put("toCity", t.getToCity());
                o.put("travelDate", t.getTravelDate());
                o.put("travelType", t.getTravelType());
                o.put("roundTrip", t.isRoundTrip());
                o.put("includeHotel", t.isIncludeHotel());
                o.put("price", t.getPrice());
                o.put("notes", t.getNotes());
                arr.put(o);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        prefs.edit().putString(KEY_TRIPS_JSON, arr.toString()).apply();
    }

    public void addTrip(CountryTrip trip) {
        List<CountryTrip> trips = loadTrips();
        trips.add(trip);
        saveTrips(trips);
    }

    public void updateTrip(CountryTrip updated) {
        List<CountryTrip> trips = loadTrips();
        for (int i = 0; i < trips.size(); i++) {
            if (trips.get(i).getId().equals(updated.getId())) {
                trips.set(i, updated);
                break;
            }
        }
        saveTrips(trips);
    }

    public void deleteTrip(String id) {
        List<CountryTrip> trips = loadTrips();
        for (int i = 0; i < trips.size(); i++) {
            if (trips.get(i).getId().equals(id)) {
                trips.remove(i);
                break;
            }
        }
        saveTrips(trips);
    }

    public CountryTrip getTripById(String id) {
        List<CountryTrip> trips = loadTrips();
        for (CountryTrip t : trips) {
            if (t.getId().equals(id)) return t;
        }
        return null;
    }
}

