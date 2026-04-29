package com.huawei.hms.mlsdk.common;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.p317ml.common.utils.StreamUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class BitmapUtils {
    private static final String TAG = "BitmapUtils";

    public static Bitmap cut(Bitmap bitmap, Point[] pointArr, int i11) {
        if (bitmap == null || pointArr == null || pointArr.length != 4) {
            return null;
        }
        for (Point point : pointArr) {
            if (point == null) {
                return null;
            }
        }
        Point point2 = pointArr[0];
        Point point3 = pointArr[1];
        Point point4 = pointArr[2];
        double dAtan2 = Math.atan2(point3.y - point2.y, point3.x - point2.x);
        float degrees = (float) Math.toDegrees(dAtan2);
        if (Math.abs((int) degrees) <= 0) {
            return cutPaddingExtendRect(bitmap, point2, point4, 0, 0, i11);
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i12 = width >> 1;
        int i13 = height >> 1;
        Point point5 = new Point(i12, i13);
        Matrix matrix = new Matrix();
        matrix.setRotate(-degrees, i12, i13);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        return cutPaddingExtendRect(bitmapCreateBitmap, rotateCoordinate(bitmap, point5, point2, dAtan2), rotateCoordinate(bitmap, point5, point4, dAtan2), (bitmapCreateBitmap.getWidth() - width) >> 1, (bitmapCreateBitmap.getHeight() - height) >> 1, i11);
    }

    public static Bitmap getBitmap(ByteBuffer byteBuffer, MLFrame.Property property) throws Throwable {
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            byteBuffer.rewind();
            int iLimit = byteBuffer.limit();
            byte[] bArr = new byte[iLimit];
            byteBuffer.get(bArr, 0, iLimit);
            YuvImage yuvImage = new YuvImage(bArr, 17, property.getWidth(), property.getHeight(), null);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                yuvImage.compressToJpeg(new Rect(0, 0, property.getWidth(), property.getHeight()), 100, byteArrayOutputStream2);
                Bitmap bitmapRotateBitmap = rotateBitmap(NBSBitmapFactoryInstrumentation.decodeByteArray(byteArrayOutputStream2.toByteArray(), 0, byteArrayOutputStream2.size()), property.getQuadrant());
                StreamUtils.closeStreams(byteArrayOutputStream2);
                return bitmapRotateBitmap;
            } catch (Throwable th3) {
                th2 = th3;
                byteArrayOutputStream = byteArrayOutputStream2;
                StreamUtils.closeStreams(byteArrayOutputStream);
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, int i11) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i11 != 1 ? i11 != 2 ? i11 != 3 ? 0 : 270 : 180 : 90);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private static Bitmap cutPaddingExtendRect(Bitmap bitmap, Point point, Point point2, int i11, int i12, int i13) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i14 = (point.x + i11) - i13;
        int i15 = 0;
        if (i14 < 0) {
            i14 = 0;
        }
        int i16 = (point.y + i12) - i13;
        if (i16 >= 0) {
            i15 = i16;
        }
        int i17 = point2.x + i11 + i13;
        if (i17 <= width) {
            width = i17;
        }
        int i18 = point2.y + i12 + i13;
        if (i18 <= height) {
            height = i18;
        }
        return Bitmap.createBitmap(bitmap, i14, i15, width - i14, height - i15);
    }

    private static Point rotateCoordinate(Bitmap bitmap, Point point, Point point2, double d11) {
        int height = bitmap.getHeight();
        int i11 = point2.x;
        int i12 = height - point2.y;
        int i13 = point.x;
        int i14 = height - point.y;
        double d12 = i11 - i13;
        double d13 = i12 - i14;
        return new Point((int) (((Math.cos(d11) * d12) - (Math.sin(d11) * d13)) + i13), height - ((int) (((d12 * Math.sin(d11)) + (d13 * Math.cos(d11))) + i14)));
    }
}
