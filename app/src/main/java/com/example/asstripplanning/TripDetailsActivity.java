package com.example.asstripplanning;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class TripDetailsActivity extends AppCompatActivity {

    private CountryTripStorage storage;
    private CountryTrip currentTrip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);


        storage = new CountryTripStorage(this);

        String tripId = getIntent().getStringExtra("tripId");
        currentTrip = storage.getTripById(tripId);

        TextView tvCountryTitle = findViewById(R.id.tvCountryTitle);
        TextView tvRoute = findViewById(R.id.tvRoute);
        TextView tvDateType = findViewById(R.id.tvDateType);
        TextView tvFlags = findViewById(R.id.tvFlags);
        TextView tvPrice = findViewById(R.id.tvPriceDetails);
        TextView tvNotes = findViewById(R.id.tvNotesDetails);
        Button btnEdit = findViewById(R.id.btnEditTrip);
        Button btnDelete = findViewById(R.id.btnDeleteTrip);

        if (currentTrip != null) {
            tvCountryTitle.setText(currentTrip.getCountryName());
            tvRoute.setText(" Route " + currentTrip.getFromCity()
                    + " - " + currentTrip.getToCity());
            tvDateType.setText("Date: " + currentTrip.getTravelDate()
                    + " • " + currentTrip.getTravelType());

            String flags = "";
            if (currentTrip.isRoundTrip()) flags += "Round trip  ";
            if (currentTrip.isIncludeHotel()) flags += "Hotel included";
            tvFlags.setText(flags);

            tvPrice.setText("Price: " + currentTrip.getPrice() + " $");
            tvNotes.setText("Notes: " + currentTrip.getNotes());
        }

        btnEdit.setOnClickListener(v -> {
            Intent i = new Intent(TripDetailsActivity.this, EditTripActivity.class);
            i.putExtra("mode", "edit");
            i.putExtra("tripId", currentTrip.getId());
            startActivity(i);
        });

        btnDelete.setOnClickListener(v -> {
            storage.deleteTrip(currentTrip.getId());
            finish(); // لما نرجع للMain رح تعمل onResume وتحدّث القائمة
        });
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

    }


}
