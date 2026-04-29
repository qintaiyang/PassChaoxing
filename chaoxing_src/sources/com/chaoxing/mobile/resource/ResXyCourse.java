package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResXyCourse implements Parcelable {
    public static final Parcelable.Creator<ResXyCourse> CREATOR = new C20918a();
    private long courseNum;

    /* renamed from: id */
    private String f76779id;
    private boolean isJoin;
    private String name;
    private String provideschool;
    private String resContent;
    private String resLogo;
    private String resUrl;
    private String summary;
    private String teacherfactor;
    private int toolbarType;
    private int useClientTool;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResXyCourse$a */
    public class C20918a implements Parcelable.Creator<ResXyCourse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResXyCourse createFromParcel(Parcel in2) {
            return new ResXyCourse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResXyCourse[] newArray(int size) {
            return new ResXyCourse[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCourseNum() {
        return this.courseNum;
    }

    public String getId() {
        return this.f76779id;
    }

    public String getName() {
        return this.name;
    }

    public String getProvideschool() {
        return this.provideschool;
    }

    public String getResContent() {
        return this.resContent;
    }

    public String getResLogo() {
        return this.resLogo;
    }

    public String getResUrl() {
        return this.resUrl;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getTeacherfactor() {
        return this.teacherfactor;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public int getUseClientTool() {
        return this.useClientTool;
    }

    public boolean isJoin() {
        return this.isJoin;
    }

    public void setCourseNum(long courseNum) {
        this.courseNum = courseNum;
    }

    public void setId(String id2) {
        this.f76779id = id2;
    }

    public void setJoin(boolean join) {
        this.isJoin = join;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setProvideschool(String provideschool) {
        this.provideschool = provideschool;
    }

    public void setResContent(String resContent) {
        this.resContent = resContent;
    }

    public void setResLogo(String resLogo) {
        this.resLogo = resLogo;
    }

    public void setResUrl(String resUrl) {
        this.resUrl = resUrl;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setTeacherfactor(String teacherfactor) {
        this.teacherfactor = teacherfactor;
    }

    public void setToolbarType(int toolbarType) {
        this.toolbarType = toolbarType;
    }

    public void setUseClientTool(int useClientTool) {
        this.useClientTool = useClientTool;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f76779id);
        parcel.writeString(this.summary);
        parcel.writeString(this.teacherfactor);
        parcel.writeString(this.resUrl);
        parcel.writeString(this.resContent);
        parcel.writeString(this.resLogo);
        parcel.writeString(this.name);
        parcel.writeString(this.provideschool);
        parcel.writeInt(this.useClientTool);
        parcel.writeInt(this.toolbarType);
        parcel.writeLong(this.courseNum);
        parcel.writeByte(this.isJoin ? (byte) 1 : (byte) 0);
    }

    public ResXyCourse(Parcel in2) {
        this.f76779id = in2.readString();
        this.summary = in2.readString();
        this.teacherfactor = in2.readString();
        this.resUrl = in2.readString();
        this.resContent = in2.readString();
        this.resLogo = in2.readString();
        this.name = in2.readString();
        this.provideschool = in2.readString();
        this.useClientTool = in2.readInt();
        this.toolbarType = in2.readInt();
        this.courseNum = in2.readLong();
        this.isJoin = in2.readByte() == 1;
    }
}
