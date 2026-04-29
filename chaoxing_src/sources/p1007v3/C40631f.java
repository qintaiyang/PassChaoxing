package p1007v3;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.resource.bitmap.C5517h;
import p732l3.InterfaceC37310a;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40631f implements InterfaceC37616f<InterfaceC37310a, Bitmap> {

    /* renamed from: a */
    public final InterfaceC5447e f148214a;

    @Override // p758m3.InterfaceC37616f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo17954a(@NonNull InterfaceC37310a interfaceC37310a, @NonNull C37615e c37615e) {
        return true;
    }

    public C40631f(InterfaceC5447e interfaceC5447e) {
        this.f148214a = interfaceC5447e;
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC5482s<Bitmap> mo17955b(@NonNull InterfaceC37310a interfaceC37310a, int i11, int i12, @NonNull C37615e c37615e) {
        return C5517h.m18004c(interfaceC37310a.getNextFrame(), this.f148214a);
    }
}
