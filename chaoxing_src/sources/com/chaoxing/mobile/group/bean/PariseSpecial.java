package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PariseSpecial implements Parcelable {
    public static final Parcelable.Creator<PariseSpecial> CREATOR = new C13710a();
    private int courseId;
    private String cover;
    private long createTime;
    private String creatorId;
    private String creatorName;
    private String creatorPuid;
    private String name;
    private String openUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.PariseSpecial$a */
    public class C13710a implements Parcelable.Creator<PariseSpecial> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PariseSpecial createFromParcel(Parcel in2) {
            return new PariseSpecial(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PariseSpecial[] newArray(int size) {
            return new PariseSpecial[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCourseId() {
        return this.courseId;
    }

    public String getCover() {
        return this.cover;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public String getCreatorPuid() {
        return this.creatorPuid;
    }

    public String getName() {
        return this.name;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }

    public void setCreatorPuid(String creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOpenUrl(String openUrl) {
        this.openUrl = openUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.courseId);
        dest.writeString(this.cover);
        dest.writeLong(this.createTime);
        dest.writeString(this.creatorPuid);
        dest.writeString(this.name);
        dest.writeString(this.openUrl);
        dest.writeString(this.creatorId);
        dest.writeString(this.creatorName);
    }

    public PariseSpecial(Parcel in2) {
        this.courseId = in2.readInt();
        this.cover = in2.readString();
        this.createTime = in2.readLong();
        this.creatorPuid = in2.readString();
        this.name = in2.readString();
        this.openUrl = in2.readString();
        this.creatorId = in2.readString();
        this.creatorName = in2.readString();
    }
}
