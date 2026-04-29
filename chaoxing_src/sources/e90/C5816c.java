package e90;

import p336rx.InterfaceC6848f;
import p336rx.exceptions.OnErrorNotImplementedException;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C5816c {

    /* renamed from: a */
    public static final InterfaceC6848f<Object> f18241a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.c$a */
    public static class a implements InterfaceC6848f<Object> {
        @Override // p336rx.InterfaceC6848f
        public final void onError(Throwable th) {
            throw new OnErrorNotImplementedException(th);
        }

        @Override // p336rx.InterfaceC6848f
        public final void onNext(Object obj) {
        }

        @Override // p336rx.InterfaceC6848f
        public final void onCompleted() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.c$b */
    public static class b<T> implements InterfaceC6848f<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6863b f18242a;

        public b(InterfaceC6863b interfaceC6863b) {
            this.f18242a = interfaceC6863b;
        }

        @Override // p336rx.InterfaceC6848f
        public final void onError(Throwable th) {
            throw new OnErrorNotImplementedException(th);
        }

        @Override // p336rx.InterfaceC6848f
        public final void onNext(T t9) {
            this.f18242a.call(t9);
        }

        @Override // p336rx.InterfaceC6848f
        public final void onCompleted() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.c$c */
    public static class c<T> implements InterfaceC6848f<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6863b f18243a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6863b f18244b;

        public c(InterfaceC6863b interfaceC6863b, InterfaceC6863b interfaceC6863b2) {
            this.f18243a = interfaceC6863b;
            this.f18244b = interfaceC6863b2;
        }

        @Override // p336rx.InterfaceC6848f
        public final void onError(Throwable th) {
            this.f18243a.call(th);
        }

        @Override // p336rx.InterfaceC6848f
        public final void onNext(T t9) {
            this.f18244b.call(t9);
        }

        @Override // p336rx.InterfaceC6848f
        public final void onCompleted() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.c$d */
    public static class d<T> implements InterfaceC6848f<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6862a f18245a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6863b f18246b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6863b f18247c;

        public d(InterfaceC6862a interfaceC6862a, InterfaceC6863b interfaceC6863b, InterfaceC6863b interfaceC6863b2) {
            this.f18245a = interfaceC6862a;
            this.f18246b = interfaceC6863b;
            this.f18247c = interfaceC6863b2;
        }

        @Override // p336rx.InterfaceC6848f
        public final void onCompleted() {
            this.f18245a.call();
        }

        @Override // p336rx.InterfaceC6848f
        public final void onError(Throwable th) {
            this.f18246b.call(th);
        }

        @Override // p336rx.InterfaceC6848f
        public final void onNext(T t9) {
            this.f18247c.call(t9);
        }
    }

    /* renamed from: a */
    public static <T> InterfaceC6848f<T> m19592a(InterfaceC6863b<? super T> interfaceC6863b) {
        if (interfaceC6863b != null) {
            return new b(interfaceC6863b);
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    /* renamed from: b */
    public static <T> InterfaceC6848f<T> m19593b(InterfaceC6863b<? super T> interfaceC6863b, InterfaceC6863b<Throwable> interfaceC6863b2) {
        if (interfaceC6863b == null) {
            throw new IllegalArgumentException("onNext can not be null");
        }
        if (interfaceC6863b2 != null) {
            return new c(interfaceC6863b2, interfaceC6863b);
        }
        throw new IllegalArgumentException("onError can not be null");
    }

    /* renamed from: c */
    public static <T> InterfaceC6848f<T> m19594c(InterfaceC6863b<? super T> interfaceC6863b, InterfaceC6863b<Throwable> interfaceC6863b2, InterfaceC6862a interfaceC6862a) {
        if (interfaceC6863b == null) {
            throw new IllegalArgumentException("onNext can not be null");
        }
        if (interfaceC6863b2 == null) {
            throw new IllegalArgumentException("onError can not be null");
        }
        if (interfaceC6862a != null) {
            return new d(interfaceC6862a, interfaceC6863b2, interfaceC6863b);
        }
        throw new IllegalArgumentException("onComplete can not be null");
    }

    /* renamed from: d */
    public static <T> InterfaceC6848f<T> m19595d() {
        return (InterfaceC6848f<T>) f18241a;
    }

    public C5816c() {
        throw new IllegalStateException("No instances!");
    }
}
