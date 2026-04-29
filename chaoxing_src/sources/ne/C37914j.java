package ne;

import ae.C0133a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttCourseDiscuss;
import com.chaoxing.mobile.attachment.bean.AttCourseVideo;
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
import com.google.gson.Gson;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ne.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37914j {
    /* renamed from: a */
    public static Attachment m156009a(String str) {
        try {
            return m156010b(new JSONObject(str));
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static Attachment m156010b(JSONObject jSONObject) {
        Attachment attachment;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CardInfo cardInfo = null;
        try {
            Attachment attachment2 = new Attachment();
            try {
                attachment2.setAttachmentType(jSONObject.optInt("attachmentType"));
                attachment2.setCid(jSONObject.optString("cid"));
                Gson gsonM639d = C0133a.m639d();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("att_subject");
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("cardInfo");
                if (jSONObjectOptJSONObject2 != null) {
                    cardInfo = (CardInfo) gsonM639d.m107935r(jSONObjectOptJSONObject2.toString(), CardInfo.class);
                }
                if (jSONObjectOptJSONObject != null) {
                    attachment2.setAtt_subject((AttSubject) gsonM639d.m107935r(jSONObjectOptJSONObject.toString(), AttSubject.class));
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("att_topic");
                if (jSONObjectOptJSONObject3 != null) {
                    attachment2.setAtt_topic((AttTopic) gsonM639d.m107935r(jSONObjectOptJSONObject3.toString(), AttTopic.class));
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("att_note");
                if (jSONObjectOptJSONObject4 != null) {
                    attachment2.setAtt_note((AttNote) gsonM639d.m107935r(jSONObjectOptJSONObject4.toString(), AttNote.class));
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("att_chat_course");
                if (jSONObjectOptJSONObject5 != null) {
                    attachment2.setAtt_chat_course((AttChatCourse) gsonM639d.m107935r(jSONObjectOptJSONObject5.toString(), AttChatCourse.class));
                }
                JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("att_notice");
                if (jSONObjectOptJSONObject6 != null) {
                    attachment2.setAtt_notice((AttNotice) gsonM639d.m107935r(jSONObjectOptJSONObject6.toString(), AttNotice.class));
                }
                JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("att_notebook");
                if (jSONObjectOptJSONObject7 != null) {
                    attachment2.setAtt_notebook((AttNoteBook) gsonM639d.m107935r(jSONObjectOptJSONObject7.toString(), AttNoteBook.class));
                }
                JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("att_resource");
                if (jSONObjectOptJSONObject8 != null) {
                    attachment2.setAtt_resource((AttResource) gsonM639d.m107935r(jSONObjectOptJSONObject8.toString(), AttResource.class));
                }
                JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("att_region");
                if (jSONObjectOptJSONObject9 != null) {
                    attachment2.setAtt_region((Region) gsonM639d.m107935r(jSONObjectOptJSONObject9.toString(), Region.class));
                }
                JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("att_course");
                if (jSONObjectOptJSONObject10 != null) {
                    attachment2.setAtt_course((AttCourse) gsonM639d.m107935r(jSONObjectOptJSONObject10.toString(), AttCourse.class));
                }
                JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("att_clouddisk");
                if (jSONObjectOptJSONObject11 != null) {
                    attachment2.setAtt_clouddisk((AttCloudDiskFile) gsonM639d.m107935r(jSONObjectOptJSONObject11.toString(), AttCloudDiskFile.class));
                }
                JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject("att_group");
                if (jSONObjectOptJSONObject12 != null) {
                    attachment2.setAtt_group((AttGroupInfo) gsonM639d.m107935r(jSONObjectOptJSONObject12.toString(), AttGroupInfo.class));
                }
                JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("att_red_packet");
                if (jSONObjectOptJSONObject13 != null) {
                    attachment2.setAtt_red_packet((AttRedPacket) gsonM639d.m107935r(jSONObjectOptJSONObject13.toString(), AttRedPacket.class));
                }
                JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("att_user");
                if (jSONObjectOptJSONObject14 != null) {
                    attachment2.setAtt_user((UserForwordInfo) gsonM639d.m107935r(jSONObjectOptJSONObject14.toString(), UserForwordInfo.class));
                }
                JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject("att_lesson");
                if (jSONObjectOptJSONObject15 != null) {
                    attachment2.setAtt_lesson((Att_CourseInfo) gsonM639d.m107935r(jSONObjectOptJSONObject15.toString(), Att_CourseInfo.class));
                }
                JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("att_chat_group");
                if (jSONObjectOptJSONObject16 != null) {
                    attachment2.setAtt_chat_group((AttChatGroup) gsonM639d.m107935r(jSONObjectOptJSONObject16.toString(), AttChatGroup.class));
                }
                JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("att_bookroom");
                if (jSONObjectOptJSONObject17 != null) {
                    attachment2.setAtt_bookroom((AttStudyRoom) gsonM639d.m107935r(jSONObjectOptJSONObject17.toString(), AttStudyRoom.class));
                }
                JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("att_appdownload");
                if (jSONObjectOptJSONObject18 != null) {
                    attachment2.setAtt_appdownload((AppDownLoadObj) gsonM639d.m107935r(jSONObjectOptJSONObject18.toString(), AppDownLoadObj.class));
                }
                JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("att_web");
                if (jSONObjectOptJSONObject19 != null) {
                    attachment2.setAtt_web((AttWebPage) gsonM639d.m107935r(jSONObjectOptJSONObject19.toString(), AttWebPage.class));
                }
                JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("att_voice");
                if (jSONObjectOptJSONObject20 != null) {
                    attachment2.setAtt_voice((AttVoice) gsonM639d.m107935r(jSONObjectOptJSONObject20.toString(), AttVoice.class));
                }
                JSONObject jSONObjectOptJSONObject21 = jSONObject.optJSONObject("att_remind");
                if (jSONObjectOptJSONObject21 != null) {
                    attachment2.setAtt_remind((AttRemind) gsonM639d.m107935r(jSONObjectOptJSONObject21.toString(), AttRemind.class));
                }
                JSONObject jSONObjectOptJSONObject22 = jSONObject.optJSONObject("att_video");
                if (jSONObjectOptJSONObject22 != null) {
                    attachment2.setAtt_video((AttVideo) gsonM639d.m107935r(jSONObjectOptJSONObject22.toString(), AttVideo.class));
                }
                JSONObject jSONObjectOptJSONObject23 = jSONObject.optJSONObject("att_mission");
                if (jSONObjectOptJSONObject23 != null) {
                    attachment2.setAtt_mission((AttMission) gsonM639d.m107935r(jSONObjectOptJSONObject23.toString(), AttMission.class));
                }
                JSONObject jSONObjectOptJSONObject24 = jSONObject.optJSONObject("att_linker");
                if (jSONObjectOptJSONObject24 != null) {
                    attachment2.setAtt_linker((AttLinker) gsonM639d.m107935r(jSONObjectOptJSONObject24.toString(), AttLinker.class));
                }
                JSONObject jSONObjectOptJSONObject25 = jSONObject.optJSONObject("att_map_location");
                if (jSONObjectOptJSONObject25 != null) {
                    attachment2.setAtt_map_location((AttMapLocation) gsonM639d.m107935r(jSONObjectOptJSONObject25.toString(), AttMapLocation.class));
                }
                JSONObject jSONObjectOptJSONObject26 = jSONObject.optJSONObject("att_course_ceyan");
                if (jSONObjectOptJSONObject26 != null) {
                    attachment2.setAtt_course_ceyan((AttCourseCeyan) gsonM639d.m107935r(jSONObjectOptJSONObject26.toString(), AttCourseCeyan.class));
                }
                JSONObject jSONObjectOptJSONObject27 = jSONObject.optJSONObject("att_createSpecialResFile");
                if (jSONObjectOptJSONObject27 != null) {
                    attachment2.setAtt_createSpecialResFile((AttBuildSubjectFolder) gsonM639d.m107935r(jSONObjectOptJSONObject27.toString(), AttBuildSubjectFolder.class));
                }
                JSONObject jSONObjectOptJSONObject28 = jSONObject.optJSONObject("att_meeting");
                if (jSONObjectOptJSONObject28 != null) {
                    attachment2.setAtt_meeting((AttMeeting) gsonM639d.m107935r(jSONObjectOptJSONObject28.toString(), AttMeeting.class));
                }
                JSONObject jSONObjectOptJSONObject29 = jSONObject.optJSONObject("att_cloudFolder");
                if (jSONObjectOptJSONObject29 != null) {
                    attachment2.setAtt_cloudFolder((AttCloudDiskFolder) gsonM639d.m107935r(jSONObjectOptJSONObject29.toString(), AttCloudDiskFolder.class));
                }
                JSONObject jSONObjectOptJSONObject30 = jSONObject.optJSONObject("att_book");
                if (jSONObjectOptJSONObject30 != null) {
                    attachment2.setAtt_book((AttBook) gsonM639d.m107935r(jSONObjectOptJSONObject30.toString(), AttBook.class));
                }
                JSONObject jSONObjectOptJSONObject31 = jSONObject.optJSONObject("att_course_clone");
                if (jSONObjectOptJSONObject31 != null) {
                    attachment2.setAttCourseCloneInfo((AttCourseCloneInfo) gsonM639d.m107935r(jSONObjectOptJSONObject31.toString(), AttCourseCloneInfo.class));
                }
                JSONObject jSONObjectOptJSONObject32 = jSONObject.optJSONObject("att_micro_course");
                if (jSONObjectOptJSONObject32 != null) {
                    attachment2.setAtt_micro_course((MicroCourse) gsonM639d.m107935r(jSONObjectOptJSONObject32.toString(), MicroCourse.class));
                }
                JSONObject jSONObjectOptJSONObject33 = jSONObject.optJSONObject("att_chat_message");
                if (jSONObjectOptJSONObject33 != null) {
                    attachment2.setAtt_chat_message((AttChatMessage) gsonM639d.m107935r(jSONObjectOptJSONObject33.toString(), AttChatMessage.class));
                }
                JSONObject jSONObjectOptJSONObject34 = jSONObject.optJSONObject("att_ClockIn");
                if (jSONObjectOptJSONObject34 != null) {
                    attachment2.setAtt_ClockIn((AttWifiCard) gsonM639d.m107935r(jSONObjectOptJSONObject34.toString(), AttWifiCard.class));
                }
                JSONObject jSONObjectOptJSONObject35 = jSONObject.optJSONObject("att_class_qrcode_info");
                if (jSONObjectOptJSONObject35 != null) {
                    attachment2.setAtt_class_qrcode_info((AttClassQRCodeInfo) gsonM639d.m107935r(jSONObjectOptJSONObject35.toString(), AttClassQRCodeInfo.class));
                }
                JSONObject jSONObjectOptJSONObject36 = jSONObject.optJSONObject("att_schedule");
                if (jSONObjectOptJSONObject36 != null) {
                    attachment2.setAtt_schedule((AttScheduleInfo) gsonM639d.m107935r(jSONObjectOptJSONObject36.toString(), AttScheduleInfo.class));
                }
                JSONObject jSONObjectOptJSONObject37 = jSONObject.optJSONObject("att_shareTeacherScreen");
                if (jSONObjectOptJSONObject37 != null) {
                    attachment2.setAtt_shareTeacherScreen((AttShareTeacherScreen) gsonM639d.m107935r(jSONObjectOptJSONObject37.toString(), AttShareTeacherScreen.class));
                }
                JSONObject jSONObjectOptJSONObject38 = jSONObject.optJSONObject("att_topicfolder");
                if (jSONObjectOptJSONObject38 != null) {
                    attachment2.setAtt_topicfolder((AttTopicFolder) gsonM639d.m107935r(jSONObjectOptJSONObject38.toString(), AttTopicFolder.class));
                }
                JSONObject jSONObjectOptJSONObject39 = jSONObject.optJSONObject("att_noticefile");
                if (jSONObjectOptJSONObject39 != null) {
                    attachment2.setAtt_noticefile((AttNoticeFolder) gsonM639d.m107935r(jSONObjectOptJSONObject39.toString(), AttNoticeFolder.class));
                }
                JSONObject jSONObjectOptJSONObject40 = jSONObject.optJSONObject("att_datafolder");
                if (jSONObjectOptJSONObject40 != null) {
                    attachment2.setAtt_datafolder((AttDataFolder) gsonM639d.m107935r(jSONObjectOptJSONObject40.toString(), AttDataFolder.class));
                }
                JSONObject jSONObjectOptJSONObject41 = jSONObject.optJSONObject("att_meeting_note");
                if (jSONObjectOptJSONObject41 != null) {
                    MeetingNote meetingNote = (MeetingNote) gsonM639d.m107935r(jSONObjectOptJSONObject41.toString(), MeetingNote.class);
                    attachment2.setCardInfo(cardInfo);
                    attachment2.setAtt_meeting_note(meetingNote);
                }
                JSONObject jSONObjectOptJSONObject42 = jSONObject.optJSONObject("att_noteVideo");
                if (jSONObjectOptJSONObject42 != null) {
                    AttNoteVideo attNoteVideo = (AttNoteVideo) gsonM639d.m107935r(jSONObjectOptJSONObject42.toString(), AttNoteVideo.class);
                    attachment2.setCardInfo(cardInfo);
                    attachment2.setAtt_noteVideo(attNoteVideo);
                }
                JSONObject jSONObjectOptJSONObject43 = jSONObject.optJSONObject("att_course_discuss");
                if (jSONObjectOptJSONObject43 != null) {
                    AttCourseDiscuss attCourseDiscuss = (AttCourseDiscuss) gsonM639d.m107935r(jSONObjectOptJSONObject43.toString(), AttCourseDiscuss.class);
                    attachment2.setCardInfo(cardInfo);
                    attachment2.setAtt_course_discuss(attCourseDiscuss);
                }
                JSONObject jSONObjectOptJSONObject44 = jSONObject.optJSONObject("att_course_video");
                attachment = attachment2;
                if (jSONObjectOptJSONObject44 != null) {
                    AttCourseVideo attCourseVideo = (AttCourseVideo) gsonM639d.m107935r(jSONObjectOptJSONObject44.toString(), AttCourseVideo.class);
                    attachment2.setCardInfo(cardInfo);
                    attachment2.setAtt_course_video(attCourseVideo);
                    attachment = attachment2;
                }
            } catch (Exception e11) {
                e = e11;
                cardInfo = attachment2;
                e.printStackTrace();
                attachment = cardInfo;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C6335d.m22919d().mo22905d("Attachment", "解析时间：" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
                return attachment;
            }
        } catch (Exception e12) {
            e = e12;
        }
        long jCurrentTimeMillis22 = System.currentTimeMillis();
        C6335d.m22919d().mo22905d("Attachment", "解析时间：" + (jCurrentTimeMillis22 - jCurrentTimeMillis));
        return attachment;
    }

    /* renamed from: c */
    public static ArrayList<Attachment> m156011c(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<Attachment> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                Attachment attachmentM156010b = m156010b(jSONArray.getJSONObject(i11));
                if (attachmentM156010b != null) {
                    arrayList.add(attachmentM156010b);
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C6335d.m22919d().mo22905d("Attachment", "解析全部附件时间：" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
        return arrayList;
    }
}
