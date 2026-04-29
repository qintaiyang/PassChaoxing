package com.chaoxing.reader.util;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23874a {

    /* renamed from: a */
    public static int f89529a = 20;

    /* renamed from: b */
    public static int f89530b = 0;

    /* renamed from: c */
    public static int f89531c = 12;

    /* renamed from: d */
    public static int f89532d = 12;

    /* renamed from: e */
    public static int f89533e = Color.rgb(111, 110, 106);

    /* renamed from: f */
    public static int f89534f = -16777216;

    /* renamed from: g */
    public static int f89535g = Color.rgb(87, 87, 87);

    /* renamed from: h */
    public static int f89536h = Color.rgb(87, 87, 87);

    /* renamed from: a */
    public static void m96844a(Paint paint, RectF rectF, Canvas canvas) {
        if (paint == null || rectF == null) {
            return;
        }
        canvas.drawRect(rectF, paint);
    }

    /* renamed from: h */
    public static void m96851h(Paint paint, Path path, Canvas canvas) {
        if (path == null || paint == null || canvas == null) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* renamed from: b */
    public static RectF m96845b(Context context, Canvas canvas, int width, int height, String footer, boolean isNightModel) {
        if (C6782k.m24737l(footer)) {
            return null;
        }
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setSubpixelText(true);
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        paint.setTextSize(C6514d.m23592a(context, f89532d));
        if (isNightModel) {
            paint.setColor(context.getResources().getColor(C25727R.color.color_666666));
        } else {
            paint.setColor(context.getResources().getColor(C25727R.color.epub_header_footer_normal_color));
        }
        paint.setTextAlign(align);
        paint.setTypeface(Typeface.DEFAULT);
        int iM96852i = m96852i(paint);
        int iM23592a = (int) ((height - C6514d.m23592a(context, f89530b)) - (iM96852i / 2));
        canvas.drawText(footer, width / 2, iM23592a, paint);
        int iM23592a2 = (int) C6514d.m23592a(context, 2.0f);
        float fMeasureText = paint.measureText(footer);
        float f11 = width;
        float f12 = iM96852i + iM23592a;
        float f13 = iM23592a2;
        return new RectF(((f11 - fMeasureText) / 2.0f) - f13, iM23592a - iM23592a2, ((f11 + fMeasureText) / 2.0f) + f13, f12 + f13);
    }

    /* renamed from: c */
    public static RectF m96846c(Context context, Canvas canvas, String footer, boolean isNightModel) {
        return m96845b(context, canvas, canvas.getWidth(), canvas.getHeight(), footer, isNightModel);
    }

    /* renamed from: d */
    public static void m96847d(Context context, Canvas canvas, int width, int height, String header, String footer, boolean isNightModel) {
        m96849f(context, canvas, width, header, isNightModel);
        m96845b(context, canvas, width, height, footer, isNightModel);
    }

    /* renamed from: e */
    public static void m96848e(Context context, Canvas canvas, String header, String footer, boolean isNightModel) {
        m96847d(context, canvas, canvas.getWidth(), canvas.getHeight(), header, footer, isNightModel);
    }

    /* renamed from: f */
    public static void m96849f(Context context, Canvas canvas, int width, String header, boolean isNightModel) {
        if (C6782k.m24737l(header)) {
            return;
        }
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setSubpixelText(true);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setTextSize(C6514d.m23592a(context, f89531c));
        if (isNightModel) {
            paint.setColor(context.getResources().getColor(C25727R.color.color_666666));
        } else {
            paint.setColor(context.getResources().getColor(C25727R.color.epub_header_footer_normal_color));
        }
        paint.setTypeface(Typeface.DEFAULT);
        canvas.drawText(header, 52.0f, (int) (C6514d.m23592a(context, f89529a) + (m96852i(paint) / 2)), paint);
    }

    /* renamed from: g */
    public static void m96850g(Context context, Canvas canvas, String header, boolean isNightModel) {
        m96849f(context, canvas, canvas.getWidth(), header, isNightModel);
    }

    /* renamed from: i */
    public static int m96852i(Paint paint) {
        return ((int) (paint.getFontMetrics().descent - paint.getFontMetrics().ascent)) + 1;
    }
}
