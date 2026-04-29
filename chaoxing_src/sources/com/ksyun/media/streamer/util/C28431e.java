package com.ksyun.media.streamer.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28431e {
    /* renamed from: a */
    public static float m114557a(String str, float f11) {
        Paint paint = new Paint();
        paint.setTextSize(f11);
        return paint.measureText(str);
    }

    /* renamed from: b */
    public static int m114561b(String str, float f11) {
        Paint paint = new Paint();
        Rect rect = new Rect();
        paint.setTextSize(f11);
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    /* renamed from: c */
    public static int m114562c(String str, float f11) {
        Paint paint = new Paint();
        Rect rect = new Rect();
        paint.setTextSize(f11);
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    /* renamed from: a */
    public static float m114556a(Paint paint, String str) {
        return paint.measureText(str);
    }

    /* renamed from: a */
    public static float m114554a(float f11) {
        Paint paint = new Paint();
        paint.setTextSize(f11);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return fontMetrics.descent - fontMetrics.ascent;
    }

    /* renamed from: b */
    public static float m114560b(Paint paint) {
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return fontMetrics.leading - fontMetrics.ascent;
    }

    /* renamed from: a */
    public static float m114555a(Paint paint) {
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return fontMetrics.descent - fontMetrics.ascent;
    }

    /* renamed from: a */
    public static Bitmap m114559a(String str, int i11, float f11, Bitmap bitmap) {
        Paint paint = new Paint();
        paint.setTypeface(Typeface.create(Typeface.DEFAULT_BOLD, 1));
        paint.setColor(i11);
        paint.setTextSize(f11);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        float fM114556a = m114556a(paint, str);
        float fM114555a = m114555a(paint);
        float f12 = fM114556a % 1.0f;
        int width = (int) fM114556a;
        if (f12 != 0.0f) {
            width++;
        }
        int height = fM114555a % 1.0f == 0.0f ? (int) fM114555a : ((int) fM114555a) + 1;
        if (bitmap != null) {
            width += bitmap.getWidth();
            if (bitmap.getHeight() > height) {
                height = bitmap.getHeight();
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, (height - bitmap.getHeight()) / 2, paint);
            canvas.drawText(str, bitmap.getWidth(), ((height - fM114555a) / 2.0f) + m114560b(paint), paint);
        } else {
            canvas.drawText(str, 0.0f, ((height - fM114555a) / 2.0f) + m114560b(paint), paint);
        }
        canvas.save();
        return bitmapCreateBitmap;
    }

    /* renamed from: a */
    public static Bitmap m114558a(String str, int i11, float f11) {
        return m114559a(str, i11, f11, null);
    }
}
