package com.chaoxing.aivoiceui.p209ui.web.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import androidx.annotation.RequiresApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ScrollWebView extends NestedScrollWebView {

    /* renamed from: g */
    public InterfaceC6154b f18911g;

    /* renamed from: h */
    public InterfaceC6153a f18912h;

    /* renamed from: i */
    public boolean f18913i;

    /* renamed from: j */
    public boolean f18914j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.web.webview.ScrollWebView$a */
    public interface InterfaceC6153a {
        void onScroll(float f11, float f12);

        void onScrollCancel();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.web.webview.ScrollWebView$b */
    public interface InterfaceC6154b {
        /* renamed from: a */
        void m22177a(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11);
    }

    public ScrollWebView(Context context) {
        super(context);
        this.f18913i = false;
        this.f18914j = false;
        m22176b();
    }

    @Override // android.view.View
    public boolean overScrollBy(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
        InterfaceC6154b interfaceC6154b = this.f18911g;
        if (interfaceC6154b != null) {
            interfaceC6154b.m22177a(i11, i12, i13, i14, i15, i16, i17, i18, z11);
        }
        if (this.f18912h != null && this.f18914j && getScrollY() > 0) {
            this.f18912h.onScroll(i11, i12);
        }
        return super.overScrollBy(i11, i12, i13, i14, i15, i16, i17, i18, z11);
    }

    public void setOnScrollListener(InterfaceC6154b interfaceC6154b) {
        this.f18911g = interfaceC6154b;
    }

    public void setOnScrollListener2(InterfaceC6153a interfaceC6153a) {
        this.f18912h = interfaceC6153a;
    }

    @Override // android.view.View
    public float getScaleY() {
        return super.getScaleY();
    }

    @Override // android.webkit.WebView, android.view.View
    public void onOverScrolled(int i11, int i12, boolean z11, boolean z12) {
        super.onOverScrolled(i11, i12, z11, z12);
        this.f18913i = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    @Override // com.chaoxing.aivoiceui.p209ui.web.webview.NestedScrollWebView, android.webkit.WebView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 1) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                        }
                        getParent().getParent().requestDisallowInterceptTouchEvent(false);
                    } else {
                        getParent().getParent().requestDisallowInterceptTouchEvent(true ^ this.f18913i);
                    }
                } else {
                    this.f18914j = false;
                    InterfaceC6153a interfaceC6153a = this.f18912h;
                    if (interfaceC6153a != null) {
                        interfaceC6153a.onScrollCancel();
                    }
                    getParent().getParent().requestDisallowInterceptTouchEvent(false);
                }
            } else {
                this.f18914j = true;
                this.f18913i = false;
                getParent().getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else {
            getParent().getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i11) {
        return super.startActionMode(callback, i11);
    }

    public ScrollWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18913i = false;
        this.f18914j = false;
        m22176b();
    }

    public ScrollWebView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18913i = false;
        this.f18914j = false;
        m22176b();
    }

    @RequiresApi(api = 21)
    public ScrollWebView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f18913i = false;
        this.f18914j = false;
        m22176b();
    }

    /* renamed from: b */
    private void m22176b() {
    }

    public ScrollWebView(Context context, AttributeSet attributeSet, int i11, boolean z11) {
        super(context, attributeSet, i11, z11);
        this.f18913i = false;
        this.f18914j = false;
        m22176b();
    }
}
