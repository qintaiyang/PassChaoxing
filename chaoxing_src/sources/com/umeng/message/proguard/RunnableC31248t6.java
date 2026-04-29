package com.umeng.message.proguard;

import android.os.SystemClock;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.t6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31248t6 implements Runnable {

    /* renamed from: a */
    public final String f120248a;

    /* renamed from: b */
    public final ArrayList f120249b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    public final void m126825a(InterfaceC31247t5 interfaceC31247t5) {
        synchronized (C31249t7.class) {
            this.f120249b.add(0, interfaceC31247t5);
        }
    }

    public RunnableC31248t6(String str, C31245t3 c31245t3) {
        ArrayList arrayList = new ArrayList();
        this.f120249b = arrayList;
        this.f120248a = str;
        arrayList.add(c31245t3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            m126826a(this.f120248a);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoDownload"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
        synchronized (C31249t7.class) {
            try {
                this.f120249b.clear();
            } catch (Throwable th3) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th3;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: a */
    public final void m126826a(String str) throws Throwable {
        InputStream inputStream;
        int contentLength;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        long j11;
        long j12;
        File fileM126787a = AbstractC31176n0.m126787a(str);
        int i11 = 0;
        if (fileM126787a.exists() && fileM126787a.length() > 512) {
            AbstractC31172m7.m126776b(new RunnableC31251t9(fileM126787a));
            synchronized (C31249t7.class) {
                try {
                    ArrayList arrayList = this.f120249b;
                    int size = arrayList.size();
                    while (i11 < size) {
                        Object obj = arrayList.get(i11);
                        i11++;
                        ((InterfaceC31247t5) obj).onSuccess(fileM126787a.getPath());
                    }
                } finally {
                }
            }
            return;
        }
        File file = new File(fileM126787a.getParent(), fileM126787a.getName() + ".tmp");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
                try {
                    try {
                        httpURLConnection.setConnectTimeout(30000);
                        httpURLConnection.setReadTimeout(30000);
                        inputStream = httpURLConnection.getInputStream();
                        contentLength = httpURLConnection.getContentLength();
                        fileOutputStream = new FileOutputStream(file);
                        bArr = new byte[8192];
                        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoDownload"), AbstractC31242t0.m126822a("video contentLength:" + contentLength));
                        j11 = 0L;
                        j12 = 0L;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    while (true) {
                        int i12 = inputStream.read(bArr);
                        if (i12 == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, i11, i12);
                        long j13 = jElapsedRealtime;
                        j11 += i12;
                        if (contentLength > 0) {
                            try {
                                long j14 = (100 * j11) / contentLength;
                                if (j12 != j14) {
                                    if (j14 % 50 == 0) {
                                        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoDownload"), AbstractC31242t0.m126822a("video download progress:" + j14));
                                    }
                                    j12 = j14;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        jElapsedRealtime = j13;
                        i11 = 0;
                        th = th3;
                        httpURLConnection.disconnect();
                        throw th;
                    }
                    long j15 = jElapsedRealtime;
                    fileOutputStream.flush();
                    AbstractC31194o7.m126793a(fileOutputStream);
                    AbstractC31194o7.m126793a(inputStream);
                    fileM126787a.delete();
                    file.renameTo(fileM126787a);
                    AbstractC31172m7.m126776b(new RunnableC31251t9(fileM126787a));
                    synchronized (C31249t7.class) {
                        try {
                            ArrayList arrayList2 = this.f120249b;
                            int size2 = arrayList2.size();
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj2 = arrayList2.get(i13);
                                i13++;
                                ((InterfaceC31247t5) obj2).onSuccess(fileM126787a.getPath());
                            }
                        } finally {
                        }
                    }
                    httpURLConnection.disconnect();
                    C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoDownload"), AbstractC31242t0.m126822a("video download consume:", Long.valueOf(SystemClock.elapsedRealtime() - j15)));
                } catch (IOException e11) {
                    e = e11;
                    file.delete();
                    Object[] objArr = {"video download error:", e.getMessage()};
                    C31295x9 c31295x9 = C31295x9.f120368d;
                    c31295x9.mo2396e(AbstractC31242t0.m126821a("VideoDownload"), AbstractC31242t0.m126822a(objArr));
                    c31295x9.mo2398i(AbstractC31242t0.m126821a("VideoDownload"), AbstractC31242t0.m126822a("video download consume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)));
                    synchronized (C31249t7.class) {
                        try {
                            ArrayList arrayList3 = this.f120249b;
                            int size3 = arrayList3.size();
                            int i14 = 0;
                            while (i14 < size3) {
                                Object obj3 = arrayList3.get(i14);
                                i14++;
                                new IOException("download video:" + str + " failed!");
                                ((InterfaceC31247t5) obj3).mo126744a();
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoDownload"), AbstractC31242t0.m126822a("video download consume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)));
                throw th;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (Throwable th5) {
            th = th5;
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoDownload"), AbstractC31242t0.m126822a("video download consume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)));
            throw th;
        }
    }
}
