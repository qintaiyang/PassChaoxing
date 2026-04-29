package com.meizu.p355m;

import android.os.Parcel;
import android.os.Parcelable;
import com.meizu.cloud.pushinternal.DebugLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.m.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28972a implements Parcelable {
    public static final Parcelable.Creator<C28972a> CREATOR = new a();

    /* renamed from: a */
    private int f109017a;

    /* renamed from: b */
    private int f109018b;

    /* renamed from: c */
    private int f109019c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.m.a$a */
    public class a implements Parcelable.Creator<C28972a> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28972a createFromParcel(Parcel parcel) {
            return new C28972a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28972a[] newArray(int i11) {
            return new C28972a[i11];
        }
    }

    public C28972a() {
    }

    /* renamed from: a */
    public int m115923a() {
        return this.f109017a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C28972a(Parcel parcel) {
        this.f109017a = parcel.readInt();
        this.f109018b = parcel.readInt();
        this.f109019c = parcel.readInt();
    }

    /* renamed from: a */
    public static C28972a m115922a(JSONObject jSONObject) {
        String str;
        C28972a c28972a = new C28972a();
        if (jSONObject != null) {
            try {
                if (!jSONObject.isNull("pushType")) {
                    c28972a.m115926c(jSONObject.getInt("pushType"));
                }
                if (!jSONObject.isNull("cached")) {
                    c28972a.m115925b(jSONObject.getInt("cached"));
                }
                if (!jSONObject.isNull("cacheNum")) {
                    c28972a.m115924a(jSONObject.getInt("cacheNum"));
                }
                return c28972a;
            } catch (JSONException e11) {
                str = " parse control message error " + e11.getMessage();
            }
        } else {
            str = "no control message can parse ";
        }
        DebugLogger.m115483e("ctl", str);
        return c28972a;
    }

    /* renamed from: b */
    public void m115925b(int i11) {
        this.f109018b = i11;
    }

    /* renamed from: c */
    public void m115926c(int i11) {
        this.f109017a = i11;
    }

    public String toString() {
        return "Control{pushType=" + this.f109017a + ", cached=" + this.f109018b + ", cacheNum=" + this.f109019c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f109017a);
        parcel.writeInt(this.f109018b);
        parcel.writeInt(this.f109019c);
    }

    /* renamed from: a */
    public void m115924a(int i11) {
        this.f109019c = i11;
    }
}
