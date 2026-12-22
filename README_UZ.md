# XS UC — Native Android boshlang‘ich loyiha

## APK yig‘ish (GitHub orqali)
1. Ushbu loyihadagi fayllarni GitHub repository (`xs-uc-android`) ichiga yuklang.
2. `Actions` bo‘limini oching.
3. `Build XS UC APK` workflow avtomatik ishga tushadi (yoki `Run workflow` bosing).
4. Tugagach, workflow sahifasidagi `Artifacts` qismidan `XS-UC-debug` faylini yuklab oling.
5. ZIP ichidagi `app-debug.apk` — sinov APK.

## Muhim
- Bu hozircha native Android UI prototipi. Login, real balans, referal, vazifalar va admin boshqaruvi hali Flask server API bilan ulanmagan.
- Keyingi bosqichda mavjud Flask backend uchun xavfsiz API endpointlar qo‘shiladi va Android ilovasi ulanadi.
- Haqiqiy UC yuborish avtomatik emas; so‘rovlar qo‘lda ko‘rib chiqilishi kerak.
- Public release uchun HTTPS API, server xavfsizligi va release signing kerak bo‘ladi.
