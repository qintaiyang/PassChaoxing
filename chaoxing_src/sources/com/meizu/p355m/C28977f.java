package com.meizu.p355m;

import android.os.Parcel;
import android.os.Parcelable;
import com.meizu.cloud.pushinternal.DebugLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.m.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28977f implements Parcelable {
    public static final Parcelable.Creator<C28977f> CREATOR = new a();

    /* renamed from: a */
    private String f109044a;

    /* renamed from: b */
    private String f109045b;

    /* renamed from: c */
    private boolean f109046c;

    /* renamed from: d */
    private String f109047d;

    /* renamed from: e */
    private String f109048e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.m.f$a */
    public class a implements Parcelable.Creator<C28977f> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28977f createFromParcel(Parcel parcel) {
            return new C28977f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28977f[] newArray(int i11) {
            return new C28977f[i11];
        }
    }

    public C28977f() {
        this.f109046c = false;
    }

    /* renamed from: a */
    public static C28977f m115978a(JSONObject jSONObject) {
        String str;
        C28977f c28977f = new C28977f();
        if (jSONObject != null) {
            try {
                if (!jSONObject.isNull("taskId")) {
                    c28977f.m115985c(jSONObject.getString("taskId"));
                }
                if (!jSONObject.isNull("time")) {
                    c28977f.m115987d(jSONObject.getString("time"));
                }
                if (!jSONObject.isNull("pushExtra")) {
                    c28977f.m115981a(jSONObject.getInt("pushExtra") == 0);
                }
                return c28977f;
            } catch (JSONException e11) {
                str = " parse statics message error " + e11.getMessage();
            }
        } else {
            str = "no control statics can parse ";
        }
        DebugLogger.m115483e("statics", str);
        return c28977f;
    }

    /* renamed from: b */
    public void m115982b(String str) {
        this.f109048e = str;
    }

    /* renamed from: c */
    public String m115984c() {
        return this.f109048e;
    }

    /* renamed from: d */
    public String m115986d() {
        return this.f109044a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C28977f(Parcel parcel) {
        this.f109046c = false;
        this.f109044a = parcel.readString();
        this.f109045b = parcel.readString();
        this.f109046c = parcel.readByte() != 0;
        this.f109047d = parcel.readString();
        this.f109048e = parcel.readString();
    }

    /* renamed from: a */
    public String m115979a() {
        return this.f109047d;
    }

    /* renamed from: b */
    public boolean m115983b() {
        return this.f109046c;
    }

    /* renamed from: c */
    public void m115985c(String str) {
        this.f109044a = str;
    }

    /* renamed from: d */
    public void m115987d(String str) {
        this.f109045b = str;
    }

    /* renamed from: e */
    public String m115988e() {
        return this.f109045b;
    }

    public String toString() {
        return "Statics{taskId='" + this.f109044a + "', time='" + this.f109045b + "', pushExtra=" + this.f109046c + ", deviceId='" + this.f109047d + "', seqId='" + this.f109048e + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f109044a);
        parcel.writeString(this.f109045b);
        parcel.writeByte(this.f109046c ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f109047d);
        parcel.writeString(this.f109048e);
    }

    /* renamed from: a */
    public void m115980a(String str) {
        this.f109047d = str;
    }

    /* renamed from: a */
    public void m115981a(boolean z11) {
        this.f109046c = z11;
    }
}
