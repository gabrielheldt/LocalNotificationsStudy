# LocalNotificationsStudy

Aplicativo Android nativo em Java para estudar notificacoes locais, com foco em popup / heads-up notifications.

## Como rodar

1. Abra o projeto no Android Studio.
2. Sincronize o Gradle.
3. Rode o modulo `app` em emulador ou aparelho fisico.
4. No Android 13+, conceda `POST_NOTIFICATIONS` pelo botao `Permissao`.
5. Toque em `Canais` para criar/recriar os canais e use `Settings` ou o botao `Canal` de cada card para conferir a configuracao real no sistema.

Tambem e possivel compilar por terminal:

```bash
./gradlew :app:assembleDebug
```

## Arquitetura

- `MainActivity`: laboratorio principal com filtros, cards de cenarios, status de permissao, resumo de canais e log visivel.
- `NotificationScenario`: modelo didatico de cada experimento.
- `ScenarioRepository`: lista centralizada dos cenarios; para expandir, adicione um novo item e trate o `ScenarioType` na factory se precisar de comportamento especial.
- `NotificationScenarioAdapter`: cards com Disparar, Agendar 8s, Detalhes, Canal e Cancelar ID.
- `NotificationChannelManager`: cria grupos/canais, descreve importance real e abre settings do app/canal.
- `NotificationRecipes`: catalogo didatico com um metodo por tipo de notificacao. E a melhor classe para copiar a construcao real de uma notificacao e testar em outro projeto.
- `NotificationFactory`: delega para `NotificationRecipes` e mantem a integracao com o restante do app.
- `NotificationHelper`: dispara, atualiza, agrupa, cancela e registra log de payload.
- `PendingIntentFactory`: centraliza `PendingIntent` com flags imutaveis.
- `SchedulerHelper` e `ScheduledNotificationReceiver`: agendamento local curto para testes em background.
- `NotificationActionReceiver`: recebe actions/deleteIntent e registra debug.
- `StudyGuideActivity`, `ScenarioDetailActivity`, `NotificationTargetActivity`: apoio didatico e deep link simples.

## Canais criados

- `basic_default`: importance DEFAULT para notificacoes simples.
- `basic_high`: importance HIGH para comparacoes basicas.
- `popup_high`: importance HIGH com som/vibracao para heads-up lab.
- `silent_low`: importance LOW e silencioso.
- `alarm_high`: importance HIGH para alarm/call/full-screen experiments.
- `message_high`: importance HIGH para mensagens e actions.
- `ongoing_low`: importance LOW para ongoing.
- `grouped_default`: importance DEFAULT para agrupadas.

Depois que um canal e criado, Android trata `importance`, som e vibracao como configuracao controlada pelo usuario/sistema. Recriar o canal pelo app nao deve sobrescrever escolhas feitas nas settings.

## Cenarios existentes

- Notificacao simples padrao.
- Simples com prioridade/importancia alta.
- Tentativa explicita de popup / heads-up.
- Silenciosa.
- Com som.
- Com vibracao.
- Com som + vibracao.
- Com acao de abrir Activity.
- Com 2 ou mais actions.
- BigTextStyle.
- BigPictureStyle.
- InboxStyle.
- Large icon com bitmaps de 32dp, 64dp, 128dp e 256dp.
- Progresso deterministico.
- Progresso indeterminado.
- Atualizavel com mesmo ID.
- Persistente/ongoing.
- Auto-cancel.
- Agrupada com group summary e filhos.
- Badge/count relevante.
- Categorias `message`, `alarm`, `call`, `reminder`, `event`, `promo`.
- Prioridade maxima compat dentro de canal HIGH.
- Comparacao entre canais LOW, DEFAULT e HIGH.
- Foreground popup.
- Background popup via agendamento.
- Tela ligada/bloqueada com lockscreen visibility.
- Full-screen intent experimental, separado de heads-up.
- DND/bypass como estudo dependente de configuracao do sistema.
- Atualizacao de notificacao ja exibida.

## Como testar popup / heads-up

1. Conceda a permissao de notificacao no Android 13+.
2. Abra `Settings` ou `Canal` e confirme se `popup_high`, `alarm_high` e `message_high` continuam com importance HIGH.
3. Use filtros `Popup / Heads-up Lab` e `Channels`.
4. Dispare `Tentativa explicita de popup / heads-up`, `Som + vibracao`, `Categoria alarm`, `Categoria call`, `Canal HIGH` e `Prioridade maxima compat`.
5. Para background, toque em `Agendar 8s` e pressione Home antes do disparo.
6. Para lockscreen, agende ou dispare, bloqueie a tela e compare conteudo/alerta.
7. Teste DND ligado/desligado e altere manualmente a importance do canal para observar diferencas.

Maior chance de heads-up: canal HIGH real no sistema, notificacoes permitidas, categoria apropriada (`alarm`, `call`, `message`), som/vibracao habilitados e DND/desempenho do fabricante sem bloqueio.

Menor chance: canal LOW, notificacao silenciosa, canal bloqueado, POST_NOTIFICATIONS negada, DND ativo ou app/canal com alertas desativados pelo usuario.

## Limitacoes e variacoes esperadas

- Heads-up e decisao do sistema, nao uma garantia direta do app.
- Android 8+ prioriza Notification Channels sobre `NotificationCompat` priority.
- Android 13+ exige `POST_NOTIFICATIONS` para notificacoes comuns.
- Full-screen intent nao e heads-up; e um mecanismo separado para casos urgentes reais e pode ser restringido por versoes recentes/fabricantes.
- DND pode bloquear som, vibracao e popup; bypass depende de politica e configuracao manual.
- Lockscreen visibility depende das preferencias de privacidade do usuario.
- Emuladores podem nao reproduzir vibracao, lockscreen, DND, OEM skins e politicas de bateria de aparelhos fisicos.
- Samsung, Xiaomi, Motorola, Pixel e outros fabricantes podem customizar ranking, exibicao e throttling de notificacoes.
