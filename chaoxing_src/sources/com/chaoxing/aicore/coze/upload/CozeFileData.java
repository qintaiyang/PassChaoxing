package com.chaoxing.aicore.coze.upload;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeFileData implements Parcelable {
    public static final Parcelable.Creator<CozeFileData> CREATOR = new C5710a();
    private String cx_cs_objectId;
    private String msg;
    private String name;
    private String objectid;
    private String picUrl;
    private int questionType;
    private String size;
    private boolean status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.upload.CozeFileData$a */
    public class C5710a implements Parcelable.Creator<CozeFileData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CozeFileData createFromParcel(Parcel in2) {
            return new CozeFileData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CozeFileData[] newArray(int size) {
            return new CozeFileData[size];
        }
    }

    public CozeFileData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CozeFileData(Parcel in2) {
        this.msg = in2.readString();
        this.picUrl = in2.readString();
        this.size = in2.readString();
        this.name = in2.readString();
        this.questionType = in2.readInt();
        this.objectid = in2.readString();
        this.cx_cs_objectId = in2.readString();
        this.status = in2.readByte() != 0;
    }

    public String getCx_cs_objectId() {
        return this.cx_cs_objectId;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getName() {
        return this.name;
    }

    public String getObjectid() {
        return this.objectid;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public int getQuestionType() {
        return this.questionType;
    }

    public String getSize() {
        return this.size;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setCx_cs_objectId(String cx_cs_objectId) {
        this.cx_cs_objectId = cx_cs_objectId;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setObjectid(String objectid) {
        this.objectid = objectid;
    }

    public void setPicUrl(String picUrl) {
        this.picUrl = picUrl;
    }

    public void setQuestionType(int questionType) {
        this.questionType = questionType;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.msg);
        parcel.writeString(this.picUrl);
        parcel.writeString(this.size);
        parcel.writeString(this.name);
        parcel.writeInt(this.questionType);
        parcel.writeString(this.objectid);
        parcel.writeString(this.cx_cs_objectId);
        parcel.writeByte(this.status ? (byte) 1 : (byte) 0);
    }
}
