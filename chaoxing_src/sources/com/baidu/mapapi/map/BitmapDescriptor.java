package com.baidu.mapapi.map;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class BitmapDescriptor {

    /* renamed from: a */
    Bitmap f12540a;

    /* renamed from: b */
    private Bundle f12541b;

    /* renamed from: a */
    private Bitmap m14339a(Bitmap bitmap, int i11, int i12) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    /* renamed from: b */
    public byte[] m14341b() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f12540a.getWidth() * this.f12540a.getHeight() * 4);
        this.f12540a.copyPixelsToBuffer(byteBufferAllocate);
        return byteBufferAllocate.array();
    }

    public void clearCache() {
        Bundle bundle = this.f12541b;
        if (bundle != null) {
            bundle.clear();
            this.f12541b = null;
        }
    }

    public Bitmap getBitmap() {
        return this.f12540a;
    }

    public void recycle() {
        Bitmap bitmap = this.f12540a;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f12540a.recycle();
        this.f12540a = null;
    }

    public BitmapDescriptor(Bitmap bitmap) {
        if (bitmap != null) {
            this.f12540a = m14339a(bitmap, bitmap.getWidth(), bitmap.getHeight());
        }
    }

    /* renamed from: a */
    public Bundle m14340a() throws NoSuchAlgorithmException {
        MessageDigest messageDigest;
        if (this.f12540a != null) {
            if (this.f12541b == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("image_width", this.f12540a.getWidth());
                bundle.putInt("image_height", this.f12540a.getHeight());
                byte[] bArrM14341b = m14341b();
                bundle.putByteArray("image_data", bArrM14341b);
                try {
                    messageDigest = MessageDigest.getInstance("MD5");
                } catch (NoSuchAlgorithmException e11) {
                    e11.printStackTrace();
                    messageDigest = null;
                }
                if (messageDigest != null) {
                    messageDigest.update(bArrM14341b, 0, bArrM14341b.length);
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb2 = new StringBuilder("");
                    for (byte b11 : bArrDigest) {
                        sb2.append(Integer.toString((b11 & 255) + 256, 16).substring(1));
                    }
                    bundle.putString("image_hashcode", sb2.toString());
                }
                this.f12541b = bundle;
            }
            return this.f12541b;
        }
        throw new IllegalStateException("BDMapSDKException: the bitmap has been recycled! you can not use it again");
    }
}
