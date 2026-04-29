package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.util.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36546n<T> extends AbstractC36535c<T> {

    /* renamed from: a */
    @NotNull
    public final T f136191a;

    /* renamed from: b */
    public final int f136192b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.n$a */
    public static final class a implements Iterator<T>, InterfaceC39452a {

        /* renamed from: a */
        public boolean f136193a = true;

        /* renamed from: b */
        public final /* synthetic */ C36546n<T> f136194b;

        public a(C36546n<T> c36546n) {
            this.f136194b = c36546n;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f136193a;
        }

        @Override // java.util.Iterator
        @NotNull
        public T next() {
            if (!this.f136193a) {
                throw new NoSuchElementException();
            }
            this.f136193a = false;
            return this.f136194b.m149101h();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36535c
    /* renamed from: a */
    public int mo149088a() {
        return 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36546n(@NotNull T value, int i11) {
        super(null);
        C35645f0.m144276p(value, "value");
        this.f136191a = value;
        this.f136192b = i11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36535c
    /* renamed from: c */
    public void mo149089c(int i11, @NotNull T value) {
        C35645f0.m144276p(value, "value");
        throw new IllegalStateException();
    }

    /* renamed from: d */
    public final int m149100d() {
        return this.f136192b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36535c
    @Nullable
    public T get(int i11) {
        if (i11 == this.f136192b) {
            return this.f136191a;
        }
        return null;
    }

    @NotNull
    /* renamed from: h */
    public final T m149101h() {
        return this.f136191a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36535c, java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
