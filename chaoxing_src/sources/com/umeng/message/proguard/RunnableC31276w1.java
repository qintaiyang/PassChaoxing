package com.umeng.message.proguard;

import android.app.Application;
import android.database.Cursor;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.common.UPLog;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import p502d2.C32377b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31276w1 implements Runnable {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* JADX WARN: Removed duplicated region for block: B:38:0x0125 A[DONT_GENERATE] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        NBSRunnableInstrumentation.preRunMethod(this);
        C31008ag c31008ag = C31008ag.f119731c;
        synchronized (c31008ag) {
            try {
                if (!C31008ag.m126652a()) {
                    try {
                        Application applicationM126914a = AbstractC31313z5.m126914a();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (Math.abs(jCurrentTimeMillis - c31008ag.f119735b) >= 30000) {
                            c31008ag.f119735b = jCurrentTimeMillis;
                            if (AbstractC31273v9.m126869c(applicationM126914a)) {
                                if (C31031b2.f119783b == null) {
                                    C31031b2.f119783b = new C31031b2(applicationM126914a);
                                }
                                C31031b2 c31031b2 = C31031b2.f119783b;
                                Cursor cursorQuery = c31031b2.f119784a.getContentResolver().query(AbstractC31303y6.m126906d(c31031b2.f119784a), null, null, null, "Time Asc ");
                                if (cursorQuery == null) {
                                    arrayList = null;
                                } else {
                                    ArrayList arrayList2 = new ArrayList();
                                    for (boolean zMoveToFirst = cursorQuery.moveToFirst(); zMoveToFirst; zMoveToFirst = cursorQuery.moveToNext()) {
                                        arrayList2.add(new C31030b1(cursorQuery));
                                    }
                                    cursorQuery.close();
                                    arrayList = arrayList2;
                                }
                                if (arrayList != null && !arrayList.isEmpty()) {
                                    JSONArray jSONArray = new JSONArray();
                                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                                        C31030b1 c31030b1 = (C31030b1) arrayList.get(i11);
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("ts", c31030b1.f119781b);
                                        jSONObject.put(C32377b.f125357k, "");
                                        jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, MessageSharedPrefs.getInstance(applicationM126914a).m126609a());
                                        jSONObject.put("msg_id", c31030b1.f119780a);
                                        jSONObject.put("action_type", c31030b1.f119782c);
                                        jSONArray.put(jSONObject);
                                    }
                                    JSONObject jSONObject2 = new JSONObject();
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject2.put("header", jSONObject3);
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("push", jSONArray);
                                    jSONObject2.put("content", jSONObject4);
                                    jSONObject3.put(C30777bt.f117968aR, "6.7.5");
                                    jSONObject3.put("din", AbstractC31268v4.m126852b(applicationM126914a));
                                    jSONObject3.put("push_switch", AbstractC31268v4.m126855e(applicationM126914a));
                                    UMWorkDispatch.sendEvent(AbstractC31313z5.m126914a(), 16389, C31287x1.f120348a, jSONObject2.toString());
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        UPLog.m126625e("Track", th2);
                    }
                    if (!C31008ag.f119732d) {
                        C31008ag.f119732d = true;
                        AbstractC31173m8.m126780a(new RunnableC31003ab(c31008ag), 10L, TimeUnit.SECONDS);
                    }
                }
            } catch (Throwable th3) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th3;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
