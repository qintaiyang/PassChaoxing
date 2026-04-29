package com.chaoxing.mobile.chat;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.resource.bitmap.AbstractC5519i;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8621g extends AbstractC5519i {

    /* renamed from: c */
    public static final String f28194c = "com.chaoxing.mobile.chat.LeftTopCrop";

    /* renamed from: d */
    public static final byte[] f28195d = f28194c.getBytes(InterfaceC37612b.f138636b);

    /* renamed from: e */
    public static final Paint f28196e = new Paint(6);

    /* renamed from: f */
    public static final Lock f28197f = new ReentrantLock();

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f28195d);
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object o11) {
        return o11 instanceof C8621g;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC5519i
    /* renamed from: c */
    public Bitmap mo17964c(@NonNull InterfaceC5447e pool, @NonNull Bitmap inBitmap, int width, int height) {
        float f11;
        int width2;
        Bitmap.Config config;
        if (inBitmap.getWidth() == width && inBitmap.getHeight() == height) {
            return inBitmap;
        }
        Matrix matrix = new Matrix();
        if (inBitmap.getWidth() * height > inBitmap.getHeight() * width) {
            f11 = height;
            width2 = inBitmap.getHeight();
        } else {
            f11 = width;
            width2 = inBitmap.getWidth();
        }
        float f12 = f11 / width2;
        matrix.setScale(f12, f12);
        if (inBitmap.getConfig() != null) {
            config = inBitmap.getConfig();
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapMo17717f = pool.mo17717f(width, height, config);
        bitmapMo17717f.setHasAlpha(inBitmap.hasAlpha());
        Lock lock = f28197f;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo17717f);
            canvas.drawBitmap(inBitmap, matrix, f28196e);
            canvas.setBitmap(null);
            lock.unlock();
            return bitmapMo17717f;
        } catch (Throwable th2) {
            f28197f.unlock();
            throw th2;
        }
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        return 1520476080;
    }
}
