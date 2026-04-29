package p349t1;

import java.util.function.Supplier;
import org.springframework.util.Assert;
import p263l1.C6119a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: t1.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7233b extends C7234c {
    @Override // p349t1.C7234c
    /* renamed from: e */
    public void mo24210e(C6119a c6119a) {
        c6119a.m20510l(true);
        super.mo24210e(c6119a);
    }

    /* renamed from: g */
    public static /* synthetic */ String m24209g(Class cls) {
        return "Payload class must be byte[] : " + cls;
    }

    /* renamed from: h */
    public void m24211h(final Class<?> cls) {
        Assert.isTrue(byte[].class == cls, new Supplier() { // from class: t1.a
            @Override // java.util.function.Supplier
            public final Object get() {
                return C7233b.m24209g(cls);
            }
        });
    }

    public C7233b() {
        super.m24215c().m20510l(true);
    }
}
