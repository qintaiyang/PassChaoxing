package jo;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.study.home.mainpage2.MainPageConfigManager;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.voice.C22820i;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.lang.reflect.InvocationTargetException;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p1063wv.C41243d;
import p746lm.InterfaceC37480f;
import p787nm.C37970a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jo.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35171a extends C10880b {

    /* renamed from: c */
    public static final String f132791c = "sp_service_config";

    /* renamed from: d */
    public static C35171a f132792d = null;

    /* renamed from: e */
    public static final String f132793e = "rights";

    /* renamed from: b */
    public boolean f132794b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jo.a$a */
    public class a implements Observer<C32518b<String>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                String strM139767d = C35171a.this.m139767d(apiResponse.f125855c);
                if (!C33960f.m137127c(strM139767d)) {
                    C35171a.this.m139773l(strM139767d);
                }
            }
            C35171a.this.f132794b = true;
        }
    }

    /* renamed from: e */
    public static C35171a m139765e(Context context) {
        if (f132792d == null) {
            f132792d = new C35171a(context.getApplicationContext());
        }
        return f132792d;
    }

    /* renamed from: d */
    public final String m139767d(String json) {
        try {
            JSONObject jSONObject = new JSONObject(json);
            return jSONObject.optInt("result") == 1 ? jSONObject.optJSONObject("data").optString("appconfig") : "";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: g */
    public void m139768g() {
        ServiceAppConfig serviceAppConfig;
        String strM91367f = C22775j0.m91367f(this.f36805a, f132791c, "");
        if (TextUtils.isEmpty(strM91367f) || (serviceAppConfig = (ServiceAppConfig) C41243d.m166798a().m107935r(strM91367f, ServiceAppConfig.class)) == null) {
            return;
        }
        m139769h(serviceAppConfig);
    }

    /* renamed from: i */
    public boolean m139770i() {
        return this.f132794b;
    }

    /* renamed from: j */
    public void m139771j() {
        ((InterfaceC37480f) C32535s.m132432d("https://learn.chaoxing.com/", true).m160426g(InterfaceC37480f.class)).m154213c().observeForever(new a());
    }

    /* renamed from: k */
    public void m139772k() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C22775j0.m91372k(this.f36805a, f132791c);
        C39327a.f143035m = true;
        C39327a.f142997C = true;
        C39327a.f142998D = true;
        C39327a.f142996B = true;
        C39327a.f143047y = true;
        C39327a.f142995A = true;
        C39327a.f142999E = true;
        C39327a.f143048z = true;
        C39327a.f143000F = true;
        C39327a.f143001G = true;
        C39327a.f143002H = false;
        C39327a.f143003I = true;
        C39327a.f143004J = true;
        C39327a.f143005K = true;
        C39327a.f143006L = true;
        C39327a.f143015U = 1;
        C39327a.f143019Y = true;
        C39327a.f143022a0 = true;
        C39327a.f143024b0 = true;
        C22820i.f84290d = -1;
        MainPageConfigManager.m89101A();
        this.f132794b = false;
    }

    public C35171a(Context mContext) {
        super(mContext);
    }

    /* renamed from: f */
    public static int m139766f() {
        ServiceAppConfig serviceAppConfig;
        Context contextM24570a = C6759c.m24570a();
        if (contextM24570a == null) {
            return 1;
        }
        String strM91367f = C22775j0.m91367f(contextM24570a, f132791c, "");
        if (TextUtils.isEmpty(strM91367f) || (serviceAppConfig = (ServiceAppConfig) C41243d.m166798a().m107935r(strM91367f, ServiceAppConfig.class)) == null) {
            return 1;
        }
        m139765e(contextM24570a).m139769h(serviceAppConfig);
        C6335d.m22919d().m23008u().mo22909i("ConfigManager", "userType = " + serviceAppConfig.getUserType());
        return serviceAppConfig.getUserType();
    }

    /* renamed from: h */
    public void m139769h(ServiceAppConfig serviceConfig) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29 = false;
        if (serviceConfig.getNoMoney() != 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        C39327a.f143035m = z11;
        if (serviceConfig.getNoNotes() != 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        C39327a.f142997C = z12;
        if (serviceConfig.getNoNoteRecommend() != 1) {
            z13 = true;
        } else {
            z13 = false;
        }
        C39327a.f142998D = z13;
        if (serviceConfig.getNoCircle() != 1) {
            z14 = true;
        } else {
            z14 = false;
        }
        C39327a.f142996B = z14;
        if (serviceConfig.getNoNewChatGroup() != 1) {
            z15 = true;
        } else {
            z15 = false;
        }
        C39327a.f143047y = z15;
        if (serviceConfig.getNoNewCircle() != 1) {
            z16 = true;
        } else {
            z16 = false;
        }
        C39327a.f142995A = z16;
        if (serviceConfig.getNoNotice() != 1) {
            z17 = true;
        } else {
            z17 = false;
        }
        C39327a.f142999E = z17;
        if (serviceConfig.getNoNewTeam() != 1) {
            z18 = true;
        } else {
            z18 = false;
        }
        C39327a.f143048z = z18;
        if (serviceConfig.getNoPersonalInviteCode() != 1) {
            z19 = true;
        } else {
            z19 = false;
        }
        C39327a.f143000F = z19;
        if (serviceConfig.getNoSpecialMarket() != 1) {
            z21 = true;
        } else {
            z21 = false;
        }
        C39327a.f143001G = z21;
        C39327a.f143002H = false;
        if (serviceConfig.getHiddenNote() != 1) {
            z22 = true;
        } else {
            z22 = false;
        }
        C39327a.f143003I = z22;
        if (serviceConfig.getHiddenYunpan() != 1) {
            z23 = true;
        } else {
            z23 = false;
        }
        C39327a.f143004J = z23;
        if (serviceConfig.getForbidOpenThirdUrl() != 1) {
            z24 = true;
        } else {
            z24 = false;
        }
        C39327a.f143005K = z24;
        if (serviceConfig.getNoAboutOthers() != 1) {
            z25 = true;
        } else {
            z25 = false;
        }
        C39327a.f143006L = z25;
        C39327a.f143015U = serviceConfig.getUserType();
        if (serviceConfig.getNoNoteComment() != 1) {
            z26 = true;
        } else {
            z26 = false;
        }
        C39327a.f143019Y = z26;
        if (serviceConfig.getForbidContactOthers() == 1) {
            z27 = true;
        } else {
            z27 = false;
        }
        C39327a.f143020Z = z27;
        if (serviceConfig.getNoCommonHomePage() == 0) {
            z28 = true;
        } else {
            z28 = false;
        }
        C39327a.f143022a0 = z28;
        if (serviceConfig.getNoSendXxtMail() == 0) {
            z29 = true;
        }
        C39327a.f143024b0 = z29;
        C22820i.f84290d = serviceConfig.getNoAiStar();
        MainPageConfigManager.m89102B(serviceConfig.getHpConfig());
        ServiceAppConfig.setCurConfig(serviceConfig);
        EventBus.getDefault().post(new C37970a());
    }

    /* renamed from: l */
    public final void m139773l(String configString) {
        if (!C33960f.m137127c(configString)) {
            C22775j0.m91371j(this.f36805a, f132791c, configString);
            ServiceAppConfig serviceAppConfig = (ServiceAppConfig) C41243d.m166798a().m107935r(configString, ServiceAppConfig.class);
            if (serviceAppConfig != null) {
                m139769h(serviceAppConfig);
            }
        }
    }
}
