package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import t60.C40216f;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36286j extends AbstractC36283g<C35487h2> {

    /* renamed from: b */
    @NotNull
    public static final a f135656b = new a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.j$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC36286j m148053a(@NotNull String message) {
            C35645f0.m144276p(message, "message");
            return new b(message);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.j$b */
    public static final class b extends AbstractC36286j {

        /* renamed from: c */
        @NotNull
        public final String f135657c;

        public b(@NotNull String message) {
            C35645f0.m144276p(message, "message");
            this.f135657c = message;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
        @NotNull
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C40216f mo148039a(@NotNull InterfaceC35855d0 module) {
            C35645f0.m144276p(module, "module");
            return C40218h.m163386d(ErrorTypeKind.ERROR_CONSTANT_VALUE, this.f135657c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
        @NotNull
        public String toString() {
            return this.f135657c;
        }
    }

    public AbstractC36286j() {
        super(C35487h2.f133515a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C35487h2 mo148049b() {
        throw new UnsupportedOperationException();
    }
}
