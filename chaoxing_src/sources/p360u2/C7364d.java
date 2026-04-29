package p360u2;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p319q2.C6671a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7364d {

    /* renamed from: a */
    public static String f22932a = "";

    /* renamed from: b */
    public static String f22933b = "";

    /* renamed from: c */
    public static String f22934c = "";

    /* renamed from: a */
    public static synchronized void m24576a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        m24579d(arrayList);
    }

    /* renamed from: b */
    public static synchronized void m24577b(String str, String str2, String str3) {
        f22932a = str;
        f22933b = str2;
        f22934c = str3;
    }

    /* renamed from: c */
    public static synchronized void m24578c(Throwable th) {
        String string;
        try {
            ArrayList arrayList = new ArrayList();
            if (th != null) {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                string = stringWriter.toString();
            } else {
                string = "";
            }
            arrayList.add(string);
            m24579d(arrayList);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    public static synchronized void m24579d(List<String> list) {
        try {
            if (!C6671a.m22033d(f22933b) && !C6671a.m22033d(f22934c)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(f22934c);
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    stringBuffer.append(", " + it.next());
                }
                stringBuffer.append("\n");
                try {
                    File file = new File(f22932a);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(f22932a, f22933b);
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
