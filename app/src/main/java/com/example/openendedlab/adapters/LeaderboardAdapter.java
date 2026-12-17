package com.example.openendedlab.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.openendedlab.R;
import com.example.openendedlab.models.Attempt;
import java.util.List;
import java.util.Locale;

public class LeaderboardAdapter extends RecyclerView.Adapter<LeaderboardAdapter.ViewHolder> {

    private List<Attempt> leaderboardList;

    public LeaderboardAdapter(List<Attempt> leaderboardList) {
        this.leaderboardList = leaderboardList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_leaderboard, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Attempt attempt = leaderboardList.get(position);
        holder.tvRank.setText(String.valueOf(position + 1));
        holder.tvStudentName.setText(attempt.getStudentName()); // We need to add studentName to Attempt model or use a DTO
        holder.tvQuizTitle.setText(attempt.getQuizTitle());
        holder.tvScore.setText(String.format(Locale.getDefault(), "%.1f%%", attempt.getPercentage()));
    }

    @Override
    public int getItemCount() {
        return leaderboardList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvRank, tvStudentName, tvQuizTitle, tvScore;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRank = itemView.findViewById(R.id.tvRank);
            tvStudentName = itemView.findViewById(R.id.tvStudentName);
            tvQuizTitle = itemView.findViewById(R.id.tvQuizTitle);
            tvScore = itemView.findViewById(R.id.tvScore);
        }
    }
}
