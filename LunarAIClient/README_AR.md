# Lunar AI Client — Android starter

مشروع أولي لمرافق Minecraft Bedrock على Android بواجهة داكنة مستوحاة من Lunar Client.

## الموجود في هذه النسخة
- شاشة رئيسية تجريبية بطابع Lunar.
- أزرار Singleplayer / Multiplayer / Options تصميمية فقط.
- زر مساعد عائم يعمل بعد منح إذن الظهور فوق التطبيقات.
- واجهة عربية وهوية أولية للمشروع.

## غير المنفذ بعد
- لا يحوّل Bedrock إلى Java ولا يستبدل قوائم اللعبة الداخلية بالكامل.
- لا يلتقط الشاشة أو يرسلها إلى ChatGPT.
- لا يوجد اتصال API أو محادثة فعلية.
- لا يوجد تحكم تلقائي باللاعب أو Auto Play.

## البناء
شغّل GitHub Actions من تبويب Actions أو نفّذ workflow_dispatch. عند نجاح البناء سيظهر APK ضمن Artifacts باسم LunarAIClient-debug-apk.

للبناء محلياً افتح المجلد في Android Studio حديث مع Android SDK Platform 35.

## الأمان والقيود
- لا تضع مفتاح OpenAI API داخل تطبيق Android؛ استخدم خادماً وسيطاً.
- التقاط الشاشة يتطلب موافقة MediaProjection الصريحة.
- التحكم عبر Accessibility يتطلب خدمة مستقلة وتفعيل المستخدم لها.
- Bedrock لا يتحول إلى محرك Java؛ المشروع واجهة مرافق/Overlay ولا يعدّل محرك اللعبة.
