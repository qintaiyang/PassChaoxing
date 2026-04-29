package p371v3;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.load.resource.bitmap.C4991h;
import p265l3.InterfaceC6122a;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7427f implements InterfaceC6227f<InterfaceC6122a, Bitmap> {

    /* renamed from: a */
    public final InterfaceC4921e f23105a;

    @Override // p275m3.InterfaceC6227f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14684a(@NonNull InterfaceC6122a interfaceC6122a, @NonNull C6226e c6226e) {
        return true;
    }

    public C7427f(InterfaceC4921e interfaceC4921e) {
        this.f23105a = interfaceC4921e;
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC4956s<Bitmap> mo14685b(@NonNull InterfaceC6122a interfaceC6122a, int i9, int i10, @NonNull C6226e c6226e) {
        return C4991h.m14734c(interfaceC6122a.getNextFrame(), this.f23105a);
    }
}
