package p949sq;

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
/* renamed from: sq.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40084c {

    /* renamed from: a */
    public C34339a f146082a = new C34339a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sq.c$a */
    public class a<T> implements InterfaceC34352g0<T> {

        /* renamed from: a */
        public final /* synthetic */ e f146083a;

        public a(final e val$task) {
            this.f146083a = val$task;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable e11) {
            this.f146083a.mo96467c(e11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f146083a.mo96466b(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b d11) {
            C40084c.this.f146082a.mo137940c(d11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sq.c$b */
    public class b<T> implements InterfaceC34336c0<T> {

        /* renamed from: a */
        public final /* synthetic */ e f146085a;

        public b(final e val$task) {
            this.f146085a = val$task;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<T> emitter) throws Exception {
            try {
                Object objMo96465a = this.f146085a.mo96465a();
                if (objMo96465a != null) {
                    emitter.onNext(objMo96465a);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sq.c$c */
    public class c implements InterfaceC39432g<d> {
        public c() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(d ioTask) throws Exception {
            try {
                ioTask.m162948a();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sq.c$d */
    public static abstract class d {
        /* renamed from: a */
        public abstract void m162948a() throws Exception;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sq.c$e */
    public static abstract class e<T> {
        /* renamed from: a */
        public abstract T mo96465a() throws Exception;

        /* renamed from: b */
        public abstract void mo96466b(T t11);

        /* renamed from: c */
        public abstract void mo96467c(Throwable e11);
    }

    /* renamed from: b */
    public void m162944b() {
        this.f146082a.m137942e();
    }

    /* renamed from: d */
    public <T> void m162946d(final e<T> task) {
        AbstractC34882z.create(new b(task)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new a(task));
    }

    /* renamed from: c */
    public void m162945c(d ioTask) {
        this.f146082a.mo137940c(AbstractC34882z.just(ioTask).observeOn(C34864b.m138669d()).subscribe(new c()));
    }
}
