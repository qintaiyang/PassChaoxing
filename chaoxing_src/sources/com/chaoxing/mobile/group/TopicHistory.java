package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.mobile.attachment.Attachment;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicHistory implements Parcelable {
    public static final Parcelable.Creator<TopicHistory> CREATOR = new C13632b();
    private String Label_list;
    private String attachments;
    private String chapterId;
    private String content;
    private String content_imgs;
    private long createTime;
    private String describes;
    private String folder_uuid;
    private String groupBBSId;
    private String groupId;
    private int isEdit;
    private int isNormalSave;
    private int isRtf;
    private String mFordId;
    private String noteContent;
    private String rtfContent;
    private String selectImg;
    private String tags;
    private Attachment tempAttachment;
    private String tempAttachment_str;
    private String title;
    private int topicState;
    private int topicSync;
    private String uid;
    private long updateTime;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicHistory$a */
    public class C13631a extends C2815a<Attachment> {
        public C13631a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicHistory$b */
    public class C13632b implements Parcelable.Creator<TopicHistory> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicHistory createFromParcel(Parcel source) {
            return new TopicHistory(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicHistory[] newArray(int size) {
            return new TopicHistory[size];
        }
    }

    public TopicHistory() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setTempAttachment(Attachment tempAttachment) {
        this.tempAttachment_str = null;
        this.tempAttachment = tempAttachment;
    }

    public void setTempAttachment_str(String tempAttachment_str) {
        this.tempAttachment = null;
        this.tempAttachment_str = tempAttachment_str;
    }

    public TopicHistory(Parcel in2) {
        this.uid = in2.readString();
        this.content = in2.readString();
        this.title = in2.readString();
        this.groupId = in2.readString();
        this.groupBBSId = in2.readString();
        this.selectImg = in2.readString();
        this.attachments = in2.readString();
        this.tempAttachment = (Attachment) in2.readParcelable(Attachment.class.getClassLoader());
        this.tempAttachment_str = in2.readString();
        this.uuid = in2.readString();
        this.isNormalSave = in2.readInt();
        this.rtfContent = in2.readString();
        this.isRtf = in2.readInt();
        this.mFordId = in2.readString();
        this.tags = in2.readString();
        this.chapterId = in2.readString();
        this.describes = in2.readString();
        this.createTime = in2.readLong();
        this.updateTime = in2.readLong();
        this.noteContent = in2.readString();
        this.isEdit = in2.readInt();
        this.folder_uuid = in2.readString();
        this.Label_list = in2.readString();
        this.topicSync = in2.readInt();
        this.topicState = in2.readInt();
        this.content_imgs = in2.readString();
    }

    public String getAttachments() {
        return this.attachments;
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getContent() {
        return this.content;
    }

    public String getContent_imgs() {
        return this.content_imgs;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDescribes() {
        return this.describes;
    }

    public String getFolder_uuid() {
        return this.folder_uuid;
    }

    public String getFordId() {
        return this.mFordId;
    }

    public String getGroupBBSId() {
        return this.groupBBSId;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public int getIsEdit() {
        return this.isEdit;
    }

    public int getIsNormalSave() {
        return this.isNormalSave;
    }

    public int getIsRtf() {
        return this.isRtf;
    }

    public String getLabel_list() {
        return this.Label_list;
    }

    public String getNoteContent() {
        return this.noteContent;
    }

    public String getRtfContent() {
        return this.rtfContent;
    }

    public String getSelectImg() {
        return this.selectImg;
    }

    public String getTags() {
        return this.tags;
    }

    public Attachment getTempAttachment() {
        if (this.tempAttachment == null && !TextUtils.isEmpty(this.tempAttachment_str)) {
            this.tempAttachment = (Attachment) C41243d.m166798a().m107936s(this.tempAttachment_str, new C13631a().m2969g());
        }
        return this.tempAttachment;
    }

    public String getTempAttachment_str() {
        if (this.tempAttachment != null) {
            this.tempAttachment_str = C41243d.m166798a().m107913D(this.tempAttachment);
        }
        return this.tempAttachment_str;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTopicState() {
        return this.topicState;
    }

    public int getTopicSync() {
        return this.topicSync;
    }

    public String getUid() {
        return this.uid;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getmFordId() {
        return this.mFordId;
    }

    public void setAttachments(String attachments) {
        this.attachments = attachments;
    }

    public void setChapterId(String chapterId) {
        this.chapterId = chapterId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContent_imgs(String content_imgs) {
        this.content_imgs = content_imgs;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setDescribes(String describes) {
        this.describes = describes;
    }

    public void setFolder_uuid(String pFolder_uuid) {
        this.folder_uuid = pFolder_uuid;
    }

    public void setFordId(String pFordId) {
        this.mFordId = pFordId;
    }

    public void setGroupBBSId(String groupBBSId) {
        this.groupBBSId = groupBBSId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setIsEdit(int isEdit) {
        this.isEdit = isEdit;
    }

    public void setIsNormalSave(int isNormalSave) {
        this.isNormalSave = isNormalSave;
    }

    public void setIsRtf(int isRtf) {
        this.isRtf = isRtf;
    }

    public void setLabel_list(String pLabel_list) {
        this.Label_list = pLabel_list;
    }

    public void setNoteContent(String noteContent) {
        this.noteContent = noteContent;
    }

    public void setRtfContent(String rtfContent) {
        this.rtfContent = rtfContent;
    }

    public void setSelectImg(String selectImg) {
        this.selectImg = selectImg;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTopicState(int topicState) {
        this.topicState = topicState;
    }

    public void setTopicSync(int topicSync) {
        this.topicSync = topicSync;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setmFordId(String mFordId) {
        this.mFordId = mFordId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeString(this.content);
        dest.writeString(this.title);
        dest.writeString(this.groupId);
        dest.writeString(this.groupBBSId);
        dest.writeString(this.selectImg);
        dest.writeString(this.attachments);
        dest.writeParcelable(this.tempAttachment, flags);
        dest.writeString(this.tempAttachment_str);
        dest.writeString(this.uuid);
        dest.writeInt(this.isNormalSave);
        dest.writeString(this.rtfContent);
        dest.writeInt(this.isRtf);
        dest.writeString(this.mFordId);
        dest.writeString(this.tags);
        dest.writeString(this.chapterId);
        dest.writeString(this.describes);
        dest.writeLong(this.createTime);
        dest.writeLong(this.updateTime);
        dest.writeString(this.noteContent);
        dest.writeInt(this.isEdit);
        dest.writeString(this.folder_uuid);
        dest.writeString(this.Label_list);
        dest.writeInt(this.topicSync);
        dest.writeInt(this.topicState);
        dest.writeString(this.content_imgs);
    }

    public void readFromParcel(Parcel source) {
        this.uid = source.readString();
        this.content = source.readString();
        this.title = source.readString();
        this.groupId = source.readString();
        this.groupBBSId = source.readString();
        this.selectImg = source.readString();
        this.attachments = source.readString();
        this.tempAttachment = (Attachment) source.readParcelable(Attachment.class.getClassLoader());
        this.tempAttachment_str = source.readString();
        this.uuid = source.readString();
        this.isNormalSave = source.readInt();
        this.rtfContent = source.readString();
        this.isRtf = source.readInt();
        this.mFordId = source.readString();
        this.tags = source.readString();
        this.chapterId = source.readString();
        this.describes = source.readString();
        this.createTime = source.readLong();
        this.updateTime = source.readLong();
        this.noteContent = source.readString();
        this.isEdit = source.readInt();
        this.folder_uuid = source.readString();
        this.Label_list = source.readString();
        this.topicSync = source.readInt();
        this.topicState = source.readInt();
        this.content_imgs = source.readString();
    }
}
