package p50;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import j50.InterfaceC35063f;
import java.lang.annotation.Annotation;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35670s;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "JvmClassMappingKt")
/* renamed from: p50.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38917b {
    @NotNull
    /* renamed from: a */
    public static final <T extends Annotation> InterfaceC35725d<? extends T> m158875a(@NotNull T t11) {
        C35645f0.m144276p(t11, "<this>");
        Class<? extends Annotation> clsAnnotationType = t11.annotationType();
        C35645f0.m144275o(clsAnnotationType, "annotationType(...)");
        InterfaceC35725d<? extends T> interfaceC35725dM158883i = m158883i(clsAnnotationType);
        C35645f0.m144274n(interfaceC35725dM158883i, "null cannot be cast to non-null type kotlin.reflect.KClass<out T of kotlin.jvm.JvmClassMappingKt.<get-annotationClass>>");
        return interfaceC35725dM158883i;
    }

    /* renamed from: b */
    public static final <E extends Enum<E>> Class<E> m158876b(Enum<E> r12) {
        C35645f0.m144276p(r12, "<this>");
        Class<E> declaringClass = r12.getDeclaringClass();
        C35645f0.m144275o(declaringClass, "getDeclaringClass(...)");
        return declaringClass;
    }

    @NotNull
    /* renamed from: d */
    public static final <T> Class<T> m158878d(@NotNull T t11) {
        C35645f0.m144276p(t11, "<this>");
        Class<T> cls = (Class<T>) t11.getClass();
        C35645f0.m144274n(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaClass>>");
        return cls;
    }

    @InterfaceC38925j(name = "getJavaClass")
    @NotNull
    /* renamed from: e */
    public static final <T> Class<T> m158879e(@NotNull InterfaceC35725d<T> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Class<T> cls = (Class<T>) ((InterfaceC35670s) interfaceC35725d).mo144319c();
        C35645f0.m144274n(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return cls;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: g */
    public static final <T> Class<T> m158881g(@NotNull InterfaceC35725d<T> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Class<T> cls = (Class<T>) ((InterfaceC35670s) interfaceC35725d).mo144319c();
        if (!cls.isPrimitive()) {
            C35645f0.m144274n(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return cls;
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    cls = (Class<T>) Double.class;
                    break;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    cls = (Class<T>) Integer.class;
                    break;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    cls = (Class<T>) Byte.class;
                    break;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    cls = (Class<T>) Character.class;
                    break;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    cls = (Class<T>) Long.class;
                    break;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    cls = (Class<T>) Void.class;
                    break;
                }
                break;
            case 64711720:
                if (name.equals(TypedValues.Custom.S_BOOLEAN)) {
                    cls = (Class<T>) Boolean.class;
                    break;
                }
                break;
            case 97526364:
                if (name.equals(TypedValues.Custom.S_FLOAT)) {
                    cls = (Class<T>) Float.class;
                    break;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    cls = (Class<T>) Short.class;
                    break;
                }
                break;
        }
        C35645f0.m144274n(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return cls;
    }

    @Nullable
    /* renamed from: h */
    public static final <T> Class<T> m158882h(@NotNull InterfaceC35725d<T> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Class<T> cls = (Class<T>) ((InterfaceC35670s) interfaceC35725d).mo144319c();
        if (cls.isPrimitive()) {
            C35645f0.m144274n(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaPrimitiveType>>");
            return cls;
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    @InterfaceC38925j(name = "getKotlinClass")
    @NotNull
    /* renamed from: i */
    public static final <T> InterfaceC35725d<T> m158883i(@NotNull Class<T> cls) {
        C35645f0.m144276p(cls, "<this>");
        return C35661n0.m144339d(cls);
    }

    @InterfaceC38925j(name = "getRuntimeClassOfKClassInstance")
    @NotNull
    /* renamed from: j */
    public static final <T> Class<InterfaceC35725d<T>> m158884j(@NotNull InterfaceC35725d<T> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Class<InterfaceC35725d<T>> cls = (Class<InterfaceC35725d<T>>) interfaceC35725d.getClass();
        C35645f0.m144274n(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.reflect.KClass<T of kotlin.jvm.JvmClassMappingKt.<get-javaClass>>>");
        return cls;
    }

    /* renamed from: l */
    public static final /* synthetic */ boolean m158886l(Object[] objArr) {
        C35645f0.m144276p(objArr, "<this>");
        C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return Object.class.isAssignableFrom(objArr.getClass().getComponentType());
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC35063f
    /* renamed from: c */
    public static /* synthetic */ void m158877c(Enum r02) {
    }

    /* renamed from: f */
    public static /* synthetic */ void m158880f(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use 'java' property to get Java class corresponding to this Kotlin class or cast this instance to Any if you really want to get the runtime Java class of this implementation of KClass.", replaceWith = @InterfaceC36765z0(expression = "(this as Any).javaClass", imports = {}))
    /* renamed from: k */
    public static /* synthetic */ void m158885k(InterfaceC35725d interfaceC35725d) {
    }
}
