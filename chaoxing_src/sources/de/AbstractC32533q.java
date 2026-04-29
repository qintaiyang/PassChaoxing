package de;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import o40.C38092b;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: de.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC32533q<ResultType, RequestType> {

    /* renamed from: a */
    public MediatorLiveData<C32518b<ResultType>> f125885a;

    @MainThread
    /* renamed from: m */
    public abstract boolean m132419m(@NonNull C32518b<RequestType> response);

    @NonNull
    @MainThread
    /* renamed from: n */
    public abstract LiveData<ResultType> m132420n();

    @NonNull
    @MainThread
    /* renamed from: o */
    public abstract LiveData<C32518b<RequestType>> m132421o();

    @WorkerThread
    /* renamed from: r */
    public abstract void m132424r(@NonNull RequestType data);

    @MainThread
    /* renamed from: s */
    public boolean m132425s(@Nullable ResultType data) {
        return true;
    }

    /* renamed from: i */
    public static /* synthetic */ void m132415i(final AbstractC32533q abstractC32533q, LiveData liveData, Object obj) {
        abstractC32533q.f125885a.removeSource(liveData);
        if (abstractC32533q.m132425s(obj)) {
            abstractC32533q.m132418l(liveData);
        } else {
            abstractC32533q.f125885a.addSource(liveData, new Observer() { // from class: de.n
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    this.f125881a.f125885a.setValue(C32518b.m132372k(obj2));
                }
            });
        }
    }

    /* renamed from: k */
    public final LiveData<C32518b<ResultType>> m132417k() {
        return this.f125885a;
    }

    /* renamed from: l */
    public final void m132418l(final LiveData<ResultType> cacheData) {
        this.f125885a.addSource(cacheData, new Observer() { // from class: de.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f125882a.f125885a.setValue(C32518b.m132370i(obj));
            }
        });
        this.f125885a.addSource(m132421o(), new Observer() { // from class: de.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AbstractC32533q.m132412f(this.f125883a, cacheData, (C32518b) obj);
            }
        });
    }

    @MainThread
    /* renamed from: q */
    public final void m132423q(@NonNull final C32518b<RequestType> response) {
        AbstractC34882z.create(new InterfaceC34336c0() { // from class: de.k
            @Override // io.reactivex.InterfaceC34336c0
            /* renamed from: a */
            public final void mo2138a(InterfaceC34334b0 interfaceC34334b0) {
                AbstractC32533q.m132409c(this.f125877a, response, interfaceC34334b0);
            }
        }).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new InterfaceC39432g() { // from class: de.l
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AbstractC32533q abstractC32533q = this.f125879a;
                abstractC32533q.f125885a.addSource(abstractC32533q.m132420n(), new Observer() { // from class: de.g
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj2) {
                        this.f125871a.f125885a.setValue(C32518b.m132372k(obj2));
                    }
                });
            }
        }, new InterfaceC39432g() { // from class: de.m
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AbstractC32533q abstractC32533q = this.f125880a;
                abstractC32533q.f125885a.addSource(abstractC32533q.m132420n(), new Observer() { // from class: de.i
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj2) {
                        C32518b.m132367b(th, obj2);
                    }
                });
            }
        });
    }

    @MainThread
    public AbstractC32533q() {
        MediatorLiveData<C32518b<ResultType>> mediatorLiveData = new MediatorLiveData<>();
        this.f125885a = mediatorLiveData;
        mediatorLiveData.setValue(C32518b.m132369h());
        final LiveData<ResultType> liveDataM132420n = m132420n();
        this.f125885a.addSource(liveDataM132420n, new Observer() { // from class: de.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AbstractC32533q.m132415i(this.f125875a, liveDataM132420n, obj);
            }
        });
    }

    /* renamed from: c */
    public static /* synthetic */ void m132409c(AbstractC32533q abstractC32533q, C32518b c32518b, InterfaceC34334b0 interfaceC34334b0) {
        abstractC32533q.getClass();
        abstractC32533q.m132424r(c32518b.f125855c);
        interfaceC34334b0.onNext(c32518b);
    }

    /* renamed from: f */
    public static /* synthetic */ void m132412f(final AbstractC32533q abstractC32533q, LiveData liveData, final C32518b c32518b) {
        abstractC32533q.getClass();
        if (!c32518b.m132376g() && !c32518b.m132373d()) {
            return;
        }
        if (abstractC32533q.m132419m(c32518b)) {
            abstractC32533q.f125885a.removeSource(liveData);
            abstractC32533q.m132423q(c32518b);
        } else {
            abstractC32533q.m132422p();
            abstractC32533q.f125885a.removeSource(liveData);
            abstractC32533q.f125885a.addSource(liveData, new Observer() { // from class: de.h
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    AbstractC32533q abstractC32533q2 = this.f125872a;
                    C32518b c32518b2 = c32518b;
                    abstractC32533q2.f125885a.setValue(C32518b.m132366a(c32518b2.f125854b, c32518b2.f125856d, obj));
                }
            });
        }
    }

    @MainThread
    /* renamed from: p */
    public void m132422p() {
    }
}
