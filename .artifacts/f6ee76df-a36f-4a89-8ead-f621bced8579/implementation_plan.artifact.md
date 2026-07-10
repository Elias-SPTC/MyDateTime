# Plano de Implementação - Ação de Toque Infalível (Proxy Activity)

Implementar uma atividade intermediária invisível para garantir que o widget abra o relógio e a agenda em dispositivos com restrições severas (Poco/Xiaomi).

## Mudanças Propostas

### 1. Novo Componente: Proxy Activity

#### [NOVO] [WidgetActionActivity.kt](file:///home/elias/AndroidStudioProjects/MyDateTime/app/src/main/java/com/example/mydatetime/WidgetActionActivity.kt)
- Criar uma Activity que não possui interface (transparente).
- No `onCreate`, ler um parâmetro ("action") e disparar o app correspondente (Relógio ou Calendário).
- Finalizar a si mesma (`finish()`) imediatamente após o disparo.

### 2. Configuração do Sistema

#### [MODIFICAR] [AndroidManifest.xml](file:///home/elias/AndroidStudioProjects/MyDateTime/app/src/main/AndroidManifest.xml)
- Registrar a `WidgetActionActivity`.
- Aplicar o tema `@android:style/Theme.Translucent.NoTitleBar` para que ela seja invisível ao usuário.

### 3. Atualização do Widget

#### [MODIFICAR] [RetroClockWidget.kt](file:///home/elias/AndroidStudioProjects/MyDateTime/app/src/main/java/com/example/mydatetime/RetroClockWidget.kt)
- Alterar as ações de clique para abrir a nossa `WidgetActionActivity` em vez de tentar abrir os apps de sistema diretamente.
- Passar o extra `"action" = "clock"` ou `"action" = "calendar"`.

## Plano de Verificação

### Verificação Manual
- Instalar a nova versão.
- Tocar no relógio: A `WidgetActionActivity` deve abrir (invisivelmente) e disparar o Relógio.
- Tocar na data: A `WidgetActionActivity` deve abrir e disparar a Agenda.
