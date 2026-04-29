package com.umeng.analytics.process;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DBFileTraversalUtil {

    /* renamed from: a */
    private static ExecutorService f118700a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static FileLockUtil f118701b = new FileLockUtil();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.process.DBFileTraversalUtil$a */
    public interface InterfaceC30858a {
        /* renamed from: a */
        void mo125831a();
    }

    public static void traverseDBFiles(String str, final FileLockCallback fileLockCallback, final InterfaceC30858a interfaceC30858a) {
        final File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            f118700a.execute(new Runnable() { // from class: com.umeng.analytics.process.DBFileTraversalUtil.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        for (File file2 : file.listFiles()) {
                            if (file2.getName().endsWith(InterfaceC30862a.f118723d)) {
                                DBFileTraversalUtil.f118701b.doFileOperateion(file2, fileLockCallback);
                                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> file: " + file2.getName());
                            }
                        }
                        InterfaceC30858a interfaceC30858a2 = interfaceC30858a;
                        if (interfaceC30858a2 != null) {
                            interfaceC30858a2.mo125831a();
                        }
                    } catch (Throwable unused) {
                    }
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> end *** ");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }
}
