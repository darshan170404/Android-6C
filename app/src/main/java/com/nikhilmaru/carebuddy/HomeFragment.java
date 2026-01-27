package com.nikhilmaru.carebuddy;

import android.content.Intent;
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
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class HomeFragment extends Fragment {

    private RecyclerView rvMedicines;
    private MedicineAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        rvMedicines = view.findViewById(R.id.rvMedicines);
        rvMedicines.setLayoutManager(new LinearLayoutManager(getContext()));

        MaterialCardView cardCalendar = view.findViewById(R.id.cardCalendar);
        MaterialCardView cardEmergency = view.findViewById(R.id.cardEmergency);

        cardCalendar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), CalendarActivity.class));
            }
        });

        cardEmergency.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), EmergencyActivity.class));
            }
        });

        FloatingActionButton fab = view.findViewById(R.id.fabAddMedicine);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), AddMedicineActivity.class));
            }
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadMedicines();
    }

    private void loadMedicines() {
        final ArrayList<Medicine> medicineList = MedicineManager.getMedicines(getContext());
        adapter = new MedicineAdapter(medicineList, new MedicineAdapter.OnItemDeleteListener() {
            @Override
            public void onDelete(int position) {
                MedicineManager.deleteMedicine(getContext(), position);
                // Reload list to refresh UI
                loadMedicines();
                Toast.makeText(getContext(), "Medicine Removed", Toast.LENGTH_SHORT).show();
            }
        });
        rvMedicines.setAdapter(adapter);
    }
}
