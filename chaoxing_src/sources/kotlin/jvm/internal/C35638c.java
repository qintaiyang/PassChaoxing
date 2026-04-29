package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC35372e0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35638c extends AbstractC35372e0 {

    /* renamed from: a */
    @NotNull
    public final char[] f133645a;

    /* renamed from: b */
    public int f133646b;

    public C35638c(@NotNull char[] array) {
        C35645f0.m144276p(array, "array");
        this.f133645a = array;
    }

    @Override // kotlin.collections.AbstractC35372e0
    /* renamed from: c */
    public char mo142487c() {
        try {
            char[] cArr = this.f133645a;
            int i11 = this.f133646b;
            this.f133646b = i11 + 1;
            return cArr[i11];
        } catch (ArrayIndexOutOfBoundsException e11) {
            this.f133646b--;
            throw new NoSuchElementException(e11.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f133646b < this.f133645a.length;
    }
}
