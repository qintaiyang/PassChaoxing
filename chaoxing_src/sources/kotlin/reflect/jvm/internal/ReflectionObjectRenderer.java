package kotlin.reflect.jvm.internal;

import com.alibaba.android.arouter.utils.C3734b;
import io.noties.markwon.ext.latex.C34207e;
import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ReflectionObjectRenderer {

    /* renamed from: a */
    @NotNull
    public static final ReflectionObjectRenderer f133901a = new ReflectionObjectRenderer();

    /* renamed from: b */
    @NotNull
    public static final DescriptorRenderer f133902b = DescriptorRenderer.f135539g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$a */
    public /* synthetic */ class C35769a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f133903a;

        static {
            int[] iArr = new int[KParameter.Kind.values().length];
            try {
                iArr[KParameter.Kind.EXTENSION_RECEIVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KParameter.Kind.INSTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KParameter.Kind.VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f133903a = iArr;
        }
    }

    /* renamed from: a */
    public final void m145060a(StringBuilder sb2, InterfaceC35926r0 interfaceC35926r0) {
        if (interfaceC35926r0 != null) {
            AbstractC36466d0 type = interfaceC35926r0.getType();
            C35645f0.m144275o(type, "receiver.type");
            sb2.append(m145067h(type));
            sb2.append(C3734b.f7400h);
        }
    }

    /* renamed from: c */
    public final String m145062c(InterfaceC35834a interfaceC35834a) {
        if (interfaceC35834a instanceof InterfaceC35920o0) {
            return m145066g((InterfaceC35920o0) interfaceC35834a);
        }
        if (interfaceC35834a instanceof InterfaceC35962w) {
            return m145063d((InterfaceC35962w) interfaceC35834a);
        }
        throw new IllegalStateException(("Illegal callable: " + interfaceC35834a).toString());
    }

    @NotNull
    /* renamed from: d */
    public final String m145063d(@NotNull InterfaceC35962w descriptor) {
        C35645f0.m144276p(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fun ");
        ReflectionObjectRenderer reflectionObjectRenderer = f133901a;
        reflectionObjectRenderer.m145061b(sb2, descriptor);
        DescriptorRenderer descriptorRenderer = f133902b;
        C36206f name = descriptor.getName();
        C35645f0.m144275o(name, "descriptor.name");
        sb2.append(descriptorRenderer.mo147687x(name, true));
        List<InterfaceC35850b1> listMo145382g = descriptor.mo145382g();
        C35645f0.m144275o(listMo145382g, "descriptor.valueParameters");
        C35411r0.m143360p3(listMo145382g, sb2, ", ", "(", ")", 0, null, new InterfaceC39210l<InterfaceC35850b1, CharSequence>() { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$renderFunction$1$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final CharSequence invoke(InterfaceC35850b1 interfaceC35850b1) {
                ReflectionObjectRenderer reflectionObjectRenderer2 = ReflectionObjectRenderer.f133901a;
                AbstractC36466d0 type = interfaceC35850b1.getType();
                C35645f0.m144275o(type, "it.type");
                return reflectionObjectRenderer2.m145067h(type);
            }
        }, 48, null);
        sb2.append(": ");
        AbstractC36466d0 returnType = descriptor.getReturnType();
        C35645f0.m144273m(returnType);
        sb2.append(reflectionObjectRenderer.m145067h(returnType));
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @NotNull
    /* renamed from: e */
    public final String m145064e(@NotNull InterfaceC35962w invoke) {
        C35645f0.m144276p(invoke, "invoke");
        StringBuilder sb2 = new StringBuilder();
        ReflectionObjectRenderer reflectionObjectRenderer = f133901a;
        reflectionObjectRenderer.m145061b(sb2, invoke);
        List<InterfaceC35850b1> listMo145382g = invoke.mo145382g();
        C35645f0.m144275o(listMo145382g, "invoke.valueParameters");
        C35411r0.m143360p3(listMo145382g, sb2, ", ", "(", ")", 0, null, new InterfaceC39210l<InterfaceC35850b1, CharSequence>() { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$renderLambda$1$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final CharSequence invoke(InterfaceC35850b1 interfaceC35850b1) {
                ReflectionObjectRenderer reflectionObjectRenderer2 = ReflectionObjectRenderer.f133901a;
                AbstractC36466d0 type = interfaceC35850b1.getType();
                C35645f0.m144275o(type, "it.type");
                return reflectionObjectRenderer2.m145067h(type);
            }
        }, 48, null);
        sb2.append(" -> ");
        AbstractC36466d0 returnType = invoke.getReturnType();
        C35645f0.m144273m(returnType);
        sb2.append(reflectionObjectRenderer.m145067h(returnType));
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @NotNull
    /* renamed from: f */
    public final String m145065f(@NotNull KParameterImpl parameter) {
        C35645f0.m144276p(parameter, "parameter");
        StringBuilder sb2 = new StringBuilder();
        int i11 = C35769a.f133903a[parameter.mo144780h().ordinal()];
        if (i11 == 1) {
            sb2.append("extension receiver parameter");
        } else if (i11 == 2) {
            sb2.append("instance parameter");
        } else if (i11 == 3) {
            sb2.append("parameter #" + parameter.getIndex() + C34207e.f129636e + parameter.getName());
        }
        sb2.append(" of ");
        sb2.append(f133901a.m145062c(parameter.m145033d().mo145049M()));
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @NotNull
    /* renamed from: g */
    public final String m145066g(@NotNull InterfaceC35920o0 descriptor) {
        C35645f0.m144276p(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(descriptor.mo145430E() ? "var " : "val ");
        ReflectionObjectRenderer reflectionObjectRenderer = f133901a;
        reflectionObjectRenderer.m145061b(sb2, descriptor);
        DescriptorRenderer descriptorRenderer = f133902b;
        C36206f name = descriptor.getName();
        C35645f0.m144275o(name, "descriptor.name");
        sb2.append(descriptorRenderer.mo147687x(name, true));
        sb2.append(": ");
        AbstractC36466d0 type = descriptor.getType();
        C35645f0.m144275o(type, "descriptor.type");
        sb2.append(reflectionObjectRenderer.m145067h(type));
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @NotNull
    /* renamed from: h */
    public final String m145067h(@NotNull AbstractC36466d0 type) {
        C35645f0.m144276p(type, "type");
        return f133902b.mo147688y(type);
    }

    /* renamed from: b */
    public final void m145061b(StringBuilder sb2, InterfaceC35834a interfaceC35834a) {
        boolean z11;
        InterfaceC35926r0 interfaceC35926r0M149222i = C36569v.m149222i(interfaceC35834a);
        InterfaceC35926r0 interfaceC35926r0Mo145383g0 = interfaceC35834a.mo145383g0();
        m145060a(sb2, interfaceC35926r0M149222i);
        if (interfaceC35926r0M149222i != null && interfaceC35926r0Mo145383g0 != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            sb2.append("(");
        }
        m145060a(sb2, interfaceC35926r0Mo145383g0);
        if (z11) {
            sb2.append(")");
        }
    }
}
