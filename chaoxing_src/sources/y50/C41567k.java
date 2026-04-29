package y50;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC35366c1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41567k extends AbstractC35366c1 {

    /* renamed from: a */
    public final int f150979a;

    /* renamed from: b */
    public final int f150980b;

    /* renamed from: c */
    public boolean f150981c;

    /* renamed from: d */
    public int f150982d;

    /* renamed from: a */
    public final int m168208a() {
        return this.f150979a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f150981c;
    }

    @Override // kotlin.collections.AbstractC35366c1
    public int nextInt() {
        int i11 = this.f150982d;
        if (i11 != this.f150980b) {
            this.f150982d = this.f150979a + i11;
            return i11;
        }
        if (!this.f150981c) {
            throw new NoSuchElementException();
        }
        this.f150981c = false;
        return i11;
    }

    public C41567k(int i11, int i12, int i13) {
        this.f150979a = i13;
        this.f150980b = i12;
        boolean z11 = false;
        if (i13 <= 0 ? i11 >= i12 : i11 <= i12) {
            z11 = true;
        }
        this.f150981c = z11;
        this.f150982d = z11 ? i11 : i12;
    }
}
