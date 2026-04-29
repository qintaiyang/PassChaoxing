package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33558a;
import h60.InterfaceC33585x;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35951x implements InterfaceC33585x {

    /* renamed from: a */
    @NotNull
    public static final a f134536a = new a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC35951x m145847a(@NotNull Type type) {
            C35645f0.m144276p(type, "type");
            boolean z11 = type instanceof Class;
            if (z11) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new C35949v(cls);
                }
            }
            return ((type instanceof GenericArrayType) || (z11 && ((Class) type).isArray())) ? new C35937j(type) : type instanceof WildcardType ? new C35928a0((WildcardType) type) : new C35939l(type);
        }
    }

    @NotNull
    /* renamed from: O */
    public abstract Type mo145815O();

    @Override // h60.InterfaceC33564d
    @Nullable
    /* renamed from: b */
    public InterfaceC33558a mo135846b(C36203c fqName) {
        Object obj;
        C35645f0.m144276p(fqName, "fqName");
        Iterator<T> it = getAnnotations().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C36202b c36202bMo135838c = ((InterfaceC33558a) next).mo135838c();
            if (C35645f0.m144267g(c36202bMo135838c != null ? c36202bMo135838c.m147292b() : null, fqName)) {
                obj = next;
                break;
            }
        }
        return (InterfaceC33558a) obj;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof AbstractC35951x) && C35645f0.m144267g(mo145815O(), ((AbstractC35951x) obj).mo145815O());
    }

    @NotNull
    public String toString() {
        return getClass().getName() + ": " + mo145815O();
    }

    public int hashCode() {
        return mo145815O().hashCode();
    }
}
