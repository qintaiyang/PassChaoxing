package e90;

import p933rx.InterfaceC39631f;
import p933rx.exceptions.OnErrorNotImplementedException;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C32787c {

    /* renamed from: a */
    public static final InterfaceC39631f<Object> f126382a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.c$a */
    public static class a implements InterfaceC39631f<Object> {
        @Override // p933rx.InterfaceC39631f
        public final void onError(Throwable th2) {
            throw new OnErrorNotImplementedException(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public final void onNext(Object obj) {
        }

        @Override // p933rx.InterfaceC39631f
        public final void onCompleted() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.c$b */
    public static class b<T> implements InterfaceC39631f<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39646b f126383a;

        public b(InterfaceC39646b interfaceC39646b) {
            this.f126383a = interfaceC39646b;
        }

        @Override // p933rx.InterfaceC39631f
        public final void onError(Throwable th2) {
            throw new OnErrorNotImplementedException(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public final void onNext(T t11) {
            this.f126383a.call(t11);
        }

        @Override // p933rx.InterfaceC39631f
        public final void onCompleted() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.c$c */
    public static class c<T> implements InterfaceC39631f<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39646b f126384a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39646b f126385b;

        public c(InterfaceC39646b interfaceC39646b, InterfaceC39646b interfaceC39646b2) {
            this.f126384a = interfaceC39646b;
            this.f126385b = interfaceC39646b2;
        }

        @Override // p933rx.InterfaceC39631f
        public final void onError(Throwable th2) {
            this.f126384a.call(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public final void onNext(T t11) {
            this.f126385b.call(t11);
        }

        @Override // p933rx.InterfaceC39631f
        public final void onCompleted() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.c$d */
    public static class d<T> implements InterfaceC39631f<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39645a f126386a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39646b f126387b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39646b f126388c;

        public d(InterfaceC39645a interfaceC39645a, InterfaceC39646b interfaceC39646b, InterfaceC39646b interfaceC39646b2) {
            this.f126386a = interfaceC39645a;
            this.f126387b = interfaceC39646b;
            this.f126388c = interfaceC39646b2;
        }

        @Override // p933rx.InterfaceC39631f
        public final void onCompleted() {
            this.f126386a.call();
        }

        @Override // p933rx.InterfaceC39631f
        public final void onError(Throwable th2) {
            this.f126387b.call(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public final void onNext(T t11) {
            this.f126388c.call(t11);
        }
    }

    /* renamed from: a */
    public static <T> InterfaceC39631f<T> m133279a(InterfaceC39646b<? super T> interfaceC39646b) {
        if (interfaceC39646b != null) {
            return new b(interfaceC39646b);
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    /* renamed from: b */
    public static <T> InterfaceC39631f<T> m133280b(InterfaceC39646b<? super T> interfaceC39646b, InterfaceC39646b<Throwable> interfaceC39646b2) {
        if (interfaceC39646b == null) {
            throw new IllegalArgumentException("onNext can not be null");
        }
        if (interfaceC39646b2 != null) {
            return new c(interfaceC39646b2, interfaceC39646b);
        }
        throw new IllegalArgumentException("onError can not be null");
    }

    /* renamed from: c */
    public static <T> InterfaceC39631f<T> m133281c(InterfaceC39646b<? super T> interfaceC39646b, InterfaceC39646b<Throwable> interfaceC39646b2, InterfaceC39645a interfaceC39645a) {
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

    /* renamed from: d */
    public static <T> InterfaceC39631f<T> m133282d() {
        return (InterfaceC39631f<T>) f126382a;
    }

    public C32787c() {
        throw new IllegalStateException("No instances!");
    }
}
