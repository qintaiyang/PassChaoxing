package p259k7;

import android.content.Context;
import androidx.activity.C0069s;
import com.chaoxing.aivoiceui.p176ui.cache.CacheWebView;
import com.chaoxing.aivoiceui.p176ui.cache.FifoHashMap;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: k7.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6107c {

    /* renamed from: c */
    public static volatile C6107c f18875c;

    /* renamed from: a */
    public final int f18876a = 4;

    /* renamed from: b */
    public final FifoHashMap<String, CacheWebView> f18877b = new FifoHashMap<>(4);

    /* renamed from: d */
    public static C6107c m20485d() {
        if (f18875c == null) {
            synchronized (C6107c.class) {
                try {
                    if (f18875c == null) {
                        f18875c = new C6107c();
                    }
                } finally {
                }
            }
        }
        return f18875c;
    }

    /* renamed from: a */
    public void m20486a(String str, CacheWebView cacheWebView) {
        this.f18877b.put(str, cacheWebView);
    }

    /* renamed from: b */
    public void m20487b() {
        for (CacheWebView cacheWebView : this.f18877b.values()) {
            if (cacheWebView != null) {
                cacheWebView.m17350i();
            }
        }
        this.f18877b.clear();
    }

    /* renamed from: c */
    public final CacheWebView m20488c(Context context) {
        return new CacheWebView(context);
    }

    /* renamed from: e */
    public CacheWebView m20489e(String str, String str2, Context context) {
        CacheWebView cacheWebViewM20488c = this.f18877b.get(str);
        if (cacheWebViewM20488c == null) {
            cacheWebViewM20488c = m20488c(context);
            if (C0069s.m32a(cacheWebViewM20488c)) {
                NBSWebLoadInstrument.loadUrl(cacheWebViewM20488c, "about:blank");
            } else {
                cacheWebViewM20488c.loadUrl("about:blank");
            }
            if (!C0069s.m32a(cacheWebViewM20488c)) {
                cacheWebViewM20488c.loadUrl(str2);
                return cacheWebViewM20488c;
            }
            NBSWebLoadInstrument.loadUrl(cacheWebViewM20488c, str2);
        }
        return cacheWebViewM20488c;
    }

    /* renamed from: f */
    public void m20490f(String str) {
        this.f18877b.remove(str);
    }
}
