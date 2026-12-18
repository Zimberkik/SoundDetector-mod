# SoundDetector

Forge 1.8.9 - logs every sound the client plays into sounds_log.txt with timestamps. Find out what that noise is.

**Minecraft:** 1.8.9 · **Лоадер:** Forge

## Что делает

- Пишет все проигрываемые звуки в sounds_log.txt с таймстампами
- Буфер сбрасывается раз в секунду — ничего не теряется при выходе
- Клавиша переключения и ON/OFF прямо в чате
- Настройка через forge config

## 📦 Готовый файл

| Куда | Файл |
|---|---|
| `1.8.9-forge/bin` | `SoundDetector-1.0.jar` |

## 🚀 Установка

1. Поставить **Forge** для Minecraft **1.8.9**.
2. Кинуть jar из `bin/` в `.minecraft/mods`.

## 🔨 Сборка

```powershell
cd '1.8.9-forge'
.\gradlew.bat build
```

Готовый jar появится в `build/libs/`.

> Нужен JDK: **21** для Fabric 1.21.x, **8** для Forge 1.16.5 и 1.8.9 (там ещё старый Gradle 4.5).

## 📄 Лицензия

MIT — делай что хочешь, только сохрани копирайт. См. [LICENSE](LICENSE).

---

Часть коллекции **ZimSoft** → [все проекты](https://github.com/Zimberkik)
