package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36505s extends AbstractC36473f1 {

    /* renamed from: e */
    @NotNull
    public static final a f136129e = new a(null);

    /* renamed from: c */
    @NotNull
    public final AbstractC36473f1 f136130c;

    /* renamed from: d */
    @NotNull
    public final AbstractC36473f1 f136131d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.s$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final AbstractC36473f1 m148992a(@NotNull AbstractC36473f1 first, @NotNull AbstractC36473f1 second) {
            C35645f0.m144276p(first, "first");
            C35645f0.m144276p(second, "second");
            return first.mo146263f() ? second : second.mo146263f() ? first : new C36505s(first, second, null);
        }
    }

    public /* synthetic */ C36505s(AbstractC36473f1 abstractC36473f1, AbstractC36473f1 abstractC36473f12, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC36473f1, abstractC36473f12);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    /* renamed from: f */
    public boolean mo146263f() {
        return false;
    }

    public C36505s(AbstractC36473f1 abstractC36473f1, AbstractC36473f1 abstractC36473f12) {
        this.f136130c = abstractC36473f1;
        this.f136131d = abstractC36473f12;
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: i */
    public static final AbstractC36473f1 m148991i(@NotNull AbstractC36473f1 abstractC36473f1, @NotNull AbstractC36473f1 abstractC36473f12) {
        return f136129e.m148992a(abstractC36473f1, abstractC36473f12);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    /* renamed from: a */
    public boolean mo148736a() {
        return this.f136130c.mo148736a() || this.f136131d.mo148736a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    /* renamed from: b */
    public boolean mo148010b() {
        return this.f136130c.mo148010b() || this.f136131d.mo148010b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    @NotNull
    /* renamed from: d */
    public InterfaceC35844e mo148897d(@NotNull InterfaceC35844e annotations) {
        C35645f0.m144276p(annotations, "annotations");
        return this.f136131d.mo148897d(this.f136130c.mo148897d(annotations));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    @Nullable
    /* renamed from: e */
    public InterfaceC36437c1 mo146262e(@NotNull AbstractC36466d0 key) {
        C35645f0.m144276p(key, "key");
        InterfaceC36437c1 interfaceC36437c1Mo146262e = this.f136130c.mo146262e(key);
        return interfaceC36437c1Mo146262e == null ? this.f136131d.mo146262e(key) : interfaceC36437c1Mo146262e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    @NotNull
    /* renamed from: g */
    public AbstractC36466d0 mo148898g(@NotNull AbstractC36466d0 topLevelType, @NotNull Variance position) {
        C35645f0.m144276p(topLevelType, "topLevelType");
        C35645f0.m144276p(position, "position");
        return this.f136131d.mo148898g(this.f136130c.mo148898g(topLevelType, position), position);
    }
}
