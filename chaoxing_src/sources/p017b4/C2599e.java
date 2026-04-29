package p017b4;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import p028c4.C2669l;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2599e implements InterfaceC6223b {

    /* renamed from: c */
    public final Object f1994c;

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f1994c.toString().getBytes(InterfaceC6223b.f19139b));
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (obj instanceof C2599e) {
            return this.f1994c.equals(((C2599e) obj).f1994c);
        }
        return false;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        return this.f1994c.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f1994c + '}';
    }

    public C2599e(@NonNull Object obj) {
        this.f1994c = C2669l.m2151d(obj);
    }
}
