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


## Шаг 4. Финальная полировка (v1.0.0)

### Исправления совместимости с маппингами 1.20.1
- `C2SActivatePacket`: `findFirstCurio(player, item)` — игрок всегда первый аргумент.
- `PlayerEvents`: синхронизация себе идёт 5-аргументным `S2CSyncStatePacket` (UUID первым).
- `SandevistanItem.getEquipSound` возвращает `ICurio.SoundInfo`.
- `SpineImplantRenderer`: `EntityModel` импортируется из `net.minecraft.client.model`.
- `AfterimageRenderer`: повороты фантома через `setYRot`/`setXRot`, поле `attackTime` не используется.
- `TintedBufferSource`: реализованы все методы `VertexConsumer`, включая `overlayCoords(int,int)`, `defaultColor`, `unsetDefaultColor`.
- `SandevistanAnimator`: `PlayerAnimationRegistry.getAnimation` типизирован как `KeyframeAnimation`.

### Сброс способности при снятии импланта
- `SandevistanItem.onUnequip`: при снятии предмета способность принудительно выключается на сервере (со звуком деактивации и рассылкой синка).
- Страховка в `PlayerEvents.onPlayerTick`: раз в 40 тиков сервер проверяет, что имплант всё ещё надет в Curios; если нет — `setActive(false)`. Мир не может остаться замедленным навсегда.

### Регистрация Mixin (проверено)
- `sandevistan.mixins.json` подключён через блок `mixin { config }` в build.gradle и атрибут `MixinConfigs` в манифесте jar.
- В `mods.toml` mixin-конфиг НЕ прописывается (это Fabric-конвенция) — для Forge достаточно манифеста, работа в обычном лаунчере обеспечена атрибутом `MixinConfigs`.

### Ассеты
- Детализированная геометрия `assets/sandevistan/geo/sandevistan.geo.json` (пластина, 3 позвонка, излучатель, 2 вентиля) — продублирована в `models/geo/` для справки; рендер читает именно `geo/` (конвенция GeckoLib 4).
- Текстуры: `textures/item/sandevistan.png` (иконка 16x16), `textures/slot/empty_implant_slot.png` (иконка слота, подключена в `data/sandevistan/curios/slots/implant.json`), `textures/entity/sandevistan.png` (текстура модели 64x64), `textures/item/sandevistan_armor.png` (вариант 32x32).
- Анимации: GeckoLib idle-пульс + активация (`animations/sandevistan.animation.json`), анимация рывка игрока для PlayerAnimator — `player_animation/sandevistan_activate.json` (PlayerAnimator грузит анимации только из папки `player_animation/`, путь `animations/*.animation.json` он не читает).
- Локализация en/ru дополнена: описание механик, название слота Implant, категория и клавиша R в настройках управления.

### Сборка и установка
1. `gradlew build` (JDK 17, Gradle wrapper 8.1.x).
2. Готовый мод: `build/libs/sandevistan-1.0.0.jar`.
3. Положить jar в `mods/` вместе с Curios, GeckoLib 4 и PlayerAnimator.
4. В игре: надеть имплант в слот Implant (вкладка Curios), активация — R.
