package com.chaoxing.xingyun.apm.storage.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "monitor_net")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NetModel implements Parcelable {
    public static final Parcelable.Creator<NetModel> CREATOR = new C25193a();
    private long createTime;
    private String data;
    private String extras;

    @NonNull
    @PrimaryKey
    private String recordId;
    private int state;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.storage.model.NetModel$a */
    public class C25193a implements Parcelable.Creator<NetModel> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NetModel createFromParcel(Parcel in2) {
            return new NetModel(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NetModel[] newArray(int size) {
            return new NetModel[size];
        }
    }

    public NetModel(@NonNull String recordId) {
        this.recordId = recordId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getData() {
        return this.data;
    }

    public String getExtras() {
        return this.extras;
    }

    @NonNull
    public String getRecordId() {
        return this.recordId;
    }

    public int getState() {
        return this.state;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setExtras(String extras) {
        this.extras = extras;
    }

    public void setRecordId(@NonNull String recordId) {
        this.recordId = recordId;
    }

    public void setState(int state) {
        this.state = state;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.recordId);
        dest.writeString(this.data);
        dest.writeString(this.extras);
        dest.writeInt(this.state);
        dest.writeLong(this.createTime);
    }

    public NetModel(Parcel in2) {
        this.recordId = in2.readString();
        this.data = in2.readString();
        this.extras = in2.readString();
        this.state = in2.readInt();
        this.createTime = in2.readLong();
    }
}
