package com.chaoxing.beacon;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.beacon.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6533h {

    /* renamed from: a */
    public static final String f20112a = "h";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.beacon.h$a */
    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        public final /* synthetic */ View f20113a;

        /* renamed from: b */
        public final /* synthetic */ Window f20114b;

        public a(View view, Window window) {
            this.f20113a = view;
            this.f20114b = window;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f20113a.getViewTreeObserver().removeOnPreDrawListener(this);
            C6533h.m23696a(this.f20114b);
            return true;
        }
    }

    /* renamed from: a */
    public static void m23696a(@NonNull Window window) {
        View decorView = window.getDecorView();
        int measuredHeight = decorView.getMeasuredHeight();
        if (measuredHeight <= 0) {
            decorView.getViewTreeObserver().addOnPreDrawListener(new a(decorView, window));
            return;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        String str = f20112a;
        Log.d(str, "可视区域:" + rect);
        Log.d(str, "屏幕高度:" + measuredHeight);
        if (decorView instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) decorView;
            int childCount = viewGroup.getChildCount();
            if (childCount > 0) {
                View childAt = viewGroup.getChildAt(0);
                Log.d(str, "内容高度:" + childAt.getMeasuredHeight() + " p:" + childAt.getPaddingTop());
            }
            if (childCount > 1) {
                View childAt2 = viewGroup.getChildAt(1);
                if (m23698c(decorView, childAt2)) {
                    Log.d(str, "状态栏高度:" + childAt2.getMeasuredHeight());
                } else if (m23697b(decorView, childAt2)) {
                    Log.d(str, "导航栏高度:" + childAt2.getMeasuredHeight());
                } else {
                    Log.d(str, "未知:" + childAt2);
                }
            }
            if (childCount > 2) {
                View childAt3 = viewGroup.getChildAt(2);
                if (m23698c(decorView, childAt3)) {
                    Log.d(str, "状态栏高度:" + childAt3.getMeasuredHeight());
                    return;
                }
                if (m23697b(decorView, childAt3)) {
                    Log.d(str, "导航栏高度:" + childAt3.getMeasuredHeight());
                    return;
                }
                Log.d(str, "未知:" + childAt3);
            }
        }
    }

    /* renamed from: b */
    public static boolean m23697b(@NonNull View view, @NonNull View view2) {
        if (view2.getTop() > view.getTop() && view2.getMeasuredWidth() == view.getMeasuredWidth() && view2.getBottom() == view.getBottom()) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m23698c(@NonNull View view, @NonNull View view2) {
        if (view2.getTop() == 0 && view2.getMeasuredWidth() == view.getMeasuredWidth() && view2.getBottom() < view.getBottom()) {
            return true;
        }
        return false;
    }
}
