package kotlin.sequences;

import h50.C33548f;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36627n<T> extends AbstractC36629o<T> implements Iterator<T>, InterfaceC35446e<C35487h2>, InterfaceC39452a {

    /* renamed from: a */
    public int f136388a;

    /* renamed from: b */
    @Nullable
    public T f136389b;

    /* renamed from: c */
    @Nullable
    public Iterator<? extends T> f136390c;

    /* renamed from: d */
    @Nullable
    public InterfaceC35446e<? super C35487h2> f136391d;

    @Override // kotlin.sequences.AbstractC36629o
    @Nullable
    /* renamed from: a */
    public Object mo149569a(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        this.f136389b = t11;
        this.f136388a = 3;
        this.f136391d = interfaceC35446e;
        Object objM143544l = C35460b.m143544l();
        if (objM143544l == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return objM143544l == C35460b.m143544l() ? objM143544l : C35487h2.f133515a;
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    @NotNull
    public InterfaceC35450i getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i11 = this.f136388a;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2 || i11 == 3) {
                        return true;
                    }
                    if (i11 == 4) {
                        return false;
                    }
                    throw m149571i();
                }
                Iterator<? extends T> it = this.f136390c;
                C35645f0.m144273m(it);
                if (it.hasNext()) {
                    this.f136388a = 2;
                    return true;
                }
                this.f136390c = null;
            }
            this.f136388a = 5;
            InterfaceC35446e<? super C35487h2> interfaceC35446e = this.f136391d;
            C35645f0.m144273m(interfaceC35446e);
            this.f136391d = null;
            C35487h2 c35487h2 = C35487h2.f133515a;
            Result.C35324a c35324a = Result.Companion;
            interfaceC35446e.resumeWith(Result.m170506constructorimpl(c35487h2));
        }
    }

    /* renamed from: i */
    public final Throwable m149571i() {
        int i11 = this.f136388a;
        if (i11 == 4) {
            return new NoSuchElementException();
        }
        if (i11 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f136388a);
    }

    @Nullable
    /* renamed from: j */
    public final InterfaceC35446e<C35487h2> m149572j() {
        return this.f136391d;
    }

    /* renamed from: l */
    public final void m149574l(@Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        this.f136391d = interfaceC35446e;
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i11 = this.f136388a;
        if (i11 == 0 || i11 == 1) {
            return m149573k();
        }
        if (i11 == 2) {
            this.f136388a = 1;
            Iterator<? extends T> it = this.f136390c;
            C35645f0.m144273m(it);
            return it.next();
        }
        if (i11 != 3) {
            throw m149571i();
        }
        this.f136388a = 0;
        T t11 = this.f136389b;
        this.f136389b = null;
        return t11;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.sequences.AbstractC36629o
    @Nullable
    /* renamed from: d */
    public Object mo149570d(@NotNull Iterator<? extends T> it, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        if (!it.hasNext()) {
            return C35487h2.f133515a;
        }
        this.f136390c = it;
        this.f136388a = 2;
        this.f136391d = interfaceC35446e;
        Object objM143544l = C35460b.m143544l();
        if (objM143544l == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        if (objM143544l == C35460b.m143544l()) {
            return objM143544l;
        }
        return C35487h2.f133515a;
    }

    /* renamed from: k */
    public final T m149573k() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    public void resumeWith(@NotNull Object obj) throws Throwable {
        C35328a1.m140697n(obj);
        this.f136388a = 4;
    }
}
