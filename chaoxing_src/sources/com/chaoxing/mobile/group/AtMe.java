package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.widget.Circle4AtMe;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AtMe implements Parcelable {
    public static final Parcelable.Creator<AtMe> CREATOR = new C13491a();
    private int atType;
    private Circle4AtMe circle;
    private String content;
    private long create_time;
    private String createrFacility;
    private int creater_id;
    private String creater_name;

    /* renamed from: id */
    private int f46438id;
    private List<TopicImage> img_data;
    private int isRead;
    private int msgId;
    private Note4AtMe note;
    private String noteCid;
    private String noteId;
    private Notebook4AtMe notebook;
    private Notice4AtMe notice;
    private int noticeId;
    private String photo;
    private Reply4AtMe reply;
    private int replyCurNum;
    private Topic4AtMe topic;
    private long topic_id;
    private List<User4AtMe> users;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum READ_STATUS {
        UNREAD,
        READ
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.AtMe$a */
    public class C13491a implements Parcelable.Creator<AtMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtMe createFromParcel(Parcel in2) {
            return new AtMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AtMe[] newArray(int size) {
            return new AtMe[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAtType() {
        return this.atType;
    }

    public Circle4AtMe getCircle() {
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

    public int getId() {
        return this.f46438id;
    }

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public int getIsRead() {
        return this.isRead;
    }

    public int getMsgId() {
        return this.msgId;
    }

    public Note4AtMe getNote() {
        return this.note;
    }

    public String getNoteCid() {
        return this.noteCid;
    }

    public String getNoteId() {
        return this.noteId;
    }

    public Notebook4AtMe getNotebook() {
        return this.notebook;
    }

    public Notice4AtMe getNotice() {
        return this.notice;
    }

    public int getNoticeId() {
        return this.noticeId;
    }

    public String getPhoto() {
        return this.photo;
    }

    public Reply4AtMe getReply() {
        return this.reply;
    }

    public int getReplyCurNum() {
        return this.replyCurNum;
    }

    public Topic4AtMe getTopic() {
        return this.topic;
    }

    public long getTopic_id() {
        return this.topic_id;
    }

    public List<User4AtMe> getUsers() {
        return this.users;
    }

    public void setAtType(int atType) {
        this.atType = atType;
    }

    public void setCircle(Circle4AtMe circle) {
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

    public void setId(int id2) {
        this.f46438id = id2;
    }

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setIsRead(int isRead) {
        this.isRead = isRead;
    }

    public void setMsgId(int msgId) {
        this.msgId = msgId;
    }

    public void setNote(Note4AtMe note) {
        this.note = note;
    }

    public void setNoteCid(String noteCid) {
        this.noteCid = noteCid;
    }

    public void setNoteId(String noteId) {
        this.noteId = noteId;
    }

    public void setNotebook(Notebook4AtMe notebook) {
        this.notebook = notebook;
    }

    public void setNotice(Notice4AtMe notice) {
        this.notice = notice;
    }

    public void setNoticeId(int noticeId) {
        this.noticeId = noticeId;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setReply(Reply4AtMe reply) {
        this.reply = reply;
    }

    public void setReplyCurNum(int replyCurNum) {
        this.replyCurNum = replyCurNum;
    }

    public void setTopic(Topic4AtMe topic) {
        this.topic = topic;
    }

    public void setTopic_id(long topic_id) {
        this.topic_id = topic_id;
    }

    public void setUsers(List<User4AtMe> users) {
        this.users = users;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.atType);
        parcel.writeInt(this.msgId);
        parcel.writeInt(this.isRead);
        parcel.writeString(this.content);
        parcel.writeLong(this.create_time);
        parcel.writeString(this.createrFacility);
        parcel.writeInt(this.creater_id);
        parcel.writeString(this.creater_name);
        parcel.writeInt(this.f46438id);
        parcel.writeString(this.photo);
        parcel.writeParcelable(this.reply, i11);
        parcel.writeTypedList(this.img_data);
        parcel.writeTypedList(this.users);
        parcel.writeInt(this.replyCurNum);
        parcel.writeLong(this.topic_id);
        parcel.writeParcelable(this.circle, i11);
        parcel.writeParcelable(this.topic, i11);
        parcel.writeString(this.noteCid);
        parcel.writeString(this.noteId);
        parcel.writeParcelable(this.note, i11);
        parcel.writeParcelable(this.notebook, i11);
        parcel.writeInt(this.noticeId);
        parcel.writeParcelable(this.notice, i11);
    }

    public AtMe(Parcel in2) {
        this.atType = in2.readInt();
        this.msgId = in2.readInt();
        this.isRead = in2.readInt();
        this.content = in2.readString();
        this.create_time = in2.readLong();
        this.createrFacility = in2.readString();
        this.creater_id = in2.readInt();
        this.creater_name = in2.readString();
        this.f46438id = in2.readInt();
        this.photo = in2.readString();
        this.reply = (Reply4AtMe) in2.readParcelable(Reply4AtMe.class.getClassLoader());
        this.img_data = in2.createTypedArrayList(TopicImage.CREATOR);
        this.users = in2.createTypedArrayList(User4AtMe.CREATOR);
        this.replyCurNum = in2.readInt();
        this.topic_id = in2.readLong();
        this.circle = (Circle4AtMe) in2.readParcelable(Circle4AtMe.class.getClassLoader());
        this.topic = (Topic4AtMe) in2.readParcelable(Topic4AtMe.class.getClassLoader());
        this.noteCid = in2.readString();
        this.noteId = in2.readString();
        this.note = (Note4AtMe) in2.readParcelable(Note4AtMe.class.getClassLoader());
        this.notebook = (Notebook4AtMe) in2.readParcelable(Notebook4AtMe.class.getClassLoader());
        this.noticeId = in2.readInt();
        this.notice = (Notice4AtMe) in2.readParcelable(Notice4AtMe.class.getClassLoader());
    }
}
