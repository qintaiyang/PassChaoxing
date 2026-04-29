package p908r3;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r3.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39396k<T> implements InterfaceC5482s<T> {

    /* renamed from: a */
    public final T f143136a;

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public final int getSize() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: a */
    public Class<T> mo17880a() {
        return (Class<T>) this.f143136a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    public final T get() {
        return this.f143136a;
    }

    public C39396k(@NonNull T t11) {
        this.f143136a = (T) C3114l.m5082d(t11);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public void recycle() {
    }
}
