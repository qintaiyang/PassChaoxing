package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CooperateNoteReply implements Parcelable {
    public static final Parcelable.Creator<CooperateNoteReply> CREATOR = new C13498a();
    private List<AtToInfo> atTo;
    private List<Attachment> attachment;
    private transient int attentionStatus;
    private String content;
    private long create_time;
    private int createrPuid;
    private String creater_name;
    private String floor;
    private String ftime;

    /* renamed from: id */
    private long f46439id;
    private List<TopicImage> img_data;
    private int isPraise;
    private int isdelete;
    private long parent_id;
    private String photo;
    private int praiseCount;
    private CooperateNoteReply replyTo;
    private String replyToName;
    private int replyToPuid;
    private int replyToUid;
    private String s_praisecount;
    private int score;
    private List<CooperateNoteReply> second_data;
    private int showPraise;
    private String sid1;
    private String sid2;

    /* renamed from: top, reason: collision with root package name */
    private int f152670top;
    private long update_time;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.CooperateNoteReply$a */
    public class C13498a implements Parcelable.Creator<CooperateNoteReply> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CooperateNoteReply createFromParcel(Parcel in2) {
            return new CooperateNoteReply(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CooperateNoteReply[] newArray(int size) {
            return new CooperateNoteReply[size];
        }
    }

    public CooperateNoteReply() {
        this.s_praisecount = "0";
        this.showPraise = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void addS_praisecount(int count) {
        try {
            this.s_praisecount = ((!TextUtils.isEmpty(this.s_praisecount) ? Integer.parseInt(this.s_praisecount) : 0) + count) + "";
        } catch (Exception unused) {
        }
    }

    public TopicReply converReply() {
        TopicReply topicReply = new TopicReply();
        topicReply.setContent(this.content);
        topicReply.setCreaterPuid(this.createrPuid);
        topicReply.setCreater_name(this.creater_name);
        topicReply.setFloor(this.floor);
        topicReply.setId(this.f46439id);
        topicReply.setImg_data(this.img_data);
        topicReply.setUuid(this.uuid);
        topicReply.setCreate_time(this.create_time);
        topicReply.setIsdelete(this.isdelete);
        topicReply.setParent_id(this.parent_id);
        topicReply.setIsPraise(this.isPraise);
        topicReply.setPraiseCount(this.praiseCount);
        topicReply.setPhoto(this.photo);
        topicReply.setAttachment(this.attachment);
        topicReply.setReplyToName(this.replyToName);
        topicReply.setReplyToPuid(this.replyToPuid);
        topicReply.setReplyToUid(this.replyToUid);
        topicReply.setAtTo(this.atTo);
        CooperateNoteReply cooperateNoteReply = this.replyTo;
        topicReply.setReplyTo(cooperateNoteReply == null ? null : cooperateNoteReply.converReply());
        ArrayList arrayList = new ArrayList();
        List<CooperateNoteReply> list = this.second_data;
        if (list != null && list != null) {
            Iterator<CooperateNoteReply> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().converReply());
            }
        }
        topicReply.setSecond_data(arrayList);
        topicReply.setS_praisecount(this.s_praisecount);
        topicReply.setShowPraise(this.showPraise);
        return topicReply;
    }

    public void delS_praisecount(int count) {
        if (TextUtils.isEmpty(this.s_praisecount)) {
            this.s_praisecount = "0";
            return;
        }
        try {
            int i11 = Integer.parseInt(this.s_praisecount) - count;
            if (i11 <= 0) {
                this.s_praisecount = "0";
                return;
            }
            this.s_praisecount = i11 + "";
        } catch (Exception unused) {
        }
    }

    public List<AtToInfo> getAtTo() {
        return this.atTo;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }

    public int getAttentionStatus() {
        return this.attentionStatus;
    }

    public String getContent() {
        return this.content;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public int getCreaterPuid() {
        return this.createrPuid;
    }

    public String getCreater_name() {
        return this.creater_name;
    }

    public String getFloor() {
        return this.floor;
    }

    public String getFtime() {
        return this.ftime;
    }

    public long getId() {
        return this.f46439id;
    }

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public int getIsdelete() {
        return this.isdelete;
    }

    public long getParent_id() {
        return this.parent_id;
    }

    public String getPhoto() {
        return this.photo;
    }

    public int getPraiseCount() {
        return this.praiseCount;
    }

    public CooperateNoteReply getReplyTo() {
        return this.replyTo;
    }

    public String getReplyToName() {
        return this.replyToName;
    }

    public int getReplyToPuid() {
        return this.replyToPuid;
    }

    public int getReplyToUid() {
        return this.replyToUid;
    }

    public String getS_praisecount() {
        return this.s_praisecount;
    }

    public int getScore() {
        return this.score;
    }

    public List<CooperateNoteReply> getSecond_data() {
        return this.second_data;
    }

    public int getShowPraise() {
        return this.showPraise;
    }

    public String getShowSpraisecount() {
        return (this.showPraise != 1 || TextUtils.isEmpty(this.s_praisecount) || "0".equals(this.s_praisecount)) ? this.isPraise == 0 ? "" : "1" : this.s_praisecount;
    }

    public String getSid1() {
        return this.sid1;
    }

    public String getSid2() {
        return this.sid2;
    }

    public int getTop() {
        return this.f152670top;
    }

    public long getUpdate_time() {
        return this.update_time;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setAtTo(List<AtToInfo> atTo) {
        this.atTo = atTo;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setAttentionStatus(int attentionStatus) {
        this.attentionStatus = attentionStatus;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreaterPuid(int createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setCreater_name(String creater_name) {
        this.creater_name = creater_name;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public void setFtime(String ftime) {
        this.ftime = ftime;
    }

    public void setId(long id2) {
        this.f46439id = id2;
    }

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setIsdelete(int isdelete) {
        this.isdelete = isdelete;
    }

    public void setParent_id(long parent_id) {
        this.parent_id = parent_id;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setPraiseCount(int praiseCount) {
        this.praiseCount = praiseCount;
    }

    public void setReplyTo(CooperateNoteReply replyTo) {
        this.replyTo = replyTo;
    }

    public void setReplyToName(String replyToName) {
        this.replyToName = replyToName;
    }

    public void setReplyToPuid(int replyToPuid) {
        this.replyToPuid = replyToPuid;
    }

    public void setReplyToUid(int replyToUid) {
        this.replyToUid = replyToUid;
    }

    public void setS_praisecount(String s_praisecount) {
        this.s_praisecount = s_praisecount;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setSecond_data(List<CooperateNoteReply> second_data) {
        this.second_data = second_data;
    }

    public void setShowPraise(int showPraise) {
        this.showPraise = showPraise;
    }

    public void setSid1(String sid1) {
        this.sid1 = sid1;
    }

    public void setSid2(String sid2) {
        this.sid2 = sid2;
    }

    public void setTop(int top2) {
        this.f152670top = top2;
    }

    public void setUpdate_time(long update_time) {
        this.update_time = update_time;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.ftime);
        dest.writeLong(this.create_time);
        dest.writeInt(this.praiseCount);
        dest.writeInt(this.createrPuid);
        dest.writeString(this.photo);
        dest.writeTypedList(this.img_data);
        dest.writeString(this.uuid);
        dest.writeString(this.content);
        dest.writeString(this.sid2);
        dest.writeInt(this.score);
        dest.writeLong(this.update_time);
        dest.writeString(this.creater_name);
        dest.writeInt(this.f152670top);
        dest.writeString(this.sid1);
        dest.writeLong(this.parent_id);
        dest.writeInt(this.isPraise);
        dest.writeInt(this.isdelete);
        dest.writeString(this.floor);
        dest.writeLong(this.f46439id);
        dest.writeTypedList(this.attachment);
        dest.writeList(this.second_data);
        dest.writeString(this.replyToName);
        dest.writeInt(this.replyToPuid);
        dest.writeInt(this.replyToUid);
        dest.writeList(this.atTo);
        dest.writeString(this.s_praisecount);
        dest.writeInt(this.showPraise);
    }

    public CooperateNoteReply(Parcel in2) {
        this.s_praisecount = "0";
        this.showPraise = 1;
        this.ftime = in2.readString();
        this.create_time = in2.readLong();
        this.praiseCount = in2.readInt();
        this.createrPuid = in2.readInt();
        this.photo = in2.readString();
        this.img_data = in2.createTypedArrayList(TopicImage.CREATOR);
        this.uuid = in2.readString();
        this.content = in2.readString();
        this.sid2 = in2.readString();
        this.score = in2.readInt();
        this.update_time = in2.readLong();
        this.creater_name = in2.readString();
        this.f152670top = in2.readInt();
        this.sid1 = in2.readString();
        this.parent_id = in2.readInt();
        this.isPraise = in2.readInt();
        this.isdelete = in2.readInt();
        this.floor = in2.readString();
        this.f46439id = in2.readLong();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        ArrayList arrayList = new ArrayList();
        this.second_data = arrayList;
        in2.readList(arrayList, CooperateNoteReply.class.getClassLoader());
        this.replyToName = in2.readString();
        this.replyToPuid = in2.readInt();
        this.replyToUid = in2.readInt();
        ArrayList arrayList2 = new ArrayList();
        this.atTo = arrayList2;
        in2.readList(arrayList2, AtToInfo.class.getClassLoader());
        this.s_praisecount = in2.readString();
        this.showPraise = in2.readInt();
    }
}
