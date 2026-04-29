package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.TopicFolder;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicArgsBean implements Parcelable {
    public static final Parcelable.Creator<TopicArgsBean> CREATOR = new C13723a();
    private String activeId;
    private ChatCourseInfo classData;
    private String classId;
    private CourseGroupClassItem courseGroupClassItem;
    private String courseId;
    private int extraFrom;
    private TopicFolder folder;
    private ArrayList<TopicFolder> folderlist;
    private int from;
    private Group groupInfo;
    private TopicBody mTopicBody;
    private int missionStatus;
    private String msgId;
    private int orderType;
    private int position;
    private long replyId;
    private boolean replyMode;
    private int replyOrder;
    private String s_circleId;
    private String s_topicId;
    private boolean showFrom;
    private Topic topic;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.TopicArgsBean$a */
    public class C13723a implements Parcelable.Creator<TopicArgsBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicArgsBean createFromParcel(Parcel source) {
            return new TopicArgsBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicArgsBean[] newArray(int size) {
            return new TopicArgsBean[size];
        }
    }

    public TopicArgsBean(Group group, Topic topic, int from) {
        this.folderlist = new ArrayList<>();
        this.groupInfo = group;
        this.topic = topic;
        this.from = from;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static Parcelable.Creator<TopicArgsBean> getCREATOR() {
        return CREATOR;
    }

    public String getActiveId() {
        return this.activeId;
    }

    public ChatCourseInfo getClassData() {
        return this.classData;
    }

    public String getClassId() {
        return this.classId;
    }

    public CourseGroupClassItem getCourseGroupClassItem() {
        return this.courseGroupClassItem;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public int getExtraFrom() {
        return this.extraFrom;
    }

    public TopicFolder getFolder() {
        return this.folder;
    }

    public ArrayList<TopicFolder> getFolderlist() {
        return this.folderlist;
    }

    public int getFrom() {
        return this.from;
    }

    public Group getGroupInfo() {
        return this.groupInfo;
    }

    public int getMissionStatus() {
        return this.missionStatus;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public int getOrderType() {
        return this.orderType;
    }

    public int getPosition() {
        return this.position;
    }

    public long getReplyId() {
        return this.replyId;
    }

    public int getReplyOrder() {
        return this.replyOrder;
    }

    public String getS_circleId() {
        return this.s_circleId;
    }

    public String getS_topicId() {
        return this.s_topicId;
    }

    public Topic getTopic() {
        return this.topic;
    }

    public TopicBody getTopicBody() {
        return this.mTopicBody;
    }

    public boolean isReplyMode() {
        return this.replyMode;
    }

    public boolean isShowFrom() {
        return this.showFrom;
    }

    public void setActiveId(String activeId) {
        this.activeId = activeId;
    }

    public void setClassData(ChatCourseInfo classData) {
        this.classData = classData;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setCourseGroupClassItem(CourseGroupClassItem courseGroupClassItem) {
        this.courseGroupClassItem = courseGroupClassItem;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setExtraFrom(int extraFrom) {
        this.extraFrom = extraFrom;
    }

    public void setFolder(TopicFolder folder) {
        this.folder = folder;
    }

    public void setFolderlist(ArrayList<TopicFolder> folderlist) {
        this.folderlist = folderlist;
    }

    public void setFrom(int from) {
        this.from = from;
    }

    public void setGroupInfo(Group groupInfo) {
        this.groupInfo = groupInfo;
    }

    public void setMissionStatus(int missionStatus) {
        this.missionStatus = missionStatus;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    public void setOrderType(int orderType) {
        this.orderType = orderType;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setReplyId(long replyMeId) {
        this.replyId = replyMeId;
    }

    public void setReplyMode(boolean replyMode) {
        this.replyMode = replyMode;
    }

    public void setReplyOrder(int replyOrder) {
        this.replyOrder = replyOrder;
    }

    public void setS_circleId(String s_circleId) {
        this.s_circleId = s_circleId;
    }

    public void setS_topicId(String s_topicId) {
        this.s_topicId = s_topicId;
    }

    public void setShowFrom(boolean showFrom) {
        this.showFrom = showFrom;
    }

    public void setTopic(Topic topic) {
        this.topic = topic;
    }

    public void setTopicBody(TopicBody topicBody) {
        this.mTopicBody = topicBody;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.groupInfo, i11);
        parcel.writeParcelable(this.topic, i11);
        parcel.writeParcelable(this.folder, i11);
        parcel.writeInt(this.replyOrder);
        parcel.writeInt(this.from);
        parcel.writeInt(this.extraFrom);
        parcel.writeTypedList(this.folderlist);
        parcel.writeParcelable(this.courseGroupClassItem, i11);
        parcel.writeByte(this.showFrom ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.replyId);
        parcel.writeString(this.msgId);
        parcel.writeString(this.classId);
        parcel.writeString(this.courseId);
        parcel.writeString(this.activeId);
        parcel.writeInt(this.missionStatus);
        parcel.writeString(this.s_circleId);
        parcel.writeString(this.s_topicId);
        parcel.writeByte(this.replyMode ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.mTopicBody, i11);
        parcel.writeInt(this.orderType);
        parcel.writeInt(this.position);
        parcel.writeParcelable(this.classData, i11);
    }

    public TopicArgsBean(Parcel in2) {
        this.folderlist = new ArrayList<>();
        this.groupInfo = (Group) in2.readParcelable(Group.class.getClassLoader());
        this.topic = (Topic) in2.readParcelable(Topic.class.getClassLoader());
        this.folder = (TopicFolder) in2.readParcelable(TopicFolder.class.getClassLoader());
        this.replyOrder = in2.readInt();
        this.from = in2.readInt();
        this.extraFrom = in2.readInt();
        this.folderlist = in2.createTypedArrayList(TopicFolder.CREATOR);
        this.courseGroupClassItem = (CourseGroupClassItem) in2.readParcelable(CourseGroupClassItem.class.getClassLoader());
        this.showFrom = in2.readByte() != 0;
        this.replyId = in2.readLong();
        this.msgId = in2.readString();
        this.classId = in2.readString();
        this.courseId = in2.readString();
        this.activeId = in2.readString();
        this.missionStatus = in2.readInt();
        this.s_circleId = in2.readString();
        this.s_topicId = in2.readString();
        this.replyMode = in2.readByte() != 0;
        this.mTopicBody = (TopicBody) in2.readParcelable(TopicBody.class.getClassLoader());
        this.orderType = in2.readInt();
        this.position = in2.readInt();
        this.classData = (ChatCourseInfo) in2.readParcelable(ChatCourseInfo.class.getClassLoader());
    }
}
