package com.chaoxing.mobile.group;

import android.content.Context;
import android.content.res.Resources;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttGroup;
import com.chaoxing.mobile.attachment.bean.ForwardSetting;
import com.chaoxing.mobile.attachment.bean.SubjectSettings;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.attachment.model.AttGroupInfo;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.model.AttNotice;
import com.chaoxing.mobile.attachment.model.AttResource;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.p230ui.TopicSubListFragment;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14130c {
    /* renamed from: b */
    public static List<Attachment> m54306b(Group groupInfo) {
        if (groupInfo == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        AttGroupInfo attGroupInfo = new AttGroupInfo();
        attGroupInfo.setGroupId(groupInfo.getId());
        attGroupInfo.setGroupName(groupInfo.getName());
        attGroupInfo.setBbsId(groupInfo.getBbsid());
        attGroupInfo.setShareUrl(null);
        if (groupInfo.getPhotoList() == null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(groupInfo.getLogo_img().getLitimg());
            attGroupInfo.setGroupLogo(arrayList2);
        } else {
            attGroupInfo.setGroupLogo(groupInfo.getPhotoList());
        }
        attGroupInfo.setCreateTime(groupInfo.getCreateTime());
        attGroupInfo.setCreatorId(groupInfo.getCreaterId());
        attGroupInfo.setCreatorLogo(groupInfo.getLogo());
        attGroupInfo.setCreatorName(groupInfo.getCreateRealName());
        attGroupInfo.setInviteCode(groupInfo.getInviteCode());
        attGroupInfo.setCtype(groupInfo.getCtype());
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(7);
        attachment.setAtt_group(attGroupInfo);
        arrayList.add(attachment);
        return arrayList;
    }

    /* renamed from: c */
    public static List<Attachment> m54307c(Context context, Note note) {
        return m54308d(context, note, false);
    }

    /* renamed from: g */
    public static List<Attachment> m54311g(Context context, NoteInfo noteInfo) {
        return m54312h(context, noteInfo, false);
    }

    /* renamed from: k */
    public static List<Attachment> m54315k(Context context, Resource resource) throws Resources.NotFoundException, NumberFormatException {
        double d11;
        if (resource == null) {
            return null;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C8207R.dimen.resource_image_size_width);
        String cataid = resource.getCataid();
        ArrayList arrayList = new ArrayList();
        Attachment attachment = new Attachment();
        if ("100000001".equals(cataid) || "100000006".equals(cataid)) {
            AppInfo appInfo = (AppInfo) ResourceClassBridge.m82675A(resource);
            if (appInfo == null) {
                return null;
            }
            AttSubject attSubject = new AttSubject();
            attSubject.setSubjectLogo(appInfo.getLogoUrl().replace("{WIDTH}", "" + dimensionPixelSize).replace("{HEIGHT}", "" + dimensionPixelSize));
            attSubject.setUnifiedCateID(cataid);
            attSubject.setAid(appInfo.getAid());
            attSubject.setSubjectTitle(appInfo.getName());
            attSubject.setSubjectDescription(appInfo.getAuthor());
            attSubject.setSubjectLink(appInfo.getUrl());
            SubjectSettings subjectSettings = new SubjectSettings();
            subjectSettings.setUseClientTool(appInfo.getUseClientTool());
            subjectSettings.setAid(appInfo.getAid());
            attSubject.setSettings(subjectSettings);
            if ("100000001".equals(cataid)) {
                attachment.setAttachmentType(3);
            } else if ("100000006".equals(cataid)) {
                attachment.setAttachmentType(6);
            }
            attachment.setAtt_subject(attSubject);
        } else if ("100000017".equals(cataid)) {
            AttResource attResource = new AttResource();
            attResource.setContent(resource.getContent());
            attResource.setCreatorId(resource.getOwner());
            attachment.setAtt_resource(attResource);
            attachment.setAttachmentType(11);
        } else if ("100000019".equals(cataid)) {
            Object objM82675A = ResourceClassBridge.m82675A(resource);
            if (objM82675A instanceof YunPan) {
                YunPan yunPan = (YunPan) objM82675A;
                AttCloudDiskFile attCloudDiskFile = new AttCloudDiskFile();
                attCloudDiskFile.setDownPath(yunPan.getDownPath());
                attCloudDiskFile.setIsfile(yunPan.isfile());
                attCloudDiskFile.setModtime(yunPan.getModtime());
                try {
                    d11 = Double.parseDouble(yunPan.getSize());
                } catch (Exception e11) {
                    e11.printStackTrace();
                    d11 = 0.0d;
                }
                attCloudDiskFile.setFileSize(C10849w.m41364a(d11));
                attCloudDiskFile.setSize(yunPan.getSize());
                attCloudDiskFile.setSuffix(yunPan.getSuffix());
                attCloudDiskFile.setName(yunPan.getName());
                attCloudDiskFile.setFileId(yunPan.getId());
                attCloudDiskFile.setResid(yunPan.getResid());
                attCloudDiskFile.setCrc(yunPan.getCrc());
                if (C26117w.m106865q(yunPan.getAuthor())) {
                    attCloudDiskFile.setAuthor(AccountManager.m97946E().m97969F().getName());
                } else {
                    attCloudDiskFile.setAuthor(yunPan.getAuthor());
                }
                if (C26117w.m106865q(yunPan.getAuthorUID())) {
                    attCloudDiskFile.setUid(AccountManager.m97946E().m97969F().getUid());
                } else {
                    attCloudDiskFile.setUid(yunPan.getAuthorUID());
                }
                attCloudDiskFile.setParentPath(yunPan.getParentPath());
                attCloudDiskFile.setPuid(yunPan.getPuid());
                attCloudDiskFile.setCrc(yunPan.getCrc());
                attachment.setAtt_clouddisk(attCloudDiskFile);
                attachment.setAttachmentType(18);
            }
        }
        arrayList.add(attachment);
        return arrayList;
    }

    /* renamed from: n */
    public static NoteInfo m54318n(Attachment attachment) {
        if (attachment == null || attachment.getAttachmentType() != 2 || attachment.getAtt_note() == null) {
            return null;
        }
        AttNote att_note = attachment.getAtt_note();
        NoteInfo noteInfo = new NoteInfo();
        noteInfo.setCid(att_note.getCid());
        noteInfo.setCreaterName(att_note.getCreatorName());
        noteInfo.setCid(att_note.getCid());
        noteInfo.setTitle(att_note.getTitle());
        noteInfo.setContent(att_note.getContentTxt());
        noteInfo.setUpdateTime(att_note.getCreateTime());
        noteInfo.setCreaterPic(att_note.getCreatorAvatar());
        return noteInfo;
    }

    /* renamed from: d */
    public static List<Attachment> m54308d(Context context, Note note, boolean newCard) {
        if (note instanceof NoteInfo) {
            return m54311g(context, (NoteInfo) note);
        }
        NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(note);
        noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
        noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
        noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
        noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
        return m54312h(context, noteInfoConvertFromNote, newCard);
    }

    /* renamed from: e */
    public static Attachment m54309e(NoteBook noteBook) {
        if (noteBook == null) {
            return null;
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(10);
        attachment.setAtt_notebook(noteBook.getAttNoteBook());
        return attachment;
    }

    /* renamed from: f */
    public static List<Attachment> m54310f(Context context, NoteBook noteBook) {
        if (noteBook == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(10);
        attachment.setAtt_notebook(noteBook.getAttNoteBook());
        arrayList.add(attachment);
        return arrayList;
    }

    /* renamed from: h */
    public static List<Attachment> m54312h(Context context, NoteInfo noteInfo, boolean newCard) {
        if (noteInfo == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Attachment attachmentM51839b = C13449m.m51839b(context, noteInfo);
        if (attachmentM51839b != null) {
            arrayList.add(attachmentM51839b);
        }
        return arrayList;
    }

    /* renamed from: i */
    public static List<Attachment> m54313i(Context context, NoticeInfo noticeInfo) {
        if (noticeInfo == null) {
            return null;
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(8);
        AttNotice attNotice = new AttNotice();
        attNotice.setTitle(noticeInfo.getTitle());
        String content = noticeInfo.getContent();
        if (!C26117w.m106867s(content) && content.length() > 35) {
            content = content.substring(0, 33);
        }
        attNotice.setContent(content);
        attNotice.setTag(noticeInfo.getTag());
        List<TopicImage> imgs = noticeInfo.getImgs();
        if (imgs != null && !imgs.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(C41243d.m166798a().m107913D(imgs.get(0)));
            attNotice.setImgs(arrayList);
        }
        attNotice.setSourceType(noticeInfo.getSourceType());
        attNotice.setShareUrl(noticeInfo.getShareUrl());
        attNotice.setLogo(noticeInfo.getLogo());
        attNotice.setCreaterName(noticeInfo.getCreaterName());
        attNotice.setId(noticeInfo.getId());
        attachment.setAtt_notice(attNotice);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(attachment);
        return arrayList2;
    }

    /* renamed from: j */
    public static List<Attachment> m54314j(int from, String forwardJson) {
        Region region;
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(forwardJson)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(forwardJson).optJSONObject("content");
                if (jSONObjectOptJSONObject != null && (region = (Region) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), Region.class)) != null) {
                    Attachment attachment = new Attachment();
                    attachment.setAttachmentType(from);
                    attachment.setAtt_region(region);
                    arrayList.add(attachment);
                    return arrayList;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: m */
    public static List<Attachment> m54317m(Topic topic) {
        List<String> photoList;
        if (topic == null) {
            return null;
        }
        if (topic.getAttachment() != null && !topic.getAttachment().isEmpty()) {
            return (ArrayList) topic.getAttachment();
        }
        AttGroup attGroup = new AttGroup();
        Group group = topic.getGroup();
        attGroup.setId(group.getId());
        attGroup.setBbsId(group.getBbsid());
        attGroup.setName(group.getName());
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
        AttTopic attTopic = new AttTopic();
        attTopic.setAtt_group(attGroup);
        attTopic.setCreatorId(topic.getTopicBody().getCreaterId() + "");
        attTopic.setCreatorName(topic.getTopicBody().getCreaterName());
        if (!C26117w.m106865q(topic.getTopicBody().getPhoto())) {
            attTopic.setCreatorAvatar(topic.getTopicBody().getPhoto());
        }
        if (!C26117w.m106865q(topic.getTopicBody().getCreaterFacility())) {
            attTopic.setCreatorOrganization(topic.getTopicBody().getCreaterFacility());
        }
        attTopic.setCreateTime(topic.getTopicBody().getCreate_time());
        attTopic.setId(topic.getTopicBody().getId());
        if (!C26117w.m106867s(topic.getTitle())) {
            attTopic.setTitle(topic.getTopicBody().getTitle());
        }
        if (!C26117w.m106867s(topic.getContent())) {
            attTopic.setContent(topic.getTopicBody().getText_content());
        }
        ArrayList arrayList2 = new ArrayList();
        List<TopicImage> img_data = topic.getTopicBody().getImg_data();
        if (img_data != null && !img_data.isEmpty()) {
            Iterator<TopicImage> it = img_data.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().getImgUrl());
            }
        }
        if (!arrayList2.isEmpty()) {
            attTopic.setImages(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(1);
        attachment.setAtt_topic(attTopic);
        arrayList3.add(attachment);
        return arrayList3;
    }

    /* renamed from: a */
    public static List<Attachment> m54305a(String courseInfo) {
        if (C26117w.m106865q(courseInfo)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(courseInfo);
            AttCourse attCourse = new AttCourse();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
            attCourse.setforwardCourse((ForwardSetting) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), ForwardSetting.class));
            attCourse.setKnowledgeId(jSONObjectOptJSONObject.optString(TopicSubListFragment.f55034H2));
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("quoteInfo");
            attCourse.setKnowledgeLabel(jSONObjectOptJSONObject2.optString("transferDescription"));
            attCourse.setKnowledgeLogo(jSONObjectOptJSONObject2.optString("transferLogo"));
            attCourse.setKnowledgeUrl(jSONObjectOptJSONObject2.optString("transferDescriptionLink"));
            attCourse.setKnowledgeContent(jSONObjectOptJSONObject2.optString("transferContent"));
            attCourse.setCourseName(jSONObjectOptJSONObject2.optString("transferTitle"));
            Attachment attachment = new Attachment();
            attachment.setAttachmentType(17);
            attachment.setAtt_course(attCourse);
            arrayList.add(attachment);
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: l */
    public static List<Attachment> m54316l(int from, String subjectInfoStr) {
        AttSubject attSubject;
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (C26117w.m106865q(subjectInfoStr)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(subjectInfoStr);
            String strOptString = jSONObject.optString("cataid");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("quoteInfo");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("content");
            attSubject = new AttSubject();
            attSubject.setUnifiedCateID(strOptString);
            attSubject.setCategory(jSONObjectOptJSONObject.optInt("transferType"));
            attSubject.setCategoryName(jSONObjectOptJSONObject.optString("transferTypeTitle"));
            if (attSubject.getCategory() == 0) {
                attSubject.setSubjectLogo(jSONObjectOptJSONObject.optString("transferLogo"));
                attSubject.setSubjectTitle(jSONObjectOptJSONObject.optString("transferTitle"));
                attSubject.setSubjectDescription(jSONObjectOptJSONObject.optString("transferDescription"));
                attSubject.setSubjectLink(jSONObjectOptJSONObject.optString("transferLink"));
            } else if (attSubject.getCategory() == 1) {
                attSubject.setSubjectTitle(jSONObjectOptJSONObject.optString("transferTitle"));
                attSubject.setSubjectLink(jSONObjectOptJSONObject.optString("transferLink"));
                attSubject.setChapterLogo(jSONObjectOptJSONObject.optString("transferLogo"));
                attSubject.setChapterTitle(jSONObjectOptJSONObject.optString("transferDescription"));
                attSubject.setChapterDescription(jSONObjectOptJSONObject.optString("transferContent"));
                attSubject.setChapterLink(jSONObjectOptJSONObject.optString("transferDescriptionLink"));
                attSubject.setTabBarShowFlag(jSONObjectOptJSONObject.optString("tabBarShowFlag"));
            }
            attSubject.setSettings((SubjectSettings) C41243d.m166798a().m107935r(jSONObjectOptJSONObject2.toString(), SubjectSettings.class));
            arrayList = new ArrayList();
        } catch (Exception e11) {
            e = e11;
        }
        try {
            Attachment attachment = new Attachment();
            attachment.setAttachmentType(from);
            attachment.setAtt_subject(attSubject);
            arrayList.add(attachment);
            return arrayList;
        } catch (Exception e12) {
            e = e12;
            arrayList2 = arrayList;
            e.printStackTrace();
            return arrayList2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: o */
    public static String m54319o(Attachment attachment) {
        switch (attachment.getAttachmentType()) {
            case 1:
                if (attachment.getAtt_topic() != null) {
                    break;
                }
                break;
            case 2:
                if (attachment.getAtt_note() != null) {
                    break;
                }
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                if (attachment.getAtt_subject() != null) {
                    break;
                }
                break;
            case 7:
                if (attachment.getAtt_group() != null) {
                    break;
                }
                break;
            case 8:
                if (attachment.getAtt_notice() != null) {
                    break;
                }
                break;
            case 10:
                if (attachment.getAtt_notebook() != null) {
                    break;
                }
                break;
            case 15:
                if (attachment.getAtt_chat_course() != null) {
                    break;
                }
                break;
            case 16:
                if (attachment.getAtt_region() != null) {
                    break;
                }
                break;
            case 17:
                if (attachment.getAtt_course() != null) {
                    break;
                }
                break;
            case 18:
                if (attachment.getAtt_clouddisk() != null) {
                    break;
                }
                break;
            case 19:
                if (attachment.getAtt_red_packet() != null) {
                    break;
                }
                break;
            case 20:
                if (attachment.getAtt_user() != null) {
                    break;
                }
                break;
            case 21:
                if (attachment.getAtt_lesson() != null) {
                    break;
                }
                break;
            case 22:
                attachment.getAtt_bookroom();
                break;
            case 23:
                if (attachment.getAtt_chat_group() != null) {
                    break;
                }
                break;
            case 24:
                if (attachment.getAtt_appdownload() != null) {
                    break;
                }
                break;
            case 25:
                if (attachment.getAtt_web() != null) {
                    break;
                }
                break;
            case 26:
                if (attachment.getAtt_voice() != null && attachment.getAtt_voice().getTitleEdited() == 1) {
                    break;
                }
                break;
            case 27:
                if (attachment.getAtt_remind() != null) {
                    break;
                }
                break;
            case 29:
                attachment.getAtt_video();
                break;
            case 30:
                if (attachment.getAtt_mission() != null) {
                    break;
                }
                break;
            case 31:
                if (attachment.getAtt_linker() != null) {
                    break;
                }
                break;
            case 33:
                attachment.getAtt_map_location();
                break;
            case 34:
                if (attachment.getAtt_course_ceyan() != null) {
                    break;
                }
                break;
            case 36:
                attachment.getAtt_meeting();
                break;
            case 37:
                if (attachment.getAtt_createSpecialResFile() != null) {
                    break;
                }
                break;
            case 38:
                if (attachment.getAtt_cloudFolder() != null) {
                    break;
                }
                break;
            case 39:
                if (attachment.getAtt_book() != null) {
                    break;
                }
                break;
            case 40:
                attachment.getAttCourseCloneInfo();
                break;
            case 41:
                if (attachment.getAtt_micro_course() != null) {
                    break;
                }
                break;
            case 42:
                if (attachment.getAtt_chat_message() != null) {
                    break;
                }
                break;
            case 43:
                if (attachment.getAtt_ClockIn() != null) {
                    break;
                }
                break;
            case 44:
                attachment.getAtt_class_qrcode_info();
                break;
            case 45:
                if (attachment.getAtt_schedule() != null) {
                    break;
                }
                break;
            case 46:
                if (attachment.getAtt_shareTeacherScreen() != null) {
                    break;
                }
                break;
            case 47:
                if (attachment.getAtt_topicfolder() != null) {
                    break;
                }
                break;
            case 48:
                if (attachment.getAtt_datafolder() != null) {
                    break;
                }
                break;
            case 50:
                if (attachment.getAtt_meeting_note() != null) {
                    break;
                }
                break;
            case 51:
                attachment.getAtt_noteVideo();
                break;
            case 52:
                if (attachment.getAtt_noticefile() != null) {
                    attachment.getAtt_noticefile().getName();
                    break;
                }
                break;
            case 53:
                if (attachment.getAtt_course_discuss() != null) {
                    attachment.getAtt_course_discuss().getTitle();
                    break;
                }
                break;
        }
        return "";
    }
}
