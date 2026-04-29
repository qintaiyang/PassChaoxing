package com.chaoxing.mobile.chat.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.style.ImageSpan;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10005b extends ImageSpan {

    /* renamed from: a */
    public WeakReference<Drawable> f33473a;

    public C10005b(Context context, int resourceId, int verticalAlignment) {
        super(context, resourceId, verticalAlignment);
    }

    public C10005b(Bitmap b11) {
        super(b11);
    }

    /* renamed from: a */
    public final Drawable m38163a() {
        WeakReference<Drawable> weakReference = this.f33473a;
        Drawable drawable = weakReference != null ? weakReference.get() : null;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = getDrawable();
        this.f33473a = new WeakReference<>(drawable2);
        return drawable2;
    }

    public C10005b(Bitmap b11, int verticalAlignment) {
        super(b11, verticalAlignment);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x11, int top2, int y11, int bottom, Paint paint) {
        Drawable drawableM38163a = m38163a();
        canvas.save();
        int i11 = paint.getFontMetricsInt().descent;
        canvas.translate(x11, ((y11 + i11) - ((i11 - r3.ascent) / 2)) - ((drawableM38163a.getBounds().bottom - drawableM38163a.getBounds().top) / 2));
        drawableM38163a.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i11 = fontMetricsInt2.descent;
            int i12 = fontMetricsInt2.ascent;
            int i13 = i12 + ((i11 - i12) / 2);
            int i14 = (bounds.bottom - bounds.top) / 2;
            int i15 = i13 - i14;
            fontMetricsInt.ascent = i15;
            fontMetricsInt.top = i15;
            int i16 = i13 + i14;
            fontMetricsInt.bottom = i16;
            fontMetricsInt.descent = i16;
        }
        return bounds.right;
    }

    public C10005b(Context context, Bitmap b11) {
        super(context, b11);
    }

    public C10005b(Context context, Bitmap b11, int verticalAlignment) {
        super(context, b11, verticalAlignment);
    }

    public C10005b(Drawable d11) {
        super(d11);
    }

    public C10005b(Drawable d11, int verticalAlignment) {
        super(d11, verticalAlignment);
    }

    public C10005b(Drawable d11, String source) {
        super(d11, source);
    }

    public C10005b(Drawable d11, String source, int verticalAlignment) {
        super(d11, source, verticalAlignment);
    }

    public C10005b(Context context, Uri uri) {
        super(context, uri);
    }

    public C10005b(Context context, Uri uri, int verticalAlignment) {
        super(context, uri, verticalAlignment);
    }

    public C10005b(Context context, int resourceId) {
        super(context, resourceId);
    }
}
