package kotlin.reflect.jvm.internal.impl.load.kotlin;

import h60.InterfaceC33568g;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36378p;
import m60.C37674e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36114n extends InterfaceC36378p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.n$a */
    public static abstract class a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.n$a$a, reason: collision with other inner class name */
        public static final class C42261a extends a {

            /* renamed from: a */
            @NotNull
            public final byte[] f135041a;

            @NotNull
            /* renamed from: b */
            public final byte[] m146658b() {
                return this.f135041a;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.n$a$b */
        public static final class b extends a {

            /* renamed from: a */
            @NotNull
            public final InterfaceC36116p f135042a;

            /* renamed from: b */
            @Nullable
            public final byte[] f135043b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull InterfaceC36116p kotlinJvmBinaryClass, @Nullable byte[] bArr) {
                super(null);
                C35645f0.m144276p(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                this.f135042a = kotlinJvmBinaryClass;
                this.f135043b = bArr;
            }

            public /* synthetic */ b(InterfaceC36116p interfaceC36116p, byte[] bArr, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this(interfaceC36116p, (i11 & 2) != 0 ? null : bArr);
            }

            @NotNull
            /* renamed from: b */
            public final InterfaceC36116p m146659b() {
                return this.f135042a;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @Nullable
        /* renamed from: a */
        public final InterfaceC36116p m146657a() {
            b bVar = this instanceof b ? (b) this : null;
            if (bVar != null) {
                return bVar.m146659b();
            }
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    a mo132038a(@NotNull InterfaceC33568g interfaceC33568g, @NotNull C37674e c37674e);

    @Nullable
    /* renamed from: c */
    a mo132040c(@NotNull C36202b c36202b, @NotNull C37674e c37674e);
}
