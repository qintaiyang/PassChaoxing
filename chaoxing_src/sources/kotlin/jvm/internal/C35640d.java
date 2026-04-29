package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC35414s0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35640d extends AbstractC35414s0 {

    /* renamed from: a */
    @NotNull
    public final double[] f133647a;

    /* renamed from: b */
    public int f133648b;

    public C35640d(@NotNull double[] array) {
        C35645f0.m144276p(array, "array");
        this.f133647a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f133648b < this.f133647a.length;
    }

    @Override // kotlin.collections.AbstractC35414s0
    public double nextDouble() {
        try {
            double[] dArr = this.f133647a;
            int i11 = this.f133648b;
            this.f133648b = i11 + 1;
            return dArr[i11];
        } catch (ArrayIndexOutOfBoundsException e11) {
            this.f133648b--;
            throw new NoSuchElementException(e11.getMessage());
        }
    }
}
