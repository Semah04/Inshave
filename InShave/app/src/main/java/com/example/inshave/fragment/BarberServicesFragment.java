package com.example.inshave.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.inshave.adapters.EventsAdapter;
import com.example.inshave.database.DBHelper;
import com.example.inshave.database.DBUser;
import com.example.inshave.databinding.FragmentEventsBinding;
import com.example.inshave.entities.AppService;
import com.example.inshave.entities.User;

import java.util.List;

public class BarberServicesFragment extends Fragment {

    private FragmentEventsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentEventsBinding.inflate(inflater, container, false);
        DBHelper dbHelper = new DBHelper(getContext());
        List<AppService> services = dbHelper.getAllServices();
        binding.rvEvents.setAdapter(new EventsAdapter(services, getContext()));
        binding.rvEvents.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false));

        return binding.getRoot();
    }


}