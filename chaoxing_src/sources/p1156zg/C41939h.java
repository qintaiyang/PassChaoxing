package p1156zg;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.mine.C24686g;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.InterfaceC0113c;
import p1088xj.C41412d;
import p1088xj.C41414f;
import p1096xr.C41467h;
import p678j9.C35109t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zg.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41939h extends C10880b {

    /* renamed from: c */
    public static final String f152281c = "UserCollectedInfoManager";

    /* renamed from: d */
    public static C41939h f152282d = null;

    /* renamed from: e */
    public static final int f152283e = 1;

    /* renamed from: f */
    public static final int f152284f = 2;

    /* renamed from: g */
    public static final int f152285g = 1;

    /* renamed from: h */
    public static final int f152286h = 2;

    /* renamed from: i */
    public static final int f152287i = 3;

    /* renamed from: j */
    public static final int f152288j = 1;

    /* renamed from: k */
    public static final int f152289k = 5;

    /* renamed from: l */
    public static final int f152290l = 6;

    /* renamed from: m */
    public static final int f152291m = 8;

    /* renamed from: n */
    public static final int f152292n = 10;

    /* renamed from: o */
    public static final int f152293o = 11;

    /* renamed from: p */
    public static final int f152294p = 12;

    /* renamed from: q */
    public static final int f152295q = 13;

    /* renamed from: r */
    public static final int f152296r = 14;

    /* renamed from: s */
    public static boolean f152297s = false;

    /* renamed from: t */
    public static final String f152298t = "COLLECTED_INFO_";

    /* renamed from: b */
    public final C24686g f152299b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zg.h$a */
    public class a implements InterfaceC0113c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f152300a;

        public a(final String val$puid) {
            this.f152300a = val$puid;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean data) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            C22775j0.m91370i(C41939h.this.f36805a, "COLLECTED_INFO__" + this.f152300a, Boolean.TRUE);
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
        }
    }

    /* renamed from: l */
    public void m169700l() {
        f152297s = true;
    }

    /* renamed from: m */
    public final void m169701m(String param) {
        try {
            m169702n(param, null);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f152281c, "saveUserCollectedInfo = ", e11);
        }
    }

    /* renamed from: c */
    public static C41939h m169691c() {
        if (f152282d == null) {
            f152282d = new C41939h(C6759c.m24570a());
        }
        return f152282d;
    }

    /* renamed from: f */
    public static JSONObject m169692f(int mainClass, int subClass, String content) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mainClass", mainClass);
            jSONObject.put("subClass", subClass);
            jSONObject.put("content", content);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* renamed from: d */
    public final String m169693d() {
        try {
            return Settings.System.getString(this.f36805a.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: e */
    public final String m169694e() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f36805a.getSystemService("connectivity")).getActiveNetworkInfo();
            return activeNetworkInfo != null ? activeNetworkInfo.getType() == 1 ? activeNetworkInfo.getTypeName() : activeNetworkInfo.getType() == 0 ? activeNetworkInfo.getSubtypeName() : "" : "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: i */
    public void m169697i(int subClass, String content) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(m169692f(3, subClass, content));
        m169701m(jSONArray.toString());
    }

    /* renamed from: j */
    public void m169698j() {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(m169692f(2, 2, ""));
        m169701m(jSONArray.toString());
    }

    /* renamed from: k */
    public void m169699k(String content) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(m169692f(2, 1, content));
        m169701m(jSONArray.toString());
    }

    public C41939h(Context mContext) {
        super(mContext);
        this.f152299b = new C24686g();
    }

    /* renamed from: a */
    public static /* synthetic */ void m169689a(InterfaceC0113c interfaceC0113c, C35109t c35109t) {
        String errorMsg;
        if (c35109t.isSuccessful() && c35109t.m139286g() != null) {
            ResponseData2 responseData2 = (ResponseData2) c35109t.m139286g();
            if (responseData2.getResult() == 1) {
                errorMsg = responseData2.getMsg();
                if (interfaceC0113c != null) {
                    interfaceC0113c.onSuccess(Boolean.TRUE);
                }
            } else {
                errorMsg = responseData2.getErrorMsg();
            }
            C6335d.m22919d().m23008u().mo22909i(f152281c, responseData2.getResult() + " = saveUserCollectedInfo onResponse.." + errorMsg);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f152281c, "saveUserCollectedInfo error " + c35109t);
    }

    /* renamed from: g */
    public String m169695g() {
        int iM167711a = C41412d.m167711a();
        if (iM167711a == 1) {
            return "中国移动";
        }
        if (iM167711a == 2) {
            return "中国联通";
        }
        if (iM167711a == 3) {
            return "中国电信";
        }
        return "";
    }

    /* renamed from: h */
    public void m169696h() {
        try {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (((Boolean) C22775j0.m91366e(this.f36805a, "COLLECTED_INFO__" + puid, Boolean.FALSE)).booleanValue()) {
                if (f152297s) {
                    f152297s = false;
                    m169697i(14, m169695g());
                    return;
                }
                return;
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(m169692f(3, 5, m169693d()));
            jSONArray.put(m169692f(3, 6, C41467h.m167839j().m167843l()));
            jSONArray.put(m169692f(3, 8, Build.MODEL));
            jSONArray.put(m169692f(3, 10, m169694e()));
            jSONArray.put(m169692f(3, 11, Build.BRAND));
            jSONArray.put(m169692f(3, 12, C41414f.m167714a()));
            jSONArray.put(m169692f(3, 13, Build.VERSION.RELEASE));
            if (f152297s) {
                jSONArray.put(m169692f(3, 14, m169695g()));
            }
            m169702n(jSONArray.toString(), new a(puid));
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f152281c, "onLoginSuccess = ", e11);
        }
    }

    /* renamed from: n */
    public final void m169702n(String param, final InterfaceC0113c<Boolean> callback) {
        C6335d.m22919d().m23008u().mo22909i(f152281c, "saveUserCollectedInfo..." + param);
        this.f152299b.m101045u(AccountManager.m97946E().m97969F().getPuid(), param).observeForever(new Observer() { // from class: zg.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C41939h.m169689a(callback, (C35109t) obj);
            }
        });
    }
}
