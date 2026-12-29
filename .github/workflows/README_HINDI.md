# Woodgram Hisab Dost — Android V1 starter

यह Android Studio/Gradle starter project है। अभी इसमें तीन account tabs और basic income/expense entry का demo UI है।

## अभी क्या शामिल है
- Woodgram Furniture, AK Timber और Personal खाते
- ₹0 opening balance
- जमा/खर्च entry का शुरुआती UI
- Firebase Auth और Firestore dependencies पहले से जोड़ी गई हैं
- GitHub Actions workflow से debug APK build

## जरूरी सीमाएँ
यह V1 starter अभी production-ready accounting app नहीं है। Entries फिलहाल app की memory में रहती हैं; app बंद होने पर सुरक्षित नहीं रहतीं। Room database persistence, customer/supplier ledgers, reports, export, authentication, Firestore sync, backup/restore और security rules जोड़ना बाकी है। Firebase Cloud Backup अभी सक्रिय नहीं है।

## Firebase जोड़ने के चरण
1. Firebase Console में नया Android project बनाएं।
2. Android app package name `in.woodgram.hisabdost` रखें।
3. `google-services.json` डाउनलोड करें और `app/` folder में रखें।
4. Firebase Authentication में Email/Password enable करें।
5. Cloud Firestore बनाएं और production security rules लगाएं। Test mode को production में न छोड़ें।
6. इस project को GitHub repository में upload करें।

## फोन से APK build
1. GitHub पर नया repository बनाएं।
2. ZIP extract करके सभी files repository में upload करें।
3. GitHub repository → Actions → Build Android APK → Run workflow.
4. Build पूरा होने पर Artifacts से `Woodgram_Hisab_Dost` डाउनलोड करें।
5. ZIP artifact extract करके `app-debug.apk` install करें।

APK debug build है; सार्वजनिक वितरण से पहले release signing, database persistence, backup tests और security review जरूरी हैं।
