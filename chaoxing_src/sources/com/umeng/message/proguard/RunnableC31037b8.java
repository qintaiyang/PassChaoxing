package com.umeng.message.proguard;

import android.app.Application;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.api.UPushTagCallback;
import com.umeng.message.common.UPLog;
import com.umeng.message.common.inter.ITagManager;
import com.umeng.message.tag.TagManager;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.b8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31037b8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String[] f119795a;

    /* renamed from: b */
    public final /* synthetic */ UPushTagCallback f119796b;

    /* renamed from: c */
    public final /* synthetic */ TagManager f119797c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31037b8(TagManager tagManager, String[] strArr, UPushTagCallback uPushTagCallback) {
        this.f119797c = tagManager;
        this.f119795a = strArr;
        this.f119796b = uPushTagCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Application applicationM126914a;
        int i11;
        NBSRunnableInstrumentation.preRunMethod(this);
        ITagManager.Result result = new ITagManager.Result();
        boolean zEquals = false;
        try {
            try {
                applicationM126914a = AbstractC31313z5.m126914a();
                String[] strArr = this.f119795a;
                if (strArr != null && strArr.length > 0) {
                    int length = strArr.length;
                    while (i11 < length) {
                        byte[] bytes = strArr[i11].getBytes();
                        i11 = (bytes != null && bytes.length <= 128 && bytes.length > 0) ? i11 + 1 : 0;
                        result.setErrors("tag length must be 1~128 byte.");
                        try {
                            this.f119796b.onMessage(false, result);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        } catch (Throwable th2) {
                            UPLog.m126625e("TagManager", th2);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    }
                }
            } catch (Throwable th3) {
                try {
                    UPLog.m126625e("TagManager", th3);
                    this.f119796b.onMessage(false, result);
                } catch (Throwable th4) {
                    try {
                        this.f119796b.onMessage(false, result);
                    } catch (Throwable th5) {
                        UPLog.m126625e("TagManager", th5);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            UPLog.m126625e("TagManager", th6);
        }
        if (!MessageSharedPrefs.getInstance(applicationM126914a).m126618b("tag_del_")) {
            UPLog.m126626e("TagManager", "interval limit");
            result.setErrors("interval limit");
            try {
                this.f119796b.onMessage(false, result);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            } catch (Throwable th7) {
                UPLog.m126625e("TagManager", th7);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        if (TagManager.m126921b(this.f119797c)) {
            result.setErrors("tag server disable.");
            try {
                this.f119796b.onMessage(false, result);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            } catch (Throwable th8) {
                UPLog.m126625e("TagManager", th8);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        if (TagManager.m126920a(this.f119797c)) {
            result.setErrors("check request failed.");
            try {
                this.f119796b.onMessage(false, result);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            } catch (Throwable th9) {
                UPLog.m126625e("TagManager", th9);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        String[] strArr2 = this.f119795a;
        if (strArr2 == null || strArr2.length == 0) {
            UPLog.m126626e("TagManager", "No tags.");
            result.setErrors("No tags.");
            try {
                this.f119796b.onMessage(true, result);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            } catch (Throwable th10) {
                UPLog.m126625e("TagManager", th10);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        try {
            JSONObject jSONObjectM126923d = TagManager.m126923d(this.f119797c);
            String[] strArr3 = this.f119795a;
            jSONObjectM126923d.put("tags", strArr3 == null ? "" : AbstractC31035b6.m126672a(Arrays.asList(strArr3)));
            result = C31055c0.m126683b(jSONObjectM126923d, this.f119795a);
            zEquals = result.status.equals("ok");
        } catch (Exception e11) {
            UPLog.m126625e("TagManager", e11);
        }
        this.f119796b.onMessage(zEquals, result);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
