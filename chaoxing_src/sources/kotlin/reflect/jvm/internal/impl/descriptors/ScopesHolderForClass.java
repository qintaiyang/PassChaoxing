package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ScopesHolderForClass<T extends MemberScope> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35854d f134186a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<AbstractC36448f, T> f134187b;

    /* renamed from: c */
    @NotNull
    public final AbstractC36448f f134188c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC36409h f134189d;

    /* renamed from: f */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134185f = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(ScopesHolderForClass.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* renamed from: e */
    @NotNull
    public static final C35830a f134184e = new C35830a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass$a */
    public static final class C35830a {
        public /* synthetic */ C35830a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35830a() {
        }

        @NotNull
        /* renamed from: a */
        public final <T extends MemberScope> ScopesHolderForClass<T> m145374a(@NotNull InterfaceC35854d classDescriptor, @NotNull InterfaceC36414m storageManager, @NotNull AbstractC36448f kotlinTypeRefinerForOwnerModule, @NotNull InterfaceC39210l<? super AbstractC36448f, ? extends T> scopeFactory) {
            C35645f0.m144276p(classDescriptor, "classDescriptor");
            C35645f0.m144276p(storageManager, "storageManager");
            C35645f0.m144276p(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
            C35645f0.m144276p(scopeFactory, "scopeFactory");
            return new ScopesHolderForClass<>(classDescriptor, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, null);
        }
    }

    public /* synthetic */ ScopesHolderForClass(InterfaceC35854d interfaceC35854d, InterfaceC36414m interfaceC36414m, InterfaceC39210l interfaceC39210l, AbstractC36448f abstractC36448f, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC35854d, interfaceC36414m, interfaceC39210l, abstractC36448f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScopesHolderForClass(InterfaceC35854d interfaceC35854d, InterfaceC36414m interfaceC36414m, InterfaceC39210l<? super AbstractC36448f, ? extends T> interfaceC39210l, AbstractC36448f abstractC36448f) {
        this.f134186a = interfaceC35854d;
        this.f134187b = interfaceC39210l;
        this.f134188c = abstractC36448f;
        this.f134189d = interfaceC36414m.mo148555d(new InterfaceC39199a<T>(this) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass$scopeForOwnerModule$2
            final /* synthetic */ ScopesHolderForClass<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // q50.InterfaceC39199a
            @NotNull
            public final MemberScope invoke() {
                return (MemberScope) this.this$0.f134187b.invoke(this.this$0.f134188c);
            }
        });
    }

    @NotNull
    /* renamed from: c */
    public final T m145372c(@NotNull final AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (!kotlinTypeRefiner.mo148842d(DescriptorUtilsKt.m148123p(this.f134186a))) {
            return (T) m145373d();
        }
        InterfaceC36526z0 interfaceC36526z0Mo477q = this.f134186a.mo477q();
        C35645f0.m144275o(interfaceC36526z0Mo477q, "classDescriptor.typeConstructor");
        return !kotlinTypeRefiner.mo148843e(interfaceC36526z0Mo477q) ? (T) m145373d() : (T) kotlinTypeRefiner.mo148841c(this.f134186a, new InterfaceC39199a<T>(this) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass$getScope$1
            final /* synthetic */ ScopesHolderForClass<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // q50.InterfaceC39199a
            @NotNull
            public final MemberScope invoke() {
                return (MemberScope) this.this$0.f134187b.invoke(kotlinTypeRefiner);
            }
        });
    }

    /* renamed from: d */
    public final T m145373d() {
        return (T) C36413l.m148597a(this.f134189d, this, f134185f[0]);
    }
}
