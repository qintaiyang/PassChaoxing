package kotlin.reflect.jvm.internal;

import kotlin.C35485h0;
import kotlin.C35487h2;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC36571k;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.internal.KMutableProperty0Impl;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KMutableProperty0Impl<V> extends KProperty0Impl<V> implements InterfaceC36571k<V> {

    /* renamed from: p */
    @NotNull
    public final InterfaceC35477f0<C35759a<V>> f133845p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KMutableProperty0Impl$a */
    public static final class C35759a<R> extends KPropertyImpl.Setter<R> implements InterfaceC36571k.a<R> {

        /* renamed from: i */
        @NotNull
        public final KMutableProperty0Impl<R> f133846i;

        public C35759a(@NotNull KMutableProperty0Impl<R> property) {
            C35645f0.m144276p(property, "property");
            this.f133846i = property;
        }

        @Override // kotlin.reflect.InterfaceC36574n.a
        @NotNull
        /* renamed from: P, reason: merged with bridge method [inline-methods] */
        public KMutableProperty0Impl<R> mo145018g() {
            return this.f133846i;
        }

        /* renamed from: Q */
        public void m145017Q(R r11) throws IllegalCallableAccessException {
            mo145018g().set(r11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // q50.InterfaceC39210l
        public /* bridge */ /* synthetic */ C35487h2 invoke(Object obj) throws IllegalCallableAccessException {
            m145017Q(obj);
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KMutableProperty0Impl(@NotNull KDeclarationContainerImpl container, @NotNull InterfaceC35920o0 descriptor) {
        super(container, descriptor);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(descriptor, "descriptor");
        this.f133845p = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<C35759a<V>>(this) { // from class: kotlin.reflect.jvm.internal.KMutableProperty0Impl$_setter$1
            final /* synthetic */ KMutableProperty0Impl<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final KMutableProperty0Impl.C35759a<V> invoke() {
                return new KMutableProperty0Impl.C35759a<>(this.this$0);
            }
        });
    }

    @Override // kotlin.reflect.InterfaceC36571k, kotlin.reflect.InterfaceC35739j
    @NotNull
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public C35759a<V> getSetter() {
        return this.f133845p.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KMutableProperty0Impl(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        super(container, name, signature, obj);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(signature, "signature");
        this.f133845p = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<C35759a<V>>(this) { // from class: kotlin.reflect.jvm.internal.KMutableProperty0Impl$_setter$1
            final /* synthetic */ KMutableProperty0Impl<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final KMutableProperty0Impl.C35759a<V> invoke() {
                return new KMutableProperty0Impl.C35759a<>(this.this$0);
            }
        });
    }

    @Override // kotlin.reflect.InterfaceC36571k
    public void set(V v11) throws IllegalCallableAccessException {
        getSetter().call(v11);
    }
}
