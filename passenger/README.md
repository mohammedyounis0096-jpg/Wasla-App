# Wasla Passenger
تطبيق الركاب لمنصة وصلة لطلب سيارات الأجرة.

## التقنية
- Native Android / Kotlin
- Jetpack Compose / Material 3

## البناء
يتطلب JDK 17 و Android SDK 35.
```bash
gradle assembleDebug
```
APK: `app/build/outputs/apk/debug/app-debug.apk`

## النسخة الحالية
واجهة MVP تفاعلية تشمل الرئيسية، إدخال نقطة الانطلاق والوجهة، تبويب الرحلات والحساب، وطلباً تجريبياً محلياً. لم يتم بعد ربط الخرائط الحية أو GPS أو الخادم أو الدفع أو نظام السائقين.
