package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.t9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31251t9 implements Runnable {

    /* renamed from: a */
    public final File f120252a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31251t9(File file) {
        this.f120252a = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            AbstractC31176n0.m126788a(this.f120252a);
            File parentFile = this.f120252a.getParentFile();
            ArrayList arrayList = new ArrayList();
            File[] fileArrListFiles = parentFile != null ? parentFile.listFiles() : null;
            if (fileArrListFiles != null) {
                Collections.addAll(arrayList, fileArrListFiles);
                Collections.sort(arrayList, new C31174m9());
            }
            int size = arrayList.size();
            long length = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                length += ((File) obj).length();
            }
            int size2 = arrayList.size();
            int size3 = arrayList.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj2 = arrayList.get(i12);
                i12++;
                File file = (File) obj2;
                if (System.currentTimeMillis() - file.lastModified() >= 259200000 || length >= 268435456 || size2 >= 30) {
                    long length2 = file.length();
                    if (file.delete()) {
                        size2--;
                        length -= length2;
                        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a(""), AbstractC31242t0.m126822a("cache file deleted:" + file));
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a(""), AbstractC31242t0.m126822a("check file error:", th2.getMessage()));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
