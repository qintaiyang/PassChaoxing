package io.reactivex.subjects;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeSubject<T> extends AbstractC34860q<T> implements InterfaceC34876t<T> {

    /* renamed from: e */
    public static final MaybeDisposable[] f132192e = new MaybeDisposable[0];

    /* renamed from: f */
    public static final MaybeDisposable[] f132193f = new MaybeDisposable[0];

    /* renamed from: c */
    public T f132196c;

    /* renamed from: d */
    public Throwable f132197d;

    /* renamed from: b */
    public final AtomicBoolean f132195b = new AtomicBoolean();

    /* renamed from: a */
    public final AtomicReference<MaybeDisposable<T>[]> f132194a = new AtomicReference<>(f132192e);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MaybeDisposable<T> extends AtomicReference<MaybeSubject<T>> implements InterfaceC34340b {
        private static final long serialVersionUID = -7650903191002190468L;
        final InterfaceC34876t<? super T> downstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            MaybeSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m138712l(this);
            }
        }

        public MaybeDisposable(InterfaceC34876t<? super T> interfaceC34876t, MaybeSubject<T> maybeSubject) {
            this.downstream = interfaceC34876t;
            lazySet(maybeSubject);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == null) {
                return true;
            }
            return false;
        }
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: d */
    public static <T> MaybeSubject<T> m138703d() {
        return new MaybeSubject<>();
    }

    /* renamed from: b */
    public boolean m138704b(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable<T>[] maybeDisposableArr;
        MaybeDisposable[] maybeDisposableArr2;
        do {
            maybeDisposableArr = this.f132194a.get();
            if (maybeDisposableArr == f132193f) {
                return false;
            }
            int length = maybeDisposableArr.length;
            maybeDisposableArr2 = new MaybeDisposable[length + 1];
            System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr2, 0, length);
            maybeDisposableArr2[length] = maybeDisposable;
        } while (!C0959k.m1530a(this.f132194a, maybeDisposableArr, maybeDisposableArr2));
        return true;
    }

    @InterfaceC38910f
    /* renamed from: e */
    public Throwable m138705e() {
        if (this.f132194a.get() == f132193f) {
            return this.f132197d;
        }
        return null;
    }

    @InterfaceC38910f
    /* renamed from: f */
    public T m138706f() {
        if (this.f132194a.get() == f132193f) {
            return this.f132196c;
        }
        return null;
    }

    /* renamed from: g */
    public boolean m138707g() {
        return this.f132194a.get() == f132193f && this.f132196c == null && this.f132197d == null;
    }

    /* renamed from: h */
    public boolean m138708h() {
        return this.f132194a.get().length != 0;
    }

    /* renamed from: i */
    public boolean m138709i() {
        return this.f132194a.get() == f132193f && this.f132197d != null;
    }

    /* renamed from: j */
    public boolean m138710j() {
        return this.f132194a.get() == f132193f && this.f132196c != null;
    }

    /* renamed from: k */
    public int m138711k() {
        return this.f132194a.get().length;
    }

    /* renamed from: l */
    public void m138712l(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable<T>[] maybeDisposableArr;
        MaybeDisposable[] maybeDisposableArr2;
        do {
            maybeDisposableArr = this.f132194a.get();
            int length = maybeDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (maybeDisposableArr[i11] == maybeDisposable) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                maybeDisposableArr2 = f132192e;
            } else {
                MaybeDisposable[] maybeDisposableArr3 = new MaybeDisposable[length - 1];
                System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr3, 0, i11);
                System.arraycopy(maybeDisposableArr, i11 + 1, maybeDisposableArr3, i11, (length - i11) - 1);
                maybeDisposableArr2 = maybeDisposableArr3;
            }
        } while (!C0959k.m1530a(this.f132194a, maybeDisposableArr, maybeDisposableArr2));
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onComplete() {
        if (this.f132195b.compareAndSet(false, true)) {
            for (MaybeDisposable<T> maybeDisposable : this.f132194a.getAndSet(f132193f)) {
                maybeDisposable.downstream.onComplete();
            }
        }
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f132195b.compareAndSet(false, true)) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132197d = th2;
        for (MaybeDisposable<T> maybeDisposable : this.f132194a.getAndSet(f132193f)) {
            maybeDisposable.downstream.onError(th2);
        }
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (this.f132194a.get() == f132193f) {
            interfaceC34340b.dispose();
        }
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onSuccess(T t11) {
        C34394a.m138170g(t11, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132195b.compareAndSet(false, true)) {
            this.f132196c = t11;
            for (MaybeDisposable<T> maybeDisposable : this.f132194a.getAndSet(f132193f)) {
                maybeDisposable.downstream.onSuccess(t11);
            }
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        MaybeDisposable<T> maybeDisposable = new MaybeDisposable<>(interfaceC34876t, this);
        interfaceC34876t.onSubscribe(maybeDisposable);
        if (m138704b(maybeDisposable)) {
            if (maybeDisposable.isDisposed()) {
                m138712l(maybeDisposable);
                return;
            }
            return;
        }
        Throwable th2 = this.f132197d;
        if (th2 != null) {
            interfaceC34876t.onError(th2);
            return;
        }
        T t11 = this.f132196c;
        if (t11 == null) {
            interfaceC34876t.onComplete();
        } else {
            interfaceC34876t.onSuccess(t11);
        }
    }
}
