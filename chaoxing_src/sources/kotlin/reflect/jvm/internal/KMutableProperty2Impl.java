package kotlin.reflect.jvm.internal;

import kotlin.C35485h0;
import kotlin.C35487h2;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC36573m;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.internal.KMutableProperty2Impl;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KMutableProperty2Impl<D, E, V> extends KProperty2Impl<D, E, V> implements InterfaceC36573m<D, E, V> {

    /* renamed from: p */
    @NotNull
    public final InterfaceC35477f0<C35761a<D, E, V>> f133849p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KMutableProperty2Impl$a */
    public static final class C35761a<D, E, V> extends KPropertyImpl.Setter<V> implements InterfaceC36573m.a<D, E, V> {

        /* renamed from: i */
        @NotNull
        public final KMutableProperty2Impl<D, E, V> f133850i;

        public C35761a(@NotNull KMutableProperty2Impl<D, E, V> property) {
            C35645f0.m144276p(property, "property");
            this.f133850i = property;
        }

        @Override // kotlin.reflect.InterfaceC36574n.a
        @NotNull
        /* renamed from: P, reason: merged with bridge method [inline-methods] */
        public KMutableProperty2Impl<D, E, V> mo145018g() {
            return this.f133850i;
        }

        /* renamed from: Q */
        public void m145024Q(D d11, E e11, V v11) throws IllegalCallableAccessException {
            mo145018g().set(d11, e11, v11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // q50.InterfaceC39215q
        public /* bridge */ /* synthetic */ C35487h2 invoke(Object obj, Object obj2, Object obj3) throws IllegalCallableAccessException {
            m145024Q(obj, obj2, obj3);
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KMutableProperty2Impl(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature) {
        super(container, name, signature);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(signature, "signature");
        this.f133849p = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<C35761a<D, E, V>>(this) { // from class: kotlin.reflect.jvm.internal.KMutableProperty2Impl$_setter$1
            final /* synthetic */ KMutableProperty2Impl<D, E, V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final KMutableProperty2Impl.C35761a<D, E, V> invoke() {
                return new KMutableProperty2Impl.C35761a<>(this.this$0);
            }
        });
    }

    @Override // kotlin.reflect.InterfaceC36573m, kotlin.reflect.InterfaceC35739j
    @NotNull
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public C35761a<D, E, V> getSetter() {
        return this.f133849p.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KMutableProperty2Impl(@NotNull KDeclarationContainerImpl container, @NotNull InterfaceC35920o0 descriptor) {
        super(container, descriptor);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(descriptor, "descriptor");
        this.f133849p = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<C35761a<D, E, V>>(this) { // from class: kotlin.reflect.jvm.internal.KMutableProperty2Impl$_setter$1
            final /* synthetic */ KMutableProperty2Impl<D, E, V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final KMutableProperty2Impl.C35761a<D, E, V> invoke() {
                return new KMutableProperty2Impl.C35761a<>(this.this$0);
            }
        });
    }

    @Override // kotlin.reflect.InterfaceC36573m
    public void set(D d11, E e11, V v11) throws IllegalCallableAccessException {
        getSetter().call(d11, e11, v11);
    }
}
