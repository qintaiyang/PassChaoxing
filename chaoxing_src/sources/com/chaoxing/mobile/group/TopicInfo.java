package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicInfo implements Parcelable {
    public static final Parcelable.Creator<TopicInfo> CREATOR = new C13634a();
    private String content;
    private long create_time;
    private int creater_id;
    private List<TopicImage> img_data;
    private String logo;
    private String name;
    private int tId;
    private String tTitle;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicInfo$a */
    public class C13634a implements Parcelable.Creator<TopicInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicInfo createFromParcel(Parcel parcel) {
            return new TopicInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicInfo[] newArray(int i11) {
            return new TopicInfo[i11];
        }
    }

    public TopicInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicInfo(Parcel source) {
        this.tId = source.readInt();
        this.tTitle = source.readString();
        this.content = source.readString();
        this.create_time = source.readLong();
        this.creater_id = source.readInt();
        this.logo = source.readString();
        this.name = source.readString();
        source.readList(this.img_data, TopicImage.class.getClassLoader());
    }

    public String getContent() {
        return this.content;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public int getCreater_id() {
        return this.creater_id;
    }

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public int gettId() {
        return this.tId;
    }

    public String gettTitle() {
        return this.tTitle;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreater_id(int creater_id) {
        this.creater_id = creater_id;
    }

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void settId(int tId) {
        this.tId = tId;
    }

    public void settTitle(String tTitle) {
        this.tTitle = tTitle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i11) {
        dest.writeInt(this.tId);
        dest.writeString(this.tTitle);
        dest.writeString(this.content);
        dest.writeLong(this.create_time);
        dest.writeInt(this.creater_id);
        dest.writeString(this.logo);
        dest.writeString(this.name);
        dest.writeList(this.img_data);
    }
}
