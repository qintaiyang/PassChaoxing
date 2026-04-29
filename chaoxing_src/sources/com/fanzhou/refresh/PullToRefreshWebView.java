package com.fanzhou.refresh;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.fanzhou.C25727R;
import com.fanzhou.refresh.PullToRefreshBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PullToRefreshWebView extends PullToRefreshBase<WebView> {

    /* renamed from: O */
    public static final PullToRefreshBase.InterfaceC25858h<WebView> f98952O = new C25868a();

    /* renamed from: L */
    public InterfaceC25871d f98953L;

    /* renamed from: M */
    public final WebChromeClient f98954M;

    /* renamed from: N */
    public WebView f98955N;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshWebView$b */
    public class C25869b extends WebChromeClient {
        public C25869b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            if (newProgress == 100) {
                PullToRefreshWebView.this.mo105658j();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(9)
    /* renamed from: com.fanzhou.refresh.PullToRefreshWebView$c */
    public final class C25870c extends WebView {

        /* renamed from: b */
        public static final int f98957b = 2;

        /* renamed from: c */
        public static final float f98958c = 1.5f;

        public C25870c(Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        /* renamed from: a */
        public final int m105686a() {
            return (int) Math.max(0.0d, Math.floor(((WebView) PullToRefreshWebView.this.f98917j).getContentHeight() * ((WebView) PullToRefreshWebView.this.f98917j).getScale()) - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
        }

        @Override // android.webkit.WebView, android.view.View
        public void computeScroll() {
            super.computeScroll();
            if (PullToRefreshWebView.this.f98953L != null) {
                PullToRefreshWebView.this.f98953L.m105687a(0, 0, 0, 0, 0, 0, 0, 0, true);
            }
        }

        @Override // android.view.View
        public boolean overScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent) {
            boolean zOverScrollBy = super.overScrollBy(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
            if (PullToRefreshWebView.this.f98953L != null) {
                PullToRefreshWebView.this.f98953L.m105687a(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
            }
            C25875d.m105690b(PullToRefreshWebView.this, deltaX, scrollX, deltaY, scrollY, m105686a(), 2, 1.5f, isTouchEvent);
            return zOverScrollBy;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshWebView$d */
    public interface InterfaceC25871d {
        /* renamed from: a */
        void m105687a(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent);
    }

    public PullToRefreshWebView(Context context) {
        super(context);
        C25869b c25869b = new C25869b();
        this.f98954M = c25869b;
        setOnRefreshListener(f98952O);
        ((WebView) this.f98917j).setWebChromeClient(c25869b);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshWebView$a */
    public class C25868a implements PullToRefreshBase.InterfaceC25858h<WebView> {
        @Override // com.fanzhou.refresh.PullToRefreshBase.InterfaceC25858h
        /* renamed from: a */
        public void mo48316a(PullToRefreshBase<WebView> refreshView) {
            ((WebView) refreshView.getRefreshableView()).reload();
        }
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public WebView mo105666r(Context context, AttributeSet attrs, int viewType) {
        C25870c c25870c = new C25870c(context, attrs);
        this.f98955N = c25870c;
        c25870c.setId(C25727R.id.webview);
        return this.f98955N;
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    public WebView getWebView() {
        return this.f98955N;
    }

    public void setOnScrollListener(InterfaceC25871d onScrollListener) {
        this.f98953L = onScrollListener;
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: x */
    public boolean mo105632x() {
        return ((float) ((WebView) this.f98917j).getScrollY()) >= ((float) Math.floor((double) (((float) ((WebView) this.f98917j).getContentHeight()) * ((WebView) this.f98917j).getScale()))) - ((float) ((WebView) this.f98917j).getHeight());
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: y */
    public boolean mo105633y() {
        return ((WebView) this.f98917j).getScrollY() == 0;
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: A */
    public void mo105637A(Bundle saveState) {
        super.mo105637A(saveState);
        ((WebView) this.f98917j).saveState(saveState);
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: z */
    public void mo105671z(Bundle savedInstanceState) {
        super.mo105671z(savedInstanceState);
        ((WebView) this.f98917j).restoreState(savedInstanceState);
    }

    public PullToRefreshWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
        C25869b c25869b = new C25869b();
        this.f98954M = c25869b;
        setOnRefreshListener(f98952O);
        ((WebView) this.f98917j).setWebChromeClient(c25869b);
    }

    public PullToRefreshWebView(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
        C25869b c25869b = new C25869b();
        this.f98954M = c25869b;
        setOnRefreshListener(f98952O);
        ((WebView) this.f98917j).setWebChromeClient(c25869b);
    }

    public PullToRefreshWebView(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.AnimationStyle style) {
        super(context, mode, style);
        C25869b c25869b = new C25869b();
        this.f98954M = c25869b;
        setOnRefreshListener(f98952O);
        ((WebView) this.f98917j).setWebChromeClient(c25869b);
    }
}
