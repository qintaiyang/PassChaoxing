package com.meizu.p336c0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.c0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28883a implements Parcelable {
    public static final Parcelable.Creator<C28883a> CREATOR = new a();

    /* renamed from: a */
    private int f108744a;

    /* renamed from: b */
    private String f108745b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.c0.a$a */
    public class a implements Parcelable.Creator<C28883a> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28883a createFromParcel(Parcel parcel) {
            return new C28883a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28883a[] newArray(int i11) {
            return new C28883a[i11];
        }
    }

    public C28883a() {
        this.f108744a = 0;
    }

    /* renamed from: b */
    public static C28883a m115474b(MessageV3 messageV3) {
        C28883a c28883aM115472a;
        try {
            c28883aM115472a = !TextUtils.isEmpty(messageV3.getNotificationMessage()) ? m115473a(new JSONObject(messageV3.getNotificationMessage()).getJSONObject("data").getJSONObject(PushConstants.EXTRA).getJSONObject("no")) : null;
        } catch (Exception e11) {
            DebugLogger.m115483e("NotifyOption", "parse flyme NotifyOption setting error " + e11.getMessage() + " so get from notificationMessage");
            c28883aM115472a = m115472a(messageV3.getNotificationMessage());
        }
        DebugLogger.m115485i("NotifyOption", "current notify option is " + c28883aM115472a);
        return c28883aM115472a;
    }

    /* renamed from: a */
    public int m115476a() {
        return this.f108744a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C28883a(Parcel parcel) {
        this.f108744a = 0;
        this.f108744a = parcel.readInt();
        this.f108745b = parcel.readString();
    }

    /* renamed from: a */
    public static int m115471a(MessageV3 messageV3) {
        C28883a c28883aM115474b = m115474b(messageV3);
        if (c28883aM115474b != null) {
            return c28883aM115474b.m115476a();
        }
        return 0;
    }

    /* renamed from: b */
    public static C28883a m115475b(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException e11) {
                DebugLogger.m115483e("NotifyOption", "parse json string error " + e11.getMessage());
            }
        }
        return m115473a(jSONObject);
    }

    /* renamed from: c */
    public void m115479c(String str) {
        this.f108745b = str;
    }

    public String toString() {
        return "NotifyOption{notifyId=" + this.f108744a + ", notifyKey='" + this.f108745b + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f108744a);
        parcel.writeString(this.f108745b);
    }

    /* renamed from: a */
    private static C28883a m115472a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return m115475b(new JSONObject(str).getString("no"));
        } catch (JSONException e11) {
            DebugLogger.m115483e("NotifyOption", "parse notificationMessage error " + e11.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public String m115478b() {
        return this.f108745b;
    }

    /* renamed from: a */
    public static C28883a m115473a(JSONObject jSONObject) {
        String str;
        C28883a c28883a = new C28883a();
        if (jSONObject != null) {
            try {
                if (!jSONObject.isNull("ni")) {
                    c28883a.m115477a(jSONObject.getInt("ni"));
                }
                if (!jSONObject.isNull("nk")) {
                    c28883a.m115479c(jSONObject.getString("nk"));
                }
                return c28883a;
            } catch (JSONException e11) {
                str = "parse json obj error " + e11.getMessage();
            }
        } else {
            str = "no such tag NotifyOption";
        }
        DebugLogger.m115483e("NotifyOption", str);
        return c28883a;
    }

    /* renamed from: a */
    public void m115477a(int i11) {
        this.f108744a = i11;
    }
}
