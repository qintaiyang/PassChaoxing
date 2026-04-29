package kotlin.reflect.jvm.internal;

import java.lang.reflect.Member;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC36576p;
import kotlin.reflect.jvm.internal.KProperty1Impl;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class KProperty1Impl<T, V> extends KPropertyImpl<V> implements InterfaceC36576p<T, V> {

    /* renamed from: n */
    @NotNull
    public final InterfaceC35477f0<C35763a<T, V>> f133869n;

    /* renamed from: o */
    @NotNull
    public final InterfaceC35477f0<Member> f133870o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KProperty1Impl$a */
    public static final class C35763a<T, V> extends KPropertyImpl.Getter<V> implements InterfaceC36576p.a<T, V> {

        /* renamed from: i */
        @NotNull
        public final KProperty1Impl<T, V> f133871i;

        /* JADX WARN: Multi-variable type inference failed */
        public C35763a(@NotNull KProperty1Impl<T, ? extends V> property) {
            C35645f0.m144276p(property, "property");
            this.f133871i = property;
        }

        @Override // kotlin.reflect.InterfaceC36574n.a
        @NotNull
        /* renamed from: P, reason: merged with bridge method [inline-methods] */
        public KProperty1Impl<T, V> mo145018g() {
            return this.f133871i;
        }

        @Override // q50.InterfaceC39210l
        public V invoke(T t11) {
            return mo145018g().get(t11);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty1Impl(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        super(container, name, signature, obj);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(signature, "signature");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f133869n = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<C35763a<T, ? extends V>>(this) { // from class: kotlin.reflect.jvm.internal.KProperty1Impl$_getter$1
            final /* synthetic */ KProperty1Impl<T, V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final KProperty1Impl.C35763a<T, V> invoke() {
                return new KProperty1Impl.C35763a<>(this.this$0);
            }
        });
        this.f133870o = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<Member>(this) { // from class: kotlin.reflect.jvm.internal.KProperty1Impl$delegateSource$1
            final /* synthetic */ KProperty1Impl<T, V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final Member invoke() {
                return this.this$0.m145043N();
            }
        });
    }

    @Override // kotlin.reflect.InterfaceC36574n
    @NotNull
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public C35763a<T, V> getGetter() {
        return this.f133869n.getValue();
    }

    @Override // kotlin.reflect.InterfaceC36576p
    @Nullable
    public Object getDelegate(T t11) {
        return m145045P(this.f133870o.getValue(), t11, null);
    }

    @Override // kotlin.reflect.InterfaceC36576p
    public V get(T t11) {
        return getGetter().call(t11);
    }

    @Override // q50.InterfaceC39210l
    public V invoke(T t11) {
        return get(t11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty1Impl(@NotNull KDeclarationContainerImpl container, @NotNull InterfaceC35920o0 descriptor) {
        super(container, descriptor);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(descriptor, "descriptor");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f133869n = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<C35763a<T, ? extends V>>(this) { // from class: kotlin.reflect.jvm.internal.KProperty1Impl$_getter$1
            final /* synthetic */ KProperty1Impl<T, V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final KProperty1Impl.C35763a<T, V> invoke() {
                return new KProperty1Impl.C35763a<>(this.this$0);
            }
        });
        this.f133870o = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<Member>(this) { // from class: kotlin.reflect.jvm.internal.KProperty1Impl$delegateSource$1
            final /* synthetic */ KProperty1Impl<T, V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final Member invoke() {
                return this.this$0.m145043N();
            }
        });
    }
}
