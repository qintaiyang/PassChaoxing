package com.efs.sdk.base.core.cache;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.config.remote.C25520b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.C25535a;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.C25542a;
import com.efs.sdk.base.core.util.concurrent.WorkThreadUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.efs.sdk.base.core.cache.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class HandlerC25513b extends Handler implements Runnable {

    /* renamed from: a */
    boolean f97152a;

    /* renamed from: b */
    boolean f97153b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.cache.b$a */
    public static class a {

        /* renamed from: a */
        private static final HandlerC25513b f97154a = new HandlerC25513b(0);
    }

    public /* synthetic */ HandlerC25513b(byte b11) {
        this();
    }

    private HandlerC25513b() {
        super(C25542a.f97280a.getLooper());
        this.f97152a = true;
        this.f97153b = true;
        sendEmptyMessageDelayed(2, 60000L);
    }

    /* renamed from: a */
    public static HandlerC25513b m104287a() {
        return a.f97154a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (message.what != 2) {
            Log.m104367w("efs.cache", "disk listener not support command: " + message.what);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        WorkThreadUtil.submit(this);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        boolean z11;
        NBSRunnableInstrumentation.preRunMethod(this);
        CacheManager.getInstance();
        File fileM104379h = C25535a.m104379h(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (fileM104379h.exists()) {
            for (File file : FileUtil.listFiles(fileM104379h)) {
                if (CacheManager.m104283a(file.getName())) {
                    CacheManager.m104282a(file);
                }
            }
        }
        CacheManager.getInstance();
        File fileM104380i = C25535a.m104380i(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (fileM104380i.exists()) {
            for (File file2 : FileUtil.listFiles(fileM104380i)) {
                if (CacheManager.m104283a(file2.getName())) {
                    CacheManager.m104282a(file2);
                }
            }
        }
        long j11 = Long.parseLong(C25520b.m104308a().m104320a("disk_bytes", "4194304"));
        long folderSize = FileUtil.getFolderSize(C25535a.m104379h(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid())) + FileUtil.getFolderSize(C25535a.m104375d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
        boolean z12 = false;
        if (folderSize < j11) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f97152a = z11;
        if (!z11) {
            Log.m104367w("efs.cache", "Cache Limited! curr " + folderSize + "byte, max " + j11 + " byte.");
        }
        long j12 = Long.parseLong(C25520b.m104308a().m104320a("apm_codelog_store_max", "5")) * 1048576;
        long folderSize2 = FileUtil.getFolderSize(C25535a.m104380i(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid())) + FileUtil.getFolderSize(C25535a.m104376e(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
        if (folderSize2 < j12) {
            z12 = true;
        }
        this.f97153b = z12;
        if (!z12) {
            Log.m104367w("efs.cache", "code log. Cache Limited! curr " + folderSize2 + "byte, max " + j12 + " byte.");
        }
        sendEmptyMessageDelayed(2, 600000L);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
