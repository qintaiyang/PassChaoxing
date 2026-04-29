package y40;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.Enumeration;
import junit.framework.AssertionFailedError;
import junit.framework.C35218h;
import junit.framework.C35220j;
import junit.framework.InterfaceC35216f;
import junit.framework.InterfaceC35219i;
import x40.AbstractC41305a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41543a implements InterfaceC35219i {

    /* renamed from: a */
    public PrintStream f150928a;

    /* renamed from: b */
    public int f150929b = 0;

    /* renamed from: c */
    public synchronized void m168073c(C35220j c35220j, long j11) {
        m168081k(j11);
        m168078h(c35220j);
        m168079i(c35220j);
        m168080j(c35220j);
    }

    /* renamed from: b */
    public PrintStream m168072b() {
        return this.f150928a;
    }

    /* renamed from: g */
    public void m168077g(Enumeration<C35218h> enumeration, int i11, String str) {
        if (i11 == 0) {
            return;
        }
        if (i11 == 1) {
            m168072b().println("There was " + i11 + " " + str + Constants.COLON_SEPARATOR);
        } else {
            m168072b().println("There were " + i11 + " " + str + "s:");
        }
        int i12 = 1;
        while (enumeration.hasMoreElements()) {
            m168074d(enumeration.nextElement(), i12);
            i12++;
        }
    }

    public C41543a(PrintStream printStream) {
        this.f150928a = printStream;
    }

    /* renamed from: a */
    public String m168071a(long j11) {
        return NumberFormat.getInstance().format(j11 / 1000.0d);
    }

    @Override // junit.framework.InterfaceC35219i
    public void addError(InterfaceC35216f interfaceC35216f, Throwable th2) {
        m168072b().print(ExifInterface.LONGITUDE_EAST);
    }

    @Override // junit.framework.InterfaceC35219i
    public void addFailure(InterfaceC35216f interfaceC35216f, AssertionFailedError assertionFailedError) {
        m168072b().print("F");
    }

    /* renamed from: d */
    public void m168074d(C35218h c35218h, int i11) {
        m168075e(c35218h, i11);
        m168076f(c35218h);
    }

    /* renamed from: e */
    public void m168075e(C35218h c35218h, int i11) {
        m168072b().print(i11 + ") " + c35218h.m140140b());
    }

    /* renamed from: f */
    public void m168076f(C35218h c35218h) {
        m168072b().print(AbstractC41305a.m167092e(c35218h.m140143e()));
    }

    /* renamed from: h */
    public void m168078h(C35220j c35220j) {
        m168077g(c35220j.errors(), c35220j.errorCount(), "error");
    }

    /* renamed from: i */
    public void m168079i(C35220j c35220j) {
        m168077g(c35220j.failures(), c35220j.failureCount(), C10256w.f34831j);
    }

    /* renamed from: j */
    public void m168080j(C35220j c35220j) {
        String str;
        if (c35220j.wasSuccessful()) {
            m168072b().println();
            m168072b().print("OK");
            PrintStream printStreamM168072b = m168072b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" (");
            sb2.append(c35220j.runCount());
            sb2.append(" test");
            if (c35220j.runCount() == 1) {
                str = "";
            } else {
                str = "s";
            }
            sb2.append(str);
            sb2.append(")");
            printStreamM168072b.println(sb2.toString());
        } else {
            m168072b().println();
            m168072b().println("FAILURES!!!");
            m168072b().println("Tests run: " + c35220j.runCount() + ",  Failures: " + c35220j.failureCount() + ",  Errors: " + c35220j.errorCount());
        }
        m168072b().println();
    }

    /* renamed from: k */
    public void m168081k(long j11) {
        m168072b().println();
        m168072b().println("Time: " + m168071a(j11));
    }

    /* renamed from: l */
    public void m168082l() {
        m168072b().println();
        m168072b().println("<RETURN> to continue");
    }

    @Override // junit.framework.InterfaceC35219i
    public void startTest(InterfaceC35216f interfaceC35216f) {
        m168072b().print(C3734b.f7400h);
        int i11 = this.f150929b;
        this.f150929b = i11 + 1;
        if (i11 >= 40) {
            m168072b().println();
            this.f150929b = 0;
        }
    }

    @Override // junit.framework.InterfaceC35219i
    public void endTest(InterfaceC35216f interfaceC35216f) {
    }
}
