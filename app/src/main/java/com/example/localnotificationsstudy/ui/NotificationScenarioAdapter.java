package com.example.localnotificationsstudy.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.localnotificationsstudy.R;
import com.example.localnotificationsstudy.model.NotificationScenario;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class NotificationScenarioAdapter extends RecyclerView.Adapter<NotificationScenarioAdapter.ScenarioViewHolder> {
    public interface Listener {
        void onFire(NotificationScenario scenario);

        void onSchedule(NotificationScenario scenario);

        void onDetails(NotificationScenario scenario);

        void onChannel(NotificationScenario scenario);

        void onCancel(NotificationScenario scenario);
    }

    private final Listener listener;
    private final List<NotificationScenario> items = new ArrayList<>();

    public NotificationScenarioAdapter(Listener listener) {
        this.listener = listener;
    }

    public void submitList(List<NotificationScenario> nextItems) {
        items.clear();
        items.addAll(nextItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ScenarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_notification_scenario, parent, false);
        return new ScenarioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ScenarioViewHolder holder, int position) {
        NotificationScenario scenario = items.get(position);
        holder.titleText.setText(scenario.title);
        holder.descriptionText.setText(scenario.description);
        holder.predictionText.setText(scenario.popupExpectation);
        holder.configText.setText(scenario.configSummary());
        holder.fireButton.setOnClickListener(v -> listener.onFire(scenario));
        holder.scheduleButton.setOnClickListener(v -> listener.onSchedule(scenario));
        holder.detailsButton.setOnClickListener(v -> listener.onDetails(scenario));
        holder.channelButton.setOnClickListener(v -> listener.onChannel(scenario));
        holder.cancelButton.setOnClickListener(v -> listener.onCancel(scenario));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ScenarioViewHolder extends RecyclerView.ViewHolder {
        final TextView titleText;
        final TextView descriptionText;
        final TextView predictionText;
        final TextView configText;
        final MaterialButton fireButton;
        final MaterialButton scheduleButton;
        final MaterialButton detailsButton;
        final MaterialButton channelButton;
        final MaterialButton cancelButton;

        ScenarioViewHolder(@NonNull View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.scenarioTitleText);
            descriptionText = itemView.findViewById(R.id.scenarioDescriptionText);
            predictionText = itemView.findViewById(R.id.scenarioPredictionText);
            configText = itemView.findViewById(R.id.scenarioConfigText);
            fireButton = itemView.findViewById(R.id.fireButton);
            scheduleButton = itemView.findViewById(R.id.scheduleButton);
            detailsButton = itemView.findViewById(R.id.detailsButton);
            channelButton = itemView.findViewById(R.id.channelButton);
            cancelButton = itemView.findViewById(R.id.cancelButton);
        }
    }
}
