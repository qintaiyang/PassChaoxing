package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.InterfaceC36764z;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import q50.InterfaceC39199a;
import q50.InterfaceC39200b;
import q50.InterfaceC39201c;
import q50.InterfaceC39202d;
import q50.InterfaceC39203e;
import q50.InterfaceC39204f;
import q50.InterfaceC39205g;
import q50.InterfaceC39206h;
import q50.InterfaceC39207i;
import q50.InterfaceC39208j;
import q50.InterfaceC39209k;
import q50.InterfaceC39210l;
import q50.InterfaceC39211m;
import q50.InterfaceC39212n;
import q50.InterfaceC39213o;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import q50.InterfaceC39216r;
import q50.InterfaceC39217s;
import q50.InterfaceC39218t;
import q50.InterfaceC39219u;
import q50.InterfaceC39220v;
import q50.InterfaceC39221w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nreflectClassUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 reflectClassUtil.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectClassUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n1549#2:100\n1620#2,3:101\n1549#2:104\n1620#2,3:105\n1559#2:108\n1590#2,4:109\n*S KotlinDebug\n*F\n+ 1 reflectClassUtil.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectClassUtilKt\n*L\n34#1:100\n34#1:101,3\n35#1:104\n35#1:105,3\n50#1:108\n50#1:109,4\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ReflectClassUtilKt {

    /* renamed from: a */
    @NotNull
    public static final List<InterfaceC35725d<? extends Object>> f134492a;

    /* renamed from: b */
    @NotNull
    public static final Map<Class<? extends Object>, Class<? extends Object>> f134493b;

    /* renamed from: c */
    @NotNull
    public static final Map<Class<? extends Object>, Class<? extends Object>> f134494c;

    /* renamed from: d */
    @NotNull
    public static final Map<Class<? extends InterfaceC36764z<?>>, Integer> f134495d;

    static {
        int i11 = 0;
        List<InterfaceC35725d<? extends Object>> listM142542Q = C35381h0.m142542Q(C35661n0.m144339d(Boolean.TYPE), C35661n0.m144339d(Byte.TYPE), C35661n0.m144339d(Character.TYPE), C35661n0.m144339d(Double.TYPE), C35661n0.m144339d(Float.TYPE), C35661n0.m144339d(Integer.TYPE), C35661n0.m144339d(Long.TYPE), C35661n0.m144339d(Short.TYPE));
        f134492a = listM142542Q;
        List<InterfaceC35725d<? extends Object>> list = listM142542Q;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            InterfaceC35725d interfaceC35725d = (InterfaceC35725d) it.next();
            arrayList.add(C35632j1.m144207a(C38917b.m158881g(interfaceC35725d), C38917b.m158882h(interfaceC35725d)));
        }
        f134493b = C35391k1.m142601B0(arrayList);
        List<InterfaceC35725d<? extends Object>> list2 = f134492a;
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            InterfaceC35725d interfaceC35725d2 = (InterfaceC35725d) it2.next();
            arrayList2.add(C35632j1.m144207a(C38917b.m158882h(interfaceC35725d2), C38917b.m158881g(interfaceC35725d2)));
        }
        f134494c = C35391k1.m142601B0(arrayList2);
        List listM142542Q2 = C35381h0.m142542Q(InterfaceC39199a.class, InterfaceC39210l.class, InterfaceC39214p.class, InterfaceC39215q.class, InterfaceC39216r.class, InterfaceC39217s.class, InterfaceC39218t.class, InterfaceC39219u.class, InterfaceC39220v.class, InterfaceC39221w.class, InterfaceC39200b.class, InterfaceC39201c.class, InterfaceC39202d.class, InterfaceC39203e.class, InterfaceC39204f.class, InterfaceC39205g.class, InterfaceC39206h.class, InterfaceC39207i.class, InterfaceC39208j.class, InterfaceC39209k.class, InterfaceC39211m.class, InterfaceC39212n.class, InterfaceC39213o.class);
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(listM142542Q2, 10));
        for (Object obj : listM142542Q2) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            arrayList3.add(C35632j1.m144207a((Class) obj, Integer.valueOf(i11)));
            i11 = i12;
        }
        f134495d = C35391k1.m142601B0(arrayList3);
    }

    @NotNull
    /* renamed from: a */
    public static final C36202b m145792a(@NotNull Class<?> cls) {
        C36202b c36202bM147291m;
        C36202b c36202bM145792a;
        C35645f0.m144276p(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            C35645f0.m144275o(simpleName, "simpleName");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass == null || (c36202bM145792a = m145792a(declaringClass)) == null || (c36202bM147291m = c36202bM145792a.m147294d(C36206f.m147335h(cls.getSimpleName()))) == null) {
                    c36202bM147291m = C36202b.m147291m(new C36203c(cls.getName()));
                }
                C35645f0.m144275o(c36202bM147291m, "declaringClass?.classId?…Id.topLevel(FqName(name))");
                return c36202bM147291m;
            }
        }
        C36203c c36203c = new C36203c(cls.getName());
        return new C36202b(c36203c.m147306e(), C36203c.m147302k(c36203c.m147308g()), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: b */
    public static final String m145793b(@NotNull Class<?> cls) {
        C35645f0.m144276p(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                C35645f0.m144275o(name, "name");
                return C36670g0.m149946y2(name, '.', '/', false, 4, null);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append('L');
            String name2 = cls.getName();
            C35645f0.m144275o(name2, "name");
            sb2.append(C36670g0.m149946y2(name2, '.', '/', false, 4, null));
            sb2.append(';');
            return sb2.toString();
        }
        String name3 = cls.getName();
        switch (name3.hashCode()) {
            case -1325958191:
                if (name3.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name3.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name3.equals("byte")) {
                    return NBSSpanMetricUnit.Byte;
                }
                break;
            case 3052374:
                if (name3.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name3.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name3.equals("void")) {
                    return ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
                }
                break;
            case 64711720:
                if (name3.equals(TypedValues.Custom.S_BOOLEAN)) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name3.equals(TypedValues.Custom.S_FLOAT)) {
                    return "F";
                }
                break;
            case 109413500:
                if (name3.equals("short")) {
                    return ExifInterface.LATITUDE_SOUTH;
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    @Nullable
    /* renamed from: c */
    public static final Integer m145794c(@NotNull Class<?> cls) {
        C35645f0.m144276p(cls, "<this>");
        return f134495d.get(cls);
    }

    @NotNull
    /* renamed from: d */
    public static final List<Type> m145795d(@NotNull Type type) {
        C35645f0.m144276p(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return C35381h0.m142535J();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149444k1(SequencesKt__SequencesKt.m149293t(type, new InterfaceC39210l<ParameterizedType, ParameterizedType>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt$parameterizedTypeArguments$1
                @Override // q50.InterfaceC39210l
                @Nullable
                public final ParameterizedType invoke(@NotNull ParameterizedType it) {
                    C35645f0.m144276p(it, "it");
                    Type ownerType = it.getOwnerType();
                    if (ownerType instanceof ParameterizedType) {
                        return (ParameterizedType) ownerType;
                    }
                    return null;
                }
            }), new InterfaceC39210l<ParameterizedType, InterfaceC36625m<? extends Type>>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt$parameterizedTypeArguments$2
                @Override // q50.InterfaceC39210l
                @NotNull
                public final InterfaceC36625m<Type> invoke(@NotNull ParameterizedType it) {
                    C35645f0.m144276p(it, "it");
                    Type[] actualTypeArguments = it.getActualTypeArguments();
                    C35645f0.m144275o(actualTypeArguments, "it.actualTypeArguments");
                    return C35340a0.m141351T5(actualTypeArguments);
                }
            }));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        C35645f0.m144275o(actualTypeArguments, "actualTypeArguments");
        return C35340a0.m141414Uy(actualTypeArguments);
    }

    @Nullable
    /* renamed from: e */
    public static final Class<?> m145796e(@NotNull Class<?> cls) {
        C35645f0.m144276p(cls, "<this>");
        return f134493b.get(cls);
    }

    @NotNull
    /* renamed from: f */
    public static final ClassLoader m145797f(@NotNull Class<?> cls) {
        C35645f0.m144276p(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        C35645f0.m144275o(systemClassLoader, "getSystemClassLoader()");
        return systemClassLoader;
    }

    @Nullable
    /* renamed from: g */
    public static final Class<?> m145798g(@NotNull Class<?> cls) {
        C35645f0.m144276p(cls, "<this>");
        return f134494c.get(cls);
    }

    /* renamed from: h */
    public static final boolean m145799h(@NotNull Class<?> cls) {
        C35645f0.m144276p(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
