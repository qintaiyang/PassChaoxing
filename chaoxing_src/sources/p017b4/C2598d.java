package p017b4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b4.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2598d implements InterfaceC6223b {

    /* renamed from: c */
    @NonNull
    public final String f1991c;

    /* renamed from: d */
    public final long f1992d;

    /* renamed from: e */
    public final int f1993e;

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2598d c2598d = (C2598d) obj;
        return this.f1992d == c2598d.f1992d && this.f1993e == c2598d.f1993e && this.f1991c.equals(c2598d.f1991c);
    }

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.f1992d).putInt(this.f1993e).array());
        messageDigest.update(this.f1991c.getBytes(InterfaceC6223b.f19139b));
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        int iHashCode = this.f1991c.hashCode() * 31;
        long j9 = this.f1992d;
        return ((iHashCode + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f1993e;
    }

    public C2598d(@Nullable String str, long j9, int i9) {
        this.f1991c = str == null ? "" : str;
        this.f1992d = j9;
        this.f1993e = i9;
    }
}
