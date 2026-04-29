package p1007v3;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.resource.bitmap.C5517h;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.security.MessageDigest;
import p058c4.C3114l;
import p758m3.InterfaceC37618h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40630e implements InterfaceC37618h<GifDrawable> {

    /* renamed from: c */
    public final InterfaceC37618h<Bitmap> f148213c;

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        this.f148213c.mo3184b(messageDigest);
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (obj instanceof C40630e) {
            return this.f148213c.equals(((C40630e) obj).f148213c);
        }
        return false;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        return this.f148213c.hashCode();
    }

    public C40630e(InterfaceC37618h<Bitmap> interfaceC37618h) {
        this.f148213c = (InterfaceC37618h) C3114l.m5082d(interfaceC37618h);
    }

    @Override // p758m3.InterfaceC37618h
    @NonNull
    /* renamed from: a */
    public InterfaceC5482s<GifDrawable> mo17987a(@NonNull Context context, @NonNull InterfaceC5482s<GifDrawable> interfaceC5482s, int i11, int i12) {
        GifDrawable gifDrawable = interfaceC5482s.get();
        InterfaceC5482s<Bitmap> c5517h = new C5517h(gifDrawable.m18094e(), ComponentCallbacks2C5403c.m17360e(context).m17376h());
        InterfaceC5482s<Bitmap> interfaceC5482sMo17987a = this.f148213c.mo17987a(context, c5517h, i11, i12);
        if (!c5517h.equals(interfaceC5482sMo17987a)) {
            c5517h.recycle();
        }
        gifDrawable.m18104o(this.f148213c, interfaceC5482sMo17987a.get());
        return interfaceC5482s;
    }
}
