# Game Booster — প্রথম Android প্রজেক্ট

এটি Game Booster অ্যাপের প্রথম বেসিক প্রজেক্ট। অ্যাপের নাম শুধু **Game Booster**।
RHST আপাতত ছোট টেক্সট মার্ক হিসেবে আছে; তোমার আসল লোগো পরের ধাপে drawable asset হিসেবে বসাতে হবে।

## APK বানানোর সহজ অনলাইন পদ্ধতি (GitHub Actions)

1. GitHub-এ সাইন ইন করে একটি নতুন repository তৈরি করো, নাম `GameBooster`।
2. এই ZIP-এর ভেতরের সব ফাইল repository-তে আপলোড করো (ফোল্ডার কাঠামো একই রাখবে)।
3. `Actions` ট্যাবে গিয়ে `Build Game Booster APK` workflow চালাও।
4. কাজ শেষ হলে workflow run-এর নিচে `Artifacts` থেকে `Game-Booster-debug-APK` ডাউনলোড করো।
5. ZIP খুললে `app-debug.apk` পাবে। এটি পরীক্ষামূলক debug APK, Play Store release নয়।

## গুরুত্বপূর্ণ সীমাবদ্ধতা

- FPS/CPU/GPU/Ping এখন বাস্তব ডিভাইস ডেটা নয়; ড্যাশবোর্ডে ড্যাশ দেখানো হয়েছে।
- Side Menu Preview এখন শুধু অ্যাপের ভিতরের নমুনা প্যানেল; অন্য গেমের ওপর ভাসমান overlay এখনও তৈরি হয়নি।
- Display, vibration, floating apps, screen recording ও network features পরের ধাপে Android permission/API অনুযায়ী তৈরি করতে হবে।
- তোমার আসল RHST লোগো ফাইল এই প্রজেক্টে নেই; সেটি দিলে পরের ধাপে যুক্ত করা যাবে।
- Debug APK ব্যক্তিগত পরীক্ষার জন্য। শেয়ার বা Play Store প্রকাশের আগে release signing, privacy policy, পরীক্ষা এবং Android নীতিমালা যাচাই দরকার।
