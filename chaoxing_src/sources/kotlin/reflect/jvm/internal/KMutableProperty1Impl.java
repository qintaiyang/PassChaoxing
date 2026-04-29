package kotlin.reflect.jvm.internal;

import kotlin.C35485h0;
import kotlin.C35487h2;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC36572l;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.internal.KMutableProperty1Impl;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KMutableProperty1Impl<T, V> extends KProperty1Impl<T, V> implements InterfaceC36572l<T, V> {

    /* renamed from: p */
    @NotNull
    public final InterfaceC35477f0<C35760a<T, V>> f133847p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KMutableProperty1Impl$a */
    public static final class C35760a<T, V> extends KPropertyImpl.Setter<V> implements InterfaceC36572l.a<T, V> {

        /* renamed from: i */
        @NotNull
        public final KMutableProperty1Impl<T, V> f133848i;

        public C35760a(@NotNull KMutableProperty1Impl<T, V> property) {
            C35645f0.m144276p(property, "property");
            this.f133848i = property;
        }

        @Override // kotlin.reflect.InterfaceC36574n.a
        @NotNull
        /* renamed from: P, reason: merged with bridge method [inline-methods] */
        public KMutableProperty1Impl<T, V> mo145018g() {
            return this.f133848i;
        }

        /* renamed from: Q */
        public void m145021Q(T t11, V v11) throws IllegalCallableAccessException {
            mo145018g().set(t11, v11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // q50.InterfaceC39214p
        public /* bridge */ /* synthetic */ C35487h2 invoke(Object obj, Object obj2) throws IllegalCallableAccessException {
            m145021Q(obj, obj2);
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KMutableProperty1Impl(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        super(container, name, signature, obj);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(signature, "signature");
        this.f133847p = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<C35760a<T, V>>(this) { // from class: kotlin.reflect.jvm.internal.KMutableProperty1Impl$_setter$1
            final /* synthetic */ KMutableProperty1Impl<T, V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final KMutableProperty1Impl.C35760a<T, V> invoke() {
                return new KMutableProperty1Impl.C35760a<>(this.this$0);
            }
        });
    }

    @Override // kotlin.reflect.InterfaceC36572l, kotlin.reflect.InterfaceC35739j
    @NotNull
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public C35760a<T, V> getSetter() {
        return this.f133847p.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KMutableProperty1Impl(@NotNull KDeclarationContainerImpl container, @NotNull InterfaceC35920o0 descriptor) {
        super(container, descriptor);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(descriptor, "descriptor");
        this.f133847p = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<C35760a<T, V>>(this) { // from class: kotlin.reflect.jvm.internal.KMutableProperty1Impl$_setter$1
            final /* synthetic */ KMutableProperty1Impl<T, V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final KMutableProperty1Impl.C35760a<T, V> invoke() {
                return new KMutableProperty1Impl.C35760a<>(this.this$0);
            }
        });
    }

    @Override // kotlin.reflect.InterfaceC36572l
    public void set(T t11, V v11) throws IllegalCallableAccessException {
        getSetter().call(t11, v11);
    }
}
