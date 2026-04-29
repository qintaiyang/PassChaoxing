package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC35370d1;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35652j extends AbstractC35370d1 {

    /* renamed from: a */
    @NotNull
    public final long[] f133666a;

    /* renamed from: b */
    public int f133667b;

    public C35652j(@NotNull long[] array) {
        C35645f0.m144276p(array, "array");
        this.f133666a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f133667b < this.f133666a.length;
    }

    @Override // kotlin.collections.AbstractC35370d1
    public long nextLong() {
        try {
            long[] jArr = this.f133666a;
            int i11 = this.f133667b;
            this.f133667b = i11 + 1;
            return jArr[i11];
        } catch (ArrayIndexOutOfBoundsException e11) {
            this.f133667b--;
            throw new NoSuchElementException(e11.getMessage());
        }
    }
}
