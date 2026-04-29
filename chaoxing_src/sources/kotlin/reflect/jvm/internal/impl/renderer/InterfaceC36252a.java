package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import kotlin.collections.C35399n0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.renderer.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36252a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.a$a */
    public static final class a implements InterfaceC36252a {

        /* renamed from: a */
        @NotNull
        public static final a f135603a = new a();

        @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36252a
        @NotNull
        /* renamed from: a */
        public String mo147908a(@NotNull InterfaceC35860f classifier, @NotNull DescriptorRenderer renderer) {
            C35645f0.m144276p(classifier, "classifier");
            C35645f0.m144276p(renderer, "renderer");
            if (classifier instanceof InterfaceC35967y0) {
                C36206f name = ((InterfaceC35967y0) classifier).getName();
                C35645f0.m144275o(name, "classifier.name");
                return renderer.mo147687x(name, false);
            }
            C36204d c36204dM148094m = C36302d.m148094m(classifier);
            C35645f0.m144275o(c36204dM148094m, "getFqName(classifier)");
            return renderer.mo147686w(c36204dM148094m);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.a$b */
    public static final class b implements InterfaceC36252a {

        /* renamed from: a */
        @NotNull
        public static final b f135604a = new b();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.reflect.jvm.internal.impl.descriptors.f] */
        /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.reflect.jvm.internal.impl.descriptors.f0, kotlin.reflect.jvm.internal.impl.descriptors.k] */
        /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.reflect.jvm.internal.impl.descriptors.k] */
        @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36252a
        @NotNull
        /* renamed from: a */
        public String mo147908a(@NotNull InterfaceC35860f classifier, @NotNull DescriptorRenderer renderer) {
            C35645f0.m144276p(classifier, "classifier");
            C35645f0.m144276p(renderer, "renderer");
            if (classifier instanceof InterfaceC35967y0) {
                C36206f name = ((InterfaceC35967y0) classifier).getName();
                C35645f0.m144275o(name, "classifier.name");
                return renderer.mo147687x(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(classifier.getName());
                classifier = classifier.mo468b();
            } while (classifier instanceof InterfaceC35854d);
            return C36256e.m147916c(C35399n0.m142788d1(arrayList));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.a$c */
    public static final class c implements InterfaceC36252a {

        /* renamed from: a */
        @NotNull
        public static final c f135605a = new c();

        @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36252a
        @NotNull
        /* renamed from: a */
        public String mo147908a(@NotNull InterfaceC35860f classifier, @NotNull DescriptorRenderer renderer) {
            C35645f0.m144276p(classifier, "classifier");
            C35645f0.m144276p(renderer, "renderer");
            return m147909b(classifier);
        }

        /* renamed from: c */
        public final String m147910c(InterfaceC35911k interfaceC35911k) {
            if (interfaceC35911k instanceof InterfaceC35854d) {
                return m147909b((InterfaceC35860f) interfaceC35911k);
            }
            if (!(interfaceC35911k instanceof InterfaceC35864g0)) {
                return null;
            }
            C36204d c36204dM147311j = ((InterfaceC35864g0) interfaceC35911k).mo145436d().m147311j();
            C35645f0.m144275o(c36204dM147311j, "descriptor.fqName.toUnsafe()");
            return C36256e.m147914a(c36204dM147311j);
        }

        /* renamed from: b */
        public final String m147909b(InterfaceC35860f interfaceC35860f) {
            C36206f name = interfaceC35860f.getName();
            C35645f0.m144275o(name, "descriptor.name");
            String strM147915b = C36256e.m147915b(name);
            if (interfaceC35860f instanceof InterfaceC35967y0) {
                return strM147915b;
            }
            InterfaceC35911k interfaceC35911kMo468b = interfaceC35860f.mo468b();
            C35645f0.m144275o(interfaceC35911kMo468b, "descriptor.containingDeclaration");
            String strM147910c = m147910c(interfaceC35911kMo468b);
            if (strM147910c != null && !C35645f0.m144267g(strM147910c, "")) {
                return strM147910c + '.' + strM147915b;
            }
            return strM147915b;
        }
    }

    @NotNull
    /* renamed from: a */
    String mo147908a(@NotNull InterfaceC35860f interfaceC35860f, @NotNull DescriptorRenderer descriptorRenderer);
}
