package com.example.movieapp.ui.home.adapters;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.viewpager2.widget.ViewPager2;

public class MoviePageTransformer implements ViewPager2.PageTransformer {
    @Override
    public void transformPage(@NonNull View page, float position) {
        float scale = 0.9f + (1 - Math.abs(position)) * 0.1f;
        float alpha = 0.9f + (1 - Math.abs(position)) * 0.1f;
        page.setScaleX(scale);
        page.setScaleY(scale);
        page.setAlpha(alpha);
    }
}
