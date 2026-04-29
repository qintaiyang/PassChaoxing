package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "LimiteSendTypeData")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LimiteSendTypeData implements Parcelable {
    public static final Parcelable.Creator<LimiteSendTypeData> CREATOR = new C8589a();

    @NonNull
    @PrimaryKey
    private String fid;
    private String json;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.LimiteSendTypeData$a */
    public class C8589a implements Parcelable.Creator<LimiteSendTypeData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LimiteSendTypeData createFromParcel(Parcel in2) {
            return new LimiteSendTypeData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LimiteSendTypeData[] newArray(int size) {
            return new LimiteSendTypeData[size];
        }
    }

    public LimiteSendTypeData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LimiteSendTypeData(Parcel in2) {
        this.fid = in2.readString();
        this.json = in2.readString();
    }

    public String getFid() {
        return this.fid;
    }

    public String getJson() {
        return this.json;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setJson(String json) {
        this.json = json;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fid);
        dest.writeString(this.json);
    }
}
