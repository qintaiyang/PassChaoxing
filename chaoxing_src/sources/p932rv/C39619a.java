package p932rv;

import com.fanzhou.util.C26107m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rv.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39619a {

    /* renamed from: a */
    public static String f143817a = "mc.m.5read.com";

    /* renamed from: b */
    public static String f143818b = "https://mc.m.5read.com/apis/bookrack/recommendBooks.jspx";

    /* renamed from: c */
    public static String f143819c = "https://mc.m.5read.com/apis/bookrack/hotBooks.jspx";

    /* renamed from: d */
    public static String f143820d = "https://mc.m.5read.com/apis/bookrack/epubBookCategory.jspx?bookType=%s";

    /* renamed from: e */
    public static String f143821e = "https://mc.m.5read.com/apis/bookrack/epubBookCateSearch.jspx?bookType=%s";

    /* renamed from: f */
    public static String f143822f = "&category=%s&page=%d";

    /* renamed from: g */
    public static String f143823g = "https://mc.m.5read.com/apis/bookrack/epubBookSearch.jspx?bookType=%s";

    /* renamed from: h */
    public static String f143824h = "&kw=%s&page=%d";

    /* renamed from: i */
    public static String f143825i = "https://mc.m.5read.com/apis/bookrack/seriesBooks.jspx?seriesId=%d&page=%d";

    /* renamed from: j */
    public static String f143826j = "https://mc.m.5read.com/apis/bookrack/hotBooks.jspx?cataId=%d&page=%d";

    /* renamed from: b */
    public static String m160843b() {
        return m160842a("https://%s/apis/yunfile/yunCrcsState.jspx", f143817a);
    }

    /* renamed from: c */
    public static String m160844c() {
        return m160842a("https://%s/apis/yunfile/iYunFileClose.jspx", f143817a);
    }

    /* renamed from: d */
    public static String m160845d(String id2) {
        return m160842a("https://%s/apis/yunfile/iDeleteFiles.jspx?id=%s", f143817a, id2);
    }

    /* renamed from: f */
    public static String m160847f() {
        return m160842a("https://%s/apis/yunfile/iYunFileState.jspx", f143817a);
    }

    /* renamed from: k */
    public static String m160852k() {
        return m160842a("https://%s/apis/yunfile/iUploadFiles.jspx", f143817a);
    }

    /* renamed from: a */
    public static String m160842a(String format, Object... args) {
        return String.format(format, args);
    }

    /* renamed from: e */
    public static String m160846e(int page, int pageSize) {
        return m160842a("https://%s/apis/yunfile/hotYunFileList.jspx?page=%d&pageSize=%d", f143817a, Integer.valueOf(page), Integer.valueOf(pageSize));
    }

    /* renamed from: g */
    public static String m160848g(String id2, String sw2, int page, int pageSize) {
        return m160842a("https://%s/apis/yunfile/iYunResourceList.jspx?id=%s&sw=%s&page=%d&pageSize=%d", f143817a, id2, C26107m.m106669b(sw2), Integer.valueOf(page), Integer.valueOf(pageSize));
    }

    /* renamed from: h */
    public static String m160849h(String name) {
        return m160842a("https://%s/apis/yunfile/iYunFileOpen.jspx?name=%s", f143817a, C26107m.m106669b(name));
    }

    /* renamed from: i */
    public static String m160850i(String fid, String rid, String sw2, int page, int pageSize) {
        return m160842a("https://%s/apis/yunfile/yunResourceList.jspx?fid=%s&rid=%s&sw=%s&page=%d&pageSize=%d", f143817a, fid, rid, sw2, Integer.valueOf(page), Integer.valueOf(pageSize));
    }

    /* renamed from: j */
    public static String m160851j(String sw2, int type, int page, int pageSize) {
        return m160842a("https://%s/apis/yunfile/yunSearch.jspx?sw=%s&type=%d&page=%d&pageSize=%d", f143817a, C26107m.m106669b(sw2), Integer.valueOf(type), Integer.valueOf(page), Integer.valueOf(pageSize));
    }
}
