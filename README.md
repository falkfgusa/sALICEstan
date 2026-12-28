# Sandevistan (Forge 1.20.1)

Шаг 2: базовая логика импланта.

Что добавлено:
- Предмет Sandevistan (registry/ModItems), вкладка "Combat".
- Слот Curios "implant" (датапак из Шага 1), предмет вставляется в него.
- Capability игрока: нагрев (600 тиков = 30 с), перегрев (300 тиков = 15 с),
  остывание, урон и частицы при перегреве (core/).
- SimpleChannel и пакеты: C2SActivatePacket, S2CSyncStatePacket (network/).
- Клавиша R (client/KeyBinds), отправка пакета активации (client/ClientEvents).
- Звуки активации/деактивации/перегрева (registry/ModSounds, sounds.json,
  плейсхолдерные .wav в assets/sandevistan/sounds/ — замените своими ogg).
- Рецепт: data/sandevistan/recipes/sandevistan.json.

Сборка: gradlew build. Gradle wrapper (gradlew/gradlew.bat/gradle-wrapper.jar)
возьмите из свежего Forge MDK или сгенерируйте: gradle wrapper --gradle-version 8.1.1.


## Step 3 - Time slow, visuals, GeckoLib, PlayerAnimator

- Mixins: ServerLevelMixin + LevelEntityTickMixin (server/client levels), LevelBlockEntityTickMixin.
  4 of 5 ticks are skipped for entities and block entities while a Sandevistan is active.
  Players always tick at full speed.
- Afterimage: client-side RemotePlayer ghosts, tinted green->teal, ~0.7s fade, rendered at
  RenderLevelStageEvent.AFTER_PARTICLES.
- HUD: teal vignette + heat bar + blinking overheat indicator (RegisterGuiOverlaysEvent).
- GeckoLib: geo/sandevistan.geo.json + animations, spine renderer registered via CuriosRendererRegistry.
- PlayerAnimator: assets/sandevistan/player_animation/sandevistan_activate.json.
- Client mixin config (mixins.client.json) removed intentionally - the client timer is not modified.
