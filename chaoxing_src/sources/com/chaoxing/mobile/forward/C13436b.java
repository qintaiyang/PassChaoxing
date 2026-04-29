package com.chaoxing.mobile.forward;

import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.SubjectSettings;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttGroupInfo;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.live.RequestLiveParamsActivity;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResNotice;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.FormBody;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p584ft.C33154n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.forward.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13436b {

    /* renamed from: a */
    public static final String f46164a = "1";

    /* renamed from: b */
    public static final String f46165b = "4";

    /* renamed from: c */
    public static final String f46166c = "5";

    /* renamed from: d */
    public static final String f46167d = "6";

    /* renamed from: e */
    public static final String f46168e = "type";

    /* renamed from: f */
    public static final String f46169f = "relationId";

    /* renamed from: g */
    public static final String f46170g = "puid";

    /* renamed from: h */
    public static final String f46171h = "uname";

    /* renamed from: i */
    public static final String f46172i = "title";

    /* renamed from: j */
    public static final String f46173j = "content";

    /* renamed from: k */
    public static final String f46174k = "cpuid";

    /* renamed from: l */
    public static final String f46175l = "attachment";

    /* renamed from: m */
    public static C13436b f46176m;

    /* renamed from: f */
    public boolean m51768f(Resource resource) {
        if (resource == null) {
            return false;
        }
        String cataid = resource.getCataid();
        if (!"100000020".equals(cataid) && !"100000001".equals(cataid) && !"100000021".equals(cataid) && !"100000019".equals(cataid) && !"100000015".equals(cataid) && !"100000017".equals(cataid)) {
            "100000006".equals(cataid);
        }
        return false;
    }

    /* renamed from: g */
    public static C13436b m51763g() {
        if (f46176m == null) {
            synchronized (C13436b.class) {
                try {
                    if (f46176m == null) {
                        f46176m = new C13436b();
                    }
                } finally {
                }
            }
        }
        return f46176m;
    }

    /* renamed from: a */
    public Resource m51764a(CloudDiskFile1 cloudDiskFile, Account account) {
        if (cloudDiskFile == null) {
            return null;
        }
        if (account == null) {
            account = AccountManager.m97946E().m97969F();
        }
        Resource resource = new Resource();
        resource.setCataid("100000019");
        resource.setCataName("云盘");
        YunPan yunPanM39478f = C10355f0.m39478f(cloudDiskFile);
        resource.setContent(C41243d.m166798a().m107913D(yunPanM39478f));
        resource.setId(yunPanM39478f.getId());
        resource.setKey(yunPanM39478f.getId());
        resource.setOwner(account.getUid());
        resource.setUnitId(account.getUid());
        return resource;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x03cf A[Catch: Exception -> 0x0273, TryCatch #1 {Exception -> 0x0273, blocks: (B:86:0x0246, B:92:0x0280, B:95:0x02b7, B:96:0x02ea, B:98:0x02f9, B:100:0x031b, B:102:0x0329, B:119:0x040a, B:121:0x0418, B:126:0x0435, B:101:0x0322, B:104:0x0342, B:106:0x034b, B:108:0x0355, B:111:0x0365, B:113:0x036b, B:115:0x038b, B:116:0x0392, B:118:0x03f5, B:117:0x03cf), top: B:134:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0418 A[Catch: Exception -> 0x0273, TryCatch #1 {Exception -> 0x0273, blocks: (B:86:0x0246, B:92:0x0280, B:95:0x02b7, B:96:0x02ea, B:98:0x02f9, B:100:0x031b, B:102:0x0329, B:119:0x040a, B:121:0x0418, B:126:0x0435, B:101:0x0322, B:104:0x0342, B:106:0x034b, B:108:0x0355, B:111:0x0365, B:113:0x036b, B:115:0x038b, B:116:0x0392, B:118:0x03f5, B:117:0x03cf), top: B:134:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0199 A[Catch: Exception -> 0x0093, TryCatch #2 {Exception -> 0x0093, blocks: (B:21:0x0065, B:23:0x006b, B:28:0x009b, B:30:0x00a1, B:33:0x00bb, B:35:0x00c5, B:38:0x00dc, B:39:0x00e1, B:41:0x00e7, B:43:0x0106, B:65:0x0199, B:69:0x01c0, B:49:0x0115, B:51:0x011b, B:53:0x0126, B:55:0x0130, B:56:0x0145, B:58:0x0162, B:60:0x0176, B:62:0x018e, B:59:0x0172, B:72:0x01c8, B:74:0x01ce, B:77:0x01e8, B:79:0x01f3, B:82:0x023a, B:84:0x0240), top: B:135:0x0063 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RequestBody m51765b(Account currentUser, SourceData sourceData, ForwardParams params) {
        AttSubject attSubject;
        String otherConfig;
        int iOptInt;
        Resource resource;
        JSONObject jSONObject;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        List<Attachment> attachmentList = params.getAttachmentList();
        if (attachmentList == null || attachmentList.size() != 1 || sourceData == null || params.getForwardMode() == 2) {
            return null;
        }
        Attachment attachment = attachmentList.get(0);
        int attachmentType = attachment.getAttachmentType();
        FormBody.Builder builder = new FormBody.Builder();
        String str = "0";
        try {
            if (attachmentType == 3 || attachmentType == 4 || attachmentType == 5 || attachmentType == 6) {
                AttSubject att_subject = attachment.getAtt_subject();
                Resource resource2 = new Resource();
                if (att_subject.getCategory() == 0) {
                    resource2.setCataid(att_subject.getUnifiedCateID());
                    resource2.setKey(att_subject.getAid());
                    attSubject = att_subject;
                    resource2.setContent(C41243d.m166798a().m107913D(attSubject.getSettings()));
                    if (attachmentType == 3) {
                        builder.add("type", "6");
                    } else {
                        builder.add("type", attSubject.getUnifiedCateID());
                    }
                    builder.add(f46169f, attSubject.getAid());
                    builder.add("title", attSubject.getSubjectTitle());
                    builder.add("content", attSubject.getSubjectDescription());
                } else {
                    attSubject = att_subject;
                    if (attSubject.getCategory() == 1) {
                        String[] strArrSplit = !C26117w.m106865q(attSubject.getTransferKey()) ? attSubject.getTransferKey().split("_") : null;
                        if (strArrSplit != null) {
                            String[] strArr = strArrSplit;
                            if (strArrSplit.length > 1) {
                                ResWeb resWeb = new ResWeb();
                                resWeb.setResLogo(attSubject.getChapterLogo());
                                resWeb.setResTitle(attSubject.getChapterTitle());
                                resWeb.setResUrl(attSubject.getChapterLink());
                                SubjectSettings settings = attSubject.getSettings();
                                if (settings != null) {
                                    resWeb.setSourceConfig(settings.getSourceConfig());
                                }
                                resWeb.set_source_(strArr[0]);
                                resWeb.setResUid(attSubject.getTransferKey());
                                resWeb.setToolbarType(2);
                                resWeb.setSummary(attSubject.getChapterDescription());
                                resWeb.setImgs(attSubject.getImgs());
                                resource2.setKey(attSubject.getTransferKey());
                                resource2.setCataid("100000015");
                                resource2.setContent(C41243d.m166798a().m107913D(resWeb));
                                builder.add(f46169f, attSubject.getTransferKey());
                            } else {
                                resource2.setCataid(attSubject.getUnifiedCateID());
                                resource2.setKey(attSubject.getAid());
                                resource2.setContent(C41243d.m166798a().m107913D(attSubject.getSettings()));
                                builder.add(f46169f, attSubject.getAid());
                            }
                            builder.add("type", attSubject.getUnifiedCateID());
                            builder.add("title", attSubject.getChapterTitle());
                            builder.add("content", attSubject.getChapterDescription());
                        }
                    }
                    otherConfig = attSubject.getSettings().getOtherConfig();
                    if (C26117w.m106865q(otherConfig)) {
                        JSONObject jSONObject2 = new JSONObject(otherConfig);
                        iOptInt = jSONObject2.optInt("authorPuid");
                        String strOptString2 = jSONObject2.optString("author");
                        if (!C26117w.m106865q(strOptString2)) {
                            str = strOptString2;
                        }
                    } else {
                        iOptInt = 0;
                    }
                    builder.add("puid", iOptInt + "");
                    builder.add(f46171h, str);
                    builder.add(f46174k, currentUser.getPuid());
                    builder.add("attachment", C41243d.m166798a().m107913D(resource2));
                }
                otherConfig = attSubject.getSettings().getOtherConfig();
                if (C26117w.m106865q(otherConfig)) {
                }
                builder.add("puid", iOptInt + "");
                builder.add(f46171h, str);
                builder.add(f46174k, currentUser.getPuid());
                builder.add("attachment", C41243d.m166798a().m107913D(resource2));
            } else {
                try {
                    if (attachmentType == 1) {
                        AttTopic att_topic = attachment.getAtt_topic();
                        if (att_topic != null) {
                            builder.add("type", "1");
                            builder.add(f46169f, att_topic.getId() + "");
                            builder.add(f46174k, currentUser.getPuid());
                            builder.add("puid", "");
                        }
                    } else if (attachmentType == 2) {
                        AttNote att_note = attachment.getAtt_note();
                        if (att_note != null) {
                            builder.add("type", "4");
                            builder.add(f46169f, att_note.getCid());
                            builder.add(f46174k, currentUser.getPuid());
                        }
                    } else if (attachmentType == 25) {
                        if (C26117w.m106865q(sourceData.getResWebJson())) {
                            ResWeb resWeb2 = new ResWeb();
                            AttWebPage att_web = attachment.getAtt_web();
                            if (att_web != null && !C26117w.m106865q(att_web.getUrl())) {
                                resWeb2.setResTitle(att_web.getTitle());
                                resWeb2.setResUrl(att_web.getUrl());
                                resWeb2.setToolbarType(att_web.getToolbarType());
                            }
                            Resource resource3 = new Resource();
                            resource3.setCataid("100000015");
                            String resUrl = resWeb2.getResUrl();
                            resource3.setKey(resUrl.lastIndexOf("/") == resUrl.length() + (-1) ? C33154n.m134641f(resUrl.substring(0, resUrl.length() - 1)) : C33154n.m134641f(resUrl));
                            resource3.setContent(C41243d.m166798a().m107913D(resWeb2));
                            if (!C26117w.m106865q(resWeb2.getResTitle())) {
                                builder.add("title", resWeb2.getResTitle());
                            }
                            resource = resource3;
                        } else {
                            try {
                                jSONObject = new JSONObject(sourceData.getResWebJson());
                                strOptString = jSONObject.optString("cataid");
                            } catch (JSONException e11) {
                                e = e11;
                                resource = null;
                            }
                            if (!C26117w.m106852d(strOptString, "100000015")) {
                                return null;
                            }
                            resource = new Resource();
                            try {
                                jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
                            } catch (JSONException e12) {
                                e = e12;
                                e.printStackTrace();
                                if (resource != null) {
                                }
                                return builder.build();
                            }
                            if (jSONObjectOptJSONObject != null) {
                                ResWeb resWeb3 = ResWeb.parse(jSONObjectOptJSONObject.toString());
                                resource.setCataid(strOptString);
                                resource.setKey(resWeb3.getResUid());
                                resource.setContent(jSONObjectOptJSONObject.toString());
                                String author = resWeb3.getSourceConfig() != null ? resWeb3.getSourceConfig().getAuthor() : "0";
                                if (resource != null) {
                                    builder.add("type", "100000015");
                                    builder.add(f46169f, resource.getKey());
                                    builder.add("attachment", C41243d.m166798a().m107913D(resource));
                                    builder.add(f46174k, currentUser.getPuid());
                                    builder.add("puid", "0");
                                    if (!C26117w.m106865q(author)) {
                                        str = author;
                                    }
                                    builder.add(f46171h, str);
                                }
                            }
                        }
                        if (resource != null) {
                        }
                    } else if (attachmentType == 7) {
                        AttGroupInfo att_group = attachment.getAtt_group();
                        if (att_group != null) {
                            builder.add("type", "5");
                            builder.add(f46169f, att_group.getGroupId());
                            builder.add(f46174k, currentUser.getPuid());
                        }
                    } else if (attachmentType == 15) {
                        AttChatCourse att_chat_course = attachment.getAtt_chat_course();
                        if (att_chat_course.getType() == 4) {
                            Resource resource4 = new Resource();
                            String str2 = (String) att_chat_course.getDescription().get(RequestLiveParamsActivity.f59278b);
                            resource4.setKey(str2);
                            resource4.setCataid("100000022");
                            resource4.setContent(C41243d.m166798a().m107913D(att_chat_course));
                            builder.add("type", "100000022");
                            builder.add(f46169f, str2);
                            builder.add("title", att_chat_course.getTitle());
                            builder.add("attachment", C41243d.m166798a().m107913D(resource4));
                            builder.add(f46174k, currentUser.getPuid());
                        }
                    } else if (attachmentType == 18) {
                        CloudDiskFile1 cloudDiskFile = sourceData.getCloudDiskFile();
                        if (cloudDiskFile != null) {
                            Resource resourceM51764a = m51764a(cloudDiskFile, sourceData.getUser());
                            builder.add("type", resourceM51764a.getCataid());
                            builder.add("title", cloudDiskFile.getName());
                            builder.add(f46169f, cloudDiskFile.getObjectId());
                            builder.add("attachment", C41243d.m166798a().m107913D(resourceM51764a));
                            builder.add(f46174k, currentUser.getPuid());
                        }
                    } else if (attachmentType == 11) {
                        Resource resource5 = sourceData.getResource();
                        builder.add("type", resource5.getCataid());
                        builder.add(f46169f, resource5.getKey());
                        builder.add("title", ((FolderInfo) resource5.getContents()).getFolderName());
                        builder.add("attachment", C41243d.m166798a().m107913D(resource5));
                        builder.add(f46174k, currentUser.getPuid());
                    } else if (attachmentType == 37) {
                        Resource resource6 = sourceData.getResource();
                        builder.add("type", resource6.getCataid());
                        builder.add(f46169f, resource6.getKey());
                        builder.add("title", ((FolderInfo) resource6.getContents()).getFolderName());
                        builder.add("attachment", C41243d.m166798a().m107913D(resource6));
                        builder.add(f46174k, currentUser.getPuid());
                    }
                } catch (Exception e13) {
                    e = e13;
                    e.printStackTrace();
                    return builder.build();
                }
            }
        } catch (Exception e14) {
            e = e14;
        }
        return builder.build();
    }

    /* renamed from: h */
    public Resource m51769h(Note noteInfo) {
        String strM107913D;
        if (noteInfo == null) {
            return null;
        }
        ResNote resNote = new ResNote();
        resNote.setCreaterId(AccountManager.m97946E().m97969F().getPuid());
        resNote.setCreaterName(AccountManager.m97946E().m97969F().getUname());
        resNote.setCid(noteInfo.getCid());
        ArrayList<NoteImage> imgs = noteInfo.getImgs();
        ArrayList arrayList = new ArrayList();
        if (imgs != null) {
            Iterator<NoteImage> it = imgs.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getLitimg());
            }
        }
        if (arrayList.size() > 5) {
            resNote.setImgs(arrayList.subList(0, 5));
        } else {
            resNote.setImgs(arrayList);
        }
        String noteTitle = noteInfo.getNoteTitle(C8104e.m30969l().m30979m());
        if (C26117w.m106865q(noteTitle)) {
            noteTitle = "未命名笔记";
        }
        resNote.setTitle(noteTitle);
        resNote.setShareUrl(noteInfo.getShareUrl());
        resNote.setExtension(noteInfo.getExtension());
        Resource resource = new Resource();
        resource.setKey(noteInfo.getCid());
        resource.setCataid("100000021");
        try {
            strM107913D = C41243d.m166798a().m107913D(resNote);
        } catch (Exception unused) {
            strM107913D = "";
        }
        resource.setContent(strM107913D);
        return resource;
    }

    /* renamed from: i */
    public Resource m51770i(NoticeInfo noticeInfo) {
        ResNotice resNotice = new ResNotice();
        resNotice.setCreaterId(noticeInfo.getCreaterId() + "");
        resNotice.setCreaterName(noticeInfo.getCreaterName());
        resNotice.setCreaterPuid(noticeInfo.getCreaterPuid() + "");
        resNotice.setId(noticeInfo.getId());
        String title = noticeInfo.getTitle();
        if (C26117w.m106865q(title)) {
            title = ForwardHeader.m51625Q(noticeInfo.getContent());
        }
        if (C26117w.m106865q(title) && C26117w.m106865q(noticeInfo.getContent())) {
            title = "未命名通知";
        }
        resNotice.setTitle(title);
        resNotice.setIdCode(noticeInfo.getIdCode());
        resNotice.setLogo(noticeInfo.getLogo());
        resNotice.setInsertTime(noticeInfo.getInsertTime());
        resNotice.setSourceType(noticeInfo.getSourceType());
        resNotice.setShareUrl(noticeInfo.getShareUrl());
        Resource resource = new Resource();
        resource.setKey(noticeInfo.getId() + "");
        resource.setCataid("100000028");
        resource.setContent(C41243d.m166798a().m107913D(resNotice));
        return resource;
    }

    /* renamed from: e */
    public static String m51762e(String title) {
        if (!C26117w.m106865q(title)) {
            if (title.length() > 80) {
                return title.substring(0, 80);
            }
            return title;
        }
        return null;
    }

    /* renamed from: c */
    public Resource m51766c(SourceData sourceData, ForwardParams params) {
        return ForwardHeader.m51623O(sourceData, params);
    }

    /* renamed from: d */
    public List<Resource> m51767d(SourceData sourceData, ForwardParams params) {
        Resource resourceM51630z;
        List<Attachment> attachmentList = params.getAttachmentList();
        ArrayList arrayList = new ArrayList();
        if (attachmentList != null && sourceData != null && params.getForwardMode() != 2) {
            for (Attachment attachment : attachmentList) {
                if (attachment != null && (resourceM51630z = ForwardHeader.m51630z(attachment, sourceData, 1)) != null) {
                    arrayList.add(resourceM51630z);
                }
            }
        }
        return arrayList;
    }
}
