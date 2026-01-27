package com.nikhilmaru.carebuddy;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class HistoryFragment extends Fragment {

    private RecyclerView rvHistory;
    private MedicineAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false);

        rvHistory = view.findViewById(R.id.rvHistory);
        rvHistory.setLayoutManager(new LinearLayoutManager(getContext()));

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadHistory();
    }

    private void loadHistory() {
        ArrayList<Medicine> medicineList = MedicineManager.getMedicines(getContext());

        // Pass a listener to enable the delete button
        adapter = new MedicineAdapter(medicineList, new MedicineAdapter.OnItemDeleteListener() {
            @Override
            public void onDelete(int position) {
                MedicineManager.deleteMedicine(getContext(), position);
                loadHistory(); // Refresh to show item removed
                Toast.makeText(getContext(), "Medicine Deleted from History", Toast.LENGTH_SHORT).show();
            }
        });
        rvHistory.setAdapter(adapter);
    }
}
