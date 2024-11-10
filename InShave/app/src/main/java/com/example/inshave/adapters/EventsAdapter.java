package com.example.inshave.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.inshave.database.AppDatabase1;
import com.example.inshave.databinding.SingleItemEventsBinding;
import com.example.inshave.entities.Events;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EventsAdapter extends RecyclerView.Adapter<EventsAdapter.EventsHolder> {

    private List<Events> eventsList;
    private ExecutorService executorService; // Executor for background tasks

    public EventsAdapter(List<Events> eventsList) {
        this.eventsList = eventsList;
        executorService = Executors.newSingleThreadExecutor(); // Single thread executor for background tasks
    }

    @Override
    public EventsHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        SingleItemEventsBinding binding = SingleItemEventsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new EventsHolder(binding);
    }

    @Override
    public void onBindViewHolder(EventsHolder holder, int position) {
        Events event = eventsList.get(position);
        holder.binding.eventTitle.setText(event.getTitle());
        holder.binding.eventDescription.setText(event.getDescription());
        holder.binding.eventImage.setImageResource(event.getImageRes());

        holder.binding.btnAddBookmark.setOnClickListener(v -> {
            executorService.execute(new Runnable() {
                @Override
                public void run() {
                    // Perform database operation on background thread
                    if (AppDatabase1.getInstance(holder.itemView.getContext()).eventDao().getFindEventById(event.getId()) == null) {
                        AppDatabase1.getInstance(holder.itemView.getContext()).eventDao().insertEvent(event);
                        Snackbar.make(holder.itemView, "This event is added in bookmark!", Snackbar.LENGTH_SHORT).show();
                    } else {
                        // Display Snackbar on the main thread
                        holder.itemView.post(new Runnable() {
                            @Override
                            public void run() {
                                Snackbar.make(holder.itemView, "This event is already in bookmark!", Snackbar.LENGTH_SHORT).show();
                            }
                        });
                    }
                }
            });
        });
    }

    @Override
    public int getItemCount() {
        return eventsList.size();
    }

    public class EventsHolder extends RecyclerView.ViewHolder {
        public SingleItemEventsBinding binding;

        public EventsHolder(SingleItemEventsBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
