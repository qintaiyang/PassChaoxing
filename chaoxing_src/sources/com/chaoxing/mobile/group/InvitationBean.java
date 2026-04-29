package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class InvitationBean implements Parcelable {
    public static final Parcelable.Creator<InvitationBean> CREATOR = new C13538a();
    private List<Attachment> attachment;
    private String content;
    private String content_imgs;
    private long create_time;
    private String createrName;
    private int createrPuid;
    private int creater_id;

    /* renamed from: id */
    private long f46535id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.InvitationBean$a */
    public class C13538a implements Parcelable.Creator<InvitationBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InvitationBean createFromParcel(Parcel source) {
            return new InvitationBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InvitationBean[] newArray(int size) {
            return new InvitationBean[size];
        }
    }

    public InvitationBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public InvitationBean(Parcel in2) {
        this.f46535id = in2.readInt();
        this.content = in2.readString();
        this.content_imgs = in2.readString();
        this.create_time = in2.readLong();
        this.createrName = in2.readString();
        this.createrPuid = in2.readInt();
        this.creater_id = in2.readInt();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }

    public String getContent() {
        return this.content;
    }

    public String getContent_imgs() {
        return this.content_imgs;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public int getCreaterPuid() {
        return this.createrPuid;
    }

    public int getCreater_id() {
        return this.creater_id;
    }

    public long getId() {
        return this.f46535id;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContent_imgs(String content_imgs) {
        this.content_imgs = content_imgs;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setCreaterPuid(int createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setCreater_id(int creater_id) {
        this.creater_id = creater_id;
    }

    public void setId(long id2) {
        this.f46535id = id2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f46535id);
        dest.writeString(this.content);
        dest.writeString(this.content_imgs);
        dest.writeLong(this.create_time);
        dest.writeString(this.createrName);
        dest.writeInt(this.createrPuid);
        dest.writeInt(this.creater_id);
        dest.writeTypedList(this.attachment);
    }

    public void readFromParcel(Parcel source) {
        this.f46535id = source.readInt();
        this.content = source.readString();
        this.content_imgs = source.readString();
        this.create_time = source.readLong();
        this.createrName = source.readString();
        this.createrPuid = source.readInt();
        this.creater_id = source.readInt();
        this.attachment = source.createTypedArrayList(Attachment.CREATOR);
    }
}
