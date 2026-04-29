package e90;

import p336rx.AbstractC7140l;
import p336rx.InterfaceC6848f;
import p336rx.exceptions.OnErrorNotImplementedException;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C5821h {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.h$a */
    public static class a<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ InterfaceC6848f f18260f;

        public a(InterfaceC6848f interfaceC6848f) {
            this.f18260f = interfaceC6848f;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f18260f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f18260f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f18260f.onNext(t9);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.h$b */
    public static class b<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ InterfaceC6863b f18261f;

        public b(InterfaceC6863b interfaceC6863b) {
            this.f18261f = interfaceC6863b;
        }

        @Override // p336rx.InterfaceC6848f
        public final void onError(Throwable th) {
            throw new OnErrorNotImplementedException(th);
        }

        @Override // p336rx.InterfaceC6848f
        public final void onNext(T t9) {
            this.f18261f.call(t9);
        }

        @Override // p336rx.InterfaceC6848f
        public final void onCompleted() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.h$c */
    public static class c<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ InterfaceC6863b f18262f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC6863b f18263g;

        public c(InterfaceC6863b interfaceC6863b, InterfaceC6863b interfaceC6863b2) {
            this.f18262f = interfaceC6863b;
            this.f18263g = interfaceC6863b2;
        }

        @Override // p336rx.InterfaceC6848f
        public final void onError(Throwable th) {
            this.f18262f.call(th);
        }

        @Override // p336rx.InterfaceC6848f
        public final void onNext(T t9) {
            this.f18263g.call(t9);
        }

        @Override // p336rx.InterfaceC6848f
        public final void onCompleted() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.h$d */
    public static class d<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ InterfaceC6862a f18264f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC6863b f18265g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC6863b f18266h;

        public d(InterfaceC6862a interfaceC6862a, InterfaceC6863b interfaceC6863b, InterfaceC6863b interfaceC6863b2) {
            this.f18264f = interfaceC6862a;
            this.f18265g = interfaceC6863b;
            this.f18266h = interfaceC6863b2;
        }

        @Override // p336rx.InterfaceC6848f
        public final void onCompleted() {
            this.f18264f.call();
        }

        @Override // p336rx.InterfaceC6848f
        public final void onError(Throwable th) {
            this.f18265g.call(th);
        }

        @Override // p336rx.InterfaceC6848f
        public final void onNext(T t9) {
            this.f18266h.call(t9);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.h$e */
    public static class e<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC7140l f18267f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f18267f = abstractC7140l2;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f18267f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f18267f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f18267f.onNext(t9);
        }
    }

    /* renamed from: a */
    public static <T> AbstractC7140l<T> m19599a(InterfaceC6863b<? super T> interfaceC6863b) {
        if (interfaceC6863b != null) {
            return new b(interfaceC6863b);
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    /* renamed from: b */
    public static <T> AbstractC7140l<T> m19600b(InterfaceC6863b<? super T> interfaceC6863b, InterfaceC6863b<Throwable> interfaceC6863b2) {
        if (interfaceC6863b == null) {
            throw new IllegalArgumentException("onNext can not be null");
        }
        if (interfaceC6863b2 != null) {
            return new c(interfaceC6863b2, interfaceC6863b);
        }
        throw new IllegalArgumentException("onError can not be null");
    }

    /* renamed from: c */
    public static <T> AbstractC7140l<T> m19601c(InterfaceC6863b<? super T> interfaceC6863b, InterfaceC6863b<Throwable> interfaceC6863b2, InterfaceC6862a interfaceC6862a) {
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

    /* renamed from: e */
    public static <T> AbstractC7140l<T> m19603e(InterfaceC6848f<? super T> interfaceC6848f) {
        return new a(interfaceC6848f);
    }

    /* renamed from: f */
    public static <T> AbstractC7140l<T> m19604f(AbstractC7140l<? super T> abstractC7140l) {
        return new e(abstractC7140l, abstractC7140l);
    }

    public C5821h() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: d */
    public static <T> AbstractC7140l<T> m19602d() {
        return m19603e(C5816c.m19595d());
    }
}
