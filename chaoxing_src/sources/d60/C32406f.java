package d60;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.C36108a;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d60.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32406f implements InterfaceC36116p {

    /* renamed from: c */
    @NotNull
    public static final a f125409c = new a(null);

    /* renamed from: a */
    @NotNull
    public final Class<?> f125410a;

    /* renamed from: b */
    @NotNull
    public final KotlinClassHeader f125411b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d60.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @Nullable
        /* renamed from: a */
        public final C32406f m132037a(@NotNull Class<?> klass) {
            C35645f0.m144276p(klass, "klass");
            C36108a c36108a = new C36108a();
            C32403c.f125407a.m132020b(klass, c36108a);
            KotlinClassHeader kotlinClassHeaderM146598n = c36108a.m146598n();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (kotlinClassHeaderM146598n == null) {
                return null;
            }
            return new C32406f(klass, kotlinClassHeaderM146598n, defaultConstructorMarker);
        }
    }

    public /* synthetic */ C32406f(Class cls, KotlinClassHeader kotlinClassHeader, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, kotlinClassHeader);
    }

    public C32406f(Class<?> cls, KotlinClassHeader kotlinClassHeader) {
        this.f125410a = cls;
        this.f125411b = kotlinClassHeader;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p
    /* renamed from: a */
    public void mo132032a(@NotNull InterfaceC36116p.d visitor, @Nullable byte[] bArr) {
        C35645f0.m144276p(visitor, "visitor");
        C32403c.f125407a.m132027i(this.f125410a, visitor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p
    @NotNull
    /* renamed from: b */
    public KotlinClassHeader mo132033b() {
        return this.f125411b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p
    @NotNull
    /* renamed from: c */
    public C36202b mo132034c() {
        return ReflectClassUtilKt.m145792a(this.f125410a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p
    /* renamed from: d */
    public void mo132035d(@NotNull InterfaceC36116p.c visitor, @Nullable byte[] bArr) {
        C35645f0.m144276p(visitor, "visitor");
        C32403c.f125407a.m132020b(this.f125410a, visitor);
    }

    @NotNull
    /* renamed from: e */
    public final Class<?> m132036e() {
        return this.f125410a;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C32406f) && C35645f0.m144267g(this.f125410a, ((C32406f) obj).f125410a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p
    @NotNull
    public String getLocation() {
        StringBuilder sb2 = new StringBuilder();
        String name = this.f125410a.getName();
        C35645f0.m144275o(name, "klass.name");
        sb2.append(C36670g0.m149946y2(name, '.', '/', false, 4, null));
        sb2.append(".class");
        return sb2.toString();
    }

    public int hashCode() {
        return this.f125410a.hashCode();
    }

    @NotNull
    public String toString() {
        return C32406f.class.getName() + ": " + this.f125410a;
    }
}
