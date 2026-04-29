package p040b4;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import p058c4.C3114l;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2867e implements InterfaceC37612b {

    /* renamed from: c */
    public final Object f2859c;

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f2859c.toString().getBytes(InterfaceC37612b.f138636b));
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (obj instanceof C2867e) {
            return this.f2859c.equals(((C2867e) obj).f2859c);
        }
        return false;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        return this.f2859c.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f2859c + '}';
    }

    public C2867e(@NonNull Object obj) {
        this.f2859c = C3114l.m5082d(obj);
    }
}
