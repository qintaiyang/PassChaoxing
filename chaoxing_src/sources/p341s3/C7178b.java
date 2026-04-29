package p341s3;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7178b implements InterfaceC4956s<byte[]> {

    /* renamed from: a */
    public final byte[] f22513a;

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: a */
    public Class<byte[]> mo14610a() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f22513a;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public int getSize() {
        return this.f22513a.length;
    }

    public C7178b(byte[] bArr) {
        this.f22513a = (byte[]) C2669l.m2151d(bArr);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public void recycle() {
    }
}
