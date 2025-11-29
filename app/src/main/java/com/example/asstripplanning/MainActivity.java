package com.example.asstripplanning;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity implements CountryAdapter.OnCountryClickListener {

    private static final String TAG = "MainLifecycle";

    private CountryTripStorage storage;
    private CountryAdapter adapter;

    public static final int REQ_ADD_EDIT = 101;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate");
        setContentView(R.layout.activity_main);

        storage = new CountryTripStorage(this);

        RecyclerView rv = findViewById(R.id.rvCountries);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CountryAdapter(this);
        rv.setAdapter(adapter);

        List<CountryTrip> trips = storage.loadTrips();
        adapter.setTrips(trips);

        EditText etSearch = findViewById(R.id.etSearchCountry);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        FloatingActionButton fab = findViewById(R.id.fabAddTrip);
        fab.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, EditTripActivity.class);
            i.putExtra("mode", "add");
            startActivityForResult(i, REQ_ADD_EDIT);
        });
    }

    @Override protected void onStart()  { super.onStart();  Log.d(TAG, "onStart"); }
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
        // نرجع نحمّل الرحلات من التخزين كل ما نرجع للشاشة
        if (storage != null && adapter != null) {
            adapter.setTrips(storage.loadTrips());
        }
    }
    @Override protected void onPause()  { super.onPause();  Log.d(TAG, "onPause"); }
    @Override protected void onStop()   { super.onStop();   Log.d(TAG, "onStop"); }
    @Override protected void onDestroy(){ super.onDestroy();Log.d(TAG, "onDestroy"); }

    @Override
    public void onCountryClick(CountryTrip trip) {
        Intent i = new Intent(this, TripDetailsActivity.class);
        i.putExtra("tripId", trip.getId());
        startActivity(i); // مش محتاجين result هون لأن onResume بتعمل refresh
    }


    @Override
    public void onCountryLongClick(CountryTrip trip) {
        storage.deleteTrip(trip.getId());
        adapter.setTrips(storage.loadTrips());
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_ADD_EDIT && resultCode == RESULT_OK) {
            adapter.setTrips(storage.loadTrips());
        }
    }
}
