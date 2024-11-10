package com.example.inshave.fragment;

import android.os.Bundle;
import android.os.AsyncTask;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.inshave.adapters.BookmarksAdapter;
import com.example.inshave.database.AppDatabase1;
import com.example.inshave.databinding.FragmentProfileBinding;
import com.example.inshave.entities.Events;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private ExecutorService executorService;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);

        executorService = Executors.newSingleThreadExecutor(); // Creating a background thread for DB queries

        // Run the database query on a background thread
        executorService.execute(new Runnable() {
            @Override
            public void run() {
                List<Events> eventsList = AppDatabase1.getInstance(requireContext()).eventDao().getAllEvent();

                // Once data is fetched, update the RecyclerView on the main thread
                getActivity().runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        binding.rvBookmarks.setAdapter(new BookmarksAdapter(eventsList));
                        binding.rvBookmarks.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false));
                    }
                });
            }
        });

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
