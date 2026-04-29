package p940s3;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39977b implements InterfaceC5482s<byte[]> {

    /* renamed from: a */
    public final byte[] f145784a;

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: a */
    public Class<byte[]> mo17880a() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f145784a;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public int getSize() {
        return this.f145784a.length;
    }

    public C39977b(byte[] bArr) {
        this.f145784a = (byte[]) C3114l.m5082d(bArr);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public void recycle() {
    }
}
