package com.chaoxing.mobile.office.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20078b {

    /* renamed from: a */
    public static final String f73724a = "b";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.b$a */
    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        public final /* synthetic */ View f73725a;

        /* renamed from: b */
        public final /* synthetic */ Window f73726b;

        public a(final View val$decorView, final Window val$window) {
            this.f73725a = val$decorView;
            this.f73726b = val$window;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f73725a.getViewTreeObserver().removeOnPreDrawListener(this);
            C20078b.m79256c(this.f73726b);
            return true;
        }
    }

    /* renamed from: a */
    public static boolean m79254a(@NonNull View decorView, @NonNull View childView) {
        if (childView.getTop() > decorView.getTop() && childView.getMeasuredWidth() == decorView.getMeasuredWidth() && childView.getBottom() == decorView.getBottom()) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m79255b(@NonNull View decorView, @NonNull View childView) {
        if (childView.getTop() == 0 && childView.getMeasuredWidth() == decorView.getMeasuredWidth() && childView.getBottom() < decorView.getBottom()) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public static int m79256c(@NonNull final Window window) {
        View decorView = window.getDecorView();
        if (decorView.getMeasuredHeight() <= 0) {
            decorView.getViewTreeObserver().addOnPreDrawListener(new a(decorView, window));
            return 2;
        }
        decorView.getWindowVisibleDisplayFrame(new Rect());
        if (decorView instanceof ViewGroup) {
            return ((ViewGroup) decorView).getChildCount();
        }
        return 2;
    }
}
