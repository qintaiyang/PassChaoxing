package com.networkbench.agent.impl.crash;

import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29229i {

    /* renamed from: d */
    private static final int f110258d = 32768;

    /* renamed from: c */
    private static InterfaceC29242e f110257c = C29243f.m117462a();

    /* renamed from: a */
    public static String f110255a = "";

    /* renamed from: b */
    public static int f110256b = 50;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.crash.i$a */
    public static class a extends Thread {

        /* renamed from: a */
        private InputStream f110259a;

        /* renamed from: b */
        private StringBuffer f110260b;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f110259a));
                int length = 32768;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null && (length = length - line.getBytes("UTF-8").length) >= 0) {
                            this.f110260b.append(line);
                            this.f110260b.append("\n");
                        }
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                        throw th2;
                    }
                }
                try {
                    bufferedReader.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            } catch (Throwable th3) {
                C29245h.m117490q("NBSCrashSystemLog run  has an error : " + th3.getMessage());
            }
        }

        public a(InputStream inputStream, StringBuffer stringBuffer) {
            this.f110259a = inputStream;
            this.f110260b = stringBuffer;
        }
    }

    /* renamed from: a */
    public static String m117383a() {
        if (!C29705p.f112229r) {
            f110257c.mo117454a("logcat's switch was disable !");
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i11 = f110256b;
        if (i11 > 100) {
            i11 = 100;
        }
        String str = f110255a;
        if (!m117384a(str)) {
            f110255a = "*:W";
            f110257c.mo117454a("LOG_FILTER's format was wrong,set filter to *:W  !");
        }
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"logcat", "-t", i11 + "", str});
            new a(processExec.getInputStream(), stringBuffer).start();
            new a(processExec.getErrorStream(), stringBuffer).start();
            processExec.waitFor();
        } catch (Throwable th2) {
            try {
                f110257c.mo117454a("Error reading logcat output!" + th2.getLocalizedMessage());
                if (processExec != null) {
                }
            } catch (Throwable th3) {
                if (processExec != null) {
                    processExec.destroy();
                }
                throw th3;
            }
        }
        processExec.destroy();
        return stringBuffer.length() > 32768 ? stringBuffer.substring(0, 32768) : stringBuffer.toString();
    }

    /* renamed from: a */
    private static boolean m117384a(String str) {
        String[] strArr = {"*:S", "*:V", "*:D", "*:I", "*:W", "*:E"};
        if (!str.contains("*:")) {
            return true;
        }
        for (int i11 = 0; i11 < 6; i11++) {
            if (str.trim().endsWith(strArr[i11])) {
                return true;
            }
        }
        return false;
    }
}
