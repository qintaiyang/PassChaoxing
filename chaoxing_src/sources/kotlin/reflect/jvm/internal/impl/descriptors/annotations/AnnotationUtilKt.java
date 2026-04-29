package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36277a;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36278b;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36285i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36296t;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AnnotationUtilKt {

    /* renamed from: a */
    @NotNull
    public static final C36206f f134190a;

    /* renamed from: b */
    @NotNull
    public static final C36206f f134191b;

    /* renamed from: c */
    @NotNull
    public static final C36206f f134192c;

    /* renamed from: d */
    @NotNull
    public static final C36206f f134193d;

    /* renamed from: e */
    @NotNull
    public static final C36206f f134194e;

    static {
        C36206f c36206fM147335h = C36206f.m147335h("message");
        C35645f0.m144275o(c36206fM147335h, "identifier(\"message\")");
        f134190a = c36206fM147335h;
        C36206f c36206fM147335h2 = C36206f.m147335h("replaceWith");
        C35645f0.m144275o(c36206fM147335h2, "identifier(\"replaceWith\")");
        f134191b = c36206fM147335h2;
        C36206f c36206fM147335h3 = C36206f.m147335h("level");
        C35645f0.m144275o(c36206fM147335h3, "identifier(\"level\")");
        f134192c = c36206fM147335h3;
        C36206f c36206fM147335h4 = C36206f.m147335h("expression");
        C35645f0.m144275o(c36206fM147335h4, "identifier(\"expression\")");
        f134193d = c36206fM147335h4;
        C36206f c36206fM147335h5 = C36206f.m147335h("imports");
        C35645f0.m144275o(c36206fM147335h5, "identifier(\"imports\")");
        f134194e = c36206fM147335h5;
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC35842c m145385a(@NotNull final AbstractC35802g abstractC35802g, @NotNull String message, @NotNull String replaceWith, @NotNull String level) {
        C35645f0.m144276p(abstractC35802g, "<this>");
        C35645f0.m144276p(message, "message");
        C35645f0.m144276p(replaceWith, "replaceWith");
        C35645f0.m144276p(level, "level");
        BuiltInAnnotationDescriptor builtInAnnotationDescriptor = new BuiltInAnnotationDescriptor(abstractC35802g, C35803h.a.f134018B, C35391k1.m142631W(C35632j1.m144207a(f134193d, new C36296t(replaceWith)), C35632j1.m144207a(f134194e, new C36278b(C35381h0.m142535J(), new InterfaceC39210l<InterfaceC35855d0, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUtilKt$createDeprecatedAnnotation$replaceWithAnnotation$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final AbstractC36466d0 invoke(@NotNull InterfaceC35855d0 module) {
                C35645f0.m144276p(module, "module");
                AbstractC36484j0 abstractC36484j0M145227l = module.mo145426s().m145227l(Variance.INVARIANT, abstractC35802g.m145217W());
                C35645f0.m144275o(abstractC36484j0M145227l, "module.builtIns.getArray…ce.INVARIANT, stringType)");
                return abstractC36484j0M145227l;
            }
        }))));
        C36203c c36203c = C35803h.a.f134101y;
        Pair pairM144207a = C35632j1.m144207a(f134190a, new C36296t(message));
        Pair pairM144207a2 = C35632j1.m144207a(f134191b, new C36277a(builtInAnnotationDescriptor));
        C36206f c36206f = f134192c;
        C36202b c36202bM147291m = C36202b.m147291m(C35803h.a.f134016A);
        C35645f0.m144275o(c36202bM147291m, "topLevel(StandardNames.FqNames.deprecationLevel)");
        C36206f c36206fM147335h = C36206f.m147335h(level);
        C35645f0.m144275o(c36206fM147335h, "identifier(level)");
        return new BuiltInAnnotationDescriptor(abstractC35802g, c36203c, C35391k1.m142631W(pairM144207a, pairM144207a2, C35632j1.m144207a(c36206f, new C36285i(c36202bM147291m, c36206fM147335h))));
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC35842c m145386b(AbstractC35802g abstractC35802g, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "";
        }
        if ((i11 & 4) != 0) {
            str3 = "WARNING";
        }
        return m145385a(abstractC35802g, str, str2, str3);
    }
}
