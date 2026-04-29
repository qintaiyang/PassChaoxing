package com.chaoxing.android.cxcamera;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ba.C2934b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxcamera.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6224w {

    /* renamed from: a */
    public static final String f19167a = "PictureUtil";

    @NonNull
    /* renamed from: b */
    public static Bitmap m22535b(@NonNull Bitmap bitmap, @NonNull Size size, @NonNull Rect rect, int i11, int i12) {
        C2934b.m4123g("previewViewSize: " + size);
        C2934b.m4123g("visibleRect: " + rect + " - " + rect.width() + "x" + rect.height());
        if (size.getWidth() == rect.width() && size.getHeight() == rect.height()) {
            return bitmap;
        }
        Size size2 = new Size(size.getWidth(), size.getHeight());
        RectF rectF = new RectF(rect);
        int i13 = i12 - i11;
        int iAbs = Math.abs(i13);
        if (iAbs == 90 || iAbs == 270) {
            size2 = new Size(size2.getHeight(), size2.getWidth());
        }
        if (i13 != 0) {
            Rect rect2 = new Rect();
            if (i13 == 90) {
                rect2.left = rect.top;
                rect2.top = size.getWidth() - rect.right;
                rect2.right = rect.bottom;
                rect2.bottom = size.getWidth() - rect.left;
            } else if (i13 == 180) {
                rect2.left = size.getWidth() - rect.right;
                rect2.top = size.getHeight() - rect.bottom;
                rect2.right = size.getWidth() - rect.left;
                rect2.bottom = size.getHeight() - rect.top;
            } else if (i13 == 270 || i13 == -90) {
                rect2.left = size.getHeight() - rect.bottom;
                rect2.top = rect.left;
                rect2.right = size.getHeight() - rect.top;
                rect2.bottom = rect.right;
            } else if (i13 == -180) {
                rect2.left = size.getWidth() - rect.right;
                rect2.top = size.getHeight() - rect.bottom;
                rect2.right = size.getWidth() - rect.left;
                rect2.bottom = size.getHeight() - rect.top;
            } else if (i13 == -270) {
                rect2.left = rect.top;
                rect2.top = size.getWidth() - rect.right;
                rect2.right = rect.bottom;
                rect2.bottom = size.getWidth() - rect.left;
            }
            rectF = new RectF(rect2);
            C2934b.m4123g("newVisibleRect: " + rectF + " - " + rectF.width() + "x" + rectF.height());
        }
        Rect rect3 = new Rect();
        if (size2.getWidth() == rectF.width()) {
            rect3.left = 0;
            rect3.right = bitmap.getWidth();
            rect3.top = (int) ((bitmap.getHeight() * rectF.top) / size2.getHeight());
            rect3.bottom = (int) ((bitmap.getHeight() * rectF.bottom) / size2.getHeight());
        } else if (size2.getHeight() == rectF.height()) {
            rect3.top = 0;
            rect3.bottom = bitmap.getHeight();
            rect3.left = (int) ((bitmap.getWidth() * rectF.left) / size2.getWidth());
            rect3.right = (int) ((bitmap.getWidth() * rectF.right) / size2.getWidth());
        } else {
            rect3.left = (int) ((bitmap.getWidth() * rectF.left) / size2.getWidth());
            rect3.right = (int) ((bitmap.getWidth() * rectF.right) / size2.getWidth());
            rect3.top = (int) ((bitmap.getHeight() * rectF.top) / size2.getHeight());
            rect3.bottom = (int) ((bitmap.getHeight() * rectF.bottom) / size2.getHeight());
        }
        return Bitmap.createBitmap(bitmap, rect3.left, rect3.top, rect3.width(), rect3.height());
    }

    @Nullable
    /* renamed from: a */
    public static Matrix m22534a(int i11, boolean z11) {
        int iM22513a = C6214l.m22513a(i11, z11);
        if (iM22513a != 1) {
            return C6214l.m22514b(iM22513a);
        }
        return null;
    }
}
