package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36111k {

    /* renamed from: a */
    @NotNull
    public static final b f135027a = new b(null);

    /* renamed from: b */
    @NotNull
    public static final d f135028b = new d(JvmPrimitiveType.BOOLEAN);

    /* renamed from: c */
    @NotNull
    public static final d f135029c = new d(JvmPrimitiveType.CHAR);

    /* renamed from: d */
    @NotNull
    public static final d f135030d = new d(JvmPrimitiveType.BYTE);

    /* renamed from: e */
    @NotNull
    public static final d f135031e = new d(JvmPrimitiveType.SHORT);

    /* renamed from: f */
    @NotNull
    public static final d f135032f = new d(JvmPrimitiveType.INT);

    /* renamed from: g */
    @NotNull
    public static final d f135033g = new d(JvmPrimitiveType.FLOAT);

    /* renamed from: h */
    @NotNull
    public static final d f135034h = new d(JvmPrimitiveType.LONG);

    /* renamed from: i */
    @NotNull
    public static final d f135035i = new d(JvmPrimitiveType.DOUBLE);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.k$a */
    public static final class a extends AbstractC36111k {

        /* renamed from: j */
        @NotNull
        public final AbstractC36111k f135036j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull AbstractC36111k elementType) {
            super(null);
            C35645f0.m144276p(elementType, "elementType");
            this.f135036j = elementType;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC36111k m146634i() {
            return this.f135036j;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.k$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }

        @NotNull
        /* renamed from: a */
        public final d m146635a() {
            return AbstractC36111k.f135028b;
        }

        @NotNull
        /* renamed from: b */
        public final d m146636b() {
            return AbstractC36111k.f135030d;
        }

        @NotNull
        /* renamed from: c */
        public final d m146637c() {
            return AbstractC36111k.f135029c;
        }

        @NotNull
        /* renamed from: d */
        public final d m146638d() {
            return AbstractC36111k.f135035i;
        }

        @NotNull
        /* renamed from: e */
        public final d m146639e() {
            return AbstractC36111k.f135033g;
        }

        @NotNull
        /* renamed from: f */
        public final d m146640f() {
            return AbstractC36111k.f135032f;
        }

        @NotNull
        /* renamed from: g */
        public final d m146641g() {
            return AbstractC36111k.f135034h;
        }

        @NotNull
        /* renamed from: h */
        public final d m146642h() {
            return AbstractC36111k.f135031e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.k$c */
    public static final class c extends AbstractC36111k {

        /* renamed from: j */
        @NotNull
        public final String f135037j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String internalName) {
            super(null);
            C35645f0.m144276p(internalName, "internalName");
            this.f135037j = internalName;
        }

        @NotNull
        /* renamed from: i */
        public final String m146643i() {
            return this.f135037j;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.k$d */
    public static final class d extends AbstractC36111k {

        /* renamed from: j */
        @Nullable
        public final JvmPrimitiveType f135038j;

        public d(@Nullable JvmPrimitiveType jvmPrimitiveType) {
            super(null);
            this.f135038j = jvmPrimitiveType;
        }

        @Nullable
        /* renamed from: i */
        public final JvmPrimitiveType m146644i() {
            return this.f135038j;
        }
    }

    public /* synthetic */ AbstractC36111k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC36111k() {
    }

    @NotNull
    public String toString() {
        return C36113m.f135039a.mo146649e(this);
    }
}
