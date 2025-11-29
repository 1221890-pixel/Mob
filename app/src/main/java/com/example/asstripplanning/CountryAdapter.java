package com.example.asstripplanning;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CountryAdapter extends RecyclerView.Adapter<CountryAdapter.CountryViewHolder> {

    public interface OnCountryClickListener {
        void onCountryClick(CountryTrip trip);      // Open details.
        void onCountryLongClick(CountryTrip trip);  // Delete
    }

    private List<CountryTrip> fullList = new ArrayList<>();
    private List<CountryTrip> filteredList = new ArrayList<>();
    private OnCountryClickListener listener;

    public CountryAdapter(OnCountryClickListener listener) {
        this.listener = listener;
    }

    public void setTrips(List<CountryTrip> trips) {
        fullList.clear();
        fullList.addAll(trips);
        filter("");
    }

    public void filter(String query) {
        filteredList.clear();
        if (query == null || query.trim().isEmpty()) {
            filteredList.addAll(fullList);
        } else {
            String q = query.toLowerCase();
            for (CountryTrip t : fullList) {
                if (t.getCountryName().toLowerCase().contains(q)
                        || t.getFromCity().toLowerCase().contains(q)
                        || t.getToCity().toLowerCase().contains(q)) {
                    filteredList.add(t);
                }
            }
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CountryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.country_item_row, parent, false);
        return new CountryViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CountryViewHolder holder, int position) {
        holder.bind(filteredList.get(position));
    }

    @Override
    public int getItemCount() {
        return filteredList.size();
    }

    class CountryViewHolder extends RecyclerView.ViewHolder {

        TextView tvCountryName, tvShortInfo;

        public CountryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCountryName = itemView.findViewById(R.id.tvCountryName);
            tvShortInfo = itemView.findViewById(R.id.tvShortInfo);
        }

        public void bind(CountryTrip trip) {
            tvCountryName.setText(trip.getCountryName());
            String shortInfo = "From: " + trip.getFromCity()
                    + " • To: " + trip.getToCity()
                    + " • " + trip.getPrice() + " $";
            tvShortInfo.setText(shortInfo);

            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onCountryClick(trip);
            });

            itemView.setOnLongClickListener(v -> {
                if (listener != null) listener.onCountryLongClick(trip);
                return true;
            });
        }
    }
}
