package junit.extensions;

import junit.framework.C35220j;
import junit.framework.InterfaceC35216f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: junit.extensions.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35207b extends C35208c {

    /* renamed from: b */
    public int f133038b;

    @Override // junit.extensions.C35208c, junit.framework.InterfaceC35216f
    public void run(C35220j c35220j) {
        for (int i11 = 0; i11 < this.f133038b && !c35220j.shouldStop(); i11++) {
            super.run(c35220j);
        }
    }

    @Override // junit.extensions.C35208c
    public String toString() {
        return super.toString() + "(repeated)";
    }

    public C35207b(InterfaceC35216f interfaceC35216f, int i11) {
        super(interfaceC35216f);
        if (i11 >= 0) {
            this.f133038b = i11;
            return;
        }
        throw new IllegalArgumentException("Repetition count must be >= 0");
    }

    @Override // junit.extensions.C35208c, junit.framework.InterfaceC35216f
    public int countTestCases() {
        return super.countTestCases() * this.f133038b;
    }
}
