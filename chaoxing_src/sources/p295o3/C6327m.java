package p295o3;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p028c4.C2666i;
import p028c4.C2669l;
import p028c4.C2671n;
import p182d4.AbstractC5699c;
import p182d4.C5697a;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6327m {

    /* renamed from: a */
    public final C2666i<InterfaceC6223b, String> f19530a = new C2666i<>(1000);

    /* renamed from: b */
    public final Pools.Pool<b> f19531b = C5697a.m19189e(10, new a());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.m$a */
    public class a implements C5697a.d<b> {
        public a() {
        }

        @Override // p182d4.C5697a.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.m$b */
    public static final class b implements C5697a.f {

        /* renamed from: a */
        public final MessageDigest f19533a;

        /* renamed from: b */
        public final AbstractC5699c f19534b = AbstractC5699c.m19202a();

        @Override // p182d4.C5697a.f
        @NonNull
        public AbstractC5699c getVerifier() {
            return this.f19534b;
        }

        public b(MessageDigest messageDigest) {
            this.f19533a = messageDigest;
        }
    }

    /* renamed from: a */
    public final String m21109a(InterfaceC6223b interfaceC6223b) {
        b bVar = (b) C2669l.m2151d(this.f19531b.acquire());
        try {
            interfaceC6223b.mo1932b(bVar.f19533a);
            return C2671n.m2178z(bVar.f19533a.digest());
        } finally {
            this.f19531b.release(bVar);
        }
    }

    /* renamed from: b */
    public String m21110b(InterfaceC6223b interfaceC6223b) {
        String strM2137j;
        synchronized (this.f19530a) {
            strM2137j = this.f19530a.m2137j(interfaceC6223b);
        }
        if (strM2137j == null) {
            strM2137j = m21109a(interfaceC6223b);
        }
        synchronized (this.f19530a) {
            this.f19530a.m2141n(interfaceC6223b, strM2137j);
        }
        return strM2137j;
    }
}
