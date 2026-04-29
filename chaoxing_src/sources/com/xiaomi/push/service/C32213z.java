package com.xiaomi.push.service;

import android.os.Process;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31927ce;
import com.xiaomi.push.C31964do;
import com.xiaomi.push.C31991eo;
import com.xiaomi.push.C31992ep;
import com.xiaomi.push.C32217w;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32213z {

    /* renamed from: a */
    private static final Pattern f124243a = Pattern.compile("([0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3})");

    /* renamed from: a */
    private static long f124241a = 0;

    /* renamed from: a */
    private static ThreadPoolExecutor f124242a = new ThreadPoolExecutor(1, 1, 20, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m131241b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            AbstractC31818b.m128227a("ConnectivityTest: begin to connect to " + str);
            Socket socket = new Socket();
            socket.connect(C31927ce.m128943a(str, 5222), 5000);
            socket.setTcpNoDelay(true);
            AbstractC31818b.m128227a("ConnectivityTest: connect to " + str + " in " + (System.currentTimeMillis() - jCurrentTimeMillis));
            socket.close();
            return true;
        } catch (Throwable th2) {
            AbstractC31818b.m128241d("ConnectivityTest: could not connect to:" + str + " exception: " + th2.getClass().getSimpleName() + " description: " + th2.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public static void m131237a() {
        C31964do.a aVarM130908a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((f124242a.getActiveCount() <= 0 || jCurrentTimeMillis - f124241a >= 1800000) && C31991eo.m129538a().m129545a() && (aVarM130908a = C32170ax.m130899a().m130908a()) != null && aVarM130908a.m129211e() > 0) {
            f124241a = jCurrentTimeMillis;
            m131238a(aVarM130908a.m129200a(), true);
        }
    }

    /* renamed from: a */
    public static void m131238a(final List<String> list, final boolean z11) {
        f124242a.execute(new Runnable() { // from class: com.xiaomi.push.service.z.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                int i11;
                NBSRunnableInstrumentation.preRunMethod(this);
                boolean zM131241b = C32213z.m131241b("www.baidu.com:80");
                Iterator it = list.iterator();
                while (true) {
                    i11 = 1;
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    if (!zM131241b && !C32213z.m131241b(str)) {
                        zM131241b = false;
                    } else {
                        zM131241b = true;
                    }
                    if (zM131241b && !z11) {
                        break;
                    }
                }
                if (!zM131241b) {
                    i11 = 2;
                }
                C31992ep.m129549a(i11);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    private static String m131236a(String str) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        try {
            bufferedReader = new BufferedReader(new FileReader(new File(str)));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append("\n");
                        sb2.append(line);
                    } else {
                        String string = sb2.toString();
                        C32217w.m131249a(bufferedReader);
                        return string;
                    }
                }
            } catch (Exception unused) {
                C32217w.m131249a(bufferedReader);
                return null;
            } catch (Throwable th3) {
                th2 = th3;
                C32217w.m131249a(bufferedReader);
                throw th2;
            }
        } catch (Exception unused2) {
            bufferedReader = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th2 = th4;
        }
    }

    /* renamed from: b */
    public static void m131240b() throws Throwable {
        String strM131236a = m131236a("/proc/self/net/tcp");
        if (!TextUtils.isEmpty(strM131236a)) {
            AbstractC31818b.m128227a("dump tcp for uid = " + Process.myUid());
            AbstractC31818b.m128227a(strM131236a);
        }
        String strM131236a2 = m131236a("/proc/self/net/tcp6");
        if (TextUtils.isEmpty(strM131236a2)) {
            return;
        }
        AbstractC31818b.m128227a("dump tcp6 for uid = " + Process.myUid());
        AbstractC31818b.m128227a(strM131236a2);
    }
}
