package com.chaoxing.aivoiceui.p176ui.web.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NestedScrollWebView extends WebView implements NestedScrollingChild2 {

    /* renamed from: f */
    public static final String f17178f = "NestedScrollWebView";

    /* renamed from: a */
    public int f17179a;

    /* renamed from: b */
    public int f17180b;

    /* renamed from: c */
    public final int[] f17181c;

    /* renamed from: d */
    public final int[] f17182d;

    /* renamed from: e */
    public NestedScrollingChildHelper f17183e;

    public NestedScrollWebView(Context context) {
        super(context);
        this.f17181c = new int[2];
        this.f17182d = new int[2];
        m18936a();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i9, int i10, int[] iArr, int[] iArr2) {
        return this.f17183e.dispatchNestedPreScroll(i9, i10, iArr, iArr2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i9, int i10, int i11, int i12, int[] iArr) {
        return this.f17183e.dispatchNestedScroll(i9, i10, i11, i12, iArr);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return this.f17183e.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i9) {
        return this.f17183e.startNestedScroll(i9);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        this.f17183e.stopNestedScroll();
    }

    /* renamed from: a */
    public final void m18936a() {
        this.f17183e = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f10, float f11, boolean z9) {
        return this.f17183e.dispatchNestedFling(f10, f11, z9);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f17183e.dispatchNestedPreFling(f10, f11);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int i9, int i10, int[] iArr, int[] iArr2, int i11) {
        return this.f17183e.dispatchNestedPreScroll(i9, i10, iArr, iArr2, i11);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int i9, int i10, int i11, int i12, int[] iArr, int i13) {
        return this.f17183e.dispatchNestedScroll(i9, i10, i11, i12, iArr, i13);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int i9) {
        return this.f17183e.hasNestedScrollingParent(i9);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.f17183e.isNestedScrollingEnabled();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z9) {
        this.f17183e.setNestedScrollingEnabled(z9);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int i9, int i10) {
        return this.f17183e.startNestedScroll(i9, i10);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int i9) {
        this.f17183e.stopNestedScroll(i9);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0018  */
    @Override // android.webkit.WebView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i9;
        try {
            int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
            try {
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked == 3 || actionMasked == 5 || actionMasked == 6) {
                            }
                        } else {
                            int rawX = (int) motionEvent.getRawX();
                            int rawY = (int) motionEvent.getRawY();
                            int i10 = this.f17179a - rawX;
                            int i11 = this.f17180b - rawY;
                            this.f17179a = rawX;
                            this.f17180b = rawY;
                            if (Math.abs(i10) - Math.abs(i11) <= 0) {
                                dispatchNestedPreScroll(0, i11, this.f17182d, this.f17181c);
                                int scrollY = getScrollY();
                                if (scrollY == 0) {
                                    i9 = i11;
                                } else {
                                    int i12 = scrollY + i11;
                                    if (i12 < 0) {
                                        i9 = i12;
                                    } else {
                                        i9 = 0;
                                    }
                                }
                                boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
                                dispatchNestedScroll(0, i11 - i9, 0, i9, this.f17181c);
                                return zOnTouchEvent;
                            }
                        }
                    } else {
                        stopNestedScroll();
                    }
                } else {
                    this.f17179a = (int) motionEvent.getRawX();
                    this.f17180b = (int) motionEvent.getRawY();
                    startNestedScroll(2);
                }
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                return super.onTouchEvent(motionEvent);
            }
        } catch (Exception e11) {
            e = e11;
        }
        return super.onTouchEvent(motionEvent);
    }

    public NestedScrollWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17181c = new int[2];
        this.f17182d = new int[2];
        m18936a();
    }

    public NestedScrollWebView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f17181c = new int[2];
        this.f17182d = new int[2];
        m18936a();
    }

    @RequiresApi(api = 21)
    public NestedScrollWebView(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.f17181c = new int[2];
        this.f17182d = new int[2];
        m18936a();
    }

    public NestedScrollWebView(Context context, AttributeSet attributeSet, int i9, boolean z9) {
        super(context, attributeSet, i9, z9);
        this.f17181c = new int[2];
        this.f17182d = new int[2];
        m18936a();
    }
}
