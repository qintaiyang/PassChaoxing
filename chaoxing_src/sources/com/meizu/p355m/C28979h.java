package com.meizu.p355m;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushinternal.DebugLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.m.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28979h implements Parcelable {
    public static final Parcelable.Creator<C28979h> CREATOR = new a();

    /* renamed from: a */
    private C28973b f109054a;

    /* renamed from: b */
    private String f109055b;

    /* renamed from: c */
    private int f109056c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.m.h$a */
    public class a implements Parcelable.Creator<C28979h> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28979h createFromParcel(Parcel parcel) {
            return new C28979h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28979h[] newArray(int i11) {
            return new C28979h[i11];
        }
    }

    public C28979h(Parcel parcel) {
        this.f109054a = (C28973b) parcel.readParcelable(C28973b.class.getClassLoader());
        this.f109055b = parcel.readString();
        this.f109056c = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C28979h(String str, String str2, String str3, String str4, String str5) {
        this.f109055b = str2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull(RemoteMessageConst.Notification.NOTIFY_ID)) {
                this.f109056c = jSONObject.getInt(RemoteMessageConst.Notification.NOTIFY_ID);
            }
        } catch (JSONException e11) {
            DebugLogger.m115483e("WithDrawMessage", "parse WithDrawMessage error " + e11.getMessage());
        }
        this.f109054a = new C28973b(str3, str4, str5);
    }

    /* renamed from: a */
    public C28973b m115997a() {
        return this.f109054a;
    }

    /* renamed from: b */
    public int m115998b() {
        return this.f109056c;
    }

    /* renamed from: c */
    public String m115999c() {
        return this.f109055b;
    }

    public String toString() {
        return "WithDrawMessage{controlMessage=" + this.f109054a + ", revokePackageName='" + this.f109055b + "', notifyId=" + this.f109056c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f109054a, i11);
        parcel.writeString(this.f109055b);
        parcel.writeInt(this.f109056c);
    }
}
