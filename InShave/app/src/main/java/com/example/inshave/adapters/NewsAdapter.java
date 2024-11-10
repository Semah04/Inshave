package com.example.inshave.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.inshave.databinding.SingleItemNewsBinding;
import com.example.inshave.entities.News;

import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.NewsHolder> {

    private final List<News> newsList;

    public NewsAdapter(List<News> newsList) {
        this.newsList = newsList;
    }

    @NonNull
    @Override
    public NewsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        SingleItemNewsBinding binding = SingleItemNewsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new NewsHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull NewsHolder holder, int position) {
        News news = newsList.get(position);
        holder.binding.newsTitle.setText(news.getTitle());
        holder.binding.newsDescription.setText(news.getDescription());
        holder.binding.newsImage.setImageResource(news.getImageRes());
    }

    @Override
    public int getItemCount() {
        return newsList.size();
    }

    public static class NewsHolder extends RecyclerView.ViewHolder {
        private final SingleItemNewsBinding binding;

        public NewsHolder(SingleItemNewsBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
