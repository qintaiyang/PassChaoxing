package com.chaoxing.dao.care;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(primaryKeys = {"ftuid"}, tableName = SpecialCareInfo.TABLE_NAME)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SpecialCareInfo implements Parcelable {
    public static final Parcelable.Creator<SpecialCareInfo> CREATOR = new C6830a();
    public static final String TABLE_NAME = "special_care_info";

    @NonNull
    private String ftuid;

    /* renamed from: id */
    private String f21318id;
    private String insertTime;

    @NonNull
    private String tuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.care.SpecialCareInfo$a */
    public class C6830a implements Parcelable.Creator<SpecialCareInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpecialCareInfo createFromParcel(Parcel in2) {
            return new SpecialCareInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpecialCareInfo[] newArray(int size) {
            return new SpecialCareInfo[size];
        }
    }

    public SpecialCareInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SpecialCareInfo(Parcel in2) {
        this.ftuid = in2.readString();
        this.tuid = in2.readString();
        this.f21318id = in2.readString();
        this.insertTime = in2.readString();
    }

    @NonNull
    public String getFtuid() {
        return this.ftuid;
    }

    public String getId() {
        return this.f21318id;
    }

    public String getInsertTime() {
        return this.insertTime;
    }

    public String getTuid() {
        return this.tuid;
    }

    public void setFtuid(@NonNull String ftuid) {
        this.ftuid = ftuid;
    }

    public void setId(String id2) {
        this.f21318id = id2;
    }

    public void setInsertTime(String insertTime) {
        this.insertTime = insertTime;
    }

    public void setTuid(String tuid) {
        this.tuid = tuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.ftuid);
        dest.writeString(this.tuid);
        dest.writeString(this.f21318id);
        dest.writeString(this.insertTime);
    }
}
