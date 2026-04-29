package com.fanzhou.refresh;

import android.annotation.TargetApi;
import android.view.View;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.refresh.PullToRefreshBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(9)
/* renamed from: com.fanzhou.refresh.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25875d {

    /* renamed from: a */
    public static final String f98961a = "OverscrollHelper";

    /* renamed from: b */
    public static final float f98962b = 1.0f;

    /* renamed from: c */
    public static void m105691c(final PullToRefreshBase<?> view, final int deltaX, final int scrollX, final int deltaY, final int scrollY, final int scrollRange, final boolean isTouchEvent) {
        m105690b(view, deltaX, scrollX, deltaY, scrollY, scrollRange, 0, 1.0f, isTouchEvent);
    }

    /* renamed from: d */
    public static void m105692d(final PullToRefreshBase<?> view, final int deltaX, final int scrollX, final int deltaY, final int scrollY, final boolean isTouchEvent) {
        m105691c(view, deltaX, scrollX, deltaY, scrollY, 0, isTouchEvent);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f98963a;

        static {
            int[] iArr = new int[PullToRefreshBase.Orientation.values().length];
            f98963a = iArr;
            try {
                iArr[PullToRefreshBase.Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f98963a[PullToRefreshBase.Orientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: b */
    public static void m105690b(final PullToRefreshBase<?> view, final int deltaX, final int scrollX, final int deltaY, final int scrollY, final int scrollRange, final int fuzzyThreshold, final float scaleFactor, final boolean isTouchEvent) {
        int scrollX2;
        int i11;
        int i12;
        if (a.f98963a[view.getPullToRefreshScrollDirection().ordinal()] != 1) {
            scrollX2 = view.getScrollY();
            i11 = deltaY;
            i12 = scrollY;
        } else {
            scrollX2 = view.getScrollX();
            i11 = deltaX;
            i12 = scrollX;
        }
        if (!view.mo105659k() || view.mo105652d()) {
            return;
        }
        PullToRefreshBase.Mode mode = view.getMode();
        if (!mode.permitsPullToRefresh() || isTouchEvent || i11 == 0) {
            if (isTouchEvent && PullToRefreshBase.State.OVERSCROLLING == view.getState()) {
                view.m105645M(PullToRefreshBase.State.RESET, new boolean[0]);
                return;
            }
            return;
        }
        int i13 = i11 + i12;
        C6335d.m22919d().mo22905d(f98961a, "OverScroll. DeltaX: " + deltaX + ", ScrollX: " + scrollX + ", DeltaY: " + deltaY + ", ScrollY: " + scrollY + ", NewY: " + i13 + ", ScrollRange: " + scrollRange + ", CurrentScroll: " + scrollX2);
        if (i13 < 0 - fuzzyThreshold) {
            if (mode.showHeaderLoadingLayout()) {
                if (scrollX2 == 0) {
                    view.m105645M(PullToRefreshBase.State.OVERSCROLLING, new boolean[0]);
                }
                view.setHeaderScroll((int) (scaleFactor * (scrollX2 + i13)));
                return;
            }
            return;
        }
        if (i13 <= scrollRange + fuzzyThreshold) {
            if (Math.abs(i13) <= fuzzyThreshold || Math.abs(i13 - scrollRange) <= fuzzyThreshold) {
                view.m105645M(PullToRefreshBase.State.RESET, new boolean[0]);
                return;
            }
            return;
        }
        if (mode.showFooterLoadingLayout()) {
            if (scrollX2 == 0) {
                view.m105645M(PullToRefreshBase.State.OVERSCROLLING, new boolean[0]);
            }
            view.setHeaderScroll((int) (scaleFactor * ((scrollX2 + i13) - scrollRange)));
        }
    }

    /* renamed from: a */
    public static boolean m105689a(View view) {
        if (view.getOverScrollMode() != 2) {
            return true;
        }
        return false;
    }
}
