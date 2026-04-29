package com.chaoxing.mobile;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.baidu.location.LocationClient;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.chaoxing.aivoiceui.C5949b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.input.CInput;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.rtc.EaseCallKit;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.miaoyan.MobManager;
import com.chaoxing.mobile.push.C20731s;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.voice.C22820i;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26107m;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.push.HmsMessaging;
import com.networkbench.agent.impl.NBSAppAgent;
import com.p457uc.crashsdk.export.CrashApi;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.socialize.UMShareAPI;
import fi.C33066a;
import java.lang.reflect.InvocationTargetException;
import p006a5.C0094d;
import p010a9.C0112b;
import p043b7.C2897h;
import p1096xr.C41460a;
import p1096xr.C41467h;
import p1147z6.C41879b;
import p1154ze.C41927b;
import p1154ze.C41929d;
import p1156zg.C41937f;
import p576ff.C33050b;
import p734l5.InterfaceC37327d;
import p899qv.C39327a;
import td.C40276a;
import td.InterfaceC40277b;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C23422z {

    /* renamed from: a */
    public static final String f86695a = "first_delete_token";

    /* renamed from: e */
    public static void m94017e(Application application) {
        SDKInitializer.setAgreePrivacy(application, true);
        LocationClient.setAgreePrivacy(true);
        SDKInitializer.initialize(application);
        SDKInitializer.setCoordType(CoordType.BD09LL);
    }

    /* renamed from: k */
    public static void m94023k(Application application) {
        try {
            NBSAppAgent.setCellCollectEnabled(false);
            NBSAppAgent.setLicenseKey(C13476g.f46383y).setRedirectHost("wkrd.tingyun.com").setStartOption(16383).start(application);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.z$a */
    public class a implements C41467h.c {
        @Override // p1096xr.C41467h.c
        /* renamed from: a */
        public void mo94028a() {
            if (!AccountManager.m97946E().m98012c0()) {
                AccountManager.m97946E().m97976I0();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.z$b */
    public class b implements InterfaceC40277b {
        @Override // td.InterfaceC40277b
        /* renamed from: a */
        public void mo94029a(Context context) {
            MobclickAgent.onResume(context);
        }

        @Override // td.InterfaceC40277b
        /* renamed from: b */
        public void mo94030b(Context context) {
            MobclickAgent.onPause(context);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m94014b(Application application) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean zBooleanValue = ((Boolean) C22775j0.m91366e(application, f86695a, Boolean.FALSE)).booleanValue();
        if (C0112b.m561b() && !zBooleanValue) {
            C6335d.m22919d().mo22909i("ThirdLibraries", "token deleted start.....");
            m94015c(application);
        }
        m94025m(application);
    }

    /* renamed from: c */
    public static void m94015c(Application application) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            HmsInstanceId.getInstance(application).deleteToken(C13476g.f46371m, HmsMessaging.DEFAULT_TOKEN_SCOPE);
            C6335d.m22919d().mo22909i("ThirdLibraries", "token deleted successfully");
            C22775j0.m91370i(application, f86695a, Boolean.TRUE);
        } catch (ApiException e11) {
            C6335d.m22919d().mo22908e("ThirdLibraries", "deleteToken failed.", e11);
            C22775j0.m91370i(application, f86695a, Boolean.FALSE);
        }
    }

    /* renamed from: j */
    public static void m94022j(Application application) {
        if (C39327a.f143007M) {
            MobManager.m66609g(application, false);
        }
    }

    /* renamed from: n */
    public static boolean m94026n() {
        String str = Build.MANUFACTURER;
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("huawei") || lowerCase.contains("honor") || lowerCase.contains("oce");
    }

    /* renamed from: o */
    public static void m94027o(Application application) {
        try {
            UMConfigure.preInit(application, C13476g.f46384z, C13476g.f46354A);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m94013a() {
        if (C8104e.m30969l().m30980n() instanceof MainTabActivity) {
            C5949b.m20256b();
        }
    }

    /* renamed from: d */
    public static void m94016d(final Application application) {
        m94021i(application);
        m94024l(application);
        m94027o(application);
        m94019g(application);
        new Thread(new Runnable() { // from class: com.chaoxing.mobile.x
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                C23422z.m94014b(application);
            }
        }).start();
        try {
            m94023k(application);
            m94020h(application);
            m94017e(application);
            m94018f(application);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        m94022j(application);
        C41515b.m167933g().m167976n(application);
    }

    /* renamed from: g */
    public static void m94019g(Application application) {
        C0094d.m406i().m418n(application, C26107m.f100226a, false, new C33066a().mo134337a());
        C41879b.m169326c(new C22820i());
        C2897h.m4022a().m4025d(application);
        C0094d.m406i().m408b(new InterfaceC37327d() { // from class: com.chaoxing.mobile.y
            @Override // p734l5.InterfaceC37327d
            /* renamed from: a */
            public final void mo94012a() {
                C23422z.m94013a();
            }
        });
        C41927b.m169655b(new C41929d());
    }

    /* renamed from: h */
    public static void m94020h(Application application) {
        EaseCallKit.m34361v().m34363B(application, new C33050b());
        C8717g0.m33312u0(application);
    }

    /* renamed from: i */
    public static void m94021i(Application application) {
        if (CInput.m28637j(application)) {
            CInput.m28642o(application, false);
        }
    }

    /* renamed from: l */
    public static void m94024l(Application application) {
        C41460a c41460aM167826f = C41460a.m167821a().m167829i(false).m167827g(C13476g.f46376r).m167826f("oaid_cert/" + application.getPackageName() + ".cert.pem");
        c41460aM167826f.m167828h(new C41937f());
        C41467h.m167839j().m167848r(application, c41460aM167826f, new a());
    }

    /* renamed from: m */
    public static void m94025m(Application application) {
        try {
            try {
                UMShareAPI.get(application);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            UMConfigure.init(application, C13476g.f46384z, application.getResources().getString(C8207R.string.app_name_study), 1, C13476g.f46354A);
            Bundle bundle = new Bundle();
            bundle.putBoolean("mCallNativeDefaultHandler", true);
            CrashApi.getInstance().updateCustomInfo(bundle);
            UMConfigure.setLogEnabled(C0112b.m563d());
            C40276a.m163546d(new b());
            C20731s c20731sM82020k = C20731s.m82020k();
            c20731sM82020k.m82025l(application);
            c20731sM82020k.m82026m(application);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: f */
    public static void m94018f(Application application) {
    }
}
