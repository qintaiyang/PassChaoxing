package com.umeng.message.proguard;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.C1083i;
import androidx.core.view.InputDeviceCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.api.UPushAliasCallback;
import com.umeng.message.common.UPLog;
import com.umeng.message.component.UmengMessageHandlerService;
import com.umeng.p465ut.device.UTDevice;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p502d2.C32377b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.ah */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31009ah extends AbstractC31010ai {
    /* renamed from: a */
    public final void m126656a(int i11, String str, String str2) throws JSONException {
        Object objValueOf;
        NotificationManager notificationManager;
        List notificationChannels;
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("header", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("ts", System.currentTimeMillis());
        Object id2 = "";
        jSONObject3.put(C32377b.f125357k, "");
        jSONObject3.put("msg_id", str);
        jSONObject3.put("action_type", 9);
        jSONObject3.put("repop_count", i11);
        JSONArray jSONArray = new JSONArray();
        int importance = -1;
        if (Build.VERSION.SDK_INT < 26 || TextUtils.isEmpty(str2) || (notificationManager = (NotificationManager) applicationM126914a.getSystemService("notification")) == null || (notificationChannels = notificationManager.getNotificationChannels()) == null) {
            objValueOf = "";
        } else {
            Iterator it = notificationChannels.iterator();
            objValueOf = "";
            while (it.hasNext()) {
                NotificationChannel notificationChannelM1572a = C1083i.m1572a(it.next());
                if (TextUtils.equals(str2, notificationChannelM1572a.getId())) {
                    id2 = notificationChannelM1572a.getId();
                    objValueOf = String.valueOf(notificationChannelM1572a.getName());
                    importance = notificationChannelM1572a.getImportance();
                } else {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("chan_id", notificationChannelM1572a.getId());
                    jSONObject4.put("chan_name", String.valueOf(notificationChannelM1572a.getName()));
                    jSONObject4.put("chan_imp", notificationChannelM1572a.getImportance());
                    jSONArray.put(jSONObject4);
                    id2 = id2;
                }
            }
        }
        jSONObject3.put("chan_id", id2);
        jSONObject3.put("chan_name", objValueOf);
        jSONObject3.put("chan_imp", importance);
        jSONObject3.put("ext_chan_stat", jSONArray);
        jSONObject3.put("fg_stat", C31265v1.f120288h.f120290b ? 1 : 0);
        jSONObject3.put(RemoteMessageConst.DEVICE_TOKEN, MessageSharedPrefs.getInstance(applicationM126914a).m126609a());
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONObject3);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("push", jSONArray2);
        jSONObject.put("content", jSONObject5);
        if (AbstractC31273v9.m126869c(applicationM126914a)) {
            jSONObject2.put(C30777bt.f117968aR, "6.7.5");
            jSONObject2.put("din", AbstractC31268v4.m126852b(applicationM126914a));
            jSONObject2.put("push_switch", AbstractC31268v4.m126855e(applicationM126914a));
            UMWorkDispatch.sendEvent(applicationM126914a, 16392, C31287x1.f120348a, jSONObject.toString());
        } else {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("jsonHeader", jSONObject2);
            jSONObject6.put("jsonBody", jSONObject5);
            jSONObject6.put(RemoteMessageConst.MSGID, str);
            jSONObject6.put("actionType", 9);
            Intent intent = new Intent("com.umeng.message.action");
            intent.putExtra("um_command", "send");
            intent.putExtra("um_px_path", "umpx_push_logs");
            intent.putExtra("send_message", jSONObject6.toString());
            AbstractServiceC31016ao.enqueueWork(applicationM126914a, UmengMessageHandlerService.class, intent);
        }
        UPLog.m126627i("Track", "sendMsgRepost:", jSONObject);
    }

    /* renamed from: b */
    public final void m126660b(int i11, String str, String str2) throws JSONException {
        Object objValueOf;
        NotificationManager notificationManager;
        List notificationChannels;
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("header", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("ts", System.currentTimeMillis());
        Object id2 = "";
        jSONObject3.put(C32377b.f125357k, "");
        jSONObject3.put("msg_id", str);
        jSONObject3.put("action_type", i11);
        JSONArray jSONArray = new JSONArray();
        int importance = -1;
        if (Build.VERSION.SDK_INT < 26 || TextUtils.isEmpty(str2) || (notificationManager = (NotificationManager) applicationM126914a.getSystemService("notification")) == null || (notificationChannels = notificationManager.getNotificationChannels()) == null) {
            objValueOf = "";
        } else {
            Iterator it = notificationChannels.iterator();
            objValueOf = "";
            while (it.hasNext()) {
                NotificationChannel notificationChannelM1572a = C1083i.m1572a(it.next());
                Object obj = id2;
                if (TextUtils.equals(str2, notificationChannelM1572a.getId())) {
                    id2 = notificationChannelM1572a.getId();
                    objValueOf = String.valueOf(notificationChannelM1572a.getName());
                    importance = notificationChannelM1572a.getImportance();
                } else {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("chan_id", notificationChannelM1572a.getId());
                    jSONObject4.put("chan_name", String.valueOf(notificationChannelM1572a.getName()));
                    jSONObject4.put("chan_imp", notificationChannelM1572a.getImportance());
                    jSONArray.put(jSONObject4);
                    id2 = obj;
                }
            }
        }
        jSONObject3.put("chan_id", id2);
        jSONObject3.put("chan_name", objValueOf);
        jSONObject3.put("chan_imp", importance);
        jSONObject3.put("ext_chan_stat", jSONArray);
        jSONObject3.put("fg_stat", C31265v1.f120288h.f120290b ? 1 : 0);
        jSONObject3.put(RemoteMessageConst.DEVICE_TOKEN, MessageSharedPrefs.getInstance(applicationM126914a).m126609a());
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONObject3);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("push", jSONArray2);
        jSONObject.put("content", jSONObject5);
        if (AbstractC31273v9.m126869c(applicationM126914a)) {
            jSONObject2.put(C30777bt.f117968aR, "6.7.5");
            jSONObject2.put("din", AbstractC31268v4.m126852b(applicationM126914a));
            jSONObject2.put("push_switch", AbstractC31268v4.m126855e(applicationM126914a));
            UMWorkDispatch.sendEvent(applicationM126914a, 16391, C31287x1.f120348a, jSONObject.toString());
        } else {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("jsonHeader", jSONObject2);
            jSONObject6.put("jsonBody", jSONObject5);
            jSONObject6.put(RemoteMessageConst.MSGID, str);
            jSONObject6.put("actionType", i11);
            Intent intent = new Intent("com.umeng.message.action");
            intent.putExtra("um_command", "send");
            intent.putExtra("um_px_path", "umpx_push_logs");
            intent.putExtra("send_message", jSONObject6.toString());
            AbstractServiceC31016ao.enqueueWork(applicationM126914a, UmengMessageHandlerService.class, intent);
        }
        UPLog.m126627i("Track", "sendMsgShow:", jSONObject);
    }

    /* renamed from: c */
    public final void m126662c(String str, String str2, JSONObject jSONObject, UPushAliasCallback uPushAliasCallback) {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(applicationM126914a);
        String strOptString = jSONObject.optString("fail", "");
        String strOptString2 = jSONObject.optString("success", "");
        if (!TextUtils.isEmpty(strOptString)) {
            uPushAliasCallback.onMessage(false, "alias:" + str + " add failed.");
            return;
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            uPushAliasCallback.onMessage(true, "alias:" + str + " already exist.");
            return;
        }
        JSONObject jSONObjectM126894a = AbstractC31298y1.m126894a(jSONObject, "https://msg.umengcloud.com/v3/alias/set", UMUtils.getAppkey(applicationM126914a));
        if (jSONObjectM126894a != null && TextUtils.equals(jSONObjectM126894a.optString("success", ""), "ok")) {
            messageSharedPrefs.m126615a(str, str2, 1, jSONObjectM126894a.optLong(RemoteMessageConst.TTL, 3600L));
            messageSharedPrefs.m126614a("alias_set_", jSONObjectM126894a.optLong("interval"));
            uPushAliasCallback.onMessage(true, "alias:" + str + " add success.");
            return;
        }
        uPushAliasCallback.onMessage(false, "alias:" + str + " add failed.");
    }

    /* renamed from: b */
    public final void m126659b(int i11, String str) throws JSONException {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("header", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("ts", System.currentTimeMillis());
        jSONObject3.put(C32377b.f125357k, "");
        jSONObject3.put("msg_id", str);
        jSONObject3.put("action_type", i11);
        jSONObject3.put(RemoteMessageConst.DEVICE_TOKEN, MessageSharedPrefs.getInstance(applicationM126914a).m126609a());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("push", jSONArray);
        jSONObject.put("content", jSONObject4);
        if (AbstractC31273v9.m126869c(applicationM126914a)) {
            jSONObject2.put(C30777bt.f117968aR, "6.7.5");
            jSONObject2.put("din", AbstractC31268v4.m126852b(applicationM126914a));
            jSONObject2.put("push_switch", AbstractC31268v4.m126855e(applicationM126914a));
            UMWorkDispatch.sendEvent(applicationM126914a, 16385, C31287x1.f120348a, jSONObject.toString());
        } else {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("jsonHeader", jSONObject2);
            jSONObject5.put("jsonBody", jSONObject4);
            jSONObject5.put(RemoteMessageConst.MSGID, str);
            jSONObject5.put("actionType", i11);
            Intent intent = new Intent("com.umeng.message.action");
            intent.putExtra("um_command", "send");
            intent.putExtra("um_px_path", "umpx_push_logs");
            intent.putExtra("send_message", jSONObject5.toString());
            AbstractServiceC31016ao.enqueueWork(applicationM126914a, UmengMessageHandlerService.class, intent);
        }
        UPLog.m126627i("Track", "sendMsgLog:", jSONObject);
    }

    /* renamed from: a */
    public final void m126655a(int i11, String str) throws JSONException {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("header", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("ts", System.currentTimeMillis());
        jSONObject3.put(C32377b.f125357k, "");
        jSONObject3.put("msg_id", str);
        jSONObject3.put("action_type", 21);
        if (i11 > -1) {
            jSONObject3.put("chan_name", i11);
        }
        jSONObject3.put(RemoteMessageConst.DEVICE_TOKEN, MessageSharedPrefs.getInstance(applicationM126914a).m126609a());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("push", jSONArray);
        jSONObject.put("content", jSONObject4);
        if (AbstractC31273v9.m126869c(applicationM126914a)) {
            jSONObject2.put(C30777bt.f117968aR, "6.7.5");
            jSONObject2.put("din", AbstractC31268v4.m126852b(applicationM126914a));
            jSONObject2.put("push_switch", AbstractC31268v4.m126855e(applicationM126914a));
            UMWorkDispatch.sendEvent(applicationM126914a, 16385, C31287x1.f120348a, jSONObject.toString());
        } else {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("jsonHeader", jSONObject2);
            jSONObject5.put("jsonBody", jSONObject4);
            jSONObject5.put(RemoteMessageConst.MSGID, str);
            jSONObject5.put("actionType", 21);
            Intent intent = new Intent("com.umeng.message.action");
            intent.putExtra("um_command", "send");
            intent.putExtra("um_px_path", "umpx_push_logs");
            intent.putExtra("send_message", jSONObject5.toString());
            AbstractServiceC31016ao.enqueueWork(applicationM126914a, UmengMessageHandlerService.class, intent);
        }
        UPLog.m126627i("Track", "sendMfrMsgClick:", jSONObject);
    }

    /* renamed from: b */
    public final void m126661b(String str, String str2, JSONObject jSONObject, UPushAliasCallback uPushAliasCallback) {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(applicationM126914a);
        JSONObject jSONObjectM126894a = AbstractC31298y1.m126894a(jSONObject, "https://msg.umengcloud.com/v3/alias/delete", UMUtils.getAppkey(applicationM126914a));
        if (jSONObjectM126894a != null && TextUtils.equals(jSONObjectM126894a.getString("success"), "ok")) {
            messageSharedPrefs.getClass();
            try {
                messageSharedPrefs.f119612a.getContentResolver().delete(AbstractC31303y6.m126903a(messageSharedPrefs.f119612a), "type=? and alias=?", new String[]{str2, str});
            } catch (Exception e11) {
                UPLog.m126625e("Prefs", e11);
            }
            messageSharedPrefs.m126614a("alias_del_", jSONObjectM126894a.optLong("interval"));
            uPushAliasCallback.onMessage(true, "alias:" + str + ", type:" + str2 + " delete success.");
            return;
        }
        uPushAliasCallback.onMessage(true, "alias:" + str + ", type:" + str2 + " delete failed.");
    }

    /* renamed from: a */
    public final void m126654a() throws JSONException {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("header", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(RemoteMessageConst.DEVICE_TOKEN, MessageSharedPrefs.getInstance(applicationM126914a).m126609a());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("push", jSONArray);
        jSONObject.put("content", jSONObject4);
        if (AbstractC31273v9.m126869c(applicationM126914a)) {
            jSONObject2.put(C30777bt.f117968aR, "6.7.5");
            jSONObject2.put("din", AbstractC31268v4.m126852b(applicationM126914a));
            jSONObject2.put("push_switch", AbstractC31268v4.m126855e(applicationM126914a));
            UMWorkDispatch.sendEvent(applicationM126914a, InputDeviceCompat.SOURCE_STYLUS, C31287x1.f120348a, jSONObject.toString());
        } else {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("jsonHeader", jSONObject2);
            jSONObject5.put("jsonBody", jSONObject4);
            Intent intent = new Intent("com.umeng.message.action");
            intent.putExtra("um_command", "send");
            intent.putExtra("um_px_path", "umpx_push_launch");
            intent.putExtra("send_message", jSONObject5.toString());
            AbstractServiceC31016ao.enqueueWork(applicationM126914a, UmengMessageHandlerService.class, intent);
        }
        UPLog.m126627i("Track", "sendLaunch:", jSONObject);
    }

    /* renamed from: a */
    public final void m126657a(String str) throws JSONException {
        Boolean bool;
        String str2;
        Application applicationM126914a = AbstractC31313z5.m126914a();
        if (AbstractC31273v9.m126869c(applicationM126914a)) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("din", AbstractC31268v4.m126852b(applicationM126914a));
            jSONObject2.put(C30777bt.f117968aR, "6.7.5");
            jSONObject2.put("push_switch", AbstractC31268v4.m126855e(applicationM126914a));
            jSONObject.put("header", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(RemoteMessageConst.DEVICE_TOKEN, MessageSharedPrefs.getInstance(applicationM126914a).m126609a());
            jSONObject3.put("old_device_token", str);
            try {
                try {
                    Object[] objArr = {applicationM126914a};
                    Method declaredMethod = UTDevice.class.getDeclaredMethod("isNewDid", Context.class);
                    declaredMethod.setAccessible(true);
                    bool = (Boolean) declaredMethod.invoke(null, objArr);
                } catch (Throwable th2) {
                    UPLog.m126625e("Helper", th2);
                    bool = null;
                }
                if (Boolean.TRUE.equals(bool)) {
                    jSONObject3.put("utdid_gen", 1);
                    try {
                        Object[] objArr2 = {applicationM126914a};
                        Method declaredMethod2 = UTDevice.class.getDeclaredMethod("getTid", Context.class);
                        declaredMethod2.setAccessible(true);
                        str2 = (String) declaredMethod2.invoke(null, objArr2);
                    } catch (Throwable th3) {
                        UPLog.m126625e("Helper", th3);
                        str2 = null;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject3.put("utdid_rst_id", str2);
                    }
                    try {
                        Object[] objArr3 = {applicationM126914a};
                        Method declaredMethod3 = UTDevice.class.getDeclaredMethod("removeTid", Context.class);
                        declaredMethod3.setAccessible(true);
                        declaredMethod3.invoke(null, objArr3);
                    } catch (Throwable th4) {
                        UPLog.m126625e("Helper", th4);
                    }
                }
            } catch (Throwable unused) {
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("push", jSONArray);
            jSONObject.put("content", jSONObject4);
            UMWorkDispatch.sendEvent(applicationM126914a, 16387, C31287x1.f120348a, jSONObject.toString());
            UPLog.m126627i("Track", "sendRegister:", jSONObject);
        }
    }

    /* renamed from: a */
    public final void m126658a(String str, String str2, JSONObject jSONObject, UPushAliasCallback uPushAliasCallback) {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(applicationM126914a);
        String strOptString = jSONObject.optString("fail", "");
        String strOptString2 = jSONObject.optString("success", "");
        if (!TextUtils.isEmpty(strOptString)) {
            uPushAliasCallback.onMessage(false, "alias:" + str + " add failed.");
            return;
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            uPushAliasCallback.onMessage(true, "alias:" + str + " already exist.");
            return;
        }
        JSONObject jSONObjectM126894a = AbstractC31298y1.m126894a(jSONObject, "https://msg.umengcloud.com/v3/alias", UMUtils.getAppkey(applicationM126914a));
        if (jSONObjectM126894a != null && TextUtils.equals(jSONObjectM126894a.optString("success", ""), "ok")) {
            messageSharedPrefs.m126615a(str, str2, 0, jSONObjectM126894a.optLong(RemoteMessageConst.TTL, 3600L));
            messageSharedPrefs.m126614a("alias_add_", jSONObjectM126894a.optLong("interval"));
            uPushAliasCallback.onMessage(true, "alias:" + str + " add success.");
            return;
        }
        uPushAliasCallback.onMessage(false, "alias:" + str + " add failed.");
    }
}
