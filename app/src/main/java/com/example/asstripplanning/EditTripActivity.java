package com.example.asstripplanning;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class EditTripActivity extends AppCompatActivity {

    private CountryTripStorage storage;
    private CountryTrip currTrip;
    private String mode; // "add" || "edit"

    private EditText etCounName, etFromCity, etToCity, etTravelDate, etPrice, etNotes;
    private RadioGroup rgTravType;
    private CheckBox cbRouTrip;
    private Switch sIncHotel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_trip);

        storage = new CountryTripStorage(this);

        etCounName = findViewById(R.id.etCountryName);
        etFromCity = findViewById(R.id.etFromCity);
        etToCity = findViewById(R.id.etToCity);
        etTravelDate = findViewById(R.id.etTravelDate);
        etPrice = findViewById(R.id.etPrice);
        etNotes = findViewById(R.id.etNotes);
        rgTravType = findViewById(R.id.rgTravelType);
        cbRouTrip = findViewById(R.id.cbRoundTrip);
        sIncHotel = findViewById(R.id.swIncludeHotel);
        Button btnSave = findViewById(R.id.btnSaveTrip);

        mode = getIntent().getStringExtra("mode");
        String tripId = getIntent().getStringExtra("tripId");

        if ("edit".equals(mode) && tripId != null) {
            currTrip = storage.getTripById(tripId);
        } else {
            currTrip = storage.createEmptyTrip();
            mode = "add";
        }

        // Fill in the data in case of modification.
        if (currTrip != null) {
            etCounName.setText(currTrip.getCountryName());
            etFromCity.setText(currTrip.getFromCity());
            etToCity.setText(currTrip.getToCity());
            etTravelDate.setText(currTrip.getTravelDate());
            etNotes.setText(currTrip.getNotes());

            etPrice.setText(currTrip.getPrice() == 0.0 ? "" : String.valueOf(currTrip.getPrice()));

            // Travell Type choices.
            String type = currTrip.getTravelType();
            if ("Bus".equals(type)) {
                rgTravType.check(R.id.rbBus);
            } else if ("Train".equals(type)) {
                rgTravType.check(R.id.rbTrain);
            } else {
                rgTravType.check(R.id.rbPlane);
            }

            cbRouTrip.setChecked(currTrip.isRoundTrip());
            sIncHotel.setChecked(currTrip.isIncludeHotel());
        }

        // DatePicker.
        etTravelDate.setOnClickListener(v -> {
            final Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dialog = new DatePickerDialog(
                    EditTripActivity.this,
                    (view, y, m, d) -> {
                        String date = y + "-" + (m + 1) + "-" + d;
                        etTravelDate.setText(date);
                    },
                    year, month, day
            );
            dialog.show();
        });

        btnSave.setOnClickListener(v -> {
            String countryName = etCounName.getText().toString().trim();
            String fromCity = etFromCity.getText().toString().trim();
            String toCity = etToCity.getText().toString().trim();
            String travelDate = etTravelDate.getText().toString().trim();
            String notes = etNotes.getText().toString().trim();

            String priceStr = etPrice.getText().toString().trim();
            double price = 0.0;
            if (!priceStr.isEmpty()) {
                try {
                    price = Double.parseDouble(priceStr);
                } catch (NumberFormatException e) {
                    price = 0.0;
                }
            }

            // Travell type from RadioGroup
            String travelT = "Plane";
            int checkedId = rgTravType.getCheckedRadioButtonId();
            if (checkedId != -1) {
                RadioButton rb = findViewById(checkedId);
                travelT = rb.getText().toString();
            }

            boolean roundTrip = cbRouTrip.isChecked();
            boolean includeHotel = sIncHotel.isChecked();

            // Update currentTrip
            currTrip.setCountryName(countryName);
            currTrip.setFromCity(fromCity);
            currTrip.setToCity(toCity);
            currTrip.setTravelDate(travelDate);
            currTrip.setTravelType(travelT);
            currTrip.setRoundTrip(roundTrip);
            currTrip.setIncludeHotel(includeHotel);
            currTrip.setPrice(price);
            currTrip.setNotes(notes);

            if ("edit".equals(mode)) {
                storage.updateTrip(currTrip);
            } else {
                storage.addTrip(currTrip);
            }

            setResult(RESULT_OK);
            finish();
        });
    }
}
