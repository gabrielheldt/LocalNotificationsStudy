package com.example.localnotificationsstudy.notifications;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.net.Uri;
import android.provider.Settings;

import androidx.core.app.NotificationCompat;

import com.example.localnotificationsstudy.R;
import com.example.localnotificationsstudy.model.NotificationScenario;

/*
 * Esta classe e o "catalogo copiavel" do app.
 *
 * A ideia aqui nao e reduzir linhas com abstracoes; e deixar cada construcao de
 * notificacao visivel, com a cadeia NotificationCompat.Builder facil de copiar
 * para outro projeto.
 */
public final class NotificationRecipes {
    public static final String GROUP_KEY_STUDY = "local_notifications_study_group";

    private NotificationRecipes() {
    }

    public static NotificationCompat.Builder build(Context context, NotificationScenario scenario) {
        switch (scenario.type) {
            case SIMPLE_HIGH:
                return simpleHigh(context, scenario);
            case EXPLICIT_HEADS_UP:
                return explicitHeadsUpAttempt(context, scenario);
            case SILENT:
                return silent(context, scenario);
            case SOUND:
                return sound(context, scenario);
            case VIBRATION:
                return vibration(context, scenario);
            case SOUND_AND_VIBRATION:
                return soundAndVibration(context, scenario);
            case OPEN_ACTIVITY:
                return openActivity(context, scenario);
            case MULTIPLE_ACTIONS:
                return multipleActions(context, scenario);
            case BIG_TEXT:
                return bigText(context, scenario);
            case BIG_PICTURE:
                return bigPicture(context, scenario);
            case INBOX:
                return inbox(context, scenario);
            case ONGOING:
                return ongoing(context, scenario);
            case AUTO_CANCEL:
                return autoCancel(context, scenario);
            case BADGE_COUNT:
                return badgeCount(context, scenario);
            case CATEGORY_MESSAGE:
            case CATEGORY_ALARM:
            case CATEGORY_CALL:
            case CATEGORY_REMINDER:
            case CATEGORY_EVENT:
            case CATEGORY_PROMO:
                return categoryExample(context, scenario);
            case PRIORITY_MAX_COMPAT:
                return priorityMaxCompat(context, scenario);
            case CHANNEL_LOW:
            case CHANNEL_DEFAULT:
            case CHANNEL_HIGH:
                return channelComparison(context, scenario);
            case FOREGROUND_POPUP:
            case BACKGROUND_POPUP:
                return foregroundOrBackgroundPopup(context, scenario);
            case UPDATE_EXISTING_POPUP:
                return updateExistingPopup(context, scenario);
            case LOCKSCREEN:
                return lockscreenPublic(context, scenario);
            case FULL_SCREEN_EXPERIMENT:
                return fullScreenExperiment(context, scenario);
            case DND_BYPASS_NOTE:
                return dndStudy(context, scenario);
            case LARGE_ICON_SMALL:
                return largeIcon(context, scenario, 32, Color.rgb(47, 128, 237), "32");
            case LARGE_ICON_MEDIUM:
                return largeIcon(context, scenario, 64, Color.rgb(73, 90, 180), "64");
            case LARGE_ICON_LARGE:
                return largeIcon(context, scenario, 128, Color.rgb(150, 82, 0), "128");
            case LARGE_ICON_EXTRA_LARGE:
                return largeIcon(context, scenario, 256, Color.rgb(28, 126, 67), "256");
            case SIMPLE_DEFAULT:
            case PROGRESS_DETERMINATE:
            case PROGRESS_INDETERMINATE:
            case UPDATABLE:
            case GROUPED:
            default:
                return simpleDefault(context, scenario);
        }
    }

