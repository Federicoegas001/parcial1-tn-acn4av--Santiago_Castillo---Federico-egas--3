package com.example.movieapp.ui.detail.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.example.movieapp.R;
import com.example.movieapp.data.model.Cast;
import com.example.movieapp.util.Constants;

import java.util.List;

public class CastAdapter extends RecyclerView.Adapter<CastAdapter.CastViewHolder> {

    private final List<Cast> castList;

    public CastAdapter(List<Cast> castList) {
        this.castList = castList;
    }

    @NonNull
    @Override
    public CastViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cast, parent, false);
        return new CastViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CastViewHolder holder, int position) {
        Cast cast = castList.get(position);
        holder.bind(cast);
    }

    @Override
    public int getItemCount() {
        return castList != null ? castList.size() : 0;
    }

    static class CastViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivPhoto;
        private final TextView tvName;
        private final TextView tvCharacter;

        public CastViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPhoto = itemView.findViewById(R.id.ivCastPhoto);
            tvName = itemView.findViewById(R.id.tvCastName);
            tvCharacter = itemView.findViewById(R.id.tvCastCharacter);
        }

        public void bind(Cast cast) {
            tvName.setText(cast.getName());
            tvCharacter.setText(cast.getCharacter());

            if (cast.getProfilePath() != null) {
                Glide.with(itemView.getContext())
                        .load(Constants.IMAGE_BASE_URL + cast.getProfilePath())
                        .transform(new CircleCrop())
                        .placeholder(R.drawable.placeholder_cast)
                        .into(ivPhoto);
            } else {
                ivPhoto.setImageResource(R.drawable.placeholder_cast);
            }
        }
    }
}
