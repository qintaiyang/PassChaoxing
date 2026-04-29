package com.umeng.message.proguard;

import android.util.Pair;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.api.UPushTagCallback;
import com.umeng.message.common.UPLog;
import com.umeng.message.tag.TagManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.b9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31038b9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ UPushTagCallback f119798a;

    /* renamed from: b */
    public final /* synthetic */ TagManager f119799b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31038b9(TagManager tagManager, UPushTagCallback uPushTagCallback) {
        this.f119799b = tagManager;
        this.f119798a = uPushTagCallback;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(2:76|27)|(3:78|28|(1:32))|74|43|54|55) */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00aa, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b9, code lost:
    
        com.umeng.message.common.UPLog.m126625e("TagManager", r1);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean zBooleanValue;
        Pair pairM126681a;
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        if (!MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).m126618b("tag_add_")) {
            UPLog.m126626e("TagManager", "interval limit");
            try {
                this.f119798a.onMessage(false, arrayList);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            } catch (Throwable th3) {
                UPLog.m126625e("TagManager", th3);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        if (TagManager.m126921b(this.f119799b)) {
            try {
                this.f119798a.onMessage(false, arrayList);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            } catch (Throwable th4) {
                UPLog.m126625e("TagManager", th4);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        try {
        } catch (Throwable th5) {
            th = th5;
        }
        if (TagManager.m126920a(this.f119799b)) {
            try {
                this.f119798a.onMessage(false, arrayList);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            } catch (Throwable th6) {
                UPLog.m126625e("TagManager", th6);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        try {
            pairM126681a = C31055c0.m126681a(TagManager.m126923d(this.f119799b));
            zBooleanValue = ((Boolean) pairM126681a.first).booleanValue();
        } catch (Exception e11) {
            e = e11;
            zBooleanValue = false;
        }
        try {
            List list = (List) pairM126681a.second;
            if (list != null && !list.isEmpty()) {
                arrayList.addAll(list);
            }
        } catch (Exception e12) {
            e = e12;
            try {
                UPLog.m126626e("TagManager", "getTags error:", e);
                this.f119798a.onMessage(zBooleanValue, arrayList);
            } catch (Throwable th7) {
                th = th7;
                z11 = zBooleanValue;
                try {
                    UPLog.m126625e("TagManager", th);
                    this.f119798a.onMessage(z11, arrayList);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th8) {
                    try {
                        this.f119798a.onMessage(z11, arrayList);
                    } catch (Throwable th9) {
                        UPLog.m126625e("TagManager", th9);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th8;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
        this.f119798a.onMessage(zBooleanValue, arrayList);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
