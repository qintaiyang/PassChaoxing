package p051bu;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.activity.C0264s;
import androidx.annotation.MainThread;
import androidx.webkit.WebSettingsCompat;
import bi.C2982g;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.manager.C7690g;
import com.chaoxing.libhtmleditor.manager.InterfaceC7696m;
import com.chaoxing.libhtmleditor.p215ui.C8000o0;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.note.widget.NewNoteDetailWebView;
import com.chaoxing.mobile.note.widget.NoteDetailWebView;
import com.chaoxing.mobile.settings.C22002o;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Semaphore;
import p664iw.C34979o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: bu.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3022e {

    /* renamed from: j */
    public static final String f3275j = "NewPreloadWebView";

    /* renamed from: k */
    public static final CopyOnWriteArraySet<C3022e> f3276k = new CopyOnWriteArraySet<>();

    /* renamed from: l */
    public static Semaphore f3277l = new Semaphore(1);

    /* renamed from: m */
    public static InterfaceC7696m f3278m = new b();

    /* renamed from: a */
    public Activity f3279a;

    /* renamed from: b */
    public WebView f3280b;

    /* renamed from: c */
    public InterfaceC3024g f3281c;

    /* renamed from: d */
    public boolean f3282d;

    /* renamed from: e */
    public InterfaceC3020c f3283e;

    /* renamed from: f */
    public C8000o0 f3284f;

    /* renamed from: g */
    public boolean f3285g;

    /* renamed from: h */
    public boolean f3286h;

    /* renamed from: i */
    public boolean f3287i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bu.e$a */
    public class a extends C34979o {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            if (view.getProgress() == 100) {
                C3022e.this.f3279a = null;
                C3022e.this.f3282d = true;
                C3022e.this.f3286h = false;
                C6335d.m22919d().mo22905d(C3022e.f3275j, "----onPageFinished-----");
                C3022e.f3276k.add(C3022e.this);
                if (C3022e.this.f3280b.getContext() != null && (C3022e.this.f3280b.getContext() instanceof MutableContextWrapper)) {
                    MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) C3022e.this.f3280b.getContext();
                    if (!(mutableContextWrapper.getBaseContext() instanceof Activity)) {
                        mutableContextWrapper.setBaseContext(mutableContextWrapper.getApplicationContext());
                    }
                }
                C6335d.m22919d().mo22905d(C3022e.f3275j, " preload: true");
            }
        }

        @Override // p664iw.C34979o, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
            C3022e.f3276k.remove(C3022e.this);
            C6335d.m22919d().mo22905d(C3022e.f3275j, "----onRenderProcessGone-----");
            return super.onRenderProcessGone(view, detail);
        }
    }

    /* renamed from: A */
    public static C3022e m4602A(Activity activity, Class<? extends WebView> clazz, InterfaceC3020c jsInterfaceGetter, InterfaceC3024g templateGetter) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            WebView webViewNewInstance = clazz.getConstructor(Context.class).newInstance(new MutableContextWrapper(activity));
            m4612g(webViewNewInstance, activity);
            return new C3022e(activity, webViewNewInstance, jsInterfaceGetter, templateGetter);
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
            return null;
        } catch (InstantiationException e12) {
            e12.printStackTrace();
            return null;
        } catch (NoSuchMethodException e13) {
            e13.printStackTrace();
            return null;
        } catch (InvocationTargetException e14) {
            e14.printStackTrace();
            return null;
        }
    }

    /* renamed from: h */
    public static C3022e m4613h(Activity activity, Class<? extends WebView> clazz, InterfaceC3020c jsInterfaceGetter, InterfaceC3024g templateGetter) {
        return m4614i(activity, clazz, jsInterfaceGetter, templateGetter, true);
    }

    /* renamed from: l */
    public void m4627l() {
        this.f3279a = null;
        WebView webView = this.f3280b;
        if (webView != null) {
            webView.removeAllViews();
            WebView webView2 = this.f3280b;
            if (C0264s.m968a(webView2)) {
                NBSWebLoadInstrument.setWebViewClient(webView2, null);
            } else {
                webView2.setWebViewClient(null);
            }
            this.f3280b.setWebChromeClient(null);
            ViewGroup viewGroup = (ViewGroup) this.f3280b.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f3280b);
            }
            this.f3280b.destroy();
            this.f3280b = null;
        }
        this.f3286h = false;
        this.f3282d = false;
        f3276k.remove(this);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bu.e$b */
    public class b implements InterfaceC7696m {
        @Override // com.chaoxing.libhtmleditor.manager.InterfaceC7696m
        /* renamed from: a */
        public void mo4639a() {
            C3022e.m4603B();
        }
    }

    @MainThread
    /* renamed from: B */
    public static void m4603B() {
        HashSet<C3022e> hashSet = new HashSet();
        hashSet.addAll(f3276k);
        for (C3022e c3022e : hashSet) {
            if (c3022e.m4629n() == null) {
                c3022e.m4628m(null);
            }
        }
    }

    /* renamed from: i */
    public static C3022e m4614i(Activity activity, Class<? extends WebView> webViewClazz, InterfaceC3020c jsInterfaceGetter, InterfaceC3024g templateGetter, boolean cache) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        C3022e c3022eM4602A;
        if (cache) {
            c3022eM4602A = m4617q();
            if (c3022eM4602A != null) {
                C6335d.m22919d().mo22905d(f3275j, " createWebView: 00000000000---preloadWebView==" + c3022eM4602A.m4633s().toString());
                c3022eM4602A.m4622G(activity);
                WebView webViewM4633s = c3022eM4602A.m4633s();
                m4612g(webViewM4633s, activity);
                ((MutableContextWrapper) webViewM4633s.getContext()).setBaseContext(activity);
            } else {
                c3022eM4602A = m4602A(activity, webViewClazz, jsInterfaceGetter, templateGetter);
                C6335d.m22919d().mo22905d(f3275j, " createWebView: 11111111111");
                if (c3022eM4602A != null) {
                    c3022eM4602A.m4623H(true);
                    f3276k.add(c3022eM4602A);
                    c3022eM4602A.m4638y();
                }
            }
            m4619z();
        } else {
            c3022eM4602A = m4602A(activity, webViewClazz, jsInterfaceGetter, templateGetter);
            C6335d.m22919d().mo22905d(f3275j, " createWebView: 222222222222222222222");
            if (c3022eM4602A != null) {
                c3022eM4602A.m4638y();
            }
        }
        if (cache && m4617q() == null) {
            m4604C(activity, webViewClazz, jsInterfaceGetter, templateGetter);
        }
        return c3022eM4602A;
    }

    /* renamed from: j */
    public static void m4615j() {
        Activity activityM30980n;
        if (!f3277l.tryAcquire() || (activityM30980n = C8104e.m30969l().m30980n()) == null || activityM30980n.isFinishing()) {
            return;
        }
        m4616k(activityM30980n, (ViewGroup) activityM30980n.getWindow().getDecorView(), NewNoteDetailWebView.class, C3021d.m4601b("javaJs"), C3025h.m4677a(activityM30980n));
    }

    /* renamed from: q */
    public static C3022e m4617q() {
        Iterator<C3022e> it = f3276k.iterator();
        if (it == null) {
            return null;
        }
        while (it.hasNext()) {
            C3022e next = it.next();
            if (next != null && (next.m4629n() == null || next.m4629n().isFinishing())) {
                if (next.f3287i) {
                    f3276k.remove(next);
                } else {
                    WebView webViewM4633s = next.m4633s();
                    if (webViewM4633s == null || !(webViewM4633s instanceof NewNoteDetailWebView)) {
                        if (webViewM4633s == null || !(webViewM4633s instanceof NoteDetailWebView) || !((NoteDetailWebView) webViewM4633s).m74390g()) {
                            return next;
                        }
                        f3276k.remove(next);
                    } else {
                        if (!((NewNoteDetailWebView) webViewM4633s).m74223h()) {
                            return next;
                        }
                        f3276k.remove(next);
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: t */
    public static int m4618t() {
        return f3276k.size();
    }

    /* renamed from: G */
    public void m4622G(Activity activity) {
        this.f3279a = activity;
    }

    /* renamed from: H */
    public void m4623H(boolean cache) {
        this.f3285g = cache;
    }

    /* renamed from: I */
    public void m4624I(boolean initYEditor) {
        this.f3287i = initYEditor;
    }

    /* renamed from: J */
    public void m4625J(boolean loading) {
        this.f3286h = loading;
    }

    /* renamed from: K */
    public void m4626K(boolean preloaded) {
        this.f3282d = preloaded;
    }

    /* renamed from: n */
    public Activity m4629n() {
        return this.f3279a;
    }

    /* renamed from: o */
    public C8000o0 m4630o() {
        return this.f3284f;
    }

    /* renamed from: p */
    public InterfaceC3020c m4631p() {
        return this.f3283e;
    }

    /* renamed from: r */
    public InterfaceC3024g m4632r() {
        return this.f3281c;
    }

    /* renamed from: s */
    public WebView m4633s() {
        return this.f3280b;
    }

    /* renamed from: u */
    public boolean m4634u() {
        return this.f3285g;
    }

    /* renamed from: v */
    public boolean m4635v() {
        return this.f3287i;
    }

    /* renamed from: w */
    public boolean m4636w() {
        return this.f3286h;
    }

    /* renamed from: x */
    public boolean m4637x() {
        return this.f3282d;
    }

    /* renamed from: y */
    public void m4638y() {
        if (this.f3282d) {
            return;
        }
        C6335d.m22919d().mo22909i("console", "-------loadTemplate--------");
        this.f3286h = true;
        WebView webView = this.f3280b;
        if (webView != null) {
            String url = this.f3281c.getUrl();
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadUrl((View) webView, url);
            } else {
                webView.loadUrl(url);
            }
        }
    }

    @SuppressLint({"JavascriptInterface"})
    public C3022e(Activity activity, WebView webView, InterfaceC3020c jsInterfaceCreator, InterfaceC3024g templateGetter) {
        this.f3279a = activity;
        this.f3280b = webView;
        this.f3281c = templateGetter;
        this.f3283e = jsInterfaceCreator;
        C8000o0 c8000o0Mo4599a = jsInterfaceCreator.mo4599a(activity);
        this.f3284f = c8000o0Mo4599a;
        webView.addJavascriptInterface(c8000o0Mo4599a, c8000o0Mo4599a.m30391a());
        C7690g.m29186T(activity).m29246n0(f3278m);
    }

    /* renamed from: C */
    public static void m4604C(Activity rActivity, Class<? extends WebView> webViewClazz, InterfaceC3020c jsInterfaceCreator, InterfaceC3024g templateGetter) {
        C6335d.m22919d().mo22909i("console", "-------preCreate--------333333");
        if (rActivity != null && !rActivity.isFinishing()) {
            m4616k(rActivity, (ViewGroup) rActivity.getWindow().getDecorView(), webViewClazz, jsInterfaceCreator, templateGetter);
        }
    }

    /* renamed from: D */
    public static void m4605D(Class<? extends WebView> webViewClazz, InterfaceC3020c jsInterfaceCreator, InterfaceC3024g templateGetter) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        C6335d.m22919d().mo22909i("console", "-------preCreate--------111111");
        if (activityM30980n != null && !activityM30980n.isFinishing()) {
            C6335d.m22919d().mo22909i("console", "-------preCreate--------222222");
            m4616k(activityM30980n, (ViewGroup) activityM30980n.getWindow().getDecorView(), webViewClazz, jsInterfaceCreator, templateGetter);
        }
    }

    /* renamed from: g */
    public static void m4612g(WebView webView, Activity activity) {
        if (!C26119y.m106919e0(activity) && C2982g.m4431a("FORCE_DARK")) {
            try {
                webView.setBackgroundColor(0);
                if (C22002o.m87784a().m87790f(activity)) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        WebSettingsCompat.setAlgorithmicDarkeningAllowed(webView.getSettings(), true);
                        return;
                    } else {
                        WebSettingsCompat.setForceDark(webView.getSettings(), 2);
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    WebSettingsCompat.setAlgorithmicDarkeningAllowed(webView.getSettings(), false);
                } else {
                    WebSettingsCompat.setForceDark(webView.getSettings(), 0);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: k */
    public static void m4616k(Activity activity, ViewGroup layout, Class<? extends WebView> webViewClazz, InterfaceC3020c jsInterfaecGetter, InterfaceC3024g templateGetter) {
        C3022e c3022eM4602A;
        if (m4617q() != null || (c3022eM4602A = m4602A(activity, webViewClazz, jsInterfaecGetter, templateGetter)) == null) {
            return;
        }
        c3022eM4602A.m4623H(true);
        WebSettings settings = c3022eM4602A.m4633s().getSettings();
        c3022eM4602A.m4622G(null);
        m4619z();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowFileAccess(true);
        settings.setBlockNetworkImage(false);
        settings.setDomStorageEnabled(true);
        settings.setMixedContentMode(0);
        layout.addView(c3022eM4602A.m4633s(), 0, new ViewGroup.LayoutParams(-1, 0));
        c3022eM4602A.m4620E();
    }

    /* renamed from: z */
    public static void m4619z() {
        C6335d.m22919d().mo22905d(f3275j, " preload WebView Count: " + m4618t());
    }

    /* renamed from: E */
    public final void m4620E() {
        C6335d.m22919d().mo22909i("console", "-------reload--------");
        WebView webView = this.f3280b;
        if (webView != null) {
            a aVar = new a();
            if (!C0264s.m968a(webView)) {
                webView.setWebViewClient(aVar);
            } else {
                NBSWebLoadInstrument.setWebViewClient(webView, aVar);
            }
            m4621F();
        }
    }

    /* renamed from: F */
    public void m4621F() {
        C6335d.m22919d().mo22909i("console", "-------reloadTemplate--------");
        this.f3282d = false;
        this.f3286h = true;
        WebView webView = this.f3280b;
        if (webView != null) {
            String url = this.f3281c.getUrl();
            if (!C0264s.m968a(webView)) {
                webView.loadUrl(url);
            } else {
                NBSWebLoadInstrument.loadUrl((View) webView, url);
            }
        }
    }

    /* renamed from: m */
    public void m4628m(Activity activity) {
        C6335d.m22919d().mo22909i("console", "-------detach--------1111");
        Activity activity2 = this.f3279a;
        if (activity2 != null && activity != null && activity2 != activity) {
            C6335d.m22919d().mo22909i("console", "-------detach--------222222");
            return;
        }
        C6335d.m22919d().mo22909i("console", "-------detach--------333333");
        WebView webView = this.f3280b;
        if (webView != null) {
            ViewGroup viewGroup = (ViewGroup) webView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f3280b);
            }
            if (this.f3280b.getContext() != null && (this.f3280b.getContext() instanceof MutableContextWrapper)) {
                MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) this.f3280b.getContext();
                mutableContextWrapper.setBaseContext(mutableContextWrapper.getApplicationContext());
            }
        }
        this.f3284f.mo30389b();
        this.f3282d = false;
        this.f3286h = false;
        Class<?> cls = this.f3280b.getClass();
        m4627l();
        if (m4634u()) {
            C6335d.m22919d().mo22909i("console", "-------detach--------");
            m4605D(cls, m4631p(), m4632r());
        }
    }
}
