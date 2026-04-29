package com.chaoxing.mobile.fanya;

import android.content.Context;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.resource.ResMicroCourse;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12276j {

    /* renamed from: a */
    public static final int f42197a = 1;

    /* renamed from: b */
    public static final int f42198b = 1;

    /* renamed from: c */
    public static final int f42199c = 1000;

    /* renamed from: d */
    public static final int f42200d = 3;

    /* renamed from: e */
    public static final int f42201e = 4;

    /* renamed from: f */
    public static final int f42202f = 5;

    /* renamed from: g */
    public static final int f42203g = 1001;

    /* renamed from: h */
    public static final int f42204h = 1002;

    /* renamed from: i */
    public static final int f42205i = 1003;

    /* renamed from: j */
    public static final int f42206j = 1004;

    /* renamed from: k */
    public static final int f42207k = 1005;

    /* renamed from: l */
    public static final int f42208l = 1006;

    /* renamed from: m */
    public static final int f42209m = 1007;

    /* renamed from: n */
    public static final int f42210n = 1008;

    /* renamed from: o */
    public static final int f42211o = 1009;

    /* renamed from: p */
    public static final int f42212p = 1010;

    /* renamed from: q */
    public static final int f42213q = 1011;

    /* renamed from: r */
    public static final int f42214r = 2000;

    /* renamed from: b */
    public static List<Resource> m47392b(String images) {
        return null;
    }

    /* renamed from: a */
    public static List<Resource> m47391a(List<CloudDiskFile1> selectedCloudList) {
        ArrayList arrayList = new ArrayList();
        if (selectedCloudList != null && !selectedCloudList.isEmpty()) {
            Iterator<CloudDiskFile1> it = selectedCloudList.iterator();
            while (it.hasNext()) {
                arrayList.add(C10355f0.m39500q(it.next(), AccountManager.m97946E().m97969F()));
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static List<Resource> m47393c(Context context, ArrayList<Note> listNote) {
        ArrayList arrayList = new ArrayList();
        if (listNote != null && !listNote.isEmpty()) {
            Iterator<Note> it = listNote.iterator();
            while (it.hasNext()) {
                Note next = it.next();
                Resource resource = new Resource();
                if (next != null) {
                    ResNote resNote = new ResNote();
                    resNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
                    resNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                    resNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                    resNote.setCid(next.getCid());
                    ArrayList<NoteImage> imgs = next.getImgs();
                    ArrayList arrayList2 = new ArrayList();
                    if (imgs != null) {
                        Iterator<NoteImage> it2 = imgs.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(it2.next().getLitimg());
                        }
                    }
                    if (arrayList2.size() > 5) {
                        resNote.setImgs(arrayList2.subList(0, 5));
                    } else {
                        resNote.setImgs(arrayList2);
                    }
                    String noteTitle = next.getNoteTitle(context);
                    if (C26117w.m106865q(noteTitle)) {
                        noteTitle = "未命名笔记";
                    }
                    resNote.setTitle(noteTitle);
                    resNote.setIsRtf(next.getIsRtf());
                    resNote.setExtension(next.getExtension());
                    resNote.setShareUrl(next.getShareUrl());
                    resource.setKey(next.getCid());
                    resource.setCataid("100000021");
                    resource.setContent(C41243d.m166798a().m107913D(resNote));
                }
                arrayList.add(resource);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static List<Resource> m47394d(ArrayList<Attachment> listNoteAttachment) {
        ArrayList arrayList = new ArrayList();
        if (listNoteAttachment != null && !listNoteAttachment.isEmpty()) {
            Iterator<Attachment> it = listNoteAttachment.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                Resource resource = new Resource();
                if (next != null && next.getAtt_note() != null) {
                    ResNote resNote = new ResNote();
                    resNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
                    resNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                    resNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                    resNote.setCid(next.getAtt_note().getCid());
                    List<String> images = next.getAtt_note().getImages();
                    if (images == null || images.size() <= 5) {
                        resNote.setImgs(images);
                    } else {
                        resNote.setImgs(images.subList(0, 5));
                    }
                    String noteTitle = next.getAtt_note().getNoteTitle();
                    if (C26117w.m106865q(noteTitle)) {
                        noteTitle = "未命名笔记";
                    }
                    resNote.setTitle(noteTitle);
                    resNote.setIsRtf(next.getAtt_note().getIsRtf());
                    resNote.setExtension(next.getAtt_note().getExtension());
                    resNote.setShareUrl(next.getAtt_note().getShareUrl());
                    resource.setKey(next.getAtt_note().getCid());
                    resource.setCataid("100000021");
                    resource.setContent(C41243d.m166798a().m107913D(resNote));
                    arrayList.add(resource);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static String m47395e(List<Resource> list) {
        String strM39434A;
        try {
            JSONArray jSONArray = new JSONArray();
            for (Resource resource : list) {
                JSONObject jSONObject = new JSONObject();
                Object contents = resource.getContents();
                if (contents instanceof AppInfo) {
                    AppInfo appInfo = (AppInfo) contents;
                    jSONObject.put("title", appInfo.getName());
                    jSONObject.put("logo", appInfo.getLogoUrl());
                    if (C26117w.m106852d(appInfo.getCataId(), "100000001")) {
                        jSONObject.put("subtitle", appInfo.getAuthor());
                        jSONObject.put("resourceType", 1);
                    } else if (C26117w.m106852d(appInfo.getCataId(), "100000006")) {
                        jSONObject.put("subtitle", appInfo.getUnit());
                        jSONObject.put("resourceType", 1);
                    }
                    jSONObject.put("resourceData", C41243d.m166798a().m107913D(resource));
                    jSONArray.put(jSONObject);
                } else {
                    strM39434A = "";
                    if (contents instanceof ResWeb) {
                        ResWeb resWeb = (ResWeb) contents;
                        jSONObject.put("title", resWeb.getResTitle());
                        jSONObject.put("logo", resWeb.getResLogo());
                        SourceConfig sourceConfig = resWeb.getSourceConfig();
                        if (sourceConfig != null) {
                            if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000001")) {
                                strM39434A = C26117w.m106865q(sourceConfig.getAuthor()) ? "" : "" + sourceConfig.getAuthor();
                                if (!C26117w.m106865q(sourceConfig.getMagname())) {
                                    if (!C26117w.m106865q(strM39434A)) {
                                        strM39434A = strM39434A + C3734b.f7400h;
                                    }
                                    strM39434A = strM39434A + sourceConfig.getMagname();
                                }
                                jSONObject.put("subtitle", strM39434A);
                                jSONObject.put("resourceType", 1);
                            } else if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000006")) {
                                strM39434A = C26117w.m106865q(sourceConfig.getAuthor()) ? "" : "" + sourceConfig.getAuthor() + C3734b.f7400h;
                                if (!C26117w.m106865q(sourceConfig.getMagname())) {
                                    strM39434A = strM39434A + sourceConfig.getMagname() + ",";
                                }
                                if (!C26117w.m106865q(sourceConfig.getYear())) {
                                    strM39434A = strM39434A + sourceConfig.getYear();
                                }
                                if (!C26117w.m106865q(sourceConfig.getIssue())) {
                                    strM39434A = strM39434A + "(" + sourceConfig.getIssue() + ")";
                                }
                                if (!C26117w.m106865q(sourceConfig.getPage())) {
                                    if (!C26117w.m106865q(strM39434A)) {
                                        strM39434A = strM39434A + Constants.COLON_SEPARATOR;
                                    }
                                    strM39434A = strM39434A + sourceConfig.getPage() + C3734b.f7400h;
                                }
                                jSONObject.put("subtitle", strM39434A);
                                jSONObject.put("resourceType", 1);
                            } else if (C26117w.m106852d(resource.getCataid(), "100000015")) {
                                jSONObject.put("subtitle", resWeb.getResContent());
                                jSONObject.put("resourceType", 5);
                            }
                        }
                        jSONObject.put("resourceData", C41243d.m166798a().m107913D(resource));
                        jSONArray.put(jSONObject);
                    } else if (contents instanceof YunPan) {
                        YunPan yunPan = (YunPan) contents;
                        if (C10355f0.m39505s0(yunPan)) {
                            jSONObject.put("resourceType", 2000);
                        } else if (C10355f0.m39467Z(yunPan)) {
                            jSONObject.put("resourceType", 1003);
                        } else if (C10355f0.m39456O(yunPan)) {
                            jSONObject.put("resourceType", 1005);
                        } else if (C10355f0.m39515x0(yunPan)) {
                            jSONObject.put("resourceType", 1004);
                        } else if (C10355f0.m39481g0(yunPan)) {
                            jSONObject.put("resourceType", 1001);
                        } else if (C10355f0.m39485i0(yunPan)) {
                            jSONObject.put("resourceType", 1006);
                        } else if (C10355f0.m39509u0(yunPan)) {
                            jSONObject.put("resourceType", 1008);
                        } else if (C10355f0.m39460S(yunPan)) {
                            jSONObject.put("resourceType", 1007);
                        } else if (C10355f0.m39435A0(yunPan)) {
                            jSONObject.put("resourceType", 1002);
                        } else {
                            jSONObject.put("resourceType", 1000);
                        }
                        jSONObject.put("title", yunPan.getName());
                        String thumbnail = yunPan.getThumbnail();
                        if (!C26117w.m106865q(thumbnail)) {
                            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
                        }
                        jSONObject.put("logo", strM39434A);
                        jSONObject.put("resourceData", C41243d.m166798a().m107913D(resource));
                        jSONArray.put(jSONObject);
                    } else if (contents instanceof ResTopic) {
                        jSONObject.put("title", ((ResTopic) contents).getTitle());
                        jSONObject.put("logo", m47396f(resource));
                        jSONObject.put("resourceType", 3);
                        jSONObject.put("resourceData", C41243d.m166798a().m107913D(resource));
                        jSONArray.put(jSONObject);
                    } else if (contents instanceof ResNote) {
                        jSONObject.put("title", ((ResNote) contents).getTitle());
                        jSONObject.put("logo", m47396f(resource));
                        jSONObject.put("resourceType", 4);
                        jSONObject.put("resourceData", C41243d.m166798a().m107913D(resource));
                        jSONArray.put(jSONObject);
                    } else if (contents instanceof ResMicroCourse) {
                        ResMicroCourse resMicroCourse = (ResMicroCourse) contents;
                        jSONObject.put("title", resMicroCourse.getTitle());
                        jSONObject.put("logo", resMicroCourse.getCover());
                        jSONObject.put("subtitle", resMicroCourse.getInsertTime());
                        jSONObject.put("resourceData", C41243d.m166798a().m107913D(resource));
                        jSONArray.put(jSONObject);
                    }
                }
            }
            return jSONArray.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public static String m47396f(Resource resource) {
        if ((!"100000020".equals(resource.getCataid()) && !"100000021".equals(resource.getCataid())) || C26117w.m106867s(resource.getContent())) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(resource.getContent()).optJSONArray("imgs");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                return jSONArrayOptJSONArray.optString(0);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: g */
    public static List<String> m47397g() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList("pptx", "ppt", "doc", "docx", "pdf", "xlsx", "xlt", "xlsm", "xls", "mov", "avi", "wmv", "mp4", "mkv", "vob", "flv", "rmvb", "vob", "m4v", "f4v", "mpg", "3gp", "amr", "mp3", "wma", "rm", "midi", "ape", "wav", "cd", "3gpp", "m4a", "png", "jpg", "jpeg", "bmp", "gif", "ogg"));
        return arrayList;
    }
}
