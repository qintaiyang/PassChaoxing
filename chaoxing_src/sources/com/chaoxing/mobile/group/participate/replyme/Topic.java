package com.chaoxing.mobile.group.participate.replyme;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.TopicImage;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Topic implements Parcelable {
    public static final Parcelable.Creator<Topic> CREATOR = new C14241a();
    private List<Attachment> attachment;
    private String content;
    private long create_time;
    private int creater_id;
    private long creater_puid;
    private List<TopicImage> img_data;
    private String logo;
    private String name;
    private String shareUrl;
    private long tId;
    private String tTitle;
    private String tUuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.Topic$a */
    public class C14241a implements Parcelable.Creator<Topic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Topic createFromParcel(Parcel in2) {
            return new Topic(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Topic[] newArray(int size) {
            return new Topic[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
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

    public long getCreater_puid() {
        return this.creater_puid;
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

    public String getShareUrl() {
        return this.shareUrl;
    }

    public long gettId() {
        return this.tId;
    }

    public String gettTitle() {
        return this.tTitle;
    }

    public String gettUuid() {
        return this.tUuid;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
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

    public void setCreater_puid(long creater_puid) {
        this.creater_puid = creater_puid;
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

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void settId(long tId) {
        this.tId = tId;
    }

    public void settTitle(String tTitle) {
        this.tTitle = tTitle;
    }

    public void settUuid(String tUuid) {
        this.tUuid = tUuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.attachment);
        dest.writeString(this.content);
        dest.writeLong(this.create_time);
        dest.writeLong(this.creater_id);
        dest.writeLong(this.creater_puid);
        dest.writeTypedList(this.img_data);
        dest.writeString(this.logo);
        dest.writeString(this.name);
        dest.writeString(this.shareUrl);
        dest.writeLong(this.tId);
        dest.writeString(this.tTitle);
        dest.writeString(this.tUuid);
    }

    public Topic(Parcel in2) {
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.content = in2.readString();
        this.create_time = in2.readLong();
        this.creater_id = in2.readInt();
        this.creater_puid = in2.readLong();
        this.img_data = in2.createTypedArrayList(TopicImage.CREATOR);
        this.logo = in2.readString();
        this.name = in2.readString();
        this.shareUrl = in2.readString();
        this.tId = in2.readLong();
        this.tTitle = in2.readString();
        this.tUuid = in2.readString();
    }
}
