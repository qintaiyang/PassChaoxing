package y40;

import java.io.IOException;
import java.io.PrintStream;
import junit.framework.AbstractC35217g;
import junit.framework.C35220j;
import junit.framework.C35221k;
import junit.framework.InterfaceC35216f;
import x40.AbstractC41305a;
import x40.C41307c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y40.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41544b extends AbstractC41305a {

    /* renamed from: g */
    public static final int f150930g = 0;

    /* renamed from: h */
    public static final int f150931h = 1;

    /* renamed from: i */
    public static final int f150932i = 2;

    /* renamed from: f */
    public C41543a f150933f;

    public C41544b() {
        this(System.out);
    }

    /* renamed from: A */
    public C35220j m168087A(InterfaceC35216f interfaceC35216f) {
        return m168088B(interfaceC35216f, false);
    }

    public C41544b(PrintStream printStream) {
        this(new C41543a(printStream));
    }

    /* renamed from: C */
    public static void m168083C(String[] strArr) {
        try {
            if (!new C41544b().m168092J(strArr).wasSuccessful()) {
                System.exit(1);
            }
            System.exit(0);
        } catch (Exception e11) {
            System.err.println(e11.getMessage());
            System.exit(2);
        }
    }

    /* renamed from: E */
    public static C35220j m168084E(InterfaceC35216f interfaceC35216f) {
        return new C41544b().m168087A(interfaceC35216f);
    }

    /* renamed from: F */
    public static void m168085F(Class<? extends AbstractC35217g> cls) {
        m168084E(new C35221k(cls));
    }

    /* renamed from: G */
    public static void m168086G(InterfaceC35216f interfaceC35216f) throws IOException {
        new C41544b().m168088B(interfaceC35216f, true);
    }

    /* renamed from: D */
    public void m168089D(boolean z11) throws IOException {
        if (z11) {
            this.f150933f.m168082l();
            try {
                System.in.read();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: I */
    public void m168091I(C41543a c41543a) {
        this.f150933f = c41543a;
    }

    /* renamed from: J */
    public C35220j m168092J(String[] strArr) throws Exception {
        String strM167106c = "";
        String strSubstring = strM167106c;
        int i11 = 0;
        boolean z11 = false;
        while (i11 < strArr.length) {
            if (strArr[i11].equals("-wait")) {
                z11 = true;
            } else if (strArr[i11].equals("-c")) {
                i11++;
                strM167106c = m167106c(strArr[i11]);
            } else if (strArr[i11].equals("-m")) {
                i11++;
                String str = strArr[i11];
                int iLastIndexOf = str.lastIndexOf(46);
                String strSubstring2 = str.substring(0, iLastIndexOf);
                strSubstring = str.substring(iLastIndexOf + 1);
                strM167106c = strSubstring2;
            } else if (strArr[i11].equals("-v")) {
                System.err.println("JUnit " + C41307c.m167120a() + " by Kent Beck and Erich Gamma");
            } else {
                strM167106c = strArr[i11];
            }
            i11++;
        }
        if (strM167106c.equals("")) {
            throw new Exception("Usage: TestRunner [-wait] testCaseName, where name is the name of the TestCase class");
        }
        try {
            return !strSubstring.equals("") ? m168090H(strM167106c, strSubstring, z11) : m168088B(m167107k(strM167106c), z11);
        } catch (Exception e11) {
            throw new Exception("Could not create and run test suite: " + e11);
        }
    }

    @Override // x40.AbstractC41305a
    /* renamed from: o */
    public void mo167110o(String str) {
        System.err.println(str);
        System.exit(1);
    }

    /* renamed from: z */
    public C35220j m168093z() {
        return new C35220j();
    }

    public C41544b(C41543a c41543a) {
        this.f150933f = c41543a;
    }

    /* renamed from: B */
    public C35220j m168088B(InterfaceC35216f interfaceC35216f, boolean z11) throws IOException {
        C35220j c35220jM168093z = m168093z();
        c35220jM168093z.addListener(this.f150933f);
        long jCurrentTimeMillis = System.currentTimeMillis();
        interfaceC35216f.run(c35220jM168093z);
        this.f150933f.m168073c(c35220jM168093z, System.currentTimeMillis() - jCurrentTimeMillis);
        m168089D(z11);
        return c35220jM168093z;
    }

    /* renamed from: H */
    public C35220j m168090H(String str, String str2, boolean z11) throws Exception {
        return m168088B(C35221k.createTest(m167108l(str).asSubclass(AbstractC35217g.class), str2), z11);
    }

    @Override // x40.AbstractC41305a
    /* renamed from: u */
    public void mo167112u(String str) {
    }

    @Override // x40.AbstractC41305a
    /* renamed from: w */
    public void mo167114w(String str) {
    }

    @Override // x40.AbstractC41305a
    /* renamed from: v */
    public void mo167113v(int i11, InterfaceC35216f interfaceC35216f, Throwable th2) {
    }
}
