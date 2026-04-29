package kotlin.jvm.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36764z;
import kotlin.KotlinNothingValueException;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.InterfaceC36579s;
import kotlin.reflect.KVisibility;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.scilab.forge.jlatexmath.TeXFormulaSettingsParser;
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
@InterfaceC35673t0({"SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1573#2:291\n1604#2,4:292\n*S KotlinDebug\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n*L\n107#1:291\n107#1:292,4\n*E\n"})
/* renamed from: kotlin.jvm.internal.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35672t implements InterfaceC35725d<Object>, InterfaceC35670s {

    /* renamed from: b */
    @NotNull
    public static final a f133706b = new a(null);

    /* renamed from: c */
    @NotNull
    public static final Map<Class<? extends InterfaceC36764z<?>>, Integer> f133707c;

    /* renamed from: a */
    @NotNull
    public final Class<?> f133708a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
    /* renamed from: kotlin.jvm.internal.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @Nullable
        /* renamed from: b */
        public final String m144430b(@NotNull Class<?> jClass) {
            C35645f0.m144276p(jClass, "jClass");
            String str = null;
            if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
                return null;
            }
            if (!jClass.isArray()) {
                String name = jClass.getName();
                C35645f0.m144275o(name, "getName(...)");
                String strM144429a = m144429a(name);
                return strM144429a == null ? jClass.getCanonicalName() : strM144429a;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive()) {
                String name2 = componentType.getName();
                C35645f0.m144275o(name2, "getName(...)");
                String strM144429a2 = m144429a(name2);
                if (strM144429a2 != null) {
                    str = strM144429a2 + "Array";
                }
            }
            return str == null ? "kotlin.Array" : str;
        }

        @Nullable
        /* renamed from: c */
        public final String m144431c(@NotNull Class<?> jClass) {
            C35645f0.m144276p(jClass, "jClass");
            String str = null;
            if (jClass.isAnonymousClass()) {
                return null;
            }
            if (!jClass.isLocalClass()) {
                if (!jClass.isArray()) {
                    String name = jClass.getName();
                    C35645f0.m144275o(name, "getName(...)");
                    String strM144433e = m144433e(name);
                    return strM144433e == null ? jClass.getSimpleName() : strM144433e;
                }
                Class<?> componentType = jClass.getComponentType();
                if (componentType.isPrimitive()) {
                    String name2 = componentType.getName();
                    C35645f0.m144275o(name2, "getName(...)");
                    String strM144433e2 = m144433e(name2);
                    if (strM144433e2 != null) {
                        str = strM144433e2 + "Array";
                    }
                }
                return str == null ? "Array" : str;
            }
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                C35645f0.m144273m(simpleName);
                String strM150118M5 = C36680l0.m150118M5(simpleName, enclosingMethod.getName() + '$', null, 2, null);
                if (strM150118M5 != null) {
                    return strM150118M5;
                }
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                C35645f0.m144273m(simpleName);
                return C36680l0.m150115L5(simpleName, '$', null, 2, null);
            }
            C35645f0.m144273m(simpleName);
            return C36680l0.m150118M5(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        /* renamed from: d */
        public final boolean m144432d(@Nullable Object obj, @NotNull Class<?> jClass) {
            C35645f0.m144276p(jClass, "jClass");
            Map map = C35672t.f133707c;
            C35645f0.m144274n(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) map.get(jClass);
            if (num != null) {
                return C35679w0.m144457B(obj, num.intValue());
            }
            if (jClass.isPrimitive()) {
                jClass = C38917b.m158881g(C38917b.m158883i(jClass));
            }
            return jClass.isInstance(obj);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        /* renamed from: a */
        public final String m144429a(String str) {
            int iHashCode = str.hashCode();
            switch (iHashCode) {
                case -2061550653:
                    if (!str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                        return null;
                    }
                    return "kotlin.Double.Companion";
                case -2056817302:
                    if (str.equals("java.lang.Integer")) {
                        return "kotlin.Int";
                    }
                    return null;
                case -2034166429:
                    if (str.equals("java.lang.Cloneable")) {
                        return "kotlin.Cloneable";
                    }
                    return null;
                case -1979556166:
                    if (str.equals("java.lang.annotation.Annotation")) {
                        return "kotlin.Annotation";
                    }
                    return null;
                case -1571515090:
                    if (str.equals("java.lang.Comparable")) {
                        return "kotlin.Comparable";
                    }
                    return null;
                case -1383349348:
                    if (str.equals("java.util.Map")) {
                        return "kotlin.collections.Map";
                    }
                    return null;
                case -1383343454:
                    if (str.equals("java.util.Set")) {
                        return "kotlin.collections.Set";
                    }
                    return null;
                case -1325958191:
                    if (str.equals("double")) {
                        return "kotlin.Double";
                    }
                    return null;
                case -1182275604:
                    if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                        return "kotlin.Byte.Companion";
                    }
                    return null;
                case -1062240117:
                    if (str.equals("java.lang.CharSequence")) {
                        return "kotlin.CharSequence";
                    }
                    return null;
                case -688322466:
                    if (str.equals("java.util.Collection")) {
                        return "kotlin.collections.Collection";
                    }
                    return null;
                case -527879800:
                    if (str.equals("java.lang.Float")) {
                        return "kotlin.Float";
                    }
                    return null;
                case -515992664:
                    if (str.equals("java.lang.Short")) {
                        return "kotlin.Short";
                    }
                    return null;
                case -246476834:
                    if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                        return "kotlin.Char.Companion";
                    }
                    return null;
                case -207262728:
                    if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                        return "kotlin.Long.Companion";
                    }
                    return null;
                case -165139126:
                    if (str.equals("java.util.Map$Entry")) {
                        return "kotlin.collections.Map.Entry";
                    }
                    return null;
                case 104431:
                    if (str.equals("int")) {
                        return "kotlin.Int";
                    }
                    return null;
                case 3039496:
                    if (str.equals("byte")) {
                        return "kotlin.Byte";
                    }
                    return null;
                case 3052374:
                    if (str.equals("char")) {
                        return "kotlin.Char";
                    }
                    return null;
                case 3327612:
                    if (str.equals("long")) {
                        return "kotlin.Long";
                    }
                    return null;
                case 64711720:
                    if (str.equals(TypedValues.Custom.S_BOOLEAN)) {
                        return "kotlin.Boolean";
                    }
                    return null;
                case 65821278:
                    if (str.equals("java.util.List")) {
                        return "kotlin.collections.List";
                    }
                    return null;
                case 77230534:
                    if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                        return "kotlin.Short.Companion";
                    }
                    return null;
                case 97526364:
                    if (str.equals(TypedValues.Custom.S_FLOAT)) {
                        return "kotlin.Float";
                    }
                    return null;
                case 109413500:
                    if (str.equals("short")) {
                        return "kotlin.Short";
                    }
                    return null;
                case 155276373:
                    if (str.equals("java.lang.Character")) {
                        return "kotlin.Char";
                    }
                    return null;
                case 226173651:
                    if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                        return "kotlin.Enum.Companion";
                    }
                    return null;
                case 344809556:
                    if (str.equals("java.lang.Boolean")) {
                        return "kotlin.Boolean";
                    }
                    return null;
                case 398507100:
                    if (str.equals("java.lang.Byte")) {
                        return "kotlin.Byte";
                    }
                    return null;
                case 398585941:
                    if (str.equals("java.lang.Enum")) {
                        return "kotlin.Enum";
                    }
                    return null;
                case 398795216:
                    if (str.equals("java.lang.Long")) {
                        return "kotlin.Long";
                    }
                    return null;
                case 482629606:
                    if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                        return "kotlin.Float.Companion";
                    }
                    return null;
                case 499831342:
                    if (str.equals("java.util.Iterator")) {
                        return "kotlin.collections.Iterator";
                    }
                    return null;
                case 577341676:
                    if (str.equals("java.util.ListIterator")) {
                        return "kotlin.collections.ListIterator";
                    }
                    return null;
                case 599019395:
                    if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                        return "kotlin.String.Companion";
                    }
                    return null;
                case 761287205:
                    if (str.equals("java.lang.Double")) {
                        return "kotlin.Double";
                    }
                    return null;
                case 1052881309:
                    if (str.equals("java.lang.Number")) {
                        return "kotlin.Number";
                    }
                    return null;
                case 1063877011:
                    if (str.equals("java.lang.Object")) {
                        return "kotlin.Any";
                    }
                    return null;
                case 1195259493:
                    if (str.equals("java.lang.String")) {
                        return "kotlin.String";
                    }
                    return null;
                case 1275614662:
                    if (str.equals("java.lang.Iterable")) {
                        return "kotlin.collections.Iterable";
                    }
                    return null;
                case 1383693018:
                    if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                        return "kotlin.Boolean.Companion";
                    }
                    return null;
                case 1630335596:
                    if (str.equals("java.lang.Throwable")) {
                        return "kotlin.Throwable";
                    }
                    return null;
                case 1877171123:
                    if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                        return "kotlin.Int.Companion";
                    }
                    return null;
                default:
                    switch (iHashCode) {
                        case -1811142716:
                            if (str.equals("kotlin.jvm.functions.Function10")) {
                                return "kotlin.Function10";
                            }
                            return null;
                        case -1811142715:
                            if (str.equals("kotlin.jvm.functions.Function11")) {
                                return "kotlin.Function11";
                            }
                            return null;
                        case -1811142714:
                            if (str.equals("kotlin.jvm.functions.Function12")) {
                                return "kotlin.Function12";
                            }
                            return null;
                        case -1811142713:
                            if (str.equals("kotlin.jvm.functions.Function13")) {
                                return "kotlin.Function13";
                            }
                            return null;
                        case -1811142712:
                            if (str.equals("kotlin.jvm.functions.Function14")) {
                                return "kotlin.Function14";
                            }
                            return null;
                        case -1811142711:
                            if (str.equals("kotlin.jvm.functions.Function15")) {
                                return "kotlin.Function15";
                            }
                            return null;
                        case -1811142710:
                            if (str.equals("kotlin.jvm.functions.Function16")) {
                                return "kotlin.Function16";
                            }
                            return null;
                        case -1811142709:
                            if (str.equals("kotlin.jvm.functions.Function17")) {
                                return "kotlin.Function17";
                            }
                            return null;
                        case -1811142708:
                            if (str.equals("kotlin.jvm.functions.Function18")) {
                                return "kotlin.Function18";
                            }
                            return null;
                        case -1811142707:
                            if (str.equals("kotlin.jvm.functions.Function19")) {
                                return "kotlin.Function19";
                            }
                            return null;
                        default:
                            switch (iHashCode) {
                                case -1811142685:
                                    if (str.equals("kotlin.jvm.functions.Function20")) {
                                        return "kotlin.Function20";
                                    }
                                    return null;
                                case -1811142684:
                                    if (str.equals("kotlin.jvm.functions.Function21")) {
                                        return "kotlin.Function21";
                                    }
                                    return null;
                                case -1811142683:
                                    if (str.equals("kotlin.jvm.functions.Function22")) {
                                        return "kotlin.Function22";
                                    }
                                    return null;
                                default:
                                    switch (iHashCode) {
                                        case 80123371:
                                            if (str.equals("kotlin.jvm.functions.Function0")) {
                                                return "kotlin.Function0";
                                            }
                                            return null;
                                        case 80123372:
                                            if (str.equals("kotlin.jvm.functions.Function1")) {
                                                return "kotlin.Function1";
                                            }
                                            return null;
                                        case 80123373:
                                            if (str.equals("kotlin.jvm.functions.Function2")) {
                                                return "kotlin.Function2";
                                            }
                                            return null;
                                        case 80123374:
                                            if (str.equals("kotlin.jvm.functions.Function3")) {
                                                return "kotlin.Function3";
                                            }
                                            return null;
                                        case 80123375:
                                            if (str.equals("kotlin.jvm.functions.Function4")) {
                                                return "kotlin.Function4";
                                            }
                                            return null;
                                        case 80123376:
                                            if (str.equals("kotlin.jvm.functions.Function5")) {
                                                return "kotlin.Function5";
                                            }
                                            return null;
                                        case 80123377:
                                            if (str.equals("kotlin.jvm.functions.Function6")) {
                                                return "kotlin.Function6";
                                            }
                                            return null;
                                        case 80123378:
                                            if (str.equals("kotlin.jvm.functions.Function7")) {
                                                return "kotlin.Function7";
                                            }
                                            return null;
                                        case 80123379:
                                            if (str.equals("kotlin.jvm.functions.Function8")) {
                                                return "kotlin.Function8";
                                            }
                                            return null;
                                        case 80123380:
                                            if (str.equals("kotlin.jvm.functions.Function9")) {
                                                return "kotlin.Function9";
                                            }
                                            return null;
                                        default:
                                            return null;
                                    }
                            }
                    }
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        /* renamed from: e */
        public final String m144433e(String str) {
            int iHashCode = str.hashCode();
            switch (iHashCode) {
                case -2061550653:
                    if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                        return "Companion";
                    }
                    return null;
                case -2056817302:
                    if (str.equals("java.lang.Integer")) {
                        return "Int";
                    }
                    return null;
                case -2034166429:
                    if (str.equals("java.lang.Cloneable")) {
                        return "Cloneable";
                    }
                    return null;
                case -1979556166:
                    if (str.equals("java.lang.annotation.Annotation")) {
                        return "Annotation";
                    }
                    return null;
                case -1571515090:
                    if (str.equals("java.lang.Comparable")) {
                        return "Comparable";
                    }
                    return null;
                case -1383349348:
                    if (str.equals("java.util.Map")) {
                        return TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL;
                    }
                    return null;
                case -1383343454:
                    if (str.equals("java.util.Set")) {
                        return "Set";
                    }
                    return null;
                case -1325958191:
                    if (str.equals("double")) {
                        return "Double";
                    }
                    return null;
                case -1182275604:
                    if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                        return "Companion";
                    }
                    return null;
                case -1062240117:
                    if (str.equals("java.lang.CharSequence")) {
                        return "CharSequence";
                    }
                    return null;
                case -688322466:
                    if (str.equals("java.util.Collection")) {
                        return "Collection";
                    }
                    return null;
                case -527879800:
                    if (str.equals("java.lang.Float")) {
                        return "Float";
                    }
                    return null;
                case -515992664:
                    if (str.equals("java.lang.Short")) {
                        return "Short";
                    }
                    return null;
                case -246476834:
                    if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                        return "Companion";
                    }
                    return null;
                case -207262728:
                    if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                        return "Companion";
                    }
                    return null;
                case -165139126:
                    if (str.equals("java.util.Map$Entry")) {
                        return "Entry";
                    }
                    return null;
                case 104431:
                    if (str.equals("int")) {
                        return "Int";
                    }
                    return null;
                case 3039496:
                    if (str.equals("byte")) {
                        return "Byte";
                    }
                    return null;
                case 3052374:
                    if (str.equals("char")) {
                        return "Char";
                    }
                    return null;
                case 3327612:
                    if (str.equals("long")) {
                        return "Long";
                    }
                    return null;
                case 64711720:
                    if (str.equals(TypedValues.Custom.S_BOOLEAN)) {
                        return "Boolean";
                    }
                    return null;
                case 65821278:
                    if (str.equals("java.util.List")) {
                        return "List";
                    }
                    return null;
                case 77230534:
                    if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                        return "Companion";
                    }
                    return null;
                case 97526364:
                    if (str.equals(TypedValues.Custom.S_FLOAT)) {
                        return "Float";
                    }
                    return null;
                case 109413500:
                    if (str.equals("short")) {
                        return "Short";
                    }
                    return null;
                case 155276373:
                    if (str.equals("java.lang.Character")) {
                        return "Char";
                    }
                    return null;
                case 226173651:
                    if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                        return "Companion";
                    }
                    return null;
                case 344809556:
                    if (str.equals("java.lang.Boolean")) {
                        return "Boolean";
                    }
                    return null;
                case 398507100:
                    if (str.equals("java.lang.Byte")) {
                        return "Byte";
                    }
                    return null;
                case 398585941:
                    if (str.equals("java.lang.Enum")) {
                        return "Enum";
                    }
                    return null;
                case 398795216:
                    if (str.equals("java.lang.Long")) {
                        return "Long";
                    }
                    return null;
                case 482629606:
                    if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                        return "Companion";
                    }
                    return null;
                case 499831342:
                    if (str.equals("java.util.Iterator")) {
                        return "Iterator";
                    }
                    return null;
                case 577341676:
                    if (str.equals("java.util.ListIterator")) {
                        return "ListIterator";
                    }
                    return null;
                case 599019395:
                    if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                        return "Companion";
                    }
                    return null;
                case 761287205:
                    if (str.equals("java.lang.Double")) {
                        return "Double";
                    }
                    return null;
                case 1052881309:
                    if (str.equals("java.lang.Number")) {
                        return "Number";
                    }
                    return null;
                case 1063877011:
                    if (str.equals("java.lang.Object")) {
                        return "Any";
                    }
                    return null;
                case 1195259493:
                    if (str.equals("java.lang.String")) {
                        return "String";
                    }
                    return null;
                case 1275614662:
                    if (str.equals("java.lang.Iterable")) {
                        return "Iterable";
                    }
                    return null;
                case 1383693018:
                    if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                        return "Companion";
                    }
                    return null;
                case 1630335596:
                    if (str.equals("java.lang.Throwable")) {
                        return "Throwable";
                    }
                    return null;
                case 1877171123:
                    if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                        return "Companion";
                    }
                    return null;
                default:
                    switch (iHashCode) {
                        case -1811142716:
                            if (str.equals("kotlin.jvm.functions.Function10")) {
                                return "Function10";
                            }
                            return null;
                        case -1811142715:
                            if (str.equals("kotlin.jvm.functions.Function11")) {
                                return "Function11";
                            }
                            return null;
                        case -1811142714:
                            if (str.equals("kotlin.jvm.functions.Function12")) {
                                return "Function12";
                            }
                            return null;
                        case -1811142713:
                            if (str.equals("kotlin.jvm.functions.Function13")) {
                                return "Function13";
                            }
                            return null;
                        case -1811142712:
                            if (str.equals("kotlin.jvm.functions.Function14")) {
                                return "Function14";
                            }
                            return null;
                        case -1811142711:
                            if (str.equals("kotlin.jvm.functions.Function15")) {
                                return "Function15";
                            }
                            return null;
                        case -1811142710:
                            if (str.equals("kotlin.jvm.functions.Function16")) {
                                return "Function16";
                            }
                            return null;
                        case -1811142709:
                            if (str.equals("kotlin.jvm.functions.Function17")) {
                                return "Function17";
                            }
                            return null;
                        case -1811142708:
                            if (str.equals("kotlin.jvm.functions.Function18")) {
                                return "Function18";
                            }
                            return null;
                        case -1811142707:
                            if (str.equals("kotlin.jvm.functions.Function19")) {
                                return "Function19";
                            }
                            return null;
                        default:
                            switch (iHashCode) {
                                case -1811142685:
                                    if (str.equals("kotlin.jvm.functions.Function20")) {
                                        return "Function20";
                                    }
                                    return null;
                                case -1811142684:
                                    if (str.equals("kotlin.jvm.functions.Function21")) {
                                        return "Function21";
                                    }
                                    return null;
                                case -1811142683:
                                    if (str.equals("kotlin.jvm.functions.Function22")) {
                                        return "Function22";
                                    }
                                    return null;
                                default:
                                    switch (iHashCode) {
                                        case 80123371:
                                            if (str.equals("kotlin.jvm.functions.Function0")) {
                                                return "Function0";
                                            }
                                            return null;
                                        case 80123372:
                                            if (str.equals("kotlin.jvm.functions.Function1")) {
                                                return "Function1";
                                            }
                                            return null;
                                        case 80123373:
                                            if (str.equals("kotlin.jvm.functions.Function2")) {
                                                return "Function2";
                                            }
                                            return null;
                                        case 80123374:
                                            if (str.equals("kotlin.jvm.functions.Function3")) {
                                                return "Function3";
                                            }
                                            return null;
                                        case 80123375:
                                            if (str.equals("kotlin.jvm.functions.Function4")) {
                                                return "Function4";
                                            }
                                            return null;
                                        case 80123376:
                                            if (str.equals("kotlin.jvm.functions.Function5")) {
                                                return "Function5";
                                            }
                                            return null;
                                        case 80123377:
                                            if (str.equals("kotlin.jvm.functions.Function6")) {
                                                return "Function6";
                                            }
                                            return null;
                                        case 80123378:
                                            if (str.equals("kotlin.jvm.functions.Function7")) {
                                                return "Function7";
                                            }
                                            return null;
                                        case 80123379:
                                            if (str.equals("kotlin.jvm.functions.Function8")) {
                                                return "Function8";
                                            }
                                            return null;
                                        case 80123380:
                                            if (str.equals("kotlin.jvm.functions.Function9")) {
                                                return "Function9";
                                            }
                                            return null;
                                        default:
                                            return null;
                                    }
                            }
                    }
            }
        }
    }

    static {
        int i11 = 0;
        List listM142542Q = C35381h0.m142542Q(InterfaceC39199a.class, InterfaceC39210l.class, InterfaceC39214p.class, InterfaceC39215q.class, InterfaceC39216r.class, InterfaceC39217s.class, InterfaceC39218t.class, InterfaceC39219u.class, InterfaceC39220v.class, InterfaceC39221w.class, InterfaceC39200b.class, InterfaceC39201c.class, InterfaceC39202d.class, InterfaceC39203e.class, InterfaceC39204f.class, InterfaceC39205g.class, InterfaceC39206h.class, InterfaceC39207i.class, InterfaceC39208j.class, InterfaceC39209k.class, InterfaceC39211m.class, InterfaceC39212n.class, InterfaceC39213o.class);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM142542Q, 10));
        for (Object obj : listM142542Q) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            arrayList.add(C35632j1.m144207a((Class) obj, Integer.valueOf(i11)));
            i11 = i12;
        }
        f133707c = C35391k1.m142601B0(arrayList);
    }

    public C35672t(@NotNull Class<?> jClass) {
        C35645f0.m144276p(jClass, "jClass");
        this.f133708a = jClass;
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @InterfaceC35332b1(version = "1.1")
    /* renamed from: D */
    public boolean mo144417D(@Nullable Object obj) {
        return f133706b.m144432d(obj, mo144319c());
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @Nullable
    /* renamed from: E */
    public String mo144418E() {
        return f133706b.m144431c(mo144319c());
    }

    @Override // kotlin.jvm.internal.InterfaceC35670s
    @NotNull
    /* renamed from: c */
    public Class<?> mo144319c() {
        return this.f133708a;
    }

    @Override // kotlin.reflect.InterfaceC35725d
    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C35672t) && C35645f0.m144267g(C38917b.m158881g(this), C38917b.m158881g((InterfaceC35725d) obj));
    }

    /* renamed from: g */
    public final Void m144420g() {
        throw new KotlinReflectionNotSupportedError();
    }

    @NotNull
    public String toString() {
        return mo144319c() + C35661n0.f133679b;
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @Nullable
    /* renamed from: z */
    public String mo144428z() {
        return f133706b.m144430b(mo144319c());
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @NotNull
    /* renamed from: A */
    public Collection<InterfaceC35725d<?>> mo144414A() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @Nullable
    /* renamed from: B */
    public Object mo144415B() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: C */
    public boolean mo144416C() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @NotNull
    /* renamed from: f */
    public Collection<InterfaceC35738i<Object>> mo144419f() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35723b
    @NotNull
    public List<Annotation> getAnnotations() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @NotNull
    public List<InterfaceC36579s> getTypeParameters() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @Nullable
    public KVisibility getVisibility() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    public int hashCode() {
        return C38917b.m158881g(this).hashCode();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @NotNull
    /* renamed from: i */
    public List<InterfaceC36578r> mo144421i() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    public boolean isAbstract() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    public boolean isFinal() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    public boolean isOpen() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: k */
    public boolean mo144422k() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: m */
    public boolean mo144423m() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @NotNull
    /* renamed from: r */
    public List<InterfaceC35725d<? extends Object>> mo144424r() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d, kotlin.reflect.InterfaceC35737h
    @NotNull
    /* renamed from: s */
    public Collection<InterfaceC35724c<?>> mo144320s() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: w */
    public boolean mo144425w() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: x */
    public boolean mo144426x() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: y */
    public boolean mo144427y() {
        m144420g();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: F */
    public static /* synthetic */ void m144400F() {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: G */
    public static /* synthetic */ void m144401G() {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: H */
    public static /* synthetic */ void m144402H() {
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: I */
    public static /* synthetic */ void m144403I() {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: J */
    public static /* synthetic */ void m144404J() {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: K */
    public static /* synthetic */ void m144405K() {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: L */
    public static /* synthetic */ void m144406L() {
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: M */
    public static /* synthetic */ void m144407M() {
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: p */
    public static /* synthetic */ void m144409p() {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: q */
    public static /* synthetic */ void m144410q() {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: t */
    public static /* synthetic */ void m144411t() {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: u */
    public static /* synthetic */ void m144412u() {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: v */
    public static /* synthetic */ void m144413v() {
    }
}
