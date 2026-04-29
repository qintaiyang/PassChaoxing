package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35381h0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.scilab.forge.jlatexmath.TeXFormulaSettingsParser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJvmBuiltInsSignatures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmBuiltInsSignatures.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsSignatures\n+ 2 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n13#2:188\n13#2:194\n13#2:200\n13#2:201\n13#2:202\n13#2:203\n13#2:204\n1446#3,5:189\n1446#3,5:195\n*S KotlinDebug\n*F\n+ 1 JvmBuiltInsSignatures.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsSignatures\n*L\n60#1:188\n160#1:194\n24#1:200\n68#1:201\n119#1:202\n138#1:203\n155#1:204\n61#1:189,5\n164#1:195,5\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35823h {

    /* renamed from: a */
    @NotNull
    public static final C35823h f134167a;

    /* renamed from: b */
    @NotNull
    public static final Set<String> f134168b;

    /* renamed from: c */
    @NotNull
    public static final Set<String> f134169c;

    /* renamed from: d */
    @NotNull
    public static final Set<String> f134170d;

    /* renamed from: e */
    @NotNull
    public static final Set<String> f134171e;

    /* renamed from: f */
    @NotNull
    public static final Set<String> f134172f;

    /* renamed from: g */
    @NotNull
    public static final Set<String> f134173g;

    static {
        C35823h c35823h = new C35823h();
        f134167a = c35823h;
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f134955a;
        f134168b = C35427w1.m143452D(signatureBuildingComponents.m146532f("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        f134169c = C35427w1.m143451C(C35427w1.m143451C(C35427w1.m143451C(C35427w1.m143451C(C35427w1.m143451C(C35427w1.m143451C(c35823h.m145337b(), signatureBuildingComponents.m146532f("List", "sort(Ljava/util/Comparator;)V")), signatureBuildingComponents.m146531e("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), signatureBuildingComponents.m146531e("Double", "isInfinite()Z", "isNaN()Z")), signatureBuildingComponents.m146531e("Float", "isInfinite()Z", "isNaN()Z")), signatureBuildingComponents.m146531e("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), signatureBuildingComponents.m146531e("CharSequence", "isEmpty()Z"));
        f134170d = C35427w1.m143451C(C35427w1.m143451C(C35427w1.m143451C(C35427w1.m143451C(C35427w1.m143451C(C35427w1.m143451C(signatureBuildingComponents.m146531e("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), signatureBuildingComponents.m146532f("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), signatureBuildingComponents.m146531e("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), signatureBuildingComponents.m146531e("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), signatureBuildingComponents.m146532f("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), signatureBuildingComponents.m146532f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V")), signatureBuildingComponents.m146532f(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL, "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f134171e = C35427w1.m143451C(C35427w1.m143451C(signatureBuildingComponents.m146532f("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), signatureBuildingComponents.m146532f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V")), signatureBuildingComponents.m146532f(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL, "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        Set<String> setM145336a = c35823h.m145336a();
        String[] strArrM146528b = signatureBuildingComponents.m146528b("D");
        Set setM143451C = C35427w1.m143451C(setM145336a, signatureBuildingComponents.m146531e("Float", (String[]) Arrays.copyOf(strArrM146528b, strArrM146528b.length)));
        String[] strArrM146528b2 = signatureBuildingComponents.m146528b("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f134172f = C35427w1.m143451C(setM143451C, signatureBuildingComponents.m146531e("String", (String[]) Arrays.copyOf(strArrM146528b2, strArrM146528b2.length)));
        String[] strArrM146528b3 = signatureBuildingComponents.m146528b("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f134173g = signatureBuildingComponents.m146531e("Throwable", (String[]) Arrays.copyOf(strArrM146528b3, strArrM146528b3.length));
    }

    /* renamed from: a */
    public final Set<String> m145336a() {
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f134955a;
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BYTE;
        List listM142542Q = C35381h0.m142542Q(JvmPrimitiveType.BOOLEAN, jvmPrimitiveType, JvmPrimitiveType.DOUBLE, JvmPrimitiveType.FLOAT, jvmPrimitiveType, JvmPrimitiveType.INT, JvmPrimitiveType.LONG, JvmPrimitiveType.SHORT);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listM142542Q.iterator();
        while (it.hasNext()) {
            String strM147338b = ((JvmPrimitiveType) it.next()).getWrapperFqName().m147308g().m147338b();
            C35645f0.m144275o(strM147338b, "it.wrapperFqName.shortName().asString()");
            String[] strArrM146528b = signatureBuildingComponents.m146528b("Ljava/lang/String;");
            C35396m0.m142729s0(linkedHashSet, signatureBuildingComponents.m146531e(strM147338b, (String[]) Arrays.copyOf(strArrM146528b, strArrM146528b.length)));
        }
        return linkedHashSet;
    }

    /* renamed from: b */
    public final Set<String> m145337b() {
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f134955a;
        List<JvmPrimitiveType> listM142542Q = C35381h0.m142542Q(JvmPrimitiveType.BOOLEAN, JvmPrimitiveType.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (JvmPrimitiveType jvmPrimitiveType : listM142542Q) {
            String strM147338b = jvmPrimitiveType.getWrapperFqName().m147308g().m147338b();
            C35645f0.m144275o(strM147338b, "it.wrapperFqName.shortName().asString()");
            C35396m0.m142729s0(linkedHashSet, signatureBuildingComponents.m146531e(strM147338b, jvmPrimitiveType.getJavaKeywordName() + "Value()" + jvmPrimitiveType.getDesc()));
        }
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: c */
    public final Set<String> m145338c() {
        return f134168b;
    }

    @NotNull
    /* renamed from: d */
    public final Set<String> m145339d() {
        return f134172f;
    }

    @NotNull
    /* renamed from: e */
    public final Set<String> m145340e() {
        return f134169c;
    }

    @NotNull
    /* renamed from: f */
    public final Set<String> m145341f() {
        return f134171e;
    }

    @NotNull
    /* renamed from: g */
    public final Set<String> m145342g() {
        return f134173g;
    }

    @NotNull
    /* renamed from: h */
    public final Set<String> m145343h() {
        return f134170d;
    }

    /* renamed from: i */
    public final boolean m145344i(@NotNull C36204d fqName) {
        C35645f0.m144276p(fqName, "fqName");
        return C35645f0.m144267g(fqName, C35803h.a.f134069i) || C35803h.m145251e(fqName);
    }

    /* renamed from: j */
    public final boolean m145345j(@NotNull C36204d fqName) {
        C35645f0.m144276p(fqName, "fqName");
        if (m145344i(fqName)) {
            return true;
        }
        C36202b c36202bM145321n = C35818c.f134143a.m145321n(fqName);
        if (c36202bM145321n == null) {
            return false;
        }
        try {
            return Serializable.class.isAssignableFrom(Class.forName(c36202bM145321n.m147292b().m147303b()));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
