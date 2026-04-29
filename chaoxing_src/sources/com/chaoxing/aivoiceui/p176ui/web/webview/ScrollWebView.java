package com.chaoxing.aivoiceui.p176ui.web.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import androidx.annotation.RequiresApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ScrollWebView extends NestedScrollWebView {

    /* renamed from: g */
    public InterfaceC5628b f17184g;

    /* renamed from: h */
    public InterfaceC5627a f17185h;

    /* renamed from: i */
    public boolean f17186i;

    /* renamed from: j */
    public boolean f17187j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.web.webview.ScrollWebView$a */
    public interface InterfaceC5627a {
        void onScroll(float f10, float f11);

        void onScrollCancel();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.web.webview.ScrollWebView$b */
    public interface InterfaceC5628b {
        /* renamed from: a */
        void m18938a(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z9);
    }

    public ScrollWebView(Context context) {
        super(context);
        this.f17186i = false;
        this.f17187j = false;
        m18937b();
    }

    @Override // android.view.View
    public boolean overScrollBy(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z9) {
        InterfaceC5628b interfaceC5628b = this.f17184g;
        if (interfaceC5628b != null) {
            interfaceC5628b.m18938a(i9, i10, i11, i12, i13, i14, i15, i16, z9);
        }
        if (this.f17185h != null && this.f17187j && getScrollY() > 0) {
            this.f17185h.onScroll(i9, i10);
        }
        return super.overScrollBy(i9, i10, i11, i12, i13, i14, i15, i16, z9);
    }

    public void setOnScrollListener(InterfaceC5628b interfaceC5628b) {
        this.f17184g = interfaceC5628b;
    }

    public void setOnScrollListener2(InterfaceC5627a interfaceC5627a) {
        this.f17185h = interfaceC5627a;
    }

    @Override // android.view.View
    public float getScaleY() {
        return super.getScaleY();
    }

    @Override // android.webkit.WebView, android.view.View
    public void onOverScrolled(int i9, int i10, boolean z9, boolean z10) {
        super.onOverScrolled(i9, i10, z9, z10);
        this.f17186i = z9;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    @Override // com.chaoxing.aivoiceui.p176ui.web.webview.NestedScrollWebView, android.webkit.WebView, android.view.View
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
                        getParent().getParent().requestDisallowInterceptTouchEvent(true ^ this.f17186i);
                    }
                } else {
                    this.f17187j = false;
                    InterfaceC5627a interfaceC5627a = this.f17185h;
                    if (interfaceC5627a != null) {
                        interfaceC5627a.onScrollCancel();
                    }
                    getParent().getParent().requestDisallowInterceptTouchEvent(false);
                }
            } else {
                this.f17187j = true;
                this.f17186i = false;
                getParent().getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else {
            getParent().getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i9) {
        return super.startActionMode(callback, i9);
    }

    public ScrollWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17186i = false;
        this.f17187j = false;
        m18937b();
    }

    public ScrollWebView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f17186i = false;
        this.f17187j = false;
        m18937b();
    }

    @RequiresApi(api = 21)
    public ScrollWebView(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.f17186i = false;
        this.f17187j = false;
        m18937b();
    }

    /* renamed from: b */
    private void m18937b() {
    }

    public ScrollWebView(Context context, AttributeSet attributeSet, int i9, boolean z9) {
        super(context, attributeSet, i9, z9);
        this.f17186i = false;
        this.f17187j = false;
        m18937b();
    }
}
