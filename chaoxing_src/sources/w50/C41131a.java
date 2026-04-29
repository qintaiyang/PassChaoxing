package w50;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.InterfaceC36574n;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w50.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41131a {

    /* renamed from: a */
    @NotNull
    public static final C41131a f149395a = new C41131a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n*L\n1#1,73:1\n*E\n"})
    /* renamed from: w50.a$a */
    public static final class a<T> extends AbstractC41133c<T> {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39215q<InterfaceC36574n<?>, T, T, C35487h2> f149396b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(T t11, InterfaceC39215q<? super InterfaceC36574n<?>, ? super T, ? super T, C35487h2> interfaceC39215q) {
            super(t11);
            this.f149396b = interfaceC39215q;
        }

        @Override // w50.AbstractC41133c
        /* renamed from: c */
        public void mo166423c(InterfaceC36574n<?> property, T t11, T t12) {
            C35645f0.m144276p(property, "property");
            this.f149396b.invoke(property, t11, t12);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$vetoable$1\n*L\n1#1,73:1\n*E\n"})
    /* renamed from: w50.a$b */
    public static final class b<T> extends AbstractC41133c<T> {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39215q<InterfaceC36574n<?>, T, T, Boolean> f149397b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(T t11, InterfaceC39215q<? super InterfaceC36574n<?>, ? super T, ? super T, Boolean> interfaceC39215q) {
            super(t11);
            this.f149397b = interfaceC39215q;
        }

        @Override // w50.AbstractC41133c
        /* renamed from: d */
        public boolean mo147907d(InterfaceC36574n<?> property, T t11, T t12) {
            C35645f0.m144276p(property, "property");
            return this.f149397b.invoke(property, t11, t12).booleanValue();
        }
    }

    @NotNull
    /* renamed from: a */
    public final <T> InterfaceC41136f<Object, T> m166420a() {
        return new C41132b();
    }

    @NotNull
    /* renamed from: b */
    public final <T> InterfaceC41136f<Object, T> m166421b(T t11, @NotNull InterfaceC39215q<? super InterfaceC36574n<?>, ? super T, ? super T, C35487h2> onChange) {
        C35645f0.m144276p(onChange, "onChange");
        return new a(t11, onChange);
    }

    @NotNull
    /* renamed from: c */
    public final <T> InterfaceC41136f<Object, T> m166422c(T t11, @NotNull InterfaceC39215q<? super InterfaceC36574n<?>, ? super T, ? super T, Boolean> onChange) {
        C35645f0.m144276p(onChange, "onChange");
        return new b(t11, onChange);
    }
}
