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

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    private List<Attempt> historyList;

    public HistoryAdapter(List<Attempt> historyList) {
        this.historyList = historyList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Attempt attempt = historyList.get(position);
        holder.tvTitle.setText(attempt.getQuizTitle());
        holder.tvPercentage.setText(String.format(Locale.getDefault(), "%.1f%%", attempt.getPercentage()));
        holder.tvDate.setText("Attempted on: " + attempt.getAttemptDate());
        holder.tvScore.setText("Score: " + attempt.getObtainedMarks() + "/" + attempt.getTotalMarks());
        holder.tvDetails.setText("C: " + attempt.getCorrectAnswers() + " | I: " + attempt.getIncorrectAnswers() + " | U: " + attempt.getUnanswered());
    }

    @Override
    public int getItemCount() {
        return historyList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvPercentage, tvDate, tvScore, tvDetails;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvHistoryQuizTitle);
            tvPercentage = itemView.findViewById(R.id.tvHistoryPercentage);
            tvDate = itemView.findViewById(R.id.tvHistoryDate);
            tvScore = itemView.findViewById(R.id.tvHistoryScore);
            tvDetails = itemView.findViewById(R.id.tvHistoryDetails);
        }
    }
}
