AZMIR PC LOGO - GitHub Actions workflow

এই ZIP-এ GitHub Actions workflow দুইভাবে রাখা হয়েছে:

1) আসল GitHub workflow:
   .github/workflows/build-apk.yml
   এই hidden folder-টি GitHub repository-তে ঠিক এই path-এ থাকতে হবে।

2) সহজে দেখার জন্য visible copy:
   GITHUB-ACTIONS-FILE/build-apk.yml
   এটি শুধু দেখার/কপি করার সুবিধার জন্য। GitHub Actions এটি নিজে থেকে চালাবে না।

Android File Manager-এ .github folder না দেখালে:
- File Manager settings থেকে Show hidden files চালু করুন।
- অথবা GitHub repository-তে Add file > Create new file নির্বাচন করুন।
- Filename হিসেবে লিখুন: .github/workflows/build-apk.yml
- visible copy-এর build-apk.yml-এর সম্পূর্ণ লেখা সেখানে paste করে Commit করুন।

Login key: AE1122
