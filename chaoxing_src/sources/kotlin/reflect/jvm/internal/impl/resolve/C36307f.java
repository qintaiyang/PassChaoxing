package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Comparator;
import java.util.List;
import kotlin.C35487h2;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.renderer.AnnotationArgumentsRenderingPolicy;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererModifier;
import kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36307f implements Comparator<InterfaceC35911k> {

    /* renamed from: a */
    public static final C36307f f135673a = new C36307f();

    /* renamed from: b */
    public static final DescriptorRenderer f135674b = DescriptorRenderer.f135533a.m147691b(new a());

    /* renamed from: c */
    public static final /* synthetic */ boolean f135675c = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.f$a */
    public static class a implements InterfaceC39210l<InterfaceC36253b, C35487h2> {
        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
            interfaceC36253b.mo147807l(false);
            interfaceC36253b.mo147795h(true);
            interfaceC36253b.mo147819p(AnnotationArgumentsRenderingPolicy.UNLESS_EMPTY);
            interfaceC36253b.mo147792g(DescriptorRendererModifier.ALL);
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.f$b */
    public static class b implements Comparator<InterfaceC35911k> {

        /* renamed from: a */
        public static final b f135676a = new b();

        @Nullable
        /* renamed from: c */
        public static Integer m148144c(InterfaceC35911k interfaceC35911k, InterfaceC35911k interfaceC35911k2) {
            int iM148145d = m148145d(interfaceC35911k2) - m148145d(interfaceC35911k);
            if (iM148145d != 0) {
                return Integer.valueOf(iM148145d);
            }
            if (C36302d.m148070B(interfaceC35911k) && C36302d.m148070B(interfaceC35911k2)) {
                return 0;
            }
            int iCompareTo = interfaceC35911k.getName().compareTo(interfaceC35911k2.getName());
            if (iCompareTo != 0) {
                return Integer.valueOf(iCompareTo);
            }
            return null;
        }

        /* renamed from: d */
        public static int m148145d(InterfaceC35911k interfaceC35911k) {
            if (C36302d.m148070B(interfaceC35911k)) {
                return 8;
            }
            if (interfaceC35911k instanceof InterfaceC35909j) {
                return 7;
            }
            if (interfaceC35911k instanceof InterfaceC35920o0) {
                if (((InterfaceC35920o0) interfaceC35911k).mo145383g0() == null) {
                    return 6;
                }
                return 5;
            }
            if (interfaceC35911k instanceof InterfaceC35962w) {
                if (((InterfaceC35962w) interfaceC35911k).mo145383g0() == null) {
                    return 4;
                }
                return 3;
            }
            if (interfaceC35911k instanceof InterfaceC35854d) {
                return 2;
            }
            if (interfaceC35911k instanceof InterfaceC35965x0) {
                return 1;
            }
            return 0;
        }

        @Override // java.util.Comparator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(InterfaceC35911k interfaceC35911k, InterfaceC35911k interfaceC35911k2) {
            Integer numM148144c = m148144c(interfaceC35911k, interfaceC35911k2);
            if (numM148144c != null) {
                return numM148144c.intValue();
            }
            return 0;
        }
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(InterfaceC35911k interfaceC35911k, InterfaceC35911k interfaceC35911k2) {
        int iOrdinal;
        Integer numM148144c = b.m148144c(interfaceC35911k, interfaceC35911k2);
        if (numM148144c != null) {
            return numM148144c.intValue();
        }
        if ((interfaceC35911k instanceof InterfaceC35965x0) && (interfaceC35911k2 instanceof InterfaceC35965x0)) {
            DescriptorRenderer descriptorRenderer = f135674b;
            int iCompareTo = descriptorRenderer.mo147688y(((InterfaceC35965x0) interfaceC35911k).mo145858z0()).compareTo(descriptorRenderer.mo147688y(((InterfaceC35965x0) interfaceC35911k2).mo145858z0()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        } else if ((interfaceC35911k instanceof InterfaceC35834a) && (interfaceC35911k2 instanceof InterfaceC35834a)) {
            InterfaceC35834a interfaceC35834a = (InterfaceC35834a) interfaceC35911k;
            InterfaceC35834a interfaceC35834a2 = (InterfaceC35834a) interfaceC35911k2;
            InterfaceC35926r0 interfaceC35926r0Mo145383g0 = interfaceC35834a.mo145383g0();
            InterfaceC35926r0 interfaceC35926r0Mo145383g02 = interfaceC35834a2.mo145383g0();
            if (interfaceC35926r0Mo145383g0 != null) {
                DescriptorRenderer descriptorRenderer2 = f135674b;
                int iCompareTo2 = descriptorRenderer2.mo147688y(interfaceC35926r0Mo145383g0.getType()).compareTo(descriptorRenderer2.mo147688y(interfaceC35926r0Mo145383g02.getType()));
                if (iCompareTo2 != 0) {
                    return iCompareTo2;
                }
            }
            List<InterfaceC35850b1> listMo145382g = interfaceC35834a.mo145382g();
            List<InterfaceC35850b1> listMo145382g2 = interfaceC35834a2.mo145382g();
            for (int i11 = 0; i11 < Math.min(listMo145382g.size(), listMo145382g2.size()); i11++) {
                DescriptorRenderer descriptorRenderer3 = f135674b;
                int iCompareTo3 = descriptorRenderer3.mo147688y(listMo145382g.get(i11).getType()).compareTo(descriptorRenderer3.mo147688y(listMo145382g2.get(i11).getType()));
                if (iCompareTo3 != 0) {
                    return iCompareTo3;
                }
            }
            int size = listMo145382g.size() - listMo145382g2.size();
            if (size != 0) {
                return size;
            }
            List<InterfaceC35967y0> typeParameters = interfaceC35834a.getTypeParameters();
            List<InterfaceC35967y0> typeParameters2 = interfaceC35834a2.getTypeParameters();
            for (int i12 = 0; i12 < Math.min(typeParameters.size(), typeParameters2.size()); i12++) {
                List<AbstractC36466d0> upperBounds = typeParameters.get(i12).getUpperBounds();
                List<AbstractC36466d0> upperBounds2 = typeParameters2.get(i12).getUpperBounds();
                int size2 = upperBounds.size() - upperBounds2.size();
                if (size2 != 0) {
                    return size2;
                }
                for (int i13 = 0; i13 < upperBounds.size(); i13++) {
                    DescriptorRenderer descriptorRenderer4 = f135674b;
                    int iCompareTo4 = descriptorRenderer4.mo147688y(upperBounds.get(i13)).compareTo(descriptorRenderer4.mo147688y(upperBounds2.get(i13)));
                    if (iCompareTo4 != 0) {
                        return iCompareTo4;
                    }
                }
            }
            int size3 = typeParameters.size() - typeParameters2.size();
            if (size3 != 0) {
                return size3;
            }
            if ((interfaceC35834a instanceof CallableMemberDescriptor) && (interfaceC35834a2 instanceof CallableMemberDescriptor) && (iOrdinal = ((CallableMemberDescriptor) interfaceC35834a).mo145351h().ordinal() - ((CallableMemberDescriptor) interfaceC35834a2).mo145351h().ordinal()) != 0) {
                return iOrdinal;
            }
        } else if ((interfaceC35911k instanceof InterfaceC35854d) && (interfaceC35911k2 instanceof InterfaceC35854d)) {
            InterfaceC35854d interfaceC35854d = (InterfaceC35854d) interfaceC35911k;
            InterfaceC35854d interfaceC35854d2 = (InterfaceC35854d) interfaceC35911k2;
            if (interfaceC35854d.mo470h().ordinal() != interfaceC35854d2.mo470h().ordinal()) {
                return interfaceC35854d.mo470h().ordinal() - interfaceC35854d2.mo470h().ordinal();
            }
            if (interfaceC35854d.mo475m0() != interfaceC35854d2.mo475m0()) {
                if (interfaceC35854d.mo475m0()) {
                    return 1;
                }
                return -1;
            }
        } else {
            throw new AssertionError(String.format("Unsupported pair of descriptors:\n'%s' Class: %s\n%s' Class: %s", interfaceC35911k, interfaceC35911k.getClass(), interfaceC35911k2, interfaceC35911k2.getClass()));
        }
        DescriptorRenderer descriptorRenderer5 = f135674b;
        int iCompareTo5 = descriptorRenderer5.mo147683s(interfaceC35911k).compareTo(descriptorRenderer5.mo147683s(interfaceC35911k2));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        return C36302d.m148088g(interfaceC35911k).getName().compareTo(C36302d.m148088g(interfaceC35911k2).getName());
    }
}
