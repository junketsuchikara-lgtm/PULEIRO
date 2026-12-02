# Permissões e serviços

- ACCESS_MEDIA_LOCATION: Lê dados de localização em metadados de imagens.
- CAPTURE_AUDIO_OUTPUT: Permissão protegida pelo sistema.
- MODIFY_AUDIO_SETTINGS: Altera roteamento e configurações de áudio.
- RECORD_AUDIO: Grava áudio ou habilita chamadas de voz/vídeo.
- CAMERA: Captura fotos/vídeos ou habilita câmera no WebRTC.
- HIGH_SAMPLING_RATE_SENSORS: Permite amostragem elevada de sensores.
- READ_MEDIA_IMAGES: Acesso às imagens compartilhadas no aparelho.
- READ_MEDIA_VIDEO: Acesso aos vídeos compartilhados.
- READ_MEDIA_AUDIO: Acesso a arquivos de áudio compartilhados.
- READ_MEDIA_VISUAL_USER_SELECTED: Acesso parcial às imagens/vídeos escolhidos.
- MANAGE_MEDIA: Gerencia itens de mídia em situações autorizadas.
- REQUEST_INSTALL_PACKAGES: Acesso especial; distribuição sujeita a política.
- CALL_PHONE: Inicia chamadas telefônicas.
- ANSWER_PHONE_CALLS: Permite atender chamadas recebidas.
- MANAGE_OWN_CALLS: Uso em integração de chamadas ConnectionService.
- VIBRATE: Controla o motor de vibração.
- POST_NOTIFICATIONS: Solicita autorização para notificações no Android 13+.
- WAKE_LOCK: Mantém CPU ativa durante operações definidas.
- RECEIVE_BOOT_COMPLETED: Recebe evento de inicialização; não libera execução irrestrita.
- BIND_NOTIFICATION_LISTENER_SERVICE: Serviço com ativação manual nas configurações.
- ACCESS_NOTIFICATION_POLICY: Acesso especial à política de notificações.
- SYSTEM_ALERT_WINDOW: Autorizar exibição sobre outros apps.
- WRITE_SETTINGS: Acesso especial às configurações.
- QUERY_ALL_PACKAGES: Visibilidade ampla; sujeita a política.
- USE_FULL_SCREEN_INTENT: Uso limitado principalmente a chamadas e alarmes.
- BIND_ACCESSIBILITY_SERVICE: Serviço dedicado com ativação manual.
- CAPTURE_VIDEO_OUTPUT: Permissão protegida do sistema.
- BIND_VPN_SERVICE: Requer VpnService, consentimento e implementação.
- FOREGROUND_SERVICE: Permissão-base para serviço com notificação.
- FOREGROUND_SERVICE_DATA_SYNC: Upload, download e sincronização.
- FOREGROUND_SERVICE_MEDIA_PLAYBACK: Áudio/vídeo em segundo plano.
- FOREGROUND_SERVICE_CAMERA: Captura contínua em caso permitido.
- FOREGROUND_SERVICE_MICROPHONE: Captura contínua em caso permitido.
- FOREGROUND_SERVICE_CONNECTED_DEVICE: Conexão contínua com periféricos.
- FOREGROUND_SERVICE_MEDIA_PROJECTION: Exige consentimento MediaProjection.
- FOREGROUND_SERVICE_PHONE_CALL: Integração de chamadas e elegibilidade.
- FOREGROUND_SERVICE_REMOTE_MESSAGING: Continuidade de mensagens entre dispositivos.
- FOREGROUND_SERVICE_MEDIA_PROCESSING: Processamento demorado de mídia; limite de tempo.
- FOREGROUND_SERVICE_SPECIAL_USE: Exige subtipo e justificativa.
- FOREGROUND_SERVICE_SYSTEM_EXEMPTED: Somente para apps elegíveis.

Uma permissão declarada não é autorização concedida. Health Connect precisa da biblioteca/API Health Connect e do fluxo de autorização próprio; as permissões android.permission.health.* não são solicitadas pelo diálogo genérico desta base. Acessibilidade, VPN, leitor de notificações e administração do dispositivo exigem consentimento e implementação específica. Os componentes gerados são pontos de partida.

Tipos de serviço selecionados: mediaProcessing, microphone, camera, mediaProjection, connectedDevice, location, dataSync, systemExempted. Verifique elegibilidade, regras de tempo e início em segundo plano na documentação Android.
