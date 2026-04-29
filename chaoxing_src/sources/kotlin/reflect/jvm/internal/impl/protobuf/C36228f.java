package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36228f {

    /* renamed from: b */
    public static volatile boolean f135464b;

    /* renamed from: c */
    public static final C36228f f135465c = new C36228f(true);

    /* renamed from: a */
    public final Map<a, GeneratedMessageLite.C36217f<?, ?>> f135466a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.f$a */
    public static final class a {

        /* renamed from: a */
        public final Object f135467a;

        /* renamed from: b */
        public final int f135468b;

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f135467a == aVar.f135467a && this.f135468b == aVar.f135468b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f135467a) * 65535) + this.f135468b;
        }

        public a(Object obj, int i11) {
            this.f135467a = obj;
            this.f135468b = i11;
        }
    }

    public C36228f() {
        this.f135466a = new HashMap();
    }

    /* renamed from: c */
    public static C36228f m147572c() {
        return f135465c;
    }

    /* renamed from: d */
    public static C36228f m147573d() {
        return new C36228f();
    }

    /* renamed from: a */
    public final void m147574a(GeneratedMessageLite.C36217f<?, ?> c36217f) {
        this.f135466a.put(new a(c36217f.m147474b(), c36217f.m147476d()), c36217f);
    }

    /* renamed from: b */
    public <ContainingType extends InterfaceC36236n> GeneratedMessageLite.C36217f<ContainingType, ?> m147575b(ContainingType containingtype, int i11) {
        return (GeneratedMessageLite.C36217f) this.f135466a.get(new a(containingtype, i11));
    }

    public C36228f(boolean z11) {
        this.f135466a = Collections.EMPTY_MAP;
    }
}
