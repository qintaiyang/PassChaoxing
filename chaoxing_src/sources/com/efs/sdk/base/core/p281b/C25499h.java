package com.efs.sdk.base.core.p281b;

import android.content.Context;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.C25535a;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.ProcessUtil;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.b.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25499h {

    /* renamed from: b */
    static FileLock f97133b;

    /* renamed from: a */
    volatile int f97134a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.b.h$a */
    public static class a {

        /* renamed from: a */
        private static final C25499h f97137a = new C25499h(0);
    }

    public /* synthetic */ C25499h(byte b11) {
        this();
    }

    /* renamed from: a */
    public final boolean m104273a() {
        if (this.f97134a == 2) {
            return true;
        }
        if (this.f97134a != 0) {
            return false;
        }
        m104272a(ControllerCenter.getGlobalEnvStruct().mAppContext);
        return false;
    }

    private C25499h() {
        this.f97134a = 0;
        m104272a(ControllerCenter.getGlobalEnvStruct().mAppContext);
    }

    /* renamed from: a */
    private synchronized void m104272a(final Context context) {
        Log.m104367w("efs.send_log", "tryFileLock start! ");
        this.f97134a = 1;
        new Thread(new Runnable() { // from class: com.efs.sdk.base.core.b.h.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                FileLock fileLockLock;
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    File fileM104370a = C25535a.m104370a(context);
                    if (!fileM104370a.exists()) {
                        fileM104370a.mkdirs();
                    }
                    File file = new File(fileM104370a.getPath() + File.separator + "sendlock");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    do {
                        fileLockLock = new FileOutputStream(file).getChannel().lock();
                        C25499h.f97133b = fileLockLock;
                    } while (!fileLockLock.isValid());
                    Log.m104367w("efs.send_log", "tryFileLock sendlock sucess! processname: " + ProcessUtil.getCurrentProcessName());
                    C25499h.this.f97134a = 2;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Exception e11) {
                    Log.m104367w("efs.send_log", "tryFileLock fail! " + e11.getMessage());
                    C25499h.this.f97134a = 0;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }).start();
    }
}
