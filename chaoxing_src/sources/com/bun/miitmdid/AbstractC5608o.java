package com.bun.miitmdid;

import android.app.Activity;
import android.content.Context;
import com.bun.miitmdid.interfaces.IIdProvider;
import com.bun.miitmdid.interfaces.IIdentifierListener;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;

/* renamed from: com.bun.miitmdid.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5608o implements IIdProvider {
    private static final char[] NULL_OAID_CHARS = {'0', '-'};
    public static final String TAG = "BaseProvider";
    private boolean isGetAAID;
    private boolean isGetOAID;
    private boolean isGetVAID;
    private boolean isSupportRequestOAIDPermission;
    public IIdentifierListener mcallback;

    @NBSInstrumented
    /* renamed from: com.bun.miitmdid.o$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public native void run();

        public a() {
        }
    }

    @NBSInstrumented
    /* renamed from: com.bun.miitmdid.o$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public native void run();

        public b() {
        }
    }

    public native Context checkContext(Context context);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void doStartInThreadPool(IIdentifierListener iIdentifierListener);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void doStartSync(IIdentifierListener iIdentifierListener);

    public native boolean isGetAAID();

    public native boolean isGetOAID();

    public native boolean isGetVAID();

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public native boolean isSupportRequestOAIDPermission();

    public native void onSupport(String str, String str2, String str3, boolean z11, boolean z12);

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public native void requestOAIDPermission(Activity activity, int i11);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void setGetIdFlag(boolean z11, boolean z12, boolean z13);

    public native void setSupportRequestOAIDPermission(boolean z11);
}
