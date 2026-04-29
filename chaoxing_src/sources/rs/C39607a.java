package rs;

import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Mirror;
import com.chaoxing.study.account.model.UnitConfigInfo;
import ie.C33960f;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rs.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39607a {

    /* renamed from: a */
    public static boolean f143765a = false;

    /* renamed from: b */
    public static String f143766b = ".chaoxing.com";

    /* renamed from: c */
    public static final String f143767c = "http://group.yd.chaoxing.com/";

    /* renamed from: d */
    public static final String f143768d = "https://groupyd.chaoxing.com/";

    /* renamed from: e */
    public static final String f143769e = "https://groupweb.chaoxing.com/";

    /* renamed from: f */
    public static final String f143770f = "https://noteyd.chaoxing.com/";

    /* renamed from: g */
    public static final String f143771g = "https://statisticyd.chaoxing.com/";

    /* renamed from: h */
    public static final String f143772h = "https://notice.chaoxing.com/";

    /* renamed from: i */
    public static final String f143773i = "https://groupyd2.chaoxing.com/";

    /* renamed from: j */
    public static final String f143774j = "https://learn.chaoxing.com/";

    /* renamed from: k */
    public static final String f143775k = "https://contactsyd.chaoxing.com/";

    /* renamed from: l */
    public static final String f143776l = "https://sso.chaoxing.com/";

    /* renamed from: m */
    public static final String f143777m = "https://mobilelearn.chaoxing.com/";

    /* renamed from: n */
    public static final String f143778n = "https://x.chaoxing.com/";

    /* renamed from: o */
    public static final String f143779o = "http://study-api.chaoxing.com/";

    /* renamed from: p */
    public static String f143780p = "https://mooc1-api.chaoxing.com/";

    /* renamed from: c */
    public static String m160775c(String str, int i11) {
        if (i11 != 1) {
            return f143766b;
        }
        if (C33960f.m137127c(str)) {
            str = AccountManager.m97946E().m97969F().getFid();
        }
        Mirror mirrorM160773a = m160773a(str);
        if (mirrorM160773a == null) {
            return f143766b;
        }
        String mirrorDomain = AccountManager.m97946E().m97997T().getMirror().getMirrorDomain();
        if (C33960f.m137137m(mirrorDomain)) {
            f143766b = mirrorDomain;
            return mirrorDomain;
        }
        String moocDomain = mirrorM160773a.getMoocDomain();
        int iIndexOf = moocDomain.indexOf(C3734b.f7400h);
        if (iIndexOf > -1) {
            f143766b = moocDomain.substring(iIndexOf);
        }
        return f143766b;
    }

    /* renamed from: r */
    public static String m160790r(String str, int i11) {
        if (i11 != 1) {
            return f143766b;
        }
        if (C33960f.m137127c(str)) {
            str = AccountManager.m97946E().m97969F().getFid();
        }
        Mirror mirrorM160773a = m160773a(str);
        return mirrorM160773a == null ? f143780p : mirrorM160773a.getMoocDomain();
    }

    /* renamed from: d */
    public static String m160776d() {
        if (!f143765a) {
            return "https://groupweb.chaoxing.com/";
        }
        m160774b();
        return "https://groupweb" + f143766b + "/";
    }

    /* renamed from: e */
    public static String m160777e() {
        if (!f143765a) {
            return f143768d;
        }
        m160774b();
        return "https://groupyd" + f143766b + "/";
    }

    /* renamed from: f */
    public static String m160778f() {
        if (!f143765a) {
            return "https://groupyd2.chaoxing.com/";
        }
        m160774b();
        return "https://groupyd2" + f143766b + "/";
    }

    /* renamed from: g */
    public static String m160779g() {
        if (!f143765a) {
            return f143767c;
        }
        m160774b();
        return "https://groupyd" + f143766b + "/";
    }

    /* renamed from: h */
    public static String m160780h() {
        return "https://learn.chaoxing.com/";
    }

    /* renamed from: i */
    public static String m160781i(String str) {
        if (f143765a) {
            if (C33960f.m137127c(str)) {
                str = AccountManager.m97946E().m97969F().getFid();
            }
            String mobilelearnDomain = m160773a(str).getMobilelearnDomain();
            if (C33960f.m137137m(mobilelearnDomain)) {
                return mobilelearnDomain;
            }
        }
        return "https://mobilelearn.chaoxing.com/";
    }

    /* renamed from: j */
    public static String m160782j() {
        return "https://contactsyd.chaoxing.com/";
    }

    /* renamed from: k */
    public static String m160783k() {
        if (!f143765a) {
            return f143770f;
        }
        m160774b();
        return "https://noteyd" + f143766b + "/";
    }

    /* renamed from: l */
    public static String m160784l() {
        if (!f143765a) {
            return f143772h;
        }
        m160774b();
        return "https://notice" + f143766b + "/";
    }

    /* renamed from: m */
    public static String m160785m() {
        if (!f143765a) {
            return "https://sso.chaoxing.com/";
        }
        m160774b();
        return "https://sso" + f143766b + "/";
    }

    /* renamed from: n */
    public static String m160786n() {
        if (!f143765a) {
            return "https://statisticyd.chaoxing.com/";
        }
        m160774b();
        return "https://statisticyd" + f143766b + "/";
    }

    /* renamed from: o */
    public static String m160787o(String str) {
        if (f143765a) {
            if (C33960f.m137127c(str)) {
                str = AccountManager.m97946E().m97969F().getFid();
            }
            String studyApiDomain = m160773a(str).getStudyApiDomain();
            if (C33960f.m137137m(studyApiDomain)) {
                return studyApiDomain;
            }
        }
        return f143779o;
    }

    /* renamed from: p */
    public static String m160788p(String str) {
        if (f143765a) {
            if (C33960f.m137127c(str)) {
                str = AccountManager.m97946E().m97969F().getFid();
            }
            String xxtClassDomain = m160773a(str).getXxtClassDomain();
            if (C33960f.m137137m(xxtClassDomain)) {
                return xxtClassDomain;
            }
        }
        return "https://x.chaoxing.com/";
    }

    /* renamed from: s */
    public static void m160791s(boolean z11) {
        f143765a = z11;
    }

    /* renamed from: a */
    public static Mirror m160773a(String str) {
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null && !unitConfigInfos.isEmpty()) {
            for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                if (Objects.equals(str, unitConfigInfo.getFid() + "")) {
                    return unitConfigInfo.getMirror();
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: b */
    public static String m160774b() {
        return m160775c(AccountManager.m97946E().m97969F().getFid(), 1);
    }

    /* renamed from: q */
    public static String m160789q() {
        return m160790r(AccountManager.m97946E().m97969F().getFid(), 1);
    }
}
