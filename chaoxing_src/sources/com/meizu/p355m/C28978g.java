package com.meizu.p355m;

import android.os.Parcel;
import android.os.Parcelable;
import com.meizu.cloud.pushinternal.DebugLogger;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.m.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28978g implements Parcelable {
    public static final Parcelable.Creator<C28978g> CREATOR = new a();

    /* renamed from: a */
    private int f109049a;

    /* renamed from: b */
    private boolean f109050b;

    /* renamed from: c */
    private List<String> f109051c;

    /* renamed from: d */
    private C28973b f109052d;

    /* renamed from: e */
    private String f109053e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.m.g$a */
    public class a implements Parcelable.Creator<C28978g> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28978g createFromParcel(Parcel parcel) {
            return new C28978g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28978g[] newArray(int i11) {
            return new C28978g[i11];
        }
    }

    public C28978g(Parcel parcel) {
        this.f109049a = parcel.readInt();
        this.f109050b = parcel.readByte() != 0;
        this.f109051c = parcel.createStringArrayList();
        this.f109052d = (C28973b) parcel.readParcelable(C28973b.class.getClassLoader());
        this.f109053e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C28978g(String str, String str2, String str3, String str4) {
        this.f109053e = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull("max_size")) {
                this.f109049a = jSONObject.getInt("max_size");
            }
            if (!jSONObject.isNull("wifi_upload")) {
                this.f109050b = jSONObject.getBoolean("wifi_upload");
            }
            if (!jSONObject.isNull("upload_files")) {
                JSONArray jSONArray = jSONObject.getJSONArray("upload_files");
                this.f109051c = new ArrayList();
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    this.f109051c.add(jSONArray.getString(i11));
                }
            }
        } catch (JSONException e11) {
            DebugLogger.m115483e("UploadLogMessage", "parse upload message error " + e11.getMessage());
        }
        this.f109052d = new C28973b(str2, str3, str4);
    }

    /* renamed from: a */
    public C28973b m115991a() {
        return this.f109052d;
    }

    /* renamed from: b */
    public List<String> m115992b() {
        return this.f109051c;
    }

    /* renamed from: c */
    public int m115993c() {
        return this.f109049a;
    }

    /* renamed from: d */
    public boolean m115994d() {
        return this.f109050b;
    }

    public String toString() {
        return "UploadLogMessage{maxSize=" + this.f109049a + ", wifiUpload=" + this.f109050b + ", fileList=" + this.f109051c + ", controlMessage=" + this.f109052d + ", uploadMessage='" + this.f109053e + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f109049a);
        parcel.writeByte(this.f109050b ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.f109051c);
        parcel.writeParcelable(this.f109052d, i11);
        parcel.writeString(this.f109053e);
    }
}
