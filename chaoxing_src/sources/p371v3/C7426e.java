package p371v3;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.resource.bitmap.C4991h;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.security.MessageDigest;
import p028c4.C2669l;
import p275m3.InterfaceC6229h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7426e implements InterfaceC6229h<GifDrawable> {

    /* renamed from: c */
    public final InterfaceC6229h<Bitmap> f23104c;

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        this.f23104c.mo1932b(messageDigest);
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (obj instanceof C7426e) {
            return this.f23104c.equals(((C7426e) obj).f23104c);
        }
        return false;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        return this.f23104c.hashCode();
    }

    public C7426e(InterfaceC6229h<Bitmap> interfaceC6229h) {
        this.f23104c = (InterfaceC6229h) C2669l.m2151d(interfaceC6229h);
    }

    @Override // p275m3.InterfaceC6229h
    @NonNull
    /* renamed from: a */
    public InterfaceC4956s<GifDrawable> mo14717a(@NonNull Context context, @NonNull InterfaceC4956s<GifDrawable> interfaceC4956s, int i9, int i10) {
        GifDrawable gifDrawable = interfaceC4956s.get();
        InterfaceC4956s<Bitmap> c4991h = new C4991h(gifDrawable.m14824e(), ComponentCallbacks2C4877c.m14090e(context).m14106h());
        InterfaceC4956s<Bitmap> interfaceC4956sMo14717a = this.f23104c.mo14717a(context, c4991h, i9, i10);
        if (!c4991h.equals(interfaceC4956sMo14717a)) {
            c4991h.recycle();
        }
        gifDrawable.m14834o(this.f23104c, interfaceC4956sMo14717a.get());
        return interfaceC4956s;
    }
}
