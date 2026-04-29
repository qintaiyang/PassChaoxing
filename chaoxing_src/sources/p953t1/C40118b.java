package p953t1;

import java.util.function.Supplier;
import org.springframework.util.Assert;
import p730l1.C37292a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: t1.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40118b extends C40119c {
    @Override // p953t1.C40119c
    /* renamed from: e */
    public void mo163095e(C37292a c37292a) {
        c37292a.m153281l(true);
        super.mo163095e(c37292a);
    }

    /* renamed from: g */
    public static /* synthetic */ String m163094g(Class cls) {
        return "Payload class must be byte[] : " + cls;
    }

    /* renamed from: h */
    public void m163096h(final Class<?> cls) {
        Assert.isTrue(byte[].class == cls, new Supplier() { // from class: t1.a
            @Override // java.util.function.Supplier
            public final Object get() {
                return C40118b.m163094g(cls);
            }
        });
    }

    public C40118b() {
        super.m163100c().m153281l(true);
    }
}
