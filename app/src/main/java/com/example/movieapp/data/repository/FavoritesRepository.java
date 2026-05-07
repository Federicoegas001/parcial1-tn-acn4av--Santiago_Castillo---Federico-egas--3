package com.example.movieapp.data.repository;

import java.util.HashSet;
import java.util.Set;

public class FavoritesRepository {
    private static final Set<Integer> favoriteIds = new HashSet<>();

    public static boolean add(int id) {
        return favoriteIds.add(id);
    }

    public static boolean remove(int id) {
        return favoriteIds.remove(id);
    }

    public static boolean contains(int id) {
        return favoriteIds.contains(id);
    }

    public static void clear() {
        favoriteIds.clear();
    }
}
