package p330r3;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r3.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6755k<T> implements InterfaceC4956s<T> {

    /* renamed from: a */
    public final T f20315a;

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public final int getSize() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: a */
    public Class<T> mo14610a() {
        return (Class<T>) this.f20315a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    public final T get() {
        return this.f20315a;
    }

    public C6755k(@NonNull T t9) {
        this.f20315a = (T) C2669l.m2151d(t9);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public void recycle() {
    }
}
