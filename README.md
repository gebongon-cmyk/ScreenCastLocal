# ScreenCastLocal

Android-проект для локальной трансляции экрана телефона на Android TV по Wi-Fi.

## Сборка APK

Проект содержит GitHub Actions workflow. После загрузки в репозиторий и push в `main` GitHub автоматически соберёт debug APK.

> Текущая версия содержит базовый интерфейс и системное разрешение MediaProjection. Реальная передача видеопотока на конкретный ТВ-приёмник требует отдельного receiver/protocol слоя и зависит от поддержки Google Cast/Miracast на телевизоре.
