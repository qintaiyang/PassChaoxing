package com.baidu.xclient.gdid.p206j;

import java.io.PrintWriter;
import java.io.StringWriter;

/* renamed from: com.baidu.xclient.gdid.j.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5388f {
    /* renamed from: b */
    public static String m17143b(Throwable th2) {
        try {
            StringWriter stringWriter = new StringWriter(1024);
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th2.printStackTrace(printWriter);
            printWriter.close();
            return stringWriter.toString();
        } catch (Throwable th3) {
            m17142a(th3);
            return "";
        }
    }

    /* renamed from: a */
    public static void m17142a(Throwable th2) {
        th2.printStackTrace();
    }
}
