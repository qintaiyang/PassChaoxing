package e90;

import p933rx.AbstractC39923l;
import p933rx.InterfaceC39631f;
import p933rx.exceptions.OnErrorNotImplementedException;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C32792h {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.h$a */
    public static class a<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ InterfaceC39631f f126401f;

        public a(InterfaceC39631f interfaceC39631f) {
            this.f126401f = interfaceC39631f;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f126401f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f126401f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f126401f.onNext(t11);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.h$b */
    public static class b<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ InterfaceC39646b f126402f;

        public b(InterfaceC39646b interfaceC39646b) {
            this.f126402f = interfaceC39646b;
        }

        @Override // p933rx.InterfaceC39631f
        public final void onError(Throwable th2) {
            throw new OnErrorNotImplementedException(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public final void onNext(T t11) {
            this.f126402f.call(t11);
        }

        @Override // p933rx.InterfaceC39631f
        public final void onCompleted() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.h$c */
    public static class c<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ InterfaceC39646b f126403f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC39646b f126404g;

        public c(InterfaceC39646b interfaceC39646b, InterfaceC39646b interfaceC39646b2) {
            this.f126403f = interfaceC39646b;
            this.f126404g = interfaceC39646b2;
        }

        @Override // p933rx.InterfaceC39631f
        public final void onError(Throwable th2) {
            this.f126403f.call(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public final void onNext(T t11) {
            this.f126404g.call(t11);
        }

        @Override // p933rx.InterfaceC39631f
        public final void onCompleted() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.h$d */
    public static class d<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ InterfaceC39645a f126405f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC39646b f126406g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC39646b f126407h;

        public d(InterfaceC39645a interfaceC39645a, InterfaceC39646b interfaceC39646b, InterfaceC39646b interfaceC39646b2) {
            this.f126405f = interfaceC39645a;
            this.f126406g = interfaceC39646b;
            this.f126407h = interfaceC39646b2;
        }

        @Override // p933rx.InterfaceC39631f
        public final void onCompleted() {
            this.f126405f.call();
        }

        @Override // p933rx.InterfaceC39631f
        public final void onError(Throwable th2) {
            this.f126406g.call(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public final void onNext(T t11) {
            this.f126407h.call(t11);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.h$e */
    public static class e<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC39923l f126408f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f126408f = abstractC39923l2;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f126408f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f126408f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f126408f.onNext(t11);
        }
    }

    /* renamed from: a */
    public static <T> AbstractC39923l<T> m133286a(InterfaceC39646b<? super T> interfaceC39646b) {
        if (interfaceC39646b != null) {
            return new b(interfaceC39646b);
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    /* renamed from: b */
    public static <T> AbstractC39923l<T> m133287b(InterfaceC39646b<? super T> interfaceC39646b, InterfaceC39646b<Throwable> interfaceC39646b2) {
        if (interfaceC39646b == null) {
            throw new IllegalArgumentException("onNext can not be null");
        }
        if (interfaceC39646b2 != null) {
            return new c(interfaceC39646b2, interfaceC39646b);
        }
        throw new IllegalArgumentException("onError can not be null");
    }

    /* renamed from: c */
    public static <T> AbstractC39923l<T> m133288c(InterfaceC39646b<? super T> interfaceC39646b, InterfaceC39646b<Throwable> interfaceC39646b2, InterfaceC39645a interfaceC39645a) {
        if (interfaceC39646b == null) {
            throw new IllegalArgumentException("onNext can not be null");
        }
        if (interfaceC39646b2 == null) {
            throw new IllegalArgumentException("onError can not be null");
        }
        if (interfaceC39645a != null) {
            return new d(interfaceC39645a, interfaceC39646b2, interfaceC39646b);
        }
        throw new IllegalArgumentException("onComplete can not be null");
    }

    /* renamed from: e */
    public static <T> AbstractC39923l<T> m133290e(InterfaceC39631f<? super T> interfaceC39631f) {
        return new a(interfaceC39631f);
    }

    /* renamed from: f */
    public static <T> AbstractC39923l<T> m133291f(AbstractC39923l<? super T> abstractC39923l) {
        return new e(abstractC39923l, abstractC39923l);
    }

    public C32792h() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: d */
    public static <T> AbstractC39923l<T> m133289d() {
        return m133290e(C32787c.m133282d());
    }
}
