package com.example.inshave.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.inshave.database.DBHelper;
import com.example.inshave.databinding.SingleItemBookmarkBinding;
import com.example.inshave.entities.AppShop;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ShopAdapter extends RecyclerView.Adapter<ShopAdapter.ShopHolder> {


    private Context context;
    private List<AppShop> AppShopList;
    private ExecutorService executorService; // Executor for background tasks

    public ShopAdapter(List<AppShop> AppShopList , Context context) {
        this.AppShopList = AppShopList;
        this.context = context ;
        executorService = Executors.newSingleThreadExecutor(); // Single thread executor for background tasks
    }


    public Drawable getDrawable(String name) {

        int resourceId = this.context.getResources().getIdentifier(name, "drawable", context.getPackageName());
        return context.getResources().getDrawable(resourceId);
    }


    @NonNull
    @Override
    public ShopAdapter.ShopHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull ShopAdapter.ShopHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }

    public class ShopHolder extends RecyclerView.ViewHolder {
        public ShopHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
