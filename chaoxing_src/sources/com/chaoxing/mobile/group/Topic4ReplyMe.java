package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Topic4ReplyMe implements Parcelable {
    public static final Parcelable.Creator<Topic4ReplyMe> CREATOR = new C13620a();
    private String content;
    private List<TopicImage> content_imgs;
    private long create_time;
    private int creater_id;
    private List<TopicImage> img_data;
    private String logo;
    private String name;
    private long tId;
    private String tTitle;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Topic4ReplyMe$a */
    public class C13620a implements Parcelable.Creator<Topic4ReplyMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Topic4ReplyMe createFromParcel(Parcel in2) {
            return new Topic4ReplyMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Topic4ReplyMe[] newArray(int size) {
            return new Topic4ReplyMe[size];
        }
    }

    public Topic4ReplyMe() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Topic4ReplyMe(Parcel in2) {
        this.content = in2.readString();
        this.create_time = in2.readLong();
        this.creater_id = in2.readInt();
        this.img_data = in2.createTypedArrayList(TopicImage.CREATOR);
        this.logo = in2.readString();
        this.name = in2.readString();
        this.tId = in2.readLong();
        this.tTitle = in2.readString();
        in2.readList(this.content_imgs, TopicImage.class.getClassLoader());
    }

    public String getContent() {
        return this.content;
    }

    public List<TopicImage> getContent_imgs() {
        return this.content_imgs;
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

    public long gettId() {
        return this.tId;
    }

    public String gettTitle() {
        return this.tTitle;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContent_imgs(List<TopicImage> content_imgs) {
        this.content_imgs = content_imgs;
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

    public void settId(long tId) {
        this.tId = tId;
    }

    public void settTitle(String tTitle) {
        this.tTitle = tTitle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.content);
        dest.writeLong(this.create_time);
        dest.writeInt(this.creater_id);
        dest.writeTypedList(this.img_data);
        dest.writeString(this.logo);
        dest.writeString(this.name);
        dest.writeLong(this.tId);
        dest.writeString(this.tTitle);
        dest.writeList(this.content_imgs);
    }
}
