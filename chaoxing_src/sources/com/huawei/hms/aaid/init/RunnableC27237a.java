package com.huawei.hms.aaid.init;

import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.huawei.hms.aaid.init.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC27237a implements Runnable {

    /* renamed from: a */
    private Context f102531a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27237a(Context context) {
        this.f102531a = context;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:22:0x009f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // java.lang.Runnable
    public void run() {
        /*
            r8 = this;
            java.lang.String r0 = "push kit sdk not exists"
            java.lang.String r1 = "AutoInit"
            com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation.preRunMethod(r8)
            com.huawei.hms.aaid.constant.ErrorEnum r2 = com.huawei.hms.aaid.constant.ErrorEnum.SUCCESS     // Catch: java.lang.Exception -> L30
            int r2 = r2.getInternalCode()     // Catch: java.lang.Exception -> L30
            r3 = 0
            android.content.Context r4 = r8.f102531a     // Catch: java.lang.Exception -> L30 com.huawei.hms.common.ApiException -> L32
            com.huawei.hms.aaid.HmsInstanceId r4 = com.huawei.hms.aaid.HmsInstanceId.getInstance(r4)     // Catch: java.lang.Exception -> L30 com.huawei.hms.common.ApiException -> L32
            android.content.Context r5 = r8.f102531a     // Catch: java.lang.Exception -> L30 com.huawei.hms.common.ApiException -> L32
            java.lang.String r5 = com.huawei.hms.utils.Util.getAppId(r5)     // Catch: java.lang.Exception -> L30 com.huawei.hms.common.ApiException -> L32
            java.lang.String r3 = r4.getToken(r5, r3)     // Catch: java.lang.Exception -> L30 com.huawei.hms.common.ApiException -> L32
            java.lang.String r4 = "Push init succeed"
            com.huawei.hms.support.log.HMSLog.m112536i(r1, r4)     // Catch: java.lang.Exception -> L30 com.huawei.hms.common.ApiException -> L32
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L30 com.huawei.hms.common.ApiException -> L32
            if (r4 == 0) goto L3d
            com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation.sufRunMethod(r8)
            return
        L30:
            r0 = move-exception
            goto La3
        L32:
            r2 = move-exception
            int r2 = r2.getStatusCode()     // Catch: java.lang.Exception -> L30
            java.lang.String r4 = "new Push init failed"
            com.huawei.hms.support.log.HMSLog.m112534e(r1, r4)     // Catch: java.lang.Exception -> L30
        L3d:
            android.content.Context r4 = r8.f102531a     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            android.content.Context r5 = r8.f102531a     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            r6 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo(r5, r6)     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            android.os.Bundle r4 = r4.metaData     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            if (r4 == 0) goto L9b
            java.lang.String r5 = "com.huawei.hms.client.service.name:push"
            java.lang.String r4 = r4.getString(r5)     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            if (r4 == 0) goto L9b
            android.content.Intent r4 = new android.content.Intent     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            java.lang.String r5 = "com.huawei.push.action.MESSAGING_EVENT"
            r4.<init>(r5)     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            android.content.Context r5 = r8.f102531a     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            r4.setPackage(r5)     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            android.os.Bundle r5 = new android.os.Bundle     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            r5.<init>()     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            java.lang.String r6 = "message_type"
            java.lang.String r7 = "new_token"
            r5.putString(r6, r7)     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            java.lang.String r6 = "device_token"
            r5.putString(r6, r3)     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            java.lang.String r3 = "error"
            r5.putInt(r3, r2)     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            com.huawei.hms.opendevice.k r2 = new com.huawei.hms.opendevice.k     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            r2.<init>()     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            android.content.Context r3 = r8.f102531a     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            boolean r2 = r2.m110664a(r3, r5, r4)     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            if (r2 != 0) goto La9
            java.lang.String r2 = "start service failed"
            com.huawei.hms.support.log.HMSLog.m112534e(r1, r2)     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            goto La9
        L9b:
            com.huawei.hms.support.log.HMSLog.m112536i(r1, r0)     // Catch: java.lang.Exception -> L30 android.content.pm.PackageManager.NameNotFoundException -> L9f
            goto La9
        L9f:
            com.huawei.hms.support.log.HMSLog.m112536i(r1, r0)     // Catch: java.lang.Exception -> L30
            goto La9
        La3:
            java.lang.String r2 = "Push init failed"
            com.huawei.hms.support.log.HMSLog.m112535e(r1, r2, r0)
        La9:
            com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation.sufRunMethod(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.aaid.init.RunnableC27237a.run():void");
    }
}
