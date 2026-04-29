package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSignatureBuildingComponents.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponents\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,39:1\n11335#2:40\n11670#2,3:41\n11670#2,3:46\n37#3,2:44\n*S KotlinDebug\n*F\n+ 1 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponents\n*L\n20#1:40\n20#1:41,3\n25#1:46,3\n20#1:44,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SignatureBuildingComponents {

    /* renamed from: a */
    @NotNull
    public static final SignatureBuildingComponents f134955a = new SignatureBuildingComponents();

    @NotNull
    /* renamed from: b */
    public final String[] m146528b(@NotNull String... signatures) {
        C35645f0.m144276p(signatures, "signatures");
        ArrayList arrayList = new ArrayList(signatures.length);
        for (String str : signatures) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @NotNull
    /* renamed from: d */
    public final Set<String> m146530d(@NotNull String internalName, @NotNull String... signatures) {
        C35645f0.m144276p(internalName, "internalName");
        C35645f0.m144276p(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + '.' + str);
        }
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: e */
    public final Set<String> m146531e(@NotNull String name, @NotNull String... signatures) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(signatures, "signatures");
        return m146530d(m146534h(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    @NotNull
    /* renamed from: f */
    public final Set<String> m146532f(@NotNull String name, @NotNull String... signatures) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(signatures, "signatures");
        return m146530d(m146535i(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    @NotNull
    /* renamed from: g */
    public final String m146533g(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        return "java/util/function/" + name;
    }

    @NotNull
    /* renamed from: h */
    public final String m146534h(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        return "java/lang/" + name;
    }

    @NotNull
    /* renamed from: i */
    public final String m146535i(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        return "java/util/" + name;
    }

    @NotNull
    /* renamed from: j */
    public final String m146536j(@NotNull String name, @NotNull List<String> parameters, @NotNull String ret) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(parameters, "parameters");
        C35645f0.m144276p(ret, "ret");
        return name + '(' + C35411r0.m143370r3(parameters, "", null, null, 0, null, new InterfaceC39210l<String, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents$jvmDescriptor$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final CharSequence invoke(@NotNull String it) {
                C35645f0.m144276p(it, "it");
                return SignatureBuildingComponents.f134955a.m146529c(it);
            }
        }, 30, null) + ')' + m146529c(ret);
    }

    @NotNull
    /* renamed from: k */
    public final String m146537k(@NotNull String internalName, @NotNull String jvmDescriptor) {
        C35645f0.m144276p(internalName, "internalName");
        C35645f0.m144276p(jvmDescriptor, "jvmDescriptor");
        return internalName + '.' + jvmDescriptor;
    }

    /* renamed from: c */
    public final String m146529c(String str) {
        if (str.length() > 1) {
            return 'L' + str + ';';
        }
        return str;
    }
}
