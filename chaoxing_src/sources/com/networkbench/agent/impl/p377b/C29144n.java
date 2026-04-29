package com.networkbench.agent.impl.p377b;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.agent.impl.util.p430b.C29691f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29144n {

    /* renamed from: a */
    private static final InterfaceC29242e f109945a = C29243f.m117462a();

    /* renamed from: b */
    private static final int f109946b = 50;

    /* renamed from: c */
    private String f109947c = "";

    /* renamed from: d */
    private String f109948d = "Dear developer,a slowly operation is blocking the main thread.";

    /* renamed from: a */
    public String m117028a() {
        return this.f109947c;
    }

    /* renamed from: a */
    private ActivityManager.ProcessErrorStateInfo m117026a(Context context, long j11) throws InterruptedException {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        long j12 = j11 / 500;
        int i11 = 0;
        while (true) {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.condition == 2) {
                        return processErrorStateInfo;
                    }
                }
            }
            try {
                Thread.sleep(500L);
            } catch (Exception e11) {
                f109945a.mo117460d("geteErrorStateInfo e = " + e11);
            }
            int i12 = i11 + 1;
            if (i11 >= j12) {
                return null;
            }
            i11 = i12;
        }
    }

    /* renamed from: d */
    private String m117027d() {
        return new C29691f(50).m119743b();
    }

    /* renamed from: b */
    public String m117030b() {
        return this.f109948d;
    }

    /* renamed from: c */
    public String m117031c() {
        return m117027d();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m117029a(Context context) throws C29693d {
        ActivityManager.ProcessErrorStateInfo processErrorStateInfoM117026a;
        if (context == null) {
            return;
        }
        try {
            processErrorStateInfoM117026a = m117026a(context, 20000L);
            if (processErrorStateInfoM117026a != null) {
                try {
                    if (processErrorStateInfoM117026a.pid == Process.myPid()) {
                        String str = processErrorStateInfoM117026a.shortMsg;
                        this.f109947c = processErrorStateInfoM117026a.longMsg;
                        this.f109948d = str;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    f109945a.mo117460d(th.getMessage());
                    if (processErrorStateInfoM117026a != null) {
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            processErrorStateInfoM117026a = null;
        }
        if (processErrorStateInfoM117026a != null) {
            throw new C29693d("not catch ProcessErrorStateInfo");
        }
    }
}
