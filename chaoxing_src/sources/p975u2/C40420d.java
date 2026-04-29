package p975u2;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40420d {

    /* renamed from: a */
    public static String f147369a = "";

    /* renamed from: b */
    public static String f147370b = "";

    /* renamed from: c */
    public static String f147371c = "";

    /* renamed from: a */
    public static synchronized void m164294a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        m164297d(arrayList);
    }

    /* renamed from: b */
    public static synchronized void m164295b(String str, String str2, String str3) {
        f147369a = str;
        f147370b = str2;
        f147371c = str3;
    }

    /* renamed from: c */
    public static synchronized void m164296c(Throwable th2) {
        String string;
        try {
            ArrayList arrayList = new ArrayList();
            if (th2 != null) {
                StringWriter stringWriter = new StringWriter();
                th2.printStackTrace(new PrintWriter(stringWriter));
                string = stringWriter.toString();
            } else {
                string = "";
            }
            arrayList.add(string);
            m164297d(arrayList);
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* renamed from: d */
    public static synchronized void m164297d(List<String> list) {
        try {
            if (!C39171a.m159571d(f147370b) && !C39171a.m159571d(f147371c)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(f147371c);
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    stringBuffer.append(", " + it.next());
                }
                stringBuffer.append("\n");
                try {
                    File file = new File(f147369a);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(f147369a, f147370b);
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    FileWriter fileWriter = ((long) stringBuffer.length()) + file2.length() <= 51200 ? new FileWriter(file2, true) : new FileWriter(file2);
                    fileWriter.write(stringBuffer.toString());
                    fileWriter.flush();
                    fileWriter.close();
                } catch (Exception unused) {
                }
            }
        } finally {
        }
    }
}
