package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.attachment.model.AppDownLoadObj;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttClassQRCodeInfo;
import com.chaoxing.mobile.attachment.model.AttCourseCloneInfo;
import com.chaoxing.mobile.attachment.model.AttStudyRoom;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.attachment.model.UserForwordInfo;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.opencourse.CourseInfoBean;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.model.Account;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SourceData implements Parcelable {
    public static final Parcelable.Creator<SourceData> CREATOR = new C13431a();
    private AppDownLoadObj appDownLoadObj;
    private AttChatGroup attChatGroup;
    private AttClassQRCodeInfo attClassQRCodeInfo;
    private AttCourseCloneInfo attCourseCloneInfo;
    private AttStudyRoom attStudyRoom;
    private AttWebPage attWebPage;
    private Attachment chatAttachment;
    private CloudDiskFile1 cloudDiskFile;
    private CourseInfoBean courseInfoBean;
    private String courseJson;
    private Folders folders;
    private Group group;
    private NoteBook noteBook;
    private NoteInfo noteInfo;
    private NoticeInfo noticeInfo;
    private List<ForwardPictureInfo> pictureInfoList;
    private RemindBean reminder;
    private String resWebJson;
    private Resource resource;
    private int sourceType;
    private String subjectJson;
    private List<ContentInfo> textContent;
    private Topic topic;
    private TopicFolder topicFolder;
    private Account user;
    private UserForwordInfo userForwordInfo;
    private List<ForwardVideoInfo> videoInfoList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ContentInfo implements Parcelable {
        public static final Parcelable.Creator<ContentInfo> CREATOR = new C13430a();
        private String textContent;
        private String textMixings;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.forward.SourceData$ContentInfo$a */
        public class C13430a implements Parcelable.Creator<ContentInfo> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ContentInfo createFromParcel(Parcel source) {
                return new ContentInfo(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ContentInfo[] newArray(int size) {
                return new ContentInfo[size];
            }
        }

        public ContentInfo(String textContent) {
            this.textMixings = "";
            this.textContent = textContent;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getTextContent() {
            return this.textContent;
        }

        public String getTextMixings() {
            return this.textMixings;
        }

        public void setTextContent(String textContent) {
            this.textContent = textContent;
        }

        public void setTextMixings(String textMixings) {
            this.textMixings = textMixings;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i11) {
            parcel.writeString(this.textContent);
            parcel.writeString(this.textMixings);
        }

        public ContentInfo(Parcel in2) {
            this.textMixings = "";
            this.textContent = "";
            this.textContent = in2.readString();
            this.textMixings = in2.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.SourceData$a */
    public class C13431a implements Parcelable.Creator<SourceData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SourceData createFromParcel(Parcel source) {
            return new SourceData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SourceData[] newArray(int size) {
            return new SourceData[size];
        }
    }

    public SourceData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SourceData(Parcel in2) {
        this.sourceType = in2.readInt();
        this.user = (Account) in2.readParcelable(Account.class.getClassLoader());
        this.topic = (Topic) in2.readParcelable(Topic.class.getClassLoader());
        this.group = (Group) in2.readParcelable(Group.class.getClassLoader());
        this.folders = (Folders) in2.readParcelable(Group.class.getClassLoader());
        this.noteInfo = (NoteInfo) in2.readParcelable(NoteInfo.class.getClassLoader());
        this.noteBook = (NoteBook) in2.readParcelable(NoteBook.class.getClassLoader());
        this.subjectJson = in2.readString();
        this.courseJson = in2.readString();
        this.noticeInfo = (NoticeInfo) in2.readParcelable(NoticeInfo.class.getClassLoader());
        this.chatAttachment = (Attachment) in2.readParcelable(Attachment.class.getClassLoader());
        this.resource = (Resource) in2.readParcelable(Resource.class.getClassLoader());
        this.userForwordInfo = (UserForwordInfo) in2.readParcelable(UserForwordInfo.class.getClassLoader());
        this.courseInfoBean = (CourseInfoBean) in2.readParcelable(CourseInfoBean.class.getClassLoader());
        this.attChatGroup = (AttChatGroup) in2.readParcelable(AttChatGroup.class.getClassLoader());
        this.attStudyRoom = (AttStudyRoom) in2.readParcelable(AttStudyRoom.class.getClassLoader());
        this.appDownLoadObj = (AppDownLoadObj) in2.readParcelable(AppDownLoadObj.class.getClassLoader());
        this.cloudDiskFile = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
        this.attWebPage = (AttWebPage) in2.readParcelable(AttWebPage.class.getClassLoader());
        this.resWebJson = in2.readString();
        this.reminder = (RemindBean) in2.readParcelable(RemindBean.class.getClassLoader());
        this.pictureInfoList = in2.createTypedArrayList(ForwardPictureInfo.CREATOR);
        this.videoInfoList = in2.createTypedArrayList(ForwardVideoInfo.CREATOR);
        this.attCourseCloneInfo = (AttCourseCloneInfo) in2.readParcelable(AttCourseCloneInfo.class.getClassLoader());
        this.attClassQRCodeInfo = (AttClassQRCodeInfo) in2.readParcelable(AttClassQRCodeInfo.class.getClassLoader());
        this.topicFolder = (TopicFolder) in2.readParcelable(TopicFolder.class.getClassLoader());
        this.textContent = in2.createTypedArrayList(ContentInfo.CREATOR);
    }

    public AppDownLoadObj getAppDownLoadObj() {
        return this.appDownLoadObj;
    }

    public AttChatGroup getAttChatGroup() {
        return this.attChatGroup;
    }

    public AttClassQRCodeInfo getAttClassQRCodeInfo() {
        return this.attClassQRCodeInfo;
    }

    public AttCourseCloneInfo getAttCourseCloneInfo() {
        return this.attCourseCloneInfo;
    }

    public AttStudyRoom getAttStudyRoom() {
        return this.attStudyRoom;
    }

    public AttWebPage getAttWebPage() {
        return this.attWebPage;
    }

    public Attachment getChatAttachment() {
        return this.chatAttachment;
    }

    public CloudDiskFile1 getCloudDiskFile() {
        return this.cloudDiskFile;
    }

    public CourseInfoBean getCourseInfoBean() {
        return this.courseInfoBean;
    }

    public String getCourseJson() {
        return this.courseJson;
    }

    public Folders getFolders() {
        return this.folders;
    }

    public Group getGroup() {
        return this.group;
    }

    public NoteBook getNoteBook() {
        return this.noteBook;
    }

    public NoteInfo getNoteInfo() {
        return this.noteInfo;
    }

    public NoticeInfo getNoticeInfo() {
        return this.noticeInfo;
    }

    public List<ForwardPictureInfo> getPictureInfoList() {
        return this.pictureInfoList;
    }

    public RemindBean getReminder() {
        return this.reminder;
    }

    public String getResWebJson() {
        return this.resWebJson;
    }

    public Resource getResource() {
        return this.resource;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public String getSubjectJson() {
        return this.subjectJson;
    }

    public List<ContentInfo> getTextContent() {
        return this.textContent;
    }

    public Topic getTopic() {
        return this.topic;
    }

    public TopicFolder getTopicFolder() {
        return this.topicFolder;
    }

    public Account getUser() {
        return this.user;
    }

    public UserForwordInfo getUserForwordInfo() {
        return this.userForwordInfo;
    }

    public List<ForwardVideoInfo> getVideoInfoList() {
        return this.videoInfoList;
    }

    public void setAppDownLoadObj(AppDownLoadObj appDownLoadObj) {
        this.appDownLoadObj = appDownLoadObj;
    }

    public void setAttChatGroup(AttChatGroup attChatGroup) {
        this.attChatGroup = attChatGroup;
    }

    public void setAttClassQRCodeInfo(AttClassQRCodeInfo attClassQRCodeInfo) {
        this.attClassQRCodeInfo = attClassQRCodeInfo;
    }

    public void setAttCourseCloneInfo(AttCourseCloneInfo attCourseCloneInfo) {
        this.attCourseCloneInfo = attCourseCloneInfo;
    }

    public void setAttStudyRoom(AttStudyRoom attStudyRoom) {
        this.attStudyRoom = attStudyRoom;
    }

    public void setAttWebPage(AttWebPage attWebPage) {
        this.attWebPage = attWebPage;
    }

    public void setChatAttachment(Attachment chatAttachment) {
        this.chatAttachment = chatAttachment;
    }

    public void setCloudDiskFile(CloudDiskFile1 cloudDiskFile) {
        this.cloudDiskFile = cloudDiskFile;
    }

    public void setCourseInfoBean(CourseInfoBean courseInfoBean) {
        this.courseInfoBean = courseInfoBean;
    }

    public void setCourseJson(String courseJson) {
        this.courseJson = courseJson;
    }

    public void setFolders(Folders folders) {
        this.folders = folders;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public void setNoteBook(NoteBook noteBook) {
        this.noteBook = noteBook;
    }

    public void setNoteInfo(NoteInfo noteInfo) {
        this.noteInfo = noteInfo;
    }

    public void setNoticeInfo(NoticeInfo noticeInfo) {
        this.noticeInfo = noticeInfo;
    }

    public void setPictureInfoList(List<ForwardPictureInfo> pictureInfoList) {
        this.pictureInfoList = pictureInfoList;
    }

    public void setReminder(RemindBean reminder) {
        this.reminder = reminder;
    }

    public void setResWebJson(String resWebJson) {
        this.resWebJson = resWebJson;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public void setSubjectJson(String subjectJson) {
        this.subjectJson = subjectJson;
    }

    public void setTextContent(List<ContentInfo> textContent) {
        this.textContent = textContent;
    }

    public void setTopic(Topic topic) {
        this.topic = topic;
    }

    public void setTopicFolder(TopicFolder topicFolder) {
        this.topicFolder = topicFolder;
    }

    public void setUser(Account user) {
        this.user = user;
    }

    public void setUserForwordInfo(UserForwordInfo userForwordInfo) {
        this.userForwordInfo = userForwordInfo;
    }

    public void setVideoInfoList(List<ForwardVideoInfo> pVideoInfoList) {
        this.videoInfoList = pVideoInfoList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.sourceType);
        dest.writeParcelable(this.user, flags);
        dest.writeParcelable(this.topic, flags);
        dest.writeParcelable(this.group, flags);
        dest.writeParcelable(this.folders, flags);
        dest.writeParcelable(this.noteInfo, flags);
        dest.writeParcelable(this.noteBook, flags);
        dest.writeString(this.subjectJson);
        dest.writeString(this.courseJson);
        dest.writeParcelable(this.noticeInfo, flags);
        dest.writeParcelable(this.chatAttachment, flags);
        dest.writeParcelable(this.resource, flags);
        dest.writeParcelable(this.userForwordInfo, flags);
        dest.writeParcelable(this.courseInfoBean, flags);
        dest.writeParcelable(this.attChatGroup, flags);
        dest.writeParcelable(this.attStudyRoom, flags);
        dest.writeParcelable(this.appDownLoadObj, flags);
        dest.writeParcelable(this.cloudDiskFile, flags);
        dest.writeParcelable(this.attWebPage, flags);
        dest.writeString(this.resWebJson);
        dest.writeParcelable(this.reminder, flags);
        dest.writeTypedList(this.pictureInfoList);
        dest.writeTypedList(this.videoInfoList);
        dest.writeParcelable(this.attCourseCloneInfo, flags);
        dest.writeParcelable(this.attClassQRCodeInfo, flags);
        dest.writeParcelable(this.topicFolder, flags);
        dest.writeTypedList(this.textContent);
    }
}
