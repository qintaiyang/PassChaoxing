package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35646g<T> implements Iterator<T>, InterfaceC39452a {

    /* renamed from: a */
    @NotNull
    public final T[] f133659a;

    /* renamed from: b */
    public int f133660b;

    public C35646g(@NotNull T[] array) {
        C35645f0.m144276p(array, "array");
        this.f133659a = array;
    }

    @NotNull
    /* renamed from: a */
    public final T[] m144287a() {
        return this.f133659a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f133660b < this.f133659a.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f133659a;
            int i11 = this.f133660b;
            this.f133660b = i11 + 1;
            return tArr[i11];
        } catch (ArrayIndexOutOfBoundsException e11) {
            this.f133660b--;
            throw new NoSuchElementException(e11.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
