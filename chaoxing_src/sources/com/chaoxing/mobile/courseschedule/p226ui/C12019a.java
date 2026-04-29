package com.chaoxing.mobile.courseschedule.p226ui;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.courseschedule.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12019a {

    /* renamed from: d */
    public static final String f41328d = "javaJs";

    /* renamed from: a */
    public WebView f41329a;

    /* renamed from: b */
    public Handler f41330b;

    /* renamed from: c */
    public d f41331c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.courseschedule.ui.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$js;
        final /* synthetic */ MutableLiveData val$liveData;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.courseschedule.ui.a$a$a, reason: collision with other inner class name */
        public class C42093a implements ValueCallback<String> {
            public C42093a() {
            }

            @Override // android.webkit.ValueCallback
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String value) {
                a.this.val$liveData.postValue(value);
            }
        }

        public a(final String val$js, final MutableLiveData val$liveData) {
            this.val$js = val$js;
            this.val$liveData = val$liveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C12019a.this.f41329a.evaluateJavascript(this.val$js, new C42093a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.courseschedule.ui.a$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$js;

        public b(final String val$js) {
            this.val$js = val$js;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C12019a.this.f41329a.evaluateJavascript("javascript:" + this.val$js, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.courseschedule.ui.a$c */
    public class c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.courseschedule.ui.a$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$config;
            final /* synthetic */ String val$jsMethod;

            public a(final String val$config, final String val$jsMethod) {
                this.val$config = val$config;
                this.val$jsMethod = val$jsMethod;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C12019a.this.f41331c.mo46331a(this.val$config, this.val$jsMethod);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c() {
        }

        @JavascriptInterface
        public void getLessonData(String config, String jsMethod) {
            if (C12019a.this.f41331c != null) {
                C12019a.this.f41330b.post(new a(config, jsMethod));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.courseschedule.ui.a$d */
    public interface d {
        /* renamed from: a */
        void mo46331a(String config, String jsMethod);
    }

    /* renamed from: d */
    public LiveData<String> m46336d(String js2) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (this.f41329a != null) {
            this.f41330b.post(new a(js2, mutableLiveData));
        }
        return mutableLiveData;
    }

    /* renamed from: e */
    public LiveData<String> m46337e(String jsMethod, Object... params) {
        if (params != null && params.length > 0) {
            jsMethod = String.format(jsMethod, params);
        }
        return m46336d(jsMethod);
    }

    /* renamed from: f */
    public void m46338f(String js2) {
        if (this.f41329a != null) {
            this.f41330b.post(new b(js2));
        }
    }

    /* renamed from: g */
    public void m46339g(String jsMethod, Object... params) {
        if (params != null && params.length > 0) {
            jsMethod = String.format(jsMethod, params);
        }
        m46338f(jsMethod);
    }

    /* renamed from: h */
    public void m46340h(d jsListener) {
        this.f41331c = jsListener;
    }

    @SuppressLint({"JavascriptInterface"})
    public C12019a(WebView webView, Handler handler) {
        this.f41330b = new Handler(Looper.getMainLooper());
        this.f41329a = webView;
        if (handler != null) {
            this.f41330b = handler;
        }
        if (webView != null) {
            webView.addJavascriptInterface(new c(), "javaJs");
        }
    }
}
