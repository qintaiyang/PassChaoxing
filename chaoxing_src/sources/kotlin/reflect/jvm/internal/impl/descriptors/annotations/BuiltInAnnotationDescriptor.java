package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BuiltInAnnotationDescriptor implements InterfaceC35842c {

    /* renamed from: a */
    @NotNull
    public final AbstractC35802g f134195a;

    /* renamed from: b */
    @NotNull
    public final C36203c f134196b;

    /* renamed from: c */
    @NotNull
    public final Map<C36206f, AbstractC36283g<?>> f134197c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC35477f0 f134198d;

    /* JADX WARN: Multi-variable type inference failed */
    public BuiltInAnnotationDescriptor(@NotNull AbstractC35802g builtIns, @NotNull C36203c fqName, @NotNull Map<C36206f, ? extends AbstractC36283g<?>> allValueArguments) {
        C35645f0.m144276p(builtIns, "builtIns");
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(allValueArguments, "allValueArguments");
        this.f134195a = builtIns;
        this.f134196b = fqName;
        this.f134197c = allValueArguments;
        this.f134198d = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<AbstractC36484j0>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor$type$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final AbstractC36484j0 invoke() {
                return this.this$0.f134195a.m145230o(this.this$0.mo145389d()).mo145407u();
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    /* renamed from: a */
    public Map<C36206f, AbstractC36283g<?>> mo145388a() {
        return this.f134197c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    /* renamed from: d */
    public C36203c mo145389d() {
        return this.f134196b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    public InterfaceC35957t0 getSource() {
        InterfaceC35957t0 NO_SOURCE = InterfaceC35957t0.f134543a;
        C35645f0.m144275o(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    public AbstractC36466d0 getType() {
        Object value = this.f134198d.getValue();
        C35645f0.m144275o(value, "<get-type>(...)");
        return (AbstractC36466d0) value;
    }
}
