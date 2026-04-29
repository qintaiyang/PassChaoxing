package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DeepSeekRefExtra implements Parcelable {
    public static final Parcelable.Creator<DeepSeekRefExtra> CREATOR = new C5750a();
    private String auth_info;
    private String final_ref;
    private String freshness_info;
    private String rel_info;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.DeepSeekRefExtra$a */
    public class C5750a implements Parcelable.Creator<DeepSeekRefExtra> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeepSeekRefExtra createFromParcel(Parcel in2) {
            return new DeepSeekRefExtra(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DeepSeekRefExtra[] newArray(int size) {
            return new DeepSeekRefExtra[size];
        }
    }

    public DeepSeekRefExtra() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DeepSeekRefExtra(Parcel in2) {
        this.rel_info = in2.readString();
        this.freshness_info = in2.readString();
        this.auth_info = in2.readString();
        this.final_ref = in2.readString();
    }

    public String getAuth_info() {
        return this.auth_info;
    }

    public String getFinal_ref() {
        return this.final_ref;
    }

    public String getFreshness_info() {
        return this.freshness_info;
    }

    public String getRel_info() {
        return this.rel_info;
    }

    public void setAuth_info(String auth_info) {
        this.auth_info = auth_info;
    }

    public void setFinal_ref(String final_ref) {
        this.final_ref = final_ref;
    }

    public void setFreshness_info(String freshness_info) {
        this.freshness_info = freshness_info;
    }

    public void setRel_info(String rel_info) {
        this.rel_info = rel_info;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.rel_info);
        dest.writeString(this.freshness_info);
        dest.writeString(this.auth_info);
        dest.writeString(this.final_ref);
    }
}
