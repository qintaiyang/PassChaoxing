package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC35366c1;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35644f extends AbstractC35366c1 {

    /* renamed from: a */
    @NotNull
    public final int[] f133657a;

    /* renamed from: b */
    public int f133658b;

    public C35644f(@NotNull int[] array) {
        C35645f0.m144276p(array, "array");
        this.f133657a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f133658b < this.f133657a.length;
    }

    @Override // kotlin.collections.AbstractC35366c1
    public int nextInt() {
        try {
            int[] iArr = this.f133657a;
            int i11 = this.f133658b;
            this.f133658b = i11 + 1;
            return iArr[i11];
        } catch (ArrayIndexOutOfBoundsException e11) {
            this.f133658b--;
            throw new NoSuchElementException(e11.getMessage());
        }
    }
}
