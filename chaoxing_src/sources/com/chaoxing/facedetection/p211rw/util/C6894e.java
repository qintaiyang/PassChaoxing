package com.chaoxing.facedetection.p211rw.util;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.rw.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6894e {
    /* renamed from: a */
    public static Bitmap m25373a(byte[] bArr, int i11, int i12, int i13, boolean z11) {
        int i14;
        byte[] bArr2 = new byte[i11 * i12 * 4];
        int i15 = i11;
        CameraYuvUtil.nv21ToARGB(bArr, i15, i12, bArr2, i13, z11);
        if (i13 == 90 || i13 == 270) {
            i14 = i12;
        } else {
            i14 = i15;
            i15 = i12;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i14, i15, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr2));
        return bitmapCreateBitmap;
    }
}
