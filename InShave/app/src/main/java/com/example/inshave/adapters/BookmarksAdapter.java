package com.example.inshave.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.example.inshave.database.AppDatabase1;
import com.example.inshave.databinding.SingleItemBookmarkBinding;
import com.example.inshave.entities.Events;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BookmarksAdapter extends RecyclerView.Adapter<BookmarksAdapter.BookmarksHolder> {

    private List<Events> eventsList;
    private ExecutorService executorService; // Executor to handle background tasks

    public BookmarksAdapter(List<Events> eventsList) {
        this.eventsList = eventsList;
        executorService = Executors.newSingleThreadExecutor(); // Executor service for background tasks
    }

    @Override
    public BookmarksHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        SingleItemBookmarkBinding binding = SingleItemBookmarkBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new BookmarksHolder(binding);
    }

    @Override
    public void onBindViewHolder(BookmarksHolder holder, int position) {
        Events event = eventsList.get(position);
        holder.binding.eventTitle.setText(event.getTitle());
        holder.binding.eventDescription.setText(event.getDescription());
        holder.binding.eventImage.setImageResource(event.getImageRes());

        holder.binding.btnRemoveBookmark.setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition(); // Use getAdapterPosition instead of position

            // If the position is valid (not RecyclerView.INVALID_POSITION)
            if (currentPosition != RecyclerView.NO_POSITION) {
                // Remove event in background
                executorService.execute(new Runnable() {
                    @Override
                    public void run() {
                        // Perform database operation off the main thread
                        AppDatabase1.getInstance(holder.itemView.getContext()).eventDao().deleteEvent(event);

                        // Update the list and notify the adapter in the main thread
                        holder.itemView.post(new Runnable() {
                            @Override
                            public void run() {
                                eventsList.remove(currentPosition); // Use currentPosition here
                                notifyItemRemoved(currentPosition);
                            }
                        });
                    }
                });
            }
        });
    }

    @Override
    public int getItemCount() {
        return eventsList.size();
    }

    public class BookmarksHolder extends RecyclerView.ViewHolder {
        private final SingleItemBookmarkBinding binding;

        public BookmarksHolder(SingleItemBookmarkBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
