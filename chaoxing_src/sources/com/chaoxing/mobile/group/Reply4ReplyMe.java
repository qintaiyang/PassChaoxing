package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Reply4ReplyMe implements Parcelable {
    public static final Parcelable.Creator<Reply4ReplyMe> CREATOR = new C13595a();
    private String content;
    private long create_time;
    private int creater_id;
    private String creater_name;

    /* renamed from: id */
    private int f46680id;
    private List<TopicImage> img_data;
    private String logo;
    private String name;
    private String photo;
    private List<Attachment> rAttachment;
    private String rContent;
    private int rId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Reply4ReplyMe$a */
    public class C13595a implements Parcelable.Creator<Reply4ReplyMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Reply4ReplyMe createFromParcel(Parcel in2) {
            return new Reply4ReplyMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Reply4ReplyMe[] newArray(int size) {
            return new Reply4ReplyMe[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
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

    public String getCreater_name() {
        return this.creater_name;
    }

    public int getId() {
        return this.f46680id;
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

    public String getPhoto() {
        return this.photo;
    }

    public List<Attachment> getrAttachment() {
        return this.rAttachment;
    }

    public String getrContent() {
        return this.rContent;
    }

    public int getrId() {
        return this.rId;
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

    public void setCreater_name(String creater_name) {
        this.creater_name = creater_name;
    }

    public void setId(int id2) {
        this.f46680id = id2;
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

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setrAttachment(List<Attachment> rAttachment) {
        this.rAttachment = rAttachment;
    }

    public void setrContent(String rContent) {
        this.rContent = rContent;
    }

    public void setrId(int rId) {
        this.rId = rId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.create_time);
        dest.writeInt(this.creater_id);
        dest.writeTypedList(this.img_data);
        dest.writeString(this.logo);
        dest.writeString(this.name);
        dest.writeString(this.rContent);
        dest.writeInt(this.rId);
        dest.writeString(this.content);
        dest.writeString(this.creater_name);
        dest.writeInt(this.f46680id);
        dest.writeString(this.photo);
        dest.writeTypedList(this.rAttachment);
    }

    public Reply4ReplyMe(Parcel in2) {
        this.create_time = in2.readLong();
        this.creater_id = in2.readInt();
        this.img_data = in2.createTypedArrayList(TopicImage.CREATOR);
        this.logo = in2.readString();
        this.name = in2.readString();
        this.rContent = in2.readString();
        this.rId = in2.readInt();
        this.content = in2.readString();
        this.creater_name = in2.readString();
        this.f46680id = in2.readInt();
        this.photo = in2.readString();
        this.rAttachment = in2.createTypedArrayList(Attachment.CREATOR);
    }
}
