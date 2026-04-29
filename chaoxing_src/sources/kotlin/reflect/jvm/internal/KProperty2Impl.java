package kotlin.reflect.jvm.internal;

import java.lang.reflect.Member;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.CallableReference;
import kotlin.reflect.InterfaceC36577q;
import kotlin.reflect.jvm.internal.KProperty2Impl;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class KProperty2Impl<D, E, V> extends KPropertyImpl<V> implements InterfaceC36577q<D, E, V> {

    /* renamed from: n */
    @NotNull
    public final InterfaceC35477f0<C35764a<D, E, V>> f133872n;

    /* renamed from: o */
    @NotNull
    public final InterfaceC35477f0<Member> f133873o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KProperty2Impl$a */
    public static final class C35764a<D, E, V> extends KPropertyImpl.Getter<V> implements InterfaceC36577q.a<D, E, V> {

        /* renamed from: i */
        @NotNull
        public final KProperty2Impl<D, E, V> f133874i;

        /* JADX WARN: Multi-variable type inference failed */
        public C35764a(@NotNull KProperty2Impl<D, E, ? extends V> property) {
            C35645f0.m144276p(property, "property");
            this.f133874i = property;
        }

        @Override // kotlin.reflect.InterfaceC36574n.a
        @NotNull
        /* renamed from: P, reason: merged with bridge method [inline-methods] */
        public KProperty2Impl<D, E, V> mo145018g() {
            return this.f133874i;
        }

        @Override // q50.InterfaceC39214p
        public V invoke(D d11, E e11) {
            return mo145018g().get(d11, e11);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty2Impl(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature) {
        super(container, name, signature, CallableReference.NO_RECEIVER);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(signature, "signature");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f133872n = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<C35764a<D, E, ? extends V>>(this) { // from class: kotlin.reflect.jvm.internal.KProperty2Impl$_getter$1
            final /* synthetic */ KProperty2Impl<D, E, V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final KProperty2Impl.C35764a<D, E, V> invoke() {
                return new KProperty2Impl.C35764a<>(this.this$0);
            }
        });
        this.f133873o = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<Member>(this) { // from class: kotlin.reflect.jvm.internal.KProperty2Impl$delegateSource$1
            final /* synthetic */ KProperty2Impl<D, E, V> this$0;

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
    public C35764a<D, E, V> getGetter() {
        return this.f133872n.getValue();
    }

    @Override // kotlin.reflect.InterfaceC36577q
    @Nullable
    public Object getDelegate(D d11, E e11) {
        return m145045P(this.f133873o.getValue(), d11, e11);
    }

    @Override // kotlin.reflect.InterfaceC36577q
    public V get(D d11, E e11) {
        return getGetter().call(d11, e11);
    }

    @Override // q50.InterfaceC39214p
    public V invoke(D d11, E e11) {
        return get(d11, e11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty2Impl(@NotNull KDeclarationContainerImpl container, @NotNull InterfaceC35920o0 descriptor) {
        super(container, descriptor);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(descriptor, "descriptor");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f133872n = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<C35764a<D, E, ? extends V>>(this) { // from class: kotlin.reflect.jvm.internal.KProperty2Impl$_getter$1
            final /* synthetic */ KProperty2Impl<D, E, V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final KProperty2Impl.C35764a<D, E, V> invoke() {
                return new KProperty2Impl.C35764a<>(this.this$0);
            }
        });
        this.f133873o = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<Member>(this) { // from class: kotlin.reflect.jvm.internal.KProperty2Impl$delegateSource$1
            final /* synthetic */ KProperty2Impl<D, E, V> this$0;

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
