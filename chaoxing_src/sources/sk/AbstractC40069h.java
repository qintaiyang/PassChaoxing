package sk;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.reader.util.C23893r;
import de.C32518b;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.schedulers.C34864b;
import o40.C38092b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sk.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class AbstractC40069h<Params, Result> {

    /* renamed from: a */
    public Params f146035a;

    /* renamed from: b */
    public final MediatorLiveData<C32518b<Result>> f146036b = new MediatorLiveData<>();

    /* renamed from: c */
    public AbstractC34882z f146037c = AbstractC34882z.create(new a()).subscribeOn(C34864b.m138666a()).observeOn(C38092b.m156823c());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.h$a */
    public class a implements InterfaceC34336c0<C32518b<Result>> {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<C32518b<Result>> emitter) throws Exception {
            AbstractC40069h abstractC40069h = AbstractC40069h.this;
            emitter.onNext(abstractC40069h.mo162840c(abstractC40069h.f146035a));
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.h$b */
    public class b implements InterfaceC34352g0<C32518b<Result>> {
        public b() {
        }

        @Override // io.reactivex.InterfaceC34352g0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(C32518b<Result> result) {
            AbstractC40069h.this.m162846f(result);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            AbstractC40069h.this.m162845e();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable e11) {
            AbstractC40069h.this.m162846f(C32518b.m132367b(e11, null));
            AbstractC40069h.this.m162845e();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b d11) {
        }
    }

    @NonNull
    @WorkerThread
    /* renamed from: c */
    public abstract C32518b<Result> mo162840c(Params params);

    /* renamed from: d */
    public void m162844d(Params params) {
        m162846f(C32518b.m132370i(null));
    }

    /* renamed from: b */
    public final LiveData<C32518b<Result>> m162843b(Params params) {
        this.f146035a = params;
        m162844d(params);
        this.f146037c.subscribe(new b());
        return this.f146036b;
    }

    @MainThread
    /* renamed from: f */
    public void m162846f(C32518b<Result> newValue) {
        if (C23893r.m97223a(this.f146036b.getValue(), newValue)) {
            return;
        }
        this.f146036b.setValue(newValue);
    }

    /* renamed from: e */
    public void m162845e() {
    }
}
