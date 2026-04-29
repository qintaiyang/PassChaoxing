package p040b4;

import android.content.Context;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p058c4.C3116n;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2863a implements InterfaceC37612b {

    /* renamed from: c */
    public final int f2851c;

    /* renamed from: d */
    public final InterfaceC37612b f2852d;

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        this.f2852d.mo3184b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f2851c).array());
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (obj instanceof C2863a) {
            C2863a c2863a = (C2863a) obj;
            if (this.f2851c == c2863a.f2851c && this.f2852d.equals(c2863a.f2852d)) {
                return true;
            }
        }
        return false;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        return C3116n.m5100q(this.f2852d, this.f2851c);
    }

    public C2863a(int i11, InterfaceC37612b interfaceC37612b) {
        this.f2851c = i11;
        this.f2852d = interfaceC37612b;
    }

    @NonNull
    /* renamed from: c */
    public static InterfaceC37612b m3183c(@NonNull Context context) {
        return new C2863a(context.getResources().getConfiguration().uiMode & 48, C2864b.m3187c(context));
    }
}
