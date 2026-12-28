# Sandevistan (Forge 1.20.1)

Каркас мода (Шаг 1): имплант Сандевистан с замедлением времени, перегревом,
afterimage-эффектом, слотом Curios и 3D-моделью на спине (GeckoLib).

## Зависимости
- Minecraft Forge 1.20.1 (47.4.x), Java 17
- Curios API 5.4.x (https://www.curseforge.com/minecraft/mc-mods/curios)
- GeckoLib 4.4.x
- PlayerAnimator 1.0.2-rc1+1.20 (dev.kosmx.player-anim)

## Сборка
1. Установи JDK 17.
2. Распакуй архив в пустую папку.
3. Сгенерируй Gradle wrapper (в архиве только gradle-wrapper.properties,
   сам wrapper-скрипт и jar нужно получить локально):

   gradle wrapper --gradle-version 8.1.1

   (или скопируй gradlew, gradlew.bat и gradle-wrapper.jar из свежего MDK
   https://files.minecraftforge.net/net/minecraftforge/forge/index_1.20.1.html)

4. gradlew build — каркас собирается, зависимости подтянутся из maven.

## Структура
- mixin/          — точки вклинивания (Шаг 3: замедление времени, Шаг 4: рендер)
- core/           — SandevistanManager, capability, TimeSlowController (Шаг 2-3)
- network/        — SimpleChannel и пакеты (Шаг 2)
- client/         — клавиша R, HUD, afterimage, виньетка, анимации (Шаг 4)
- resources/data/sandevistan/curios — кастомный слот Implant (датапак Curios)

## Дорожная карта
- Шаг 2: регистрация предмета, capability игрока, слот Curios, SimpleChannel
- Шаг 3: Mixin на замедление времени + система перегрева
- Шаг 4: afterimage-рендер, HUD-индикатор, анимация активации

## Замена заглушек
- geo/spine_implant.geo.json — замените на модель из Blockbench (Blockbench format, GeckoLib plugin)
- textures — положите свои png вместо заглушек
