package com.baidu.xclient.gdid.p173j;

import java.io.PrintWriter;
import java.io.StringWriter;

/* renamed from: com.baidu.xclient.gdid.j.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4862f {
    /* renamed from: b */
    public static String m13862b(Throwable th) {
        try {
            StringWriter stringWriter = new StringWriter(1024);
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            printWriter.close();
            return stringWriter.toString();
        } catch (Throwable th2) {
            m13861a(th2);
            return "";
        }
    }

    /* renamed from: a */
    public static void m13861a(Throwable th) {
        th.printStackTrace();
    }
}
