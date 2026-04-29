package com.baidu.platform.comapi.bmsdk;

import com.baidu.platform.comapi.util.MapTaskManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BmObject {
    private static final boolean DEBUG = false;
    private String mName;
    protected final int mObjType;
    private String mTag;
    protected final long nativeInstance;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.bmsdk.BmObject$a */
    public class RunnableC5142a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ long f14653a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5142a(long j11) {
            this.f14653a = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            BmObject.nativeFinalizer(this.f14653a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private BmObject() {
        this.mName = "";
        this.mTag = "";
        this.mObjType = 0;
        this.nativeInstance = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeFinalizer(long j11);

    private static native boolean nativeSetLayerTag(long j11, String str);

    private void dispose() {
        long j11 = this.nativeInstance;
        if (j11 != 0) {
            MapTaskManager.getSingleThreadPool().submit(new RunnableC5142a(j11));
        }
    }

    public String getName() {
        return this.mName;
    }

    public long getNativeInstance() {
        return this.nativeInstance;
    }

    public int getObjType() {
        return this.mObjType;
    }

    public String getTag() {
        return this.mTag;
    }

    public boolean setLayerTag(String str) {
        return nativeSetLayerTag(this.nativeInstance, str);
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    public void finalize() throws Throwable {
        try {
            dispose();
            super.finalize();
        } catch (Throwable unused) {
            super.finalize();
        }
    }

    public BmObject(int i11, long j11) {
        this.mName = "";
        this.mTag = "";
        this.mObjType = i11;
        this.nativeInstance = j11;
    }

    private void printDebugFinalize() {
    }

    private void printDebugNew() {
    }
}
