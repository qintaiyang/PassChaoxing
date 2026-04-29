package com.huawei.hms.push;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.utils.DateUtil;
import com.huawei.hms.push.utils.JsonUtil;
import com.huawei.hms.support.api.push.PushException;
import com.huawei.hms.support.log.HMSLog;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RemoteMessage implements Parcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int PRIORITY_UNKNOWN = 0;

    /* renamed from: c */
    private static final String[] f103495c;

    /* renamed from: d */
    private static final int[] f103496d;

    /* renamed from: e */
    private static final long[] f103497e;

    /* renamed from: f */
    private static final HashMap<String, Object> f103498f;

    /* renamed from: g */
    private static final HashMap<String, Object> f103499g;

    /* renamed from: h */
    private static final HashMap<String, Object> f103500h;

    /* renamed from: i */
    private static final HashMap<String, Object> f103501i;

    /* renamed from: j */
    private static final HashMap<String, Object> f103502j;

    /* renamed from: a */
    private Bundle f103503a;

    /* renamed from: b */
    private Notification f103504b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {

        /* renamed from: a */
        private final Bundle f103505a;

        /* renamed from: b */
        private final Map<String, String> f103506b;

        public Builder setReceiptMode(int i11) {
            if (i11 != 1 && i11 != 0) {
                throw new IllegalArgumentException("receipt mode can only be 0 or 1.");
            }
            this.f103505a.putInt(RemoteMessageConst.RECEIPT_MODE, i11);
            return this;
        }

        public Builder setTtl(int i11) {
            if (i11 < 1 || i11 > 1296000) {
                throw new IllegalArgumentException("ttl must be greater than or equal to 1 and less than or equal to 1296000");
            }
            this.f103505a.putInt(RemoteMessageConst.TTL, i11);
            return this;
        }

        public Builder addData(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("add data failed, key is null.");
            }
            this.f103506b.put(str, str2);
            return this;
        }

        public RemoteMessage build() {
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, String> entry : this.f103506b.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                try {
                    String string = jSONObject.toString();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(RemoteMessageConst.COLLAPSE_KEY, this.f103505a.getString(RemoteMessageConst.COLLAPSE_KEY));
                    jSONObject2.put(RemoteMessageConst.TTL, this.f103505a.getInt(RemoteMessageConst.TTL));
                    jSONObject2.put(RemoteMessageConst.SEND_MODE, this.f103505a.getInt(RemoteMessageConst.SEND_MODE));
                    jSONObject2.put(RemoteMessageConst.RECEIPT_MODE, this.f103505a.getInt(RemoteMessageConst.RECEIPT_MODE));
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONObject.length() != 0) {
                        jSONObject3.put("data", string);
                    }
                    jSONObject3.put(RemoteMessageConst.MSGID, this.f103505a.getString(RemoteMessageConst.MSGID));
                    jSONObject2.put(RemoteMessageConst.MessageBody.MSG_CONTENT, jSONObject3);
                    bundle.putByteArray(RemoteMessageConst.MSGBODY, jSONObject2.toString().getBytes(C27541m.f103548a));
                    bundle.putString("to", this.f103505a.getString("to"));
                    bundle.putString("message_type", this.f103505a.getString("message_type"));
                    return new RemoteMessage(bundle);
                } catch (JSONException unused) {
                    HMSLog.m112537w("RemoteMessage", "JSONException: parse message body failed.");
                    throw new PushException(PushException.EXCEPTION_SEND_FAILED);
                }
            } catch (JSONException unused2) {
                HMSLog.m112537w("RemoteMessage", "JSONException: parse data to json failed.");
                throw new PushException(PushException.EXCEPTION_SEND_FAILED);
            }
        }

        public Builder clearData() {
            this.f103506b.clear();
            return this;
        }

        public Builder setCollapseKey(String str) {
            this.f103505a.putString(RemoteMessageConst.COLLAPSE_KEY, str);
            return this;
        }

        public Builder setData(Map<String, String> map) {
            this.f103506b.clear();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f103506b.put(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public Builder setMessageId(String str) {
            this.f103505a.putString(RemoteMessageConst.MSGID, str);
            return this;
        }

        public Builder setMessageType(String str) {
            this.f103505a.putString("message_type", str);
            return this;
        }

        public Builder setSendMode(int i11) {
            if (i11 != 0 && i11 != 1) {
                throw new IllegalArgumentException("send mode can only be 0 or 1.");
            }
            this.f103505a.putInt(RemoteMessageConst.SEND_MODE, i11);
            return this;
        }

        public Builder(String str) {
            Bundle bundle = new Bundle();
            this.f103505a = bundle;
            this.f103506b = new HashMap();
            bundle.putString("to", str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface MessagePriority {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Notification implements Serializable {

        /* renamed from: A */
        private final long[] f103507A;

        /* renamed from: B */
        private final String f103508B;

        /* renamed from: a */
        private final String f103509a;

        /* renamed from: b */
        private final String f103510b;

        /* renamed from: c */
        private final String[] f103511c;

        /* renamed from: d */
        private final String f103512d;

        /* renamed from: e */
        private final String f103513e;

        /* renamed from: f */
        private final String[] f103514f;

        /* renamed from: g */
        private final String f103515g;

        /* renamed from: h */
        private final String f103516h;

        /* renamed from: i */
        private final String f103517i;

        /* renamed from: j */
        private final String f103518j;

        /* renamed from: k */
        private final String f103519k;

        /* renamed from: l */
        private final String f103520l;

        /* renamed from: m */
        private final String f103521m;

        /* renamed from: n */
        private final Uri f103522n;

        /* renamed from: o */
        private final int f103523o;

        /* renamed from: p */
        private final String f103524p;

        /* renamed from: q */
        private final int f103525q;

        /* renamed from: r */
        private final int f103526r;

        /* renamed from: s */
        private final int f103527s;

        /* renamed from: t */
        private final int[] f103528t;

        /* renamed from: u */
        private final String f103529u;

        /* renamed from: v */
        private final int f103530v;

        /* renamed from: w */
        private final String f103531w;

        /* renamed from: x */
        private final int f103532x;

        /* renamed from: y */
        private final String f103533y;

        /* renamed from: z */
        private final String f103534z;

        public /* synthetic */ Notification(Bundle bundle, C27528a c27528a) {
            this(bundle);
        }

        private Notification(Bundle bundle) {
            this.f103509a = bundle.getString(RemoteMessageConst.Notification.NOTIFY_TITLE);
            this.f103512d = bundle.getString("content");
            this.f103510b = bundle.getString(RemoteMessageConst.Notification.TITLE_LOC_KEY);
            this.f103513e = bundle.getString(RemoteMessageConst.Notification.BODY_LOC_KEY);
            this.f103511c = bundle.getStringArray(RemoteMessageConst.Notification.TITLE_LOC_ARGS);
            this.f103514f = bundle.getStringArray(RemoteMessageConst.Notification.BODY_LOC_ARGS);
            this.f103515g = bundle.getString("icon");
            this.f103518j = bundle.getString("color");
            this.f103516h = bundle.getString(RemoteMessageConst.Notification.SOUND);
            this.f103517i = bundle.getString("tag");
            this.f103521m = bundle.getString(RemoteMessageConst.Notification.CHANNEL_ID);
            this.f103519k = bundle.getString(RemoteMessageConst.Notification.CLICK_ACTION);
            this.f103520l = bundle.getString(RemoteMessageConst.Notification.INTENT_URI);
            this.f103523o = bundle.getInt(RemoteMessageConst.Notification.NOTIFY_ID);
            String string = bundle.getString("url");
            this.f103522n = !TextUtils.isEmpty(string) ? Uri.parse(string) : null;
            this.f103524p = bundle.getString(RemoteMessageConst.Notification.NOTIFY_ICON);
            this.f103525q = bundle.getInt(RemoteMessageConst.Notification.DEFAULT_LIGHT_SETTINGS);
            this.f103526r = bundle.getInt(RemoteMessageConst.Notification.DEFAULT_SOUND);
            this.f103527s = bundle.getInt(RemoteMessageConst.Notification.DEFAULT_VIBRATE_TIMINGS);
            this.f103528t = bundle.getIntArray(RemoteMessageConst.Notification.LIGHT_SETTINGS);
            this.f103529u = bundle.getString(RemoteMessageConst.Notification.WHEN);
            this.f103530v = bundle.getInt(RemoteMessageConst.Notification.LOCAL_ONLY);
            this.f103531w = bundle.getString(RemoteMessageConst.Notification.BADGE_SET_NUM, null);
            this.f103532x = bundle.getInt(RemoteMessageConst.Notification.AUTO_CANCEL);
            this.f103533y = bundle.getString("priority", null);
            this.f103534z = bundle.getString(RemoteMessageConst.Notification.TICKER);
            this.f103507A = bundle.getLongArray(RemoteMessageConst.Notification.VIBRATE_TIMINGS);
            this.f103508B = bundle.getString("visibility", null);
        }

        /* renamed from: a */
        private Integer m110719a(String str) {
            if (str == null) {
                return null;
            }
            try {
                return Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                HMSLog.m112537w("RemoteMessage", "NumberFormatException: get " + str + " failed.");
                return null;
            }
        }

        public Integer getBadgeNumber() {
            return m110719a(this.f103531w);
        }

        public String getBody() {
            return this.f103512d;
        }

        public String[] getBodyLocalizationArgs() {
            String[] strArr = this.f103514f;
            return strArr == null ? new String[0] : (String[]) strArr.clone();
        }

        public String getBodyLocalizationKey() {
            return this.f103513e;
        }

        public String getChannelId() {
            return this.f103521m;
        }

        public String getClickAction() {
            return this.f103519k;
        }

        public String getColor() {
            return this.f103518j;
        }

        public String getIcon() {
            return this.f103515g;
        }

        public Uri getImageUrl() {
            String str = this.f103524p;
            if (str == null) {
                return null;
            }
            return Uri.parse(str);
        }

        public Integer getImportance() {
            return m110719a(this.f103533y);
        }

        public String getIntentUri() {
            return this.f103520l;
        }

        public int[] getLightSettings() {
            int[] iArr = this.f103528t;
            return iArr == null ? new int[0] : (int[]) iArr.clone();
        }

        public Uri getLink() {
            return this.f103522n;
        }

        public int getNotifyId() {
            return this.f103523o;
        }

        public String getSound() {
            return this.f103516h;
        }

        public String getTag() {
            return this.f103517i;
        }

        public String getTicker() {
            return this.f103534z;
        }

        public String getTitle() {
            return this.f103509a;
        }

        public String[] getTitleLocalizationArgs() {
            String[] strArr = this.f103511c;
            return strArr == null ? new String[0] : (String[]) strArr.clone();
        }

        public String getTitleLocalizationKey() {
            return this.f103510b;
        }

        public long[] getVibrateConfig() {
            long[] jArr = this.f103507A;
            return jArr == null ? new long[0] : (long[]) jArr.clone();
        }

        public Integer getVisibility() {
            return m110719a(this.f103508B);
        }

        public Long getWhen() {
            if (TextUtils.isEmpty(this.f103529u)) {
                return null;
            }
            try {
                return Long.valueOf(DateUtil.parseUtcToMillisecond(this.f103529u));
            } catch (StringIndexOutOfBoundsException unused) {
                HMSLog.m112537w("RemoteMessage", "StringIndexOutOfBoundsException: parse when failed.");
                return null;
            } catch (ParseException unused2) {
                HMSLog.m112537w("RemoteMessage", "ParseException: parse when failed.");
                return null;
            }
        }

        public boolean isAutoCancel() {
            return this.f103532x == 1;
        }

        public boolean isDefaultLight() {
            return this.f103525q == 1;
        }

        public boolean isDefaultSound() {
            return this.f103526r == 1;
        }

        public boolean isDefaultVibrate() {
            return this.f103527s == 1;
        }

        public boolean isLocalOnly() {
            return this.f103530v == 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.push.RemoteMessage$a */
    public class C27528a implements Parcelable.Creator<RemoteMessage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RemoteMessage createFromParcel(Parcel parcel) {
            return new RemoteMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RemoteMessage[] newArray(int i11) {
            return new RemoteMessage[i11];
        }
    }

    static {
        String[] strArr = new String[0];
        f103495c = strArr;
        int[] iArr = new int[0];
        f103496d = iArr;
        long[] jArr = new long[0];
        f103497e = jArr;
        HashMap<String, Object> map = new HashMap<>(8);
        f103498f = map;
        map.put("from", "");
        map.put(RemoteMessageConst.COLLAPSE_KEY, "");
        map.put("sendTime", "");
        map.put(RemoteMessageConst.TTL, 86400);
        map.put(RemoteMessageConst.URGENCY, 2);
        map.put(RemoteMessageConst.ORI_URGENCY, 2);
        map.put(RemoteMessageConst.SEND_MODE, 0);
        map.put(RemoteMessageConst.RECEIPT_MODE, 0);
        HashMap<String, Object> map2 = new HashMap<>(8);
        f103499g = map2;
        map2.put(RemoteMessageConst.Notification.TITLE_LOC_KEY, "");
        map2.put(RemoteMessageConst.Notification.BODY_LOC_KEY, "");
        map2.put(RemoteMessageConst.Notification.NOTIFY_ICON, "");
        map2.put(RemoteMessageConst.Notification.TITLE_LOC_ARGS, strArr);
        map2.put(RemoteMessageConst.Notification.BODY_LOC_ARGS, strArr);
        map2.put(RemoteMessageConst.Notification.TICKER, "");
        map2.put(RemoteMessageConst.Notification.NOTIFY_TITLE, "");
        map2.put("content", "");
        HashMap<String, Object> map3 = new HashMap<>(8);
        f103500h = map3;
        map3.put("icon", "");
        map3.put("color", "");
        map3.put(RemoteMessageConst.Notification.SOUND, "");
        map3.put(RemoteMessageConst.Notification.DEFAULT_LIGHT_SETTINGS, 1);
        map3.put(RemoteMessageConst.Notification.LIGHT_SETTINGS, iArr);
        map3.put(RemoteMessageConst.Notification.DEFAULT_SOUND, 1);
        map3.put(RemoteMessageConst.Notification.DEFAULT_VIBRATE_TIMINGS, 1);
        map3.put(RemoteMessageConst.Notification.VIBRATE_TIMINGS, jArr);
        HashMap<String, Object> map4 = new HashMap<>(8);
        f103501i = map4;
        map4.put("tag", "");
        map4.put(RemoteMessageConst.Notification.WHEN, "");
        map4.put(RemoteMessageConst.Notification.LOCAL_ONLY, 1);
        map4.put(RemoteMessageConst.Notification.BADGE_SET_NUM, "");
        map4.put("priority", "");
        map4.put(RemoteMessageConst.Notification.AUTO_CANCEL, 1);
        map4.put("visibility", "");
        map4.put(RemoteMessageConst.Notification.CHANNEL_ID, "");
        HashMap<String, Object> map5 = new HashMap<>(3);
        f103502j = map5;
        map5.put(RemoteMessageConst.Notification.CLICK_ACTION, "");
        map5.put(RemoteMessageConst.Notification.INTENT_URI, "");
        map5.put("url", "");
        CREATOR = new C27528a();
    }

    public RemoteMessage(Bundle bundle) {
        this.f103503a = m110712a(bundle);
    }

    /* renamed from: a */
    private Bundle m110712a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        JSONObject jSONObjectM110715b = m110715b(bundle);
        JSONObject jSONObjectM110714a = m110714a(jSONObjectM110715b);
        String string = JsonUtil.getString(jSONObjectM110714a, "data", null);
        bundle2.putString(RemoteMessageConst.ANALYTIC_INFO, JsonUtil.getString(jSONObjectM110714a, RemoteMessageConst.ANALYTIC_INFO, null));
        bundle2.putString(RemoteMessageConst.DEVICE_TOKEN, bundle.getString(RemoteMessageConst.DEVICE_TOKEN));
        JSONObject jSONObjectM110718d = m110718d(jSONObjectM110714a);
        JSONObject jSONObjectM110716b = m110716b(jSONObjectM110718d);
        JSONObject jSONObjectM110717c = m110717c(jSONObjectM110718d);
        if (bundle.getInt(RemoteMessageConst.INPUT_TYPE) == 1 && AbstractC27532d.m110729a(jSONObjectM110714a, jSONObjectM110718d, string)) {
            bundle2.putString("data", AbstractC27529a.m110722a(bundle.getByteArray(RemoteMessageConst.MSGBODY)));
            return bundle2;
        }
        String string2 = bundle.getString("to");
        String string3 = bundle.getString("message_type");
        String string4 = JsonUtil.getString(jSONObjectM110714a, RemoteMessageConst.MSGID, null);
        bundle2.putString("to", string2);
        bundle2.putString("data", string);
        bundle2.putString(RemoteMessageConst.MSGID, string4);
        bundle2.putString("message_type", string3);
        JsonUtil.transferJsonObjectToBundle(jSONObjectM110715b, bundle2, f103498f);
        bundle2.putBundle("notification", m110713a(jSONObjectM110715b, jSONObjectM110714a, jSONObjectM110718d, jSONObjectM110716b, jSONObjectM110717c));
        return bundle2;
    }

    /* renamed from: b */
    private static JSONObject m110715b(Bundle bundle) {
        try {
            return new JSONObject(AbstractC27529a.m110722a(bundle.getByteArray(RemoteMessageConst.MSGBODY)));
        } catch (JSONException unused) {
            HMSLog.m112537w("RemoteMessage", "JSONException:parse message body failed.");
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* renamed from: c */
    private static JSONObject m110717c(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.PARAM);
        }
        return null;
    }

    /* renamed from: d */
    private static JSONObject m110718d(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
        }
        return null;
    }

    public String getAnalyticInfo() {
        return this.f103503a.getString(RemoteMessageConst.ANALYTIC_INFO);
    }

    public Map<String, String> getAnalyticInfoMap() {
        HashMap map = new HashMap();
        String string = this.f103503a.getString(RemoteMessageConst.ANALYTIC_INFO);
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String strValueOf = String.valueOf(itKeys.next());
                    map.put(strValueOf, String.valueOf(jSONObject.get(strValueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.m112537w("RemoteMessage", "JSONException: get analyticInfo from map failed.");
            }
        }
        return map;
    }

    public String getCollapseKey() {
        return this.f103503a.getString(RemoteMessageConst.COLLAPSE_KEY);
    }

    public String getData() {
        return this.f103503a.getString("data");
    }

    public Map<String, String> getDataOfMap() {
        HashMap map = new HashMap();
        String string = this.f103503a.getString("data");
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String strValueOf = String.valueOf(itKeys.next());
                    map.put(strValueOf, String.valueOf(jSONObject.get(strValueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.m112537w("RemoteMessage", "JSONException: get data from map failed");
            }
        }
        return map;
    }

    public String getFrom() {
        return this.f103503a.getString("from");
    }

    public String getMessageId() {
        return this.f103503a.getString(RemoteMessageConst.MSGID);
    }

    public String getMessageType() {
        return this.f103503a.getString("message_type");
    }

    public Notification getNotification() {
        Bundle bundle = this.f103503a.getBundle("notification");
        C27528a c27528a = null;
        if (this.f103504b == null && bundle != null) {
            this.f103504b = new Notification(bundle, c27528a);
        }
        if (this.f103504b == null) {
            this.f103504b = new Notification(new Bundle(), c27528a);
        }
        return this.f103504b;
    }

    public int getOriginalUrgency() {
        int i11 = this.f103503a.getInt(RemoteMessageConst.ORI_URGENCY);
        if (i11 == 1 || i11 == 2) {
            return i11;
        }
        return 0;
    }

    public int getReceiptMode() {
        return this.f103503a.getInt(RemoteMessageConst.RECEIPT_MODE);
    }

    public int getSendMode() {
        return this.f103503a.getInt(RemoteMessageConst.SEND_MODE);
    }

    public long getSentTime() {
        try {
            String string = this.f103503a.getString("sendTime");
            if (TextUtils.isEmpty(string)) {
                return 0L;
            }
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            HMSLog.m112537w("RemoteMessage", "NumberFormatException: get sendTime error.");
            return 0L;
        }
    }

    public String getTo() {
        return this.f103503a.getString("to");
    }

    public String getToken() {
        return this.f103503a.getString(RemoteMessageConst.DEVICE_TOKEN);
    }

    public int getTtl() {
        return this.f103503a.getInt(RemoteMessageConst.TTL);
    }

    public int getUrgency() {
        int i11 = this.f103503a.getInt(RemoteMessageConst.URGENCY);
        if (i11 == 1 || i11 == 2) {
            return i11;
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeBundle(this.f103503a);
        parcel.writeSerializable(this.f103504b);
    }

    public RemoteMessage(Parcel parcel) {
        this.f103503a = parcel.readBundle();
        this.f103504b = (Notification) parcel.readSerializable();
    }

    /* renamed from: b */
    private static JSONObject m110716b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.NOTIFY_DETAIL);
        }
        return null;
    }

    /* renamed from: a */
    private Bundle m110713a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        Bundle bundle = new Bundle();
        JsonUtil.transferJsonObjectToBundle(jSONObject3, bundle, f103499g);
        JsonUtil.transferJsonObjectToBundle(jSONObject4, bundle, f103500h);
        JsonUtil.transferJsonObjectToBundle(jSONObject, bundle, f103501i);
        JsonUtil.transferJsonObjectToBundle(jSONObject5, bundle, f103502j);
        bundle.putInt(RemoteMessageConst.Notification.NOTIFY_ID, JsonUtil.getInt(jSONObject2, RemoteMessageConst.Notification.NOTIFY_ID, 0));
        return bundle;
    }

    /* renamed from: a */
    private static JSONObject m110714a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);
        }
        return null;
    }
}
