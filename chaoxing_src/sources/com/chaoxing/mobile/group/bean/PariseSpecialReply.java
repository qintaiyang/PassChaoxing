package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.TopicImage;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PariseSpecialReply implements Parcelable {
    public static final Parcelable.Creator<PariseSpecialReply> CREATOR = new C13711a();
    private String circleId;
    private String content;
    private long createTime;
    private String creatorId;
    private String creatorName;
    private String creatorPuid;

    /* renamed from: id */
    private int f46948id;
    private List<TopicImage> imgData;
    private String name;
    private String openUrl;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.PariseSpecialReply$a */
    public class C13711a implements Parcelable.Creator<PariseSpecialReply> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PariseSpecialReply createFromParcel(Parcel in2) {
            return new PariseSpecialReply(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PariseSpecialReply[] newArray(int size) {
            return new PariseSpecialReply[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCircleId() {
        return this.circleId;
    }

    public String getContent() {
        return this.content;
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

    public int getId() {
        return this.f46948id;
    }

    public List<TopicImage> getImgData() {
        return this.imgData;
    }

    public String getName() {
        return this.name;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCircleId(String circleId) {
        this.circleId = circleId;
    }

    public void setContent(String content) {
        this.content = content;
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

    public void setId(int id2) {
        this.f46948id = id2;
    }

    public void setImgData(List<TopicImage> imgData) {
        this.imgData = imgData;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOpenUrl(String openUrl) {
        this.openUrl = openUrl;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.createTime);
        dest.writeString(this.creatorPuid);
        dest.writeString(this.name);
        dest.writeString(this.openUrl);
        dest.writeString(this.creatorId);
        dest.writeString(this.creatorName);
        dest.writeInt(this.f46948id);
        dest.writeTypedList(this.imgData);
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeString(this.circleId);
    }

    public PariseSpecialReply(Parcel in2) {
        this.createTime = in2.readLong();
        this.creatorPuid = in2.readString();
        this.name = in2.readString();
        this.openUrl = in2.readString();
        this.creatorId = in2.readString();
        this.creatorName = in2.readString();
        this.f46948id = in2.readInt();
        this.imgData = in2.createTypedArrayList(TopicImage.CREATOR);
        this.title = in2.readString();
        this.content = in2.readString();
        this.circleId = in2.readString();
    }
}
