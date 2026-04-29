package p664iw;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.fanzhou.p295ui.AbstractC26089e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iw.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34984t extends AbstractC26089e {

    /* renamed from: a */
    public AbstractC26089e f132392a;

    @Override // com.fanzhou.p295ui.AbstractC26089e
    public void onGoBackOrForward(int step) {
        AbstractC26089e abstractC26089e = this.f132392a;
        if (abstractC26089e != null) {
            abstractC26089e.onGoBackOrForward(step);
        }
    }

    @Override // com.fanzhou.p295ui.AbstractC26089e
    public boolean onOverridUrlLoading(WebView webView, String url) {
        AbstractC26089e abstractC26089e = this.f132392a;
        if (abstractC26089e != null) {
            return abstractC26089e.onOverridUrlLoading(webView, url);
        }
        return false;
    }

    @Override // com.fanzhou.p295ui.AbstractC26089e
    public void onPageFinished(WebView view, String url) {
        AbstractC26089e abstractC26089e = this.f132392a;
        if (abstractC26089e != null) {
            abstractC26089e.onPageFinished(view, url);
        }
    }

    @Override // com.fanzhou.p295ui.AbstractC26089e
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        AbstractC26089e abstractC26089e = this.f132392a;
        if (abstractC26089e != null) {
            abstractC26089e.onPageStarted(view, url, favicon);
        }
    }

    @Override // com.fanzhou.p295ui.AbstractC26089e
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        AbstractC26089e abstractC26089e = this.f132392a;
        if (abstractC26089e != null) {
            abstractC26089e.onReceivedError(view, errorCode, description, failingUrl);
        }
    }

    @Override // com.fanzhou.p295ui.AbstractC26089e
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        AbstractC26089e abstractC26089e = this.f132392a;
        if (abstractC26089e != null) {
            abstractC26089e.onReceivedSslError(view, handler, error);
        }
    }

    @Override // com.fanzhou.p295ui.AbstractC26089e
    public void onReceivedTitle(WebView view, String title) {
        AbstractC26089e abstractC26089e = this.f132392a;
        if (abstractC26089e != null) {
            abstractC26089e.onReceivedTitle(view, title);
        }
    }

    @Override // com.fanzhou.p295ui.AbstractC26089e
    public void onUpdateVisitedHistory(WebView view, String url, boolean isReload) {
        AbstractC26089e abstractC26089e = this.f132392a;
        if (abstractC26089e != null) {
            abstractC26089e.onUpdateVisitedHistory(view, url, isReload);
        }
    }

    public C34984t(AbstractC26089e webClientCallback) {
        this.f132392a = webClientCallback;
    }
}
