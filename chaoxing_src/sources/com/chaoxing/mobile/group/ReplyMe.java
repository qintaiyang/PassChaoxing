package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReplyMe implements Parcelable {
    public static final Parcelable.Creator<ReplyMe> CREATOR = new C13597a();
    private int bizType;
    private Circle4ReplyMe circle;
    private String content;
    private long create_time;
    private String createrFacility;
    private int creater_id;
    private String creater_name;

    /* renamed from: id */
    private long f46681id;
    private List<TopicImage> img_data;
    private long insert_time;
    private int isAnonymous;
    private int isRead;
    private String logo;
    private String msgId;
    private Note4ReplyMe note;
    private String noteCid;
    private String noteId;
    private String notePartContent;
    private Notebook4ReplyMe notebook;
    private Notice4ReplyMe notice;
    private int noticeId;
    private String noticeIdCode;
    private String photo;
    private String productName;
    private Reply4ReplyMe reply;
    private List<Attachment> replyAttachment;
    private String replyCon;
    private int replyCurNum;
    private long replyId;
    private String replyName;
    private int replyPuid;
    private int replyType;
    private int replyUid;
    private SubjectReplyMe special;
    private Topic4ReplyMe topic;
    private int type;
    private List<User4AtMe> users;
    private WebComment webComment;
    private String webUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum READ_STATUS {
        UNREAD,
        READ
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ReplyMe$a */
    public class C13597a implements Parcelable.Creator<ReplyMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReplyMe createFromParcel(Parcel source) {
            return new ReplyMe(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReplyMe[] newArray(int size) {
            return new ReplyMe[size];
        }
    }

    public ReplyMe() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setId(int id2) {
        this.f46681id = id2;
    }

    public ReplyMe(Parcel in2) {
        this.replyType = in2.readInt();
        this.msgId = in2.readString();
        this.isRead = in2.readInt();
        this.replyCon = in2.readString();
        this.content = in2.readString();
        this.reply = (Reply4ReplyMe) in2.readParcelable(Reply4ReplyMe.class.getClassLoader());
        this.create_time = in2.readLong();
        this.createrFacility = in2.readString();
        this.creater_id = in2.readInt();
        this.creater_name = in2.readString();
        this.f46681id = in2.readInt();
        this.img_data = in2.createTypedArrayList(TopicImage.CREATOR);
        this.logo = in2.readString();
        this.replyCurNum = in2.readInt();
        this.replyId = in2.readLong();
        this.replyName = in2.readString();
        this.replyUid = in2.readInt();
        this.replyPuid = in2.readInt();
        this.circle = (Circle4ReplyMe) in2.readParcelable(Circle4ReplyMe.class.getClassLoader());
        this.topic = (Topic4ReplyMe) in2.readParcelable(Topic4ReplyMe.class.getClassLoader());
        this.noteCid = in2.readString();
        this.noteId = in2.readString();
        this.note = (Note4ReplyMe) in2.readParcelable(Note4ReplyMe.class.getClassLoader());
        this.notebook = (Notebook4ReplyMe) in2.readParcelable(Notebook4ReplyMe.class.getClassLoader());
        this.noticeId = in2.readInt();
        this.notice = (Notice4ReplyMe) in2.readParcelable(Notice4ReplyMe.class.getClassLoader());
        this.photo = in2.readString();
        this.users = in2.createTypedArrayList(User4AtMe.CREATOR);
        this.replyAttachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.type = in2.readInt();
        this.bizType = in2.readInt();
        this.webUrl = in2.readString();
        this.special = (SubjectReplyMe) in2.readParcelable(SubjectReplyMe.class.getClassLoader());
        this.insert_time = in2.readLong();
        this.webComment = (WebComment) in2.readParcelable(WebComment.class.getClassLoader());
        this.isAnonymous = in2.readInt();
        this.productName = in2.readString();
        this.noticeIdCode = in2.readString();
    }

    public int getBizType() {
        return this.bizType;
    }

    public Circle4ReplyMe getCircle() {
        return this.circle;
    }

    public String getContent() {
        return this.content;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getCreaterFacility() {
        return this.createrFacility;
    }

    public int getCreater_id() {
        return this.creater_id;
    }

    public String getCreater_name() {
        return this.creater_name;
    }

    public long getId() {
        return this.f46681id;
    }

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public long getInsert_time() {
        return this.insert_time;
    }

    public int getIsAnonymous() {
        return this.isAnonymous;
    }

    public int getIsRead() {
        return this.isRead;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public Note4ReplyMe getNote() {
        return this.note;
    }

    public String getNoteCid() {
        return this.noteCid;
    }

    public String getNoteId() {
        return this.noteId;
    }

    public String getNotePartContent() {
        return this.notePartContent;
    }

    public Notebook4ReplyMe getNotebook() {
        return this.notebook;
    }

    public Notice4ReplyMe getNotice() {
        return this.notice;
    }

    public int getNoticeId() {
        return this.noticeId;
    }

    public String getNoticeIdCode() {
        return this.noticeIdCode;
    }

    public String getPhoto() {
        return this.photo;
    }

    public String getProductName() {
        return this.productName;
    }

    public Reply4ReplyMe getReply() {
        return this.reply;
    }

    public List<Attachment> getReplyAttachment() {
        return this.replyAttachment;
    }

    public String getReplyCon() {
        return this.replyCon;
    }

    public int getReplyCurNum() {
        return this.replyCurNum;
    }

    public long getReplyId() {
        return this.replyId;
    }

    public String getReplyName() {
        return this.replyName;
    }

    public int getReplyPuid() {
        return this.replyPuid;
    }

    public int getReplyType() {
        return this.replyType;
    }

    public int getReplyUid() {
        return this.replyUid;
    }

    public SubjectReplyMe getSpecial() {
        return this.special;
    }

    public Topic4ReplyMe getTopic() {
        return this.topic;
    }

    public int getType() {
        return this.type;
    }

    public List<User4AtMe> getUsers() {
        return this.users;
    }

    public WebComment getWebComment() {
        return this.webComment;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public void setBizType(int bizType) {
        this.bizType = bizType;
    }

    public void setCircle(Circle4ReplyMe circle) {
        this.circle = circle;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreaterFacility(String createrFacility) {
        this.createrFacility = createrFacility;
    }

    public void setCreater_id(int creater_id) {
        this.creater_id = creater_id;
    }

    public void setCreater_name(String creater_name) {
        this.creater_name = creater_name;
    }

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setInsert_time(long pInsert_time) {
        this.insert_time = pInsert_time;
    }

    public void setIsAnonymous(int isAnonymous) {
        this.isAnonymous = isAnonymous;
    }

    public void setIsRead(int isRead) {
        this.isRead = isRead;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    public void setNote(Note4ReplyMe note) {
        this.note = note;
    }

    public void setNoteCid(String noteCid) {
        this.noteCid = noteCid;
    }

    public void setNoteId(String noteId) {
        this.noteId = noteId;
    }

    public void setNotePartContent(String notePartContent) {
        this.notePartContent = notePartContent;
    }

    public void setNotebook(Notebook4ReplyMe notebook) {
        this.notebook = notebook;
    }

    public void setNotice(Notice4ReplyMe notice) {
        this.notice = notice;
    }

    public void setNoticeId(int noticeId) {
        this.noticeId = noticeId;
    }

    public void setNoticeIdCode(String noticeIdCode) {
        this.noticeIdCode = noticeIdCode;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setReply(Reply4ReplyMe reply) {
        this.reply = reply;
    }

    public void setReplyAttachment(List<Attachment> replyAttachment) {
        this.replyAttachment = replyAttachment;
    }

    public void setReplyCon(String replyCon) {
        this.replyCon = replyCon;
    }

    public void setReplyCurNum(int replyCurNum) {
        this.replyCurNum = replyCurNum;
    }

    public void setReplyId(long replyId) {
        this.replyId = replyId;
    }

    public void setReplyName(String replyName) {
        this.replyName = replyName;
    }

    public void setReplyPuid(int pReplyPuid) {
        this.replyPuid = pReplyPuid;
    }

    public void setReplyType(int replyType) {
        this.replyType = replyType;
    }

    public void setReplyUid(int replyUid) {
        this.replyUid = replyUid;
    }

    public void setSpecial(SubjectReplyMe special) {
        this.special = special;
    }

    public void setTopic(Topic4ReplyMe topic) {
        this.topic = topic;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUsers(List<User4AtMe> users) {
        this.users = users;
    }

    public void setWebComment(WebComment pWebComment) {
        this.webComment = pWebComment;
    }

    public void setWebUrl(String webUrl) {
        this.webUrl = webUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.replyType);
        dest.writeString(this.msgId);
        dest.writeInt(this.isRead);
        dest.writeString(this.replyCon);
        dest.writeString(this.content);
        dest.writeParcelable(this.reply, flags);
        dest.writeLong(this.create_time);
        dest.writeString(this.createrFacility);
        dest.writeInt(this.creater_id);
        dest.writeString(this.creater_name);
        dest.writeLong(this.f46681id);
        dest.writeTypedList(this.img_data);
        dest.writeString(this.logo);
        dest.writeInt(this.replyCurNum);
        dest.writeLong(this.replyId);
        dest.writeString(this.replyName);
        dest.writeInt(this.replyUid);
        dest.writeInt(this.replyPuid);
        dest.writeParcelable(this.circle, flags);
        dest.writeParcelable(this.topic, flags);
        dest.writeString(this.noteCid);
        dest.writeString(this.noteId);
        dest.writeParcelable(this.note, flags);
        dest.writeParcelable(this.notebook, flags);
        dest.writeInt(this.noticeId);
        dest.writeParcelable(this.notice, flags);
        dest.writeString(this.photo);
        dest.writeTypedList(this.users);
        dest.writeTypedList(this.replyAttachment);
        dest.writeInt(this.type);
        dest.writeInt(this.bizType);
        dest.writeString(this.webUrl);
        dest.writeParcelable(this.special, flags);
        dest.writeLong(this.insert_time);
        dest.writeParcelable(this.webComment, flags);
        dest.writeInt(this.isAnonymous);
        dest.writeString(this.productName);
        dest.writeString(this.noticeIdCode);
    }

    public void readFromParcel(Parcel source) {
        this.replyType = source.readInt();
        this.msgId = source.readString();
        this.isRead = source.readInt();
        this.replyCon = source.readString();
        this.content = source.readString();
        this.reply = (Reply4ReplyMe) source.readParcelable(Reply4ReplyMe.class.getClassLoader());
        this.create_time = source.readLong();
        this.createrFacility = source.readString();
        this.creater_id = source.readInt();
        this.creater_name = source.readString();
        this.f46681id = source.readInt();
        this.img_data = source.createTypedArrayList(TopicImage.CREATOR);
        this.logo = source.readString();
        this.replyCurNum = source.readInt();
        this.replyId = source.readLong();
        this.replyName = source.readString();
        this.replyUid = source.readInt();
        this.replyPuid = source.readInt();
        this.circle = (Circle4ReplyMe) source.readParcelable(Circle4ReplyMe.class.getClassLoader());
        this.topic = (Topic4ReplyMe) source.readParcelable(Topic4ReplyMe.class.getClassLoader());
        this.noteCid = source.readString();
        this.noteId = source.readString();
        this.note = (Note4ReplyMe) source.readParcelable(Note4ReplyMe.class.getClassLoader());
        this.notebook = (Notebook4ReplyMe) source.readParcelable(Notebook4ReplyMe.class.getClassLoader());
        this.noticeId = source.readInt();
        this.notice = (Notice4ReplyMe) source.readParcelable(Notice4ReplyMe.class.getClassLoader());
        this.photo = source.readString();
        this.users = source.createTypedArrayList(User4AtMe.CREATOR);
        this.replyAttachment = source.createTypedArrayList(Attachment.CREATOR);
        this.type = source.readInt();
        this.bizType = source.readInt();
        this.webUrl = source.readString();
        this.special = (SubjectReplyMe) source.readParcelable(SubjectReplyMe.class.getClassLoader());
        this.insert_time = source.readLong();
        this.webComment = (WebComment) source.readParcelable(WebComment.class.getClassLoader());
        this.isAnonymous = source.readInt();
        this.productName = source.readString();
        this.noticeIdCode = source.readString();
    }
}
