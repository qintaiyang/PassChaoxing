package kotlin.reflect.jvm.internal.impl.load.java.components;

import com.chaoxing.mobile.note.dao.C17340l;
import h60.InterfaceC33560b;
import h60.InterfaceC33574m;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35396m0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36278b;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36285i;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJavaAnnotationMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaAnnotationMapper.kt\norg/jetbrains/kotlin/load/java/components/JavaAnnotationTargetMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n800#2,11:183\n1360#2:194\n1446#2,5:195\n1549#2:200\n1620#2,3:201\n*S KotlinDebug\n*F\n+ 1 JavaAnnotationMapper.kt\norg/jetbrains/kotlin/load/java/components/JavaAnnotationTargetMapper\n*L\n153#1:183,11\n154#1:194\n154#1:195,5\n155#1:200\n155#1:201,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class JavaAnnotationTargetMapper {

    /* renamed from: a */
    @NotNull
    public static final JavaAnnotationTargetMapper f134605a = new JavaAnnotationTargetMapper();

    /* renamed from: b */
    @NotNull
    public static final Map<String, EnumSet<KotlinTarget>> f134606b = C35391k1.m142631W(C35632j1.m144207a("PACKAGE", EnumSet.noneOf(KotlinTarget.class)), C35632j1.m144207a(C17340l.f61902g, EnumSet.of(KotlinTarget.CLASS, KotlinTarget.FILE)), C35632j1.m144207a("ANNOTATION_TYPE", EnumSet.of(KotlinTarget.ANNOTATION_CLASS)), C35632j1.m144207a("TYPE_PARAMETER", EnumSet.of(KotlinTarget.TYPE_PARAMETER)), C35632j1.m144207a("FIELD", EnumSet.of(KotlinTarget.FIELD)), C35632j1.m144207a("LOCAL_VARIABLE", EnumSet.of(KotlinTarget.LOCAL_VARIABLE)), C35632j1.m144207a("PARAMETER", EnumSet.of(KotlinTarget.VALUE_PARAMETER)), C35632j1.m144207a("CONSTRUCTOR", EnumSet.of(KotlinTarget.CONSTRUCTOR)), C35632j1.m144207a("METHOD", EnumSet.of(KotlinTarget.FUNCTION, KotlinTarget.PROPERTY_GETTER, KotlinTarget.PROPERTY_SETTER)), C35632j1.m144207a("TYPE_USE", EnumSet.of(KotlinTarget.TYPE)));

    /* renamed from: c */
    @NotNull
    public static final Map<String, KotlinRetention> f134607c = C35391k1.m142631W(C35632j1.m144207a("RUNTIME", KotlinRetention.RUNTIME), C35632j1.m144207a("CLASS", KotlinRetention.BINARY), C35632j1.m144207a("SOURCE", KotlinRetention.SOURCE));

    @Nullable
    /* renamed from: a */
    public final AbstractC36283g<?> m145957a(@Nullable InterfaceC33560b interfaceC33560b) {
        InterfaceC33574m interfaceC33574m = interfaceC33560b instanceof InterfaceC33574m ? (InterfaceC33574m) interfaceC33560b : null;
        if (interfaceC33574m != null) {
            Map<String, KotlinRetention> map = f134607c;
            C36206f c36206fMo135873d = interfaceC33574m.mo135873d();
            KotlinRetention kotlinRetention = map.get(c36206fMo135873d != null ? c36206fMo135873d.m147338b() : null);
            if (kotlinRetention != null) {
                C36202b c36202bM147291m = C36202b.m147291m(C35803h.a.f134036K);
                C35645f0.m144275o(c36202bM147291m, "topLevel(StandardNames.F…ames.annotationRetention)");
                C36206f c36206fM147335h = C36206f.m147335h(kotlinRetention.name());
                C35645f0.m144275o(c36206fM147335h, "identifier(retention.name)");
                return new C36285i(c36202bM147291m, c36206fM147335h);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public final Set<KotlinTarget> m145958b(@Nullable String str) {
        EnumSet<KotlinTarget> enumSet = f134606b.get(str);
        return enumSet != null ? enumSet : C35424v1.m143436k();
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC36283g<?> m145959c(@NotNull List<? extends InterfaceC33560b> arguments) {
        C35645f0.m144276p(arguments, "arguments");
        ArrayList<InterfaceC33574m> arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof InterfaceC33574m) {
                arrayList.add(obj);
            }
        }
        ArrayList<KotlinTarget> arrayList2 = new ArrayList();
        for (InterfaceC33574m interfaceC33574m : arrayList) {
            JavaAnnotationTargetMapper javaAnnotationTargetMapper = f134605a;
            C36206f c36206fMo135873d = interfaceC33574m.mo135873d();
            C35396m0.m142729s0(arrayList2, javaAnnotationTargetMapper.m145958b(c36206fMo135873d != null ? c36206fMo135873d.m147338b() : null));
        }
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList2, 10));
        for (KotlinTarget kotlinTarget : arrayList2) {
            C36202b c36202bM147291m = C36202b.m147291m(C35803h.a.f134034J);
            C35645f0.m144275o(c36202bM147291m, "topLevel(StandardNames.FqNames.annotationTarget)");
            C36206f c36206fM147335h = C36206f.m147335h(kotlinTarget.name());
            C35645f0.m144275o(c36206fM147335h, "identifier(kotlinTarget.name)");
            arrayList3.add(new C36285i(c36202bM147291m, c36206fM147335h));
        }
        return new C36278b(arrayList3, new InterfaceC39210l<InterfaceC35855d0, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationTargetMapper$mapJavaTargetArguments$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final AbstractC36466d0 invoke(@NotNull InterfaceC35855d0 module) {
                C35645f0.m144276p(module, "module");
                InterfaceC35850b1 interfaceC35850b1M145961b = C35984a.m145961b(C35985b.f134618a.m145973d(), module.mo145426s().m145230o(C35803h.a.f134030H));
                AbstractC36466d0 type = interfaceC35850b1M145961b != null ? interfaceC35850b1M145961b.getType() : null;
                return type == null ? C40218h.m163386d(ErrorTypeKind.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]) : type;
            }
        });
    }
}
