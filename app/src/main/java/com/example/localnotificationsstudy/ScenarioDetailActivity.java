package com.example.localnotificationsstudy;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.localnotificationsstudy.model.NotificationScenario;
import com.example.localnotificationsstudy.model.ScenarioRepository;
import com.example.localnotificationsstudy.notifications.PendingIntentFactory;

public class ScenarioDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text_content);

        int scenarioId = getIntent().getIntExtra(PendingIntentFactory.EXTRA_SCENARIO_ID, getIntent().getIntExtra("extra_scenario_id", 1001));
        NotificationScenario scenario = ScenarioRepository.findById(scenarioId);

        TextView title = findViewById(R.id.textTitle);
        TextView body = findViewById(R.id.textBody);
        title.setText(scenario.title);
        body.setText(buildBody(scenario));
    }

    private String buildBody(NotificationScenario scenario) {
        return scenario.description + "\n\n"
                + "Expectativa de popup:\n" + scenario.popupExpectation + "\n\n"
                + "Configuracao usada:\n" + scenario.configSummary() + "\n\n"
                + "Nota de estudo:\n" + scenario.studyNote + "\n\n"
                + "O que validar manualmente:\n"
                + "- Se a permissao POST_NOTIFICATIONS esta concedida no Android 13+.\n"
                + "- Se o canal ainda esta com a importance esperada nas configuracoes do sistema.\n"
                + "- Se Nao Perturbe, economia de bateria, lockscreen e politica do fabricante alteram o alerta.\n"
                + "- Se a notificacao aparece como heads-up, apenas na bandeja, na lockscreen ou nao aparece.";
    }
}
