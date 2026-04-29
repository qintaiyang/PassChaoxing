package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36473f1 {

    /* renamed from: a */
    @NotNull
    public static final b f136090a = new b(null);

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public static final AbstractC36473f1 f136091b = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.f1$a */
    public static final class a extends AbstractC36473f1 {
        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
        /* renamed from: f */
        public boolean mo146263f() {
            return true;
        }

        @Nullable
        /* renamed from: i */
        public Void m148900i(@NotNull AbstractC36466d0 key) {
            C35645f0.m144276p(key, "key");
            return null;
        }

        @NotNull
        public String toString() {
            return "Empty TypeSubstitution";
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
        /* renamed from: e */
        public /* bridge */ /* synthetic */ InterfaceC36437c1 mo146262e(AbstractC36466d0 abstractC36466d0) {
            return (InterfaceC36437c1) m148900i(abstractC36466d0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.f1$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.f1$c */
    public static final class c extends AbstractC36473f1 {
        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
        /* renamed from: a */
        public boolean mo148736a() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
        /* renamed from: b */
        public boolean mo148010b() {
            return false;
        }

        public c() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
        @NotNull
        /* renamed from: d */
        public InterfaceC35844e mo148897d(@NotNull InterfaceC35844e annotations) {
            C35645f0.m144276p(annotations, "annotations");
            return AbstractC36473f1.this.mo148897d(annotations);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
        @Nullable
        /* renamed from: e */
        public InterfaceC36437c1 mo146262e(@NotNull AbstractC36466d0 key) {
            C35645f0.m144276p(key, "key");
            return AbstractC36473f1.this.mo146262e(key);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
        /* renamed from: f */
        public boolean mo146263f() {
            return AbstractC36473f1.this.mo146263f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
        @NotNull
        /* renamed from: g */
        public AbstractC36466d0 mo148898g(@NotNull AbstractC36466d0 topLevelType, @NotNull Variance position) {
            C35645f0.m144276p(topLevelType, "topLevelType");
            C35645f0.m144276p(position, "position");
            return AbstractC36473f1.this.mo148898g(topLevelType, position);
        }
    }

    /* renamed from: a */
    public boolean mo148736a() {
        return false;
    }

    /* renamed from: b */
    public boolean mo148010b() {
        return false;
    }

    @Nullable
    /* renamed from: e */
    public abstract InterfaceC36437c1 mo146262e(@NotNull AbstractC36466d0 abstractC36466d0);

    /* renamed from: f */
    public boolean mo146263f() {
        return false;
    }

    @NotNull
    /* renamed from: d */
    public InterfaceC35844e mo148897d(@NotNull InterfaceC35844e annotations) {
        C35645f0.m144276p(annotations, "annotations");
        return annotations;
    }

    @NotNull
    /* renamed from: g */
    public AbstractC36466d0 mo148898g(@NotNull AbstractC36466d0 topLevelType, @NotNull Variance position) {
        C35645f0.m144276p(topLevelType, "topLevelType");
        C35645f0.m144276p(position, "position");
        return topLevelType;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC36473f1 m148899h() {
        return new c();
    }

    @NotNull
    /* renamed from: c */
    public final TypeSubstitutor m148896c() {
        TypeSubstitutor typeSubstitutorM148701g = TypeSubstitutor.m148701g(this);
        C35645f0.m144275o(typeSubstitutorM148701g, "create(this)");
        return typeSubstitutorM148701g;
    }
}
