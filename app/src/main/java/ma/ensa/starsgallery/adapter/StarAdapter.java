package ma.ensa.starsgallery.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

import ma.ensa.starsgallery.R;
import ma.ensa.starsgallery.beans.Star;
import ma.ensa.starsgallery.service.StarService;

public class StarAdapter extends RecyclerView.Adapter<StarAdapter.StarViewHolder> implements Filterable {

    private Context context;
    private List<Star> stars;
    private List<Star> starsFilter;

    public StarAdapter(Context context, List<Star> stars) {
        this.context = context;
        this.stars = stars;
        this.starsFilter = new ArrayList<>(stars);
    }

    @NonNull
    @Override
    public StarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.star_item, parent, false);
        return new StarViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull StarViewHolder holder, int position) {
        Star s = starsFilter.get(position);

        holder.name.setText(s.getName());
        holder.rating.setRating(s.getRating());

        Glide.with(context).load(s.getImg()).into(holder.img);

        holder.itemView.setOnClickListener(v -> showPopup(s, holder.getAdapterPosition()));
    }

    private void showPopup(Star star, int position) {
        View popup = LayoutInflater.from(context).inflate(R.layout.star_edit_item, null);

        RatingBar ratingBar = popup.findViewById(R.id.ratingBar);
        ratingBar.setRating(star.getRating());

        new AlertDialog.Builder(context)
                .setTitle("Modifier note")
                .setView(popup)
                .setPositiveButton("Valider", (d, w) -> {
                    star.setRating(ratingBar.getRating());
                    StarService.getInstance().update(star);
                    notifyItemChanged(position);
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    @Override
    public int getItemCount() {
        return starsFilter.size();
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence cs) {
                List<Star> filtered = new ArrayList<>();

                if (cs == null || cs.length() == 0) {
                    filtered.addAll(stars);
                } else {
                    String text = cs.toString().toLowerCase();
                    for (Star s : stars) {
                        if (s.getName().toLowerCase().contains(text)) {
                            filtered.add(s);
                        }
                    }
                }

                FilterResults results = new FilterResults();
                results.values = filtered;
                return results;
            }

            @Override
            protected void publishResults(CharSequence cs, FilterResults results) {
                starsFilter = (List<Star>) results.values;
                notifyDataSetChanged();
            }
        };
    }

    public static class StarViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView name;
        RatingBar rating;

        public StarViewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgStar);
            name = itemView.findViewById(R.id.tvName);
            rating = itemView.findViewById(R.id.rating);
        }
    }
}
