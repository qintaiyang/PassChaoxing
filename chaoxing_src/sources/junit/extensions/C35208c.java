package junit.extensions;

import junit.framework.C35211a;
import junit.framework.C35220j;
import junit.framework.InterfaceC35216f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: junit.extensions.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35208c extends C35211a implements InterfaceC35216f {

    /* renamed from: a */
    public InterfaceC35216f f133039a;

    /* renamed from: M */
    public void m140039M(C35220j c35220j) {
        this.f133039a.run(c35220j);
    }

    /* renamed from: N */
    public InterfaceC35216f m140040N() {
        return this.f133039a;
    }

    public int countTestCases() {
        return this.f133039a.countTestCases();
    }

    public String toString() {
        return this.f133039a.toString();
    }

    public C35208c(InterfaceC35216f interfaceC35216f) {
        this.f133039a = interfaceC35216f;
    }

    public void run(C35220j c35220j) {
        m140039M(c35220j);
    }
}
