package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.C5448f;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5540w {

    /* renamed from: a */
    public static final String f16310a = "DrawableToBitmap";

    /* renamed from: b */
    public static final InterfaceC5447e f16311b = new a();

    @Nullable
    /* renamed from: b */
    public static Bitmap m18087b(InterfaceC5447e interfaceC5447e, Drawable drawable, int i11, int i12) {
        if (i11 == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable(f16310a, 5)) {
                Log.w(f16310a, "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            return null;
        }
        if (i12 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            if (Log.isLoggable(f16310a, 5)) {
                Log.w(f16310a, "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
            }
            return null;
        }
        if (drawable.getIntrinsicWidth() > 0) {
            i11 = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() > 0) {
            i12 = drawable.getIntrinsicHeight();
        }
        Lock lockM18031i = C5524k0.m18031i();
        lockM18031i.lock();
        Bitmap bitmapMo17717f = interfaceC5447e.mo17717f(i11, i12, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(bitmapMo17717f);
            drawable.setBounds(0, 0, i11, i12);
            drawable.draw(canvas);
            canvas.setBitmap(null);
            return bitmapMo17717f;
        } finally {
            lockM18031i.unlock();
        }
    }

    @Nullable
    /* renamed from: a */
    public static InterfaceC5482s<Bitmap> m18086a(InterfaceC5447e interfaceC5447e, Drawable drawable, int i11, int i12) {
        Bitmap bitmapM18087b;
        Drawable current = drawable.getCurrent();
        boolean z11 = false;
        if (current instanceof BitmapDrawable) {
            bitmapM18087b = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            bitmapM18087b = m18087b(interfaceC5447e, current, i11, i12);
            z11 = true;
        } else {
            bitmapM18087b = null;
        }
        if (!z11) {
            interfaceC5447e = f16311b;
        }
        return C5517h.m18004c(bitmapM18087b, interfaceC5447e);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.w$a */
    public class a extends C5448f {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C5448f, com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
        /* renamed from: d */
        public void mo17715d(Bitmap bitmap) {
        }
    }
}
