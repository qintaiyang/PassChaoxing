package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCmdData implements Parcelable {
    public static final Parcelable.Creator<AiCmdData> CREATOR = new C5715a();
    private AiResource aiResource;
    private AiData data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiCmdData$a */
    public class C5715a implements Parcelable.Creator<AiCmdData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiCmdData createFromParcel(Parcel in2) {
            return new AiCmdData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiCmdData[] newArray(int size) {
            return new AiCmdData[size];
        }
    }

    public AiCmdData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiCmdData(Parcel in2) {
        this.data = (AiData) in2.readParcelable(AiData.class.getClassLoader());
        this.aiResource = (AiResource) in2.readParcelable(AiResource.class.getClassLoader());
    }

    public AiResource getAiResource() {
        return this.aiResource;
    }

    public AiData getData() {
        return this.data;
    }

    public void setAiResource(AiResource aiResource) {
        this.aiResource = aiResource;
    }

    public void setData(AiData data) {
        this.data = data;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
        dest.writeParcelable(this.aiResource, flags);
    }
}
