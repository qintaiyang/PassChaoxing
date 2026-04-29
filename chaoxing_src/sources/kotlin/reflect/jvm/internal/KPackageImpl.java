package kotlin.reflect.jvm.internal;

import bf.C2964q;
import com.tencent.connect.common.Constants;
import d60.C32406f;
import java.util.Collection;
import java.util.List;
import k60.C35274e;
import k60.C35276g;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.C36564q;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.KPackageImpl;
import kotlin.reflect.jvm.internal.KPackageImpl.Data;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.text.C36670g0;
import m60.C37674e;
import m60.C37675f;
import m60.C37678i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKPackageImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPackageImpl.kt\nkotlin/reflect/jvm/internal/KPackageImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KPackageImpl extends KDeclarationContainerImpl {

    /* renamed from: d */
    @NotNull
    public final Class<?> f133851d;

    /* renamed from: e */
    @NotNull
    public final C36564q.b<Data> f133852e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class Data extends KDeclarationContainerImpl.Data {

        /* renamed from: j */
        public static final /* synthetic */ InterfaceC36574n<Object>[] f133853j = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), Constants.PARAM_SCOPE, "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "multifileFacade", "getMultifileFacade()Ljava/lang/Class;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "metadata", "getMetadata()Lkotlin/Triple;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), C2964q.f3067f, "getMembers()Ljava/util/Collection;"))};

        /* renamed from: d */
        @NotNull
        public final C36564q.a f133854d;

        /* renamed from: e */
        @NotNull
        public final C36564q.a f133855e;

        /* renamed from: f */
        @NotNull
        public final C36564q.b f133856f;

        /* renamed from: g */
        @NotNull
        public final C36564q.b f133857g;

        /* renamed from: h */
        @NotNull
        public final C36564q.a f133858h;

        public Data() {
            super();
            this.f133854d = C36564q.m149194d(new InterfaceC39199a<C32406f>() { // from class: kotlin.reflect.jvm.internal.KPackageImpl$Data$kotlinClass$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                @Nullable
                public final C32406f invoke() {
                    return C32406f.f125409c.m132037a(kPackageImpl.mo144319c());
                }
            });
            this.f133855e = C36564q.m149194d(new InterfaceC39199a<MemberScope>() { // from class: kotlin.reflect.jvm.internal.KPackageImpl$Data$scope$2
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                public final MemberScope invoke() {
                    C32406f c32406fM145027c = this.this$0.m145027c();
                    return c32406fM145027c != null ? this.this$0.m144999a().m132049c().m132016a(c32406fM145027c) : MemberScope.C36317b.f135693b;
                }
            });
            this.f133856f = C36564q.m149192b(new InterfaceC39199a<Class<?>>() { // from class: kotlin.reflect.jvm.internal.KPackageImpl$Data$multifileFacade$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                @Nullable
                public final Class<?> invoke() {
                    KotlinClassHeader kotlinClassHeaderMo132033b;
                    C32406f c32406fM145027c = this.this$0.m145027c();
                    String strM146580e = (c32406fM145027c == null || (kotlinClassHeaderMo132033b = c32406fM145027c.mo132033b()) == null) ? null : kotlinClassHeaderMo132033b.m146580e();
                    if (strM146580e == null || strM146580e.length() <= 0) {
                        return null;
                    }
                    return kPackageImpl.mo144319c().getClassLoader().loadClass(C36670g0.m149946y2(strM146580e, '/', '.', false, 4, null));
                }
            });
            this.f133857g = C36564q.m149192b(new InterfaceC39199a<Triple<? extends C37675f, ? extends ProtoBuf.Package, ? extends C37674e>>() { // from class: kotlin.reflect.jvm.internal.KPackageImpl$Data$metadata$2
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @Nullable
                public final Triple<? extends C37675f, ? extends ProtoBuf.Package, ? extends C37674e> invoke() {
                    KotlinClassHeader kotlinClassHeaderMo132033b;
                    C32406f c32406fM145027c = this.this$0.m145027c();
                    if (c32406fM145027c != null && (kotlinClassHeaderMo132033b = c32406fM145027c.mo132033b()) != null) {
                        String[] strArrM146576a = kotlinClassHeaderMo132033b.m146576a();
                        String[] strArrM146582g = kotlinClassHeaderMo132033b.m146582g();
                        if (strArrM146576a != null && strArrM146582g != null) {
                            Pair<C37675f, ProtoBuf.Package> pairM154780m = C37678i.m154780m(strArrM146576a, strArrM146582g);
                            return new Triple<>(pairM154780m.component1(), pairM154780m.component2(), kotlinClassHeaderMo132033b.m146579d());
                        }
                    }
                    return null;
                }
            });
            this.f133858h = C36564q.m149194d(new InterfaceC39199a<Collection<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KPackageImpl$Data$members$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                public final Collection<? extends KCallableImpl<?>> invoke() {
                    return kPackageImpl.m144987M(this.m145031g(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public final C32406f m145027c() {
            return (C32406f) this.f133854d.m149198b(this, f133853j[0]);
        }

        @NotNull
        /* renamed from: d */
        public final Collection<KCallableImpl<?>> m145028d() {
            T tM149198b = this.f133858h.m149198b(this, f133853j[4]);
            C35645f0.m144275o(tM149198b, "<get-members>(...)");
            return (Collection) tM149198b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Nullable
        /* renamed from: e */
        public final Triple<C37675f, ProtoBuf.Package, C37674e> m145029e() {
            return (Triple) this.f133857g.m149198b(this, f133853j[3]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Nullable
        /* renamed from: f */
        public final Class<?> m145030f() {
            return (Class) this.f133856f.m149198b(this, f133853j[2]);
        }

        @NotNull
        /* renamed from: g */
        public final MemberScope m145031g() {
            T tM149198b = this.f133855e.m149198b(this, f133853j[1]);
            C35645f0.m144275o(tM149198b, "<get-scope>(...)");
            return (MemberScope) tM149198b;
        }
    }

    public KPackageImpl(@NotNull Class<?> jClass) {
        C35645f0.m144276p(jClass, "jClass");
        this.f133851d = jClass;
        C36564q.b<Data> bVarM149192b = C36564q.m149192b(new InterfaceC39199a<Data>() { // from class: kotlin.reflect.jvm.internal.KPackageImpl$data$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            public final KPackageImpl.Data invoke() {
                return this.this$0.new Data();
            }
        });
        C35645f0.m144275o(bVarM149192b, "lazy { Data() }");
        this.f133852e = bVarM149192b;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: K */
    public Collection<InterfaceC35962w> mo144948K(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        return m145025V().mo145591a(name, NoLookupLocation.FROM_REFLECTION);
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @Nullable
    /* renamed from: L */
    public InterfaceC35920o0 mo144949L(int i11) {
        Triple<C37675f, ProtoBuf.Package, C37674e> tripleM145029e = this.f133852e.invoke().m145029e();
        if (tripleM145029e != null) {
            C37675f c37675fComponent1 = tripleM145029e.component1();
            ProtoBuf.Package packageComponent2 = tripleM145029e.component2();
            C37674e c37674eComponent3 = tripleM145029e.component3();
            GeneratedMessageLite.C36217f<ProtoBuf.Package, List<ProtoBuf.Property>> packageLocalVariable = JvmProtoBuf.f135257n;
            C35645f0.m144275o(packageLocalVariable, "packageLocalVariable");
            ProtoBuf.Property property = (ProtoBuf.Property) C35274e.m140398b(packageComponent2, packageLocalVariable, i11);
            if (property != null) {
                Class<?> clsMo144319c = mo144319c();
                ProtoBuf.TypeTable typeTable = packageComponent2.getTypeTable();
                C35645f0.m144275o(typeTable, "packageProto.typeTable");
                return (InterfaceC35920o0) C36569v.m149221h(clsMo144319c, property, c37675fComponent1, new C35276g(typeTable), c37674eComponent3, KPackageImpl$getLocalProperty$1$1$1.INSTANCE);
            }
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: N */
    public Class<?> mo144988N() {
        Class<?> clsM145030f = this.f133852e.invoke().m145030f();
        return clsM145030f == null ? mo144319c() : clsM145030f;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: O */
    public Collection<InterfaceC35920o0> mo144950O(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        return m145025V().mo145593c(name, NoLookupLocation.FROM_REFLECTION);
    }

    /* renamed from: V */
    public final MemberScope m145025V() {
        return this.f133852e.invoke().m145031g();
    }

    @Override // kotlin.jvm.internal.InterfaceC35670s
    @NotNull
    /* renamed from: c */
    public Class<?> mo144319c() {
        return this.f133851d;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof KPackageImpl) && C35645f0.m144267g(mo144319c(), ((KPackageImpl) obj).mo144319c());
    }

    @Override // kotlin.reflect.InterfaceC35737h
    @NotNull
    /* renamed from: s */
    public Collection<InterfaceC35724c<?>> mo144320s() {
        return this.f133852e.invoke().m145028d();
    }

    @NotNull
    public String toString() {
        return "file class " + ReflectClassUtilKt.m145792a(mo144319c()).m147292b();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: J */
    public Collection<InterfaceC35909j> mo144947J() {
        return C35381h0.m142535J();
    }

    public int hashCode() {
        return mo144319c().hashCode();
    }
}
