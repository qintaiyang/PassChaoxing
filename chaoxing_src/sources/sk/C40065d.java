package sk;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.schedulers.C34864b;
import o40.C38092b;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sk.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40065d {

    /* renamed from: a */
    public C34339a f146018a = new C34339a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.d$a */
    public class a<T> implements InterfaceC34352g0<T> {

        /* renamed from: a */
        public final /* synthetic */ e f146019a;

        public a(final e val$task) {
            this.f146019a = val$task;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable e11) {
            this.f146019a.m162829c(e11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f146019a.m162828b(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b d11) {
            C40065d.this.f146018a.mo137940c(d11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.d$b */
    public class b<T> implements InterfaceC34336c0<T> {

        /* renamed from: a */
        public final /* synthetic */ e f146021a;

        public b(final e val$task) {
            this.f146021a = val$task;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<T> emitter) throws Exception {
            Object objM162827a = this.f146021a.m162827a();
            if (objM162827a == null) {
                throw new Exception("data is null");
            }
            emitter.onNext(objM162827a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.d$c */
    public class c implements InterfaceC39432g<d> {
        public c() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(d ioTask) throws Exception {
            ioTask.mo162826a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.d$d */
    public static abstract class d {
        /* renamed from: a */
        public abstract void mo162826a() throws Exception;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.d$e */
    public static abstract class e<T> {
        /* renamed from: a */
        public abstract T m162827a() throws Exception;

        /* renamed from: b */
        public abstract void m162828b(T t11);

        /* renamed from: c */
        public abstract void m162829c(Throwable e11);
    }

    /* renamed from: b */
    public void m162822b() {
        this.f146018a.m137942e();
    }

    /* renamed from: d */
    public <T> void m162824d(final e<T> task) {
        AbstractC34882z.create(new b(task)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new a(task));
    }

    /* renamed from: c */
    public void m162823c(d ioTask) {
        this.f146018a.mo137940c(AbstractC34882z.just(ioTask).observeOn(C34864b.m138669d()).subscribe(new c()));
    }
}
