package com.baidu.platform.comapi.bmsdk.style;

import android.graphics.Bitmap;
import android.graphics.NinePatch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmBitmapResource extends BmDrawableResource {
    private BmBitmapResource() {
        super(56, nativeCreate());
    }

    /* renamed from: a */
    private void m16193a(Bitmap bitmap, boolean z11) {
        C5153b c5153bM16217a;
        if (bitmap != null) {
            nativeSetBitmap(this.nativeInstance, bitmap, hashCode(), bitmap.hashCode(), z11);
            if (bitmap.getNinePatchChunk() == null || !NinePatch.isNinePatchChunk(bitmap.getNinePatchChunk()) || (c5153bM16217a = C5153b.m16217a(bitmap.getNinePatchChunk())) == null) {
                return;
            }
            int i11 = c5153bM16217a.f14704a[0];
            int width = bitmap.getWidth();
            int[] iArr = c5153bM16217a.f14704a;
            m16194a(c5153bM16217a.f14705b, c5153bM16217a.f14706c, new int[]{i11, width - iArr[1], iArr[2], bitmap.getHeight() - c5153bM16217a.f14704a[3]});
        }
    }

    private static native long nativeCreate();

    private static native boolean nativeSetBitmap(long j11, Bitmap bitmap, int i11, int i12, boolean z11);

    private static native boolean nativeSetFillArea(long j11, int i11, int i12, int i13, int i14);

    private static native boolean nativeSetScaleX(long j11, int[] iArr, int i11);

    private static native boolean nativeSetScaleY(long j11, int[] iArr, int i11);

    public BmBitmapResource(Bitmap bitmap) {
        super(56, nativeCreate());
        m16193a(bitmap, false);
    }

    /* renamed from: a */
    private void m16194a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (iArr != null && iArr.length > 0) {
            nativeSetScaleX(this.nativeInstance, iArr, iArr.length);
        }
        if (iArr2 != null && iArr2.length > 0) {
            nativeSetScaleY(this.nativeInstance, iArr2, iArr2.length);
        }
        if (iArr3 == null || iArr3.length != 4) {
            return;
        }
        nativeSetFillArea(this.nativeInstance, iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
    }
}
