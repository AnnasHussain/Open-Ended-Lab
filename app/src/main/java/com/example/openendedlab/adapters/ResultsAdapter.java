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

public class ResultsAdapter extends RecyclerView.Adapter<ResultsAdapter.ViewHolder> {

    private List<Attempt> resultsList;

    public ResultsAdapter(List<Attempt> resultsList) {
        this.resultsList = resultsList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_leaderboard, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Attempt attempt = resultsList.get(position);
        holder.tvRank.setText(String.valueOf(position + 1));
        holder.tvStudentName.setText(attempt.getStudentName());
        holder.tvQuizTitle.setText(attempt.getQuizTitle());
        holder.tvScore.setText(String.format(Locale.getDefault(), "%.1f%%", attempt.getPercentage()));
    }

    @Override
    public int getItemCount() {
        return resultsList.size();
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
