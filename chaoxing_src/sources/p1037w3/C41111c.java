package p1037w3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.resource.bitmap.C5517h;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import p758m3.C37615e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41111c implements InterfaceC41113e<Drawable, byte[]> {

    /* renamed from: a */
    public final InterfaceC5447e f149281a;

    /* renamed from: b */
    public final InterfaceC41113e<Bitmap, byte[]> f149282b;

    /* renamed from: c */
    public final InterfaceC41113e<GifDrawable, byte[]> f149283c;

    public C41111c(@NonNull InterfaceC5447e interfaceC5447e, @NonNull InterfaceC41113e<Bitmap, byte[]> interfaceC41113e, @NonNull InterfaceC41113e<GifDrawable, byte[]> interfaceC41113e2) {
        this.f149281a = interfaceC5447e;
        this.f149282b = interfaceC41113e;
        this.f149283c = interfaceC41113e2;
    }

    @Override // p1037w3.InterfaceC41113e
    @Nullable
    /* renamed from: a */
    public InterfaceC5482s<byte[]> mo166210a(@NonNull InterfaceC5482s<Drawable> interfaceC5482s, @NonNull C37615e c37615e) {
        Drawable drawable = interfaceC5482s.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f149282b.mo166210a(C5517h.m18004c(((BitmapDrawable) drawable).getBitmap(), this.f149281a), c37615e);
        }
        if (drawable instanceof GifDrawable) {
            return this.f149283c.mo166210a(m166211b(interfaceC5482s), c37615e);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: b */
    public static InterfaceC5482s<GifDrawable> m166211b(@NonNull InterfaceC5482s<Drawable> interfaceC5482s) {
        return interfaceC5482s;
    }
}
