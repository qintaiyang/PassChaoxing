package p381w3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.load.resource.bitmap.C4991h;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import p275m3.C6226e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7673c implements InterfaceC7675e<Drawable, byte[]> {

    /* renamed from: a */
    public final InterfaceC4921e f23593a;

    /* renamed from: b */
    public final InterfaceC7675e<Bitmap, byte[]> f23594b;

    /* renamed from: c */
    public final InterfaceC7675e<GifDrawable, byte[]> f23595c;

    public C7673c(@NonNull InterfaceC4921e interfaceC4921e, @NonNull InterfaceC7675e<Bitmap, byte[]> interfaceC7675e, @NonNull InterfaceC7675e<GifDrawable, byte[]> interfaceC7675e2) {
        this.f23593a = interfaceC4921e;
        this.f23594b = interfaceC7675e;
        this.f23595c = interfaceC7675e2;
    }

    @Override // p381w3.InterfaceC7675e
    @Nullable
    /* renamed from: a */
    public InterfaceC4956s<byte[]> mo25133a(@NonNull InterfaceC4956s<Drawable> interfaceC4956s, @NonNull C6226e c6226e) {
        Drawable drawable = interfaceC4956s.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f23594b.mo25133a(C4991h.m14734c(((BitmapDrawable) drawable).getBitmap(), this.f23593a), c6226e);
        }
        if (drawable instanceof GifDrawable) {
            return this.f23595c.mo25133a(m25134b(interfaceC4956s), c6226e);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: b */
    public static InterfaceC4956s<GifDrawable> m25134b(@NonNull InterfaceC4956s<Drawable> interfaceC4956s) {
        return interfaceC4956s;
    }
}
