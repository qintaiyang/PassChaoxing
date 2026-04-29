package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Map;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.C36081h;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.scilab.forge.jlatexmath.TeXFormulaSettingsParser;
import q50.InterfaceC39210l;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\npredefinedEnhancementInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedEnhancementInfoKt\n+ 2 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n+ 3 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder\n*L\n1#1,254:1\n201#1:256\n13#2:255\n207#3:257\n207#3:258\n207#3:259\n207#3:260\n207#3:261\n207#3:262\n207#3:263\n207#3:264\n207#3:265\n207#3:266\n207#3:267\n207#3:268\n207#3:269\n207#3:270\n*S KotlinDebug\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedEnhancementInfoKt\n*L\n52#1:256\n41#1:255\n53#1:257\n58#1:258\n63#1:259\n75#1:260\n80#1:261\n128#1:262\n148#1:263\n154#1:264\n160#1:265\n167#1:266\n172#1:267\n178#1:268\n184#1:269\n191#1:270\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class PredefinedEnhancementInfoKt {

    /* renamed from: a */
    @NotNull
    public static final C36077d f134869a = new C36077d(NullabilityQualifier.NULLABLE, null, false, false, 8, null);

    /* renamed from: b */
    @NotNull
    public static final C36077d f134870b;

    /* renamed from: c */
    @NotNull
    public static final C36077d f134871c;

    /* renamed from: d */
    @NotNull
    public static final Map<String, C36080g> f134872d;

    static {
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        f134870b = new C36077d(nullabilityQualifier, null, false, false, 8, null);
        f134871c = new C36077d(nullabilityQualifier, null, true, false, 8, null);
        final SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f134955a;
        final String strM146534h = signatureBuildingComponents.m146534h("Object");
        final String strM146533g = signatureBuildingComponents.m146533g("Predicate");
        final String strM146533g2 = signatureBuildingComponents.m146533g("Function");
        final String strM146533g3 = signatureBuildingComponents.m146533g("Consumer");
        final String strM146533g4 = signatureBuildingComponents.m146533g("BiFunction");
        final String strM146533g5 = signatureBuildingComponents.m146533g("BiConsumer");
        final String strM146533g6 = signatureBuildingComponents.m146533g("UnaryOperator");
        final String strM146535i = signatureBuildingComponents.m146535i("stream/Stream");
        final String strM146535i2 = signatureBuildingComponents.m146535i("Optional");
        C36081h c36081h = new C36081h();
        new C36081h.a(c36081h, signatureBuildingComponents.m146535i("Iterator")).m146416a("forEachRemaining", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$1$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146533g3, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        new C36081h.a(c36081h, signatureBuildingComponents.m146534h("Iterable")).m146416a("spliterator", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$2$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146420c(signatureBuildingComponents.m146535i("Spliterator"), PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        C36081h.a aVar = new C36081h.a(c36081h, signatureBuildingComponents.m146535i("Collection"));
        aVar.m146416a("removeIf", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$3$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146533g, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b);
                function.m146421d(JvmPrimitiveType.BOOLEAN);
            }
        });
        aVar.m146416a("stream", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$3$2
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146420c(strM146535i, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        aVar.m146416a("parallelStream", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$3$3
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146420c(strM146535i, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        new C36081h.a(c36081h, signatureBuildingComponents.m146535i("List")).m146416a("replaceAll", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$4$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146533g6, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        C36081h.a aVar2 = new C36081h.a(c36081h, signatureBuildingComponents.m146535i(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL));
        aVar2.m146416a("forEach", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146533g5, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        aVar2.m146416a("putIfAbsent", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$2
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146420c(strM146534h, PredefinedEnhancementInfoKt.f134869a);
            }
        });
        aVar2.m146416a("replace", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$3
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146420c(strM146534h, PredefinedEnhancementInfoKt.f134869a);
            }
        });
        aVar2.m146416a("replace", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$4
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146421d(JvmPrimitiveType.BOOLEAN);
            }
        });
        aVar2.m146416a("replaceAll", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$5
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146533g4, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        aVar2.m146416a("compute", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$6
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146419b(strM146533g4, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134869a, PredefinedEnhancementInfoKt.f134869a);
                function.m146420c(strM146534h, PredefinedEnhancementInfoKt.f134869a);
            }
        });
        aVar2.m146416a("computeIfAbsent", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$7
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146419b(strM146533g2, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b);
                function.m146420c(strM146534h, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        aVar2.m146416a("computeIfPresent", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$8
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146419b(strM146533g4, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134871c, PredefinedEnhancementInfoKt.f134869a);
                function.m146420c(strM146534h, PredefinedEnhancementInfoKt.f134869a);
            }
        });
        aVar2.m146416a("merge", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5$9
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134871c);
                function.m146419b(strM146533g4, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134871c, PredefinedEnhancementInfoKt.f134871c, PredefinedEnhancementInfoKt.f134869a);
                function.m146420c(strM146534h, PredefinedEnhancementInfoKt.f134869a);
            }
        });
        C36081h.a aVar3 = new C36081h.a(c36081h, strM146535i2);
        aVar3.m146416a("empty", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146420c(strM146535i2, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134871c);
            }
        });
        aVar3.m146416a(MapBundleKey.MapObjKey.OBJ_OFFSET, new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6$2
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134871c);
                function.m146420c(strM146535i2, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134871c);
            }
        });
        aVar3.m146416a("ofNullable", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6$3
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134869a);
                function.m146420c(strM146535i2, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134871c);
            }
        });
        aVar3.m146416a(C40592d.f148095f, new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6$4
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146420c(strM146534h, PredefinedEnhancementInfoKt.f134871c);
            }
        });
        aVar3.m146416a("ifPresent", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6$5
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146533g3, PredefinedEnhancementInfoKt.f134870b, PredefinedEnhancementInfoKt.f134871c);
            }
        });
        new C36081h.a(c36081h, signatureBuildingComponents.m146534h("ref/Reference")).m146416a(C40592d.f148095f, new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$7$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146420c(strM146534h, PredefinedEnhancementInfoKt.f134869a);
            }
        });
        new C36081h.a(c36081h, strM146533g).m146416a("test", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$8$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146421d(JvmPrimitiveType.BOOLEAN);
            }
        });
        new C36081h.a(c36081h, signatureBuildingComponents.m146533g("BiPredicate")).m146416a("test", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$9$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146421d(JvmPrimitiveType.BOOLEAN);
            }
        });
        new C36081h.a(c36081h, strM146533g3).m146416a("accept", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$10$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        new C36081h.a(c36081h, strM146533g5).m146416a("accept", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$11$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        new C36081h.a(c36081h, strM146533g2).m146416a("apply", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$12$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146420c(strM146534h, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        new C36081h.a(c36081h, strM146533g4).m146416a("apply", new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$13$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146419b(strM146534h, PredefinedEnhancementInfoKt.f134870b);
                function.m146420c(strM146534h, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        new C36081h.a(c36081h, signatureBuildingComponents.m146533g("Supplier")).m146416a(C40592d.f148095f, new InterfaceC39210l<C36081h.a.C42257a, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$14$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(C36081h.a.C42257a c42257a) {
                invoke2(c42257a);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C36081h.a.C42257a function) {
                C35645f0.m144276p(function, "$this$function");
                function.m146420c(strM146534h, PredefinedEnhancementInfoKt.f134870b);
            }
        });
        f134872d = c36081h.m146415b();
    }

    @NotNull
    /* renamed from: d */
    public static final Map<String, C36080g> m146368d() {
        return f134872d;
    }
}
