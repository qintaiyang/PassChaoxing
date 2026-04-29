package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class EditRecord implements Parcelable {
    public static final Parcelable.Creator<EditRecord> CREATOR = new C17276a();
    private String cid;
    private long createTime;
    private String createrPuid;
    private String info_json;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.EditRecord$a */
    public class C17276a implements Parcelable.Creator<EditRecord> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EditRecord createFromParcel(Parcel source) {
            return new EditRecord(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EditRecord[] newArray(int size) {
            return new EditRecord[size];
        }
    }

    public EditRecord() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EditRecord(Parcel in2) {
        this.cid = in2.readString();
        this.type = in2.readInt();
        this.createrPuid = in2.readString();
        this.createTime = in2.readLong();
        this.info_json = in2.readString();
    }

    public String getCid() {
        return this.cid;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public String getInfo_json() {
        return this.info_json;
    }

    public int getType() {
        return this.type;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreaterPuid(String createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setInfo_json(String info_json) {
        this.info_json = info_json;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cid);
        dest.writeInt(this.type);
        dest.writeString(this.createrPuid);
        dest.writeLong(this.createTime);
        dest.writeString(this.info_json);
    }
}
