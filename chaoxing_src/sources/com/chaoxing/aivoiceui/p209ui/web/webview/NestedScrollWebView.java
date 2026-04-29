package com.chaoxing.aivoiceui.p209ui.web.webview;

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
    public static final String f18905f = "NestedScrollWebView";

    /* renamed from: a */
    public int f18906a;

    /* renamed from: b */
    public int f18907b;

    /* renamed from: c */
    public final int[] f18908c;

    /* renamed from: d */
    public final int[] f18909d;

    /* renamed from: e */
    public NestedScrollingChildHelper f18910e;

    public NestedScrollWebView(Context context) {
        super(context);
        this.f18908c = new int[2];
        this.f18909d = new int[2];
        m22175a();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i11, int i12, int[] iArr, int[] iArr2) {
        return this.f18910e.dispatchNestedPreScroll(i11, i12, iArr, iArr2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr) {
        return this.f18910e.dispatchNestedScroll(i11, i12, i13, i14, iArr);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return this.f18910e.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i11) {
        return this.f18910e.startNestedScroll(i11);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        this.f18910e.stopNestedScroll();
    }

    /* renamed from: a */
    public final void m22175a() {
        this.f18910e = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f11, float f12, boolean z11) {
        return this.f18910e.dispatchNestedFling(f11, f12, z11);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f11, float f12) {
        return this.f18910e.dispatchNestedPreFling(f11, f12);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        return this.f18910e.dispatchNestedPreScroll(i11, i12, iArr, iArr2, i13);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr, int i15) {
        return this.f18910e.dispatchNestedScroll(i11, i12, i13, i14, iArr, i15);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int i11) {
        return this.f18910e.hasNestedScrollingParent(i11);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.f18910e.isNestedScrollingEnabled();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z11) {
        this.f18910e.setNestedScrollingEnabled(z11);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int i11, int i12) {
        return this.f18910e.startNestedScroll(i11, i12);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int i11) {
        this.f18910e.stopNestedScroll(i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0018  */
    @Override // android.webkit.WebView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i11;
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
                            int i12 = this.f18906a - rawX;
                            int i13 = this.f18907b - rawY;
                            this.f18906a = rawX;
                            this.f18907b = rawY;
                            if (Math.abs(i12) - Math.abs(i13) <= 0) {
                                dispatchNestedPreScroll(0, i13, this.f18909d, this.f18908c);
                                int scrollY = getScrollY();
                                if (scrollY == 0) {
                                    i11 = i13;
                                } else {
                                    int i14 = scrollY + i13;
                                    if (i14 < 0) {
                                        i11 = i14;
                                    } else {
                                        i11 = 0;
                                    }
                                }
                                boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
                                dispatchNestedScroll(0, i13 - i11, 0, i11, this.f18908c);
                                return zOnTouchEvent;
                            }
                        }
                    } else {
                        stopNestedScroll();
                    }
                } else {
                    this.f18906a = (int) motionEvent.getRawX();
                    this.f18907b = (int) motionEvent.getRawY();
                    startNestedScroll(2);
                }
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                return super.onTouchEvent(motionEvent);
            }
        } catch (Exception e12) {
            e = e12;
        }
        return super.onTouchEvent(motionEvent);
    }

    public NestedScrollWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18908c = new int[2];
        this.f18909d = new int[2];
        m22175a();
    }

    public NestedScrollWebView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18908c = new int[2];
        this.f18909d = new int[2];
        m22175a();
    }

    @RequiresApi(api = 21)
    public NestedScrollWebView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f18908c = new int[2];
        this.f18909d = new int[2];
        m22175a();
    }

    public NestedScrollWebView(Context context, AttributeSet attributeSet, int i11, boolean z11) {
        super(context, attributeSet, i11, z11);
        this.f18908c = new int[2];
        this.f18909d = new int[2];
        m22175a();
    }
}
