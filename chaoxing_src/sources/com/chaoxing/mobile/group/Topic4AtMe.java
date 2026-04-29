package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Topic4AtMe implements Parcelable {
    public static final Parcelable.Creator<Topic4AtMe> CREATOR = new C13618a();
    private int choice;
    private String content;
    private List<TopicImage> content_imgs;
    private long create_time;
    private String createrFacility;
    private int createrId;
    private String createrName;

    /* renamed from: id */
    private int f46753id;
    private String photo;
    private int praise_count;
    private String title;

    /* renamed from: top, reason: collision with root package name */
    private int f152675top;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Topic4AtMe$a */
    public class C13618a implements Parcelable.Creator<Topic4AtMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Topic4AtMe createFromParcel(Parcel in2) {
            return new Topic4AtMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Topic4AtMe[] newArray(int size) {
            return new Topic4AtMe[size];
        }
    }

    public Topic4AtMe() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Topic4AtMe(Parcel in2) {
        this.choice = in2.readInt();
        this.content = in2.readString();
        ArrayList arrayList = new ArrayList();
        this.content_imgs = arrayList;
        in2.readList(arrayList, TopicImage.class.getClassLoader());
        this.create_time = in2.readLong();
        this.createrFacility = in2.readString();
        this.createrId = in2.readInt();
        this.createrName = in2.readString();
        this.f46753id = in2.readInt();
        this.photo = in2.readString();
        this.praise_count = in2.readInt();
        this.title = in2.readString();
        this.f152675top = in2.readInt();
    }

    public int getChoice() {
        return this.choice;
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

    public String getCreaterFacility() {
        return this.createrFacility;
    }

    public int getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public int getId() {
        return this.f46753id;
    }

    public String getPhoto() {
        return this.photo;
    }

    public int getPraise_count() {
        return this.praise_count;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTop() {
        return this.f152675top;
    }

    public void setChoice(int choice) {
        this.choice = choice;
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

    public void setCreaterFacility(String createrFacility) {
        this.createrFacility = createrFacility;
    }

    public void setCreaterId(int createrId) {
        this.createrId = createrId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setId(int id2) {
        this.f46753id = id2;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setPraise_count(int praise_count) {
        this.praise_count = praise_count;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTop(int top2) {
        this.f152675top = top2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.choice);
        dest.writeString(this.content);
        dest.writeList(this.content_imgs);
        dest.writeLong(this.create_time);
        dest.writeString(this.createrFacility);
        dest.writeInt(this.createrId);
        dest.writeString(this.createrName);
        dest.writeInt(this.f46753id);
        dest.writeString(this.photo);
        dest.writeInt(this.praise_count);
        dest.writeString(this.title);
        dest.writeInt(this.f152675top);
    }
}
