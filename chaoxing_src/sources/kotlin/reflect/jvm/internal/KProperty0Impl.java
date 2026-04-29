package kotlin.reflect.jvm.internal;

import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC36575o;
import kotlin.reflect.jvm.internal.KProperty0Impl;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class KProperty0Impl<V> extends KPropertyImpl<V> implements InterfaceC36575o<V> {

    /* renamed from: n */
    @NotNull
    public final InterfaceC35477f0<C35762a<V>> f133866n;

    /* renamed from: o */
    @NotNull
    public final InterfaceC35477f0<Object> f133867o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KProperty0Impl$a */
    public static final class C35762a<R> extends KPropertyImpl.Getter<R> implements InterfaceC36575o.a<R> {

        /* renamed from: i */
        @NotNull
        public final KProperty0Impl<R> f133868i;

        /* JADX WARN: Multi-variable type inference failed */
        public C35762a(@NotNull KProperty0Impl<? extends R> property) {
            C35645f0.m144276p(property, "property");
            this.f133868i = property;
        }

        @Override // kotlin.reflect.InterfaceC36574n.a
        @NotNull
        /* renamed from: P, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public KProperty0Impl<R> mo145018g() {
            return this.f133868i;
        }

        @Override // q50.InterfaceC39199a
        public R invoke() {
            return mo145015N().get();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty0Impl(@NotNull KDeclarationContainerImpl container, @NotNull InterfaceC35920o0 descriptor) {
        super(container, descriptor);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(descriptor, "descriptor");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f133866n = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<C35762a<? extends V>>(this) { // from class: kotlin.reflect.jvm.internal.KProperty0Impl$_getter$1
            final /* synthetic */ KProperty0Impl<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final KProperty0Impl.C35762a<V> invoke() {
                return new KProperty0Impl.C35762a<>(this.this$0);
            }
        });
        this.f133867o = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<Object>(this) { // from class: kotlin.reflect.jvm.internal.KProperty0Impl$delegateValue$1
            final /* synthetic */ KProperty0Impl<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final Object invoke() {
                KPropertyImpl kPropertyImpl = this.this$0;
                return kPropertyImpl.m145045P(kPropertyImpl.m145043N(), null, null);
            }
        });
    }

    @Override // kotlin.reflect.InterfaceC36574n
    @NotNull
    /* renamed from: U, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C35762a<V> getGetter() {
        return this.f133866n.getValue();
    }

    @Override // kotlin.reflect.InterfaceC36575o
    @Nullable
    public Object getDelegate() {
        return this.f133867o.getValue();
    }

    @Override // kotlin.reflect.InterfaceC36575o
    public V get() {
        return mo145035R().call(new Object[0]);
    }

    @Override // q50.InterfaceC39199a
    public V invoke() {
        return get();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty0Impl(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        super(container, name, signature, obj);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(signature, "signature");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f133866n = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<C35762a<? extends V>>(this) { // from class: kotlin.reflect.jvm.internal.KProperty0Impl$_getter$1
            final /* synthetic */ KProperty0Impl<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final KProperty0Impl.C35762a<V> invoke() {
                return new KProperty0Impl.C35762a<>(this.this$0);
            }
        });
        this.f133867o = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<Object>(this) { // from class: kotlin.reflect.jvm.internal.KProperty0Impl$delegateValue$1
            final /* synthetic */ KProperty0Impl<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final Object invoke() {
                KPropertyImpl kPropertyImpl = this.this$0;
                return kPropertyImpl.m145045P(kPropertyImpl.m145043N(), null, null);
            }
        });
    }
}
