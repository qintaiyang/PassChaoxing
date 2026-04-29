package com.fanzhou.p295ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.RequiresApi;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class NestedScrollWebView extends InputWebView implements NestedScrollingChild2 {

    /* renamed from: g */
    public static final String f100097g = "NestedScrollWebView";

    /* renamed from: b */
    public int f100098b;

    /* renamed from: c */
    public int f100099c;

    /* renamed from: d */
    public final int[] f100100d;

    /* renamed from: e */
    public final int[] f100101e;

    /* renamed from: f */
    public NestedScrollingChildHelper f100102f;

    public NestedScrollWebView(Context context) {
        super(context);
        this.f100100d = new int[2];
        this.f100101e = new int[2];
        m106481a();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int dx2, int dy2, int[] consumed, int[] offsetInWindow) {
        return this.f100102f.dispatchNestedPreScroll(dx2, dy2, consumed, offsetInWindow);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int[] offsetInWindow) {
        return this.f100102f.dispatchNestedScroll(dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, offsetInWindow);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return this.f100102f.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int axes) {
        return this.f100102f.startNestedScroll(axes);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        this.f100102f.stopNestedScroll();
    }

    /* renamed from: a */
    private void m106481a() {
        this.f100102f = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float velocityX, float velocityY, boolean consumed) {
        return this.f100102f.dispatchNestedFling(velocityX, velocityY, consumed);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float velocityX, float velocityY) {
        return this.f100102f.dispatchNestedPreFling(velocityX, velocityY);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int dx2, int dy2, int[] consumed, int[] offsetInWindow, int type) {
        return this.f100102f.dispatchNestedPreScroll(dx2, dy2, consumed, offsetInWindow, type);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int[] offsetInWindow, int type) {
        return this.f100102f.dispatchNestedScroll(dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, offsetInWindow, type);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int type) {
        return this.f100102f.hasNestedScrollingParent(type);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.f100102f.isNestedScrollingEnabled();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean enabled) {
        this.f100102f.setNestedScrollingEnabled(enabled);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int axes, int type) {
        return this.f100102f.startNestedScroll(axes, type);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int type) {
        this.f100102f.stopNestedScroll(type);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0018  */
    @Override // android.webkit.WebView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        int i11;
        try {
            int actionMasked = MotionEventCompat.getActionMasked(event);
            try {
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked == 3 || actionMasked == 5 || actionMasked == 6) {
                            }
                        } else {
                            int rawX = (int) event.getRawX();
                            int rawY = (int) event.getRawY();
                            int i12 = this.f100098b - rawX;
                            int i13 = this.f100099c - rawY;
                            this.f100098b = rawX;
                            this.f100099c = rawY;
                            if (Math.abs(i12) - Math.abs(i13) <= 0) {
                                dispatchNestedPreScroll(0, i13, this.f100101e, this.f100100d);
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
                                boolean zOnTouchEvent = super.onTouchEvent(event);
                                dispatchNestedScroll(0, i13 - i11, 0, i11, this.f100100d);
                                return zOnTouchEvent;
                            }
                        }
                    } else {
                        stopNestedScroll();
                    }
                } else {
                    this.f100098b = (int) event.getRawX();
                    this.f100099c = (int) event.getRawY();
                    startNestedScroll(2);
                }
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                return super.onTouchEvent(event);
            }
        } catch (Exception e12) {
            e = e12;
        }
        return super.onTouchEvent(event);
    }

    public NestedScrollWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100100d = new int[2];
        this.f100101e = new int[2];
        m106481a();
    }

    public NestedScrollWebView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f100100d = new int[2];
        this.f100101e = new int[2];
        m106481a();
    }

    @RequiresApi(api = 21)
    public NestedScrollWebView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.f100100d = new int[2];
        this.f100101e = new int[2];
        m106481a();
    }

    public NestedScrollWebView(Context context, AttributeSet attrs, int defStyleAttr, boolean privateBrowsing) {
        super(context, attrs, defStyleAttr, privateBrowsing);
        this.f100100d = new int[2];
        this.f100101e = new int[2];
        m106481a();
    }
}
