package com.example.localnotificationsstudy.model;

import androidx.core.app.NotificationCompat;

import com.example.localnotificationsstudy.notifications.NotificationChannelManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ScenarioRepository {
    private static final String CATEGORY_PROMO = "promo";

    private ScenarioRepository() {
    }

    public static List<NotificationScenario> all() {
        List<NotificationScenario> items = new ArrayList<>();

        items.add(base(1001, ScenarioType.SIMPLE_DEFAULT, "Notificacao simples padrao")
                .description("Builder basico em canal DEFAULT, sem som/vibracao customizados.")
                .popupExpectation("Normalmente aparece na bandeja; heads-up nao e esperado.")
                .build());

        items.add(base(1002, ScenarioType.SIMPLE_HIGH, "Simples com importancia alta")
                .description("Canal HIGH e prioridade compat HIGH.")
                .channel(NotificationChannelManager.BASIC_HIGH)
                .priority(NotificationCompat.PRIORITY_HIGH)
                .sound(true)
                .vibrate(true)
                .popupExpectation("Boa chance de heads-up se canal e permissao estiverem habilitados.")
                .group(ScenarioGroup.POPUP)
                .build());

        items.add(base(1003, ScenarioType.EXPLICIT_HEADS_UP, "Tentativa explicita de popup / heads-up")
                .description("Canal popup_high, prioridade MAX compat, som, vibracao e categoria alarm.")
                .channel(NotificationChannelManager.POPUP_HIGH)
                .priority(NotificationCompat.PRIORITY_MAX)
                .category(NotificationCompat.CATEGORY_ALARM)
                .sound(true)
                .vibrate(true)
                .popupExpectation("Um dos cenarios com maior chance de heads-up.")
                .group(ScenarioGroup.POPUP)
                .build());

        items.add(base(1004, ScenarioType.SILENT, "Notificacao silenciosa")
                .description("Canal LOW silencioso, prioridade LOW e sem som/vibracao.")
                .channel(NotificationChannelManager.SILENT_LOW)
                .priority(NotificationCompat.PRIORITY_LOW)
                .popupExpectation("Deve ficar na bandeja, sem heads-up.")
                .build());

        items.add(base(1005, ScenarioType.SOUND, "Notificacao com som")
                .description("Canal DEFAULT com som padrao.")
                .sound(true)
                .popupExpectation("Som sozinho em canal DEFAULT pode nao gerar heads-up.")
                .build());

        items.add(base(1006, ScenarioType.VIBRATION, "Notificacao com vibracao")
                .description("Canal DEFAULT com padrao de vibracao.")
                .vibrate(true)
                .popupExpectation("Vibracao ajuda a chamar atencao, mas importance do canal ainda domina.")
                .build());

        items.add(base(1007, ScenarioType.SOUND_AND_VIBRATION, "Notificacao com som + vibracao")
                .description("Canal HIGH com som e vibracao.")
                .channel(NotificationChannelManager.POPUP_HIGH)
                .priority(NotificationCompat.PRIORITY_HIGH)
                .sound(true)
                .vibrate(true)
                .popupExpectation("Boa chance de heads-up.")
                .group(ScenarioGroup.POPUP)
                .build());

        items.add(base(1008, ScenarioType.OPEN_ACTIVITY, "Notificacao com acao de abrir Activity")
                .description("Toque no conteudo abre uma tela destino com extras do cenario.")
                .category(NotificationCompat.CATEGORY_STATUS)
                .group(ScenarioGroup.ACTIONS)
                .build());

        items.add(base(1009, ScenarioType.MULTIPLE_ACTIONS, "Notificacao com 2 ou mais actions")
                .description("Inclui actions para abrir detalhes, marcar como lida e dispensar.")
                .channel(NotificationChannelManager.MESSAGE_HIGH)
                .priority(NotificationCompat.PRIORITY_HIGH)
                .category(NotificationCompat.CATEGORY_MESSAGE)
                .sound(true)
                .vibrate(true)
                .popupExpectation("Pode virar heads-up por usar canal HIGH e categoria message.")
                .group(ScenarioGroup.ACTIONS)
                .build());

        items.add(base(1010, ScenarioType.BIG_TEXT, "Expansivel BigTextStyle")
                .description("Texto longo para comparar visual recolhido e expandido.")
                .group(ScenarioGroup.STYLES)
                .build());

        items.add(base(1011, ScenarioType.BIG_PICTURE, "BigPictureStyle")
                .description("Imagem gerada localmente para testar estilo visual expansivel.")
                .group(ScenarioGroup.STYLES)
                .build());

        items.add(base(1012, ScenarioType.INBOX, "InboxStyle")
                .description("Lista varias linhas como resumo de mensagens/eventos.")
                .category(NotificationCompat.CATEGORY_MESSAGE)
                .group(ScenarioGroup.STYLES)
                .build());

        items.add(base(1013, ScenarioType.PROGRESS_DETERMINATE, "Progresso deterministico")
                .description("Atualiza o mesmo ID em etapas ate completar.")
                .autoCancel(false)
                .group(ScenarioGroup.PROGRESS)
                .build());

        items.add(base(1014, ScenarioType.PROGRESS_INDETERMINATE, "Progresso indeterminado")
                .description("Mostra barra indeterminada e atualiza para concluido apos alguns segundos.")
                .autoCancel(false)
                .group(ScenarioGroup.PROGRESS)
                .build());

        items.add(base(1015, ScenarioType.UPDATABLE, "Notificacao atualizavel")
                .description("Usa ID fixo para sobrescrever conteudo em vez de criar nova notificacao.")
                .group(ScenarioGroup.PROGRESS)
                .build());

        items.add(base(1016, ScenarioType.ONGOING, "Persistente / ongoing")
                .description("Notificacao de servico simulado, nao dispensavel por swipe em muitos aparelhos.")
                .channel(NotificationChannelManager.ONGOING_LOW)
                .priority(NotificationCompat.PRIORITY_LOW)
                .autoCancel(false)
                .ongoing(true)
                .group(ScenarioGroup.SYSTEM)
                .build());

        items.add(base(1017, ScenarioType.AUTO_CANCEL, "Auto-cancel")
                .description("Remove da bandeja quando o usuario toca no conteudo.")
                .autoCancel(true)
                .build());

        items.add(base(1018, ScenarioType.GROUPED, "Notificacao agrupada")
                .description("Cria filhos mais group summary com a mesma group key.")
                .channel(NotificationChannelManager.GROUPED_DEFAULT)
                .group(ScenarioGroup.GROUPED)
                .build());

        items.add(base(1019, ScenarioType.BADGE_COUNT, "Badge / count relevante")
                .description("Define number e badge para observar launcher/sistema.")
                .category(NotificationCompat.CATEGORY_MESSAGE)
                .group(ScenarioGroup.SYSTEM)
                .build());

        items.add(category(1020, ScenarioType.CATEGORY_MESSAGE, "Categoria message", NotificationCompat.CATEGORY_MESSAGE, NotificationChannelManager.MESSAGE_HIGH)
                .build());
        items.add(category(1021, ScenarioType.CATEGORY_ALARM, "Categoria alarm", NotificationCompat.CATEGORY_ALARM, NotificationChannelManager.ALARM_HIGH)
                .build());
        items.add(category(1022, ScenarioType.CATEGORY_CALL, "Categoria call", NotificationCompat.CATEGORY_CALL, NotificationChannelManager.ALARM_HIGH)
                .fullScreenIntent(false)
                .build());
        items.add(category(1023, ScenarioType.CATEGORY_REMINDER, "Categoria reminder", NotificationCompat.CATEGORY_REMINDER, NotificationChannelManager.BASIC_HIGH)
                .build());
        items.add(category(1024, ScenarioType.CATEGORY_EVENT, "Categoria event", NotificationCompat.CATEGORY_EVENT, NotificationChannelManager.BASIC_DEFAULT)
                .priority(NotificationCompat.PRIORITY_DEFAULT)
                .popupExpectation("Categoria event em DEFAULT tende a ficar na bandeja.")
                .build());
        items.add(category(1025, ScenarioType.CATEGORY_PROMO, "Categoria promo", CATEGORY_PROMO, NotificationChannelManager.BASIC_DEFAULT)
                .priority(NotificationCompat.PRIORITY_DEFAULT)
                .popupExpectation("Promocoes normalmente nao devem produzir heads-up.")
                .build());

        items.add(base(1026, ScenarioType.PRIORITY_MAX_COMPAT, "Prioridade maxima compat")
                .description("PRIORITY_MAX com canal HIGH. Em Android 8+, o canal ainda manda mais que a priority compat.")
                .channel(NotificationChannelManager.POPUP_HIGH)
                .priority(NotificationCompat.PRIORITY_MAX)
                .sound(true)
                .vibrate(true)
                .popupExpectation("Alta chance se o canal continuar HIGH.")
                .group(ScenarioGroup.POPUP)
                .build());

        items.add(base(1027, ScenarioType.CHANNEL_LOW, "Comparacao canal LOW")
                .description("Mesmo payload basico em canal LOW.")
                .channel(NotificationChannelManager.SILENT_LOW)
                .priority(NotificationCompat.PRIORITY_LOW)
                .popupExpectation("Baixa chance; deve ficar silenciosa/na bandeja.")
                .group(ScenarioGroup.CHANNELS)
                .build());

        items.add(base(1028, ScenarioType.CHANNEL_DEFAULT, "Comparacao canal DEFAULT")
                .description("Mesmo payload basico em canal DEFAULT.")
                .popupExpectation("Normalmente bandeja, dependendo da configuracao do canal.")
                .group(ScenarioGroup.CHANNELS)
                .build());

        items.add(base(1029, ScenarioType.CHANNEL_HIGH, "Comparacao canal HIGH")
                .description("Mesmo payload basico em canal HIGH.")
                .channel(NotificationChannelManager.POPUP_HIGH)
                .priority(NotificationCompat.PRIORITY_HIGH)
                .sound(true)
                .vibrate(true)
                .popupExpectation("Boa chance de heads-up.")
                .group(ScenarioGroup.CHANNELS)
                .build());

        items.add(base(1030, ScenarioType.FOREGROUND_POPUP, "Popup com app em foreground")
                .description("Dispare com a tela aberta e compare se o sistema ainda mostra heads-up.")
                .channel(NotificationChannelManager.POPUP_HIGH)
                .priority(NotificationCompat.PRIORITY_HIGH)
                .category(NotificationCompat.CATEGORY_MESSAGE)
                .sound(true)
                .vibrate(true)
                .popupExpectation("Pode aparecer, mas fabricantes podem tratar foreground de forma diferente.")
                .group(ScenarioGroup.POPUP)
                .build());

        items.add(base(1031, ScenarioType.BACKGROUND_POPUP, "Popup com app em background")
                .description("Use Agendar 8s e pressione Home antes do disparo.")
                .channel(NotificationChannelManager.POPUP_HIGH)
                .priority(NotificationCompat.PRIORITY_HIGH)
                .category(NotificationCompat.CATEGORY_ALARM)
                .sound(true)
                .vibrate(true)
                .popupExpectation("Boa chance de heads-up se a permissao e canal estiverem habilitados.")
                .group(ScenarioGroup.POPUP)
                .build());

        items.add(base(1032, ScenarioType.LOCKSCREEN, "Tela ligada / bloqueada")
                .description("Canal alarm_high, visibilidade PUBLIC e categoria alarm para comparar lockscreen.")
                .channel(NotificationChannelManager.ALARM_HIGH)
                .priority(NotificationCompat.PRIORITY_HIGH)
                .category(NotificationCompat.CATEGORY_ALARM)
                .sound(true)
                .vibrate(true)
                .publicOnLockscreen(true)
                .popupExpectation("Pode aparecer na lockscreen; depende das preferencias de privacidade.")
                .group(ScenarioGroup.POPUP)
                .build());

        items.add(base(1033, ScenarioType.FULL_SCREEN_EXPERIMENT, "Full-screen intent experimental")
                .description("Experimento separado: pode abrir Activity em tela cheia; nao e o mesmo que heads-up.")
                .channel(NotificationChannelManager.ALARM_HIGH)
                .priority(NotificationCompat.PRIORITY_MAX)
                .category(NotificationCompat.CATEGORY_CALL)
                .sound(true)
                .vibrate(true)
                .fullScreenIntent(true)
                .publicOnLockscreen(true)
                .popupExpectation("Pode abrir tela cheia se o sistema permitir; caso contrario pode virar heads-up.")
                .studyNote("Full-screen intent e adequado para chamadas/alarmes reais. Android e fabricantes podem restringir.")
                .group(ScenarioGroup.POPUP)
                .build());

        items.add(base(1034, ScenarioType.DND_BYPASS_NOTE, "DND / bypass quando permitido")
                .description("Canal alarm_high marcado para estudo de Nao Perturbe e configuracoes do usuario.")
                .channel(NotificationChannelManager.ALARM_HIGH)
                .priority(NotificationCompat.PRIORITY_HIGH)
                .category(NotificationCompat.CATEGORY_ALARM)
                .sound(true)
                .vibrate(true)
                .popupExpectation("Depende de acesso/configuracao de Nao Perturbe. O app nao deve forcar bypass.")
                .group(ScenarioGroup.POPUP)
                .build());

        items.add(base(1035, ScenarioType.UPDATE_EXISTING_POPUP, "Atualizacao de notificacao ja exibida")
                .description("Dispara uma HIGH e atualiza o mesmo ID para observar se a atualizacao gera novo heads-up.")
                .channel(NotificationChannelManager.POPUP_HIGH)
                .priority(NotificationCompat.PRIORITY_HIGH)
                .category(NotificationCompat.CATEGORY_MESSAGE)
                .sound(true)
                .vibrate(true)
                .popupExpectation("O primeiro disparo tende a heads-up; atualizacoes podem ser menos intrusivas.")
                .group(ScenarioGroup.POPUP)
                .build());

        items.add(base(1036, ScenarioType.LARGE_ICON_SMALL, "Large icon 32dp")
                .description("Compara como o sistema renderiza setLargeIcon com bitmap pequeno.")
                .group(ScenarioGroup.STYLES)
                .studyNote("O smallIcon continua obrigatorio e monocromatico na status bar. largeIcon aparece principalmente no corpo da notificacao, dependendo da versao e layout do sistema.")
                .build());

        items.add(base(1037, ScenarioType.LARGE_ICON_MEDIUM, "Large icon 64dp")
                .description("Compara setLargeIcon com bitmap medio.")
                .group(ScenarioGroup.STYLES)
                .studyNote("O sistema pode redimensionar/cortar largeIcon. Teste em aparelho real e emulador.")
                .build());

        items.add(base(1038, ScenarioType.LARGE_ICON_LARGE, "Large icon 128dp")
                .description("Compara setLargeIcon com bitmap grande.")
                .group(ScenarioGroup.STYLES)
                .studyNote("Bitmaps maiores podem ser reduzidos pelo template da notificacao.")
                .build());

        items.add(base(1039, ScenarioType.LARGE_ICON_EXTRA_LARGE, "Large icon 256dp")
                .description("Compara setLargeIcon com bitmap extra grande para observar redimensionamento.")
                .group(ScenarioGroup.STYLES)
                .studyNote("Evite bitmaps enormes em producao; este cenario e apenas visual.")
                .build());

        return Collections.unmodifiableList(items);
    }

    public static NotificationScenario findById(int id) {
        for (NotificationScenario scenario : all()) {
            if (scenario.id == id) {
                return scenario;
            }
        }
        return all().get(0);
    }

    private static NotificationScenario.Builder base(int id, ScenarioType type, String title) {
        return new NotificationScenario.Builder(id, type, title)
                .channel(NotificationChannelManager.BASIC_DEFAULT)
                .category(NotificationCompat.CATEGORY_STATUS)
                .priority(NotificationCompat.PRIORITY_DEFAULT)
                .group(ScenarioGroup.BASIC)
                .studyNote("Heads-up depende principalmente da importancia real do canal no sistema, permissao POST_NOTIFICATIONS, DND e politicas do fabricante.");
    }

    private static NotificationScenario.Builder category(int id, ScenarioType type, String title, String category, String channelId) {
        return base(id, type, title)
                .description("Compara comportamento usando NotificationCompat category=" + category + ".")
                .channel(channelId)
                .priority(NotificationCompat.PRIORITY_HIGH)
                .category(category)
                .sound(true)
                .vibrate(true)
                .popupExpectation("Maior chance quando a categoria combina com canal HIGH e alerta sonoro/vibratorio.")
                .group(ScenarioGroup.POPUP);
    }
}
