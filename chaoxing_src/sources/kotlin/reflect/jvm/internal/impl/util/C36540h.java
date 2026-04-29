package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36540h extends AbstractC36535c {

    /* renamed from: a */
    @NotNull
    public static final C36540h f136182a = new C36540h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.h$a */
    public static final class a implements Iterator, InterfaceC39452a {
        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C36540h() {
        super(null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36535c
    /* renamed from: a */
    public int mo149088a() {
        return 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36535c
    @Nullable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Void get(int i11) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36535c
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo149089c(int i11, @NotNull Void value) {
        C35645f0.m144276p(value, "value");
        throw new IllegalStateException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36535c, java.lang.Iterable
    @NotNull
    public Iterator iterator() {
        return new a();
    }
}
