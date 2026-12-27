<div align="center">

<img src="assets/chrono-portal.webp" alt="Chrono Portal" width="96" />

# Chrono Portal

**Кольца искр, короткая пауза, и вы у выбранной точки.**

![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-558B2F?style=flat-square)
![Fabric](https://img.shields.io/badge/Loader-Fabric-DBB68B?style=flat-square)
[![GitHub Releases](https://img.shields.io/badge/GitHub-Releases-24292F?style=flat-square&logo=github)](https://github.com/MrMentality/Chrono-Portal/releases)
[![Modrinth](https://img.shields.io/badge/Modrinth-Project-1BD96A?style=flat-square&logo=modrinth)](https://modrinth.com/mod/mentalitys-chrono-portal)

[English](../readme.md) · [Список изменений](releases/1.3.0.ru.md) · [Сборка из исходников](BUILD.md)

</div>

Chrono Portal меняет телепортацию в [MR Portal](https://github.com/MrMentality/MR-Portal). Выберите точку в привычном меню или нажмите клавишу быстрого перехода к избранной точке (**Quick Favorite**). Принадлежность точек, ограничения измерений, оплата перехода и перезарядка посоха остаются за базовым модом.

## Как проходит телепортация

1. **Подготовка.** Вокруг ног, пояса и головы появляются кольца искр, а по спирали поднимаются частицы. До переноса игрок остаётся на месте.
2. **Переход.** Разлом вспыхивает. В точке отправления слышен звон аметиста, в точке прибытия — звук телепортации плода хоруса.
3. **Затухание.** Частицы рассеиваются. Разлом при отправлении привязан к телу и может закрывать центр обзора. Эффекты частиц видит сам путешественник, а не все игроки поблизости.

Задержки задаются в настройках MR Portal: `portalOpenDelay` для меню и `quickFavoritePortalDelayTicks` для избранной точки. Обе измеряются в тиках. При быстром переходе сразу начинается **подготовка**, а не сам перенос. Отдельной настройки задержки у Chrono нет.

## Установка

1. Нужны Minecraft **1.20.1**, Java **17+**, Fabric Loader **0.18.4+** и [Fabric API](https://modrinth.com/mod/fabric-api).
2. Установите [MR Portal 2.3.0](https://modrinth.com/mod/mr-portal/version/bpZ5E5zH) или совместимую более новую версию. Без базового мода аддон не работает.
3. Скачайте `chrono-portal-1.3.0.jar` с [Modrinth](https://modrinth.com/mod/mentalitys-chrono-portal) или [GitHub Releases](https://github.com/MrMentality/Chrono-Portal/releases/tag/1.3) и положите в папку `mods/` рядом с базовым модом. Для сетевой игры установите на сервер и на каждый клиент. Файл `-sources.jar` устанавливать не нужно.

[Документация](README.md) · [Сообщить о проблеме](https://github.com/MrMentality/Chrono-Portal/issues) · [Лицензия: GPL-3.0-only](../LICENSE)
