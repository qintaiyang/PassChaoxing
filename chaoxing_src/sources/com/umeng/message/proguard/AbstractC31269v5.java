package com.umeng.message.proguard;

import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.PushAgent;
import com.umeng.message.common.UPLog;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.Calendar;
import org.joda.time.DateTimeConstants;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.v5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31269v5 {
    /* renamed from: a */
    public static JSONObject m126859a() {
        String str;
        String operator;
        int rawOffset;
        JSONObject jSONObject = new JSONObject();
        try {
            Application applicationM126914a = AbstractC31313z5.m126914a();
            jSONObject.put("appkey", PushAgent.getInstance(applicationM126914a).getMessageAppkey());
            jSONObject.put("channel", PushAgent.getInstance(applicationM126914a).getMessageChannel());
            String uMId = UMUtils.getUMId(applicationM126914a);
            if (uMId == null) {
                uMId = "";
            }
            jSONObject.put("umid", uMId);
            jSONObject.put("din", AbstractC31268v4.m126852b(applicationM126914a));
            jSONObject.put("device_id", AbstractC31268v4.m126848a(applicationM126914a));
            if (TextUtils.isEmpty(AbstractC31268v4.f120299a)) {
                String imeiNew = DeviceConfig.getImeiNew(applicationM126914a);
                AbstractC31268v4.f120299a = imeiNew;
                if (TextUtils.isEmpty(imeiNew)) {
                    String androidId = DeviceConfig.getAndroidId(applicationM126914a);
                    AbstractC31268v4.f120299a = androidId;
                    if (TextUtils.isEmpty(androidId)) {
                        String serial = DeviceConfig.getSerial();
                        AbstractC31268v4.f120299a = serial;
                        if (TextUtils.isEmpty(serial)) {
                            AbstractC31268v4.f120299a = "";
                        }
                        str = AbstractC31268v4.f120299a;
                    } else {
                        str = AbstractC31268v4.f120299a;
                    }
                } else {
                    str = AbstractC31268v4.f120299a;
                }
            } else {
                str = AbstractC31268v4.f120299a;
            }
            jSONObject.put(C30777bt.f118048v, UMUtils.MD5(str));
            jSONObject.put(C30777bt.f117924A, "02:00:00:00:00:00");
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(applicationM126914a));
            jSONObject.put("serial_number", DeviceConfig.getSerial());
            String strM126855e = AbstractC31268v4.m126855e(applicationM126914a);
            if ("false".equals(strM126855e)) {
                UMLog.m125946aq(AbstractC31212q3.f120169b, 0, "\\|");
            }
            jSONObject.put("push_switch", strM126855e);
            jSONObject.put("sdk_type", "Android");
            jSONObject.put("sdk_version", "6.7.5");
            String[] networkAccessMode = UMUtils.getNetworkAccessMode(applicationM126914a);
            jSONObject.put(C30777bt.f117940Q, networkAccessMode[0]);
            jSONObject.put(C30777bt.f117941R, networkAccessMode[1]);
            try {
                operator = UMUtils.getOperator(applicationM126914a);
            } catch (Throwable unused) {
                operator = "Unknown";
            }
            jSONObject.put("carrier", operator);
            if (TextUtils.isEmpty(AbstractC31268v4.f120300b)) {
                AbstractC31268v4.f120300b = Build.MODEL;
            }
            jSONObject.put("device_model", AbstractC31268v4.f120300b);
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("app_version", UMUtils.getAppVersionName(applicationM126914a));
            jSONObject.put("version_code", UMUtils.getAppVersionCode(applicationM126914a));
            jSONObject.put("package_name", applicationM126914a.getPackageName());
            jSONObject.put("resolution", AbstractC31268v4.m126856f(applicationM126914a));
            jSONObject.put(C30777bt.f118049w, UMUtils.getCPU());
            try {
                rawOffset = Calendar.getInstance(AbstractC31268v4.m126853c(applicationM126914a)).getTimeZone().getRawOffset() / DateTimeConstants.MILLIS_PER_HOUR;
            } catch (Exception e11) {
                UPLog.m126625e("DeviceConfig", e11);
                rawOffset = 8;
            }
            jSONObject.put(C30777bt.f117936M, rawOffset);
            String[] strArrM126854d = AbstractC31268v4.m126854d(applicationM126914a);
            jSONObject.put(C30777bt.f117938O, strArrM126854d[0]);
            jSONObject.put("language", strArrM126854d[1]);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return jSONObject;
    }
}
