package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC35369d0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35636b extends AbstractC35369d0 {

    /* renamed from: a */
    @NotNull
    public final byte[] f133643a;

    /* renamed from: b */
    public int f133644b;

    public C35636b(@NotNull byte[] array) {
        C35645f0.m144276p(array, "array");
        this.f133643a = array;
    }

    @Override // kotlin.collections.AbstractC35369d0
    /* renamed from: g */
    public byte mo142485g() {
        try {
            byte[] bArr = this.f133643a;
            int i11 = this.f133644b;
            this.f133644b = i11 + 1;
            return bArr[i11];
        } catch (ArrayIndexOutOfBoundsException e11) {
            this.f133644b--;
            throw new NoSuchElementException(e11.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f133644b < this.f133643a.length;
    }
}
