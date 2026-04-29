package p1000uv;

import android.content.Context;
import android.content.SharedPreferences;
import com.fanzhou.bookstore.document.OpdsLibraryInfo;
import com.fanzhou.util.C26104j;
import p932rv.C39619a;
import sv.C40099c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uv.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40578f {

    /* renamed from: a */
    public static String f148015a = "书仓";

    /* renamed from: b */
    public static String f148016b = "opds_libraries_info";

    /* renamed from: c */
    public static String f148017c = "title";

    /* renamed from: d */
    public static String f148018d = "summary";

    /* renamed from: e */
    public static String f148019e = "linkherf";

    /* renamed from: f */
    public static String f148020f = "index";

    /* renamed from: g */
    public static String f148021g = "count";

    /* renamed from: h */
    public static String f148022h = "isreaded";

    /* renamed from: i */
    public static String f148023i = "isSuperlibAdded";

    /* renamed from: j */
    public static String f148024j = "isSuperlibRssAdded";

    /* renamed from: k */
    public static String f148025k = "isFeedBooksDeleted";

    /* renamed from: l */
    public static final String f148026l = "http://epub.5read.com/lucicat.php";

    /* renamed from: m */
    public static final String f148027m = "http://epubrss.superlib.com/lucicat.php";

    /* renamed from: n */
    public static final String f148028n = String.format(C39619a.f143820d, "1");

    /* renamed from: o */
    public static final String f148029o = String.format(C39619a.f143820d, "3");

    /* renamed from: p */
    public static final String f148030p = String.format(C39619a.f143820d, "2");

    /* renamed from: b */
    public static int m165114b(OpdsLibraryInfo opdsLibraryInfo) {
        if (opdsLibraryInfo == null) {
            return -1;
        }
        if (opdsLibraryInfo.getMainUrl().equals(f148030p)) {
            return 2;
        }
        if (opdsLibraryInfo.getMainUrl().equals(f148028n)) {
            return 1;
        }
        return opdsLibraryInfo.getMainUrl().equals(f148029o) ? 3 : -1;
    }

    /* renamed from: a */
    public static void m165113a(C40099c libraryDao) {
        if (libraryDao.m163015d(C26104j.m106657c(f148027m))) {
            libraryDao.m163013b(C26104j.m106657c(f148027m));
        }
        if (libraryDao.m163015d(C26104j.m106657c(f148026l))) {
            libraryDao.m163013b(C26104j.m106657c(f148026l));
        }
    }

    /* renamed from: c */
    public static void m165115c(Context context, C40099c libraryDao) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("insertDefulat", 0);
        if (sharedPreferences.getBoolean("isInsertDone", false)) {
            return;
        }
        String str = String.format(C39619a.f143823g, "2") + C39619a.f143824h;
        String str2 = f148030p;
        OpdsLibraryInfo opdsLibraryInfo = new OpdsLibraryInfo("书世界", "", str2, C26104j.m106657c(str2), str, 0);
        opdsLibraryInfo.setOrder(4);
        boolean zM163020i = libraryDao.m163020i(opdsLibraryInfo);
        String str3 = String.format(C39619a.f143823g, "1") + C39619a.f143824h;
        String str4 = f148028n;
        OpdsLibraryInfo opdsLibraryInfo2 = new OpdsLibraryInfo("书库", "", str4, C26104j.m106657c(str4), str3, 0);
        opdsLibraryInfo2.setOrder(3);
        boolean zM163020i2 = libraryDao.m163020i(opdsLibraryInfo2);
        String str5 = String.format(C39619a.f143823g, "3") + C39619a.f143824h;
        String str6 = f148029o;
        OpdsLibraryInfo opdsLibraryInfo3 = new OpdsLibraryInfo("爱看书苑", "", str6, C26104j.m106657c(str6), str5, 0);
        opdsLibraryInfo3.setOrder(2);
        boolean zM163020i3 = libraryDao.m163020i(opdsLibraryInfo3);
        if (zM163020i && zM163020i2 && zM163020i3) {
            sharedPreferences.edit().putBoolean("isInsertDone", true).commit();
        }
    }

    /* renamed from: d */
    public static boolean m165116d(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f148016b, 0);
        if (sharedPreferences.getInt(f148025k, 0) != 0) {
            return sharedPreferences.getInt(f148025k, 0) == 1;
        }
        sharedPreferences.edit().putInt(f148025k, 1).commit();
        return false;
    }

    /* renamed from: e */
    public static boolean m165117e(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f148016b, 0);
        if (sharedPreferences.getInt(f148022h, 0) != 0) {
            return sharedPreferences.getInt(f148022h, 0) == 1;
        }
        sharedPreferences.edit().putInt(f148022h, 1).commit();
        return false;
    }

    /* renamed from: f */
    public static boolean m165118f(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f148016b, 0);
        if (sharedPreferences.getInt(f148023i, 0) != 0) {
            return sharedPreferences.getInt(f148023i, 0) == 1;
        }
        sharedPreferences.edit().putInt(f148023i, 1).commit();
        return false;
    }

    /* renamed from: g */
    public static boolean m165119g(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f148016b, 0);
        if (sharedPreferences.getInt(f148024j, 0) != 0) {
            return sharedPreferences.getInt(f148024j, 0) == 1;
        }
        sharedPreferences.edit().putInt(f148024j, 1).commit();
        return false;
    }

    /* renamed from: h */
    public static void m165120h(Context context, int index, String title, String summary, String linkherf) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f148016b, 0);
        SharedPreferences.Editor editorPutString = sharedPreferences.edit().putInt(f148020f + index, index).putString(f148017c + index, title).putString(f148018d + index, summary).putString(f148019e + index, linkherf);
        String str = f148021g;
        editorPutString.putInt(str, sharedPreferences.getInt(str, 0) + 1).commit();
    }
}
