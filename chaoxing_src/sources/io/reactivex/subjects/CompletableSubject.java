package io.reactivex.subjects;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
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
public final class CompletableSubject extends AbstractC34329a implements InterfaceC34337d {

    /* renamed from: d */
    public static final CompletableDisposable[] f132187d = new CompletableDisposable[0];

    /* renamed from: e */
    public static final CompletableDisposable[] f132188e = new CompletableDisposable[0];

    /* renamed from: c */
    public Throwable f132191c;

    /* renamed from: b */
    public final AtomicBoolean f132190b = new AtomicBoolean();

    /* renamed from: a */
    public final AtomicReference<CompletableDisposable[]> f132189a = new AtomicReference<>(f132187d);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CompletableDisposable extends AtomicReference<CompletableSubject> implements InterfaceC34340b {
        private static final long serialVersionUID = -7650903191002190468L;
        final InterfaceC34337d downstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            CompletableSubject andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m138702o1(this);
            }
        }

        public CompletableDisposable(InterfaceC34337d interfaceC34337d, CompletableSubject completableSubject) {
            this.downstream = interfaceC34337d;
            lazySet(completableSubject);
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
    /* renamed from: i1 */
    public static CompletableSubject m138695i1() {
        return new CompletableSubject();
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        CompletableDisposable completableDisposable = new CompletableDisposable(interfaceC34337d, this);
        interfaceC34337d.onSubscribe(completableDisposable);
        if (m138696h1(completableDisposable)) {
            if (completableDisposable.isDisposed()) {
                m138702o1(completableDisposable);
            }
        } else {
            Throwable th2 = this.f132191c;
            if (th2 != null) {
                interfaceC34337d.onError(th2);
            } else {
                interfaceC34337d.onComplete();
            }
        }
    }

    /* renamed from: h1 */
    public boolean m138696h1(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.f132189a.get();
            if (completableDisposableArr == f132188e) {
                return false;
            }
            int length = completableDisposableArr.length;
            completableDisposableArr2 = new CompletableDisposable[length + 1];
            System.arraycopy(completableDisposableArr, 0, completableDisposableArr2, 0, length);
            completableDisposableArr2[length] = completableDisposable;
        } while (!C0959k.m1530a(this.f132189a, completableDisposableArr, completableDisposableArr2));
        return true;
    }

    @InterfaceC38910f
    /* renamed from: j1 */
    public Throwable m138697j1() {
        if (this.f132189a.get() == f132188e) {
            return this.f132191c;
        }
        return null;
    }

    /* renamed from: k1 */
    public boolean m138698k1() {
        return this.f132189a.get() == f132188e && this.f132191c == null;
    }

    /* renamed from: l1 */
    public boolean m138699l1() {
        return this.f132189a.get().length != 0;
    }

    /* renamed from: m1 */
    public boolean m138700m1() {
        return this.f132189a.get() == f132188e && this.f132191c != null;
    }

    /* renamed from: n1 */
    public int m138701n1() {
        return this.f132189a.get().length;
    }

    /* renamed from: o1 */
    public void m138702o1(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.f132189a.get();
            int length = completableDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (completableDisposableArr[i11] == completableDisposable) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                completableDisposableArr2 = f132187d;
            } else {
                CompletableDisposable[] completableDisposableArr3 = new CompletableDisposable[length - 1];
                System.arraycopy(completableDisposableArr, 0, completableDisposableArr3, 0, i11);
                System.arraycopy(completableDisposableArr, i11 + 1, completableDisposableArr3, i11, (length - i11) - 1);
                completableDisposableArr2 = completableDisposableArr3;
            }
        } while (!C0959k.m1530a(this.f132189a, completableDisposableArr, completableDisposableArr2));
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onComplete() {
        if (this.f132190b.compareAndSet(false, true)) {
            for (CompletableDisposable completableDisposable : this.f132189a.getAndSet(f132188e)) {
                completableDisposable.downstream.onComplete();
            }
        }
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f132190b.compareAndSet(false, true)) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132191c = th2;
        for (CompletableDisposable completableDisposable : this.f132189a.getAndSet(f132188e)) {
            completableDisposable.downstream.onError(th2);
        }
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (this.f132189a.get() == f132188e) {
            interfaceC34340b.dispose();
        }
    }
}
