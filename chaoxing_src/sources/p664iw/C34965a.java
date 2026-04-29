package p664iw;

import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import com.fanzhou.p295ui.AbstractC26089e;
import com.fanzhou.p295ui.InterfaceC26090f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34965a extends WebChromeClient {

    /* renamed from: a */
    public String f132324a;

    /* renamed from: b */
    public String f132325b;

    /* renamed from: c */
    public String f132326c;

    /* renamed from: d */
    public ValueCallback<Uri> f132327d;

    /* renamed from: e */
    public AbstractC26089e f132328e;

    /* renamed from: f */
    public AbstractC34985u f132329f;

    /* renamed from: g */
    public InterfaceC26090f f132330g;

    /* renamed from: a */
    public String m138867a() {
        return this.f132326c;
    }

    /* renamed from: b */
    public ValueCallback<Uri> m138868b() {
        return this.f132327d;
    }

    /* renamed from: c */
    public void m138869c(String title) {
        this.f132324a = title;
    }

    /* renamed from: d */
    public void m138870d(String uploadType) {
        this.f132325b = uploadType;
    }

    /* renamed from: e */
    public void m138871e(ValueCallback<Uri> callback) {
        this.f132327d = callback;
    }

    /* renamed from: f */
    public void m138872f(AbstractC26089e webClientCallback) {
        this.f132328e = webClientCallback;
    }

    /* renamed from: g */
    public void m138873g(InterfaceC26090f webClientCustomCallback) {
        this.f132330g = webClientCustomCallback;
    }

    /* renamed from: h */
    public void m138874h(AbstractC34985u webContentController) {
        this.f132329f = webContentController;
    }
}
