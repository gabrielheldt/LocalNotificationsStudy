package com.example.localnotificationsstudy;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class StudyGuideActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text_content);

        TextView title = findViewById(R.id.textTitle);
        TextView body = findViewById(R.id.textBody);
        title.setText("Guia de estudo: heads-up");
        body.setText(guideText());
    }

    private String guideText() {
        return "Resumo rapido\n"
                + "Heads-up nao e uma API isolada. O app cria uma notificacao local; o sistema decide se ela vira popup com base em canal, importancia real do canal, categoria, som/vibracao, estado do aparelho e configuracoes do usuario.\n\n"
                + "Canal vs priority compat\n"
                + "No Android 8+, Notification Channel e o fator principal. A priority compat ainda deve ser preenchida por compatibilidade e para alguns comportamentos de suporte, mas nao sobrepoe um canal LOW ou bloqueado pelo usuario. Depois que o canal existe, o usuario/sistema controlam importance, som e vibracao.\n\n"
                + "Categorias\n"
                + "message, alarm e call tendem a ter maior relevancia quando usadas corretamente e junto de canal HIGH. event, reminder e promo normalmente sao menos intrusivas. Categoria incorreta pode piorar a experiencia e ser tratada de forma diferente por fabricantes.\n\n"
                + "Android 13+\n"
                + "Sem POST_NOTIFICATIONS concedida, notificacoes comuns nao aparecem. Este app mostra o estado da permissao no topo e permite solicitar a permissao ou abrir settings.\n\n"
                + "Foreground e background\n"
                + "Para testar foreground, toque em Disparar com o app aberto. Para background, toque em Agendar 8s e pressione Home. Alguns fabricantes reduzem alertas quando o app esta em foreground.\n\n"
                + "Lockscreen\n"
                + "VISIBILITY_PUBLIC permite conteudo visivel na tela bloqueada, mas a configuracao de privacidade do usuario pode esconder ou bloquear detalhes.\n\n"
                + "Nao Perturbe\n"
                + "DND pode impedir som, vibracao ou heads-up. Bypass depende de politica do sistema e permissao/configuracao manual. O app nao deve forcar bypass para cenarios que nao sejam alarmes/chamadas reais.\n\n"
                + "Full-screen intent\n"
                + "Full-screen intent e separado de heads-up. Ele e indicado para casos urgentes reais, como chamada recebida ou alarme. Em versoes recentes, o sistema pode restringir ou transformar o comportamento em heads-up.\n\n"
                + "Checklist manual\n"
                + "- Recrie canais no app e confira settings de cada canal.\n"
                + "- Teste com tela ligada, bloqueada, app em foreground e app em background.\n"
                + "- Alterne DND e volume/som do dispositivo.\n"
                + "- Compare em emulador e aparelho fisico.\n"
                + "- Altere manualmente a importance do canal e dispare o mesmo cenario novamente.\n\n"
                + "Limitacoes\n"
                + "Emuladores podem nao reproduzir lockscreen, DND, OEM skins, vibracao e politicas agressivas de bateria. Resultados reais variam entre Pixel, Samsung, Motorola, Xiaomi e outras interfaces.";
    }
}
