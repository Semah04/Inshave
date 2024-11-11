package com.example.inshave.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.inshave.adapters.EventsAdapter;
import com.example.inshave.database.DBHelper;
import com.example.inshave.databinding.FragmentProfileBinding;
import com.example.inshave.entities.AppService;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Favorites extends Fragment {

    private FragmentProfileBinding binding;
    private ExecutorService executorService;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        DBHelper dbHelper = new DBHelper(getContext());
        List<AppService> services = dbHelper.getUserFavorites(1);
        binding.favRV.setAdapter(new EventsAdapter(services, getContext()));
        binding.favRV.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false));

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (executorService != null && !executorService.isShutdown()) {
            executorService.shutdown(); // Shutdown the executor to release resources
        }
    }
}
