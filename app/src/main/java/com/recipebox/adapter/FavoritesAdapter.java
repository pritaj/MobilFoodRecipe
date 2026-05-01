package com.recipebox.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.recipebox.R;
import com.recipebox.database.AppDatabase;
import com.recipebox.database.MealEntity;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FavoritesAdapter extends RecyclerView.Adapter<FavoritesAdapter.FavoriteViewHolder> {

    private List<MealEntity> meals;
    private final OnFavoriteClickListener clickListener;
    private final OnFavoriteLongClickListener longClickListener;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public interface OnFavoriteClickListener {
        void onFavoriteClick(MealEntity meal);
    }

    public interface OnFavoriteLongClickListener {
        void onFavoriteLongClick(MealEntity meal);
    }

    public FavoritesAdapter(List<MealEntity> meals,
                            OnFavoriteClickListener clickListener,
                            OnFavoriteLongClickListener longClickListener) {
        this.meals = meals;
        this.clickListener = clickListener;
        this.longClickListener = longClickListener;
    }

    @NonNull
    @Override
    public FavoriteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_category, parent, false);
        return new FavoriteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FavoriteViewHolder holder, int position) {
        MealEntity meal = meals.get(position);
        holder.tvMealName.setText(meal.getName());
        Glide.with(holder.itemView.getContext())
                .load(meal.getThumbnail())
                .into(holder.ivMeal);

        // Ertekeles betoltese
        Context context = holder.itemView.getContext();
        executor.execute(() -> {
            var ratingEntity = AppDatabase.getInstance(context)
                    .ratingDao()
                    .getRatingByMealIdSync(meal.getId());
            holder.itemView.post(() -> {
                if (ratingEntity != null && ratingEntity.getRating() > 0) {
                    holder.tvRating.setVisibility(View.VISIBLE);
                    holder.tvRating.setText("★ " + (int) ratingEntity.getRating() + "/5");
                } else {
                    holder.tvRating.setVisibility(View.GONE);
                }
            });
        });

        holder.itemView.setOnClickListener(v -> clickListener.onFavoriteClick(meal));
        holder.itemView.setOnLongClickListener(v -> {
            longClickListener.onFavoriteLongClick(meal);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return meals != null ? meals.size() : 0;
    }

    public void setMeals(List<MealEntity> meals) {
        this.meals = meals;
        notifyDataSetChanged();
    }

    static class FavoriteViewHolder extends RecyclerView.ViewHolder {
        ImageView ivMeal;
        TextView tvMealName;
        TextView tvRating;

        FavoriteViewHolder(@NonNull View itemView) {
            super(itemView);
            ivMeal = itemView.findViewById(R.id.ivCategory);
            tvMealName = itemView.findViewById(R.id.tvCategoryName);
            tvRating = itemView.findViewById(R.id.tvRating);
        }
    }
}