package p664iw;

import android.view.View;
import android.webkit.WebView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iw.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC34985u {

    /* renamed from: a */
    public a f132393a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iw.u$a */
    public interface a {
        void onScrollToolbar(float deltaY);

        void onWebViewScroll(WebView webView);
    }

    /* renamed from: a */
    public abstract View mo138929a();

    /* renamed from: b */
    public abstract WebView mo138930b();

    /* renamed from: c */
    public abstract float mo138931c();

    /* renamed from: d */
    public abstract float mo138932d();

    /* renamed from: e */
    public abstract void mo138933e();

    /* renamed from: f */
    public abstract void mo138934f();

    /* renamed from: g */
    public abstract boolean mo138935g();

    /* renamed from: h */
    public abstract void mo138936h(boolean enable);

    /* renamed from: j */
    public abstract void mo138937j(String msg, boolean clickable);

    /* renamed from: k */
    public abstract void mo138938k(String msg);

    /* renamed from: i */
    public void m138941i(a webContentCallback) {
        this.f132393a = webContentCallback;
    }
}
