package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.scilab.forge.jlatexmath.TeXFormulaSettingsParser;
import uz.C40592d;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSpecialGenericSignatures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialGenericSignatures.kt\norg/jetbrains/kotlin/load/java/SpecialGenericSignatures\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,146:1\n1549#2:147\n1620#2,3:148\n1549#2:151\n1620#2,3:152\n1549#2:155\n1620#2,3:156\n1238#2,4:162\n1549#2:166\n1620#2,3:167\n1549#2:170\n1620#2,3:171\n1238#2,4:177\n1549#2:181\n1620#2,3:182\n1549#2:185\n1620#2,3:186\n1208#2,2:189\n1238#2,4:191\n13#3:159\n13#3:174\n457#4:160\n403#4:161\n457#4:175\n403#4:176\n*S KotlinDebug\n*F\n+ 1 SpecialGenericSignatures.kt\norg/jetbrains/kotlin/load/java/SpecialGenericSignatures\n*L\n54#1:147\n54#1:148,3\n56#1:151\n56#1:152,3\n57#1:155\n57#1:156,3\n95#1:162,4\n101#1:166\n101#1:167,3\n102#1:170\n102#1:171,3\n126#1:177,4\n128#1:181\n128#1:182,3\n132#1:185\n132#1:186,3\n133#1:189,2\n133#1:191,4\n60#1:159\n111#1:174\n95#1:160\n95#1:161\n126#1:175\n126#1:176\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SpecialGenericSignatures {

    /* renamed from: a */
    @NotNull
    public static final C35980a f134570a = new C35980a(null);

    /* renamed from: b */
    @NotNull
    public static final List<C35980a.a> f134571b;

    /* renamed from: c */
    @NotNull
    public static final List<String> f134572c;

    /* renamed from: d */
    @NotNull
    public static final List<String> f134573d;

    /* renamed from: e */
    @NotNull
    public static final Map<C35980a.a, TypeSafeBarrierDescription> f134574e;

    /* renamed from: f */
    @NotNull
    public static final Map<String, TypeSafeBarrierDescription> f134575f;

    /* renamed from: g */
    @NotNull
    public static final Set<C36206f> f134576g;

    /* renamed from: h */
    @NotNull
    public static final Set<String> f134577h;

    /* renamed from: i */
    @NotNull
    public static final C35980a.a f134578i;

    /* renamed from: j */
    @NotNull
    public static final Map<C35980a.a, C36206f> f134579j;

    /* renamed from: k */
    @NotNull
    public static final Map<String, C36206f> f134580k;

    /* renamed from: l */
    @NotNull
    public static final List<C36206f> f134581l;

    /* renamed from: m */
    @NotNull
    public static final Map<C36206f, C36206f> f134582m;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TypeSafeBarrierDescription {

        @Nullable
        private final Object defaultValue;
        public static final TypeSafeBarrierDescription NULL = new TypeSafeBarrierDescription("NULL", 0, null);
        public static final TypeSafeBarrierDescription INDEX = new TypeSafeBarrierDescription("INDEX", 1, -1);
        public static final TypeSafeBarrierDescription FALSE = new TypeSafeBarrierDescription("FALSE", 2, Boolean.FALSE);
        public static final TypeSafeBarrierDescription MAP_GET_OR_DEFAULT = new MAP_GET_OR_DEFAULT("MAP_GET_OR_DEFAULT", 3);
        private static final /* synthetic */ TypeSafeBarrierDescription[] $VALUES = $values();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class MAP_GET_OR_DEFAULT extends TypeSafeBarrierDescription {
            /* JADX WARN: Illegal instructions before constructor call */
            public MAP_GET_OR_DEFAULT(String str, int i11) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                super(str, i11, defaultConstructorMarker, defaultConstructorMarker);
            }
        }

        private static final /* synthetic */ TypeSafeBarrierDescription[] $values() {
            return new TypeSafeBarrierDescription[]{NULL, INDEX, FALSE, MAP_GET_OR_DEFAULT};
        }

        public /* synthetic */ TypeSafeBarrierDescription(String str, int i11, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i11, obj);
        }

        private TypeSafeBarrierDescription(String str, int i11, Object obj) {
            this.defaultValue = obj;
        }

        public static TypeSafeBarrierDescription valueOf(String str) {
            return (TypeSafeBarrierDescription) Enum.valueOf(TypeSafeBarrierDescription.class, str);
        }

        public static TypeSafeBarrierDescription[] values() {
            return (TypeSafeBarrierDescription[]) $VALUES.clone();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures$a */
    public static final class C35980a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures$a$a */
        public static final class a {

            /* renamed from: a */
            @NotNull
            public final C36206f f134583a;

            /* renamed from: b */
            @NotNull
            public final String f134584b;

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return C35645f0.m144267g(this.f134583a, aVar.f134583a) && C35645f0.m144267g(this.f134584b, aVar.f134584b);
            }

            public a(@NotNull C36206f name, @NotNull String signature) {
                C35645f0.m144276p(name, "name");
                C35645f0.m144276p(signature, "signature");
                this.f134583a = name;
                this.f134584b = signature;
            }

            @NotNull
            /* renamed from: a */
            public final C36206f m145936a() {
                return this.f134583a;
            }

            @NotNull
            /* renamed from: b */
            public final String m145937b() {
                return this.f134584b;
            }

            public int hashCode() {
                return (this.f134583a.hashCode() * 31) + this.f134584b.hashCode();
            }

            @NotNull
            public String toString() {
                return "NameAndSignature(name=" + this.f134583a + ", signature=" + this.f134584b + ')';
            }
        }

        public /* synthetic */ C35980a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35980a() {
        }

        @Nullable
        /* renamed from: b */
        public final C36206f m145924b(@NotNull C36206f name) {
            C35645f0.m144276p(name, "name");
            return m145928f().get(name);
        }

        /* renamed from: k */
        public final boolean m145933k(@NotNull C36206f c36206f) {
            C35645f0.m144276p(c36206f, "<this>");
            return m145929g().contains(c36206f);
        }

        @NotNull
        /* renamed from: l */
        public final SpecialSignatureInfo m145934l(@NotNull String builtinSignature) {
            C35645f0.m144276p(builtinSignature, "builtinSignature");
            return m145925c().contains(builtinSignature) ? SpecialSignatureInfo.ONE_COLLECTION_PARAMETER : ((TypeSafeBarrierDescription) C35391k1.m142618K(m145931i(), builtinSignature)) == TypeSafeBarrierDescription.NULL ? SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC : SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC;
        }

        /* renamed from: m */
        public final a m145935m(String str, String str2, String str3, String str4) {
            C36206f c36206fM147335h = C36206f.m147335h(str2);
            C35645f0.m144275o(c36206fM147335h, "identifier(name)");
            return new a(c36206fM147335h, SignatureBuildingComponents.f134955a.m146537k(str, str2 + '(' + str3 + ')' + str4));
        }

        @NotNull
        /* renamed from: c */
        public final List<String> m145925c() {
            return SpecialGenericSignatures.f134572c;
        }

        @NotNull
        /* renamed from: d */
        public final Set<C36206f> m145926d() {
            return SpecialGenericSignatures.f134576g;
        }

        @NotNull
        /* renamed from: e */
        public final Set<String> m145927e() {
            return SpecialGenericSignatures.f134577h;
        }

        @NotNull
        /* renamed from: f */
        public final Map<C36206f, C36206f> m145928f() {
            return SpecialGenericSignatures.f134582m;
        }

        @NotNull
        /* renamed from: g */
        public final List<C36206f> m145929g() {
            return SpecialGenericSignatures.f134581l;
        }

        @NotNull
        /* renamed from: h */
        public final a m145930h() {
            return SpecialGenericSignatures.f134578i;
        }

        @NotNull
        /* renamed from: i */
        public final Map<String, TypeSafeBarrierDescription> m145931i() {
            return SpecialGenericSignatures.f134575f;
        }

        @NotNull
        /* renamed from: j */
        public final Map<String, C36206f> m145932j() {
            return SpecialGenericSignatures.f134580k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SpecialSignatureInfo {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC(null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);

        private final boolean isObjectReplacedWithTypeParameter;

        @Nullable
        private final String valueParametersSignature;

        SpecialSignatureInfo(String str, boolean z11) {
            this.valueParametersSignature = str;
            this.isObjectReplacedWithTypeParameter = z11;
        }
    }

    static {
        Set<String> setM143446u = C35424v1.m143446u("containsAll", "removeAll", "retainAll");
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(setM143446u, 10));
        for (String str : setM143446u) {
            C35980a c35980a = f134570a;
            String desc = JvmPrimitiveType.BOOLEAN.getDesc();
            C35645f0.m144275o(desc, "BOOLEAN.desc");
            arrayList.add(c35980a.m145935m("java/util/Collection", str, "Ljava/util/Collection;", desc));
        }
        f134571b = arrayList;
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C35980a.a) it.next()).m145937b());
        }
        f134572c = arrayList3;
        List<C35980a.a> list = f134571b;
        ArrayList arrayList4 = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((C35980a.a) it2.next()).m145936a().m147338b());
        }
        f134573d = arrayList4;
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f134955a;
        C35980a c35980a2 = f134570a;
        String strM146535i = signatureBuildingComponents.m146535i("Collection");
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BOOLEAN;
        String desc2 = jvmPrimitiveType.getDesc();
        C35645f0.m144275o(desc2, "BOOLEAN.desc");
        C35980a.a aVarM145935m = c35980a2.m145935m(strM146535i, "contains", "Ljava/lang/Object;", desc2);
        TypeSafeBarrierDescription typeSafeBarrierDescription = TypeSafeBarrierDescription.FALSE;
        Pair pairM144207a = C35632j1.m144207a(aVarM145935m, typeSafeBarrierDescription);
        String strM146535i2 = signatureBuildingComponents.m146535i("Collection");
        String desc3 = jvmPrimitiveType.getDesc();
        C35645f0.m144275o(desc3, "BOOLEAN.desc");
        Pair pairM144207a2 = C35632j1.m144207a(c35980a2.m145935m(strM146535i2, "remove", "Ljava/lang/Object;", desc3), typeSafeBarrierDescription);
        String strM146535i3 = signatureBuildingComponents.m146535i(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL);
        String desc4 = jvmPrimitiveType.getDesc();
        C35645f0.m144275o(desc4, "BOOLEAN.desc");
        Pair pairM144207a3 = C35632j1.m144207a(c35980a2.m145935m(strM146535i3, "containsKey", "Ljava/lang/Object;", desc4), typeSafeBarrierDescription);
        String strM146535i4 = signatureBuildingComponents.m146535i(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL);
        String desc5 = jvmPrimitiveType.getDesc();
        C35645f0.m144275o(desc5, "BOOLEAN.desc");
        Pair pairM144207a4 = C35632j1.m144207a(c35980a2.m145935m(strM146535i4, "containsValue", "Ljava/lang/Object;", desc5), typeSafeBarrierDescription);
        String strM146535i5 = signatureBuildingComponents.m146535i(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL);
        String desc6 = jvmPrimitiveType.getDesc();
        C35645f0.m144275o(desc6, "BOOLEAN.desc");
        Pair pairM144207a5 = C35632j1.m144207a(c35980a2.m145935m(strM146535i5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", desc6), typeSafeBarrierDescription);
        Pair pairM144207a6 = C35632j1.m144207a(c35980a2.m145935m(signatureBuildingComponents.m146535i(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT);
        C35980a.a aVarM145935m2 = c35980a2.m145935m(signatureBuildingComponents.m146535i(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL), C40592d.f148095f, "Ljava/lang/Object;", "Ljava/lang/Object;");
        TypeSafeBarrierDescription typeSafeBarrierDescription2 = TypeSafeBarrierDescription.NULL;
        Pair pairM144207a7 = C35632j1.m144207a(aVarM145935m2, typeSafeBarrierDescription2);
        Pair pairM144207a8 = C35632j1.m144207a(c35980a2.m145935m(signatureBuildingComponents.m146535i(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), typeSafeBarrierDescription2);
        String strM146535i6 = signatureBuildingComponents.m146535i("List");
        JvmPrimitiveType jvmPrimitiveType2 = JvmPrimitiveType.INT;
        String desc7 = jvmPrimitiveType2.getDesc();
        C35645f0.m144275o(desc7, "INT.desc");
        C35980a.a aVarM145935m3 = c35980a2.m145935m(strM146535i6, "indexOf", "Ljava/lang/Object;", desc7);
        TypeSafeBarrierDescription typeSafeBarrierDescription3 = TypeSafeBarrierDescription.INDEX;
        Pair pairM144207a9 = C35632j1.m144207a(aVarM145935m3, typeSafeBarrierDescription3);
        String strM146535i7 = signatureBuildingComponents.m146535i("List");
        String desc8 = jvmPrimitiveType2.getDesc();
        C35645f0.m144275o(desc8, "INT.desc");
        Map<C35980a.a, TypeSafeBarrierDescription> mapM142631W = C35391k1.m142631W(pairM144207a, pairM144207a2, pairM144207a3, pairM144207a4, pairM144207a5, pairM144207a6, pairM144207a7, pairM144207a8, pairM144207a9, C35632j1.m144207a(c35980a2.m145935m(strM146535i7, "lastIndexOf", "Ljava/lang/Object;", desc8), typeSafeBarrierDescription3));
        f134574e = mapM142631W;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C35388j1.m142584j(mapM142631W.size()));
        Iterator<T> it3 = mapM142631W.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            linkedHashMap.put(((C35980a.a) entry.getKey()).m145937b(), entry.getValue());
        }
        f134575f = linkedHashMap;
        Set setM143451C = C35427w1.m143451C(f134574e.keySet(), f134571b);
        ArrayList arrayList5 = new ArrayList(C35384i0.m142570d0(setM143451C, 10));
        Iterator it4 = setM143451C.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((C35980a.a) it4.next()).m145936a());
        }
        f134576g = C35411r0.m143313f6(arrayList5);
        ArrayList arrayList6 = new ArrayList(C35384i0.m142570d0(setM143451C, 10));
        Iterator it5 = setM143451C.iterator();
        while (it5.hasNext()) {
            arrayList6.add(((C35980a.a) it5.next()).m145937b());
        }
        f134577h = C35411r0.m143313f6(arrayList6);
        C35980a c35980a3 = f134570a;
        JvmPrimitiveType jvmPrimitiveType3 = JvmPrimitiveType.INT;
        String desc9 = jvmPrimitiveType3.getDesc();
        C35645f0.m144275o(desc9, "INT.desc");
        C35980a.a aVarM145935m4 = c35980a3.m145935m("java/util/List", "removeAt", desc9, "Ljava/lang/Object;");
        f134578i = aVarM145935m4;
        SignatureBuildingComponents signatureBuildingComponents2 = SignatureBuildingComponents.f134955a;
        String strM146534h = signatureBuildingComponents2.m146534h("Number");
        String desc10 = JvmPrimitiveType.BYTE.getDesc();
        C35645f0.m144275o(desc10, "BYTE.desc");
        Pair pairM144207a10 = C35632j1.m144207a(c35980a3.m145935m(strM146534h, "toByte", "", desc10), C36206f.m147335h("byteValue"));
        String strM146534h2 = signatureBuildingComponents2.m146534h("Number");
        String desc11 = JvmPrimitiveType.SHORT.getDesc();
        C35645f0.m144275o(desc11, "SHORT.desc");
        Pair pairM144207a11 = C35632j1.m144207a(c35980a3.m145935m(strM146534h2, "toShort", "", desc11), C36206f.m147335h("shortValue"));
        String strM146534h3 = signatureBuildingComponents2.m146534h("Number");
        String desc12 = jvmPrimitiveType3.getDesc();
        C35645f0.m144275o(desc12, "INT.desc");
        Pair pairM144207a12 = C35632j1.m144207a(c35980a3.m145935m(strM146534h3, "toInt", "", desc12), C36206f.m147335h("intValue"));
        String strM146534h4 = signatureBuildingComponents2.m146534h("Number");
        String desc13 = JvmPrimitiveType.LONG.getDesc();
        C35645f0.m144275o(desc13, "LONG.desc");
        Pair pairM144207a13 = C35632j1.m144207a(c35980a3.m145935m(strM146534h4, "toLong", "", desc13), C36206f.m147335h("longValue"));
        String strM146534h5 = signatureBuildingComponents2.m146534h("Number");
        String desc14 = JvmPrimitiveType.FLOAT.getDesc();
        C35645f0.m144275o(desc14, "FLOAT.desc");
        Pair pairM144207a14 = C35632j1.m144207a(c35980a3.m145935m(strM146534h5, "toFloat", "", desc14), C36206f.m147335h("floatValue"));
        String strM146534h6 = signatureBuildingComponents2.m146534h("Number");
        String desc15 = JvmPrimitiveType.DOUBLE.getDesc();
        C35645f0.m144275o(desc15, "DOUBLE.desc");
        Pair pairM144207a15 = C35632j1.m144207a(c35980a3.m145935m(strM146534h6, "toDouble", "", desc15), C36206f.m147335h("doubleValue"));
        Pair pairM144207a16 = C35632j1.m144207a(aVarM145935m4, C36206f.m147335h("remove"));
        String strM146534h7 = signatureBuildingComponents2.m146534h("CharSequence");
        String desc16 = jvmPrimitiveType3.getDesc();
        C35645f0.m144275o(desc16, "INT.desc");
        String desc17 = JvmPrimitiveType.CHAR.getDesc();
        C35645f0.m144275o(desc17, "CHAR.desc");
        Map<C35980a.a, C36206f> mapM142631W2 = C35391k1.m142631W(pairM144207a10, pairM144207a11, pairM144207a12, pairM144207a13, pairM144207a14, pairM144207a15, pairM144207a16, C35632j1.m144207a(c35980a3.m145935m(strM146534h7, C40592d.f148095f, desc16, desc17), C36206f.m147335h("charAt")));
        f134579j = mapM142631W2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C35388j1.m142584j(mapM142631W2.size()));
        Iterator<T> it6 = mapM142631W2.entrySet().iterator();
        while (it6.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it6.next();
            linkedHashMap2.put(((C35980a.a) entry2.getKey()).m145937b(), entry2.getValue());
        }
        f134580k = linkedHashMap2;
        Set<C35980a.a> setKeySet = f134579j.keySet();
        ArrayList arrayList7 = new ArrayList(C35384i0.m142570d0(setKeySet, 10));
        Iterator<T> it7 = setKeySet.iterator();
        while (it7.hasNext()) {
            arrayList7.add(((C35980a.a) it7.next()).m145936a());
        }
        f134581l = arrayList7;
        Set<Map.Entry<C35980a.a, C36206f>> setEntrySet = f134579j.entrySet();
        ArrayList<Pair> arrayList8 = new ArrayList(C35384i0.m142570d0(setEntrySet, 10));
        Iterator<T> it8 = setEntrySet.iterator();
        while (it8.hasNext()) {
            Map.Entry entry3 = (Map.Entry) it8.next();
            arrayList8.add(new Pair(((C35980a.a) entry3.getKey()).m145936a(), entry3.getValue()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(arrayList8, 10)), 16));
        for (Pair pair : arrayList8) {
            linkedHashMap3.put((C36206f) pair.getSecond(), (C36206f) pair.getFirst());
        }
        f134582m = linkedHashMap3;
    }
}
