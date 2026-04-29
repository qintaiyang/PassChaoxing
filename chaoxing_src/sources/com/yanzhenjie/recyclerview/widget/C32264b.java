package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.yanzhenjie.recyclerview.widget.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32264b {

    /* renamed from: a */
    public final Drawable f124502a;

    /* renamed from: b */
    public final int f124503b;

    /* renamed from: c */
    public final int f124504c;

    public C32264b(Drawable drawable, int i11, int i12) {
        this.f124502a = drawable;
        this.f124503b = i11;
        this.f124504c = i12;
    }

    /* renamed from: a */
    public void m131515a(View view, Canvas canvas) {
        int left = view.getLeft() - this.f124503b;
        int bottom = view.getBottom();
        this.f124502a.setBounds(left, bottom, view.getRight() + this.f124503b, this.f124504c + bottom);
        this.f124502a.draw(canvas);
    }

    /* renamed from: b */
    public void m131516b(View view, Canvas canvas) {
        int left = view.getLeft() - this.f124503b;
        this.f124502a.setBounds(left, view.getTop() - this.f124504c, this.f124503b + left, view.getBottom() + this.f124504c);
        this.f124502a.draw(canvas);
    }

    /* renamed from: c */
    public void m131517c(View view, Canvas canvas) {
        int right = view.getRight();
        this.f124502a.setBounds(right, view.getTop() - this.f124504c, this.f124503b + right, view.getBottom() + this.f124504c);
        this.f124502a.draw(canvas);
    }

    /* renamed from: d */
    public void m131518d(View view, Canvas canvas) {
        int left = view.getLeft() - this.f124503b;
        int top2 = view.getTop() - this.f124504c;
        this.f124502a.setBounds(left, top2, view.getRight() + this.f124503b, this.f124504c + top2);
        this.f124502a.draw(canvas);
    }
}
