package d60;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36103e;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36370h;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d60.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32411k {

    /* renamed from: c */
    @NotNull
    public static final a f125416c = new a(null);

    /* renamed from: a */
    @NotNull
    public final C36370h f125417a;

    /* renamed from: b */
    @NotNull
    public final C32401a f125418b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d60.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C32411k m132050a(@NotNull ClassLoader classLoader) {
            C35645f0.m144276p(classLoader, "classLoader");
            C32407g c32407g = new C32407g(classLoader);
            C36103e.a aVar = C36103e.f134980b;
            ClassLoader classLoader2 = C35487h2.class.getClassLoader();
            C35645f0.m144275o(classLoader2, "Unit::class.java.classLoader");
            C36103e.a.C42260a c42260aM146568a = aVar.m146568a(c32407g, new C32407g(classLoader2), new C32404d(classLoader), "runtime module for " + classLoader, C32410j.f125415b, C32412l.f125419a);
            return new C32411k(c42260aM146568a.m146569a().m146567a(), new C32401a(c42260aM146568a.m146570b(), c32407g), null);
        }
    }

    public /* synthetic */ C32411k(C36370h c36370h, C32401a c32401a, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36370h, c32401a);
    }

    public C32411k(C36370h c36370h, C32401a c32401a) {
        this.f125417a = c36370h;
        this.f125418b = c32401a;
    }

    @NotNull
    /* renamed from: a */
    public final C36370h m132047a() {
        return this.f125417a;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC35855d0 m132048b() {
        return this.f125417a.m148499p();
    }

    @NotNull
    /* renamed from: c */
    public final C32401a m132049c() {
        return this.f125418b;
    }
}
