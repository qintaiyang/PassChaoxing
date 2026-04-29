package p716kf;

import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kf.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final /* synthetic */ class C35305a {
    /* renamed from: a */
    public static String m140470a(int maxCount, String extNames) {
        return m140471b(null, maxCount, extNames);
    }

    /* renamed from: l */
    public static String m140481l() {
        return m140482m(null);
    }

    /* renamed from: m */
    public static String m140482m(String domain) {
        return m140484o(domain, null, 10);
    }

    /* renamed from: n */
    public static String m140483n(String foldId, int maxCount) {
        return m140486q(null, foldId, maxCount, "");
    }

    /* renamed from: b */
    public static String m140471b(String domain, int maxCount, String extNames) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return String.format(domain + "computerFiles/upload-key-new?type=1&maxlimitcount=%d&extNames=%s", Integer.valueOf(maxCount), extNames);
    }

    /* renamed from: d */
    public static String m140473d(String domain, String puid, String type, int pageSize, int page) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return String.format(domain + "api/sortedfiles?puid=%s&type=%s&size=%d&&page=%d&version=2", puid, type, Integer.valueOf(pageSize), Integer.valueOf(page));
    }

    /* renamed from: e */
    public static String m140474e(String domain, String puid, String objectId, String name) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return String.format(domain + "preview/objectshowpreview.html?puid=%s&objectid=%s&fn=%s", puid, objectId, name);
    }

    /* renamed from: f */
    public static String m140475f(String puid, String kw2, int size, int page, String fldid, int showCollect) {
        return String.format(C2986a.f3175a + "api/searchByName?puid=%s&kw=%s&size=%d&page=%d&fldid=%s&showCollect=%s", puid, kw2, Integer.valueOf(size), Integer.valueOf(page), fldid, Integer.valueOf(showCollect));
    }

    /* renamed from: g */
    public static String m140476g(String path) {
        return "http://cloud.ananas.chaoxing.com/status?&d=" + path;
    }

    /* renamed from: h */
    public static String m140477h(String domain, String puid, String resId, String objectId) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return String.format(domain + "api/media/info?puid=%s&fleid=%s&objectid=%s", puid, resId, objectId);
    }

    /* renamed from: i */
    public static String m140478i(String domain, String puid, String resId, String objectId, String token) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return String.format(domain + "api/media/info?puid=%s&fleid=%s&objectid=%s&_token=%s", puid, resId, objectId, token);
    }

    /* renamed from: j */
    public static String m140479j(String puid, String kw2, String shareid, int pageSize, int page, String fldid, int showCollect) {
        return String.format(C2986a.f3175a + "api/share/searchByName?puid=%s&kw=%s&shareid=%s&size=%d&page=%d&fldid=%s&showCollect=%s", puid, kw2, shareid, Integer.valueOf(pageSize), Integer.valueOf(page), fldid, Integer.valueOf(showCollect));
    }

    /* renamed from: k */
    public static String m140480k(String domain, String foldId, String shareId, int maxCount) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return String.format(domain + "computerFiles/upload-key-new?type=4&folderId=%s&shareId=%s&maxlimitcount=%d", foldId, shareId, Integer.valueOf(maxCount));
    }

    /* renamed from: o */
    public static String m140484o(String domain, String foldId, int maxCount) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return m140486q(domain, foldId, maxCount, "");
    }

    /* renamed from: p */
    public static String m140485p(String domain, String foldId, int maxCount, int type) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return m140487r(domain, foldId, maxCount, "", type);
    }

    /* renamed from: q */
    public static String m140486q(String domain, String foldId, int maxCount, String extNames) {
        return m140489t(domain, foldId, maxCount, extNames, "", 1);
    }

    /* renamed from: r */
    public static String m140487r(String domain, String foldId, int maxCount, String extNames, int type) {
        return m140489t(domain, foldId, maxCount, extNames, "", type);
    }

    /* renamed from: s */
    public static String m140488s(String domain, String foldId, int maxCount, String extNames, String fid) {
        return m140489t(domain, foldId, maxCount, extNames, "", 1);
    }

    /* renamed from: t */
    public static String m140489t(String domain, String foldId, int maxCount, String extNames, String fid, int type) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        if (C26117w.m106865q(foldId)) {
            return String.format(domain + "computerFiles/upload-key-new?type=%d&maxlimitcount=%d&extNames=%s&courseFid=%s", Integer.valueOf(type), Integer.valueOf(maxCount), extNames, fid);
        }
        return String.format(domain + "computerFiles/upload-key-new?type=%d&folderId=%s&maxlimitcount=%d&extNames=%s&courseFid=%s", Integer.valueOf(type), foldId, Integer.valueOf(maxCount), extNames, fid);
    }

    /* renamed from: u */
    public static String m140490u(String uniqeId) {
        return String.format(C2986a.f3175a + "external/m/file/%s", uniqeId);
    }

    /* renamed from: v */
    public static String m140491v(String resid, String name) {
        return String.format(C2986a.f3176b + "external/m/file/%s?name=%s", resid, name);
    }

    /* renamed from: w */
    public static String m140492w(String domain, String puid, String type, int pageSize, int page, String fid) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return String.format(domain + "api/sarepan/sortedfiles?puid=%s&type=%s&size=%d&page=%d&fid=%s", puid, type, Integer.valueOf(pageSize), Integer.valueOf(page), fid);
    }

    /* renamed from: x */
    public static String m140493x(String puid, String kw2, int size, int page, String fid) {
        return String.format(C2986a.f3175a + "api/sarepan/search?puid=%s&kw=%s&size=%d&page=%d&fid=%s&showCollect=1", puid, kw2, Integer.valueOf(size), Integer.valueOf(page), fid);
    }

    /* renamed from: y */
    public static String m140494y(String domain, String foldId, int maxCount, String fid) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        if (C26117w.m106865q(foldId)) {
            return String.format(domain + "computerFiles/upload-key-new?type=3&maxlimitcount=%d&fid=%s", Integer.valueOf(maxCount), fid);
        }
        return String.format(domain + "computerFiles/upload-key-new?type=3&folderId=%s&maxlimitcount=%d&fid=%s", foldId, Integer.valueOf(maxCount), fid);
    }

    /* renamed from: c */
    public static String m140472c(String resids, String token) {
        return String.format(C2986a.f3175a + "api/extfilesInfo?resids=%s&puid=%s&_token=%s", resids, AccountManager.m97946E().m97969F().getPuid(), token);
    }
}
