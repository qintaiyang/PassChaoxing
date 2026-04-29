package p047bk;

import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Mirror;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2987b {

    /* renamed from: a */
    public static String f3182a = "chaoxing.com";

    /* renamed from: b */
    public static String f3183b = "https://pan-yz.chaoxing.com/";

    /* renamed from: c */
    public static String f3184c = "https://noteyd.chaoxing.com/";

    /* renamed from: d */
    public static String f3185d = "https://groupyd2.chaoxing.com/";

    /* renamed from: e */
    public static String f3186e = "https://groupyd.chaoxing.com/";

    /* renamed from: f */
    public static String f3187f = "https://notice.chaoxing.com/";

    /* renamed from: g */
    public static String f3188g = "https://statisticyd.chaoxing.com/";

    /* renamed from: k */
    public static String m4490k(String fid, int isMirror) {
        if (isMirror != 1) {
            return f3182a;
        }
        Mirror mirrorM4483d = C33960f.m137127c(fid) ? m4483d() : m4487h(fid);
        if (mirrorM4483d == null) {
            return f3182a;
        }
        String mirrorDomain = mirrorM4483d.getMirrorDomain();
        if (C33960f.m137127c(mirrorDomain)) {
            return f3182a;
        }
        int iIndexOf = mirrorDomain.indexOf(C3734b.f7400h);
        if (iIndexOf > -1) {
            f3182a = mirrorDomain.substring(iIndexOf + 1);
        }
        return f3182a;
    }

    /* renamed from: l */
    public static String m4491l(String fid, int isMirror) {
        if (isMirror != 1) {
            return "https://mooc1-api.chaoxing.com/";
        }
        Mirror mirrorM4483d = C33960f.m137127c(fid) ? m4483d() : m4487h(fid);
        if (mirrorM4483d == null) {
            return "https://mooc1-api.chaoxing.com/";
        }
        String str = mirrorM4483d.getCourseDomain() + "/";
        return C33960f.m137127c(str) ? "https://mooc1-api.chaoxing.com/" : str;
    }

    /* renamed from: b */
    public static String m4481b(String fid, int isMirror, String mirrorConfig) {
        if (C33960f.m137127c(C2986a.f3178d)) {
            C2986a.f3178d = f3185d;
        }
        if (isMirror != 1) {
            String str = f3185d;
            C2986a.f3178d = str;
            return str;
        }
        Mirror mirrorM4483d = C33960f.m137127c(fid) ? m4483d() : m4487h(fid);
        if (mirrorM4483d == null) {
            return C33960f.m137139o(mirrorConfig) ? m4482c(mirrorConfig) : C2986a.f3178d;
        }
        if (C33960f.m137127c(mirrorM4483d.getDynamicDomain())) {
            return C2986a.f3178d;
        }
        return mirrorM4483d.getDynamicDomain() + "/";
    }

    /* renamed from: c */
    public static String m4482c(String mirrorConfig) {
        C2986a.f3178d = f3185d;
        if (C33960f.m137127c(mirrorConfig)) {
            return C2986a.f3178d;
        }
        String strOptString = C2986a.f3178d;
        try {
            strOptString = new JSONObject(mirrorConfig).optString("groupyd2Domain");
            if (C33960f.m137127c(strOptString)) {
                strOptString = C2986a.f3178d;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return strOptString + "/";
    }

    /* renamed from: f */
    public static String m4485f(String fid, int isMirror, String mirrorConfig) {
        if (C33960f.m137127c(C2986a.f3179e)) {
            C2986a.f3179e = f3186e;
        }
        if (isMirror != 1) {
            String str = f3186e;
            C2986a.f3179e = str;
            return str;
        }
        Mirror mirrorM4483d = C33960f.m137127c(fid) ? m4483d() : m4487h(fid);
        if (mirrorM4483d == null) {
            return C33960f.m137139o(mirrorConfig) ? m4486g(mirrorConfig) : C2986a.f3179e;
        }
        if (C33960f.m137127c(mirrorM4483d.getGroupDomain())) {
            return C2986a.f3179e;
        }
        return mirrorM4483d.getGroupDomain() + "/";
    }

    /* renamed from: g */
    public static String m4486g(String mirrorConfig) {
        C2986a.f3179e = f3186e;
        if (C33960f.m137127c(mirrorConfig)) {
            return C2986a.f3179e;
        }
        String strOptString = C2986a.f3179e;
        try {
            strOptString = new JSONObject(mirrorConfig).optString("groupydDomain");
            if (C33960f.m137127c(strOptString)) {
                strOptString = C2986a.f3179e;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return strOptString + "/";
    }

    /* renamed from: i */
    public static String m4488i(String fid) {
        Mirror mirrorM32294a;
        JSONObject jSONObject = new JSONObject();
        try {
            if (C33960f.m137127c(fid)) {
                fid = AccountManager.m97946E().m97969F().getFid();
            }
            mirrorM32294a = C8528c.m32294a(fid);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (mirrorM32294a == null) {
            return jSONObject.toString();
        }
        jSONObject.put("fid", fid);
        jSONObject.put("YunPanDomain", mirrorM32294a.getYunPanDomain());
        return jSONObject.toString();
    }

    /* renamed from: j */
    public static String m4489j() {
        return m4490k("", 1);
    }

    /* renamed from: m */
    public static String m4492m(String fid, int isMirror, String mirrorConfig) {
        if (C33960f.m137127c(C2986a.f3177c)) {
            C2986a.f3177c = f3184c;
        }
        if (isMirror != 1) {
            String str = f3184c;
            C2986a.f3177c = str;
            return str;
        }
        Mirror mirrorM4483d = C33960f.m137127c(fid) ? m4483d() : m4487h(fid);
        if (mirrorM4483d == null) {
            return C33960f.m137139o(mirrorConfig) ? m4493n(mirrorConfig) : C2986a.f3177c;
        }
        if (C33960f.m137127c(mirrorM4483d.getNoteDomain())) {
            return C2986a.f3177c;
        }
        return mirrorM4483d.getNoteDomain() + "/";
    }

    /* renamed from: n */
    public static String m4493n(String mirrorConfig) {
        C2986a.f3177c = f3184c;
        if (C33960f.m137127c(mirrorConfig)) {
            return C2986a.f3177c;
        }
        String strOptString = C2986a.f3177c;
        try {
            strOptString = new JSONObject(mirrorConfig).optString("noteydDomain");
            if (C33960f.m137127c(strOptString)) {
                strOptString = C2986a.f3177c;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return strOptString + "/";
    }

    /* renamed from: o */
    public static String m4494o(String fid, int isMirror, String mirrorConfig) {
        if (C33960f.m137127c(C2986a.f3180f)) {
            C2986a.f3180f = f3187f;
        }
        if (isMirror != 1) {
            String str = f3187f;
            C2986a.f3180f = str;
            return str;
        }
        Mirror mirrorM4483d = C33960f.m137127c(fid) ? m4483d() : m4487h(fid);
        if (mirrorM4483d == null) {
            return C33960f.m137139o(mirrorConfig) ? m4495p(mirrorConfig) : C2986a.f3180f;
        }
        if (C33960f.m137127c(mirrorM4483d.getNoticeDomain())) {
            return C2986a.f3180f;
        }
        return mirrorM4483d.getNoticeDomain() + "/";
    }

    /* renamed from: p */
    public static String m4495p(String mirrorConfig) {
        C2986a.f3180f = f3187f;
        if (C33960f.m137127c(mirrorConfig)) {
            return C2986a.f3180f;
        }
        String strOptString = C2986a.f3180f;
        try {
            strOptString = new JSONObject(mirrorConfig).optString("noticeDomain");
            if (C33960f.m137127c(strOptString)) {
                strOptString = C2986a.f3180f;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return strOptString + "/";
    }

    /* renamed from: q */
    public static String m4496q(String fid, int isMirror) {
        return m4497r(fid, isMirror, "");
    }

    /* renamed from: r */
    public static String m4497r(String fid, int isMirror, String mirrorConfig) {
        if (C33960f.m137127c(C2986a.f3175a)) {
            C2986a.f3175a = f3183b;
        }
        if (isMirror != 1) {
            String str = f3183b;
            C2986a.f3175a = str;
            return str;
        }
        Mirror mirrorM4483d = C33960f.m137127c(fid) ? m4483d() : m4487h(fid);
        if (mirrorM4483d == null) {
            return C33960f.m137139o(mirrorConfig) ? m4499t(mirrorConfig) : C2986a.f3175a;
        }
        if (C33960f.m137127c(mirrorM4483d.getYunPanDomain())) {
            return C2986a.f3175a;
        }
        return mirrorM4483d.getYunPanDomain() + "/";
    }

    /* renamed from: s */
    public static String m4498s() {
        return m4499t("");
    }

    /* renamed from: t */
    public static String m4499t(String mirrorConfig) {
        C2986a.f3175a = f3183b;
        if (C33960f.m137127c(mirrorConfig)) {
            return C2986a.f3175a;
        }
        String strOptString = C2986a.f3175a;
        try {
            strOptString = new JSONObject(mirrorConfig).optString("YunPanDomain");
            if (C33960f.m137127c(strOptString)) {
                strOptString = C2986a.f3175a;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return strOptString + "/";
    }

    /* renamed from: a */
    public static boolean m4480a(String fid) {
        if (m4487h(fid) != null) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public static Mirror m4483d() {
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null && !unitConfigInfos.isEmpty()) {
            for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                if (unitConfigInfo.getMirror() != null) {
                    return unitConfigInfo.getMirror();
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: e */
    public static String m4484e() {
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null && !unitConfigInfos.isEmpty()) {
            for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                if (unitConfigInfo.getMirror() != null) {
                    return unitConfigInfo.getFid() + "";
                }
            }
        }
        return "";
    }

    /* renamed from: h */
    public static Mirror m4487h(String fid) {
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null && !unitConfigInfos.isEmpty()) {
            for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                if (C26117w.m106852d(fid, unitConfigInfo.getFid() + "")) {
                    return unitConfigInfo.getMirror();
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: u */
    public static void m4500u(String fid) {
        Mirror mirrorM4487h;
        if (C33960f.m137127c(fid)) {
            mirrorM4487h = m4483d();
        } else {
            mirrorM4487h = m4487h(fid);
        }
        if (mirrorM4487h == null) {
            C2986a.f3177c = f3184c;
            C2986a.f3178d = f3185d;
            C2986a.f3179e = f3186e;
            C2986a.f3180f = f3187f;
            C2986a.f3181g = f3188g;
            return;
        }
        if (C39327a.f143039q) {
            if (C33960f.m137127c(mirrorM4487h.getNoteDomain())) {
                C2986a.f3177c = f3184c;
            } else {
                C2986a.f3177c = mirrorM4487h.getNoteDomain() + "/";
            }
            if (C33960f.m137127c(mirrorM4487h.getGroupDomain())) {
                C2986a.f3179e = f3186e;
            } else {
                C2986a.f3179e = mirrorM4487h.getGroupDomain() + "/";
            }
            if (C33960f.m137127c(mirrorM4487h.getDynamicDomain())) {
                C2986a.f3178d = f3185d;
            } else {
                C2986a.f3178d = mirrorM4487h.getDynamicDomain() + "/";
            }
            if (C33960f.m137127c(mirrorM4487h.getNoticeDomain())) {
                C2986a.f3180f = f3187f;
            } else {
                C2986a.f3180f = mirrorM4487h.getNoticeDomain() + "/";
            }
            if (C33960f.m137127c(mirrorM4487h.getStatisticYdDomain())) {
                C2986a.f3181g = f3188g;
                return;
            }
            C2986a.f3181g = mirrorM4487h.getStatisticYdDomain() + "/";
        }
    }
}
