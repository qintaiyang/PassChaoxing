package com.umeng.message.proguard;

import android.app.Application;
import android.content.ContentProviderOperation;
import androidx.core.view.InputDeviceCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.PushAgent;
import com.umeng.message.common.UPLog;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p502d2.C32377b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.x1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31287x1 implements UMLogDataProtocol {

    /* renamed from: a */
    public static final C31287x1 f120348a = new C31287x1();

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public final JSONObject setupReportData(long j11) {
        return null;
    }

    /* renamed from: a */
    public static void m126880a(Object obj) {
        JSONObject jSONObjectBuildEnvelopeWithExtHeader;
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObject = new JSONObject(obj.toString());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("content");
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null || (jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(applicationM126914a, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, "umpx_push_launch", "p", "6.7.5")) == null || jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
            return;
        }
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(applicationM126914a);
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("start_time"), String.valueOf(System.currentTimeMillis()));
        try {
            int i11 = Integer.parseInt(UMEnvelopeBuild.imprintProperty(applicationM126914a, "launch_policy", "-1"));
            UPLog.m126627i("Event", "launch policy:", Integer.valueOf(i11));
            if (i11 > 0) {
                C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("launch_send_policy"), String.valueOf(i11));
            }
        } catch (Throwable unused) {
        }
        try {
            int i12 = Integer.parseInt(UMEnvelopeBuild.imprintProperty(applicationM126914a, "tag_policy", "-1"));
            UPLog.m126627i("Event", "tag policy:", Integer.valueOf(i12));
            if (i12 > 0) {
                C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("tag_send_policy"), String.valueOf(i12));
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: e */
    public static void m126883e(Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject(obj.toString());
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(C30777bt.f117968aR, "6.7.5");
        jSONObject2.put("din", AbstractC31268v4.m126852b(applicationM126914a));
        jSONObject2.put("push_switch", AbstractC31268v4.m126855e(applicationM126914a));
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONObject.put(C32377b.f125357k, "");
        jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, PushAgent.getInstance(applicationM126914a).getRegistrationId());
        jSONObject.put("msg_id", "");
        jSONObject.put("ts", System.currentTimeMillis());
        jSONArray.put(jSONObject);
        jSONObject3.put("push", jSONArray);
        UMEnvelopeBuild.buildEnvelopeWithExtHeader(applicationM126914a, jSONObject2, jSONObject3, "umpx_push_logs", "p", "6.7.5");
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public final void removeCacheData(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(obj.toString()).optJSONObject("content");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            Application applicationM126914a = AbstractC31313z5.m126914a();
            ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("push");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(i11);
                    arrayList.add(ContentProviderOperation.newDelete(AbstractC31303y6.m126906d(applicationM126914a)).withSelection("MsgId=? And ActionType=?", new String[]{jSONObject.optString("msg_id"), jSONObject.optInt("action_type") + ""}).build());
                }
            }
            applicationM126914a.getContentResolver().applyBatch(AbstractC31303y6.m126904b(applicationM126914a), arrayList);
        } catch (Throwable th2) {
            UPLog.m126625e("Event", th2);
        }
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public final void workEvent(Object obj, int i11) {
        if (obj == null) {
            return;
        }
        try {
            switch (i11) {
                case 16385:
                    m126885b(obj);
                    break;
                case InputDeviceCompat.SOURCE_STYLUS /* 16386 */:
                    m126880a(obj);
                    break;
                case 16387:
                    m126884f(obj);
                    break;
                case 16388:
                    m126882d(obj);
                    break;
                case 16389:
                    m126881c(obj);
                    break;
                case 16390:
                    m126883e(obj);
                    break;
                case 16391:
                case 16392:
                    Application applicationM126914a = AbstractC31313z5.m126914a();
                    JSONObject jSONObject = new JSONObject(obj.toString());
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("header");
                    if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject != null) {
                        UMEnvelopeBuild.buildEnvelopeWithExtHeader(applicationM126914a, jSONObjectOptJSONObject2, jSONObjectOptJSONObject, "umpx_push_logs", "p", "6.7.5");
                        break;
                    }
                    break;
            }
        } catch (Throwable th2) {
            UPLog.m126625e("Event", th2);
        }
    }

    /* renamed from: c */
    public static void m126881c(Object obj) throws JSONException {
        JSONObject jSONObjectBuildEnvelopeWithExtHeader;
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObject = new JSONObject(obj.toString());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("content");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null && (jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(applicationM126914a, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, "umpx_push_logs", "p", "6.7.5")) != null && !jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
            C31008ag c31008ag = C31008ag.f119731c;
            JSONArray jSONArray = jSONObjectOptJSONObject2.getJSONArray("push");
            c31008ag.getClass();
            C31008ag.m126651a(jSONArray);
        }
    }

    /* renamed from: d */
    public static void m126882d(Object obj) throws JSONException {
        int iOptInt;
        JSONArray jSONArray;
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObject = new JSONObject(obj.toString());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("jsonHeader");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("jsonBody");
        String strOptString = jSONObject.optString("um_px_path");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject.put(C30777bt.f117968aR, "6.7.5");
            jSONObjectOptJSONObject.put("din", AbstractC31268v4.m126852b(AbstractC31313z5.m126914a()));
            jSONObjectOptJSONObject.put("push_switch", AbstractC31268v4.m126855e(AbstractC31313z5.m126914a()));
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("push");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                iOptInt = ((JSONObject) jSONArrayOptJSONArray.get(0)).optInt("action_type");
            } else {
                iOptInt = 0;
            }
            JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(applicationM126914a, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, strOptString, "p", "6.7.5");
            if (jSONObjectBuildEnvelopeWithExtHeader != null && !jSONObjectBuildEnvelopeWithExtHeader.has("exception") && iOptInt != 6 && iOptInt != 7 && (jSONArray = jSONObjectOptJSONObject2.getJSONArray("push")) != null) {
                try {
                    if (jSONArray.length() != 0) {
                        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
                        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                            JSONObject jSONObject2 = (JSONObject) jSONArray.get(i11);
                            arrayList.add(ContentProviderOperation.newDelete(AbstractC31303y6.m126906d(applicationM126914a)).withSelection("MsgId=? And ActionType=?", new String[]{jSONObject2.optString("msg_id"), jSONObject2.optInt("action_type") + ""}).build());
                        }
                        applicationM126914a.getContentResolver().applyBatch(AbstractC31303y6.m126904b(applicationM126914a), arrayList);
                    }
                } catch (Throwable th2) {
                    UPLog.m126626e("Event", "remove cache error:" + th2.getMessage());
                }
            }
        }
    }

    /* renamed from: f */
    public static void m126884f(Object obj) {
        JSONObject jSONObjectBuildEnvelopeWithExtHeader;
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObject = new JSONObject(obj.toString());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("content");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null && (jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(applicationM126914a, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, "umpx_push_register", "p", "6.7.5")) != null && !jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
            C31286x0.m126872b(MessageSharedPrefs.getInstance(applicationM126914a).f119613b.m126875a("has_register"), String.valueOf(true));
        }
    }

    /* renamed from: b */
    public final void m126885b(Object obj) {
        int i11;
        JSONObject jSONObjectBuildEnvelopeWithExtHeader;
        JSONArray jSONArrayOptJSONArray;
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObject = new JSONObject(obj.toString());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("push")) != null && jSONArrayOptJSONArray.length() > 0) {
            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(0);
            int iOptInt = jSONObject2.optInt("action_type");
            if (iOptInt != 70 && iOptInt != 71) {
                if (C31031b2.f119783b == null) {
                    C31031b2.f119783b = new C31031b2(applicationM126914a);
                }
                C31031b2.f119783b.m126666a(jSONObject2.optString("msg_id"), iOptInt, jSONObject2.optLong("ts"));
            }
            i11 = iOptInt;
        } else {
            i11 = -1;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject != null && (jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(applicationM126914a, jSONObjectOptJSONObject2, jSONObjectOptJSONObject, "umpx_push_logs", "p", "6.7.5")) != null && !jSONObjectBuildEnvelopeWithExtHeader.has("exception") && i11 != 70 && i11 != 71) {
            removeCacheData(jSONObject);
        }
    }
}
