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
import com.example.inshave.R;

import com.example.inshave.adapters.EventsAdapter;
import com.example.inshave.databinding.FragmentEventsBinding;
import com.example.inshave.entities.Events;

import java.util.ArrayList;
import java.util.List;

public class BarberServicesFragment extends Fragment {

    private FragmentEventsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentEventsBinding.inflate(inflater, container, false);

        binding.rvEvents.setAdapter(new EventsAdapter(getListEvents(requireContext())));
        binding.rvEvents.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false));

        return binding.getRoot();
    }

    private List<Events> getListEvents(Context context) {
        List<Events> eventsList = new ArrayList<>();
        eventsList.add(new Events(1, R.drawable.ic_service1, context.getString(R.string.service1), context.getString(R.string.eventDate1)));
        eventsList.add(new Events(2, R.drawable.ic_service2, context.getString(R.string.service2), context.getString(R.string.eventDate2)));
        eventsList.add(new Events(3, R.drawable.ic_service3, context.getString(R.string.service3), context.getString(R.string.eventDate3)));
        eventsList.add(new Events(4, R.drawable.ic_service4, context.getString(R.string.service4), context.getString(R.string.eventDate4)));
        eventsList.add(new Events(5, R.drawable.ic_event1, context.getString(R.string.service1), context.getString(R.string.eventDate1)));
        eventsList.add(new Events(6, R.drawable.ic_event2, context.getString(R.string.service1), context.getString(R.string.eventDate2)));
        eventsList.add(new Events(7, R.drawable.ic_event3, context.getString(R.string.service1), context.getString(R.string.eventDate3)));
        eventsList.add(new Events(8, R.drawable.ic_event4, context.getString(R.string.service1), context.getString(R.string.eventDate4)));

        return eventsList;
    }
}
