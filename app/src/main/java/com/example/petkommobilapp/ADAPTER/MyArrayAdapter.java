package com.example.petkommobilapp.ADAPTER;

import android.content.Context;
import android.widget.ArrayAdapter;
import android.widget.Filter;

import java.util.ArrayList;
import java.util.List;

public class MyArrayAdapter extends ArrayAdapter<String> {
    private List<String> originalList; // Original list of items
    private List<String> filteredList; // Filtered list for display

    public MyArrayAdapter(Context context, int resource, List<String> items) {
        super(context, resource, items);
        this.originalList = new ArrayList<>(items);
        this.filteredList = new ArrayList<>(items);
    }

    @Override
    public int getCount() {
        return filteredList.size();
    }

    @Override
    public String getItem(int position) {
        return filteredList.get(position);
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                List<String> filteredResults = new ArrayList<>();

                if (constraint == null || constraint.length() == 0) {
                    // No filter applied, return original list
                    filteredResults.addAll(originalList);
                } else {
                    String filterPattern = constraint.toString().toLowerCase().trim();

                    for (String item : originalList) {
                        if (item.toLowerCase().contains(filterPattern)) {
                            filteredResults.add(item);
                        }
                    }
                }

                FilterResults results = new FilterResults();
                results.values = filteredResults;
                return results;
            }

            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                filteredList.clear();
                filteredList.addAll((List) results.values);
                notifyDataSetChanged(); // Notify the adapter of the data change
            }
        };
    }

    // Other necessary methods can go here
}
