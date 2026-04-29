package com.chaoxing.imageeditlibrary.watermark.p214ui.sticker;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.StickerConfig;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.sticker.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7590a {
    /* renamed from: c */
    public static PointF m28543c(Matrix matrix, float f11, float f12) {
        float[] fArr = {f11, f12};
        matrix.mapPoints(fArr);
        return new PointF(fArr[0], fArr[1]);
    }

    /* renamed from: h */
    public static boolean m28548h(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5) {
        PointF[] pointFArr = {pointF2, pointF4, pointF5, pointF3};
        int i11 = 0;
        int i12 = 0;
        while (i11 < 4) {
            PointF pointF6 = pointFArr[i11];
            i11++;
            PointF pointF7 = pointFArr[i11 % 4];
            float f11 = pointF6.y;
            float f12 = pointF7.y;
            if (f11 != f12 && pointF.y >= Math.min(f11, f12) && pointF.y <= Math.max(pointF6.y, pointF7.y)) {
                double d11 = pointF.y - pointF6.y;
                float f13 = pointF7.x;
                if (((d11 * (f13 - r3)) / (pointF7.y - r6)) + pointF6.x > pointF.x) {
                    i12++;
                }
            }
        }
        return i12 % 2 == 1;
    }

    /* renamed from: a */
    public static double m28541a(Point point, Point point2) {
        return Math.sqrt(Math.pow(Math.abs(Math.abs(point.x - point2.x)), 2.0d) + Math.pow(Math.abs(Math.abs(point.y - point2.y)), 2.0d));
    }

    /* renamed from: b */
    public static Point m28542b(StickerConfig.Position position, RectF rectF, int i11, int i12, int i13, int i14) {
        Point point = new Point();
        if (position == StickerConfig.Position.LeftTop) {
            point.x = (int) (rectF.left + i13);
            point.y = (int) (rectF.top + i14);
            return point;
        }
        if (position == StickerConfig.Position.Left) {
            point.x = (int) (rectF.left + i13);
            point.y = (int) ((rectF.top + (rectF.height() / 2.0f)) - (i12 / 2));
            return point;
        }
        if (position == StickerConfig.Position.LeftBottom) {
            point.x = (int) (rectF.left + i13);
            point.y = (int) ((rectF.bottom - i12) - i14);
            return point;
        }
        if (position == StickerConfig.Position.RightTop) {
            point.x = (int) ((rectF.right - i11) - i13);
            point.y = (int) (rectF.top + i14);
            return point;
        }
        if (position == StickerConfig.Position.Right) {
            point.x = (int) ((rectF.right - i11) - i13);
            point.y = (int) ((rectF.top + (rectF.height() / 2.0f)) - (i12 / 2));
            return point;
        }
        if (position == StickerConfig.Position.RightBottom) {
            point.x = (int) ((rectF.right - i11) - i13);
            point.y = (int) ((rectF.bottom - i12) - i14);
            return point;
        }
        if (position == StickerConfig.Position.Top) {
            point.x = (int) ((rectF.left + (rectF.width() / 2.0f)) - (i11 / 2));
            point.y = (int) (rectF.top + i14);
            return point;
        }
        if (position == StickerConfig.Position.Bottom) {
            point.x = (int) ((rectF.left + (rectF.width() / 2.0f)) - (i11 / 2));
            point.y = (int) ((rectF.bottom - i12) - i14);
            return point;
        }
        point.x = (int) ((rectF.left + (rectF.width() / 2.0f)) - (i11 / 2));
        point.y = (int) ((rectF.top + (rectF.height() / 2.0f)) - (i12 / 2));
        return point;
    }

    /* renamed from: d */
    public static StickerConfig.Position m28544d(RectF rectF, RectF rectF2, int i11) {
        Point point = new Point();
        point.x = (int) rectF.centerX();
        point.y = (int) rectF.centerY();
        ArrayList<StickerConfig.Position> arrayList = new ArrayList();
        if (i11 == 5) {
            arrayList.add(StickerConfig.Position.LeftTop);
            arrayList.add(StickerConfig.Position.LeftBottom);
            arrayList.add(StickerConfig.Position.RightTop);
            arrayList.add(StickerConfig.Position.RightBottom);
            arrayList.add(StickerConfig.Position.Center);
        } else {
            arrayList.add(StickerConfig.Position.LeftTop);
            arrayList.add(StickerConfig.Position.Left);
            arrayList.add(StickerConfig.Position.LeftBottom);
            arrayList.add(StickerConfig.Position.RightTop);
            arrayList.add(StickerConfig.Position.Right);
            arrayList.add(StickerConfig.Position.RightBottom);
            arrayList.add(StickerConfig.Position.Top);
            arrayList.add(StickerConfig.Position.Bottom);
            arrayList.add(StickerConfig.Position.Center);
        }
        StickerConfig.Position position = null;
        double d11 = 2.147483647E9d;
        for (StickerConfig.Position position2 : arrayList) {
            double dM28541a = m28541a(point, i11 == 5 ? m28545e(rectF2, position2) : m28546f(rectF2, position2));
            if (dM28541a < d11) {
                position = position2;
                d11 = dM28541a;
            }
        }
        return position;
    }

    /* renamed from: e */
    public static Point m28545e(RectF rectF, StickerConfig.Position position) {
        Point point = new Point();
        if (position == StickerConfig.Position.LeftTop) {
            point.x = (int) (rectF.left + (rectF.width() / 4.0f));
            point.y = (int) (rectF.top + (rectF.height() / 4.0f));
            return point;
        }
        if (position == StickerConfig.Position.LeftBottom) {
            point.x = (int) (rectF.left + (rectF.width() / 4.0f));
            point.y = (int) (rectF.bottom - (rectF.height() / 4.0f));
            return point;
        }
        if (position == StickerConfig.Position.RightTop) {
            point.x = (int) (rectF.right - (rectF.width() / 4.0f));
            point.y = (int) (rectF.top + (rectF.height() / 4.0f));
            return point;
        }
        if (position == StickerConfig.Position.RightBottom) {
            point.x = (int) (rectF.right - (rectF.width() / 4.0f));
            point.y = (int) (rectF.bottom - (rectF.height() / 4.0f));
            return point;
        }
        point.x = (int) rectF.centerX();
        point.y = (int) rectF.centerY();
        return point;
    }

    /* renamed from: f */
    public static Point m28546f(RectF rectF, StickerConfig.Position position) {
        Point point = new Point();
        if (position == StickerConfig.Position.LeftTop) {
            point.x = (int) (rectF.left + (rectF.width() / 6.0f));
            point.y = (int) (rectF.top + (rectF.height() / 6.0f));
            return point;
        }
        if (position == StickerConfig.Position.Left) {
            point.x = (int) (rectF.left + (rectF.width() / 6.0f));
            point.y = (int) (rectF.top + (rectF.height() / 2.0f));
            return point;
        }
        if (position == StickerConfig.Position.LeftBottom) {
            point.x = (int) (rectF.left + (rectF.width() / 6.0f));
            point.y = (int) (rectF.bottom - (rectF.height() / 6.0f));
            return point;
        }
        if (position == StickerConfig.Position.RightTop) {
            point.x = (int) (rectF.right - (rectF.width() / 6.0f));
            point.y = (int) (rectF.top + (rectF.height() / 6.0f));
            return point;
        }
        if (position == StickerConfig.Position.Right) {
            point.x = (int) (rectF.right - (rectF.width() / 6.0f));
            point.y = (int) (rectF.top + (rectF.height() / 2.0f));
            return point;
        }
        if (position == StickerConfig.Position.RightBottom) {
            point.x = (int) (rectF.right - (rectF.width() / 6.0f));
            point.y = (int) (rectF.bottom - (rectF.height() / 6.0f));
            return point;
        }
        if (position == StickerConfig.Position.Top) {
            point.x = (int) rectF.centerX();
            point.y = (int) (rectF.top + (rectF.height() / 6.0f));
            return point;
        }
        if (position == StickerConfig.Position.Bottom) {
            point.x = (int) rectF.centerX();
            point.y = (int) (rectF.bottom - (rectF.height() / 6.0f));
            return point;
        }
        point.x = (int) rectF.centerX();
        point.y = (int) rectF.centerY();
        return point;
    }

    /* renamed from: g */
    public static boolean m28547g(RectF rectF, float f11, float f12, Matrix matrix) {
        if (rectF == null || rectF.isEmpty()) {
            return false;
        }
        return matrix != null ? m28548h(new PointF(f11, f12), m28543c(matrix, rectF.left, rectF.top), m28543c(matrix, rectF.right, rectF.top), m28543c(matrix, rectF.left, rectF.bottom), m28543c(matrix, rectF.right, rectF.bottom)) : rectF.contains(f11, f12);
    }

    /* renamed from: i */
    public static RectF m28549i(RectF rectF, Matrix matrix) {
        PointF pointFM28543c = m28543c(matrix, rectF.left, rectF.top);
        PointF pointFM28543c2 = m28543c(matrix, rectF.right, rectF.top);
        return new RectF(m28543c(matrix, rectF.left, rectF.bottom).x, pointFM28543c.y, pointFM28543c2.x, m28543c(matrix, rectF.right, rectF.bottom).y);
    }
}
