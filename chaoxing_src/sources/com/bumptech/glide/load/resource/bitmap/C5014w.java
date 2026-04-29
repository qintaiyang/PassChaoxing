package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.C4922f;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5014w {

    /* renamed from: a */
    public static final String f14583a = "DrawableToBitmap";

    /* renamed from: b */
    public static final InterfaceC4921e f14584b = new a();

    @Nullable
    /* renamed from: b */
    public static Bitmap m14817b(InterfaceC4921e interfaceC4921e, Drawable drawable, int i9, int i10) {
        if (i9 == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable(f14583a, 5)) {
                Log.w(f14583a, "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            return null;
        }
        if (i10 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            if (Log.isLoggable(f14583a, 5)) {
                Log.w(f14583a, "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
            }
            return null;
        }
        if (drawable.getIntrinsicWidth() > 0) {
            i9 = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() > 0) {
            i10 = drawable.getIntrinsicHeight();
        }
        Lock lockM14761i = C4998k0.m14761i();
        lockM14761i.lock();
        Bitmap bitmapMo14447f = interfaceC4921e.mo14447f(i9, i10, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(bitmapMo14447f);
            drawable.setBounds(0, 0, i9, i10);
            drawable.draw(canvas);
            canvas.setBitmap(null);
            return bitmapMo14447f;
        } finally {
            lockM14761i.unlock();
        }
    }

    @Nullable
    /* renamed from: a */
    public static InterfaceC4956s<Bitmap> m14816a(InterfaceC4921e interfaceC4921e, Drawable drawable, int i9, int i10) {
        Bitmap bitmapM14817b;
        Drawable current = drawable.getCurrent();
        boolean z9 = false;
        if (current instanceof BitmapDrawable) {
            bitmapM14817b = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            bitmapM14817b = m14817b(interfaceC4921e, current, i9, i10);
            z9 = true;
        } else {
            bitmapM14817b = null;
        }
        if (!z9) {
            interfaceC4921e = f14584b;
        }
        return C4991h.m14734c(bitmapM14817b, interfaceC4921e);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.w$a */
    public class a extends C4922f {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C4922f, com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
        /* renamed from: d */
        public void mo14445d(Bitmap bitmap) {
        }
    }
}
