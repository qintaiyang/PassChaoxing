package p017b4;

import android.content.Context;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p028c4.C2671n;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2595a implements InterfaceC6223b {

    /* renamed from: c */
    public final int f1986c;

    /* renamed from: d */
    public final InterfaceC6223b f1987d;

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        this.f1987d.mo1932b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f1986c).array());
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (obj instanceof C2595a) {
            C2595a c2595a = (C2595a) obj;
            if (this.f1986c == c2595a.f1986c && this.f1987d.equals(c2595a.f1987d)) {
                return true;
            }
        }
        return false;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        return C2671n.m2169q(this.f1987d, this.f1986c);
    }

    public C2595a(int i9, InterfaceC6223b interfaceC6223b) {
        this.f1986c = i9;
        this.f1987d = interfaceC6223b;
    }

    @NonNull
    /* renamed from: c */
    public static InterfaceC6223b m1931c(@NonNull Context context) {
        return new C2595a(context.getResources().getConfiguration().uiMode & 48, C2596b.m1935c(context));
    }
}
