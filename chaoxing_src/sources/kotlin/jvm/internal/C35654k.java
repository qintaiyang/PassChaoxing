package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC35430x1;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35654k extends AbstractC35430x1 {

    /* renamed from: a */
    @NotNull
    public final short[] f133669a;

    /* renamed from: b */
    public int f133670b;

    public C35654k(@NotNull short[] array) {
        C35645f0.m144276p(array, "array");
        this.f133669a = array;
    }

    @Override // kotlin.collections.AbstractC35430x1
    /* renamed from: c */
    public short mo143462c() {
        try {
            short[] sArr = this.f133669a;
            int i11 = this.f133670b;
            this.f133670b = i11 + 1;
            return sArr[i11];
        } catch (ArrayIndexOutOfBoundsException e11) {
            this.f133670b--;
            throw new NoSuchElementException(e11.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f133670b < this.f133669a.length;
    }
}
