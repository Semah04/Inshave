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
import com.example.inshave.adapters.NewsAdapter;
import com.example.inshave.databinding.FragmentNewsBinding;
import com.example.inshave.entities.News;

import java.util.ArrayList;
import java.util.List;

public class NewsFragment extends Fragment {

    private FragmentNewsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentNewsBinding.inflate(inflater, container, false);

        binding.rvNews.setAdapter(new NewsAdapter(getListNews(requireContext())));
        binding.rvNews.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false));

        return binding.getRoot();
    }

    private List<News> getListNews(Context context) {
        List<News> newsList = new ArrayList<>();
        newsList.add(new News(1, R.drawable.ic_trend2, context.getString(R.string.news1), context.getString(R.string.newsDesc1)));
        newsList.add(new News(2, R.drawable.ic_trend2, context.getString(R.string.news2), context.getString(R.string.newsDesc2)));
        newsList.add(new News(3, R.drawable.ic_trend1, context.getString(R.string.news3), context.getString(R.string.newsDesc3)));

        return newsList;
    }
}
