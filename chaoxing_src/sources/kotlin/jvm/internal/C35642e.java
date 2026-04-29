package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC35420u0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35642e extends AbstractC35420u0 {

    /* renamed from: a */
    @NotNull
    public final float[] f133654a;

    /* renamed from: b */
    public int f133655b;

    public C35642e(@NotNull float[] array) {
        C35645f0.m144276p(array, "array");
        this.f133654a = array;
    }

    @Override // kotlin.collections.AbstractC35420u0
    /* renamed from: c */
    public float mo143425c() {
        try {
            float[] fArr = this.f133654a;
            int i11 = this.f133655b;
            this.f133655b = i11 + 1;
            return fArr[i11];
        } catch (ArrayIndexOutOfBoundsException e11) {
            this.f133655b--;
            throw new NoSuchElementException(e11.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f133655b < this.f133654a.length;
    }
}
