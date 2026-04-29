package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.note.NoteBook;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PariseItem implements Parcelable {
    public static final Parcelable.Creator<PariseItem> CREATOR = new C13705a();
    private Group circle;
    private long createTime;
    private String desc;

    /* renamed from: id */
    private String f46944id;
    private PariseNote note;
    private PariseNoteReply noteReply;
    private NoteBook notebook;
    private PariseNotice notice;
    private PariseNoticeReply noticeReply;
    private String praiserId;
    private String praiserName;
    private String praiserPic;
    private String praiserPic120;
    private String praiserPuid;
    private int resourceType;
    private PariseSpecial special;
    private PariseSpecialReply specialReply;
    private PariseTopic topic;
    private PariseTopicReply topicReply;
    private PariseWeb web;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.PariseItem$a */
    public class C13705a implements Parcelable.Creator<PariseItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PariseItem createFromParcel(Parcel in2) {
            return new PariseItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PariseItem[] newArray(int size) {
            return new PariseItem[size];
        }
    }

    public PariseItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setTopicReply(PariseTopicReply topicReply) {
        this.topicReply = topicReply;
    }

    public PariseItem(Parcel in2) {
        this.f46944id = in2.readString();
        this.createTime = in2.readLong();
        this.praiserId = in2.readString();
        this.praiserPuid = in2.readString();
        this.praiserName = in2.readString();
        this.praiserPic = in2.readString();
        this.resourceType = in2.readInt();
        this.circle = (Group) in2.readParcelable(Group.class.getClassLoader());
        this.topic = (PariseTopic) in2.readParcelable(PariseTopic.class.getClassLoader());
        this.web = (PariseWeb) in2.readParcelable(PariseWeb.class.getClassLoader());
        this.topicReply = (PariseTopicReply) in2.readParcelable(PariseTopicReply.class.getClassLoader());
        this.note = (PariseNote) in2.readParcelable(PariseNote.class.getClassLoader());
        this.notebook = (NoteBook) in2.readParcelable(NoteBook.class.getClassLoader());
        this.noteReply = (PariseNoteReply) in2.readParcelable(PariseNoteReply.class.getClassLoader());
        this.notice = (PariseNotice) in2.readParcelable(PariseNotice.class.getClassLoader());
        this.noticeReply = (PariseNoticeReply) in2.readParcelable(PariseNoticeReply.class.getClassLoader());
        this.special = (PariseSpecial) in2.readParcelable(PariseSpecial.class.getClassLoader());
        this.specialReply = (PariseSpecialReply) in2.readParcelable(PariseSpecialReply.class.getClassLoader());
        this.desc = in2.readString();
    }

    public Group getCircle() {
        return this.circle;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getId() {
        return this.f46944id;
    }

    public PariseNote getNote() {
        return this.note;
    }

    public PariseNoteReply getNoteReply() {
        return this.noteReply;
    }

    public NoteBook getNotebook() {
        return this.notebook;
    }

    public PariseNotice getNotice() {
        return this.notice;
    }

    public PariseNoticeReply getNoticeReply() {
        return this.noticeReply;
    }

    public String getPraiserId() {
        return this.praiserId;
    }

    public String getPraiserName() {
        return this.praiserName;
    }

    public String getPraiserPic120() {
        if (C26117w.m106867s(this.praiserPic120)) {
            this.praiserPic120 = C26119y.m106926i(this.praiserPic);
        }
        return this.praiserPic120;
    }

    public String getPraiserPicRaw() {
        return this.praiserPic;
    }

    public String getPraiserPuid() {
        return this.praiserPuid;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public PariseSpecial getSpecial() {
        return this.special;
    }

    public PariseSpecialReply getSpecialReply() {
        return this.specialReply;
    }

    public PariseTopic getTopic() {
        return this.topic;
    }

    public PariseTopicReply getTopicReply() {
        return this.topicReply;
    }

    public PariseWeb getWeb() {
        return this.web;
    }

    public void setCircle(Group circle) {
        this.circle = circle;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setId(String id2) {
        this.f46944id = id2;
    }

    public void setNote(PariseNote note) {
        this.note = note;
    }

    public void setNoteReply(PariseNoteReply noteReply) {
        this.noteReply = noteReply;
    }

    public void setNotebook(NoteBook notebook) {
        this.notebook = notebook;
    }

    public void setNotice(PariseNotice notice) {
        this.notice = notice;
    }

    public void setNoticeReply(PariseNoticeReply noticeReply) {
        this.noticeReply = noticeReply;
    }

    public void setPraiserId(String praiserId) {
        this.praiserId = praiserId;
    }

    public void setPraiserName(String praiserName) {
        this.praiserName = praiserName;
    }

    public void setPraiserPic(String praiserPic) {
        this.praiserPic = praiserPic;
        this.praiserPic120 = null;
    }

    public void setPraiserPuid(String praiserPuid) {
        this.praiserPuid = praiserPuid;
    }

    public void setResourceType(int resourceType) {
        this.resourceType = resourceType;
    }

    public void setSpecial(PariseSpecial special) {
        this.special = special;
    }

    public void setSpecialReply(PariseSpecialReply specialReply) {
        this.specialReply = specialReply;
    }

    public void setTopic(PariseTopic topic) {
        this.topic = topic;
    }

    public void setTopicReply(TopicReply PariseTopicReply) {
        this.topicReply = this.topicReply;
    }

    public void setWeb(PariseWeb web) {
        this.web = web;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f46944id);
        dest.writeLong(this.createTime);
        dest.writeString(this.praiserId);
        dest.writeString(this.praiserPuid);
        dest.writeString(this.praiserName);
        dest.writeString(this.praiserPic);
        dest.writeInt(this.resourceType);
        dest.writeParcelable(this.circle, flags);
        dest.writeParcelable(this.topic, flags);
        dest.writeParcelable(this.web, flags);
        dest.writeParcelable(this.topicReply, flags);
        dest.writeParcelable(this.note, flags);
        dest.writeParcelable(this.notebook, flags);
        dest.writeParcelable(this.noteReply, flags);
        dest.writeParcelable(this.notice, flags);
        dest.writeParcelable(this.noticeReply, flags);
        dest.writeParcelable(this.special, flags);
        dest.writeParcelable(this.specialReply, flags);
        dest.writeString(this.desc);
    }

    public String getPraiserPic() {
        return getPraiserPic120();
    }
}
