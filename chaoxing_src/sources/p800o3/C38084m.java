package p800o3;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p058c4.C3111i;
import p058c4.C3114l;
import p058c4.C3116n;
import p504d4.AbstractC32388c;
import p504d4.C32386a;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38084m {

    /* renamed from: a */
    public final C3111i<InterfaceC37612b, String> f140651a = new C3111i<>(1000);

    /* renamed from: b */
    public final Pools.Pool<b> f140652b = C32386a.m131944e(10, new a());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.m$a */
    public class a implements C32386a.d<b> {
        public a() {
        }

        @Override // p504d4.C32386a.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.m$b */
    public static final class b implements C32386a.f {

        /* renamed from: a */
        public final MessageDigest f140654a;

        /* renamed from: b */
        public final AbstractC32388c f140655b = AbstractC32388c.m131957a();

        @Override // p504d4.C32386a.f
        @NonNull
        public AbstractC32388c getVerifier() {
            return this.f140655b;
        }

        public b(MessageDigest messageDigest) {
            this.f140654a = messageDigest;
        }
    }

    /* renamed from: a */
    public final String m156812a(InterfaceC37612b interfaceC37612b) {
        b bVar = (b) C3114l.m5082d(this.f140652b.acquire());
        try {
            interfaceC37612b.mo3184b(bVar.f140654a);
            return C3116n.m5109z(bVar.f140654a.digest());
        } finally {
            this.f140652b.release(bVar);
        }
    }

    /* renamed from: b */
    public String m156813b(InterfaceC37612b interfaceC37612b) {
        String strM5068j;
        synchronized (this.f140651a) {
            strM5068j = this.f140651a.m5068j(interfaceC37612b);
        }
        if (strM5068j == null) {
            strM5068j = m156812a(interfaceC37612b);
        }
        synchronized (this.f140651a) {
            this.f140651a.m5072n(interfaceC37612b, strM5068j);
        }
        return strM5068j;
    }
}
