package com.example.data

import com.example.core.ExamDifficulty
import com.example.core.ExamQuestion
import com.example.core.QuestionType
import com.example.core.Textbook
import com.example.core.TextbookLesson

object CurriculumCatalog {

  val grade8Books: List<Textbook> =
    listOf(
      Textbook(
        id = "book_801",
        code = "801",
        title = "آموزش قرآن (هشتم)",
        titleEn = "Quran Education (8th)",
        gradeId = 8,
        categoryLabel = "آموزش قرآن (هشتم)",
        totalPages = 128,
        lessons =
          listOf(
            TextbookLesson(
              id = "801_l3",
              title = "درس سوم",
              pageStart = 31,
              pageEnd = 61,
              summary = "آشنایی با قواعد خواندن، وقف و ابتدا، و ترجمهٔ آیات برگزیدهٔ سورهٔ مبارکهٔ آل‌عمران و لقمان.",
              keyPoints =
                listOf(
                  "تشخیص حروف ناخوانا هنگام تلاوت پیوسته",
                  "تفاوت تنوین و نون ساکن در ادغام و اظهار",
                  "درک پیام‌های اخلاقی آیات سورهٔ لقمان دربارهٔ نیکی به والدین",
                ),
            ),
            TextbookLesson(
              id = "801_l6",
              title = "درس ششم: جلسه دوم",
              pageStart = 62,
              pageEnd = 75,
              summary = "تمرین روان‌خوانی عبارات قرآنی با تکیه بر مدّ متصل و منفصل و واژگان پرتکرار قرآن.",
              keyPoints =
                listOf(
                  "کشش صدای حروف مدّی (ا، و، ی) پیش از همزه",
                  "معنای واژگان پرتکرار: رزق، هدایت، توکل و شکر",
                  "تصحیح تلفظ حروف حلقی در تلاوت روزانه",
                ),
            ),
            TextbookLesson(
              id = "801_l8",
              title = "درس هشتم",
              pageStart = 76,
              pageEnd = 83,
              summary = "تدبر در آیات سورهٔ مبارکهٔ حشر و بررسی ویژگی‌های اهل ایمان و تقوا.",
              keyPoints =
                listOf(
                  "شناخت اسماء حسنی الهی در آیات پایانی سورهٔ حشر",
                  "کاربرد ضمایر متصل در درک دقیق‌تر ترجمهٔ آیات",
                ),
            ),
            TextbookLesson(
              id = "801_l9",
              title = "درس نهم",
              pageStart = 84,
              pageEnd = 124,
              summary = "جمع‌بندی مهارت‌های قرائت، روان‌خوانی و پیام‌های قرآنی نیم‌سال دوم.",
              keyPoints =
                listOf(
                  "قرائت آهنگین و رعایت علائم سجاوندی در قرآن",
                  "مرور واژگان کلیدی ۳۰ درس و معانی آیات منتخب",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_810",
        code = "810",
        title = "انگلیسی (۲)",
        titleEn = "English Prospect 2 (8th)",
        gradeId = 8,
        categoryLabel = "انگلیسی (۲)",
        totalPages = 96,
        lessons =
          listOf(
            TextbookLesson(
              id = "810_l1",
              title = "Lesson 1: My Nationality",
              pageStart = 12,
              pageEnd = 23,
              summary = "Talking about countries, nationalities, and introducing yourself with 'Where are you from?'",
              keyPoints =
                listOf(
                  "Country vs. Nationality (Iran / Iranian, Japan / Japanese)",
                  "Present Simple of 'to be' in questions and short answers",
                ),
            ),
            TextbookLesson(
              id = "810_l2",
              title = "Lesson 2: My Week",
              pageStart = 24,
              pageEnd = 35,
              summary = "Describing daily routines, days of the week, and frequency adverbs.",
              keyPoints =
                listOf(
                  "Prepositions of time: on + days, at + clock times, in + parts of day",
                  "Wh-questions with 'When' and 'What time'",
                ),
            ),
            TextbookLesson(
              id = "810_l3",
              title = "Lesson 3: My Abilities",
              pageStart = 36,
              pageEnd = 49,
              summary = "Expressing abilities and talents using 'can' and 'can't'.",
              keyPoints =
                listOf(
                  "Modal 'can' + base verb for all subjects",
                  "Asking about abilities: 'Can you speak English?'",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_802",
        code = "802",
        title = "پیام‌های آسمان (هشتم)",
        titleEn = "Heavenly Messages (8th)",
        gradeId = 8,
        categoryLabel = "پیام‌های آسمان (هشتم)",
        totalPages = 152,
        lessons =
          listOf(
            TextbookLesson(
              id = "802_l1",
              title = "درس اول: پناهگاه",
              pageStart = 10,
              pageEnd = 21,
              summary = "توکل بر خداوند در سختی‌ها و شناخت نشانه‌های قدرت و رحمت الهی در آفرینش.",
              keyPoints =
                listOf(
                  "معنای واقعی توکل: تلاش همراه با امید به یاری خدا",
                  "رابطهٔ آرامش قلبی با یاد خداوند",
                ),
            ),
            TextbookLesson(
              id = "802_l4",
              title = "درس چهارم: معلم بزرگ",
              pageStart = 44,
              pageEnd = 55,
              summary = "آشنایی با سیرهٔ پیامبر اکرم (ص) در برخورد با نوجوانان و آموزش علم و اخلاق.",
              keyPoints =
                listOf(
                  "نرم‌خویی و احترام به شخصیت جوانان در سیرهٔ نبوی",
                  "نقش الگوگیری عملی در تربیت اخلاقی",
                ),
            ),
            TextbookLesson(
              id = "802_l7",
              title = "درس هفتم: نماز باران رحمت",
              pageStart = 78,
              pageEnd = 89,
              summary = "آثار فردی و اجتماعی نماز جماعت و آداب حضور قلب در عبادت.",
              keyPoints =
                listOf(
                  "احکام مقتدی و امام جماعت در رکعت‌های مختلف",
                  "همدلی و اتحاد اجتماعی در نماز جماعت",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_814",
        code = "814",
        title = "تفکر و سبک زندگی (پسران) - (هشتم)",
        titleEn = "Thinking & Lifestyle - Boys (8th)",
        gradeId = 8,
        categoryLabel = "تفکر و سبک زندگی (پسران) - (هشتم)",
        totalPages = 112,
        lessons =
          listOf(
            TextbookLesson(
              id = "814_l1",
              title = "فصل اول: مدیریت زمان و برنامه‌ریزی",
              pageStart = 8,
              pageEnd = 30,
              summary = "روش‌های اولویت‌بندی کارهای مهم و فوری و تنظیم برنامهٔ مطالعهٔ هفتگی.",
              keyPoints =
                listOf(
                  "جدول آیزنهاور در تفکیک کارهای مهم و فوری",
                  "پرهیز از اتلاف وقت در فضای مجازی",
                ),
            ),
            TextbookLesson(
              id = "814_l2",
              title = "فصل دوم: مسئولیت‌پذیری و همکاری",
              pageStart = 31,
              pageEnd = 60,
              summary = "تقویت مهارت‌های کار گروهی، پذیرش اشتباهات و ایفای نقش مثبت در خانواده و مدرسه.",
              keyPoints =
                listOf(
                  "ویژگی‌های نوجوان مسئولیت‌پذیر",
                  "آداب گفت‌وگو و حل تعارض در گروه",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_812",
        code = "812",
        title = "تفکر و سبک زندگی (هشتم)",
        titleEn = "Thinking & Lifestyle (8th)",
        gradeId = 8,
        categoryLabel = "تفکر و سبک زندگی (هشتم)",
        totalPages = 110,
        lessons =
          listOf(
            TextbookLesson(
              id = "812_l1",
              title = "فصل اول: تفکر نقادانه و انتخاب آگاهانه",
              pageStart = 6,
              pageEnd = 34,
              summary = "چگونه پیش از پذیرش هر ادعا، شواهد و منابع آن را بررسی کنیم.",
              keyPoints =
                listOf(
                  "تفاوت واقعیت (Fact) و عقیده (Opinion)",
                  "گام‌های تصمیم‌گیری منطقی برای نوجوانان",
                ),
            ),
            TextbookLesson(
              id = "812_l2",
              title = "فصل دوم: سواد رسانه‌ای",
              pageStart = 35,
              pageEnd = 68,
              summary = "تحلیل پیام‌های رسانه‌ای، تشخیص اخبار جعلی و مدیریت مصرف رسانه.",
              keyPoints =
                listOf(
                  "بررسی اعتبار منبع خبر پیش از بازنشر",
                  "حفاظت از حریم شخصی در شبکه‌های اجتماعی",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_805",
        code = "805",
        title = "ریاضی (هشتم)",
        titleEn = "Mathematics (8th)",
        gradeId = 8,
        categoryLabel = "ریاضی (هشتم)",
        totalPages = 152,
        lessons =
          listOf(
            TextbookLesson(
              id = "805_l1",
              title = "فصل اول: عددهای صحیح و گویا",
              pageStart = 1,
              pageEnd = 18,
              summary = "معرفی اعداد گویا، جمع و تفریق و ضرب و تقسیم کسرها و نمایش روی محور.",
              keyPoints =
                listOf(
                  "هر عددی که بتوان به صورت کسر a/b (با b≠0) نوشت عدد گویاست",
                  "بین هر دو عدد گویا بی‌شمار عدد گویا وجود دارد",
                ),
            ),
            TextbookLesson(
              id = "805_l3",
              title = "فصل سوم: چندضلعی‌ها و تقارن",
              pageStart = 35,
              pageEnd = 52,
              summary = "مجموع زاویه‌های داخلی و خارجی چندضلعی‌های محدب، خط تقارن و مرکز تقارن.",
              keyPoints =
                listOf(
                  "مجموع زاویه‌های داخلی n-ضلعی برابر با (n - 2) × 180 درجه است",
                  "مجموع زاویه‌های خارجی هر چندضلعی محدب همیشه ۳۶۰ درجه است",
                ),
            ),
            TextbookLesson(
              id = "805_l4",
              title = "فصل چهارم: جبر و معادله",
              pageStart = 53,
              pageEnd = 70,
              summary = "ساده‌کردن عبارت‌های جبری، فاکتورگیری پایه و حل معادله‌های خطی یک‌مجهولی.",
              keyPoints =
                listOf(
                  "جمع جملات متشابه با حفظ قسمت حرفی",
                  "انتقال جملات به دو طرف تساوی با تغییر علامت",
                ),
            ),
            TextbookLesson(
              id = "805_l7",
              title = "فصل هفتم: توان و جذر",
              pageStart = 101,
              pageEnd = 118,
              summary = "قواعد ضرب و تقسیم اعداد توان‌دار با پایه یا توان مساوی و محاسبهٔ جذر تقریبی.",
              keyPoints =
                listOf(
                  "a^m × a^n = a^(m+n) و a^m × b^m = (a×b)^m",
                  "تقریب ریشه دوم اعداد غیرمربع کامل",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_823",
        code = "823",
        title = "ریاضیات (محتوای تکمیلی ویژه مدارس استعدادهای درخشان) - هشتم",
        titleEn = "Advanced Math SAMPAD (8th)",
        gradeId = 8,
        categoryLabel = "ریاضیات (محتوای تکمیلی ویژه مدارس استعدادهای درخشان) - هشتم",
        isTalentedTrack = true,
        totalPages = 168,
        lessons =
          listOf(
            TextbookLesson(
              id = "823_l1",
              title = "فصل اول: نظریه اعداد و بخش‌پذیری پیشرفته",
              pageStart = 8,
              pageEnd = 42,
              summary = "الگوریتم تقسیم، همنهشتی پیمانه‌ای پایه و کاربردهای ب.م.م در حل مسائل المپیادی.",
              keyPoints =
                listOf(
                  "قضیه تقسیم اقلیدسی و باقیمانده‌های هم‌نهشت",
                  "تجزیه یکتا به عامل‌های اول",
                ),
            ),
            TextbookLesson(
              id = "823_l2",
              title = "فصل دوم: هندسه استدلالی و هم‌نهشتی مثلث‌ها",
              pageStart = 43,
              pageEnd = 88,
              summary = "اثبات قضایای چهارضلعی‌های خاص با استفاده از حالت‌های هم‌نهشتی و توازی.",
              keyPoints =
                listOf(
                  "کاربرد حالت‌های همنهشتی ض‌ز‌ض، ز‌ض‌ز، ض‌ض‌ض و وتر و یک ضلع",
                  "نابرابری مثلثی و روابط میان اضلاع و زاویه‌ها",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_809",
        code = "809",
        title = "عربی (هشتم)",
        titleEn = "Arabic Language (8th)",
        gradeId = 8,
        categoryLabel = "عربی (هشتم)",
        totalPages = 136,
        lessons =
          listOf(
            TextbookLesson(
              id = "809_l1",
              title = "الدرس الأوّل: مراجعة عامّة و فعل مضارع",
              pageStart = 6,
              pageEnd = 20,
              summary = "مرور فعل ماضی و آشنایی با ساختار و صرف فعل مضارع در صیغه‌های پرکاربرد.",
              keyPoints =
                listOf(
                  "حروف مضارعه (أ، ت، ی، ن) در ابتدای فعل مضارع",
                  "تفاوت ترجمه فعل ماضی ساده و مضارع اخباری",
                ),
            ),
            TextbookLesson(
              id = "809_l3",
              title = "الدرس الثالث: فعل مضارع منفی و مستقبل",
              pageStart = 34,
              pageEnd = 48,
              summary = "ساخت فعل مضارع منفی با «لا» و فعل آینده با «سَـ / سَوفَ».",
              keyPoints =
                listOf(
                  "«لا» بر سر فعل مضارع معنای منفی حال یا آینده می‌دهد",
                  "«سَـ» و «سوف» نشانه‌های فعل مستقبل هستند",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_824",
        code = "824",
        title = "علوم تجربی (محتوای تکمیلی ویژه مدارس استعدادهای درخشان) - هشتم",
        titleEn = "Advanced Science SAMPAD (8th)",
        gradeId = 8,
        categoryLabel = "علوم تجربی (محتوای تکمیلی ویژه مدارس استعدادهای درخشان) - هشتم",
        isTalentedTrack = true,
        totalPages = 160,
        lessons =
          listOf(
            TextbookLesson(
              id = "824_l1",
              title = "بخش اول: ساختار اتم، پیوندهای شیمیایی و استوکیومتری مقدماتی",
              pageStart = 10,
              pageEnd = 52,
              summary = "بررسی دقیق‌تر آرایش الکترونی، یون‌های چنداتمی و موازنهٔ واکنش‌های شیمیایی.",
              keyPoints =
                listOf(
                  "آرایش لایه‌های الکترونی تا عدد اتمی ۲۰",
                  "قانون پایستگی جرم در واکنش‌های شیمیایی",
                ),
            ),
            TextbookLesson(
              id = "824_l2",
              title = "بخش دوم: نور، آینه‌ها و عدسی‌ها با رسم پرتو",
              pageStart = 53,
              pageEnd = 96,
              summary = "تحلیل کمی و کیفی تشکیل تصویر در آینه‌های کروی و عدسی‌های همگرا و واگرا.",
              keyPoints =
                listOf(
                  "پرتوهای شاخص در کانون اصلی آینه کاو و کوژ",
                  "تفاوت تصویر حقیقی (وارونه) و تصویر مجازی (مستقیم)",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_806",
        code = "806",
        title = "علوم تجربی (هشتم)",
        titleEn = "Experimental Sciences (8th)",
        gradeId = 8,
        categoryLabel = "علوم تجربی (هشتم)",
        totalPages = 148,
        lessons =
          listOf(
            TextbookLesson(
              id = "806_l1",
              title = "فصل اول: مخلوط و جداسازی مواد",
              pageStart = 1,
              pageEnd = 14,
              summary = "تفاوت مخلوط همگن (محلول) و ناهمگن (سوسپانسیون) و روش‌های جداسازی مثل تقطیر و قیف جداکننده.",
              keyPoints =
                listOf(
                  "انحلال‌پذیری نمک‌ها در آب با افزایش دما بیشتر می‌شود اما برای گازها کاهش می‌یابد",
                  "تفاوت سوسپانسیون (ته‌نشین‌شونده) و محلول",
                ),
            ),
            TextbookLesson(
              id = "806_l4",
              title = "فصل چهارم: تنظیم عصبی",
              pageStart = 35,
              pageEnd = 46,
              summary = "ساختار دستگاه عصبی مرکزی (مغز و نخاع) و محیطی و نحوهٔ انتقال پیام عصبی در نورون‌ها.",
              keyPoints =
                listOf(
                  "بخش‌های مغز: مخ، مخچه (تعادل)، ساقهٔ مغز (تنفس و ضربان قلب)",
                  "نورون شامل دندریت، جسم سلولی و آکسون است",
                ),
            ),
            TextbookLesson(
              id = "806_l9",
              title = "فصل نهم: الکتریسیته",
              pageStart = 78,
              pageEnd = 92,
              summary = "باردار شدن اجسام، جریان الکتریکی، اختلاف پتانسیل و قانون اهم.",
              keyPoints =
                listOf(
                  "یکای جریان الکتریکی آمپر (A) و اختلاف پتانسیل ولت (V) است",
                  "مقاومت الکتریکی برابر نسبت ولتاژ به جریان است (R = V/I)",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_803",
        code = "803",
        title = "فارسی (هشتم)",
        titleEn = "Persian Literature (8th)",
        gradeId = 8,
        categoryLabel = "فارسی (هشتم)",
        totalPages = 144,
        lessons =
          listOf(
            TextbookLesson(
              id = "803_l1",
              title = "درس اول: پیش از این‌ها",
              pageStart = 10,
              pageEnd = 19,
              summary = "آشنایی با مفاهیم حکمت، علم‌آموزی و آرایه‌های ادبی تشبیه و تشخیص.",
              keyPoints =
                listOf(
                  "ارکان تشبیه: مشبه، مشبه‌به، ادات تشبیه و وجه شبه",
                  "معنی واژگان ادبی و ترکیب‌های وصفی و اضافی",
                ),
            ),
            TextbookLesson(
              id = "803_l6",
              title = "درس ششم: آداب نیکان",
              pageStart = 52,
              pageEnd = 63,
              summary = "بررسی حکایت‌های گلستان سعدی و نقش ادب و تواضع در زندگی اجتماعی.",
              keyPoints =
                listOf(
                  "ویژگی‌های نثر مسجع و آهنگین در گلستان سعدی",
                  "تشخیص مسند و فعل‌های اسنادی در جمله",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_804",
        code = "804",
        title = "نگارش (هشتم)",
        titleEn = "Persian Writing (8th)",
        gradeId = 8,
        categoryLabel = "نگارش (هشتم)",
        totalPages = 104,
        lessons =
          listOf(
            TextbookLesson(
              id = "804_l1",
              title = "درس اول: ساختار بند و جملهٔ موضوع",
              pageStart = 6,
              pageEnd = 22,
              summary = "اصول نوشتن یک بند منسجم با جملهٔ موضوع و جمله‌های پشتیبان.",
              keyPoints =
                listOf(
                  "رعایت نشانه‌های نگارشی و پیوستگی معنایی بین جمله‌ها",
                  "پرهیز از زیاده‌گویی و حاشیه‌روی",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_807",
        code = "807",
        title = "مطالعات اجتماعی (هشتم)",
        titleEn = "Social Studies (8th)",
        gradeId = 8,
        categoryLabel = "مطالعات اجتماعی (هشتم)",
        totalPages = 156,
        lessons =
          listOf(
            TextbookLesson(
              id = "807_l1",
              title = "درس اول: تعاون و همدلی",
              pageStart = 4,
              pageEnd = 16,
              summary = "نقش تعاون و همکاری اجتماعی در حل مشکلات محلی و شکل‌گیری تعاونی‌ها.",
              keyPoints =
                listOf(
                  "مزایای کار جمعی و همیاری در جامعه",
                  "نمونه‌های تعاون در فرهنگ ایرانی و اسلامی",
                ),
            ),
            TextbookLesson(
              id = "807_l8",
              title = "درس هشتم: عصر صفویه و شکوفایی هنر",
              pageStart = 64,
              pageEnd = 78,
              summary = "بررسی تحولات سیاسی، اقتصادی و معماری در دوران صفویه و پایتختی اصفهان.",
              keyPoints =
                listOf(
                  "گسترش تجارت ابریشم و ساخت میدان نقش جهان",
                  "آثار هنری و معماری دورهٔ صفوی",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_808",
        code = "808",
        title = "فرهنگ و هنر (هشتم)",
        titleEn = "Culture & Art (8th)",
        gradeId = 8,
        categoryLabel = "فرهنگ و هنر (هشتم)",
        totalPages = 98,
        lessons =
          listOf(
            TextbookLesson(
              id = "808_l1",
              title = "فصل اول: مبانی طراحی و ترکیب‌بندی",
              pageStart = 8,
              pageEnd = 34,
              summary = "شناخت خط، سطح، تناسب و تعادل بصری در طراحی سنتی و مدرن.",
              keyPoints =
                listOf(
                  "رنگ‌های اصلی و مکمل در دایرهٔ رنگ",
                  "آشنایی با هنرهای سنتی ایران: کاشی‌کاری و خوشنویسی",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_811",
        code = "811",
        title = "کار و فناوری (هشتم)",
        titleEn = "Work & Technology (8th)",
        gradeId = 8,
        categoryLabel = "کار و فناوری (هشتم)",
        totalPages = 132,
        lessons =
          listOf(
            TextbookLesson(
              id = "811_l1",
              title = "پودمان اول: الگوریتم و برنامه‌نویسی",
              pageStart = 10,
              pageEnd = 38,
              summary = "مبانی تفکر الگوریتمی، فلوچارت و پیاده‌سازی برنامه‌های ساده با بلوک‌های منطقی.",
              keyPoints =
                listOf(
                  "ساختارهای تصمیم‌گیری شرطی و حلقه‌های تکرار",
                  "رسم فلوچارت استاندارد پیش از کدنویسی",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_813",
        code = "813",
        title = "تربیت بدنی و سلامت (هشتم)",
        titleEn = "Physical Education & Health (8th)",
        gradeId = 8,
        categoryLabel = "تربیت بدنی و سلامت (هشتم)",
        totalPages = 88,
        lessons =
          listOf(
            TextbookLesson(
              id = "813_l1",
              title = "بخش اول: آمادگی جسمانی و تغذیهٔ سالم",
              pageStart = 4,
              pageEnd = 28,
              summary = "اصول گرم‌کردن بدن پیش از ورزش و هرم غذایی مناسب سن رشد.",
              keyPoints =
                listOf(
                  "اهمیت استقامت قلبی-تنفسی و انعطاف‌پذیری",
                  "نقش آب و ویتامین‌ها در عملکرد ورزشی",
                ),
            ),
          ),
      ),
      Textbook(
        id = "book_815",
        code = "815",
        title = "تفکر و سبک زندگی (دختران) - (هشتم)",
        titleEn = "Thinking & Lifestyle - Girls (8th)",
        gradeId = 8,
        categoryLabel = "تفکر و سبک زندگی (دختران) - (هشتم)",
        totalPages = 112,
        lessons =
          listOf(
            TextbookLesson(
              id = "815_l1",
              title = "فصل اول: خودشناسی و اعتمادبه‌نفس",
              pageStart = 8,
              pageEnd = 36,
              summary = "شناخت استعدادهای فردی، مدیریت هیجانات و برقراری ارتباط مؤثر.",
              keyPoints =
                listOf(
                  "تفاوت اعتمادبه‌نفس سالم و خودکم‌بینی",
                  "مهارت نه گفتن محترمانه در موقعیت‌های حساس",
                ),
            ),
          ),
      ),
    )

  fun booksForGrade(gradeId: Int): List<Textbook> {
    if (gradeId == 8) return grade8Books
    val gradeName =
      when (gradeId) {
        7 -> "هفتم"
        9 -> "نهم"
        10 -> "دهم"
        11 -> "یازدهم"
        12 -> "دوازدهم"
        else -> "هشتم"
      }
    val prefix = (gradeId * 100)
    return listOf(
      Textbook(
        id = "book_${prefix + 5}",
        code = "${prefix + 5}",
        title = "ریاضی ($gradeName)",
        titleEn = "Mathematics ($gradeId)",
        gradeId = gradeId,
        categoryLabel = "ریاضی ($gradeName)",
        totalPages = 156,
        lessons = grade8Books.first { it.code == "805" }.lessons,
      ),
      Textbook(
        id = "book_${prefix + 6}",
        code = "${prefix + 6}",
        title = if (gradeId >= 10) "فیزیک ($gradeName)" else "علوم تجربی ($gradeName)",
        titleEn = if (gradeId >= 10) "Physics ($gradeId)" else "Science ($gradeId)",
        gradeId = gradeId,
        categoryLabel = if (gradeId >= 10) "فیزیک ($gradeName)" else "علوم تجربی ($gradeName)",
        totalPages = 148,
        lessons = grade8Books.first { it.code == "806" }.lessons,
      ),
      Textbook(
        id = "book_${prefix + 3}",
        code = "${prefix + 3}",
        title = "فارسی ($gradeName)",
        titleEn = "Persian Literature ($gradeId)",
        gradeId = gradeId,
        categoryLabel = "فارسی ($gradeName)",
        totalPages = 144,
        lessons = grade8Books.first { it.code == "803" }.lessons,
      ),
      Textbook(
        id = "book_${prefix + 10}",
        code = "${prefix + 10}",
        title = "انگلیسی ($gradeName)",
        titleEn = "English ($gradeId)",
        gradeId = gradeId,
        categoryLabel = "انگلیسی ($gradeName)",
        totalPages = 104,
        lessons = grade8Books.first { it.code == "810" }.lessons,
      ),
      Textbook(
        id = "book_${prefix + 9}",
        code = "${prefix + 9}",
        title = "عربی، زبان قرآن ($gradeName)",
        titleEn = "Arabic ($gradeId)",
        gradeId = gradeId,
        categoryLabel = "عربی ($gradeName)",
        totalPages = 130,
        lessons = grade8Books.first { it.code == "809" }.lessons,
      ),
    )
  }

  fun generateQuestionsForExam(
    book: Textbook,
    selectedLessons: List<TextbookLesson>,
    mcqCount: Int,
    trueFalseCount: Int,
    fillBlankCount: Int,
    descriptiveCount: Int,
    difficulty: ExamDifficulty,
  ): List<ExamQuestion> {
    val activeLessons = selectedLessons.ifEmpty { book.lessons }
    val diffTag =
      when (difficulty) {
        ExamDifficulty.EASY -> "سطح پایه"
        ExamDifficulty.MEDIUM -> "سطح استاندارد"
        ExamDifficulty.HARD -> "سطح پیشرفته"
      }

    val questions = mutableListOf<ExamQuestion>()
    var qIndex = 1

    // Subject-specific authentic question templates + dynamic lesson fallback
    val mcqPool = buildMcqPool(book, activeLessons, diffTag)
    repeat(mcqCount) { i ->
      val template = mcqPool[i % mcqPool.size]
      questions += template.copy(id = "q_${qIndex++}")
    }

    val tfPool = buildTrueFalsePool(book, activeLessons)
    repeat(trueFalseCount) { i ->
      val template = tfPool[i % tfPool.size]
      questions += template.copy(id = "q_${qIndex++}")
    }

    val fillPool = buildFillBlankPool(book, activeLessons)
    repeat(fillBlankCount) { i ->
      val template = fillPool[i % fillPool.size]
      questions += template.copy(id = "q_${qIndex++}")
    }

    val descPool = buildDescriptivePool(book, activeLessons, diffTag)
    repeat(descriptiveCount) { i ->
      val template = descPool[i % descPool.size]
      questions += template.copy(id = "q_${qIndex++}")
    }

    return questions
  }

  private fun buildMcqPool(
    book: Textbook,
    lessons: List<TextbookLesson>,
    diffTag: String,
  ): List<ExamQuestion> {
    return when (book.code) {
      "801" ->
        listOf(
          ExamQuestion(
            id = "",
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "در قرائت پیوستهٔ عبارات قرآنی ($diffTag)، کدام مورد دربارهٔ حروف ناخوانا صحیح است؟",
            options =
              listOf(
                "در تلفظ خوانده نمی‌شوند اما در رسم‌الخط نوشته می‌شوند",
                "با کشش دو برابر تلفظ می‌شوند",
                "تنها در ابتدای سوره خوانده می‌شوند",
                "به جای تنوین جایگزین می‌شوند",
              ),
            correctAnswer = "در تلفظ خوانده نمی‌شوند اما در رسم‌الخط نوشته می‌شوند",
            explanation = "حروف ناخوانا مانند الفِ آخر برخی فعل‌ها یا همزهٔ وصل در میان عبارت نوشته می‌شوند ولی تلفظ نمی‌گردند.",
            lessonTitle = lessons.first().title,
            pageRef = "صفحه ۳۴",
          ),
          ExamQuestion(
            id = "",
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "در آیات سورهٔ مبارکهٔ لقمان، اولین و مهم‌ترین توصیهٔ حضرت لقمان (ع) به فرزندش چیست؟",
            options =
              listOf(
                "پرهیز از شرک به خداوند یکتا",
                "سفر برای تجارت",
                "خواندن شعر و ادب",
                "سکوت مطلق در جمع",
              ),
            correctAnswer = "پرهیز از شرک به خداوند یکتا",
            explanation = "در آیهٔ ۱۳ سورهٔ لقمان آمده است: «یا بُنَیَّ لا تُشرِک بِاللّٰه إِنَّ الشِّرکَ لَظُلمٌ عَظیم».",
            lessonTitle = lessons.first().title,
            pageRef = "صفحه ۴۲",
          ),
          ExamQuestion(
            id = "",
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "کدام‌یک از حروف زیر جزو حروف مدّی در روان‌خوانی قرآن کریم است؟",
            options = listOf("ا، و، ی ساکن ماقبل متجانس", "م، ن مشدد", "ق، ط، ب، ج، د", "ع، ح، غ، خ"),
            correctAnswer = "ا، و، ی ساکن ماقبل متجانس",
            explanation = "الف ساکن ماقبل مفتوح، واو ساکن ماقبل مضموم و یاء ساکن ماقبل مکسور حروف مدّی هستند.",
            lessonTitle = lessons.last().title,
            pageRef = "صفحه ۶۵",
          ),
        )
      "805" ->
        listOf(
          ExamQuestion(
            id = "",
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "مجموع زاویه‌های داخلی یک هشت‌ضلعی محدب چند درجه است؟",
            options = listOf("۱۰۸۰ درجه", "۹۰۰ درجه", "۷۲۰ درجه", "۳۶۰ درجه"),
            correctAnswer = "۱۰۸۰ درجه",
            explanation = "طبق فرمول (n - 2) × 180 داریم: (8 - 2) × 180 = 6 × 180 = 1080 درجه.",
            lessonTitle = "فصل سوم: چندضلعی‌ها و تقارن",
            pageRef = "صفحه ۳۸",
          ),
          ExamQuestion(
            id = "",
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "حاصل عبارت 2^4 × 2^3 برابر با کدام گزینه است؟",
            options = listOf("2^7", "2^12", "4^7", "2^1"),
            correctAnswer = "2^7",
            explanation = "در ضرب اعداد توان‌دار با پایه‌های مساوی، یکی از پایه‌ها را نوشته و توان‌ها را جمع می‌کنیم.",
            lessonTitle = "فصل هفتم: توان و جذر",
            pageRef = "صفحه ۱۰۳",
          ),
          ExamQuestion(
            id = "",
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "بین دو عدد گویا، چند عدد گویا می‌توان یافت؟",
            options = listOf("بی‌شمار عدد گویا", "تنها یک عدد", "هیچ عددی", "حداکثر ۱۰ عدد"),
            correctAnswer = "بی‌شمار عدد گویا",
            explanation = "اعداد گویا خاصیت چگالی دارند؛ بین هر دو عدد گویا بی‌نهایت عدد گویا قرار دارد.",
            lessonTitle = "فصل اول: عددهای صحیح و گویا",
            pageRef = "صفحه ۸",
          ),
        )
      else ->
        lessons.map { lesson ->
          val kp = lesson.keyPoints.firstOrNull() ?: lesson.summary
          ExamQuestion(
            id = "",
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "بر اساس محتوای «${lesson.title}» در کتاب ${book.title} ($diffTag)، کدام گزینه صحیح است؟",
            options =
              listOf(
                kp,
                "هیچ ارتباطی با مباحث فصل ندارد",
                "این مفهوم تنها در دورهٔ دبیرستان مطرح می‌شود",
                "عبارت فوق از نظر علمی نادرست است",
              ),
            correctAnswer = kp,
            explanation = "طبق خلاصهٔ ${lesson.title} (صفحات ${lesson.pageStart} تا ${lesson.pageEnd}): ${lesson.summary}",
            lessonTitle = lesson.title,
            pageRef = "صفحه ${lesson.pageStart}",
          )
        }
    }
  }

  private fun buildTrueFalsePool(book: Textbook, lessons: List<TextbookLesson>): List<ExamQuestion> {
    return lessons.mapIndexed { idx, lesson ->
      val isTrueStatement = idx % 2 == 0
      val statement =
        if (isTrueStatement) {
          lesson.keyPoints.firstOrNull() ?: lesson.summary
        } else {
          "در مبحث «${lesson.title}» از کتاب ${book.title}، مفاهیم مطرح‌شده کاملاً بی‌ارتباط با سرفصل‌های کتاب درسی است."
        }
      ExamQuestion(
        id = "",
        type = QuestionType.TRUE_FALSE,
        prompt = statement,
        options = listOf("درست", "نادرست"),
        correctAnswer = if (isTrueStatement) "درست" else "نادرست",
        explanation = lesson.summary,
        lessonTitle = lesson.title,
        pageRef = "صفحه ${lesson.pageStart}",
      )
    }
  }

  private fun buildFillBlankPool(book: Textbook, lessons: List<TextbookLesson>): List<ExamQuestion> {
    return when (book.code) {
      "801" ->
        listOf(
          ExamQuestion(
            id = "",
            type = QuestionType.FILL_BLANK,
            prompt = "در قرآن کریم، کشیده خواندن حروف مدّی پیش از همزه را ...... می‌نامند.",
            correctAnswer = "مدّ",
            explanation = "هنگامی که پس از حروف مدّی (ا، و، ی) همزه بیاید، صدای حرف مدّی به اندازهٔ ۴ تا ۵ حرکت کشیده می‌شود.",
            lessonTitle = lessons.first().title,
            pageRef = "صفحه ۶۴",
          ),
        )
      "805" ->
        listOf(
          ExamQuestion(
            id = "",
            type = QuestionType.FILL_BLANK,
            prompt = "مجموع زاویه‌های خارجی هر چندضلعی محدب همواره برابر با ...... درجه است.",
            correctAnswer = "360",
            explanation = "مجموع زاویه‌های خارجی هر چندضلعی محدب مستقل از تعداد اضلاع، همیشه ۳۶۰ درجه است.",
            lessonTitle = "فصل سوم: چندضلعی‌ها و تقارن",
            pageRef = "صفحه ۴۱",
          ),
        )
      else ->
        lessons.map { lesson ->
          ExamQuestion(
            id = "",
            type = QuestionType.FILL_BLANK,
            prompt = "مبحث اصلی «${lesson.title}» در کتاب ${book.title} از صفحهٔ ${lesson.pageStart} تا ...... کتاب درسی پوشش داده شده است.",
            correctAnswer = "${lesson.pageEnd}",
            explanation = "بازهٔ صفحات ${lesson.title} از صفحهٔ ${lesson.pageStart} تا ${lesson.pageEnd} است.",
            lessonTitle = lesson.title,
            pageRef = "صفحه ${lesson.pageStart}",
          )
        }
    }
  }

  private fun buildDescriptivePool(
    book: Textbook,
    lessons: List<TextbookLesson>,
    diffTag: String,
  ): List<ExamQuestion> {
    return lessons.map { lesson ->
      ExamQuestion(
        id = "",
        type = QuestionType.DESCRIPTIVE,
        prompt = "به اختصار دربارهٔ مهم‌ترین نکتهٔ «${lesson.title}» در کتاب ${book.title} ($diffTag) توضیح دهید.",
        correctAnswer = lesson.summary,
        explanation = "پاسخ نمونه از کتاب درسی: ${lesson.summary}",
        lessonTitle = lesson.title,
        pageRef = "صفحه ${lesson.pageStart} تا ${lesson.pageEnd}",
      )
    }
  }
}
