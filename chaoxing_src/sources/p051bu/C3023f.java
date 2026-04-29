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
import com.chaoxing.libhtmleditor.manager.InterfaceC7697n;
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
/* renamed from: bu.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3023f {

    /* renamed from: i */
    public static final String f3289i = "PreloadWebView";

    /* renamed from: j */
    public static final CopyOnWriteArraySet<C3023f> f3290j = new CopyOnWriteArraySet<>();

    /* renamed from: k */
    public static Semaphore f3291k = new Semaphore(1);

    /* renamed from: l */
    public static InterfaceC7697n f3292l = new b();

    /* renamed from: a */
    public Activity f3293a;

    /* renamed from: b */
    public WebView f3294b;

    /* renamed from: c */
    public InterfaceC3024g f3295c;

    /* renamed from: d */
    public boolean f3296d;

    /* renamed from: e */
    public InterfaceC3020c f3297e;

    /* renamed from: f */
    public C8000o0 f3298f;

    /* renamed from: g */
    public boolean f3299g;

    /* renamed from: h */
    public boolean f3300h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bu.f$a */
    public class a extends C34979o {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            if (view.getProgress() == 100) {
                C3023f.this.f3293a = null;
                C3023f.this.f3296d = true;
                C3023f.this.f3300h = false;
                C6335d.m22919d().mo22905d(C3023f.f3289i, "----onPageFinished-----");
                if (C3023f.this.f3294b.getContext() != null && (C3023f.this.f3294b.getContext() instanceof MutableContextWrapper)) {
                    MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) C3023f.this.f3294b.getContext();
                    if (!(mutableContextWrapper.getBaseContext() instanceof Activity)) {
                        mutableContextWrapper.setBaseContext(mutableContextWrapper.getApplicationContext());
                    }
                }
                C6335d.m22919d().mo22905d(C3023f.f3289i, " preload: true");
            }
        }

        @Override // p664iw.C34979o, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
            C3023f.f3290j.remove(C3023f.this);
            return super.onRenderProcessGone(view, detail);
        }
    }

    /* renamed from: A */
    public static C3023f m4640A(Activity activity, Class<? extends WebView> clazz, InterfaceC3020c jsInterfaceGetter, InterfaceC3024g templateGetter) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            WebView webViewNewInstance = clazz.getConstructor(Context.class).newInstance(new MutableContextWrapper(activity));
            m4650g(webViewNewInstance, activity);
            return new C3023f(activity, webViewNewInstance, jsInterfaceGetter, templateGetter);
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
    public static C3023f m4651h(Activity activity, Class<? extends WebView> clazz, InterfaceC3020c jsInterfaceGetter, InterfaceC3024g templateGetter) {
        return m4652i(activity, clazz, jsInterfaceGetter, templateGetter, true);
    }

    /* renamed from: F */
    public void m4660F() {
        this.f3296d = false;
        this.f3300h = true;
        WebView webView = this.f3294b;
        if (webView != null) {
            String url = this.f3295c.getUrl();
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadUrl((View) webView, url);
            } else {
                webView.loadUrl(url);
            }
        }
    }

    /* renamed from: l */
    public void m4665l() {
        this.f3293a = null;
        WebView webView = this.f3294b;
        if (webView != null) {
            webView.removeAllViews();
            WebView webView2 = this.f3294b;
            if (C0264s.m968a(webView2)) {
                NBSWebLoadInstrument.setWebViewClient(webView2, null);
            } else {
                webView2.setWebViewClient(null);
            }
            this.f3294b.setWebChromeClient(null);
            ViewGroup viewGroup = (ViewGroup) this.f3294b.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f3294b);
            }
            this.f3294b.destroy();
            this.f3294b = null;
        }
        this.f3300h = false;
        this.f3296d = false;
        f3290j.remove(this);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bu.f$b */
    public class b implements InterfaceC7697n {
        @Override // com.chaoxing.libhtmleditor.manager.InterfaceC7697n
        /* renamed from: a */
        public void mo4676a() {
            C3023f.m4641B();
        }
    }

    @MainThread
    /* renamed from: B */
    public static void m4641B() {
        HashSet<C3023f> hashSet = new HashSet();
        hashSet.addAll(f3290j);
        for (C3023f c3023f : hashSet) {
            if (c3023f.m4667n() == null) {
                c3023f.m4666m(null);
            }
        }
    }

    /* renamed from: C */
    public static void m4642C(Activity rActivity, Class<? extends WebView> webViewClazz, InterfaceC3020c jsInterfaceCreator, InterfaceC3024g templateGetter) {
        if (rActivity == null || rActivity.isFinishing()) {
            return;
        }
        m4654k(rActivity, (ViewGroup) rActivity.getWindow().getDecorView(), webViewClazz, jsInterfaceCreator, templateGetter);
    }

    /* renamed from: i */
    public static C3023f m4652i(Activity activity, Class<? extends WebView> webViewClazz, InterfaceC3020c jsInterfaceGetter, InterfaceC3024g templateGetter, boolean cache) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        C3023f c3023fM4640A;
        if (cache) {
            c3023fM4640A = m4655q();
            if (c3023fM4640A != null) {
                c3023fM4640A.m4661G(activity);
                WebView webViewM4671t = c3023fM4640A.m4671t();
                m4650g(webViewM4671t, activity);
                ((MutableContextWrapper) webViewM4671t.getContext()).setBaseContext(activity);
            } else {
                c3023fM4640A = m4640A(activity, webViewClazz, jsInterfaceGetter, templateGetter);
                if (c3023fM4640A != null) {
                    c3023fM4640A.m4662H(true);
                    f3290j.add(c3023fM4640A);
                    c3023fM4640A.m4675y();
                }
            }
            m4658z();
        } else {
            c3023fM4640A = m4640A(activity, webViewClazz, jsInterfaceGetter, templateGetter);
            if (c3023fM4640A != null) {
                c3023fM4640A.m4675y();
            }
        }
        if (cache && m4655q() == null) {
            m4642C(activity, webViewClazz, jsInterfaceGetter, templateGetter);
        }
        return c3023fM4640A;
    }

    /* renamed from: j */
    public static void m4653j() {
        Activity activityM30980n;
        if (!f3291k.tryAcquire() || (activityM30980n = C8104e.m30969l().m30980n()) == null || activityM30980n.isFinishing()) {
            return;
        }
        m4654k(activityM30980n, (ViewGroup) activityM30980n.getWindow().getDecorView(), NoteDetailWebView.class, C3021d.m4600a("javaJs"), C3025h.m4678b(activityM30980n));
    }

    /* renamed from: q */
    public static C3023f m4655q() {
        Iterator<C3023f> it = f3290j.iterator();
        if (it == null) {
            return null;
        }
        while (it.hasNext()) {
            C3023f next = it.next();
            if (next != null && (next.m4667n() == null || next.m4667n().isFinishing())) {
                WebView webViewM4671t = next.m4671t();
                if (webViewM4671t == null || !(webViewM4671t instanceof NewNoteDetailWebView)) {
                    if (webViewM4671t == null || !(webViewM4671t instanceof NoteDetailWebView) || !((NoteDetailWebView) webViewM4671t).m74390g()) {
                        return next;
                    }
                    f3290j.remove(next);
                } else {
                    if (!((NewNoteDetailWebView) webViewM4671t).m74223h()) {
                        return next;
                    }
                    f3290j.remove(next);
                }
            }
        }
        return null;
    }

    /* renamed from: r */
    public static int m4656r() {
        Iterator<C3023f> it = f3290j.iterator();
        if (it != null) {
            while (it.hasNext()) {
                C3023f next = it.next();
                if (next != null && (next.m4667n() == null || next.m4667n().isFinishing())) {
                    WebView webViewM4671t = next.m4671t();
                    if (webViewM4671t == null || !(webViewM4671t instanceof NewNoteDetailWebView)) {
                        if (webViewM4671t != null && (webViewM4671t instanceof NoteDetailWebView) && ((NoteDetailWebView) webViewM4671t).m74390g()) {
                            f3290j.remove(next);
                        }
                    } else if (((NewNoteDetailWebView) webViewM4671t).m74223h()) {
                        f3290j.remove(next);
                    }
                }
            }
        }
        return f3290j.size();
    }

    /* renamed from: u */
    public static int m4657u() {
        return f3290j.size();
    }

    /* renamed from: E */
    public final void m4659E() {
        WebView webView = this.f3294b;
        if (webView != null) {
            a aVar = new a();
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.setWebViewClient(webView, aVar);
            } else {
                webView.setWebViewClient(aVar);
            }
            m4660F();
        }
    }

    /* renamed from: G */
    public void m4661G(Activity activity) {
        this.f3293a = activity;
    }

    /* renamed from: H */
    public void m4662H(boolean cache) {
        this.f3299g = cache;
    }

    /* renamed from: I */
    public void m4663I(boolean loading) {
        this.f3300h = loading;
    }

    /* renamed from: J */
    public void m4664J(boolean preloaded) {
        this.f3296d = preloaded;
    }

    /* renamed from: m */
    public void m4666m(Activity activity) {
        Activity activity2 = this.f3293a;
        if (activity2 == null || activity == null || activity2 == activity) {
            WebView webView = this.f3294b;
            if (webView != null) {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.f3294b);
                }
                if (this.f3294b.getContext() != null && (this.f3294b.getContext() instanceof MutableContextWrapper)) {
                    MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) this.f3294b.getContext();
                    mutableContextWrapper.setBaseContext(mutableContextWrapper.getApplicationContext());
                }
            }
            this.f3298f.mo30389b();
            this.f3296d = false;
            this.f3300h = false;
            Class<?> cls = this.f3294b.getClass();
            m4665l();
            if (m4672v()) {
                m4643D(cls, m4669p(), m4670s());
            }
        }
    }

    /* renamed from: n */
    public Activity m4667n() {
        return this.f3293a;
    }

    /* renamed from: o */
    public C8000o0 m4668o() {
        return this.f3298f;
    }

    /* renamed from: p */
    public InterfaceC3020c m4669p() {
        return this.f3297e;
    }

    /* renamed from: s */
    public InterfaceC3024g m4670s() {
        return this.f3295c;
    }

    /* renamed from: t */
    public WebView m4671t() {
        return this.f3294b;
    }

    /* renamed from: v */
    public boolean m4672v() {
        return this.f3299g;
    }

    /* renamed from: w */
    public boolean m4673w() {
        return this.f3300h;
    }

    /* renamed from: x */
    public boolean m4674x() {
        return this.f3296d;
    }

    /* renamed from: y */
    public void m4675y() {
        if (this.f3296d) {
            return;
        }
        this.f3300h = true;
        WebView webView = this.f3294b;
        if (webView != null) {
            String url = this.f3295c.getUrl();
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadUrl((View) webView, url);
            } else {
                webView.loadUrl(url);
            }
        }
    }

    @SuppressLint({"JavascriptInterface"})
    public C3023f(Activity activity, WebView webView, InterfaceC3020c jsInterfaceCreator, InterfaceC3024g templateGetter) {
        this.f3293a = activity;
        this.f3294b = webView;
        this.f3295c = templateGetter;
        this.f3297e = jsInterfaceCreator;
        C8000o0 c8000o0Mo4599a = jsInterfaceCreator.mo4599a(activity);
        this.f3298f = c8000o0Mo4599a;
        webView.addJavascriptInterface(c8000o0Mo4599a, c8000o0Mo4599a.m30391a());
        C7690g.m29186T(activity).m29247o0(f3292l);
    }

    /* renamed from: D */
    public static void m4643D(Class<? extends WebView> webViewClazz, InterfaceC3020c jsInterfaceCreator, InterfaceC3024g templateGetter) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null && !activityM30980n.isFinishing()) {
            m4654k(activityM30980n, (ViewGroup) activityM30980n.getWindow().getDecorView(), webViewClazz, jsInterfaceCreator, templateGetter);
        }
    }

    /* renamed from: g */
    public static void m4650g(WebView webView, Activity activity) {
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
    public static void m4654k(Activity activity, ViewGroup layout, Class<? extends WebView> webViewClazz, InterfaceC3020c jsInterfaecGetter, InterfaceC3024g templateGetter) {
        C3023f c3023fM4640A;
        if (m4655q() != null || (c3023fM4640A = m4640A(activity, webViewClazz, jsInterfaecGetter, templateGetter)) == null) {
            return;
        }
        c3023fM4640A.m4662H(true);
        f3290j.add(c3023fM4640A);
        WebSettings settings = c3023fM4640A.m4671t().getSettings();
        c3023fM4640A.m4661G(null);
        m4658z();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowFileAccess(true);
        settings.setBlockNetworkImage(false);
        settings.setDomStorageEnabled(true);
        settings.setMixedContentMode(0);
        layout.addView(c3023fM4640A.m4671t(), 0, new ViewGroup.LayoutParams(-1, 0));
        c3023fM4640A.m4659E();
    }

    /* renamed from: z */
    public static void m4658z() {
        C6335d.m22919d().mo22905d(f3289i, " preload WebView Count: " + m4657u());
    }
}
