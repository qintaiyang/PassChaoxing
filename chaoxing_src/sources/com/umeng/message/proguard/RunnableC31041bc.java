package com.umeng.message.proguard;

import android.app.Application;
import android.content.Intent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.UmengMessageService;
import com.umeng.message.api.UPushRegisterCallback;
import com.umeng.message.common.UPLog;
import java.lang.ref.WeakReference;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.bc */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31041bc implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Application f119804a;

    /* renamed from: b */
    public final /* synthetic */ String f119805b;

    /* renamed from: c */
    public final /* synthetic */ UPushRegisterCallback f119806c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31041bc(Application application, String str, UPushRegisterCallback uPushRegisterCallback) {
        this.f119804a = application;
        this.f119805b = str;
        this.f119806c = uPushRegisterCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Future future;
        NBSRunnableInstrumentation.preRunMethod(this);
        String strM126609a = "";
        try {
            MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(this.f119804a);
            strM126609a = messageSharedPrefs.m126609a();
            String str = this.f119805b;
            if (str != null && strM126609a != null && !str.equals(strM126609a)) {
                String str2 = this.f119805b;
                if (str2 == null) {
                    messageSharedPrefs.f119613b.m126879b(RemoteMessageConst.DEVICE_TOKEN);
                } else {
                    C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a(RemoteMessageConst.DEVICE_TOKEN), str2);
                }
                messageSharedPrefs.m126612a(this.f119804a);
            }
        } catch (Throwable th2) {
            UPLog.m126625e("MsgSvc", th2);
        }
        try {
            UPushRegisterCallback uPushRegisterCallback = this.f119806c;
            if (uPushRegisterCallback != null) {
                uPushRegisterCallback.onSuccess(this.f119805b);
            }
        } catch (Throwable th3) {
            UPLog.m126625e("MsgSvc", th3);
        }
        C31008ag c31008ag = C31008ag.f119731c;
        c31008ag.getClass();
        if (!C31008ag.m126652a()) {
            MessageSharedPrefs messageSharedPrefs2 = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a());
            if (!messageSharedPrefs2.f119613b.m126878a(false, "has_register") && !C31008ag.f119733e) {
                C31008ag.f119733e = true;
                AbstractC31173m8.m126779a(new RunnableC31004ac(c31008ag, strM126609a, messageSharedPrefs2));
            }
        }
        AbstractC31173m8.m126781b(new RunnableC31276w1());
        synchronized (AbstractC31144k1.class) {
            try {
                WeakReference weakReference = AbstractC31144k1.f120021a;
                if (weakReference == null || (future = (Future) weakReference.get()) == null || future.isDone() || future.isCancelled()) {
                    AbstractC31144k1.f120021a = new WeakReference(AbstractC31173m8.m126781b(new RunnableC31140j8()));
                }
            } catch (Throwable th4) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th4;
            }
        }
        Class clsM126917a = AbstractC31317z9.m126917a(this.f119804a);
        if (UmengMessageService.class.isAssignableFrom(clsM126917a)) {
            Intent intent = new Intent("com.umeng.message.action");
            intent.putExtra("um_command", RemoteMessageConst.DEVICE_TOKEN);
            intent.putExtra(RemoteMessageConst.DEVICE_TOKEN, this.f119805b);
            AbstractServiceC31016ao.enqueueWork(this.f119804a, clsM126917a, intent);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
