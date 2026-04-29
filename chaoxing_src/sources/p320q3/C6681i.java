package p320q3;

import androidx.annotation.NonNull;
import java.io.InputStream;
import java.net.URL;
import p275m3.C6226e;
import p310p3.C6592g;
import p310p3.C6603r;
import p310p3.InterfaceC6599n;
import p310p3.InterfaceC6600o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q3.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6681i implements InterfaceC6599n<URL, InputStream> {

    /* renamed from: a */
    public final InterfaceC6599n<C6592g, InputStream> f20160a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q3.i$a */
    public static class a implements InterfaceC6600o<URL, InputStream> {
        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<URL, InputStream> mo21650b(C6603r c6603r) {
            return new C6681i(c6603r.m21720d(C6592g.class, InputStream.class));
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull URL url) {
        return true;
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<InputStream> mo21645a(@NonNull URL url, int i9, int i10, @NonNull C6226e c6226e) {
        return this.f20160a.mo21645a(new C6592g(url), i9, i10, c6226e);
    }

    public C6681i(InterfaceC6599n<C6592g, InputStream> interfaceC6599n) {
        this.f20160a = interfaceC6599n;
    }
}
