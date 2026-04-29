package com.chaoxing.mobile.study.home.mainpage.view.banner;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage.view.banner.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22330d {
    /* renamed from: a */
    public static void m88933a(Canvas canvas, float scale, float corner, Paint paint) {
        canvas.save();
        m88936d(canvas, scale, corner, paint);
        m88937e(canvas, scale, corner, paint);
        m88934b(canvas, scale, corner, paint);
        m88935c(canvas, scale, corner, paint);
        canvas.restore();
    }

    /* renamed from: b */
    public static void m88934b(Canvas canvas, float scale, float corner, Paint paint) {
        int height = (int) ((canvas.getHeight() * (1.0f - scale)) / 2.0f);
        int height2 = canvas.getHeight();
        Path path = new Path();
        float f11 = height2;
        float f12 = height;
        path.moveTo(0.0f, (f11 - corner) - f12);
        float f13 = height2 - height;
        path.lineTo(0.0f, f13);
        path.lineTo(corner, f13);
        float f14 = corner * 2.0f;
        path.arcTo(new RectF(0.0f, (f11 - f14) - f12, f14, f13), 90.0f, 90.0f);
        path.close();
        canvas.drawPath(path, paint);
    }

    /* renamed from: c */
    public static void m88935c(Canvas canvas, float scale, float corner, Paint paint) {
        int height = (int) ((canvas.getHeight() * (1.0f - scale)) / 2.0f);
        int width = canvas.getWidth();
        int height2 = canvas.getHeight();
        Path path = new Path();
        float f11 = width;
        float f12 = height2 - height;
        path.moveTo(f11 - corner, f12);
        path.lineTo(f11, f12);
        float f13 = height2;
        float f14 = height;
        path.lineTo(f11, (f13 - corner) - f14);
        float f15 = corner * 2.0f;
        path.arcTo(new RectF(f11 - f15, (f13 - f15) - f14, f11, f12), 0.0f, 90.0f);
        path.close();
        canvas.drawPath(path, paint);
    }

    /* renamed from: d */
    public static void m88936d(Canvas canvas, float scale, float corner, Paint paint) {
        Path path = new Path();
        float height = (int) ((canvas.getHeight() * (1.0f - scale)) / 2.0f);
        path.moveTo(0.0f, corner + height);
        path.lineTo(0.0f, height);
        path.lineTo(corner, height);
        float f11 = corner * 2.0f;
        path.arcTo(new RectF(0.0f, height, f11, f11 + height), -90.0f, -90.0f);
        path.close();
        canvas.drawPath(path, paint);
    }

    /* renamed from: e */
    public static void m88937e(Canvas canvas, float scale, float corner, Paint paint) {
        int width = canvas.getWidth();
        Path path = new Path();
        float f11 = width;
        float height = (int) ((canvas.getHeight() * (1.0f - scale)) / 2.0f);
        path.moveTo(f11 - corner, height);
        path.lineTo(f11, height);
        path.lineTo(f11, corner + height);
        float f12 = corner * 2.0f;
        path.arcTo(new RectF(f11 - f12, height, f11, f12 + height), 0.0f, -90.0f);
        path.close();
        canvas.drawPath(path, paint);
    }
}
