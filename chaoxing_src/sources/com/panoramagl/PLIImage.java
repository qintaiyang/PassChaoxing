package com.panoramagl;

import android.graphics.Bitmap;
import com.panoramagl.ios.structs.CGRect;
import com.panoramagl.ios.structs.CGSize;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLIImage {
    PLIImage assign(Bitmap bitmap, boolean z11);

    PLIImage assign(PLIImage pLIImage, boolean z11);

    PLIImage assign(byte[] bArr, boolean z11);

    PLIImage clone();

    Bitmap cloneBitmap();

    PLIImage crop(int i11, int i12, int i13, int i14);

    PLIImage crop(CGRect cGRect);

    boolean equals(PLIImage pLIImage);

    Bitmap getBitmap();

    ByteBuffer getBits();

    int getCount();

    int getHeight();

    CGRect getRect();

    CGSize getSize();

    Bitmap getSubImage(int i11, int i12, int i13, int i14);

    Bitmap getSubImage(CGRect cGRect);

    int getWidth();

    boolean isLoaded();

    boolean isRecycled();

    boolean isValid();

    PLIImage mirror(boolean z11, boolean z12);

    PLIImage mirrorHorizontally();

    PLIImage mirrorVertically();

    void recycle();

    PLIImage rotate(float f11, float f12, float f13);

    PLIImage rotate(int i11);

    PLIImage scale(int i11, int i12);

    PLIImage scale(CGSize cGSize);
}
