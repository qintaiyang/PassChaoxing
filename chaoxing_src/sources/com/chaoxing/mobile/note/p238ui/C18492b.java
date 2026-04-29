package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18492b {

    /* renamed from: a */
    public Activity f66558a;

    /* renamed from: b */
    public View f66559b;

    /* renamed from: c */
    public int f66560c;

    /* renamed from: d */
    public FrameLayout.LayoutParams f66561d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.b$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            C18492b.this.m72524d();
        }
    }

    /* renamed from: b */
    public static void m72522b(Activity activity) {
        new C18492b(activity);
    }

    /* renamed from: c */
    public final int m72523c() {
        Rect rect = new Rect();
        this.f66558a.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        Rect rect2 = new Rect();
        this.f66559b.getWindowVisibleDisplayFrame(rect2);
        return (rect2.bottom - rect2.top) + i11;
    }

    public C18492b(Activity activity) {
        this.f66558a = activity;
        View childAt = ((FrameLayout) activity.findViewById(R.id.content)).getChildAt(0);
        this.f66559b = childAt;
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        this.f66561d = (FrameLayout.LayoutParams) this.f66559b.getLayoutParams();
    }

    /* renamed from: d */
    public final void m72524d() {
        int iM72523c = m72523c();
        if (iM72523c != this.f66560c) {
            int height = this.f66559b.getRootView().getHeight();
            int i11 = height - iM72523c;
            if (i11 > height / 4) {
                this.f66561d.height = height - i11;
            } else {
                this.f66561d.height = height;
            }
            this.f66559b.requestLayout();
            this.f66560c = iM72523c;
        }
    }
}
