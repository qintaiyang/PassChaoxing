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
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.b7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31036b7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String[] f119792a;

    /* renamed from: b */
    public final /* synthetic */ UPushTagCallback f119793b;

    /* renamed from: c */
    public final /* synthetic */ TagManager f119794c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31036b7(TagManager tagManager, String[] strArr, UPushTagCallback uPushTagCallback) {
        this.f119794c = tagManager;
        this.f119792a = strArr;
        this.f119793b = uPushTagCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String[] strArr;
        NBSRunnableInstrumentation.preRunMethod(this);
        ITagManager.Result result = new ITagManager.Result();
        boolean zEquals = false;
        try {
            try {
                strArr = this.f119792a;
            } catch (Throwable th2) {
                UPLog.m126625e("TagManager", th2);
            }
        } catch (Throwable th3) {
            try {
                UPLog.m126625e("TagManager", th3);
                this.f119793b.onMessage(false, result);
            } catch (Throwable th4) {
                try {
                    this.f119793b.onMessage(false, result);
                } catch (Throwable th5) {
                    UPLog.m126625e("TagManager", th5);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th4;
            }
        }
        if (strArr != null && strArr.length != 0) {
            if (TagManager.m126920a(this.f119794c)) {
                UPLog.m126626e("TagManager", "No utdid or device_token");
                result.setErrors("No utdid or device_token");
                try {
                    this.f119793b.onMessage(false, result);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } catch (Throwable th6) {
                    UPLog.m126625e("TagManager", th6);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            if (TagManager.m126921b(this.f119794c)) {
                UPLog.m126626e("TagManager", "Tag api is disabled by the server");
                result.setErrors("Tag api is disabled by the server");
                try {
                    this.f119793b.onMessage(false, result);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } catch (Throwable th7) {
                    UPLog.m126625e("TagManager", th7);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            Application applicationM126914a = AbstractC31313z5.m126914a();
            ArrayList arrayList = new ArrayList();
            Set setM126876a = MessageSharedPrefs.getInstance(applicationM126914a).f119613b.m126876a(new HashSet());
            for (String str : this.f119792a) {
                if (!((HashSet) setM126876a).contains(str) && !arrayList.contains(str)) {
                    byte[] bytes = str.getBytes();
                    if (bytes == null || bytes.length > 128 || bytes.length <= 0) {
                        UPLog.m126626e("TagManager", "tag length must be 1~128 byte");
                        result.setErrors("tag length must be 1~128 byte");
                        try {
                            this.f119793b.onMessage(false, result);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        } catch (Throwable th8) {
                            UPLog.m126625e("TagManager", th8);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    }
                    arrayList.add(str);
                }
            }
            if (arrayList.size() > MessageSharedPrefs.getInstance(applicationM126914a).f119613b.m126873a(64, "tag_remain")) {
                UPLog.m126626e("TagManager", "tag count limit");
                result.setErrors("tag count limit");
                try {
                    this.f119793b.onMessage(false, result);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } catch (Throwable th9) {
                    UPLog.m126625e("TagManager", th9);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            if (!MessageSharedPrefs.getInstance(applicationM126914a).m126618b("tag_add_")) {
                UPLog.m126626e("TagManager", "interval limit");
                result.setErrors("interval limit");
                try {
                    this.f119793b.onMessage(false, result);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } catch (Throwable th10) {
                    UPLog.m126625e("TagManager", th10);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            if (arrayList.size() == 0) {
                try {
                    this.f119793b.onMessage(true, TagManager.m126922c(this.f119794c));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } catch (Throwable th11) {
                    UPLog.m126625e("TagManager", th11);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            try {
                JSONObject jSONObjectM126923d = TagManager.m126923d(this.f119794c);
                jSONObjectM126923d.put("tags", AbstractC31035b6.m126672a(arrayList));
                result = C31055c0.m126682a(jSONObjectM126923d, this.f119792a);
                zEquals = result.status.equals("ok");
            } catch (Exception e11) {
                UPLog.m126625e("TagManager", e11);
            }
            this.f119793b.onMessage(zEquals, result);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        UPLog.m126626e("TagManager", "No tags");
        result.setErrors("No tags");
        try {
            this.f119793b.onMessage(false, result);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th12) {
            UPLog.m126625e("TagManager", th12);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
