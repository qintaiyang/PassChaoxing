package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC35365c0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35634a extends AbstractC35365c0 {

    /* renamed from: a */
    @NotNull
    public final boolean[] f133641a;

    /* renamed from: b */
    public int f133642b;

    public C35634a(@NotNull boolean[] array) {
        C35645f0.m144276p(array, "array");
        this.f133641a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f133642b < this.f133641a.length;
    }

    @Override // kotlin.collections.AbstractC35365c0
    public boolean nextBoolean() {
        try {
            boolean[] zArr = this.f133641a;
            int i11 = this.f133642b;
            this.f133642b = i11 + 1;
            return zArr[i11];
        } catch (ArrayIndexOutOfBoundsException e11) {
            this.f133642b--;
            throw new NoSuchElementException(e11.getMessage());
        }
    }
}
