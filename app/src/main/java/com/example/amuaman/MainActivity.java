package com.rafiq.muslim;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import android.graphics.Typeface;
import java.util.*;

public class MainActivity extends Activity {

    // ألوان التطبيق
    final int GREEN = Color.rgb(20, 82, 59);
    final int LIGHT = Color.rgb(239, 246, 240);
    final int GOLD = Color.rgb(212, 177, 102);

    LinearLayout root;
    LinearLayout content;

    String[] prayers = {
            "الفجر", "الظهر", "العصر", "المغرب", "العشاء"
    };

    String[] prayerTimes = {
            "05:00", "12:00", "15:30", "18:00", "19:30"
    };

    String[] surahs = {
            "الفاتحة", "البقرة", "آل عمران", "النساء",
            "المائدة", "الأنعام", "الأعراف", "الأنفال",
            "التوبة", "يونس", "هود", "يوسف",
            "الرعد", "إبراهيم", "الحجر", "النحل",
            "الإسراء", "الكهف", "مريم", "طه",
            "الأنبياء", "الحج", "المؤمنون", "النور",
            "الفرقان", "الشعراء", "النمل", "القصص",
            "العنكبوت", "الروم", "لقمان", "السجدة",
            "الأحزاب", "سبأ", "فاطر", "يس",
            "الصافات", "ص", "الزمر", "غافر",
            "فصلت", "الشورى", "الزخرف", "الدخان",
            "الجاثية", "الأحقاف", "محمد", "الفتح",
            "الحجرات", "ق", "الذاريات", "الطور",
            "النجم", "القمر", "الرحمن", "الواقعة",
            "الحديد", "المجادلة", "الحشر", "الممتحنة",
            "الصف", "الجمعة", "المنافقون", "التغابن",
            "الطلاق", "التحريم", "الملك", "القلم",
            "الحاقة", "المعارج", "نوح", "الجن",
            "المزمل", "المدثر", "القيامة", "الإنسان",
            "المرسلات", "النبأ", "النازعات", "عبس",
            "التكوير", "الانفطار", "المطففين", "الانشقاق",
            "البروج", "الطارق", "الأعلى", "الغاشية",
            "الفجر", "البلد", "الشمس", "الليل",
            "الضحى", "الشرح", "التين", "العلق",
            "القدر", "البينة", "الزلزلة", "العاديات",
            "القارعة", "التكاثر", "العصر", "الهمزة",
            "الفيل", "قريش", "الماعون", "الكوثر",
            "الكافرون", "النصر", "المسد", "الإخلاص",
            "الفلق", "الناس"
    };

    String[] duas = {
            "الحمد لله الذي أحيانا بعدما أماتنا وإليه النشور.",
            "باسمك اللهم أموت وأحيا.",
            "رب زدني علماً.",
            "أستغفر الله العظيم وأتوب إليه.",
            "اللهم إني أسألك العفو والعافية.",
            "اللهم اهدني وسددني."
    };

