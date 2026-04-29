package com.chaoxing.mobile;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import android.view.WindowManager;
import android.webkit.WebView;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import ba.C2934b;
import bt.C3017b;
import bw.C3029b;
import bz.C3035a;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.InterfaceC8102c;
import com.chaoxing.library.app.InterfaceC8113n;
import com.chaoxing.mobile.AppApplication;
import com.chaoxing.mobile.activity.InterfaceC8254e;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.chat.manager.C8750m3;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.conferencesw.receiver.ScreenEventReceiver;
import com.chaoxing.mobile.main.branch.C16960q;
import com.chaoxing.mobile.main.branch.C16961r;
import com.chaoxing.mobile.miaoyan.MobManager;
import com.chaoxing.mobile.note.util.C18592j;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.model.SpecialDomain;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26112r;
import com.liulishuo.filedownloader.C28820p;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.file.C28845b;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.ImageLoaderConfiguration;
import com.nostra13.universalimageloader.core.assist.QueueProcessingType;
import com.umeng.analytics.MobclickAgent;
import cu.C32300a;
import de.AbstractC32521e;
import de.C32517a;
import de.C32519c;
import de.C32522f;
import es.C32883a;
import es.C32886d;
import fi.C33066a;
import ga.C33328b;
import ie.C33960f;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ma.C37703b;
import mm.C37784b;
import okhttp3.ConnectionPool;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import org.apache.http.HttpHeaders;
import p006a5.C0093c;
import p010a9.C0112b;
import p011aa.C0117a;
import p045b9.C2920c;
import p047bk.C2987b;
import p050bq.C3011a;
import p1023vp.C40783b;
import p1051wi.C41205a;
import p1078x9.C41342b;
import p1135yv.C41777d;
import p1156zg.C41939h;
import p517di.C32595c;
import p517di.C32596d;
import p517di.C32597e;
import p517di.C32598f;
import p517di.C32599g;
import p517di.C32600h;
import p546ei.C32817a;
import p546ei.C32818b;
import p575fe.C33042a;
import p666iy.C34989a;
import p678j9.C35095f;
import p678j9.C35109t;
import p695ju.C35204b;
import p695ju.InterfaceC35205c;
import p717kj.C35316a;
import p717kj.C35317b;
import p740le.C37446k;
import p741lf.C37454c;
import p861po.C39120a;
import p892qo.C39307b;
import p961t9.C40262a;
import p995up.C40552b;
import r80.C39489a;
import tg.C40282a;
import tg.C40292k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AppApplication extends Application implements LifecycleOwner {

    /* renamed from: b */
    public ScreenEventReceiver f26701b;

    /* renamed from: a */
    public LifecycleRegistry f26700a = new LifecycleRegistry(this);

    /* renamed from: c */
    public WindowManager.LayoutParams f26702c = new WindowManager.LayoutParams();

    /* renamed from: d */
    public InterfaceC8113n f26703d = new C8201d();

    /* renamed from: e */
    public InterfaceC8102c f26704e = new C8202e();

    /* renamed from: f */
    public InterfaceC8254e f26705f = new C8203f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.AppApplication$a */
    public class C8198a implements InterfaceC24057a {

        /* renamed from: a */
        public final /* synthetic */ Context f26706a;

        public C8198a(final Context val$context) {
            this.f26706a = val$context;
        }

        @Override // com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            C2987b.m4500u("");
            try {
                if (VoiceCallManager.m32820i0()) {
                    VoiceCallManager.m32812L(AppApplication.this.getApplicationContext()).m32867S();
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            List<SpecialDomain> specialDomains = AccountManager.m97946E().m97969F().getSpecialDomains();
            if (specialDomains != null) {
                Iterator<SpecialDomain> it = specialDomains.iterator();
                while (it.hasNext()) {
                    String url = it.next().getUrl();
                    if (!C0117a.m582d(url)) {
                        C35095f.m139230l(url).m139277n().m139171a().m139158c().observeForever(new Observer() { // from class: com.chaoxing.mobile.f
                            @Override // androidx.lifecycle.Observer
                            public final void onChanged(Object obj) {
                                AppApplication.C8198a.m31478e((C35109t) obj);
                            }
                        });
                    }
                }
            }
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add("21025259");
                arrayList.add("22329839");
                arrayList.add("53260486");
                arrayList.add("106371411");
                if (arrayList.contains(AccountManager.m97946E().m97969F().getPuid())) {
                    WebView.setWebContentsDebuggingEnabled(true);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            C2987b.m4500u(AccountManager.m97946E().m97969F().getFid());
            C8750m3.m33574y(this.f26706a).m33581G();
            C18592j.m73088c().m73090b(this.f26706a);
            C41939h.m169691c().m169696h();
        }

        /* renamed from: e */
        public static /* synthetic */ void m31478e(C35109t c35109t) {
        }

        @Override // com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: d */
        public void mo31479d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.AppApplication$b */
    public class C8199b implements Interceptor {
        public C8199b() {
        }

        @Override // okhttp3.Interceptor
        @NonNull
        public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
            Response responseProceed = chain.proceed(chain.request());
            C6335d.m22919d().mo22905d("fxa", "response:" + responseProceed.code());
            return responseProceed;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.AppApplication$c */
    public class C8200c extends AbstractC32521e {
        public C8200c() {
        }

        @Override // de.AbstractC32521e
        /* renamed from: a */
        public C33042a mo31480a() {
            HashMap map = new HashMap();
            map.put("User-Agent", C26107m.f100226a);
            map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132394a());
            return new C33042a(map);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.AppApplication$d */
    public class C8201d implements InterfaceC8113n {
        public C8201d() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8113n
        /* renamed from: b */
        public boolean mo30993b() {
            return Build.VERSION.SDK_INT < 31 && C33328b.m135101a(AppApplication.this.getApplicationContext()) && C16960q.m65651a().m65652b(AppApplication.this.getApplicationContext());
        }

        @Override // com.chaoxing.library.app.InterfaceC8113n
        /* renamed from: a */
        public int mo30992a() {
            return 870829687;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.AppApplication$e */
    public class C8202e implements InterfaceC8102c {
        public C8202e() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8102c
        /* renamed from: a */
        public void mo30965a(Application application) {
            MobclickAgent.onKillProcess(application);
            C26112r.m106734P(AppApplication.this.getApplicationContext());
            new C16350j().m106456f(new Void[0]);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.AppApplication$f */
    public class C8203f implements InterfaceC8254e {
        public C8203f() {
        }

        @Override // com.chaoxing.mobile.activity.InterfaceC8254e
        /* renamed from: b */
        public void mo31482b() {
            C16874m.m65358o(AppApplication.this);
            MobManager.m66611l(AppApplication.this, true);
            C23422z.m94016d(AppApplication.this);
        }

        @Override // com.chaoxing.mobile.activity.InterfaceC8254e
        /* renamed from: a */
        public void mo31481a() {
        }

        @Override // com.chaoxing.mobile.activity.InterfaceC8254e
        /* renamed from: c */
        public void mo31483c() {
        }
    }

    static {
        C0112b.m567h(new C22807v());
        C0093c.m397h(new C8208a());
    }

    /* renamed from: l */
    private void m31467l() {
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                C8104e.m30969l().m30979m();
                String processName = Application.getProcessName();
                if (!Objects.equals(processName, C8104e.m30969l().m30979m().getPackageName())) {
                    WebView.setDataDirectorySuffix(processName);
                }
            }
            if (C0112b.m563d()) {
                WebView.setWebContentsDebuggingEnabled(true);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public final void m31468c() {
        try {
            Class<?> cls = Class.forName("dalvik.system.VMRuntime");
            Object objInvoke = cls.getDeclaredMethod("getRuntime", null).invoke(null, null);
            Method method = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class).invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
            method.setAccessible(true);
            method.invoke(objInvoke, new String[]{"L"});
        } catch (Throwable th2) {
            C6335d.m22919d().mo22908e("AppApplication", "crack hidden reflection failed", th2);
        }
    }

    /* renamed from: e */
    public WindowManager.LayoutParams m31470e() {
        return this.f26702c;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f26700a;
    }

    /* renamed from: j */
    public void m31474j() {
        ImageLoader.getInstance().init(new ImageLoaderConfiguration.Builder(this).threadPriority(5).threadPoolSize(5).memoryCacheSize(10485760).tasksProcessingOrder(QueueProcessingType.FIFO).defaultDisplayImageOptions(new DisplayImageOptions.Builder().cacheInMemory(true).cacheOnDisk(false).build()).imageDownloader(new C41777d(this)).build());
    }

    /* renamed from: k */
    public final void m31475k() {
        C28856i.a aVarM114908x = C28820p.m114908x(this, new C3035a.e() { // from class: com.chaoxing.mobile.d
            @Override // bz.C3035a.e
            /* renamed from: a */
            public final OkHttpClient mo4782a() {
                return AppApplication.m31465b(this.f41381a);
            }
        });
        Objects.requireNonNull(aVarM114908x);
        C28856i.m115324k(aVarM114908x.m115341f(new C37454c()).m115344i(new C28845b()).m115336a());
    }

    /* renamed from: b */
    public static /* synthetic */ OkHttpClient m31465b(AppApplication appApplication) {
        appApplication.getClass();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddNetworkInterceptor = builder.connectTimeout(60L, timeUnit).readTimeout(60L, timeUnit).writeTimeout(60L, timeUnit).addNetworkInterceptor(appApplication.new C8199b());
        if (!C0264s.m968a(builderAddNetworkInterceptor)) {
            return builderAddNetworkInterceptor.build();
        }
        return NBSOkHttp3Instrumentation.builderInit(builderAddNetworkInterceptor);
    }

    /* renamed from: i */
    private void m31466i() {
        if (C22002o.m87784a().m87790f(this)) {
            AppCompatDelegate.setDefaultNightMode(2);
        } else {
            AppCompatDelegate.setDefaultNightMode(1);
        }
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context base) {
        NBSAppInstrumentation.attachBaseContextBeginIns(base);
        if (C33960f.m137137m(C37446k.m153820g(base).toString())) {
            base = C37446k.m153814a(base);
        }
        super.attachBaseContext(base);
        NBSAppInstrumentation.attachBaseContextEndIns();
    }

    /* renamed from: d */
    public String m31469d() {
        return PreferenceManager.getDefaultSharedPreferences(this).getString(C40282a.f146751b, null);
    }

    /* renamed from: f */
    public final void m31471f() {
        if (C0112b.m563d()) {
            C3731a.m9680q();
            C3731a.m9681r();
            C3731a.m9682s();
        }
        C3731a.m9677k(this);
    }

    /* renamed from: g */
    public final void m31472g(Context context) {
        AccountManager.m97946E().m98021l(this, new C8198a(context));
    }

    /* renamed from: h */
    public final void m31473h() {
        C35204b.m140030m(this).m140031g(false).m140032h(C37784b.m155438d()).m140035k(new InterfaceC35205c() { // from class: com.chaoxing.mobile.e
            @Override // p695ju.InterfaceC35205c
            /* renamed from: a */
            public final String mo46722a() {
                return AccountManager.m97946E().m97969F().getPuid();
            }
        }).m140033i(false).m140036l();
        C3011a.m4559d().m4568j(this, "AccpIcyNMnW4HlnG", "o!|2b<XG PZ@1JGu", false);
    }

    /* renamed from: m */
    public void m31476m() {
        if (C33960f.m137127c(m31469d())) {
            try {
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
                defaultSharedPreferences.edit().putString(C40282a.f146751b, getPackageManager().getPackageInfo(getPackageName(), 0).versionName).apply();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: n */
    public final void m31477n() {
        C32600h.m132538e(this);
        C26107m.f100226a = C32600h.m132535b();
        WebClient.f100158l = C32600h.m132537d();
        C6335d.m22917b().m22960c("webview_application_study_ua_" + C32600h.m132537d());
        WebClient.f100159m = C32600h.m132537d();
        String string = C37446k.m153820g(this).toString();
        if (C33960f.m137127c(string)) {
            string = C32522f.m132397d();
        }
        C32522f.m132406m(this, new C32519c.b().m132392e(true).m132393f(C26107m.f100226a).m132389b(string).m132391d(new C8200c()).m132390c(new C32517a()).m132388a());
    }

    @Override // android.app.Application
    public void onCreate() {
        NBSAppInstrumentation.applicationCreateBeginIns();
        super.onCreate();
        C40552b.m164961c(this);
        C37784b.m155437c(this);
        m31466i();
        C37703b.m154879c(new C22838w());
        C6335d.m22921f(this).m22930f(false).m22932h("CX-STUDY").m22927c(C37784b.m155438d()).m22926b(false).m22934j();
        C2934b.m4125i().m4140f("CX-STUDY").m4138d(new C35316a()).m4139e(new C35317b()).m4141g();
        C16072i.m62239i(this);
        m31477n();
        C41342b.m167347g().m167349a(new C33066a()).m167350b(false).m167351c();
        C35095f.m139228j().m139247m(new ConnectionPool(5, 30L, TimeUnit.SECONDS)).m139245k(new C32596d()).m139249o(C39489a.m160291g(C40262a.m163450c())).m139252r(new C32598f()).m139251q(new C32597e()).m139250p(new C32817a(false)).m139245k(new C32818b()).m139255u();
        C32886d.m133703d(C32595c.m132529a(), C32599g.m132533a());
        C32883a.m133698e(this, "145421", "1ba37944b662d3bcdf6fb63ec2ae3360");
        C2920c.m4102s(this);
        C40783b.m165657d(this);
        C34989a.m138953a(this);
        C16063h.m62202a(this);
        this.f26700a.markState(Lifecycle.State.RESUMED);
        C8104e.m30970y(this);
        C8104e.m30969l().m30989w(this.f26704e);
        C8104e.m30969l().m30990x(this.f26703d);
        registerActivityLifecycleCallbacks(C37446k.f138186h);
        C40292k.m163652a(this);
        C3029b.m4691j().mo4688g(this);
        m31476m();
        m31467l();
        m31471f();
        m31468c();
        m31474j();
        C16874m.m65346c(this);
        m31473h();
        C3017b.m4592a().m4594c(new C39120a());
        C32300a.m131645c(this, new C39307b());
        C41205a.m166588a();
        C16961r.f60296a = C16961r.m65660c(this, C16961r.f60303h + AccountManager.m97946E().m97969F().getUid(), 0);
        if (!PrivacyPolicyHelper.m31548e(this) && AccountManager.m97946E().m98012c0()) {
            PrivacyPolicyHelper.m31545b(this, this.f26705f);
        } else {
            C23422z.m94016d(this);
        }
        m31475k();
        m31472g(this);
        try {
            if (this.f26701b == null) {
                this.f26701b = new ScreenEventReceiver();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                registerReceiver(this.f26701b, intentFilter);
            }
        } catch (Exception unused) {
        }
        NBSAppInstrumentation.applicationCreateEndIns();
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        try {
            ScreenEventReceiver screenEventReceiver = this.f26701b;
            if (screenEventReceiver != null) {
                unregisterReceiver(screenEventReceiver);
            }
        } catch (Exception unused) {
        }
    }
}
