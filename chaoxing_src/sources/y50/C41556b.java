package y50;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC35372e0;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41556b extends AbstractC35372e0 {

    /* renamed from: a */
    public final int f150961a;

    /* renamed from: b */
    public final int f150962b;

    /* renamed from: c */
    public boolean f150963c;

    /* renamed from: d */
    public int f150964d;

    @Override // kotlin.collections.AbstractC35372e0
    /* renamed from: c */
    public char mo142487c() {
        int i11 = this.f150964d;
        if (i11 != this.f150962b) {
            this.f150964d = this.f150961a + i11;
        } else {
            if (!this.f150963c) {
                throw new NoSuchElementException();
            }
            this.f150963c = false;
        }
        return (char) i11;
    }

    /* renamed from: d */
    public final int m168132d() {
        return this.f150961a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f150963c;
    }

    public C41556b(char c11, char c12, int i11) {
        this.f150961a = i11;
        this.f150962b = c12;
        boolean z11 = false;
        if (i11 <= 0 ? C35645f0.m144280t(c11, c12) >= 0 : C35645f0.m144280t(c11, c12) <= 0) {
            z11 = true;
        }
        this.f150963c = z11;
        this.f150964d = z11 ? c11 : c12;
    }
}
