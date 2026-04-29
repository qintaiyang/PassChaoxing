package kotlin.collections;

import java.util.Enumeration;
import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35387j0 extends C35384i0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.j0$a */
    public static final class a<T> implements Iterator<T>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ Enumeration<T> f133433a;

        public a(Enumeration<T> enumeration) {
            this.f133433a = enumeration;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f133433a.hasMoreElements();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.f133433a.nextElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @NotNull
    /* renamed from: h0 */
    public static <T> Iterator<T> m142577h0(@NotNull Enumeration<T> enumeration) {
        C35645f0.m144276p(enumeration, "<this>");
        return new a(enumeration);
    }
}
