package com.chaoxing.aicore.platform.star.session;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CustomSessionData implements Parcelable {
    public static final Parcelable.Creator<CustomSessionData> CREATOR = new C5868a();
    public static final String ID_AI_IMAGE = "id_ai_image";
    public static final String ID_AI_PPT = "id_ai_ppt";

    /* renamed from: id */
    private String f17146id;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.star.session.CustomSessionData$a */
    public class C5868a implements Parcelable.Creator<CustomSessionData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CustomSessionData createFromParcel(Parcel in2) {
            return new CustomSessionData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CustomSessionData[] newArray(int size) {
            return new CustomSessionData[size];
        }
    }

    public CustomSessionData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CustomSessionData(Parcel in2) {
        this.f17146id = in2.readString();
        this.name = in2.readString();
    }

    public String getId() {
        return this.f17146id;
    }

    public String getName() {
        return this.name;
    }

    public void setId(String id2) {
        this.f17146id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f17146id);
        dest.writeString(this.name);
    }
}
