package com.scwang.smart.drawable.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import w10.C41104b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PathsView extends View {

    /* renamed from: a */
    public C41104b f113883a;

    public PathsView(Context context) {
        this(context, null);
    }

    public PathsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f113883a = new C41104b();
    }

    /* renamed from: a */
    public void m121639a(int... iArr) {
        this.f113883a.m166194f(iArr);
    }

    /* renamed from: b */
    public boolean m121640b(String... strArr) {
        return this.f113883a.m166195g(strArr);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f113883a.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        C41104b c41104b = this.f113883a;
        super.setMeasuredDimension(View.resolveSize(c41104b.getBounds().width() + getPaddingLeft() + getPaddingRight(), i11), View.resolveSize(c41104b.getBounds().height() + getPaddingTop() + getPaddingBottom(), i12));
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getTag() instanceof String) {
            m121640b(getTag().toString());
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f113883a.setBounds(getPaddingLeft(), getPaddingTop(), Math.max((i13 - i11) - getPaddingRight(), getPaddingLeft()), Math.max((i14 - i12) - getPaddingTop(), getPaddingTop()));
    }
}
