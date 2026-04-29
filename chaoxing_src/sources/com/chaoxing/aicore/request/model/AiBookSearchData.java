package com.chaoxing.aicore.request.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiBookSearchData implements Parcelable {
    public static final Parcelable.Creator<AiBookSearchData> CREATOR = new C5919a();
    private List<CloudData> cloudDataList;
    private String datas;
    private String msg;
    private String process;
    private String status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.model.AiBookSearchData$a */
    public class C5919a implements Parcelable.Creator<AiBookSearchData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiBookSearchData createFromParcel(Parcel in2) {
            return new AiBookSearchData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiBookSearchData[] newArray(int size) {
            return new AiBookSearchData[size];
        }
    }

    public AiBookSearchData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiBookSearchData(Parcel in2) {
        this.process = in2.readString();
        this.datas = in2.readString();
        this.cloudDataList = in2.createTypedArrayList(CloudData.CREATOR);
        this.status = in2.readString();
        this.msg = in2.readString();
    }

    public List<CloudData> getCloudDataList() {
        return this.cloudDataList;
    }

    public String getDatas() {
        return this.datas;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getProcess() {
        return this.process;
    }

    public String getStatus() {
        return this.status;
    }

    public void setCloudDataList(List<CloudData> cloudDataList) {
        this.cloudDataList = cloudDataList;
    }

    public void setDatas(String datas) {
        this.datas = datas;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setProcess(String process) {
        this.process = process;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.process);
        dest.writeString(this.datas);
        dest.writeTypedList(this.cloudDataList);
        dest.writeString(this.status);
        dest.writeString(this.msg);
    }
}
