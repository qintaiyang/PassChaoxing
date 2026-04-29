package ne;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.attachment.view.AttachmentMeetingNote;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewAppDownload;
import com.chaoxing.mobile.attachment.view.AttachmentViewBook;
import com.chaoxing.mobile.attachment.view.AttachmentViewBuildSubjectFolder;
import com.chaoxing.mobile.attachment.view.AttachmentViewChatCourse;
import com.chaoxing.mobile.attachment.view.AttachmentViewChatGroup;
import com.chaoxing.mobile.attachment.view.AttachmentViewChatMessage;
import com.chaoxing.mobile.attachment.view.AttachmentViewClassQrcode;
import com.chaoxing.mobile.attachment.view.AttachmentViewCloudFile;
import com.chaoxing.mobile.attachment.view.AttachmentViewCloudFolder;
import com.chaoxing.mobile.attachment.view.AttachmentViewCourse;
import com.chaoxing.mobile.attachment.view.AttachmentViewCourseClone;
import com.chaoxing.mobile.attachment.view.AttachmentViewCourseDiscuss;
import com.chaoxing.mobile.attachment.view.AttachmentViewCourseInfo;
import com.chaoxing.mobile.attachment.view.AttachmentViewCourseVideo;
import com.chaoxing.mobile.attachment.view.AttachmentViewDataFolder;
import com.chaoxing.mobile.attachment.view.AttachmentViewExam;
import com.chaoxing.mobile.attachment.view.AttachmentViewGroup;
import com.chaoxing.mobile.attachment.view.AttachmentViewLive;
import com.chaoxing.mobile.attachment.view.AttachmentViewMapLocation;
import com.chaoxing.mobile.attachment.view.AttachmentViewMeeting;
import com.chaoxing.mobile.attachment.view.AttachmentViewMission;
import com.chaoxing.mobile.attachment.view.AttachmentViewNote;
import com.chaoxing.mobile.attachment.view.AttachmentViewNoteBook;
import com.chaoxing.mobile.attachment.view.AttachmentViewNotice;
import com.chaoxing.mobile.attachment.view.AttachmentViewNoticeFolder;
import com.chaoxing.mobile.attachment.view.AttachmentViewOnlineFile;
import com.chaoxing.mobile.attachment.view.AttachmentViewRedPacket;
import com.chaoxing.mobile.attachment.view.AttachmentViewRemind;
import com.chaoxing.mobile.attachment.view.AttachmentViewSchedule;
import com.chaoxing.mobile.attachment.view.AttachmentViewShareTeacherScreen;
import com.chaoxing.mobile.attachment.view.AttachmentViewStudyRoom;
import com.chaoxing.mobile.attachment.view.AttachmentViewSubject;
import com.chaoxing.mobile.attachment.view.AttachmentViewTopic;
import com.chaoxing.mobile.attachment.view.AttachmentViewTopicFolder;
import com.chaoxing.mobile.attachment.view.AttachmentViewUnsupportedRedPacket;
import com.chaoxing.mobile.attachment.view.AttachmentViewUnsupportedType;
import com.chaoxing.mobile.attachment.view.AttachmentViewUserInfo;
import com.chaoxing.mobile.attachment.view.AttachmentViewWeb;
import com.chaoxing.mobile.attachment.view.AttachmentViewWebGroupPublic;
import com.chaoxing.mobile.attachment.view.AttachmentViewWifiCard;
import com.chaoxing.mobile.attachment.view.ViewAttachmentMicroCourse;
import com.chaoxing.mobile.attachment.view.ViewAttachmentNewLinker;
import com.chaoxing.mobile.attachment.view.ViewAttachmentNewVideo;
import com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice;
import com.chaoxing.mobile.attachment.view.ViewAttachmentNoteVideo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ne.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37915k {
    /* renamed from: a */
    public static AttachmentView m156012a(Context context, Attachment attachment) {
        if (attachment == null) {
            C6335d.m22919d().mo22954v("getAttachmentView error attachment is null");
            return null;
        }
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 3 || attachmentType == 4 || attachmentType == 5 || attachmentType == 6) {
            return new AttachmentViewSubject(context);
        }
        if (attachmentType == 18) {
            return C37916l.m156016d().mo156045k(attachment) ? new ViewAttachmentNewVoice(context) : new AttachmentViewCloudFile(context);
        }
        if (attachmentType == 7) {
            return new AttachmentViewGroup(context);
        }
        if (attachmentType == 22) {
            return new AttachmentViewStudyRoom(context);
        }
        if (attachmentType == 17) {
            return new AttachmentViewCourse(context);
        }
        if (attachmentType == 21) {
            return new AttachmentViewCourseInfo(context);
        }
        if (attachmentType == 24) {
            return new AttachmentViewAppDownload(context);
        }
        if (attachmentType == 20) {
            return new AttachmentViewUserInfo(context);
        }
        if (attachmentType == 1) {
            return new AttachmentViewTopic(context);
        }
        if (attachmentType == 2) {
            return new AttachmentViewNote(context);
        }
        if (attachmentType == 10 || attachmentType == 11) {
            return new AttachmentViewNoteBook(context);
        }
        if (attachmentType == 30) {
            AttMission att_mission = attachment.getAtt_mission();
            return (att_mission == null || att_mission.getAtype() != 17) ? (att_mission == null || att_mission.getAtype() != 37) ? new AttachmentViewMission(context) : new AttachmentViewChatGroup(context) : new AttachmentViewLive(context);
        }
        if (attachmentType == 23) {
            return new AttachmentViewChatGroup(context);
        }
        if (attachmentType == 33) {
            return new AttachmentViewMapLocation(context);
        }
        if (attachmentType == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            return (att_chat_course == null || att_chat_course.getType() != 4) ? new AttachmentViewChatCourse(context) : new AttachmentViewLive(context);
        }
        if (attachmentType == 19) {
            return C37916l.m156016d().mo156038d() ? new AttachmentViewRedPacket(context) : new AttachmentViewUnsupportedRedPacket(context);
        }
        if (attachmentType == 8) {
            return new AttachmentViewNotice(context);
        }
        if (attachmentType == 31) {
            return new ViewAttachmentNewLinker(context);
        }
        if (attachmentType == 26) {
            return new ViewAttachmentNewVoice(context);
        }
        if (attachmentType == 29 || attachmentType == 28) {
            return new ViewAttachmentNewVideo(context);
        }
        if (attachmentType == 27) {
            return new AttachmentViewRemind(context);
        }
        if (attachmentType != 25) {
            return attachmentType == 101 ? new AttachmentViewOnlineFile(context) : attachmentType == 34 ? new AttachmentViewExam(context) : attachmentType == 37 ? new AttachmentViewBuildSubjectFolder(context) : attachmentType == 36 ? new AttachmentViewMeeting(context) : attachmentType == 38 ? new AttachmentViewCloudFolder(context) : attachmentType == 39 ? new AttachmentViewBook(context) : attachmentType == 40 ? new AttachmentViewCourseClone(context) : attachmentType == 41 ? new ViewAttachmentMicroCourse(context) : attachmentType == 43 ? new AttachmentViewWifiCard(context) : attachmentType == 44 ? new AttachmentViewClassQrcode(context) : attachmentType == 45 ? new AttachmentViewSchedule(context) : attachmentType == 42 ? new AttachmentViewChatMessage(context) : attachmentType == 46 ? new AttachmentViewShareTeacherScreen(context) : attachmentType == 47 ? new AttachmentViewTopicFolder(context) : attachmentType == 52 ? new AttachmentViewNoticeFolder(context) : attachmentType == 48 ? new AttachmentViewDataFolder(context) : attachmentType == 50 ? new AttachmentMeetingNote(context) : attachmentType == 51 ? new ViewAttachmentNoteVideo(context) : attachmentType == 53 ? new AttachmentViewCourseDiscuss(context) : attachmentType == 54 ? new AttachmentViewCourseVideo(context) : new AttachmentViewUnsupportedType(context);
        }
        AttWebPage att_web = attachment.getAtt_web();
        return (att_web == null || att_web.getType() != 1) ? new AttachmentViewWeb(context) : new AttachmentViewWebGroupPublic(context);
    }
}