    String[] advice = {
            "حافظ على صلاتك فهي صلة بينك وبين الله.",
            "ابدأ يومك بذكر الله.",
            "خصص وقتاً يومياً لقراءة القرآن.",
            "عامل الناس بالكلمة الطيبة.",
            "أكثر من الاستغفار.",
            "لا تنس أذكار الصباح والمساء."
    };

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        createNotificationChannel();
        showHome();
    }

    // إنشاء الواجهة
    void createBase(String title) {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(LIGHT);

        TextView header = new TextView(this);
        header.setText("رفيق المسلم");
        header.setTextColor(Color.WHITE);
        header.setTextSize(25);
        header.setTypeface(null, Typeface.BOLD);
        header.setGravity(Gravity.CENTER);
        header.setPadding(15, 25, 15, 25);
        header.setBackgroundColor(GREEN);

        root.addView(header);

        TextView pageTitle = new TextView(this);
        pageTitle.setText(title);
        pageTitle.setTextSize(22);
        pageTitle.setTextColor(GREEN);
        pageTitle.setTypeface(null, Typeface.BOLD);
        pageTitle.setPadding(16, 15, 16, 10);

        root.addView(pageTitle);

        ScrollView scroll = new ScrollView(this);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(12, 8, 12, 12);

        scroll.addView(content);

        root.addView(scroll, new LinearLayout.LayoutParams(
                -1, 0, 1
        ));

        LinearLayout nav = new LinearLayout(this);
        nav.setBackgroundColor(Color.WHITE);
        nav.setOrientation(LinearLayout.HORIZONTAL);

        String[] navItems = {
                "الرئيسية", "القرآن", "الصلاة", "الأدعية", "التعلم"
        };

        for (String item : navItems) {
            Button b = new Button(this);
            b.setText(item);
            b.setTextSize(10);
            b.setTextColor(GREEN);
            b.setPadding(1, 4, 1, 4);

            nav.addView(b, new LinearLayout.LayoutParams(
                    0, 60, 1
            ));

            b.setOnClickListener(v -> navigate(item));
        }

        root.addView(nav);
        setContentView(root);
    }

    void navigate(String page) {
        switch (page) {
            case "الرئيسية": showHome(); break;
            case "القرآن": showQuran(); break;
            case "الصلاة": showPrayer(); break;
            case "الأدعية": showDuas(); break;
            case "التعلم": showLearning(); break;
        }
    }

    TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextColor(GREEN);
        t.setTextSize(size);
        t.setPadding(10, 12, 10, 12);
        return t;
    }

    void addText(String value, int size) {
        content.addView(text(value, size));
    }

    void addButton(String title, Runnable action) {
        Button b = new Button(this);
        b.setText(title);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(GREEN)
        );

        content.addView(b);

        b.setOnClickListener(v -> action.run());
    }

    void showHome() {
        createBase("الرئيسية");

        addText(
                "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                24
        );

        addText(
                "أهلاً بك في رفيق المسلم",
                20
        );

        addText(
                "رفيقك لقراءة القرآن والذكر والمحافظة على الصلاة.",
                17
        );

        addButton("📖 القرآن الكريم", () -> showQuran());
        addButton("🕌 مواقيت الصلاة", () -> showPrayer());
        addButton("🤲 الأدعية والأذكار", () -> showDuas());
        addButton("📚 تعلم قراءة القرآن", () -> showLearning());

        int day = Calendar.getInstance().get(Calendar.DAY_OF_YEAR);

        addText("🌿 نصيحة اليوم", 21);
        addText(advice[day % advice.length], 18);
    }

    // شاشة القرآن
    void showQuran() {
        createBase("القرآن الكريم");

        addText(
                "اختر سورة من القرآن الكريم",
                18
        );

        for (int i = 0; i < surahs.length; i++) {
            final String surah = surahs[i];
            final int number = i + 1;

            addButton(
                    number + " - " + surah,
                    () -> openSurah(surah, number)
            );
        }
    }

    void openSurah(String surah, int number) {
        createBase(surah);

        addText("سورة " + surah, 25);
        addText("رقم السورة: " + number, 18);

        addText(
                "سيتم ربط نص المصحف الكامل بهذه الصفحة من ملفات القرآن المحلية.",
                18
        );

        addButton("▶ الاستماع للسورة", () -> {
            Toast.makeText(
                    this,
                    "أضف ملف التلاوة داخل ملفات التطبيق لتشغيله أوفلاين.",
                    Toast.LENGTH_LONG
            ).show();
        });

        addButton("🔖 حفظ موضع القراءة", () -> {
            getSharedPreferences("quran", MODE_PRIVATE)
                    .edit()
                    .putInt("lastSurah", number)
                    .putString("lastSurahName", surah)
                    .apply();

            Toast.makeText(
                    this,
                    "تم حفظ موضع السورة",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    // مواقيت الصلاة
    void showPrayer() {
        createBase("مواقيت الصلاة");

        addText(
                "يمكن تعديل المواقيت حسب مدينتك.",
                16
        );

        addText(
                "تنبيه قبل الصلاة بخمس دقائق",
                20
        );

        for (int i = 0; i < prayers.length; i++) {
            final int index = i;

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.VERTICAL);
            row.setPadding(8, 10, 8, 10);

            TextView name = text(prayers[i], 18);
            EditText time = new EditText(this);

            time.setSingleLine(true);
            time.setHint("مثال: 05:15");
            time.setText(prayerTimes[i]);

            row.addView(name);
            row.addView(time);

            Button save = new Button(this);
            save.setText("حفظ وتفعيل تنبيه قبل الصلاة");

            row.addView(save);
            content.addView(row);

            save.setOnClickListener(v -> {
                String value = time.getText().toString().trim();

                if (!value.matches("\\\\d{2}:\\\\d{2}")) {
                    Toast.makeText(
                            this,
                            "أدخل الوقت بصيغة 05:30",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                prayerTimes[index] = value;

                getSharedPreferences("prayers", MODE_PRIVATE)
                        .edit()
                        .putString(prayers[index], value)
                        .apply();

                scheduleReminder(index, value);

                Toast.makeText(
                        this,
                        "تم حفظ تنبيه " + prayers[index],
                        Toast.LENGTH_LONG
                ).show();
            });
        }

        addText(
                "ملاحظة: أدخل مواقيت الصلاة الصحيحة لمدينتك. " +
                "التطبيق يبرمج التذكير قبل الموعد بخمس دقائق.",
                16
        );
    }

    // جدولة تنبيه قبل الصلاة
    void scheduleReminder(int index, String time) {
        try {
            String[] parts = time.split(":");

            int hour = Integer.parseInt(parts[0]);
            int minute = Integer.parseInt(parts[1]);

            Calendar calendar = Calendar.getInstance();

            calendar.set(Calendar.HOUR_OF_DAY, hour);
            calendar.set(Calendar.MINUTE, minute);
            calendar.set(Calendar.SECOND, 0);

            // قبل الصلاة بخمس دقائق
            calendar.add(Calendar.MINUTE, -5);

            // إذا مضى التنبيه، نجهزه لليوم التالي
            if (calendar.getTimeInMillis() <= System.currentTimeMillis()) {
                calendar.add(Calendar.DAY_OF_YEAR, 1);
            }

            Intent intent = new Intent(this, PrayerReceiver.class);
            intent.putExtra("prayerName", prayers[index]);

            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this,
                    index + 100,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT |
                    PendingIntent.FLAG_IMMUTABLE
            );

            AlarmManager alarmManager =
                    (AlarmManager) getSystemService(ALARM_SERVICE);

            if (alarmManager != null) {
                alarmManager.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        calendar.getTimeInMillis(),
                        pendingIntent
                );
            }

        } catch (Exception e) {
            Toast.makeText(
                    this,
                    "تعذر جدولة المنبه",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    // الأدعية
    void showDuas() {
        createBase("الأدعية والأذكار");

        for (String dua : duas) {
            addText("🤲 " + dua, 20);
        }
    }

    // تعلم القرآن
    void showLearning() {
        createBase("تعلم قراءة القرآن");

        String[] lessons = {
                "الحروف الهجائية",
                "الحروف مع الفتحة",
                "الحروف مع الكسرة",
                "الحروف مع الضمة",
                "السكون",
                "الشدة",
                "التنوين",
                "المدود",
                "مخارج الحروف",
                "أحكام التجويد",
                "قراءة الكلمات",
                "قراءة الآيات"
        };

        for (String lesson : lessons) {
            addButton(lesson, () -> {
                createBase(lesson);

                addText(
                        "هذا الدرس مخصص لتعلم " + lesson +
                        " بطريقة تدريجية.",
                        20
                );

                addText(
                        "أضف شرح الدرس والأمثلة الصوتية والتمارين " +
                        "إلى محتوى التطبيق حتى يعمل دون إنترنت.",
                        17
                );
            });
        }
    }

    // إنشاء قناة التنبيهات
    void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    "prayer_channel",
                    "تنبيهات الصلاة",
                    NotificationManager.IMPORTANCE_HIGH
            );

            channel.setDescription("تنبيهات الصلاة والوضوء");

            NotificationManager manager =
                    getSystemService(NotificationManager.class);

            manager.createNotificationChannel(channel);
        }
    }

    // مستقبل تنبيه الصلاة
    public static class PrayerReceiver extends BroadcastReceiver {

        @Override
        public void onReceive(Context context, Intent intent) {
            String prayerName = intent.getStringExtra("prayerName");

            if (prayerName == null) {
                prayerName = "الصلاة";
            }

            Notification.Builder builder;

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                builder = new Notification.Builder(
                        context,
                        "prayer_channel"
                );
            } else {
                builder = new Notification.Builder(context);
            }

            builder.setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                    .setContentTitle("رفيق المسلم")
                    .setContentText(
                            "باقي خمس دقائق على صلاة " +
                            prayerName + "، استعد للوضوء."
                    )
                    .setAutoCancel(true);

            NotificationManager manager =
                    (NotificationManager)
                    context.getSystemService(Context.NOTIFICATION_SERVICE);

            manager.notify(
                    prayerName.hashCode(),
                    builder.build()
            );
        }
    }
}