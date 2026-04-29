package com.chaoxing.reader.note;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.ImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DynamicImageView extends ImageView {

    /* renamed from: a */
    public int f88461a;

    /* renamed from: b */
    public int f88462b;

    /* renamed from: c */
    public int f88463c;

    /* renamed from: d */
    public int f88464d;

    /* renamed from: e */
    public int f88465e;

    /* renamed from: f */
    public int f88466f;

    /* renamed from: a */
    public void m95881a(int l11, int t11) {
        this.f88463c = l11;
        this.f88464d = t11;
        int i11 = this.f88462b + t11;
        this.f88466f = i11;
        int i12 = this.f88461a + l11;
        this.f88465e = i12;
        layout(l11, t11, i12, i11);
        invalidate();
    }

    /* renamed from: b */
    public void m95882b(int w11, int h11) {
        if (w11 != 0) {
            this.f88461a = w11;
        }
        if (h11 != 0) {
            this.f88462b = h11;
        }
    }

    public Point getLeftTopPoint() {
        return new Point(this.f88463c, this.f88464d);
    }

    public Point getRightBottomPoint() {
        return new Point(this.f88465e, this.f88466f);
    }

    public int getmHeight() {
        return this.f88462b;
    }

    public int getmWidth() {
        return this.f88461a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        layout(this.f88463c, this.f88464d, this.f88465e, this.f88466f);
        super.onDraw(canvas);
    }

    public void setmHeight(int mHeight) {
        this.f88462b = mHeight;
    }

    public void setmWidth(int mWidth) {
        this.f88461a = mWidth;
    }

    public DynamicImageView(Context context) {
        super(context);
        this.f88461a = 140;
        this.f88462b = 64;
        this.f88463c = 0;
        this.f88464d = 0;
        this.f88465e = 0;
        this.f88466f = 0;
    }
}
