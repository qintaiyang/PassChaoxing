package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import b60.InterfaceC2885a;
import b60.InterfaceC2886b;
import b60.InterfaceC2887c;
import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJvmBuiltIns.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmBuiltIns.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class JvmBuiltIns extends AbstractC35802g {

    /* renamed from: l */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134121l = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(JvmBuiltIns.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};

    /* renamed from: i */
    @NotNull
    public final Kind f134122i;

    /* renamed from: j */
    @Nullable
    public InterfaceC39199a<C35808a> f134123j;

    /* renamed from: k */
    @NotNull
    public final InterfaceC36409h f134124k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Kind {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns$a */
    public static final class C35808a {

        /* renamed from: a */
        @NotNull
        public final InterfaceC35855d0 f134125a;

        /* renamed from: b */
        public final boolean f134126b;

        public C35808a(@NotNull InterfaceC35855d0 ownerModuleDescriptor, boolean z11) {
            C35645f0.m144276p(ownerModuleDescriptor, "ownerModuleDescriptor");
            this.f134125a = ownerModuleDescriptor;
            this.f134126b = z11;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC35855d0 m145277a() {
            return this.f134125a;
        }

        /* renamed from: b */
        public final boolean m145278b() {
            return this.f134126b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns$b */
    public /* synthetic */ class C35809b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f134127a;

        static {
            int[] iArr = new int[Kind.values().length];
            try {
                iArr[Kind.FROM_DEPENDENCIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Kind.FROM_CLASS_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Kind.FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f134127a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmBuiltIns(@NotNull final InterfaceC36414m storageManager, @NotNull Kind kind) {
        super(storageManager);
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(kind, "kind");
        this.f134122i = kind;
        this.f134124k = storageManager.mo148555d(new InterfaceC39199a<JvmBuiltInsCustomizer>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns$customizer$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final JvmBuiltInsCustomizer invoke() {
                ModuleDescriptorImpl builtInsModule = this.this$0.m145233r();
                C35645f0.m144275o(builtInsModule, "builtInsModule");
                InterfaceC36414m interfaceC36414m = storageManager;
                final JvmBuiltIns jvmBuiltIns = this.this$0;
                return new JvmBuiltInsCustomizer(builtInsModule, interfaceC36414m, new InterfaceC39199a<JvmBuiltIns.C35808a>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns$customizer$2.1
                    {
                        super(0);
                    }

                    @Override // q50.InterfaceC39199a
                    @NotNull
                    public final JvmBuiltIns.C35808a invoke() {
                        InterfaceC39199a interfaceC39199a = jvmBuiltIns.f134123j;
                        if (interfaceC39199a == null) {
                            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
                        }
                        JvmBuiltIns.C35808a c35808a = (JvmBuiltIns.C35808a) interfaceC39199a.invoke();
                        jvmBuiltIns.f134123j = null;
                        return c35808a;
                    }
                });
            }
        });
        int i11 = C35809b.f134127a[kind.ordinal()];
        if (i11 == 2) {
            m145221f(false);
        } else {
            if (i11 != 3) {
                return;
            }
            m145221f(true);
        }
    }

    @NotNull
    /* renamed from: I0 */
    public final JvmBuiltInsCustomizer m145274I0() {
        return (JvmBuiltInsCustomizer) C36413l.m148597a(this.f134124k, this, f134121l[0]);
    }

    /* renamed from: J0 */
    public final void m145275J0(@NotNull final InterfaceC35855d0 moduleDescriptor, final boolean z11) {
        C35645f0.m144276p(moduleDescriptor, "moduleDescriptor");
        m145276K0(new InterfaceC39199a<C35808a>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns$initialize$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final JvmBuiltIns.C35808a invoke() {
                return new JvmBuiltIns.C35808a(moduleDescriptor, z11);
            }
        });
    }

    /* renamed from: K0 */
    public final void m145276K0(@NotNull InterfaceC39199a<C35808a> computation) {
        C35645f0.m144276p(computation, "computation");
        this.f134123j = computation;
    }

    @Override // kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g
    @NotNull
    /* renamed from: H0, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC2886b> mo145237v() {
        Iterable<InterfaceC2886b> iterableMo145237v = super.mo145237v();
        C35645f0.m144275o(iterableMo145237v, "super.getClassDescriptorFactories()");
        InterfaceC36414m storageManager = m145215U();
        C35645f0.m144275o(storageManager, "storageManager");
        ModuleDescriptorImpl builtInsModule = m145233r();
        C35645f0.m144275o(builtInsModule, "builtInsModule");
        return C35411r0.m143182F4(iterableMo145237v, new JvmBuiltInClassDescriptorFactory(storageManager, builtInsModule, null, 4, null));
    }

    @Override // kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g
    @NotNull
    /* renamed from: M */
    public InterfaceC2887c mo145210M() {
        return m145274I0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g
    @NotNull
    /* renamed from: g */
    public InterfaceC2885a mo145222g() {
        return m145274I0();
    }
}
