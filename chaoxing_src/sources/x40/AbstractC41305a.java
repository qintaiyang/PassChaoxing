package x40;

import com.alibaba.android.arouter.utils.C3734b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.text.NumberFormat;
import java.util.Properties;
import junit.framework.AssertionFailedError;
import junit.framework.C35212b;
import junit.framework.C35221k;
import junit.framework.InterfaceC35216f;
import junit.framework.InterfaceC35219i;
import org.junit.internal.Throwables;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC41305a implements InterfaceC35219i {

    /* renamed from: b */
    public static final String f150028b = "suite";

    /* renamed from: c */
    public static Properties f150029c = null;

    /* renamed from: d */
    public static int f150030d = m167094g("maxmessage", 500);

    /* renamed from: e */
    public static boolean f150031e = true;

    /* renamed from: a */
    public boolean f150032a = true;

    /* renamed from: n */
    public static void m167098n() throws Throwable {
        FileInputStream fileInputStream;
        Throwable th2;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(m167097j());
                try {
                    m167101s(new Properties(m167096i()));
                    m167096i().load(fileInputStream);
                    fileInputStream.close();
                } catch (IOException unused) {
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 == null) {
                        return;
                    }
                    fileInputStream2.close();
                } catch (SecurityException unused2) {
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 == null) {
                        return;
                    }
                    fileInputStream2.close();
                } catch (Throwable th3) {
                    th2 = th3;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th2;
                }
            } catch (IOException unused4) {
            }
        } catch (IOException unused5) {
        } catch (SecurityException unused6) {
        } catch (Throwable th4) {
            fileInputStream = null;
            th2 = th4;
        }
    }

    @Override // junit.framework.InterfaceC35219i
    public synchronized void addError(InterfaceC35216f interfaceC35216f, Throwable th2) {
        mo167113v(1, interfaceC35216f, th2);
    }

    @Override // junit.framework.InterfaceC35219i
    public synchronized void addFailure(InterfaceC35216f interfaceC35216f, AssertionFailedError assertionFailedError) {
        mo167113v(2, interfaceC35216f, assertionFailedError);
    }

    @Override // junit.framework.InterfaceC35219i
    public synchronized void endTest(InterfaceC35216f interfaceC35216f) {
        mo167112u(interfaceC35216f.toString());
    }

    /* renamed from: m */
    public String m167109m(String[] strArr) {
        String strM167106c = null;
        int i11 = 0;
        while (i11 < strArr.length) {
            if (strArr[i11].equals("-noloading")) {
                m167111q(false);
            } else if (strArr[i11].equals("-nofilterstack")) {
                f150031e = false;
            } else if (strArr[i11].equals("-c")) {
                i11++;
                if (strArr.length > i11) {
                    strM167106c = m167106c(strArr[i11]);
                } else {
                    System.out.println("Missing Test class name");
                }
            } else {
                strM167106c = strArr[i11];
            }
            i11++;
        }
        return strM167106c;
    }

    /* renamed from: o */
    public abstract void mo167110o(String str);

    @Override // junit.framework.InterfaceC35219i
    public synchronized void startTest(InterfaceC35216f interfaceC35216f) {
        mo167114w(interfaceC35216f.toString());
    }

    /* renamed from: u */
    public abstract void mo167112u(String str);

    /* renamed from: v */
    public abstract void mo167113v(int i11, InterfaceC35216f interfaceC35216f, Throwable th2);

    /* renamed from: w */
    public abstract void mo167114w(String str);

    /* renamed from: d */
    public static boolean m167091d(String str) {
        String[] strArr = {"junit.framework.TestCase", "junit.framework.TestResult", "junit.framework.TestSuite", "junit.framework.Assert.", "junit.swingui.TestRunner", "junit.awtui.TestRunner", "junit.textui.TestRunner", "java.lang.reflect.Method.invoke("};
        for (int i11 = 0; i11 < 8; i11++) {
            if (str.indexOf(strArr[i11]) > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public static Properties m167096i() throws Throwable {
        if (f150029c == null) {
            Properties properties = new Properties();
            f150029c = properties;
            properties.put("loading", C40111a.f146200j);
            f150029c.put("filterstack", C40111a.f146200j);
            m167098n();
        }
        return f150029c;
    }

    /* renamed from: j */
    public static File m167097j() {
        return new File(System.getProperty("user.home"), "junit.properties");
    }

    /* renamed from: p */
    public static void m167099p() throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(m167097j());
        try {
            m167096i().store(fileOutputStream, "");
        } finally {
            fileOutputStream.close();
        }
    }

    /* renamed from: s */
    public static void m167101s(Properties properties) {
        f150029c = properties;
    }

    /* renamed from: t */
    public static boolean m167102t() {
        return (m167095h("filterstack").equals(C40111a.f146200j) && f150031e) ? false : true;
    }

    /* renamed from: x */
    public static String m167103x(String str) {
        if (f150030d == -1 || str.length() <= f150030d) {
            return str;
        }
        return str.substring(0, f150030d) + C35212b.f133044f;
    }

    /* renamed from: c */
    public String m167106c(String str) {
        return str.startsWith("Default package for") ? str.substring(str.lastIndexOf(C3734b.f7400h) + 1) : str;
    }

    /* renamed from: k */
    public InterfaceC35216f m167107k(String str) throws NoSuchMethodException, SecurityException {
        if (str.length() <= 0) {
            m167104a();
            return null;
        }
        try {
            Class<?> clsM167108l = m167108l(str);
            try {
                Method method = clsM167108l.getMethod(f150028b, null);
                if (!Modifier.isStatic(method.getModifiers())) {
                    mo167110o("Suite() method must be static");
                    return null;
                }
                try {
                    InterfaceC35216f interfaceC35216f = (InterfaceC35216f) method.invoke(null, null);
                    if (interfaceC35216f == null) {
                        return interfaceC35216f;
                    }
                    m167104a();
                    return interfaceC35216f;
                } catch (IllegalAccessException e11) {
                    mo167110o("Failed to invoke suite():" + e11.toString());
                    return null;
                } catch (InvocationTargetException e12) {
                    mo167110o("Failed to invoke suite():" + e12.getTargetException().toString());
                    return null;
                }
            } catch (Exception unused) {
                m167104a();
                return new C35221k(clsM167108l);
            }
        } catch (ClassNotFoundException e13) {
            String message = e13.getMessage();
            if (message != null) {
                str = message;
            }
            mo167110o("Class not found \"" + str + "\"");
            return null;
        } catch (Exception e14) {
            mo167110o("Error: " + e14.toString());
            return null;
        }
    }

    /* renamed from: q */
    public void m167111q(boolean z11) {
        this.f150032a = z11;
    }

    /* renamed from: y */
    public boolean m167115y() {
        return m167095h("loading").equals(C40111a.f146200j) && this.f150032a;
    }

    /* renamed from: e */
    public static String m167092e(String str) throws IOException {
        if (!m167102t()) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        if (!m167091d(line)) {
                            printWriter.println(line);
                        }
                    } else {
                        return stringWriter.toString();
                    }
                } catch (Exception unused) {
                    return str;
                }
            }
        } else {
            return str;
        }
    }

    /* renamed from: f */
    public static String m167093f(Throwable th2) {
        return m167092e(Throwables.getStacktrace(th2));
    }

    /* renamed from: g */
    public static int m167094g(String str, int i11) {
        String strM167095h = m167095h(str);
        if (strM167095h == null) {
            return i11;
        }
        try {
            return Integer.parseInt(strM167095h);
        } catch (NumberFormatException unused) {
            return i11;
        }
    }

    /* renamed from: h */
    public static String m167095h(String str) {
        return m167096i().getProperty(str);
    }

    /* renamed from: r */
    public static void m167100r(String str, String str2) {
        m167096i().put(str, str2);
    }

    /* renamed from: b */
    public String m167105b(long j11) {
        return NumberFormat.getInstance().format(j11 / 1000.0d);
    }

    /* renamed from: l */
    public Class<?> m167108l(String str) throws ClassNotFoundException {
        return Class.forName(str);
    }

    /* renamed from: a */
    public void m167104a() {
    }
}
