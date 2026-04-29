package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33560b;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35932e implements InterfaceC33560b {

    /* renamed from: b */
    @NotNull
    public static final a f134515b = new a(null);

    /* renamed from: a */
    @Nullable
    public final C36206f f134516a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC35932e m145834a(@NotNull Object value, @Nullable C36206f c36206f) {
            C35645f0.m144276p(value, "value");
            return ReflectClassUtilKt.m145799h(value.getClass()) ? new C35942o(c36206f, (Enum) value) : value instanceof Annotation ? new C35933f(c36206f, (Annotation) value) : value instanceof Object[] ? new C35936i(c36206f, (Object[]) value) : value instanceof Class ? new C35938k(c36206f, (Class) value) : new C35944q(c36206f, value);
        }
    }

    public /* synthetic */ AbstractC35932e(C36206f c36206f, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36206f);
    }

    public AbstractC35932e(C36206f c36206f) {
        this.f134516a = c36206f;
    }

    @Override // h60.InterfaceC33560b
    @Nullable
    public C36206f getName() {
        return this.f134516a;
    }
}
