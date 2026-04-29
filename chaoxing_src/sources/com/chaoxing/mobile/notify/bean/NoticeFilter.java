package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeFilter implements Parcelable {
    public static final Parcelable.Creator<NoticeFilter> CREATOR = new C19032a();
    private String code_rules;
    private String dataId;
    private String extendParams;
    private int folderId;

    /* renamed from: id */
    private int f69648id;
    private long insertTime;
    private boolean isFuncDept;
    private String keyword;
    private int keywordType;
    private int logic;
    private String name;
    private boolean needUpdate;
    private String pic;
    private String puid;
    private int type;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeFilter$a */
    public class C19032a implements Parcelable.Creator<NoticeFilter> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeFilter createFromParcel(Parcel source) {
            return new NoticeFilter(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeFilter[] newArray(int size) {
            return new NoticeFilter[size];
        }
    }

    public NoticeFilter() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeFilter(Parcel in2) {
        this.code_rules = in2.readString();
        this.dataId = in2.readString();
        this.folderId = in2.readInt();
        this.f69648id = in2.readInt();
        this.insertTime = in2.readLong();
        this.name = in2.readString();
        this.pic = in2.readString();
        this.puid = in2.readString();
        this.type = in2.readInt();
        this.updateTime = in2.readLong();
        this.isFuncDept = in2.readByte() != 0;
        this.needUpdate = in2.readByte() != 0;
        this.keyword = in2.readString();
        this.logic = in2.readInt();
        this.keywordType = in2.readInt();
        this.extendParams = in2.readString();
    }

    public String getCode_rules() {
        return this.code_rules;
    }

    public String getDataId() {
        return this.dataId;
    }

    public String getExtendParams() {
        return this.extendParams;
    }

    public int getFolderId() {
        return this.folderId;
    }

    public int getId() {
        return this.f69648id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public int getKeywordType() {
        return this.keywordType;
    }

    public int getLogic() {
        return this.logic;
    }

    public String getName() {
        return this.name;
    }

    public String getPic() {
        return this.pic;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getType() {
        return this.type;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public boolean isFuncDept() {
        return this.isFuncDept;
    }

    public boolean isNeedUpdate() {
        return this.needUpdate;
    }

    public void setCode_rules(String code_rules) {
        this.code_rules = code_rules;
    }

    public void setDataId(String dataId) {
        this.dataId = dataId;
    }

    public void setExtendParams(String extendParams) {
        this.extendParams = extendParams;
    }

    public void setFolderId(int folderId) {
        this.folderId = folderId;
    }

    public void setFuncDept(boolean funcDept) {
        this.isFuncDept = funcDept;
    }

    public void setId(int id2) {
        this.f69648id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public void setKeywordType(int keywordType) {
        this.keywordType = keywordType;
    }

    public void setLogic(int logic) {
        this.logic = logic;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNeedUpdate(boolean needUpdate) {
        this.needUpdate = needUpdate;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.code_rules);
        parcel.writeString(this.dataId);
        parcel.writeInt(this.folderId);
        parcel.writeInt(this.f69648id);
        parcel.writeLong(this.insertTime);
        parcel.writeString(this.name);
        parcel.writeString(this.pic);
        parcel.writeString(this.puid);
        parcel.writeInt(this.type);
        parcel.writeLong(this.updateTime);
        parcel.writeByte(this.isFuncDept ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needUpdate ? (byte) 1 : (byte) 0);
        parcel.writeString(this.keyword);
        parcel.writeInt(this.logic);
        parcel.writeInt(this.keywordType);
        parcel.writeString(this.extendParams);
    }
}
