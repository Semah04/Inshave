package com.example.inshave.adapters;


import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.inshave.R;
import com.example.inshave.database.DBHelper;
import com.example.inshave.databinding.SingleItemEventsBinding;
import com.example.inshave.entities.AppService;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EventsAdapter extends RecyclerView.Adapter<EventsAdapter.EventsHolder>  {

    private Context context;
    private List<AppService> appServiceList;
    private ExecutorService executorService; // Executor for background tasks

    public EventsAdapter(List<AppService> appServiceList , Context context) {
        this.appServiceList = appServiceList;
        this.context = context ;
        executorService = Executors.newSingleThreadExecutor(); // Single thread executor for background tasks
    }


    @Override
    public EventsHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        SingleItemEventsBinding binding = SingleItemEventsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new EventsHolder(binding);
    }

    public   Drawable getDrawable(String name) {

        int resourceId = this.context.getResources().getIdentifier(name, "drawable", context.getPackageName());
        return context.getResources().getDrawable(resourceId);
    }
    @Override
    public void onBindViewHolder(EventsHolder holder,
                                 @SuppressLint("RecyclerView") int position) {
        AppService event = appServiceList.get(position);
        holder.binding.eventTitle.setText(event.getTitle());
        holder.binding.eventDescription.setText(event.getDescription());

        holder.binding.eventImage.setImageDrawable(getDrawable(event.getImageRes()));

        holder.binding.btnAddBookmark.setOnClickListener(v -> {
            executorService.execute(new Runnable() {
                @Override
                public void run() {
                        AppService service = appServiceList.get(position);
                    DBHelper dbHelper = new DBHelper(context);
                    dbHelper.addToFav(1, service.getId());
                 }
            });
        });
    }



    @Override
    public int getItemCount() {
        return appServiceList.size();
    }

    public class EventsHolder extends RecyclerView.ViewHolder {
        public SingleItemEventsBinding binding;

        public EventsHolder(SingleItemEventsBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
