package p040b4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b4.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2866d implements InterfaceC37612b {

    /* renamed from: c */
    @NonNull
    public final String f2856c;

    /* renamed from: d */
    public final long f2857d;

    /* renamed from: e */
    public final int f2858e;

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2866d c2866d = (C2866d) obj;
        return this.f2857d == c2866d.f2857d && this.f2858e == c2866d.f2858e && this.f2856c.equals(c2866d.f2856c);
    }

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.f2857d).putInt(this.f2858e).array());
        messageDigest.update(this.f2856c.getBytes(InterfaceC37612b.f138636b));
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        int iHashCode = this.f2856c.hashCode() * 31;
        long j11 = this.f2857d;
        return ((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f2858e;
    }

    public C2866d(@Nullable String str, long j11, int i11) {
        this.f2856c = str == null ? "" : str;
        this.f2857d = j11;
        this.f2858e = i11;
    }
}