    public static NotificationCompat.Builder simpleDefault(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);
        PendingIntent deleteIntent = PendingIntentFactory.delete(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.BASIC_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Notificacao simples padrao")
                .setContentText("Canal DEFAULT, prioridade DEFAULT, sem alerta customizado.")
                .setSubText(NotificationChannelManager.BASIC_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .setContentIntent(contentIntent)
                .setDeleteIntent(deleteIntent)
                .setShowWhen(true)
                .setWhen(System.currentTimeMillis())
                .setLocalOnly(true);
    }

    public static NotificationCompat.Builder simpleHigh(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.BASIC_HIGH)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Simples com importancia alta")
                .setContentText("Canal HIGH + PRIORITY_HIGH.")
                .setSubText(NotificationChannelManager.BASIC_HIGH)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
                .setVibrate(new long[]{0, 250, 120, 250})
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder explicitHeadsUpAttempt(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.POPUP_HIGH)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Tentativa explicita de heads-up")
                .setContentText("Canal HIGH, PRIORITY_MAX, alarm, som e vibracao.")
                .setSubText(NotificationChannelManager.POPUP_HIGH)
                .setCategory(NotificationCompat.CATEGORY_ALARM)
                .setPriority(NotificationCompat.PRIORITY_MAX)
                .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
                .setVibrate(new long[]{0, 250, 120, 250})
                .setDefaults(NotificationCompat.DEFAULT_LIGHTS)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder silent(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.SILENT_LOW)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Notificacao silenciosa")
                .setContentText("Canal LOW, PRIORITY_LOW, sem som e sem vibracao.")
                .setSubText(NotificationChannelManager.SILENT_LOW)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setSilent(true)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder sound(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);
        Uri soundUri = Settings.System.DEFAULT_NOTIFICATION_URI;

        return new NotificationCompat.Builder(context, NotificationChannelManager.BASIC_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Notificacao com som")
                .setContentText("Som padrao em canal DEFAULT.")
                .setSubText(NotificationChannelManager.BASIC_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setSound(soundUri)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder vibration(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.BASIC_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Notificacao com vibracao")
                .setContentText("Vibracao em canal DEFAULT.")
                .setSubText(NotificationChannelManager.BASIC_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setVibrate(new long[]{0, 250, 120, 250})
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder soundAndVibration(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.POPUP_HIGH)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Som + vibracao")
                .setContentText("Canal HIGH com som e vibracao.")
                .setSubText(NotificationChannelManager.POPUP_HIGH)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
                .setVibrate(new long[]{0, 250, 120, 250})
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder openActivity(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.BASIC_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Abre Activity")
                .setContentText("Toque para abrir uma Activity com extras.")
                .setSubText(NotificationChannelManager.BASIC_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder multipleActions(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);
        PendingIntent detailsIntent = PendingIntentFactory.details(context, scenario);
        PendingIntent markReadIntent = PendingIntentFactory.action(context, scenario, PendingIntentFactory.ACTION_MARK_READ, "Marcar lida");
        PendingIntent dismissIntent = PendingIntentFactory.action(context, scenario, PendingIntentFactory.ACTION_DISMISS, "Dispensar");

        return new NotificationCompat.Builder(context, NotificationChannelManager.MESSAGE_HIGH)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Notificacao com actions")
                .setContentText("Abre detalhes, marca como lida ou dispensa.")
                .setSubText(NotificationChannelManager.MESSAGE_HIGH)
                .setCategory(NotificationCompat.CATEGORY_MESSAGE)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
                .setVibrate(new long[]{0, 250, 120, 250})
                .setAutoCancel(true)
                .setContentIntent(contentIntent)
                .addAction(R.drawable.ic_stat_notification, "Abrir detalhes", detailsIntent)
                .addAction(R.drawable.ic_stat_notification, "Marcar lida", markReadIntent)
                .addAction(R.drawable.ic_stat_notification, "Dispensar", dismissIntent);
    }

    public static NotificationCompat.Builder bigText(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.BASIC_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("BigTextStyle")
                .setContentText("Texto longo expansivel.")
                .setSubText(NotificationChannelManager.BASIC_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .setContentIntent(contentIntent)
                .setStyle(new NotificationCompat.BigTextStyle()
                        .bigText("Este BigTextStyle ajuda a comparar o visual recolhido com o expandido. Ele nao aumenta sozinho a chance de heads-up; o canal, a permissao e o estado do sistema continuam sendo decisivos."));
    }

    public static NotificationCompat.Builder bigPicture(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);
        Bitmap picture = pictureBitmap();

        return new NotificationCompat.Builder(context, NotificationChannelManager.BASIC_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("BigPictureStyle")
                .setContentText("Imagem local gerada em runtime.")
                .setSubText(NotificationChannelManager.BASIC_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setLargeIcon(picture)
                .setAutoCancel(true)
                .setContentIntent(contentIntent)
                .setStyle(new NotificationCompat.BigPictureStyle()
                        .bigPicture(picture)
                        .setBigContentTitle("BigPictureStyle local")
                        .setSummaryText("O estilo altera a apresentacao expandida, nao garante popup."));
    }

    public static NotificationCompat.Builder inbox(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.BASIC_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("InboxStyle")
                .setContentText("5 eventos compactados.")
                .setSubText(NotificationChannelManager.BASIC_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_MESSAGE)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .setContentIntent(contentIntent)
                .setStyle(new NotificationCompat.InboxStyle()
                        .addLine("Mensagem 1: canal e category importam")
                        .addLine("Mensagem 2: priority compat ajuda no pre-O")
                        .addLine("Mensagem 3: Android 13+ exige permissao")
                        .addLine("Mensagem 4: DND pode bloquear alerta")
                        .addLine("Mensagem 5: fabricante pode customizar")
                        .setSummaryText("+5 linhas de estudo"));
    }

    public static NotificationCompat.Builder progress(Context context, NotificationScenario scenario, int progress, boolean indeterminate, boolean finished) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.BASIC_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle(indeterminate ? "Progresso indeterminado" : "Progresso deterministico")
                .setContentText(finished ? "Processo concluido" : "Progresso: " + progress + "%")
                .setSubText(NotificationChannelManager.BASIC_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setOnlyAlertOnce(true)
                .setOngoing(!finished)
                .setAutoCancel(finished)
                .setProgress(finished ? 0 : 100, finished ? 0 : progress, !finished && indeterminate)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder ongoing(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);
        PendingIntent dismissIntent = PendingIntentFactory.action(context, scenario, PendingIntentFactory.ACTION_DISMISS, "Cancelar");

        return new NotificationCompat.Builder(context, NotificationChannelManager.ONGOING_LOW)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Persistente / ongoing")
                .setContentText("Simula uma notificacao persistente local.")
                .setSubText(NotificationChannelManager.ONGOING_LOW)
                .setCategory(NotificationCompat.CATEGORY_SERVICE)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setOngoing(true)
                .setAutoCancel(false)
                .setContentIntent(contentIntent)
                .addAction(R.drawable.ic_stat_notification, "Cancelar via action", dismissIntent);
    }

    public static NotificationCompat.Builder autoCancel(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.BASIC_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Auto-cancel")
                .setContentText("Ao tocar no conteudo, a notificacao deve sair da bandeja.")
                .setSubText(NotificationChannelManager.BASIC_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder groupedChild(Context context, NotificationScenario scenario, int index) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.GROUPED_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Filho " + index + " do grupo")
                .setContentText("Mensagem agrupada " + index)
                .setSubText(NotificationChannelManager.GROUPED_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setGroup(GROUP_KEY_STUDY)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder groupedSummary(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.GROUPED_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Resumo do grupo")
                .setContentText("3 notificacoes agrupadas")
                .setSubText(NotificationChannelManager.GROUPED_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setGroup(GROUP_KEY_STUDY)
                .setGroupSummary(true)
                .setAutoCancel(true)
                .setContentIntent(contentIntent)
                .setStyle(new NotificationCompat.InboxStyle()
                        .addLine("Filho 1: mensagem agrupada")
                        .addLine("Filho 2: mensagem agrupada")
                        .addLine("Filho 3: mensagem agrupada"));
    }

    public static NotificationCompat.Builder badgeCount(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.BASIC_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Badge / count")
                .setContentText("Define number=7 e BADGE_ICON_SMALL.")
                .setSubText(NotificationChannelManager.BASIC_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_MESSAGE)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setNumber(7)
                .setBadgeIconType(NotificationCompat.BADGE_ICON_SMALL)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder categoryExample(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, scenario.channelId)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Categoria: " + scenario.category)
                .setContentText("Canal=" + scenario.channelId + " category=" + scenario.category)
                .setSubText(scenario.channelId)
                .setCategory(scenario.category)
                .setPriority(scenario.priority)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);

        if (scenario.sound) {
            builder.setSound(Settings.System.DEFAULT_NOTIFICATION_URI);
        }
        if (scenario.vibrate) {
            builder.setVibrate(new long[]{0, 250, 120, 250});
        }
        return builder;
    }

    public static NotificationCompat.Builder priorityMaxCompat(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.POPUP_HIGH)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Prioridade maxima compat")
                .setContentText("PRIORITY_MAX em canal HIGH. No Android 8+, o canal ainda manda.")
                .setSubText(NotificationChannelManager.POPUP_HIGH)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_MAX)
                .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
                .setVibrate(new long[]{0, 250, 120, 250})
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder channelComparison(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, scenario.channelId)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Comparacao de canal")
                .setContentText("channelId=" + scenario.channelId + " priority=" + NotificationScenario.priorityToLabel(scenario.priority))
                .setSubText(scenario.channelId)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(scenario.priority)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);

        if (scenario.sound) {
            builder.setSound(Settings.System.DEFAULT_NOTIFICATION_URI);
        }
        if (scenario.vibrate) {
            builder.setVibrate(new long[]{0, 250, 120, 250});
        }
        if (!scenario.sound && !scenario.vibrate) {
            builder.setSilent(true);
        }
        return builder;
    }

    public static NotificationCompat.Builder foregroundOrBackgroundPopup(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.POPUP_HIGH)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle(scenario.title)
                .setContentText("Compare foreground vs background com canal HIGH.")
                .setSubText(NotificationChannelManager.POPUP_HIGH)
                .setCategory(scenario.category)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
                .setVibrate(new long[]{0, 250, 120, 250})
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder updateExistingPopup(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.POPUP_HIGH)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Atualizacao de notificacao HIGH")
                .setContentText("Mesmo ID sera atualizado em poucos segundos.")
                .setSubText(NotificationChannelManager.POPUP_HIGH)
                .setCategory(NotificationCompat.CATEGORY_MESSAGE)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
                .setVibrate(new long[]{0, 250, 120, 250})
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder lockscreenPublic(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.ALARM_HIGH)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Tela ligada / bloqueada")
                .setContentText("VISIBILITY_PUBLIC com canal alarm_high.")
                .setSubText(NotificationChannelManager.ALARM_HIGH)
                .setCategory(NotificationCompat.CATEGORY_ALARM)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
                .setVibrate(new long[]{0, 250, 120, 250})
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder fullScreenExperiment(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);
        PendingIntent fullScreenIntent = PendingIntentFactory.fullScreen(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.ALARM_HIGH)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("Full-screen intent experimental")
                .setContentText("Diferente de heads-up comum; use apenas para casos urgentes reais.")
                .setSubText(NotificationChannelManager.ALARM_HIGH)
                .setCategory(NotificationCompat.CATEGORY_CALL)
                .setPriority(NotificationCompat.PRIORITY_MAX)
                .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
                .setVibrate(new long[]{0, 250, 120, 250})
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                .setFullScreenIntent(fullScreenIntent, true)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder dndStudy(Context context, NotificationScenario scenario) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);

        return new NotificationCompat.Builder(context, NotificationChannelManager.ALARM_HIGH)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setContentTitle("DND / bypass")
                .setContentText("Nao Perturbe depende de configuracao manual do sistema.")
                .setSubText(NotificationChannelManager.ALARM_HIGH)
                .setCategory(NotificationCompat.CATEGORY_ALARM)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
                .setVibrate(new long[]{0, 250, 120, 250})
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    public static NotificationCompat.Builder largeIcon(Context context, NotificationScenario scenario, int sizeDp, int color, String label) {
        PendingIntent contentIntent = PendingIntentFactory.content(context, scenario);
        Bitmap largeIcon = iconBitmap(context, sizeDp, color, label);

        return new NotificationCompat.Builder(context, NotificationChannelManager.BASIC_DEFAULT)
                .setSmallIcon(R.drawable.ic_stat_notification)
                .setLargeIcon(largeIcon)
                .setContentTitle("Large icon " + sizeDp + "dp")
                .setContentText("Testa setLargeIcon com bitmap de " + sizeDp + "dp.")
                .setSubText(NotificationChannelManager.BASIC_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
    }

    private static Bitmap pictureBitmap() {
        int width = 900;
        int height = 420;
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setColor(Color.rgb(47, 128, 237));
        canvas.drawRect(0, 0, width, height, paint);
        paint.setColor(Color.rgb(239, 243, 248));
        canvas.drawRect(0, 250, width, height, paint);
        paint.setColor(Color.WHITE);
        paint.setTextSize(56f);
        paint.setFakeBoldText(true);
        canvas.drawText("BigPictureStyle", 48, 120, paint);
        paint.setColor(Color.rgb(23, 32, 42));
        paint.setTextSize(34f);
        paint.setFakeBoldText(false);
        canvas.drawText("Imagem gerada localmente para o laboratorio", 48, 330, paint);
        return bitmap;
    }

    private static Bitmap iconBitmap(Context context, int sizeDp, int color, String label) {
        int sizePx = Math.max(1, Math.round(sizeDp * context.getResources().getDisplayMetrics().density));
        Bitmap bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        paint.setColor(color);
        canvas.drawCircle(sizePx / 2f, sizePx / 2f, sizePx / 2f, paint);

        paint.setColor(Color.WHITE);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setFakeBoldText(true);
        paint.setTextSize(Math.max(12f, sizePx / 4f));
        Paint.FontMetrics metrics = paint.getFontMetrics();
        float y = sizePx / 2f - (metrics.ascent + metrics.descent) / 2f;
        canvas.drawText(label, sizePx / 2f, y, paint);

        return bitmap;
    }
}
