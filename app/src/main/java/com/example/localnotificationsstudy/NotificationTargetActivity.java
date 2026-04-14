package com.example.localnotificationsstudy;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.localnotificationsstudy.notifications.NotificationDebugLog;
import com.example.localnotificationsstudy.notifications.PendingIntentFactory;

public class NotificationTargetActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text_content);

        int scenarioId = getIntent().getIntExtra(PendingIntentFactory.EXTRA_SCENARIO_ID, -1);
        String scenarioTitle = getIntent().getStringExtra(PendingIntentFactory.EXTRA_SCENARIO_TITLE);

        TextView title = findViewById(R.id.textTitle);
        TextView body = findViewById(R.id.textBody);
        title.setText("Destino da notificacao");
        body.setText("Activity aberta por contentIntent/fullScreenIntent.\n\n"
                + "scenarioId=" + scenarioId + "\n"
                + "title=" + scenarioTitle + "\n\n"
                + "Use esta tela para confirmar deep link simples e extras enviados pela notificacao.");
        NotificationDebugLog.add("NotificationTargetActivity aberta por notificacao: id=" + scenarioId + " title=" + scenarioTitle);
    }
}
