package com.recipebox.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.recipebox.R;
import com.recipebox.database.MealEntity;
import java.util.List;

public class FavoritesAdapter extends RecyclerView.Adapter<FavoritesAdapter.FavoriteViewHolder> {

    private List<MealEntity> meals;
    private final OnFavoriteClickListener clickListener;
    private final OnFavoriteLongClickListener longClickListener;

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

        FavoriteViewHolder(@NonNull View itemView) {
            super(itemView);
            ivMeal = itemView.findViewById(R.id.ivCategory);
            tvMealName = itemView.findViewById(R.id.tvCategoryName);
        }
    }
}