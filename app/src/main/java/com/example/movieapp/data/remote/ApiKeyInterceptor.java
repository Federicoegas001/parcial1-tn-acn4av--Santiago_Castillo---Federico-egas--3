package com.example.movieapp.data.remote;

import androidx.annotation.NonNull;

import com.example.movieapp.BuildConfig;
import com.example.movieapp.util.Constants;

import java.io.IOException;

import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class ApiKeyInterceptor implements Interceptor {
    @NonNull
    @Override
    public Response intercept(@NonNull Chain chain) throws IOException {
        Request original = chain.request();
        HttpUrl url = original.url().newBuilder()
                .addQueryParameter("api_key", BuildConfig.TMDB_API_KEY)
                .addQueryParameter("language", Constants.LANGUAGE)
                .build();
        Request request = original.newBuilder().url(url).build();
        return chain.proceed(request);
    }
}
