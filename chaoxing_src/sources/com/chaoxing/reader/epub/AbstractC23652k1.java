package com.chaoxing.reader.epub;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.reader.util.C23893r;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.schedulers.C34864b;
import o40.C38092b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC23652k1<Params, Result> {

    /* renamed from: a */
    public Params f88049a;

    /* renamed from: b */
    public final C34339a f88050b = new C34339a();

    /* renamed from: c */
    public final MediatorLiveData<C23717z1<Result>> f88051c = new MediatorLiveData<>();

    /* renamed from: d */
    public final AbstractC34882z<C23717z1<Result>> f88052d = AbstractC34882z.create(new a()).subscribeOn(C34864b.m138666a()).observeOn(C38092b.m156823c());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.k1$a */
    public class a implements InterfaceC34336c0<C23717z1<Result>> {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<C23717z1<Result>> emitter) {
            AbstractC23652k1 abstractC23652k1 = AbstractC23652k1.this;
            emitter.onNext(abstractC23652k1.mo94836d(abstractC23652k1.f88049a));
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.k1$b */
    public class b implements InterfaceC34352g0<C23717z1<Result>> {
        public b() {
        }

        @Override // io.reactivex.InterfaceC34352g0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(C23717z1<Result> result) {
            AbstractC23652k1.this.m95505g(result);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            AbstractC23652k1.this.mo95504f();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable e11) {
            AbstractC23652k1.this.m95505g(C23717z1.m95808a(e11.getMessage(), null));
            AbstractC23652k1.this.mo95504f();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b d11) {
        }
    }

    @NonNull
    @WorkerThread
    /* renamed from: d */
    public abstract C23717z1<Result> mo94836d(Params params);

    /* renamed from: e */
    public void mo95503e(Params params) {
        m95505g(C23717z1.m95810j(null));
    }

    /* renamed from: b */
    public final LiveData<C23717z1<Result>> m95501b(Params params) {
        this.f88049a = params;
        mo95503e(params);
        this.f88050b.mo137940c(this.f88052d.doOnEach(new b()).subscribe());
        return this.f88051c;
    }

    /* renamed from: c */
    public void m95502c() {
        this.f88050b.m137942e();
    }

    @MainThread
    /* renamed from: g */
    public void m95505g(C23717z1<Result> newValue) {
        if (C23893r.m97223a(this.f88051c.getValue(), newValue)) {
            return;
        }
        this.f88051c.setValue(newValue);
    }

    /* renamed from: f */
    public void mo95504f() {
    }
}
