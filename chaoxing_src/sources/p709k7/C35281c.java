package p709k7;

import android.content.Context;
import androidx.activity.C0264s;
import com.chaoxing.aivoiceui.p209ui.cache.CacheWebView;
import com.chaoxing.aivoiceui.p209ui.cache.FifoHashMap;
import com.chaoxing.webkit.WebLink;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: k7.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35281c {

    /* renamed from: c */
    public static volatile C35281c f133259c;

    /* renamed from: a */
    public final int f133260a = 4;

    /* renamed from: b */
    public final FifoHashMap<String, CacheWebView> f133261b = new FifoHashMap<>(4);

    /* renamed from: d */
    public static C35281c m140425d() {
        if (f133259c == null) {
            synchronized (C35281c.class) {
                try {
                    if (f133259c == null) {
                        f133259c = new C35281c();
                    }
                } finally {
                }
            }
        }
        return f133259c;
    }

    /* renamed from: a */
    public void m140426a(String str, CacheWebView cacheWebView) {
        this.f133261b.put(str, cacheWebView);
    }

    /* renamed from: b */
    public void m140427b() {
        for (CacheWebView cacheWebView : this.f133261b.values()) {
            if (cacheWebView != null) {
                cacheWebView.m20609i();
            }
        }
        this.f133261b.clear();
    }

    /* renamed from: c */
    public final CacheWebView m140428c(Context context) {
        return new CacheWebView(context);
    }

    /* renamed from: e */
    public CacheWebView m140429e(String str, String str2, Context context) {
        CacheWebView cacheWebViewM140428c = this.f133261b.get(str);
        if (cacheWebViewM140428c == null) {
            cacheWebViewM140428c = m140428c(context);
            if (C0264s.m968a(cacheWebViewM140428c)) {
                NBSWebLoadInstrument.loadUrl(cacheWebViewM140428c, WebLink.URL_ABOUT_BLANK);
            } else {
                cacheWebViewM140428c.loadUrl(WebLink.URL_ABOUT_BLANK);
            }
            if (!C0264s.m968a(cacheWebViewM140428c)) {
                cacheWebViewM140428c.loadUrl(str2);
                return cacheWebViewM140428c;
            }
            NBSWebLoadInstrument.loadUrl(cacheWebViewM140428c, str2);
        }
        return cacheWebViewM140428c;
    }

    /* renamed from: f */
    public void m140430f(String str) {
        this.f133261b.remove(str);
    }
}
