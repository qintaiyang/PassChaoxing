package com.chaoxing.mobile.attachment;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.bean.AttCourseDiscuss;
import com.chaoxing.mobile.attachment.bean.AttCourseVideo;
import com.chaoxing.mobile.attachment.bean.AttOnlineFileBean;
import com.chaoxing.mobile.attachment.bean.CardInfo;
import com.chaoxing.mobile.attachment.model.AppDownLoadObj;
import com.chaoxing.mobile.attachment.model.AttBook;
import com.chaoxing.mobile.attachment.model.AttBuildSubjectFolder;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttChatMessage;
import com.chaoxing.mobile.attachment.model.AttClassQRCodeInfo;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFolder;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.attachment.model.AttCourseCeyan;
import com.chaoxing.mobile.attachment.model.AttCourseCloneInfo;
import com.chaoxing.mobile.attachment.model.AttDataFolder;
import com.chaoxing.mobile.attachment.model.AttGroupInfo;
import com.chaoxing.mobile.attachment.model.AttLinker;
import com.chaoxing.mobile.attachment.model.AttMapLocation;
import com.chaoxing.mobile.attachment.model.AttMeeting;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.model.AttNoteBook;
import com.chaoxing.mobile.attachment.model.AttNoteVideo;
import com.chaoxing.mobile.attachment.model.AttNotice;
import com.chaoxing.mobile.attachment.model.AttNoticeFolder;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.attachment.model.AttRemind;
import com.chaoxing.mobile.attachment.model.AttResource;
import com.chaoxing.mobile.attachment.model.AttScheduleInfo;
import com.chaoxing.mobile.attachment.model.AttShareTeacherScreen;
import com.chaoxing.mobile.attachment.model.AttStudyRoom;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.attachment.model.AttTopicFolder;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.attachment.model.AttWifiCard;
import com.chaoxing.mobile.attachment.model.Att_CourseInfo;
import com.chaoxing.mobile.attachment.model.MeetingNote;
import com.chaoxing.mobile.attachment.model.MicroCourse;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.attachment.model.UserForwordInfo;
import ie.C33960f;
import java.net.URLDecoder;
import java.util.Objects;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Attachment implements Parcelable {
    public static final Parcelable.Creator<Attachment> CREATOR = new C8278a();
    public static final int TYPE_APP_DOWNLOAD = 24;
    public static final int TYPE_BOOK = 39;
    public static final int TYPE_BUILDSUBJECT_FOLDER = 37;
    public static final int TYPE_CHAT = 9;
    public static final int TYPE_CHAT_COURSE = 15;
    public static final int TYPE_CHAT_GROUP = 23;
    public static final int TYPE_CHAT_MESSAGE = 42;
    public static final int TYPE_CLASS_QRCODE_INFO = 44;
    public static final int TYPE_CLOUD_FILE = 18;
    public static final int TYPE_CLOUD_FOLDER = 38;
    public static final int TYPE_COURSE = 17;
    public static final int TYPE_COURSE_CEYAN = 34;
    public static final int TYPE_COURSE_CLONE = 40;
    public static final int TYPE_COURSE_DISCUSS = 53;
    public static final int TYPE_COURSE_INFO = 21;
    public static final int TYPE_COURSE_VIDEO = 54;
    public static final int TYPE_DATA_FOLDER = 48;
    public static final int TYPE_FORWARD_IMAGE = 49;
    public static final int TYPE_GROUP = 7;
    public static final int TYPE_LINKER = 31;
    public static final int TYPE_MAP_LOCATION = 33;
    public static final int TYPE_MEETING = 36;
    public static final int TYPE_MEETING_NOTE = 50;
    public static final int TYPE_MICRO_COURSE = 41;
    public static final int TYPE_MISSION = 30;
    public static final int TYPE_NEWSPAPER = 4;
    public static final int TYPE_NOTE = 2;
    public static final int TYPE_NOTE_FOLDER = 10;
    public static final int TYPE_NOTICE = 8;
    public static final int TYPE_NOTICE_FOLDER = 52;
    public static final int TYPE_ONLINE_FILE = 101;
    public static final int TYPE_PERIODICAL = 6;
    public static final int TYPE_PERSONAL_INFO = 20;
    public static final int TYPE_RED_PACKET = 19;
    public static final int TYPE_REGION = 16;
    public static final int TYPE_REMIND = 27;
    public static final int TYPE_RESOURCE_FOLDER = 11;
    public static final int TYPE_RSS = 5;
    public static final int TYPE_SCHEDULE = 45;
    public static final int TYPE_SHARE_TEACHER_SCREEN = 46;
    public static final int TYPE_STUDY_ROOM = 22;
    public static final int TYPE_SUBJECT = 3;
    public static final int TYPE_TOPIC = 1;
    public static final int TYPE_TOPIC_FOLDER = 47;
    public static final int TYPE_VIDEO = 29;
    public static final int TYPE_VIDEO_NOTE = 51;
    public static final int TYPE_VIDEO_OLD = 28;
    public static final int TYPE_VOICE = 26;
    public static final int TYPE_WEB = 25;
    public static final int TYPE_WEB_SUBTYPE_ANNOUNCE = 1;
    public static final int TYPE_WEB_SUBTYPE_CHAT_HISTORY = 2;
    public static final int TYPE_WIFI_CARD = 43;
    private AttOnlineFileBean attOnlineFileBean;
    private AttWifiCard att_ClockIn;
    private AppDownLoadObj att_appdownload;
    private AttBook att_book;
    private AttStudyRoom att_bookroom;
    private AttChatCourse att_chat_course;
    private AttChatGroup att_chat_group;
    private AttChatMessage att_chat_message;
    private AttClassQRCodeInfo att_class_qrcode_info;
    private AttCloudDiskFolder att_cloudFolder;
    private AttCloudDiskFile att_clouddisk;
    private AttCourse att_course;
    private AttCourseCeyan att_course_ceyan;
    private AttCourseCloneInfo att_course_clone;
    private AttCourseDiscuss att_course_discuss;
    private AttCourseVideo att_course_video;
    private AttBuildSubjectFolder att_createSpecialResFile;
    private AttDataFolder att_datafolder;
    private AttGroupInfo att_group;
    private Att_CourseInfo att_lesson;
    private AttLinker att_linker;
    private AttMapLocation att_map_location;
    private AttMeeting att_meeting;
    private MeetingNote att_meeting_note;
    private MicroCourse att_micro_course;
    private AttMission att_mission;
    private AttNote att_note;
    private AttNoteVideo att_noteVideo;
    private AttNoteBook att_notebook;
    private AttNotice att_notice;
    private AttNoticeFolder att_noticefile;
    private AttRedPacket att_red_packet;
    private Region att_region;
    private AttRemind att_remind;
    private AttResource att_resource;
    private AttScheduleInfo att_schedule;
    private AttShareTeacherScreen att_shareTeacherScreen;
    private AttSubject att_subject;
    private AttTopic att_topic;
    private AttTopicFolder att_topicfolder;
    private UserForwordInfo att_user;
    private AttVideo att_video;
    private AttVoice att_voice;
    private AttWebPage att_web;
    private int attachmentType;
    private CardInfo cardInfo;
    private String cid;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.Attachment$a */
    public class C8278a implements Parcelable.Creator<Attachment> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Attachment createFromParcel(Parcel parcel) {
            return new Attachment(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Attachment[] newArray(int i11) {
            return new Attachment[i11];
        }
    }

    public Attachment() {
    }

    private boolean compareCourseClone(Attachment attachment) {
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Attachment(Parcel parcel) {
        this.attachmentType = parcel.readInt();
        this.cardInfo = (CardInfo) parcel.readParcelable(CardInfo.class.getClassLoader());
        this.cid = parcel.readString();
        this.name = parcel.readString();
        this.att_subject = (AttSubject) parcel.readParcelable(AttSubject.class.getClassLoader());
        this.att_topic = (AttTopic) parcel.readParcelable(AttTopic.class.getClassLoader());
        this.att_note = (AttNote) parcel.readParcelable(AttNote.class.getClassLoader());
        this.att_chat_course = (AttChatCourse) parcel.readParcelable(AttChatCourse.class.getClassLoader());
        this.att_notice = (AttNotice) parcel.readParcelable(AttNotice.class.getClassLoader());
        this.att_notebook = (AttNoteBook) parcel.readParcelable(AttNoteBook.class.getClassLoader());
        this.att_resource = (AttResource) parcel.readParcelable(AttResource.class.getClassLoader());
        this.att_region = (Region) parcel.readParcelable(Region.class.getClassLoader());
        this.att_course = (AttCourse) parcel.readParcelable(AttCourse.class.getClassLoader());
        this.att_clouddisk = (AttCloudDiskFile) parcel.readParcelable(AttCloudDiskFile.class.getClassLoader());
        this.att_group = (AttGroupInfo) parcel.readParcelable(AttGroupInfo.class.getClassLoader());
        this.att_red_packet = (AttRedPacket) parcel.readParcelable(AttRedPacket.class.getClassLoader());
        this.att_user = (UserForwordInfo) parcel.readParcelable(UserForwordInfo.class.getClassLoader());
        this.att_lesson = (Att_CourseInfo) parcel.readParcelable(Att_CourseInfo.class.getClassLoader());
        this.att_chat_group = (AttChatGroup) parcel.readParcelable(AttChatGroup.class.getClassLoader());
        this.att_bookroom = (AttStudyRoom) parcel.readParcelable(AttStudyRoom.class.getClassLoader());
        this.att_appdownload = (AppDownLoadObj) parcel.readParcelable(AppDownLoadObj.class.getClassLoader());
        this.att_web = (AttWebPage) parcel.readParcelable(AttWebPage.class.getClassLoader());
        this.att_voice = (AttVoice) parcel.readParcelable(AttVoice.class.getClassLoader());
        this.att_remind = (AttRemind) parcel.readParcelable(AttRemind.class.getClassLoader());
        this.att_video = (AttVideo) parcel.readParcelable(AttVideo.class.getClassLoader());
        this.att_mission = (AttMission) parcel.readParcelable(AttMission.class.getClassLoader());
        this.att_linker = (AttLinker) parcel.readParcelable(AttLinker.class.getClassLoader());
        this.att_map_location = (AttMapLocation) parcel.readParcelable(AttMapLocation.class.getClassLoader());
        this.att_course_ceyan = (AttCourseCeyan) parcel.readParcelable(AttCourseCeyan.class.getClassLoader());
        this.att_createSpecialResFile = (AttBuildSubjectFolder) parcel.readParcelable(AttBuildSubjectFolder.class.getClassLoader());
        this.att_meeting = (AttMeeting) parcel.readParcelable(AttMeeting.class.getClassLoader());
        this.att_cloudFolder = (AttCloudDiskFolder) parcel.readParcelable(AttCloudDiskFolder.class.getClassLoader());
        this.att_book = (AttBook) parcel.readParcelable(AttBook.class.getClassLoader());
        this.att_course_clone = (AttCourseCloneInfo) parcel.readParcelable(AttCourseCloneInfo.class.getClassLoader());
        this.att_micro_course = (MicroCourse) parcel.readParcelable(MicroCourse.class.getClassLoader());
        this.att_chat_message = (AttChatMessage) parcel.readParcelable(AttChatMessage.class.getClassLoader());
        this.att_ClockIn = (AttWifiCard) parcel.readParcelable(AttWifiCard.class.getClassLoader());
        this.att_class_qrcode_info = (AttClassQRCodeInfo) parcel.readParcelable(AttClassQRCodeInfo.class.getClassLoader());
        this.att_schedule = (AttScheduleInfo) parcel.readParcelable(AttScheduleInfo.class.getClassLoader());
        this.att_shareTeacherScreen = (AttShareTeacherScreen) parcel.readParcelable(AttShareTeacherScreen.class.getClassLoader());
        this.att_topicfolder = (AttTopicFolder) parcel.readParcelable(AttTopicFolder.class.getClassLoader());
        this.att_noticefile = (AttNoticeFolder) parcel.readParcelable(AttTopicFolder.class.getClassLoader());
        this.att_datafolder = (AttDataFolder) parcel.readParcelable(AttDataFolder.class.getClassLoader());
        this.att_meeting_note = (MeetingNote) parcel.readParcelable(MeetingNote.class.getClassLoader());
        this.att_noteVideo = (AttNoteVideo) parcel.readParcelable(AttNoteVideo.class.getClassLoader());
        this.att_course_discuss = (AttCourseDiscuss) parcel.readParcelable(AttCourseDiscuss.class.getClassLoader());
        this.att_course_video = (AttCourseVideo) parcel.readParcelable(AttCourseVideo.class.getClassLoader());
        this.attOnlineFileBean = (AttOnlineFileBean) parcel.readParcelable(AttOnlineFileBean.class.getClassLoader());
    }

    private boolean compareCourseDiscuss(Attachment attachment) {
        return Objects.equals(this.att_course_discuss.getGroupId(), attachment.getAtt_course_discuss().getGroupId());
    }

    private boolean compareCourseInfo(Attachment attachment) {
        String str = getAtt_lesson().getId() + "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(attachment.getAtt_lesson().getId());
        sb2.append("");
        return Objects.equals(str, sb2.toString());
    }

    private boolean compareCourseVideo(Attachment attachment) {
        return Objects.equals(this.att_course_video.getMid(), attachment.getAtt_course_video().getMid());
    }

    private boolean compareGroup(Attachment attachment) {
        return Objects.equals(this.att_group.getGroupId(), attachment.getAtt_group().getGroupId());
    }

    private boolean compareNote(Attachment attachment) {
        return Objects.equals(this.att_note.getCid(), attachment.getAtt_note().getCid());
    }

    private boolean compareNoteBook(Attachment attachment) {
        return Objects.equals(this.att_notebook.getCid(), attachment.getAtt_notebook().getCid());
    }

    private boolean compareOnlineFile(Attachment attachment) {
        return (this.attOnlineFileBean == null || attachment == null || attachment.getAttOnlineFileBean() == null || !Objects.equals(this.attOnlineFileBean.getId(), attachment.getAttOnlineFileBean().getId())) ? false : true;
    }

    private boolean compareScheduleInfo(Attachment attachment) {
        String str = getAtt_schedule().getCid() + "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(attachment.getAtt_schedule().getCid());
        sb2.append("");
        return Objects.equals(str, sb2.toString());
    }

    private boolean compareWebResource(Attachment attachment) {
        try {
            if (Objects.equals(getAtt_web().getUrl(), attachment.getAtt_web().getUrl())) {
                return true;
            }
            return Objects.equals(URLDecoder.decode(this.att_web.getUrl(), "UTF-8"), URLDecoder.decode(attachment.getAtt_web().getUrl(), "UTF-8"));
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public AttCourseCloneInfo getAttCourseCloneInfo() {
        return this.att_course_clone;
    }

    public AttOnlineFileBean getAttOnlineFileBean() {
        return this.attOnlineFileBean;
    }

    public AttWifiCard getAtt_ClockIn() {
        return this.att_ClockIn;
    }

    public AppDownLoadObj getAtt_appdownload() {
        return this.att_appdownload;
    }

    public AttBook getAtt_book() {
        return this.att_book;
    }

    public AttStudyRoom getAtt_bookroom() {
        return this.att_bookroom;
    }

    public AttChatCourse getAtt_chat_course() {
        return this.att_chat_course;
    }

    public AttChatGroup getAtt_chat_group() {
        return this.att_chat_group;
    }

    public AttChatMessage getAtt_chat_message() {
        return this.att_chat_message;
    }

    public AttClassQRCodeInfo getAtt_class_qrcode_info() {
        return this.att_class_qrcode_info;
    }

    public AttCloudDiskFolder getAtt_cloudFolder() {
        return this.att_cloudFolder;
    }

    public AttCloudDiskFile getAtt_clouddisk() {
        return this.att_clouddisk;
    }

    public AttCourse getAtt_course() {
        return this.att_course;
    }

    public AttCourseCeyan getAtt_course_ceyan() {
        return this.att_course_ceyan;
    }

    public AttCourseDiscuss getAtt_course_discuss() {
        return this.att_course_discuss;
    }

    public AttCourseVideo getAtt_course_video() {
        return this.att_course_video;
    }

    public AttBuildSubjectFolder getAtt_createSpecialResFile() {
        return this.att_createSpecialResFile;
    }

    public AttDataFolder getAtt_datafolder() {
        return this.att_datafolder;
    }

    public AttGroupInfo getAtt_group() {
        return this.att_group;
    }

    public Att_CourseInfo getAtt_lesson() {
        return this.att_lesson;
    }

    public AttLinker getAtt_linker() {
        return this.att_linker;
    }

    public AttMapLocation getAtt_map_location() {
        return this.att_map_location;
    }

    public AttMeeting getAtt_meeting() {
        return this.att_meeting;
    }

    public MeetingNote getAtt_meeting_note() {
        return this.att_meeting_note;
    }

    public MicroCourse getAtt_micro_course() {
        return this.att_micro_course;
    }

    public AttMission getAtt_mission() {
        return this.att_mission;
    }

    public AttNote getAtt_note() {
        return this.att_note;
    }

    public AttNoteVideo getAtt_noteVideo() {
        return this.att_noteVideo;
    }

    public AttNoteBook getAtt_notebook() {
        return this.att_notebook;
    }

    public AttNotice getAtt_notice() {
        return this.att_notice;
    }

    public AttNoticeFolder getAtt_noticefile() {
        return this.att_noticefile;
    }

    public AttRedPacket getAtt_red_packet() {
        return this.att_red_packet;
    }

    public Region getAtt_region() {
        return this.att_region;
    }

    public AttRemind getAtt_remind() {
        return this.att_remind;
    }

    public AttResource getAtt_resource() {
        return this.att_resource;
    }

    public AttScheduleInfo getAtt_schedule() {
        return this.att_schedule;
    }

    public AttShareTeacherScreen getAtt_shareTeacherScreen() {
        return this.att_shareTeacherScreen;
    }

    public AttSubject getAtt_subject() {
        return this.att_subject;
    }

    public AttTopic getAtt_topic() {
        return this.att_topic;
    }

    public AttTopicFolder getAtt_topicfolder() {
        return this.att_topicfolder;
    }

    public UserForwordInfo getAtt_user() {
        return this.att_user;
    }

    public AttVideo getAtt_video() {
        return this.att_video;
    }

    public AttVoice getAtt_voice() {
        return this.att_voice;
    }

    public AttWebPage getAtt_web() {
        return this.att_web;
    }

    public int getAttachmentType() {
        return this.attachmentType;
    }

    public CardInfo getCardInfo() {
        return this.cardInfo;
    }

    public String getCid() {
        if (TextUtils.isEmpty(this.cid)) {
            this.cid = UUID.randomUUID().toString();
        }
        return this.cid;
    }

    public String getName() {
        return this.name;
    }

    public void setAttCourseCloneInfo(AttCourseCloneInfo attCourseCloneInfo) {
        this.att_course_clone = attCourseCloneInfo;
    }

    public void setAttOnlineFileBean(AttOnlineFileBean attOnlineFileBean) {
        this.attOnlineFileBean = attOnlineFileBean;
    }

    public void setAtt_ClockIn(AttWifiCard attWifiCard) {
        this.att_ClockIn = attWifiCard;
    }

    public void setAtt_appdownload(AppDownLoadObj appDownLoadObj) {
        this.att_appdownload = appDownLoadObj;
    }

    public void setAtt_book(AttBook attBook) {
        this.att_book = attBook;
    }

    public void setAtt_bookroom(AttStudyRoom attStudyRoom) {
        this.att_bookroom = attStudyRoom;
    }

    public void setAtt_chat_course(AttChatCourse attChatCourse) {
        this.att_chat_course = attChatCourse;
    }

    public void setAtt_chat_group(AttChatGroup attChatGroup) {
        this.att_chat_group = attChatGroup;
    }

    public void setAtt_chat_message(AttChatMessage attChatMessage) {
        this.att_chat_message = attChatMessage;
        this.attachmentType = 42;
    }

    public void setAtt_class_qrcode_info(AttClassQRCodeInfo attClassQRCodeInfo) {
        this.att_class_qrcode_info = attClassQRCodeInfo;
    }

    public void setAtt_cloudFolder(AttCloudDiskFolder attCloudDiskFolder) {
        this.att_cloudFolder = attCloudDiskFolder;
    }

    public void setAtt_clouddisk(AttCloudDiskFile attCloudDiskFile) {
        this.att_clouddisk = attCloudDiskFile;
    }

    public void setAtt_course(AttCourse attCourse) {
        this.att_course = attCourse;
    }

    public void setAtt_course_ceyan(AttCourseCeyan attCourseCeyan) {
        this.att_course_ceyan = attCourseCeyan;
    }

    public void setAtt_course_discuss(AttCourseDiscuss attCourseDiscuss) {
        this.att_course_discuss = attCourseDiscuss;
    }

    public void setAtt_course_video(AttCourseVideo attCourseVideo) {
        this.att_course_video = attCourseVideo;
    }

    public void setAtt_createSpecialResFile(AttBuildSubjectFolder attBuildSubjectFolder) {
        this.att_createSpecialResFile = attBuildSubjectFolder;
    }

    public void setAtt_datafolder(AttDataFolder attDataFolder) {
        this.att_datafolder = attDataFolder;
    }

    public void setAtt_group(AttGroupInfo attGroupInfo) {
        this.att_group = attGroupInfo;
    }

    public void setAtt_lesson(Att_CourseInfo att_CourseInfo) {
        this.att_lesson = att_CourseInfo;
    }

    public void setAtt_linker(AttLinker attLinker) {
        this.att_linker = attLinker;
    }

    public void setAtt_map_location(AttMapLocation attMapLocation) {
        this.att_map_location = attMapLocation;
    }

    public void setAtt_meeting(AttMeeting attMeeting) {
        this.att_meeting = attMeeting;
    }

    public void setAtt_meeting_note(MeetingNote meetingNote) {
        this.att_meeting_note = meetingNote;
    }

    public void setAtt_micro_course(MicroCourse microCourse) {
        this.att_micro_course = microCourse;
    }

    public void setAtt_mission(AttMission attMission) {
        this.att_mission = attMission;
    }

    public void setAtt_note(AttNote attNote) {
        this.att_note = attNote;
    }

    public void setAtt_noteVideo(AttNoteVideo attNoteVideo) {
        this.att_noteVideo = attNoteVideo;
    }

    public void setAtt_notebook(AttNoteBook attNoteBook) {
        this.att_notebook = attNoteBook;
    }

    public void setAtt_notice(AttNotice attNotice) {
        this.att_notice = attNotice;
    }

    public void setAtt_noticefile(AttNoticeFolder attNoticeFolder) {
        this.att_noticefile = attNoticeFolder;
    }

    public void setAtt_red_packet(AttRedPacket attRedPacket) {
        this.att_red_packet = attRedPacket;
    }

    public void setAtt_region(Region region) {
        this.att_region = region;
    }

    public void setAtt_remind(AttRemind attRemind) {
        this.att_remind = attRemind;
    }

    public void setAtt_resource(AttResource attResource) {
        this.att_resource = attResource;
    }

    public void setAtt_schedule(AttScheduleInfo attScheduleInfo) {
        this.att_schedule = attScheduleInfo;
    }

    public void setAtt_shareTeacherScreen(AttShareTeacherScreen attShareTeacherScreen) {
        this.att_shareTeacherScreen = attShareTeacherScreen;
    }

    public void setAtt_subject(AttSubject attSubject) {
        this.att_subject = attSubject;
    }

    public void setAtt_topic(AttTopic attTopic) {
        this.att_topic = attTopic;
    }

    public void setAtt_topicfolder(AttTopicFolder attTopicFolder) {
        this.att_topicfolder = attTopicFolder;
    }

    public void setAtt_user(UserForwordInfo userForwordInfo) {
        this.att_user = userForwordInfo;
    }

    public void setAtt_video(AttVideo attVideo) {
        this.att_video = attVideo;
    }

    public void setAtt_voice(AttVoice attVoice) {
        this.att_voice = attVoice;
    }

    public void setAtt_web(AttWebPage attWebPage) {
        this.att_web = attWebPage;
    }

    public void setAttachmentType(int i11) {
        this.attachmentType = i11;
    }

    public void setCardInfo(CardInfo cardInfo) {
        this.cardInfo = cardInfo;
    }

    public void setCid(String str) {
        this.cid = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.attachmentType);
        parcel.writeParcelable(this.cardInfo, i11);
        parcel.writeString(this.cid);
        parcel.writeString(this.name);
        parcel.writeParcelable(this.att_subject, i11);
        parcel.writeParcelable(this.att_topic, i11);
        parcel.writeParcelable(this.att_note, i11);
        parcel.writeParcelable(this.att_chat_course, i11);
        parcel.writeParcelable(this.att_notice, i11);
        parcel.writeParcelable(this.att_notebook, i11);
        parcel.writeParcelable(this.att_resource, i11);
        parcel.writeParcelable(this.att_region, i11);
        parcel.writeParcelable(this.att_course, i11);
        parcel.writeParcelable(this.att_clouddisk, i11);
        parcel.writeParcelable(this.att_group, i11);
        parcel.writeParcelable(this.att_red_packet, i11);
        parcel.writeParcelable(this.att_user, i11);
        parcel.writeParcelable(this.att_lesson, i11);
        parcel.writeParcelable(this.att_chat_group, i11);
        parcel.writeParcelable(this.att_bookroom, i11);
        parcel.writeParcelable(this.att_appdownload, i11);
        parcel.writeParcelable(this.att_web, i11);
        parcel.writeParcelable(this.att_voice, i11);
        parcel.writeParcelable(this.att_remind, i11);
        parcel.writeParcelable(this.att_video, i11);
        parcel.writeParcelable(this.att_mission, i11);
        parcel.writeParcelable(this.att_linker, i11);
        parcel.writeParcelable(this.att_map_location, i11);
        parcel.writeParcelable(this.att_course_ceyan, i11);
        parcel.writeParcelable(this.att_createSpecialResFile, i11);
        parcel.writeParcelable(this.att_meeting, i11);
        parcel.writeParcelable(this.att_cloudFolder, i11);
        parcel.writeParcelable(this.att_book, i11);
        parcel.writeParcelable(this.att_course_clone, i11);
        parcel.writeParcelable(this.att_micro_course, i11);
        parcel.writeParcelable(this.att_chat_message, i11);
        parcel.writeParcelable(this.att_ClockIn, i11);
        parcel.writeParcelable(this.att_class_qrcode_info, i11);
        parcel.writeParcelable(this.att_schedule, i11);
        parcel.writeParcelable(this.att_shareTeacherScreen, i11);
        parcel.writeParcelable(this.att_topicfolder, i11);
        parcel.writeParcelable(this.att_noticefile, i11);
        parcel.writeParcelable(this.att_datafolder, i11);
        parcel.writeParcelable(this.att_meeting_note, i11);
        parcel.writeParcelable(this.att_noteVideo, i11);
        parcel.writeParcelable(this.att_course_discuss, i11);
        parcel.writeParcelable(this.att_course_video, i11);
        parcel.writeParcelable(this.attOnlineFileBean, i11);
    }

    private boolean compareBook(Attachment attachment) {
        if (Objects.equals(getAtt_book().getBookSSId(), attachment.getAtt_book().getBookSSId())) {
            return true;
        }
        return false;
    }

    private boolean compareBuildSubjectFolder(Attachment attachment) {
        return Objects.equals(getAtt_createSpecialResFile().getContent(), attachment.getAtt_createSpecialResFile().getContent());
    }

    private boolean compareChatCourse(Attachment attachment) {
        if (Objects.equals(getAtt_chat_course().getId(), attachment.getAtt_chat_course().getId())) {
            return true;
        }
        return false;
    }

    private boolean compareChatGroup(Attachment attachment) {
        if (Objects.equals(getAtt_chat_group().getGroupId(), attachment.getAtt_chat_group().getGroupId())) {
            return true;
        }
        return false;
    }

    private boolean compareClassQRCodeInfo(Attachment attachment) {
        if (Objects.equals(getAtt_class_qrcode_info().getClazzId(), attachment.getAtt_class_qrcode_info().getClazzId())) {
            return true;
        }
        return false;
    }

    private boolean compareCloudFile(Attachment attachment) {
        if (!C33960f.m137127c(getAtt_clouddisk().getResid()) && !C33960f.m137127c(attachment.getAtt_clouddisk().getResid()) && Objects.equals(getAtt_clouddisk().getResid(), attachment.getAtt_clouddisk().getResid())) {
            return true;
        }
        if (!C33960f.m137127c(getAtt_clouddisk().getFileId()) && !C33960f.m137127c(attachment.getAtt_clouddisk().getFileId()) && Objects.equals(getAtt_clouddisk().getFileId(), attachment.getAtt_clouddisk().getFileId())) {
            return true;
        }
        return false;
    }

    private boolean compareCloudFolder(Attachment attachment) {
        if (getAtt_cloudFolder().getResid().equals(attachment.getAtt_cloudFolder().getResid())) {
            return true;
        }
        return false;
    }

    private boolean compareCourseCeyan(Attachment attachment) {
        if (getAtt_course_ceyan().getWorkid().equals(attachment.getAtt_course_ceyan().getWorkid())) {
            return true;
        }
        return false;
    }

    private boolean compareGroupResourceFolder(Attachment attachment) {
        if (getAtt_datafolder().getFolderId() == attachment.getAtt_datafolder().getFolderId()) {
            return true;
        }
        return false;
    }

    private boolean compareLinker(Attachment attachment) {
        if (TextUtils.equals(getAtt_linker().getUrl(), attachment.getAtt_linker().getUrl())) {
            return true;
        }
        return false;
    }

    private boolean compareMeeting(Attachment attachment) {
        if (Objects.equals(getAtt_meeting().getMeetingID(), attachment.getAtt_meeting().getMeetingID())) {
            return true;
        }
        return false;
    }

    private boolean compareMeetingNote(Attachment attachment) {
        if (Objects.equals(getAtt_meeting_note().getNoteid(), attachment.getAtt_meeting_note().getNoteid())) {
            return true;
        }
        return false;
    }

    private boolean compareMicroCourse(Attachment attachment) {
        if (Objects.equals(getAtt_micro_course().getUuid(), attachment.getAtt_micro_course().getUuid())) {
            return true;
        }
        return false;
    }

    private boolean compareMission(Attachment attachment) {
        if (Objects.equals(getAtt_mission().getShareUrl(), attachment.getAtt_mission().getShareUrl())) {
            return true;
        }
        return false;
    }

    private boolean compareNoticeFolder(Attachment attachment) {
        if (!C33960f.m137129e(getAtt_noticefile().getUuid()) && Objects.equals(getAtt_noticefile().getUuid(), attachment.getAtt_noticefile().getUuid())) {
            return true;
        }
        return false;
    }

    private boolean compareRemind(Attachment attachment) {
        if (getAtt_remind().getCreatTime() == attachment.getAtt_remind().getCreatTime()) {
            return true;
        }
        return false;
    }

    private boolean compareResource(Attachment attachment) {
        if (Objects.equals(getAtt_resource().getContent(), attachment.getAtt_resource().getContent())) {
            return true;
        }
        return false;
    }

    private boolean compareStudyRoom(Attachment attachment) {
        if (!C33960f.m137127c(getAtt_bookroom().getpUid()) && Objects.equals(getAtt_bookroom().getpUid(), attachment.getAtt_bookroom().getpUid())) {
            return true;
        }
        if (!C33960f.m137127c(getAtt_bookroom().getUid()) && Objects.equals(getAtt_bookroom().getUid(), attachment.getAtt_bookroom().getUid())) {
            return true;
        }
        return false;
    }

    private boolean compareSubject(Attachment attachment) {
        if (attachment.getAtt_subject().getCategory() == 0) {
            if (!Objects.equals(this.att_subject.getSubjectLink(), attachment.getAtt_subject().getSubjectLink())) {
                return false;
            }
            return true;
        }
        if (!Objects.equals(this.att_subject.getTransferKey(), attachment.getAtt_subject().getTransferKey()) && !Objects.equals(this.att_subject.getChapterLink(), attachment.getAtt_subject().getChapterLink())) {
            return false;
        }
        return true;
    }

    private boolean compareTopicFolder(Attachment attachment) {
        if (!C33960f.m137129e(getAtt_topicfolder().getFolder_uuid()) && Objects.equals(getAtt_topicfolder().getFolder_uuid(), attachment.getAtt_topicfolder().getFolder_uuid())) {
            return true;
        }
        return false;
    }

    private boolean compareVideo(Attachment attachment) {
        if (!TextUtils.isEmpty(getAtt_video().getObjectId2())) {
            if (Objects.equals(getAtt_video().getObjectId2(), attachment.getAtt_video().getObjectId2())) {
                return true;
            }
            return false;
        }
        if (!TextUtils.isEmpty(getAtt_video().getObjectId())) {
            if (Objects.equals(getAtt_video().getObjectId(), attachment.getAtt_video().getObjectId())) {
                return true;
            }
            return false;
        }
        if (!C33960f.m137129e(getAtt_video().getFile_path()) && Objects.equals(getAtt_video().getFile_path(), attachment.getAtt_video().getFile_path())) {
            return true;
        }
        return false;
    }

    private boolean compareVideoNote(Attachment attachment) {
        if (!C33960f.m137129e(getAtt_noteVideo().getSubObjectJsonString()) && Objects.equals(getAtt_noteVideo().getSubObjectJsonString(), attachment.att_noteVideo.getSubObjectJsonString())) {
            return true;
        }
        return false;
    }

    private boolean compareVoice(Attachment attachment) {
        if (!C33960f.m137127c(getAtt_voice().getObjectId2())) {
            if (Objects.equals(getAtt_voice().getObjectId2(), attachment.getAtt_voice().getObjectId2())) {
                return true;
            }
            return false;
        }
        if (!C33960f.m137127c(getAtt_voice().getObjectId())) {
            if (Objects.equals(getAtt_voice().getObjectId(), attachment.getAtt_voice().getObjectId())) {
                return true;
            }
            return false;
        }
        if (!C33960f.m137127c(getAtt_voice().getLocal_Path()) && Objects.equals(getAtt_voice().getLocal_Path(), attachment.getAtt_voice().getLocal_Path())) {
            return true;
        }
        return false;
    }

    private boolean compareWifiCard(Attachment attachment) {
        if (Objects.equals(getAtt_ClockIn().getMd5key(), attachment.getAtt_ClockIn().getMd5key())) {
            return true;
        }
        return false;
    }

    public boolean compareTo(Attachment attachment) {
        if (getAttachmentType() != attachment.getAttachmentType()) {
            return false;
        }
        int i11 = this.attachmentType;
        if (i11 != 2) {
            if (i11 != 3) {
                if (i11 != 4) {
                    if (i11 != 6) {
                        if (i11 != 7) {
                            if (i11 != 10) {
                                if (i11 != 11) {
                                    if (i11 != 15) {
                                        if (i11 != 18) {
                                            if (i11 != 34) {
                                                if (i11 != 36) {
                                                    if (i11 != 37) {
                                                        if (i11 != 38) {
                                                            if (i11 != 39) {
                                                                if (i11 != 40) {
                                                                    if (i11 != 41) {
                                                                        if (i11 != 101) {
                                                                            if (i11 != 47) {
                                                                                if (i11 != 48) {
                                                                                    switch (i11) {
                                                                                        case 20:
                                                                                            return compareUserInfo(attachment);
                                                                                        case 21:
                                                                                            return compareCourseInfo(attachment);
                                                                                        case 22:
                                                                                            return compareStudyRoom(attachment);
                                                                                        case 23:
                                                                                            return compareChatGroup(attachment);
                                                                                        default:
                                                                                            switch (i11) {
                                                                                                case 25:
                                                                                                    return compareWebResource(attachment);
                                                                                                case 26:
                                                                                                    return compareVoice(attachment);
                                                                                                case 27:
                                                                                                    return compareRemind(attachment);
                                                                                                default:
                                                                                                    switch (i11) {
                                                                                                        case 29:
                                                                                                            return compareVideo(attachment);
                                                                                                        case 30:
                                                                                                            return compareMission(attachment);
                                                                                                        case 31:
                                                                                                            return compareLinker(attachment);
                                                                                                        default:
                                                                                                            switch (i11) {
                                                                                                                case 43:
                                                                                                                    return compareWifiCard(attachment);
                                                                                                                case 44:
                                                                                                                    return compareClassQRCodeInfo(attachment);
                                                                                                                case 45:
                                                                                                                    return compareScheduleInfo(attachment);
                                                                                                                default:
                                                                                                                    switch (i11) {
                                                                                                                        case 50:
                                                                                                                            return compareMeetingNote(attachment);
                                                                                                                        case 51:
                                                                                                                            return compareVideoNote(attachment);
                                                                                                                        case 52:
                                                                                                                            return compareNoticeFolder(attachment);
                                                                                                                        case 53:
                                                                                                                            return compareCourseDiscuss(attachment);
                                                                                                                        case 54:
                                                                                                                            return compareCourseVideo(attachment);
                                                                                                                        default:
                                                                                                                            String strM31746a = C8280a.m31746a(this);
                                                                                                                            if (strM31746a == null) {
                                                                                                                                return false;
                                                                                                                            }
                                                                                                                            return TextUtils.equals(strM31746a, C8280a.m31746a(attachment));
                                                                                                                    }
                                                                                                            }
                                                                                                    }
                                                                                            }
                                                                                    }
                                                                                }
                                                                                return compareGroupResourceFolder(attachment);
                                                                            }
                                                                            return compareTopicFolder(attachment);
                                                                        }
                                                                        return compareOnlineFile(attachment);
                                                                    }
                                                                    return compareMicroCourse(attachment);
                                                                }
                                                                return compareCourseClone(attachment);
                                                            }
                                                            return compareBook(attachment);
                                                        }
                                                        return compareCloudFolder(attachment);
                                                    }
                                                    return compareBuildSubjectFolder(attachment);
                                                }
                                                return compareMeeting(attachment);
                                            }
                                            return compareCourseCeyan(attachment);
                                        }
                                        return compareCloudFile(attachment);
                                    }
                                    return compareChatCourse(attachment);
                                }
                                return compareResource(attachment);
                            }
                            return compareNoteBook(attachment);
                        }
                        return compareGroup(attachment);
                    }
                    return compareSubject(attachment);
                }
                return compareSubject(attachment);
            }
            return compareSubject(attachment);
        }
        return compareNote(attachment);
    }

    public boolean compareUserInfo(Attachment attachment) {
        if (Objects.equals(getAtt_user().getUid(), attachment.getAtt_user().getUid())) {
            return true;
        }
        return false;
    }
}
