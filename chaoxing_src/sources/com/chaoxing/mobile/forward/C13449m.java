package com.chaoxing.mobile.forward;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import ax.C2815a;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttGroup;
import com.chaoxing.mobile.attachment.bean.CourseCloneJson;
import com.chaoxing.mobile.attachment.bean.ForwardSetting;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.bean.SubjectSettings;
import com.chaoxing.mobile.attachment.model.AppDownLoadObj;
import com.chaoxing.mobile.attachment.model.AttBook;
import com.chaoxing.mobile.attachment.model.AttBuildSubjectFolder;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttClassQRCodeInfo;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFolder;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.attachment.model.AttCourseCloneInfo;
import com.chaoxing.mobile.attachment.model.AttDataFolder;
import com.chaoxing.mobile.attachment.model.AttGroupInfo;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.model.AttNoteBook;
import com.chaoxing.mobile.attachment.model.AttNotice;
import com.chaoxing.mobile.attachment.model.AttNoticeFolder;
import com.chaoxing.mobile.attachment.model.AttRemind;
import com.chaoxing.mobile.attachment.model.AttResource;
import com.chaoxing.mobile.attachment.model.AttStudyRoom;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.attachment.model.AttTopicFolder;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.attachment.model.Att_CourseInfo;
import com.chaoxing.mobile.attachment.model.MeetingNote;
import com.chaoxing.mobile.attachment.model.MicroCourse;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.attachment.model.UserForwordInfo;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ChatMessageBody;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicSubListFragment;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.opencourse.CourseInfoBean;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResLive;
import com.chaoxing.mobile.resource.ResMicroCourse;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResNotice;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p716kf.C35305a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.forward.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13449m {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.m$a */
    public class a extends C2815a<HashMap<String, Object>> {
    }

    /* renamed from: F */
    public static Attachment m51816F() {
        return null;
    }

    /* renamed from: G */
    public static ChatMessageBody m51817G(AlbumItem imageItem) {
        if (imageItem == null || C26117w.m106867s(imageItem.getMediaPath())) {
            return null;
        }
        File file = new File(imageItem.getMediaPath());
        if (!file.isFile()) {
            return null;
        }
        ChatMessageBody chatMessageBody = new ChatMessageBody();
        chatMessageBody.setType(EMMessage.Type.IMAGE);
        EMImageMessageBody eMImageMessageBody = new EMImageMessageBody(file);
        eMImageMessageBody.setSendOriginalImage(imageItem.isUploadOriginal());
        chatMessageBody.setMessageBody(eMImageMessageBody);
        return chatMessageBody;
    }

    /* renamed from: J */
    public static void m51820J(Context context, int forwardMode, SourceData data, ArrayList<Attachment> attachmentList) {
        m51821K(context, forwardMode, data, attachmentList, 0);
    }

    /* renamed from: M */
    public static void m51823M(Context context, SourceData data) {
        m51821K(context, 0, data, null, 0);
    }

    /* renamed from: N */
    public static void m51824N(Context context, SourceData data, int requestCode) {
        m51821K(context, 0, data, null, requestCode);
    }

    /* renamed from: O */
    public static void m51825O(Context context, SourceData data, ArrayList<Attachment> attachmentList, int requestCode, int dynamic_loadType) {
        m51822L(context, 0, data, attachmentList, requestCode, dynamic_loadType);
    }

    /* renamed from: P */
    public static void m51826P(Fragment fragment, int forwardMode, SourceData data, ArrayList<Attachment> attachmentList) {
        m51827Q(fragment, forwardMode, data, attachmentList, 0);
    }

    /* renamed from: R */
    public static void m51828R(Fragment fragment, SourceData data) {
        m51827Q(fragment, 0, data, null, 0);
    }

    /* renamed from: S */
    public static void m51829S(Fragment fragment, SourceData data, int requestCode) {
        m51827Q(fragment, 0, data, null, requestCode);
    }

    /* renamed from: T */
    public static void m51830T(Context context, SourceData data, int dynamic_loadType) {
        m51825O(context, data, null, 0, dynamic_loadType);
    }

    /* renamed from: U */
    public static void m51831U(Context context, SourceData data, int requestCode, int dynamic_loadType) {
        m51825O(context, data, null, requestCode, dynamic_loadType);
    }

    /* renamed from: Y */
    public static String m51835Y(AttCloudDiskFile attCloudDiskFile) throws UnsupportedEncodingException {
        try {
            if (C10355f0.m39511v0(attCloudDiskFile) && C39327a.f143009O) {
                return null;
            }
            String shareUrl = attCloudDiskFile.getShareUrl();
            if (!TextUtils.isEmpty(shareUrl)) {
                return shareUrl;
            }
            String fileId = attCloudDiskFile.getFileId();
            String resid = attCloudDiskFile.getResid();
            if (!C26117w.m106865q(resid)) {
                fileId = resid;
            }
            String name = attCloudDiskFile.getName();
            if (!C26117w.m106867s(name)) {
                name = URLEncoder.encode(name, "utf-8");
            }
            return C35305a.m140491v(fileId, name);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: Z */
    public static String m51836Z(Attachment attachment) {
        if (attachment == null) {
            return null;
        }
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 1) {
            if (attachment.getAtt_topic() == null || C39327a.f143039q) {
                return null;
            }
            return attachment.getAtt_topic().getShareUrl();
        }
        if (attachmentType == 2) {
            if (attachment.getAtt_note() == null) {
                return null;
            }
            return attachment.getAtt_note().getShareUrl();
        }
        if (attachmentType == 3) {
            AttSubject att_subject = attachment.getAtt_subject();
            if (att_subject == null) {
                return null;
            }
            return att_subject.getCategory() == 0 ? att_subject.getSubjectLink() : att_subject.getChapterLink();
        }
        if (attachmentType == 6 || attachmentType == 5 || attachmentType == 4) {
            AttSubject att_subject2 = attachment.getAtt_subject();
            if (att_subject2 != null && att_subject2.getSettings().getLevel() <= 200) {
                return att_subject2.getCategory() == 0 ? att_subject2.getSubjectLink() : att_subject2.getChapterLink();
            }
            return null;
        }
        if (attachmentType == 16) {
            Region att_region = attachment.getAtt_region();
            if (att_region == null) {
                return null;
            }
            return att_region.getAppUrl();
        }
        if (attachmentType == 17) {
            AttCourse att_course = attachment.getAtt_course();
            if (att_course == null) {
                return null;
            }
            return att_course.getKnowledgeUrl();
        }
        if (attachmentType == 8) {
            if (attachment.getAtt_notice() == null) {
                return null;
            }
            return attachment.getAtt_notice().getShareUrl();
        }
        if (attachmentType == 24) {
            if (attachment.getAtt_appdownload() == null) {
                return null;
            }
            return attachment.getAtt_appdownload().getDownloadUrl();
        }
        if (attachmentType == 7) {
            if (attachment.getAtt_group() == null || C39327a.f143039q) {
                return null;
            }
            return attachment.getAtt_group().getShareUrl();
        }
        if (attachmentType == 15) {
            if (attachment.getAtt_chat_course() != null && attachment.getAtt_chat_course().getType() == 4) {
                return m51840b0(attachment);
            }
        } else {
            if (attachmentType == 25) {
                AttWebPage att_web = attachment.getAtt_web();
                if (att_web == null) {
                    return null;
                }
                return att_web.getUrl();
            }
            if (attachmentType == 18) {
                AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
                if (att_clouddisk == null) {
                    return null;
                }
                return m51835Y(att_clouddisk);
            }
            if (attachmentType == 38) {
                return null;
            }
            if (attachmentType == 39) {
                AttBook att_book = attachment.getAtt_book();
                if (att_book == null) {
                    return null;
                }
                return att_book.getBookUrl();
            }
            if (attachmentType == 41) {
                MicroCourse att_micro_course = attachment.getAtt_micro_course();
                if (att_micro_course == null) {
                    return null;
                }
                return att_micro_course.getUrl();
            }
            if (attachmentType == 44) {
                AttClassQRCodeInfo att_class_qrcode_info = attachment.getAtt_class_qrcode_info();
                if (att_class_qrcode_info == null) {
                    return null;
                }
                return att_class_qrcode_info.getUrl();
            }
            if (attachmentType == 50) {
                MeetingNote att_meeting_note = attachment.getAtt_meeting_note();
                if (att_meeting_note.getShareurl() == null) {
                    return null;
                }
                return att_meeting_note.getShareurl();
            }
        }
        return null;
    }

    /* renamed from: b0 */
    public static String m51840b0(Attachment attachment) {
        AttChatCourse att_chat_course;
        LiveParams liveParams;
        if (attachment == null || (att_chat_course = attachment.getAtt_chat_course()) == null || (liveParams = (LiveParams) att_chat_course.getLiveParams(LiveParams.class)) == null) {
            return null;
        }
        String liveId = liveParams.getLiveId();
        return C26117w.m106867s(liveId) ? C21883s.m87111j5(liveParams.getStreamName(), liveParams.getVdoid()) : C21883s.m86936X7(liveId);
    }

    /* renamed from: w */
    public static Attachment m51862w(String jsonData, int sourceType) {
        Region region;
        if (sourceType != 3 && sourceType != 4 && sourceType != 5 && sourceType != 6) {
            if (sourceType != 17) {
                if (sourceType != 16) {
                    return null;
                }
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(jsonData).optJSONObject("content");
                    if (jSONObjectOptJSONObject == null || (region = (Region) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), Region.class)) == null) {
                        return null;
                    }
                    Attachment attachment = new Attachment();
                    attachment.setAttachmentType(sourceType);
                    attachment.setAtt_region(region);
                    return attachment;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return null;
                }
            }
            try {
                JSONObject jSONObject = new JSONObject(jsonData);
                AttCourse attCourse = new AttCourse();
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("content");
                attCourse.setforwardCourse((ForwardSetting) C41243d.m166798a().m107935r(jSONObjectOptJSONObject2.toString(), ForwardSetting.class));
                attCourse.setKnowledgeId(jSONObjectOptJSONObject2.optString(TopicSubListFragment.f55034H2));
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("quoteInfo");
                attCourse.setKnowledgeLabel(jSONObjectOptJSONObject3.optString("transferDescription"));
                attCourse.setKnowledgeLogo(jSONObjectOptJSONObject3.optString("transferLogo"));
                attCourse.setKnowledgeUrl(jSONObjectOptJSONObject3.optString("transferDescriptionLink"));
                attCourse.setKnowledgeContent(jSONObjectOptJSONObject3.optString("transferContent"));
                attCourse.setCourseName(jSONObjectOptJSONObject3.optString("transferTitle"));
                Attachment attachment2 = new Attachment();
                attachment2.setAttachmentType(17);
                attachment2.setAtt_course(attCourse);
                return attachment2;
            } catch (Exception e12) {
                e12.printStackTrace();
                return null;
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject(jsonData);
            String strOptString = jSONObject2.optString("cataid");
            JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject("quoteInfo");
            JSONObject jSONObjectOptJSONObject5 = jSONObject2.optJSONObject("content");
            AttSubject attSubject = new AttSubject();
            attSubject.setUnifiedCateID(strOptString);
            attSubject.setCategory(jSONObjectOptJSONObject4.optInt("transferType"));
            attSubject.setCategoryName(jSONObjectOptJSONObject4.optString("transferTypeTitle"));
            attSubject.setTransferKey(jSONObjectOptJSONObject4.optString("transferKey"));
            attSubject.setAid(jSONObjectOptJSONObject5.optString("aid"));
            attSubject.setSourcePuid(jSONObjectOptJSONObject5.optString("sourcePuid"));
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject5.optJSONArray("imgs");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i11));
                }
                attSubject.setImgs(arrayList);
            }
            if (attSubject.getCategory() == 0) {
                attSubject.setSubjectLogo(jSONObjectOptJSONObject4.optString("transferLogo"));
                attSubject.setSubjectTitle(jSONObjectOptJSONObject4.optString("transferTitle"));
                attSubject.setSubjectDescription(jSONObjectOptJSONObject4.optString("transferDescription"));
                attSubject.setSubjectLink(jSONObjectOptJSONObject4.optString("transferLink"));
            } else if (attSubject.getCategory() == 1) {
                attSubject.setSubjectTitle(jSONObjectOptJSONObject4.optString("transferTitle"));
                attSubject.setSubjectLink(jSONObjectOptJSONObject4.optString("transferLink"));
                attSubject.setChapterLogo(jSONObjectOptJSONObject4.optString("transferLogo"));
                attSubject.setChapterTitle(jSONObjectOptJSONObject4.optString("transferDescription"));
                attSubject.setChapterDescription(jSONObjectOptJSONObject4.optString("transferContent"));
                attSubject.setChapterLink(jSONObjectOptJSONObject4.optString("transferDescriptionLink"));
                attSubject.setTabBarShowFlag(jSONObjectOptJSONObject4.optString("tabBarShowFlag"));
            }
            SubjectSettings subjectSettings = (SubjectSettings) C41243d.m166798a().m107935r(jSONObjectOptJSONObject5.toString(), SubjectSettings.class);
            if (subjectSettings.getUseClientTool() != 0) {
                subjectSettings.setToolbarType(subjectSettings.getUseClientTool());
            }
            attSubject.setSettings(subjectSettings);
            Attachment attachment3 = new Attachment();
            attachment3.setAttachmentType(sourceType);
            attachment3.setAtt_subject(attSubject);
            return attachment3;
        } catch (Exception e13) {
            e13.printStackTrace();
            return null;
        }
    }

    /* renamed from: A */
    public static Attachment m51811A(AttWebPage attWebPage, SourceConfig sourceConfig) {
        String str;
        Attachment attachment = new Attachment();
        AttSubject attSubject = new AttSubject();
        attSubject.setSubjectLink(sourceConfig.getSubjectLink());
        attSubject.setSubjectTitle(sourceConfig.getSubjectTitle());
        attSubject.setSubjectDescription(sourceConfig.getSourceDetail());
        attSubject.setSubjectLogo(sourceConfig.getSubjectLogo());
        attSubject.setChapterLink(attWebPage.getUrl());
        attSubject.setChapterDescription(attWebPage.getTitle());
        attSubject.setChapterLogo(attWebPage.getLogo());
        attSubject.setChapterTitle(attWebPage.getTitle());
        attSubject.setUnifiedCateID(sourceConfig.getCataid());
        if ("100000001".equals(sourceConfig.getCataid())) {
            str = "300000001_" + sourceConfig.getId() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + sourceConfig.getChapterId();
            attachment.setAttachmentType(3);
        } else if ("100000006".equals(sourceConfig.getCataid())) {
            str = "300000006_" + sourceConfig.getId() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + sourceConfig.getChapterId();
            attachment.setAttachmentType(6);
        } else if ("100000005".equals(sourceConfig.getCataid())) {
            str = "300000005_" + sourceConfig.getId() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + sourceConfig.getChapterId();
            attachment.setAttachmentType(4);
        } else {
            str = "";
        }
        attSubject.setTransferKey(str);
        attSubject.setCategory(1);
        SubjectSettings subjectSettings = new SubjectSettings();
        subjectSettings.setSourceConfig(attWebPage.getSourceConfig());
        subjectSettings.setToolbarType(attWebPage.getToolbarType());
        attSubject.setSettings(subjectSettings);
        attachment.setAtt_subject(attSubject);
        return attachment;
    }

    /* renamed from: B */
    public static Attachment m51812B(AttWebPage attWebPage) {
        Attachment attachment = new Attachment();
        attachment.setAtt_web(attWebPage);
        attachment.setAttachmentType(25);
        return attachment;
    }

    /* renamed from: C */
    public static Attachment m51813C(CloudDiskFile1 cloudDiskFile) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(38);
        attachment.setAtt_cloudFolder((AttCloudDiskFolder) C0133a.m637b(C0133a.m642g(cloudDiskFile), AttCloudDiskFolder.class));
        return attachment;
    }

    /* renamed from: D */
    public static Attachment m51814D(Resource resource) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(41);
        attachment.setAtt_micro_course(m51842c0((ResMicroCourse) resource.getContents()));
        return attachment;
    }

    /* renamed from: E */
    public static Attachment m51815E(String subjectJson) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(41);
        if (C26117w.m106867s(subjectJson)) {
            return null;
        }
        try {
            String strOptString = new JSONObject(subjectJson).optString("content");
            if (C26117w.m106867s(strOptString)) {
                return null;
            }
            attachment.setAtt_micro_course((MicroCourse) C41243d.m166798a().m107935r(strOptString, MicroCourse.class));
            return attachment;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return attachment;
        }
    }

    /* renamed from: I */
    public static ChatMessageBody m51819I(SourceData.ContentInfo info) {
        ChatMessageBody chatMessageBody = new ChatMessageBody();
        chatMessageBody.setType(EMMessage.Type.TXT);
        chatMessageBody.setMessageBody(new EMTextMessageBody(info == null ? "" : info.getTextContent()));
        if (info != null) {
            chatMessageBody.setTextMixings(info.getTextMixings());
        }
        return chatMessageBody;
    }

    /* renamed from: K */
    public static void m51821K(Context context, int forwardMode, SourceData data, ArrayList<Attachment> attachmentList, int requestCode) {
        Intent intent = new Intent(context, (Class<?>) ForwardActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(ForwardActivity.f45700A1, data);
        bundle.putInt(ForwardActivity.f45753z1, forwardMode);
        bundle.putParcelableArrayList("attachments", attachmentList);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
            context.startActivity(intent);
        } else if (requestCode != 0) {
            ((Activity) context).startActivityForResult(intent, requestCode);
        } else {
            context.startActivity(intent);
        }
    }

    /* renamed from: L */
    public static void m51822L(Context context, int forwardMode, SourceData data, ArrayList<Attachment> attachmentList, int requestCode, int dynamic_loadType) {
        Intent intent = new Intent(context, (Class<?>) ForwardActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(ForwardActivity.f45700A1, data);
        bundle.putInt(ForwardActivity.f45753z1, forwardMode);
        bundle.putInt("dynamic_loadType", dynamic_loadType);
        bundle.putParcelableArrayList("attachments", attachmentList);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
            context.startActivity(intent);
        } else if (requestCode != 0) {
            ((Activity) context).startActivityForResult(intent, requestCode);
        } else {
            context.startActivity(intent);
        }
    }

    /* renamed from: Q */
    public static void m51827Q(Fragment fragment, int forwardMode, SourceData data, ArrayList<Attachment> attachmentList, int requestCode) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) ForwardActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(ForwardActivity.f45700A1, data);
        bundle.putInt(ForwardActivity.f45753z1, forwardMode);
        bundle.putParcelableArrayList("attachments", attachmentList);
        intent.putExtras(bundle);
        if (requestCode != 0) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            fragment.startActivity(intent);
        }
    }

    /* renamed from: V */
    public static void m51832V(Context context, Course course, CourseQrCode qrCode) {
        if (course == null || qrCode == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(44);
        AttClassQRCodeInfo attClassQRCodeInfo = new AttClassQRCodeInfo();
        attClassQRCodeInfo.setClazzId(qrCode.getId());
        attClassQRCodeInfo.setInvitecode(qrCode.getInvitecode());
        try {
            attClassQRCodeInfo.setUrl(C21883s.m86733J2(URLEncoder.encode(qrCode.getInvitecode(), "UTF-8")));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        attClassQRCodeInfo.setCourseId(course.f23564id);
        attClassQRCodeInfo.setCourseLogo(course.imageurl);
        attClassQRCodeInfo.setCourseName(course.name);
        attClassQRCodeInfo.setCourseTeacher(course.teacherfactor);
        attClassQRCodeInfo.setCourseDescription(course.description);
        sourceData.setAttClassQRCodeInfo(attClassQRCodeInfo);
        m51823M(context, sourceData);
    }

    /* renamed from: W */
    public static void m51833W(Context context, Course course, CourseCloneJson cloneJson, int requestCode) {
        SourceData sourceData = new SourceData();
        AttCourseCloneInfo attCourseCloneInfo = new AttCourseCloneInfo();
        attCourseCloneInfo.setCourseId(course.f23564id);
        attCourseCloneInfo.setCourseName(course.name);
        attCourseCloneInfo.setCourseLogo(course.imageurl);
        attCourseCloneInfo.setCourseTeacher(course.teacherfactor);
        attCourseCloneInfo.setCourseDescription(course.description);
        attCourseCloneInfo.setCloneJson(cloneJson);
        sourceData.setAttCourseCloneInfo(attCourseCloneInfo);
        sourceData.setSourceType(40);
        m51824N(context, sourceData, requestCode);
    }

    /* renamed from: X */
    public static void m51834X(Activity context, String imagePath, String url, int requestCode) {
        ArrayList arrayList = new ArrayList();
        ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
        forwardPictureInfo.setLocalPath(imagePath);
        forwardPictureInfo.setImgUrl(url);
        arrayList.add(forwardPictureInfo);
        SourceData sourceData = new SourceData();
        sourceData.setPictureInfoList(arrayList);
        m51821K(context, 2, sourceData, null, requestCode);
    }

    /* renamed from: a */
    public static Attachment m51837a(Context context, Note note, Account account) {
        if (note instanceof NoteInfo) {
            return m51839b(context, (NoteInfo) note);
        }
        NoteInfo noteInfoConvertFromNote2 = NoteInfo.convertFromNote2(note);
        noteInfoConvertFromNote2.setCreaterId(account.getUid());
        noteInfoConvertFromNote2.setCreaterPuid(account.getPuid());
        noteInfoConvertFromNote2.setCreaterName(account.getName());
        noteInfoConvertFromNote2.setCreaterPic(account.getPic());
        return m51839b(context, noteInfoConvertFromNote2);
    }

    /* renamed from: a0 */
    public static Attachment m51838a0(LiveParams params, String subTitle) {
        AttChatCourse attChatCourse = new AttChatCourse();
        attChatCourse.setDescription((HashMap) C41243d.m166798a().m107936s(C41243d.m166798a().m107913D(params), new a().m2969g()));
        String liveTitle = params.getLiveTitle();
        if (C26117w.m106867s(liveTitle)) {
            attChatCourse.setTitle("直播");
        } else {
            attChatCourse.setTitle(liveTitle);
        }
        if (C26117w.m106867s(subTitle)) {
            subTitle = "";
        }
        attChatCourse.setSubTitle(subTitle);
        attChatCourse.setType(4);
        attChatCourse.setToolbarType(2);
        attChatCourse.setLogo(C33960f.m137137m(params.getTransferLogo()) ? params.getTransferLogo() : C21883s.m86981aa());
        Attachment attachment = new Attachment();
        attachment.setAtt_chat_course(attChatCourse);
        attachment.setAttachmentType(15);
        return attachment;
    }

    /* renamed from: b */
    public static Attachment m51839b(Context context, NoteInfo noteInfo) {
        AttNote attNote = new AttNote();
        int i11 = 0;
        if (C26117w.m106867s(noteInfo.getShareUrl())) {
            noteInfo.setShareUrl(String.format("https://sharewh.chaoxing.com/share/%s?t=3", noteInfo.getCid()));
        }
        attNote.setShareUrl(noteInfo.getShareUrl());
        attNote.setCreatorId(noteInfo.getCreaterId());
        attNote.setCreaterPuid(noteInfo.getCreaterPuid());
        attNote.setCreatorName(noteInfo.getCreaterName());
        attNote.setCreateTime(noteInfo.getUpdateTime());
        attNote.setCreatorAvatar(noteInfo.getCreaterPic());
        attNote.setCid(noteInfo.getCid());
        attNote.setIsRtf(noteInfo.getIsRtf());
        attNote.setExtension(noteInfo.getExtension());
        String title = noteInfo.getTitle();
        if (!C26117w.m106867s(title)) {
            title = title.trim();
        }
        if (title != null && title.length() > 50) {
            try {
                title = C26117w.m106874z(title, 0, title.offsetByCodePoints(0, 45));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        attNote.setTitle(title);
        ContentItems contentItems = new ContentItems(context);
        contentItems.setContentText(noteInfo);
        String txtContentText = contentItems.getTxtContentText();
        if (!C26117w.m106867s(txtContentText)) {
            txtContentText = txtContentText.trim();
        }
        if (txtContentText != null && txtContentText.length() > 50) {
            try {
                txtContentText = C26117w.m106874z(txtContentText, 0, txtContentText.offsetByCodePoints(0, 45));
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        attNote.setContentTxt(txtContentText);
        attNote.setNoteTitle(noteInfo.getNoteTitle(context));
        ArrayList arrayList = new ArrayList();
        ArrayList<NoteImage> imgs = noteInfo.getImgs();
        if (imgs == null || imgs.isEmpty()) {
            imgs = contentItems.getAllNoteImages();
        }
        if (imgs != null) {
            for (NoteImage noteImage : imgs) {
                if (!C26117w.m106865q(noteImage.getImgUrl())) {
                    if (i11 > 8) {
                        break;
                    }
                    i11++;
                    arrayList.add(noteImage.getImgUrl());
                }
            }
            attNote.setImages(arrayList);
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(2);
        attachment.setAtt_note(attNote);
        return attachment;
    }

    /* renamed from: c */
    public static Attachment m51841c(RemindBean remindBean) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(27);
        AttRemind attRemind = new AttRemind();
        attRemind.setHappenTime(remindBean.getHappenTime().longValue());
        attRemind.setRemindContent(remindBean.getRemindContent());
        attRemind.setRemindId(remindBean.getId());
        attRemind.setCreatTime(remindBean.getCreatTime().longValue());
        attRemind.setRemindTime(remindBean.getRemindTime().longValue());
        attachment.setAtt_remind(attRemind);
        return attachment;
    }

    /* renamed from: c0 */
    public static MicroCourse m51842c0(ResMicroCourse resMicroCourse) {
        MicroCourse microCourse = new MicroCourse();
        if (resMicroCourse != null) {
            microCourse.setCover(resMicroCourse.getCover());
            microCourse.setInsertTime(resMicroCourse.getInsertTime());
            microCourse.setPuid(resMicroCourse.getPuid());
            microCourse.setTitle(resMicroCourse.getTitle());
            microCourse.setUrl(resMicroCourse.getUrl());
            microCourse.setUuid(resMicroCourse.getUuid());
        }
        return microCourse;
    }

    /* renamed from: d */
    public static Attachment m51843d(AppDownLoadObj downLoadObj) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(24);
        attachment.setAtt_appdownload(downLoadObj);
        return attachment;
    }

    /* renamed from: e */
    public static Attachment m51844e(AttChatGroup attChatGroup) {
        Attachment attachment = new Attachment();
        attachment.setAtt_chat_group(attChatGroup);
        attachment.setAttachmentType(23);
        return attachment;
    }

    /* renamed from: f */
    public static Attachment m51845f(AttClassQRCodeInfo attClassQRCodeInfo) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(44);
        attachment.setAtt_class_qrcode_info(attClassQRCodeInfo);
        return attachment;
    }

    /* renamed from: g */
    public static Attachment m51846g(AttCourseCloneInfo attCourseCloneInfo) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(40);
        attachment.setAttCourseCloneInfo(attCourseCloneInfo);
        return attachment;
    }

    /* renamed from: h */
    public static Attachment m51847h(AttStudyRoom attStudyRoom) {
        Attachment attachment = new Attachment();
        attachment.setAtt_bookroom(attStudyRoom);
        attachment.setAttachmentType(22);
        return attachment;
    }

    /* renamed from: j */
    public static Attachment m51849j(UserForwordInfo userForwordInfo) {
        Attachment attachment = new Attachment();
        attachment.setAtt_user(userForwordInfo);
        attachment.setAttachmentType(20);
        return attachment;
    }

    /* renamed from: k */
    public static Attachment m51850k(ConversationInfo conversationInfo) {
        Attachment attachment = new Attachment();
        AttChatGroup attChatGroup = new AttChatGroup();
        attChatGroup.setGroupId(conversationInfo.getId());
        attChatGroup.setGroupName(conversationInfo.getTitle());
        attChatGroup.setListPic(new ArrayList<>(conversationInfo.getListPic()));
        attachment.setAtt_chat_group(attChatGroup);
        attachment.setAttachmentType(23);
        return attachment;
    }

    /* renamed from: l */
    public static Attachment m51851l(CloudDiskFile1 cloudFile) {
        AttCloudDiskFile attCloudDiskFile = new AttCloudDiskFile();
        Attachment attachment = new Attachment();
        if (!cloudFile.isIsfile()) {
            attachment.setAtt_cloudFolder((AttCloudDiskFolder) C0133a.m637b(C0133a.m642g(cloudFile), AttCloudDiskFolder.class));
            attachment.setAttachmentType(38);
            return attachment;
        }
        try {
            String name = cloudFile.getName();
            if (!C26117w.m106867s(cloudFile.getSuffix())) {
                attCloudDiskFile.setSuffix(cloudFile.getSuffix());
            } else if (!C26117w.m106867s(name) && name.lastIndexOf(C3734b.f7400h) != -1) {
                attCloudDiskFile.setSuffix(name.substring(name.lastIndexOf(C3734b.f7400h) + 1));
            }
            attCloudDiskFile.setModtime(cloudFile.getUploadDate());
            attCloudDiskFile.setName(cloudFile.getName());
            attCloudDiskFile.setDownPath(cloudFile.getDownUrl());
            if (!C26117w.m106867s(cloudFile.getSize())) {
                attCloudDiskFile.setFileSize(C10849w.m41364a(Double.parseDouble(cloudFile.getSize())));
            }
            attCloudDiskFile.setSize(cloudFile.getSize());
            attCloudDiskFile.setIsfile(cloudFile.isIsfile());
            attCloudDiskFile.setFileId(cloudFile.getObjectId());
            attCloudDiskFile.setObjectId(cloudFile.getObjectId());
            attCloudDiskFile.setThumbnail(cloudFile.getThumbnail());
            attCloudDiskFile.setInfoJsonStr(C41243d.m166798a().m107913D(cloudFile));
            attCloudDiskFile.setPuid(cloudFile.getPuid());
            attCloudDiskFile.setResid(cloudFile.getResid());
            attCloudDiskFile.setPreview(cloudFile.getPreview());
            String parentPath = cloudFile.getParentPath();
            if (!C26117w.m106865q(cloudFile.getObjectId())) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("objectId", cloudFile.getObjectId());
                if (C26117w.m106865q(parentPath) || !parentPath.contains("objectId")) {
                    parentPath = jSONObject.toString();
                }
            }
            attCloudDiskFile.setParentPath(parentPath);
            attCloudDiskFile.setExtinfo(cloudFile.getExtinfo());
            attCloudDiskFile.setDuration(cloudFile.getDuration());
            attCloudDiskFile.setCrc(cloudFile.getCrc());
            attCloudDiskFile.setIsMirror(cloudFile.getIsMirror());
            attCloudDiskFile.setFid(cloudFile.getFid());
            attCloudDiskFile.setMirrorConfig(cloudFile.getMirrorConfig());
            attachment.setAttachmentType(18);
            attachment.setAtt_clouddisk(attCloudDiskFile);
            return attachment;
        } catch (Exception e11) {
            e11.printStackTrace();
            return attachment;
        }
    }

    /* renamed from: m */
    public static Attachment m51852m(Group group) {
        if (group == null) {
            return null;
        }
        AttGroupInfo attGroupInfo = new AttGroupInfo();
        attGroupInfo.setGroupId(group.getId());
        attGroupInfo.setGroupName(group.getName());
        attGroupInfo.setBbsId(group.getBbsid());
        attGroupInfo.setShareUrl(group.getShareUrl());
        if (group.getPhotoList() != null) {
            attGroupInfo.setGroupLogo(group.getPhotoList());
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(group.getLogo_img().getImgUrl());
            attGroupInfo.setGroupLogo(arrayList);
        }
        attGroupInfo.setCreateTime(group.getCreateTime());
        attGroupInfo.setCreatorId(group.getCreaterId());
        attGroupInfo.setCreatorLogo(group.getLogo());
        attGroupInfo.setCreatorName(group.getCreateRealName());
        attGroupInfo.setInviteCode(group.getInviteCode());
        attGroupInfo.setCtype(group.getCtype());
        attGroupInfo.setIntroduce(group.getIntroduce());
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(7);
        attachment.setAtt_group(attGroupInfo);
        return attachment;
    }

    /* renamed from: n */
    public static Attachment m51853n(Topic topic) {
        StringBuilder sb2;
        StringBuilder sb3;
        List<String> photoList;
        Attachment attachment = new Attachment();
        try {
            attachment.setAttachmentType(1);
            AttTopic attTopic = new AttTopic();
            attTopic.setShareUrl(topic.getShareUrl());
            Group group = topic.getGroup();
            if (group == null) {
                group = new Group();
                group.setId("-1");
                group.setBbsid("-1");
            }
            AttGroup attGroup = new AttGroup();
            attGroup.setId(group.getId());
            attGroup.setBbsId(group.getBbsid());
            attGroup.setName(group.getName());
            attTopic.setCreatorPId(topic.getCreate_puid());
            ArrayList arrayList = new ArrayList();
            if (group.getLogo_img() != null) {
                String imgUrl = group.getLogo_img().getImgUrl();
                if (!C26117w.m106865q(imgUrl)) {
                    arrayList.add(imgUrl);
                }
            }
            if (arrayList.isEmpty() && (photoList = group.getPhotoList()) != null && !photoList.isEmpty()) {
                arrayList.addAll(photoList);
            }
            if (!arrayList.isEmpty()) {
                attGroup.setAvatars(arrayList);
            }
            attGroup.setCreatorId(group.getCreaterId());
            attGroup.setCreatorName(group.getCreateRealName());
            attGroup.setCreateTime(group.getCreateTime());
            if (topic.getTopicBody() == null) {
                sb2 = new StringBuilder();
                sb2.append(topic.getUuid());
            } else {
                sb2 = new StringBuilder();
                sb2.append(topic.getTopicBody().getUuid());
            }
            sb2.append("");
            attTopic.setUuid(sb2.toString());
            attTopic.setAtt_group(attGroup);
            if (topic.getTopicBody() == null) {
                sb3 = new StringBuilder();
                sb3.append(topic.getCreaterId());
            } else {
                sb3 = new StringBuilder();
                sb3.append(topic.getTopicBody().getCreaterId());
            }
            sb3.append("");
            attTopic.setCreatorId(sb3.toString());
            attTopic.setCreatorName(topic.getTopicBody() == null ? topic.getCreaterName() : topic.getTopicBody().getCreaterName());
            if (!C26117w.m106865q(topic.getTopicBody() == null ? topic.getPhoto() : topic.getTopicBody().getPhoto())) {
                attTopic.setCreatorAvatar(topic.getTopicBody() == null ? topic.getPhoto() : topic.getTopicBody().getPhoto());
            }
            if (!C26117w.m106865q(topic.getTopicBody() == null ? topic.getCreaterFacility() : topic.getTopicBody().getCreaterFacility())) {
                attTopic.setCreatorOrganization(topic.getTopicBody() == null ? topic.getCreaterFacility() : topic.getTopicBody().getCreaterFacility());
            }
            attTopic.setCreateTime(topic.getTopicBody() == null ? topic.getCreate_time() : topic.getTopicBody().getCreate_time());
            attTopic.setId(topic.getTopicBody() == null ? topic.getId() : topic.getTopicBody().getId());
            attTopic.setReplySign(topic.getReplySign());
            topic.getTopicBody();
            if (!C26117w.m106867s(topic.getTitle())) {
                String title = topic.getTopicBody() == null ? topic.getTitle() : topic.getTopicBody().getTitle();
                if (title != null) {
                    title = title.trim();
                }
                attTopic.setTitle(title);
            }
            topic.getTopicBody();
            if (!C26117w.m106867s(topic.getContent())) {
                String content = topic.getTopicBody() == null ? topic.getContent() : topic.getTopicBody().getText_content();
                if (content != null) {
                    content = content.trim();
                }
                attTopic.setContent(content);
            }
            int i11 = 0;
            if (attTopic.getTitle() != null) {
                String strTrim = attTopic.getTitle().trim();
                if (strTrim.length() > 100) {
                    attTopic.setTitle(strTrim.substring(0, 100));
                }
            }
            if (attTopic.getContent() != null) {
                String strTrim2 = attTopic.getContent().trim();
                if (strTrim2.length() > 100) {
                    attTopic.setContent(strTrim2.substring(0, 100));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            List<TopicImage> content_imgs = topic.getTopicBody() == null ? topic.getContent_imgs() : topic.getTopicBody().getImg_data();
            if (content_imgs != null && !content_imgs.isEmpty()) {
                for (TopicImage topicImage : content_imgs) {
                    if (i11 > 8) {
                        break;
                    }
                    arrayList2.add(topicImage.getImgUrl());
                    i11++;
                }
            }
            if (!arrayList2.isEmpty()) {
                attTopic.setImages(arrayList2);
            }
            attachment.setAtt_topic(attTopic);
            return attachment;
        } catch (Exception e11) {
            e11.printStackTrace();
            return attachment;
        }
    }

    /* renamed from: o */
    public static Attachment m51854o(TopicFolder topicFolder, Group group) {
        if (topicFolder == null || group == null) {
            return null;
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(47);
        AttTopicFolder attTopicFolder = new AttTopicFolder();
        attTopicFolder.setCircleId(topicFolder.getCircleId());
        attTopicFolder.setFolder_uuid(topicFolder.getFolder_uuid());
        attTopicFolder.setName(topicFolder.getName());
        AttGroup attGroup = new AttGroup();
        attGroup.setBbsId(group.getBbsid());
        attGroup.setCreatorId(group.getCreaterId());
        attGroup.setId(group.getId());
        attGroup.setCreateTime(group.getCreateTime());
        attGroup.setName(group.getName());
        attTopicFolder.setGroupInfo(attGroup);
        attachment.setAtt_topicfolder(attTopicFolder);
        return attachment;
    }

    /* renamed from: p */
    public static Attachment m51855p(NoteBook noteBook) {
        if (noteBook == null) {
            return null;
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(10);
        if (C26117w.m106867s(noteBook.getAuthorName()) && !C26117w.m106867s(noteBook.getTag())) {
            try {
                noteBook.setAuthorName(new JSONObject(noteBook.getTag()).optString(C17342n.f61919C, ""));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        attachment.setAtt_notebook(noteBook.getAttNoteBook());
        return attachment;
    }

    /* renamed from: q */
    public static Attachment m51856q(NoticeInfo noticeInfo) {
        AttNotice attNotice = new AttNotice();
        String title = noticeInfo.getTitle();
        if (title != null && title.length() > 200) {
            title = title.substring(0, 200);
        }
        attNotice.setTitle(title);
        String content = noticeInfo.getContent();
        if (content != null && content.length() > 200) {
            content = content.substring(0, 200);
        }
        attNotice.setContent(content);
        attNotice.setCount_all(noticeInfo.getCount_all());
        attNotice.setCount_read(noticeInfo.getCount_read());
        attNotice.setCreaterId(noticeInfo.getCreaterId());
        attNotice.setCreaterPuid(noticeInfo.getCreaterPuid());
        attNotice.setCreaterName(noticeInfo.getCreaterName());
        attNotice.setId(noticeInfo.getId());
        attNotice.setInsertTime(noticeInfo.getInsertTime());
        attNotice.setIsPraise(noticeInfo.getIsPraise());
        attNotice.setIsread(noticeInfo.getIsread());
        attNotice.setLogo(noticeInfo.getLogo());
        attNotice.setPraise_count(noticeInfo.getPraise_count());
        attNotice.setReply_count(noticeInfo.getReply_count());
        attNotice.setSend_sign(noticeInfo.getSend_sign());
        attNotice.setSendTag(noticeInfo.getSendTag());
        attNotice.setToNames(noticeInfo.getToNames());
        attNotice.setTag(noticeInfo.getTag());
        attNotice.setShareUrl(noticeInfo.getShareUrl());
        attNotice.setSourceType(noticeInfo.getSourceType());
        attNotice.setSourceUrl(noticeInfo.getSourceUrl());
        attNotice.setIsProcess(noticeInfo.getIsProcess());
        attNotice.setIdCode(noticeInfo.getIdCode());
        attNotice.setFolderId(noticeInfo.getFolderId());
        attNotice.setLetterMode(noticeInfo.getLetterMode());
        attNotice.setIsRtf(noticeInfo.getIsRtf());
        attNotice.setAllowComments(noticeInfo.getAllowComments());
        if (noticeInfo.getExtendParam() != null) {
            attNotice.setExtendParam(C41243d.m166798a().m107913D(noticeInfo.getExtendParam()));
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(8);
        attachment.setAtt_notice(attNotice);
        return attachment;
    }

    /* renamed from: r */
    public static Attachment m51857r(Folders folders) {
        if (folders == null) {
            return null;
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(52);
        AttNoticeFolder attNoticeFolder = new AttNoticeFolder();
        attNoticeFolder.setFileId(folders.getId());
        attNoticeFolder.setSendFolder(folders.getSendFolder());
        attNoticeFolder.setUuid(folders.getUuid());
        attNoticeFolder.setName(folders.getFolderName());
        attachment.setAtt_noticefile(attNoticeFolder);
        return attachment;
    }

    /* renamed from: s */
    public static Attachment m51858s(CourseInfoBean bean) {
        Attachment attachment = new Attachment();
        Att_CourseInfo att_CourseInfo = new Att_CourseInfo();
        CourseInfoBean.AttachmentBean.AttLessonBean att_lesson = bean.getAttachment().get(0).getAtt_lesson();
        att_CourseInfo.setId(att_lesson.getId());
        att_CourseInfo.setUid(att_lesson.getUid());
        att_CourseInfo.setImageurl(att_lesson.getImageurl());
        att_CourseInfo.setLoginname(att_lesson.getLoginname());
        att_CourseInfo.setName(att_lesson.getName());
        att_CourseInfo.setSurl(att_lesson.getSurl());
        att_CourseInfo.setUname(att_lesson.getUname());
        attachment.setAtt_lesson(att_CourseInfo);
        attachment.setAttachmentType(21);
        return attachment;
    }

    /* renamed from: t */
    public static Attachment m51859t(Resource resource, Group group) {
        if (resource == null || group == null) {
            return null;
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(48);
        AttDataFolder attDataFolder = new AttDataFolder();
        FolderInfo folderInfoM83141a = C21081a0.m83141a(resource);
        attDataFolder.setFolderId((int) folderInfoM83141a.getCfid());
        attDataFolder.setFolderName(folderInfoM83141a.getFolderName());
        attDataFolder.setFolderType(folderInfoM83141a.getFolderType());
        attDataFolder.setShareType(folderInfoM83141a.getShareType());
        attDataFolder.setParentFid(folderInfoM83141a.getPid());
        AttGroup attGroup = new AttGroup();
        attGroup.setName(group.getName());
        attGroup.setBbsId(group.getBbsid());
        attGroup.setId(group.getId());
        attGroup.setCreatorId(group.getCreaterId());
        attGroup.setCreateTime(group.getCreateTime());
        attGroup.setDeptId(group.getDeptId());
        attDataFolder.setGroupInfo(attGroup);
        attachment.setAtt_datafolder(attDataFolder);
        return attachment;
    }

    /* renamed from: v */
    public static Attachment m51861v(Account account, Resource resource) {
        AttBuildSubjectFolder attBuildSubjectFolder = new AttBuildSubjectFolder();
        attBuildSubjectFolder.setContent(resource.getContent());
        attBuildSubjectFolder.setCreatorId(resource.getOwner());
        if (C26117w.m106865q(attBuildSubjectFolder.getCreatorId())) {
            attBuildSubjectFolder.setCreatorId(account.getUid());
        }
        Attachment attachment = new Attachment();
        attachment.setAtt_createSpecialResFile(attBuildSubjectFolder);
        attachment.setAttachmentType(37);
        return attachment;
    }

    /* renamed from: x */
    public static NoteBook m51863x(AttNoteBook attNoteBook) {
        NoteBook noteBook = new NoteBook();
        noteBook.setCid(attNoteBook.getCid());
        noteBook.setPcid(attNoteBook.getPcid());
        noteBook.setIntroduce(attNoteBook.getIntroduce());
        noteBook.setName(attNoteBook.getName());
        noteBook.setTop(attNoteBook.getTop());
        noteBook.setOpenedState(attNoteBook.getOpenedState());
        noteBook.setShowIcon(attNoteBook.isShowIcon());
        noteBook.setCreaterPuid(attNoteBook.getCreaterPuid());
        noteBook.setCategory(attNoteBook.getCategory());
        noteBook.setAuthorName(attNoteBook.getAuthorName());
        noteBook.setLogo(attNoteBook.getLogo());
        return noteBook;
    }

    /* renamed from: H */
    public static ChatMessageBody m51818H(String imgPath) {
        if (C26117w.m106867s(imgPath)) {
            return null;
        }
        File file = new File(imgPath);
        if (!file.isFile()) {
            return null;
        }
        ChatMessageBody chatMessageBody = new ChatMessageBody();
        chatMessageBody.setType(EMMessage.Type.IMAGE);
        EMImageMessageBody eMImageMessageBody = new EMImageMessageBody(file);
        eMImageMessageBody.setSendOriginalImage(true);
        chatMessageBody.setMessageBody(eMImageMessageBody);
        return chatMessageBody;
    }

    /* renamed from: i */
    public static Attachment m51848i(AttWebPage attWebPage) {
        try {
            SourceConfig sourceConfig = attWebPage.getSourceConfig();
            if (sourceConfig != null) {
                if (!"100000001".equals(sourceConfig.getCataid()) && !"100000006".equals(sourceConfig.getCataid()) && !"100000005".equals(sourceConfig.getCataid())) {
                    return m51812B(attWebPage);
                }
                if (!C33960f.m137129e(sourceConfig.getSubjectLink()) && !C33960f.m137129e(sourceConfig.getSubjectTitle())) {
                    return m51811A(attWebPage, sourceConfig);
                }
                return m51812B(attWebPage);
            }
            return m51812B(attWebPage);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: u */
    public static Attachment m51860u(Resource resource, Account account) {
        long j11;
        String cataid = resource.getCataid();
        SubjectSettings subjectSettings = null;
        if (!"100000001".equals(cataid) && !"100000006".equals(cataid)) {
            if ("100000017".equals(cataid)) {
                if (((FolderInfo) C41243d.m166798a().m107935r(resource.getContent(), FolderInfo.class)).getFolderType() == 1) {
                    AttBuildSubjectFolder attBuildSubjectFolder = new AttBuildSubjectFolder();
                    attBuildSubjectFolder.setCreatorId(resource.getOwner());
                    attBuildSubjectFolder.setContent(resource.getContent());
                    Attachment attachment = new Attachment();
                    attachment.setAttachmentType(37);
                    attachment.setAtt_createSpecialResFile(attBuildSubjectFolder);
                    return attachment;
                }
                AttResource attResource = new AttResource();
                attResource.setCreatorId(resource.getOwner());
                attResource.setContent(resource.getContent());
                if (C26117w.m106865q(attResource.getCreatorId())) {
                    attResource.setCreatorId(account.getPuid());
                }
                Attachment attachment2 = new Attachment();
                attachment2.setAttachmentType(11);
                attachment2.setAtt_resource(attResource);
                return attachment2;
            }
            if ("100000018".equals(cataid)) {
                Region region = (Region) ResourceClassBridge.m82675A(resource);
                Attachment attachment3 = new Attachment();
                attachment3.setAttachmentType(16);
                attachment3.setAtt_region(region);
                return attachment3;
            }
            if ("100000019".equals(cataid)) {
                Object objM82675A = ResourceClassBridge.m82675A(resource);
                if (objM82675A instanceof YunPan) {
                    YunPan yunPan = (YunPan) objM82675A;
                    AttCloudDiskFile attCloudDiskFile = new AttCloudDiskFile();
                    attCloudDiskFile.setDownPath(yunPan.getDownPath());
                    attCloudDiskFile.setIsfile(yunPan.isfile());
                    attCloudDiskFile.setModtime(yunPan.getModtime());
                    attCloudDiskFile.setFileSize(C10849w.m41364a(Long.parseLong(yunPan.getSize())));
                    attCloudDiskFile.setSize(yunPan.getSize());
                    attCloudDiskFile.setSuffix(yunPan.getSuffix());
                    attCloudDiskFile.setName(yunPan.getName());
                    attCloudDiskFile.setObjectId(yunPan.getObjectId());
                    attCloudDiskFile.setThumbnail(yunPan.getThumbnail());
                    attCloudDiskFile.setFileId(yunPan.getId());
                    attCloudDiskFile.setAuthor(yunPan.getAuthor());
                    if (C26117w.m106865q(attCloudDiskFile.getAuthor())) {
                        attCloudDiskFile.setAuthor(account.getName());
                    }
                    attCloudDiskFile.setUid(yunPan.getAuthorUID());
                    if (C26117w.m106865q(attCloudDiskFile.getUid())) {
                        attCloudDiskFile.setUid(account.getUid());
                    }
                    attCloudDiskFile.setResid(yunPan.getResid());
                    attCloudDiskFile.setCrc(yunPan.getCrc());
                    attCloudDiskFile.setPuid(yunPan.getPuid());
                    attCloudDiskFile.setIsMirror(yunPan.getIsMirror());
                    attCloudDiskFile.setFid(yunPan.getFid());
                    attCloudDiskFile.setMirrorConfig(yunPan.getMirrorConfig());
                    Attachment attachment4 = new Attachment();
                    attachment4.setAtt_clouddisk(attCloudDiskFile);
                    attachment4.setAttachmentType(18);
                    return attachment4;
                }
            } else if ("100000021".equals(cataid)) {
                Object objM82675A2 = ResourceClassBridge.m82675A(resource);
                if (objM82675A2 instanceof ResNote) {
                    ResNote resNote = (ResNote) objM82675A2;
                    AttNote attNote = new AttNote();
                    attNote.setShareUrl(resNote.getShareUrl());
                    attNote.setCreaterPuid(resNote.getCreaterPuid());
                    attNote.setCreatorId(resNote.getCreaterId());
                    attNote.setCreatorName(resNote.getCreaterName());
                    attNote.setCid(resNote.getCid());
                    attNote.setTitle(resNote.getTitle());
                    attNote.setIsRtf(resNote.getIsRtf());
                    List<String> imgs = resNote.getImgs();
                    if (imgs == null) {
                        imgs = new ArrayList<>();
                    }
                    if (!imgs.isEmpty() && imgs.size() > 5) {
                        attNote.setImages(imgs.subList(0, 5));
                    } else {
                        attNote.setImages(imgs);
                    }
                    attNote.setExtension(resNote.getExtension());
                    Attachment attachment5 = new Attachment();
                    attachment5.setAttachmentType(2);
                    attachment5.setAtt_note(attNote);
                    return attachment5;
                }
            } else {
                if ("100000020".equals(cataid)) {
                    ResTopic resTopic = (ResTopic) ResourceClassBridge.m82675A(resource);
                    Attachment attachment6 = new Attachment();
                    attachment6.setAttachmentType(1);
                    AttTopic attTopic = new AttTopic();
                    attTopic.setShareUrl(resTopic.getShareUrl());
                    Group group = new Group();
                    group.setId(resTopic.getCircleId());
                    group.setBbsid(resTopic.getBbsid());
                    group.setName(resTopic.getCircleName());
                    AttGroup attGroup = new AttGroup();
                    attGroup.setId(group.getId());
                    attGroup.setBbsId(group.getBbsid());
                    attGroup.setName(group.getName());
                    attTopic.setAtt_group(attGroup);
                    attTopic.setCreatorId(resTopic.getCreaterId());
                    attTopic.setCreatorName(resTopic.getCreaterName());
                    if (C26117w.m106865q(resTopic.getId())) {
                        j11 = 0;
                    } else {
                        j11 = Integer.parseInt(resTopic.getId());
                    }
                    attTopic.setId(j11);
                    attTopic.setUuid(resTopic.getUuid());
                    attTopic.setTitle(resTopic.getTitle());
                    attTopic.setUuid(resTopic.getUuid());
                    List<String> imgs2 = resTopic.getImgs();
                    if (imgs2 == null) {
                        imgs2 = new ArrayList<>();
                    }
                    if (!imgs2.isEmpty() && imgs2.size() > 5) {
                        attTopic.setImages(imgs2.subList(0, 5));
                    } else {
                        attTopic.setImages(imgs2);
                    }
                    attachment6.setAtt_topic(attTopic);
                    return attachment6;
                }
                if ("100000015".equals(resource.getCataid())) {
                    String content = resource.getContent();
                    if (C26117w.m106865q(content)) {
                        return null;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(content);
                        AttWebPage attWebPage = new AttWebPage();
                        attWebPage.setUrl(jSONObject.optString("resUrl"));
                        attWebPage.setTitle(jSONObject.optString("resTitle"));
                        attWebPage.setLogo(jSONObject.optString("resLogo"));
                        attWebPage.setToolbarType(jSONObject.optInt("toolbarType", 2));
                        attWebPage.setResType(jSONObject.optInt("resType", 1));
                        String strOptString = jSONObject.optString("sourceConfig");
                        if (!C26117w.m106867s(strOptString)) {
                            attWebPage.setSourceConfig((SourceConfig) C41243d.m166798a().m107935r(strOptString, SourceConfig.class));
                        }
                        return m51848i(attWebPage);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } else {
                    if ("100000028".equals(resource.getCataid())) {
                        if (C26117w.m106865q(resource.getContent())) {
                            return null;
                        }
                        ResNotice resNotice = (ResNotice) ResourceClassBridge.m82675A(resource);
                        Attachment attachment7 = new Attachment();
                        attachment7.setAttachmentType(8);
                        AttNotice attNotice = new AttNotice();
                        attNotice.setId(resNotice.getId());
                        attNotice.setTitle(resNotice.getTitle());
                        attNotice.setLogo(resNotice.getLogo());
                        attNotice.setIdCode(resNotice.getIdCode());
                        attNotice.setCreaterName(resNotice.getCreaterName());
                        if (!C26117w.m106867s(resNotice.getCreaterId())) {
                            attNotice.setCreaterId(Integer.parseInt(resNotice.getCreaterId()));
                        }
                        if (!C26117w.m106867s(resNotice.getCreaterPuid())) {
                            attNotice.setCreaterPuid(Integer.parseInt(resNotice.getCreaterPuid()));
                        }
                        attNotice.setInsertTime(resNotice.getInsertTime());
                        attNotice.setSourceType(resNotice.getSourceType());
                        attNotice.setShareUrl(resNotice.getShareUrl());
                        attachment7.setAtt_notice(attNotice);
                        return attachment7;
                    }
                    if ("100000023".equals(resource.getCataid())) {
                        if (C26117w.m106865q(resource.getContent())) {
                            return null;
                        }
                        NoteBook noteBook = (NoteBook) ResourceClassBridge.m82675A(resource);
                        Attachment attachment8 = new Attachment();
                        attachment8.setAttachmentType(10);
                        attachment8.setAtt_notebook(noteBook.getAttNoteBook());
                        return attachment8;
                    }
                    if ("100000026".equals(resource.getCataid())) {
                        if (C26117w.m106865q(resource.getContent())) {
                            return null;
                        }
                        ResMicroCourse resMicroCourse = (ResMicroCourse) ResourceClassBridge.m82675A(resource);
                        Attachment attachment9 = new Attachment();
                        attachment9.setAttachmentType(41);
                        MicroCourse microCourse = new MicroCourse();
                        microCourse.setCover(resMicroCourse.getCover());
                        microCourse.setPuid(resMicroCourse.getPuid());
                        microCourse.setInsertTime(resMicroCourse.getInsertTime());
                        microCourse.setTitle(resMicroCourse.getTitle());
                        microCourse.setUrl(resMicroCourse.getUrl());
                        microCourse.setUuid(resMicroCourse.getUuid());
                        attachment9.setAtt_micro_course(microCourse);
                        return attachment9;
                    }
                    if (!"100000022".equals(resource.getCataid()) || C26117w.m106865q(resource.getContent())) {
                        return null;
                    }
                    ResLive resLive = (ResLive) ResourceClassBridge.m82675A(resource);
                    LiveParams liveParams = (LiveParams) C0133a.m637b(C0133a.m642g(resLive), LiveParams.class);
                    AttChatCourse attChatCourse = new AttChatCourse();
                    attChatCourse.setLogo(resLive.getLogo());
                    attChatCourse.setSubTitle(resLive.getSubTitle());
                    attChatCourse.setTitle(resLive.getTitle());
                    attChatCourse.setToolbarType(resLive.getToolbarType());
                    attChatCourse.setType(4);
                    attChatCourse.setDescription((HashMap) C41243d.m166798a().m107935r(C41243d.m166798a().m107913D(liveParams), HashMap.class));
                    Attachment attachment10 = new Attachment();
                    attachment10.setAttachmentType(15);
                    attachment10.setAtt_chat_course(attChatCourse);
                    return attachment10;
                }
            }
            return null;
        }
        AppInfo appInfo = (AppInfo) ResourceClassBridge.m82675A(resource);
        String logoUrl = appInfo.getLogoUrl();
        AttSubject attSubject = new AttSubject();
        attSubject.setCategory(0);
        attSubject.setUnifiedCateID(cataid);
        attSubject.setAid(appInfo.getAid());
        attSubject.setSubjectLogo(logoUrl);
        attSubject.setSubjectTitle(appInfo.getName());
        attSubject.setSubjectDescription(appInfo.getAuthor());
        attSubject.setSubjectLink(appInfo.getUrl());
        try {
            subjectSettings = (SubjectSettings) C41243d.m166798a().m107935r(resource.getContent(), SubjectSettings.class);
        } catch (Exception unused) {
        }
        if (subjectSettings == null) {
            subjectSettings = new SubjectSettings();
        }
        subjectSettings.setUseClientTool(appInfo.getUseClientTool());
        subjectSettings.setAid(appInfo.getAid());
        attSubject.setSettings(subjectSettings);
        Attachment attachment11 = new Attachment();
        if ("100000001".equals(cataid)) {
            attachment11.setAttachmentType(3);
        } else if ("100000006".equals(cataid)) {
            attachment11.setAttachmentType(6);
        }
        attachment11.setAtt_subject(attSubject);
        return attachment11;
    }

    /* renamed from: y */
    public static Attachment m51864y(Context context, SourceData sourceData) {
        int sourceType = sourceData.getSourceType();
        if (sourceType == 1) {
            return m51853n(sourceData.getTopic());
        }
        if (sourceType == 7) {
            return m51852m(sourceData.getGroup());
        }
        if (sourceType == 2) {
            if (sourceData.getUser() == null) {
                AccountManager.m97946E().m97969F();
            }
            return m51839b(context, sourceData.getNoteInfo());
        }
        if (sourceType == 10) {
            return m51855p(sourceData.getNoteBook());
        }
        if (sourceType != 3 && sourceType != 4 && sourceType != 6 && sourceType != 5) {
            if (sourceType == 17) {
                return m51862w(sourceData.getCourseJson(), sourceType);
            }
            if (sourceType == 16) {
                return m51862w(sourceData.getSubjectJson(), sourceType);
            }
            if (sourceType == 8) {
                return m51856q(sourceData.getNoticeInfo());
            }
            if (sourceType == 9) {
                return sourceData.getChatAttachment();
            }
            if (sourceType == 11) {
                Account user = sourceData.getUser();
                if (user == null) {
                    user = AccountManager.m97946E().m97969F();
                }
                return m51860u(sourceData.getResource(), user);
            }
            if (sourceType == 18) {
                return m51851l(sourceData.getCloudDiskFile());
            }
            if (sourceType == 20) {
                return m51849j(sourceData.getUserForwordInfo());
            }
            if (sourceType == 21) {
                return m51858s(sourceData.getCourseInfoBean());
            }
            if (sourceType == 23) {
                return m51844e(sourceData.getAttChatGroup());
            }
            if (sourceType == 22) {
                return m51847h(sourceData.getAttStudyRoom());
            }
            if (sourceType == 24) {
                return m51843d(sourceData.getAppDownLoadObj());
            }
            if (sourceType == 25) {
                return m51848i(sourceData.getAttWebPage());
            }
            if (sourceType == 27) {
                return m51841c(sourceData.getReminder());
            }
            if (sourceType == 37) {
                Account user2 = sourceData.getUser();
                if (user2 == null) {
                    user2 = AccountManager.m97946E().m97969F();
                }
                return m51861v(user2, sourceData.getResource());
            }
            if (sourceType == 38) {
                return m51813C(sourceData.getCloudDiskFile());
            }
            if (sourceType == 40) {
                return m51846g(sourceData.getAttCourseCloneInfo());
            }
            if (sourceType == 41) {
                return m51815E(sourceData.getSubjectJson());
            }
            if (sourceType == 43) {
                return sourceData.getChatAttachment();
            }
            if (sourceType == 44) {
                return m51845f(sourceData.getAttClassQRCodeInfo());
            }
            if (sourceType == 45) {
                return sourceData.getChatAttachment();
            }
            if (sourceType == 47) {
                return m51854o(sourceData.getTopicFolder(), sourceData.getGroup());
            }
            if (sourceType == 52) {
                return m51857r(sourceData.getFolders());
            }
            if (sourceType == 48) {
                return m51859t(sourceData.getResource(), sourceData.getGroup());
            }
            return null;
        }
        return m51862w(sourceData.getSubjectJson(), sourceType);
    }

    /* renamed from: z */
    public static Attachment m51865z(String liveJson, String subTitle) {
        if (C26117w.m106865q(liveJson)) {
            return null;
        }
        LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(liveJson, LiveParams.class);
        AttChatCourse attChatCourse = new AttChatCourse();
        attChatCourse.setDescription((HashMap) C41243d.m166798a().m107935r(liveJson, HashMap.class));
        attChatCourse.setLogo("https://live.chaoxing.com/front/mobile/common/images/teachingPlan/live.png");
        attChatCourse.setToolbarType(2);
        String liveTitle = liveParams.getLiveTitle();
        if (C26117w.m106867s(liveTitle)) {
            attChatCourse.setTitle("直播");
        } else {
            attChatCourse.setTitle(liveTitle);
        }
        if (C26117w.m106867s(subTitle)) {
            subTitle = "";
        }
        attChatCourse.setSubTitle(subTitle);
        attChatCourse.setType(4);
        attChatCourse.setStatus(-1);
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(15);
        attachment.setAtt_chat_course(attChatCourse);
        return attachment;
    }
}
