package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.notify.NoticeInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeDraft implements Parcelable {
    public static final Parcelable.Creator<NoticeDraft> CREATOR = new C19031a();
    private String attachment;
    private String content;
    private String content_imgs;
    private int deleted;

    /* renamed from: id */
    private int f69647id;
    private long insertTime;
    private int isRtf;
    private String issuingPuid;
    private String logo;
    private String noticeDraftParamVo;
    private int noticeId;
    private String noticeIdCode;
    private String puid;
    private ArrayList<NoticeInfo> reply;
    private String replyFloor;
    private String rtf_content;
    private long sendTime;
    private int source;
    private int sourceType;
    private int status;
    private String tag;
    private String title;
    private String tocc;

    /* renamed from: top, reason: collision with root package name */
    private int f152689top;
    private String toreceiver;
    private long updateTime;
    private String uuid;
    private int version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeDraft$a */
    public class C19031a implements Parcelable.Creator<NoticeDraft> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeDraft createFromParcel(Parcel source) {
            return new NoticeDraft(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeDraft[] newArray(int size) {
            return new NoticeDraft[size];
        }
    }

    public NoticeDraft() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeDraft(Parcel in2) {
        this.attachment = in2.readString();
        this.content = in2.readString();
        this.deleted = in2.readInt();
        this.f69647id = in2.readInt();
        this.insertTime = in2.readLong();
        this.isRtf = in2.readInt();
        this.puid = in2.readString();
        this.rtf_content = in2.readString();
        this.source = in2.readInt();
        this.sourceType = in2.readInt();
        this.status = in2.readInt();
        this.title = in2.readString();
        this.tocc = in2.readString();
        this.f152689top = in2.readInt();
        this.toreceiver = in2.readString();
        this.updateTime = in2.readLong();
        this.logo = in2.readString();
        this.uuid = in2.readString();
        this.version = in2.readInt();
        this.noticeDraftParamVo = in2.readString();
        this.replyFloor = in2.readString();
        this.reply = in2.createTypedArrayList(NoticeInfo.CREATOR);
        this.content_imgs = in2.readString();
        this.noticeId = in2.readInt();
        this.noticeIdCode = in2.readString();
        this.tag = in2.readString();
        this.issuingPuid = in2.readString();
    }

    public String getAttachment() {
        return this.attachment;
    }

    public String getContent() {
        return this.content;
    }

    public String getContent_imgs() {
        return this.content_imgs;
    }

    public int getDeleted() {
        return this.deleted;
    }

    public int getId() {
        return this.f69647id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getIsRtf() {
        return this.isRtf;
    }

    public String getIssuingPuid() {
        return this.issuingPuid;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getNoticeDraftParamVo() {
        return this.noticeDraftParamVo;
    }

    public int getNoticeId() {
        return this.noticeId;
    }

    public String getNoticeIdCode() {
        return this.noticeIdCode;
    }

    public String getPuid() {
        return this.puid;
    }

    public ArrayList<NoticeInfo> getReply() {
        return this.reply;
    }

    public String getReplyFloor() {
        return this.replyFloor;
    }

    public String getRtf_content() {
        return this.rtf_content;
    }

    public long getSendTime() {
        return this.sendTime;
    }

    public int getSource() {
        return this.source;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTag() {
        return this.tag;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTocc() {
        return this.tocc;
    }

    public int getTop() {
        return this.f152689top;
    }

    public String getToreceiver() {
        return this.toreceiver;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public int getVersion() {
        return this.version;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContent_imgs(String content_imgs) {
        this.content_imgs = content_imgs;
    }

    public void setDeleted(int deleted) {
        this.deleted = deleted;
    }

    public void setId(int id2) {
        this.f69647id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setIsRtf(int isRtf) {
        this.isRtf = isRtf;
    }

    public void setIssuingPuid(String issuingPuid) {
        this.issuingPuid = issuingPuid;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setNoticeDraftParamVo(String noticeDraftParamVo) {
        this.noticeDraftParamVo = noticeDraftParamVo;
    }

    public void setNoticeId(int noticeId) {
        this.noticeId = noticeId;
    }

    public void setNoticeIdCode(String noticeIdCode) {
        this.noticeIdCode = noticeIdCode;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setReply(ArrayList<NoticeInfo> reply) {
        this.reply = reply;
    }

    public void setReplyFloor(String replyFloor) {
        this.replyFloor = replyFloor;
    }

    public void setRtf_content(String rtf_content) {
        this.rtf_content = rtf_content;
    }

    public void setSendTime(long sendTime) {
        this.sendTime = sendTime;
    }

    public void setSource(int source) {
        this.source = source;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTocc(String tocc) {
        this.tocc = tocc;
    }

    public void setTop(int top2) {
        this.f152689top = top2;
    }

    public void setToreceiver(String toreceiver) {
        this.toreceiver = toreceiver;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.attachment);
        dest.writeString(this.content);
        dest.writeInt(this.deleted);
        dest.writeInt(this.f69647id);
        dest.writeLong(this.insertTime);
        dest.writeInt(this.isRtf);
        dest.writeString(this.puid);
        dest.writeString(this.rtf_content);
        dest.writeInt(this.source);
        dest.writeInt(this.sourceType);
        dest.writeInt(this.status);
        dest.writeString(this.title);
        dest.writeString(this.tocc);
        dest.writeInt(this.f152689top);
        dest.writeString(this.toreceiver);
        dest.writeLong(this.updateTime);
        dest.writeString(this.logo);
        dest.writeString(this.uuid);
        dest.writeInt(this.version);
        dest.writeString(this.noticeDraftParamVo);
        dest.writeString(this.replyFloor);
        dest.writeTypedList(this.reply);
        dest.writeString(this.content_imgs);
        dest.writeInt(this.noticeId);
        dest.writeString(this.noticeIdCode);
        dest.writeString(this.tag);
        dest.writeString(this.issuingPuid);
    }
}
