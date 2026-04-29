package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import b60.InterfaceC2886b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.builtins.InterfaceC35794a;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35886g;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class JvmBuiltInClassDescriptorFactory implements InterfaceC2886b {

    /* renamed from: g */
    @NotNull
    public static final C36206f f134116g;

    /* renamed from: h */
    @NotNull
    public static final C36202b f134117h;

    /* renamed from: a */
    @NotNull
    public final InterfaceC35855d0 f134118a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<InterfaceC35855d0, InterfaceC35911k> f134119b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36409h f134120c;

    /* renamed from: e */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134114e = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(JvmBuiltInClassDescriptorFactory.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};

    /* renamed from: d */
    @NotNull
    public static final C35807a f134113d = new C35807a(null);

    /* renamed from: f */
    @NotNull
    public static final C36203c f134115f = C35803h.f134011v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInClassDescriptorFactory$a */
    public static final class C35807a {
        public /* synthetic */ C35807a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35807a() {
        }

        @NotNull
        /* renamed from: a */
        public final C36202b m145270a() {
            return JvmBuiltInClassDescriptorFactory.f134117h;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JvmBuiltInClassDescriptorFactory(@NotNull final InterfaceC36414m storageManager, @NotNull InterfaceC35855d0 moduleDescriptor, @NotNull InterfaceC39210l<? super InterfaceC35855d0, ? extends InterfaceC35911k> computeContainingDeclaration) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(moduleDescriptor, "moduleDescriptor");
        C35645f0.m144276p(computeContainingDeclaration, "computeContainingDeclaration");
        this.f134118a = moduleDescriptor;
        this.f134119b = computeContainingDeclaration;
        this.f134120c = storageManager.mo148555d(new InterfaceC39199a<C35886g>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInClassDescriptorFactory$cloneable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final C35886g invoke() {
                C35886g c35886g = new C35886g((InterfaceC35911k) this.this$0.f134119b.invoke(this.this$0.f134118a), JvmBuiltInClassDescriptorFactory.f134116g, Modality.ABSTRACT, ClassKind.INTERFACE, C35378g0.m142517l(this.this$0.f134118a.mo145426s().m145224i()), InterfaceC35957t0.f134543a, false, storageManager);
                c35886g.m145551G0(new C35816a(storageManager, c35886g), C35424v1.m143436k(), null);
                return c35886g;
            }
        });
    }

    static {
        C36204d c36204d = C35803h.a.f134059d;
        C36206f c36206fM147321i = c36204d.m147321i();
        C35645f0.m144275o(c36206fM147321i, "cloneable.shortName()");
        f134116g = c36206fM147321i;
        C36202b c36202bM147291m = C36202b.m147291m(c36204d.m147324l());
        C35645f0.m144275o(c36202bM147291m, "topLevel(StandardNames.FqNames.cloneable.toSafe())");
        f134117h = c36202bM147291m;
    }

    @Override // b60.InterfaceC2886b
    /* renamed from: a */
    public boolean mo4001a(@NotNull C36203c packageFqName, @NotNull C36206f name) {
        C35645f0.m144276p(packageFqName, "packageFqName");
        C35645f0.m144276p(name, "name");
        return C35645f0.m144267g(name, f134116g) && C35645f0.m144267g(packageFqName, f134115f);
    }

    @Override // b60.InterfaceC2886b
    @Nullable
    /* renamed from: b */
    public InterfaceC35854d mo4002b(@NotNull C36202b classId) {
        C35645f0.m144276p(classId, "classId");
        if (C35645f0.m144267g(classId, f134117h)) {
            return m145269i();
        }
        return null;
    }

    @Override // b60.InterfaceC2886b
    @NotNull
    /* renamed from: c */
    public Collection<InterfaceC35854d> mo4003c(@NotNull C36203c packageFqName) {
        C35645f0.m144276p(packageFqName, "packageFqName");
        return C35645f0.m144267g(packageFqName, f134115f) ? C35421u1.m143431f(m145269i()) : C35424v1.m143436k();
    }

    /* renamed from: i */
    public final C35886g m145269i() {
        return (C35886g) C36413l.m148597a(this.f134120c, this, f134114e[0]);
    }

    public /* synthetic */ JvmBuiltInClassDescriptorFactory(InterfaceC36414m interfaceC36414m, InterfaceC35855d0 interfaceC35855d0, InterfaceC39210l interfaceC39210l, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC36414m, interfaceC35855d0, (i11 & 4) != 0 ? new InterfaceC39210l<InterfaceC35855d0, InterfaceC35794a>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInClassDescriptorFactory.1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final InterfaceC35794a invoke(@NotNull InterfaceC35855d0 module) {
                C35645f0.m144276p(module, "module");
                List<InterfaceC35864g0> listMo145457N = module.mo145422O(JvmBuiltInClassDescriptorFactory.f134115f).mo145457N();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMo145457N) {
                    if (obj instanceof InterfaceC35794a) {
                        arrayList.add(obj);
                    }
                }
                return (InterfaceC35794a) C35411r0.m143185G2(arrayList);
            }
        } : interfaceC39210l);
    }
}
