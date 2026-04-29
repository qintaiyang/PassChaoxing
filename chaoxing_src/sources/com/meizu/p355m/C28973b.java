package com.meizu.p355m;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.m.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28973b implements Parcelable {
    public static final Parcelable.Creator<C28973b> CREATOR = new a();

    /* renamed from: a */
    private String f109020a;

    /* renamed from: b */
    private C28972a f109021b;

    /* renamed from: c */
    private C28977f f109022c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.m.b$a */
    public class a implements Parcelable.Creator<C28973b> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28973b createFromParcel(Parcel parcel) {
            return new C28973b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28973b[] newArray(int i11) {
            return new C28973b[i11];
        }
    }

    public C28973b() {
    }

    /* renamed from: a */
    public C28972a m115930a() {
        return this.f109021b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C28973b(Parcel parcel) {
        this.f109020a = parcel.readString();
        this.f109021b = (C28972a) parcel.readParcelable(C28972a.class.getClassLoader());
        this.f109022c = (C28977f) parcel.readParcelable(C28977f.class.getClassLoader());
    }

    /* renamed from: a */
    public static C28973b m115929a(String str) {
        C28973b c28973b = new C28973b();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c28973b.m115931a(C28972a.m115922a(jSONObject.getJSONObject("ctl")));
            c28973b.m115932a(C28977f.m115978a(jSONObject.getJSONObject("statics")));
            return c28973b;
        } catch (Exception e11) {
            DebugLogger.m115483e("ControlMessage", "parse control message error " + e11.getMessage());
            c28973b.m115932a(new C28977f());
            c28973b.m115931a(new C28972a());
            return c28973b;
        }
    }

    /* renamed from: b */
    public C28977f m115933b() {
        return this.f109022c;
    }

    public String toString() {
        return "ControlMessage{controlMessage='" + this.f109020a + "', control=" + this.f109021b + ", statics=" + this.f109022c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f109020a);
        parcel.writeParcelable(this.f109021b, i11);
        parcel.writeParcelable(this.f109022c, i11);
    }

    public C28973b(String str, String str2, String str3) {
        this.f109020a = str;
        if (TextUtils.isEmpty(str)) {
            this.f109021b = new C28972a();
            this.f109022c = new C28977f();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f109021b = C28972a.m115922a(jSONObject.getJSONObject("ctl"));
            C28977f c28977fM115978a = C28977f.m115978a(jSONObject.getJSONObject("statics"));
            this.f109022c = c28977fM115978a;
            c28977fM115978a.m115980a(str2);
            this.f109022c.m115982b(str3);
        } catch (JSONException e11) {
            this.f109021b = new C28972a();
            this.f109022c = new C28977f();
            DebugLogger.m115483e("ControlMessage", "parse control message error " + e11.getMessage());
        }
    }

    /* renamed from: a */
    public void m115931a(C28972a c28972a) {
        this.f109021b = c28972a;
    }

    /* renamed from: a */
    public void m115932a(C28977f c28977f) {
        this.f109022c = c28977f;
    }
}
