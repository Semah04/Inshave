package com.example.inshave.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.inshave.database.DBHelper;
import com.example.inshave.databinding.SingleItemBookmarkBinding;
import com.example.inshave.entities.AppService;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BookmarksAdapter extends RecyclerView.Adapter<BookmarksAdapter.BookmarksHolder> {


    private Context context;
    private List<AppService> appServiceList;
    private ExecutorService executorService; // Executor for background tasks

    public BookmarksAdapter(List<AppService> appServiceList , Context context) {
        this.appServiceList = appServiceList;
        this.context = context ;
        executorService = Executors.newSingleThreadExecutor(); // Single thread executor for background tasks

    }


    public Drawable getDrawable(String name) {

        int resourceId = this.context.getResources().getIdentifier(name, "drawable", context.getPackageName());
        return context.getResources().getDrawable(resourceId);
    }


    @Override
    public BookmarksHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        SingleItemBookmarkBinding binding = SingleItemBookmarkBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new BookmarksHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull BookmarksHolder holder, @SuppressLint("RecyclerView") int position) {
        AppService event = appServiceList.get(position);
        holder.binding.eventTitle.setText(event.getTitle());
        holder.binding.eventDescription.setText(event.getDescription());

        holder.binding.eventImage.setImageDrawable(getDrawable(event.getImageRes()));

        holder.binding.btnRemoveBookmark.setOnClickListener(v -> {
            executorService.execute(new Runnable() {
                @Override
                public void run() {
                    AppService service = appServiceList.get(position);
                    DBHelper dbHelper = new DBHelper(context);
                    dbHelper.removeFav(service.getId());
                }
            });
        });
    }



    @Override
    public int getItemCount() {
        return appServiceList.size();
    }

    public class BookmarksHolder extends RecyclerView.ViewHolder {
        private final SingleItemBookmarkBinding binding;

        public BookmarksHolder(SingleItemBookmarkBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
