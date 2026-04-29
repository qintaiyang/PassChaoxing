package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.renderer.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36253b {
    /* renamed from: a */
    void mo147773a(@NotNull ParameterNameRenderingPolicy parameterNameRenderingPolicy);

    /* renamed from: b */
    boolean mo147777b();

    @NotNull
    /* renamed from: c */
    Set<C36203c> mo147780c();

    /* renamed from: d */
    boolean mo147783d();

    @NotNull
    /* renamed from: e */
    AnnotationArgumentsRenderingPolicy mo147786e();

    /* renamed from: f */
    void mo147789f(@NotNull Set<C36203c> set);

    /* renamed from: g */
    void mo147792g(@NotNull Set<? extends DescriptorRendererModifier> set);

    /* renamed from: h */
    void mo147795h(boolean z11);

    /* renamed from: i */
    void mo147798i(boolean z11);

    /* renamed from: j */
    void mo147801j(boolean z11);

    /* renamed from: k */
    void mo147804k(boolean z11);

    /* renamed from: l */
    void mo147807l(boolean z11);

    /* renamed from: m */
    void mo147810m(boolean z11);

    /* renamed from: n */
    void mo147813n(boolean z11);

    /* renamed from: o */
    void mo147816o(@NotNull RenderingFormat renderingFormat);

    /* renamed from: p */
    void mo147819p(@NotNull AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy);

    /* renamed from: q */
    void mo147822q(@NotNull InterfaceC36252a interfaceC36252a);

    /* renamed from: r */
    void mo147825r(boolean z11);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.b$a */
    public static final class a {
        /* renamed from: a */
        public static boolean m147911a(@NotNull InterfaceC36253b interfaceC36253b) {
            return interfaceC36253b.mo147786e().getIncludeAnnotationArguments();
        }

        /* renamed from: b */
        public static boolean m147912b(@NotNull InterfaceC36253b interfaceC36253b) {
            return interfaceC36253b.mo147786e().getIncludeEmptyAnnotationArguments();
        }
    }
}
