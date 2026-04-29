package com.chaoxing.mobile.group.participate.ireply;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.participate.User;
import com.chaoxing.reminder.bean.Attachment;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Topic implements Parcelable {
    public static final Parcelable.Creator<Topic> CREATOR = new C14228a();
    private List<Attachment> attachment;
    private String content;
    private long create_time;
    private List<TopicImage> img_data;
    private String shareUrl;
    private String title;
    private int topicId;
    private String topicUuid;
    private User user;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.Topic$a */
    public class C14228a implements Parcelable.Creator<Topic> {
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

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTopicId() {
        return this.topicId;
    }

    public String getTopicUuid() {
        return this.topicUuid;
    }

    public User getUser() {
        return this.user;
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

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTopicId(int topicId) {
        this.topicId = topicId;
    }

    public void setTopicUuid(String topicUuid) {
        this.topicUuid = topicUuid;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.attachment);
        dest.writeString(this.content);
        dest.writeLong(this.create_time);
        dest.writeTypedList(this.img_data);
        dest.writeString(this.shareUrl);
        dest.writeString(this.title);
        dest.writeInt(this.topicId);
        dest.writeString(this.topicUuid);
    }

    public Topic(Parcel in2) {
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.content = in2.readString();
        this.create_time = in2.readLong();
        this.img_data = in2.createTypedArrayList(TopicImage.CREATOR);
        this.shareUrl = in2.readString();
        this.title = in2.readString();
        this.topicId = in2.readInt();
        this.topicUuid = in2.readString();
    }
}
