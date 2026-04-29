package com.chaoxing.mobile.note.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import bw.C3030c;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8725h3;
import com.chaoxing.mobile.chat.manager.C8780s3;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.dao.C17346r;
import com.chaoxing.mobile.note.p238ui.CreateCooperateNoteEditorFragment;
import com.chaoxing.mobile.note.p238ui.CreateNoteFragment;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.util.C22762d;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22798v;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26097c;
import com.fanzhou.util.C26110p;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32603a0;
import ie.C33960f;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.manager.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17375q {

    /* renamed from: f */
    public static final int f62300f = 1920;

    /* renamed from: a */
    public Context f62301a;

    /* renamed from: b */
    public C17337i f62302b;

    /* renamed from: c */
    public C40302u f62303c;

    /* renamed from: d */
    public C17334f f62304d;

    /* renamed from: e */
    public Handler f62305e = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.q$a */
    public class a implements InterfaceC40498c<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String[] f62306a;

        public a(final String[] val$params) {
            this.f62306a = val$params;
        }

        /* renamed from: a */
        public TData<String> m67637a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM67634m = C17375q.this.m67634m(this.f62306a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM67634m;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM67637a = m67637a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM67637a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.q$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        public b(final UploadAttachment val$uploadAttachment) {
            this.val$uploadAttachment = val$uploadAttachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8700c4.m33018k(C17375q.this.f62301a).m33022g(this.val$uploadAttachment);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.q$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        public c(final UploadAttachment val$uploadAttachment) {
            this.val$uploadAttachment = val$uploadAttachment;
        }

        @Override // java.lang.Runnable
        @RequiresApi(api = 19)
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8780s3.m34062s(C17375q.this.f62301a).m34069l(this.val$uploadAttachment);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: h */
    public static int m67623h(String path) {
        try {
            File file = new File(path);
            if (file.isFile() && file.exists()) {
                int attributeInt = new ExifInterface(path).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
                if (attributeInt == 3) {
                    return 180;
                }
                if (attributeInt == 6) {
                    return 90;
                }
                if (attributeInt == 8) {
                    return 270;
                }
            }
            return 0;
        } catch (IOException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:337:0x09d7  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x09dc  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x09e6  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x09ee  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TData<String> m67634m(String... strArr) {
        boolean z11;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i11;
        boolean z12;
        boolean z13;
        String strOptString;
        int i12;
        String strM135960h;
        String str6;
        String str7;
        boolean z14;
        JSONArray jSONArray;
        String string;
        String str8;
        ArrayList<Attachment> attachment;
        if (!C33960f.m137136l(this.f62301a)) {
            return null;
        }
        String str9 = strArr[0];
        Note noteM67335w = this.f62302b.m67335w(str9);
        if (noteM67335w == null || noteM67335w.getEditStatus() == 5) {
            return null;
        }
        if (TextUtils.equals(str9, CreateNoteFragment.f63284u2) || TextUtils.equals(str9, CreateCooperateNoteEditorFragment.f62891O1) || AccountManager.m97946E().m98012c0() || !m67628f()) {
            return null;
        }
        if (!TextUtils.isEmpty(noteM67335w.getRelationId())) {
            noteM67335w.setRelationId("");
            this.f62302b.m67295F(noteM67335w);
        }
        String cid = noteM67335w.getCid();
        int iM33463e = C8725h3.m33459d().m33463e(cid);
        C26110p.m106690a(this.f62301a.getApplicationContext(), "---NoteUploadLoader----currentStatus=====" + iM33463e);
        if (iM33463e == 0) {
            return null;
        }
        C26110p.m106690a(this.f62301a.getApplicationContext(), "---NoteUploadLoader----noteCid=====" + cid + "---------note.getEditStatus()===" + noteM67335w.getEditStatus());
        C8725h3.m33459d().m33460a(cid, 0);
        EventBus.getDefault().post(new C32603a0(cid, 0));
        if (noteM67335w.getEditorData() != null && noteM67335w.getEditStatus() != 4 && !TextUtils.isEmpty(noteM67335w.getEditorData().getContent())) {
            String strM29099m = C7684a.m29093o(this.f62301a).m29099m(noteM67335w.getEditorData().getContent());
            if (TextUtils.isEmpty(strM29099m)) {
                C26110p.m106690a(this.f62301a.getApplicationContext(), "---NoteUploadLoader----note=====null");
                C8725h3.m33459d().m33460a(cid, 2);
                C8725h3.m33459d().m33465g("");
                EventBus.getDefault().post(new C32603a0(cid, 2));
                return null;
            }
            noteM67335w.getEditorData().setContent(strM29099m);
        }
        ArrayList<Attachment> attachment2 = noteM67335w.getAttachment();
        if (attachment2 == null || attachment2.isEmpty()) {
            z11 = false;
        } else {
            Iterator<Attachment> it = attachment2.iterator();
            z11 = false;
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 26) {
                    if (next.getAtt_voice() != null) {
                        C6335d.m22919d().m23008u().mo22907e("NoteUploadLoader", "----attachment.getAtt_voice()---path=" + next.getAtt_voice().getLocal_Path() + "---objectid2==" + next.getAtt_voice().getObjectId2());
                        if (next.getAtt_voice() != null && next.getAtt_voice().getStatus() == 2) {
                            C6335d.m22919d().m23008u().mo22907e("NoteUploadLoader", "----attachment.getAtt_voice().getStatus() == 2---");
                        } else if (!TextUtils.isEmpty(next.getAtt_voice().getObjectId2()) || TextUtils.isEmpty(next.getAtt_voice().getLocal_Path())) {
                            next.getAtt_voice().setLocal_Path(null);
                        } else {
                            String local_Path = next.getAtt_voice().getLocal_Path();
                            File file = new File(local_Path);
                            if (UriFile.factory().mo22838a(this.f62301a, file.exists() ? Uri.fromFile(file) : Uri.parse(local_Path)) == null) {
                                C6335d.m22919d().m23008u().mo22907e("NoteUploadLoader", "--attachment.getAtt_voice()--uriFile == null---");
                            } else {
                                UploadAttachment uploadAttachment = new UploadAttachment();
                                uploadAttachment.setAttachment(next);
                                uploadAttachment.setIsUploaded(0);
                                uploadAttachment.setId(noteM67335w.getCid());
                                uploadAttachment.setFrom(C10883e.f36851e);
                                uploadAttachment.setAttachmentType(26);
                                this.f62305e.post(new b(uploadAttachment));
                                z11 = true;
                            }
                        }
                    }
                } else if (next.getAttachmentType() == 29 && next.getAtt_video() != null) {
                    C6335d.m22919d().m23008u().mo22907e("NoteUploadLoader", "----attachment.getAtt_video()---path=" + next.getAtt_video().getFile_path() + "---objectid2==" + next.getAtt_video().getObjectId2());
                    if (next.getAtt_video() != null && next.getAtt_video().getStatus() == 2) {
                        C6335d.m22919d().m23008u().mo22907e("NoteUploadLoader", "----attachment.getAtt_video().getStatus() == 2---");
                    } else if (!TextUtils.isEmpty(next.getAtt_video().getObjectId2()) || TextUtils.isEmpty(next.getAtt_video().getFile_path())) {
                        next.getAtt_video().setFile_path(null);
                    } else {
                        String file_path = next.getAtt_video().getFile_path();
                        File file2 = new File(file_path);
                        if (UriFile.factory().mo22838a(this.f62301a, file2.exists() ? Uri.fromFile(file2) : Uri.parse(file_path)) == null) {
                            C6335d.m22919d().m23008u().mo22907e("NoteUploadLoader", "--attachment.getAtt_video()--uriFile == null---");
                        } else {
                            UploadAttachment uploadAttachment2 = new UploadAttachment();
                            uploadAttachment2.setAttachment(next);
                            uploadAttachment2.setIsUploaded(0);
                            uploadAttachment2.setId(noteM67335w.getCid());
                            uploadAttachment2.setFrom(C10883e.f36851e);
                            uploadAttachment2.setAttachmentType(29);
                            this.f62305e.post(new c(uploadAttachment2));
                            z11 = true;
                        }
                    }
                }
            }
        }
        if (z11) {
            C8725h3.m33459d().m33460a(cid, 3);
            C8725h3.m33459d().m33465g("");
            return null;
        }
        if (noteM67335w.getEditorData() != null) {
            noteM67335w.setPicture_uploaded(1);
        } else {
            boolean zM67636o = m67636o(noteM67335w);
            C26110p.m106690a(this.f62301a.getApplicationContext(), "---NoteUploadLoader----uploadImageSuccess=====" + zM67636o);
            noteM67335w.setPicture_uploaded(zM67636o ? 1 : 0);
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String notebookCid = noteM67335w.getNotebookCid();
        String title = noteM67335w.getTitle();
        String content = noteM67335w.getContent();
        int top2 = noteM67335w.getTop();
        ContentItems contentItems = new ContentItems(this.f62301a);
        contentItems.setContentText(noteM67335w.getContent());
        ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
        String strM86995b9 = C21883s.m86995b9(cid);
        HashMap map = new HashMap();
        Note noteM67335w2 = C17337i.m67293t(this.f62301a).m67335w(noteM67335w.getCid());
        if (noteM67335w2 == null || noteM67335w2.getEditStatus() != 4) {
            str = "NoteUploadLoader";
        } else {
            noteM67335w.setNotebookCid(noteM67335w2.getNotebookCid());
            noteM67335w.setTop(noteM67335w2.getTop());
            str = "NoteUploadLoader";
            noteM67335w.setSort(noteM67335w2.getSort());
        }
        if (!C26115u.m106829l(puid)) {
            map.put("puid", puid);
        }
        map.put("version", noteM67335w.getVersion() + "");
        String str10 = "0";
        if (C26115u.m106829l(notebookCid)) {
            map.put("notebookCid", "0");
        } else {
            map.put("notebookCid", notebookCid);
        }
        if (C26115u.m106829l(title)) {
            map.put("title", "");
        } else {
            map.put("title", title);
        }
        if (C26115u.m106829l(content)) {
            map.put("content", "");
        } else {
            map.put("content", content);
        }
        EditorData editorData = noteM67335w.getEditorData();
        if (editorData != null) {
            if (TextUtils.isEmpty(editorData.getDescribe())) {
                map.put(C14138b0.f48538t, "");
            } else {
                map.put(C14138b0.f48538t, editorData.getDescribe());
            }
            if (TextUtils.isEmpty(editorData.getContent())) {
                map.put("rtf_content", "");
            } else {
                map.put("rtf_content", editorData.getContent());
            }
        }
        map.put("top", top2 + "");
        map.put("category", noteM67335w.getCategory() + "");
        if (noteM67335w.getSort() != 0.0d) {
            map.put("sort", noteM67335w.getSort() + "");
        }
        map.put("isRtf", noteM67335w.getIsRtf() + "");
        if (noteM67335w.getEditStatus() == 4) {
            map.put("action", "2");
        } else {
            map.put("action", noteM67335w.getAction() + "");
        }
        map.put("resourcesType", noteM67335w.getResourcesType() + "");
        map.put("resourcesId", noteM67335w.getResourcesId());
        if (noteM67335w.getCategory() != 2) {
            map.put("extension", noteM67335w.getExtension());
        }
        map.put("transInfo", noteM67335w.getTransInfo());
        if (C26115u.m106829l(noteM67335w.getTag())) {
            map.put("tag", "");
        } else {
            map.put("tag", noteM67335w.getTag());
        }
        if (TextUtils.isEmpty(noteM67335w.getAdditionCoopResource())) {
            map.put("additionCoopResource", "");
        } else {
            map.put("additionCoopResource", noteM67335w.getAdditionCoopResource());
        }
        if (noteM67335w.isCooperate()) {
            JSONObject jSONObject = new JSONObject();
            if (noteM67335w.getAttachments() != null && (attachment = noteM67335w.getAttachment()) != null && !attachment.isEmpty()) {
                Iterator<Attachment> it2 = attachment.iterator();
                while (it2.hasNext()) {
                    Attachment next2 = it2.next();
                    String str11 = str;
                    if (next2.getAttachmentType() == 26 && next2.getAtt_voice() != null && !TextUtils.isEmpty(next2.getName()) && !TextUtils.isEmpty(next2.getAtt_voice().getObjectId2())) {
                        Attachment attachment3 = (Attachment) C22765e0.m91329a(next2);
                        attachment3.setName("");
                        try {
                            jSONObject.put(next2.getName(), C22762d.m91317b(C41243d.m166798a().m107913D(attachment3).getBytes()));
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    } else if (next2.getAttachmentType() == 29 && next2.getAtt_video() != null && !TextUtils.isEmpty(next2.getName()) && !TextUtils.isEmpty(next2.getAtt_video().getObjectId2())) {
                        Attachment attachment4 = (Attachment) C22765e0.m91329a(next2);
                        attachment4.setName("");
                        try {
                            jSONObject.put(next2.getName(), C22762d.m91317b(C41243d.m166798a().m107913D(attachment4).getBytes()));
                        } catch (JSONException e12) {
                            e12.printStackTrace();
                        }
                    }
                    str = str11;
                }
            }
            str2 = str;
            if (noteImages != null && !noteImages.isEmpty()) {
                Iterator<NoteImage> it3 = noteImages.iterator();
                while (it3.hasNext()) {
                    NoteImage next3 = it3.next();
                    String localPath = next3.getLocalPath();
                    String imgUrl = next3.getImgUrl();
                    if (!TextUtils.isEmpty(localPath) && !TextUtils.isEmpty(imgUrl)) {
                        Iterator<NoteImage> it4 = it3;
                        try {
                            if (localPath.startsWith("/")) {
                                StringBuilder sb2 = new StringBuilder();
                                str8 = str10;
                                try {
                                    sb2.append("file://");
                                    sb2.append(localPath);
                                    localPath = sb2.toString();
                                } catch (JSONException e13) {
                                    e = e13;
                                    e.printStackTrace();
                                    it3 = it4;
                                    str10 = str8;
                                }
                            } else {
                                str8 = str10;
                            }
                            jSONObject.put(localPath, imgUrl);
                        } catch (JSONException e14) {
                            e = e14;
                            str8 = str10;
                        }
                        it3 = it4;
                        str10 = str8;
                    }
                }
            }
            str3 = str10;
            map.put("replaceCoopResource", jSONObject.toString());
        } else {
            str2 = str;
            str3 = "0";
            map.put("replaceCoopResource", "");
        }
        if (C26115u.m106829l(noteM67335w.getCoopResource())) {
            map.put(C17346r.f61987I, "");
        } else {
            String strM73109f = C18593k.m73109f(C18593k.m73110g(noteM67335w.getCoopResource(), noteImages, noteM67335w.getCid()), noteM67335w.getAttachment(), noteM67335w.getCid());
            noteM67335w.setCoopResource(strM73109f);
            map.put(C17346r.f61987I, strM73109f);
        }
        if (noteM67335w.getAttachments() != null) {
            ArrayList<Attachment> attachment5 = noteM67335w.getAttachment();
            if (attachment5 == null || attachment5.isEmpty()) {
                jSONArray = null;
            } else {
                jSONArray = new JSONArray();
                Iterator<Attachment> it5 = attachment5.iterator();
                while (it5.hasNext()) {
                    Attachment next4 = it5.next();
                    if (next4.getAtt_voice() != null || next4.getAtt_video() != null) {
                        next4.setName("");
                    }
                    if (next4.getAttachmentType() <= 0) {
                        jSONArray.put(new JSONObject());
                    } else {
                        try {
                            jSONArray.put(new JSONObject(C41243d.m166798a().m107913D(next4)));
                        } catch (JSONException e15) {
                            e15.printStackTrace();
                        }
                    }
                }
            }
            if (jSONArray == null) {
                string = "";
            } else {
                try {
                    string = jSONArray.toString();
                } catch (Exception unused) {
                }
            }
            map.put("attachment", string);
        } else {
            map.put("attachment", "");
        }
        map.put(C17346r.f61989K, noteM67335w.getIsNewNote() + "");
        map.put(C17346r.f61990L, noteM67335w.getIsCover() + "");
        map.put("delete", noteM67335w.getEditStatus() == 2 ? "1" : str3);
        try {
            ArrayList arrayList = new ArrayList();
            if (noteImages == null || noteImages.size() <= 0) {
                map.put("files_url", "");
            } else {
                JSONObject jSONObject2 = new JSONObject();
                for (NoteImage noteImage : noteImages) {
                    if (TextUtils.isEmpty(noteImage.getImgUrl())) {
                        arrayList.add(noteImage);
                    } else {
                        jSONObject2.put(noteImage.getCode(), noteImage.getImgUrl());
                    }
                }
                map.put("files_url", jSONObject2.toString());
            }
            strM135960h = C33627c.m135960h(strM86995b9, map);
            C26110p.m106693d(this.f62301a.getApplicationContext(), "---NoteUploadLoader----serverResponse=====" + strM135960h, "note");
        } catch (Exception e16) {
            e = e16;
            str4 = str2;
        }
        if (TextUtils.isEmpty(strM135960h)) {
            C8725h3.m33459d().m33460a(cid, 2);
            C8725h3.m33459d().m33465g("");
            EventBus.getDefault().post(new C32603a0(cid, 2));
            return null;
        }
        JSONObject jSONObject3 = new JSONObject(strM135960h);
        if (jSONObject3.optInt("result", 0) == 1) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("data");
                String strOptString2 = jSONObjectOptJSONObject.optString("action");
                try {
                    boolean zIsEmpty = TextUtils.isEmpty(strOptString2);
                    try {
                        if (zIsEmpty != 0) {
                            int iOptInt = jSONObjectOptJSONObject.optInt("version");
                            long jOptLong = jSONObjectOptJSONObject.optLong("updateTime");
                            double dOptDouble = jSONObjectOptJSONObject.optDouble("sort");
                            noteM67335w.setVersion(iOptInt);
                            noteM67335w.setUpdateTime(jOptLong);
                            noteM67335w.setAction(0);
                            noteM67335w.setIsNormalSave(0);
                            noteM67335w.setHejiCid("");
                            if (dOptDouble > 0.0d) {
                                noteM67335w.setSort(dOptDouble);
                            }
                            String strOptString3 = jSONObjectOptJSONObject.optString("extension");
                            if (!TextUtils.isEmpty(strOptString3)) {
                                noteM67335w.setExtension(strOptString3);
                            }
                            noteM67335w.setAdditionCoopResource("");
                            m67633l(jSONObjectOptJSONObject.optJSONArray("imgs"));
                            if (m67629g(noteM67335w)) {
                                C6335d.m22919d().m23008u().mo22909i(str2, "--cid=" + cid + "--isLocalChanged=true");
                                C8725h3.m33459d().m33460a(cid, 2);
                                C8725h3.m33459d().m33465g("");
                                EventBus.getDefault().post(new C32603a0(cid, 2));
                                return null;
                            }
                            this.f62302b.m67297H(noteM67335w);
                        } else {
                            String str12 = str2;
                            if ("update".equals(strOptString2)) {
                                Note note = (Note) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.optString("note"), Note.class);
                                if (note != null && !TextUtils.isEmpty(note.getCid())) {
                                    note.setPicture_uploaded(noteM67335w.getPicture_uploaded());
                                    note.setAttachTitles(noteM67335w.getAttachTitles());
                                    note.setHejiCid("");
                                    if (m67629g(noteM67335w)) {
                                        C6335d.m22919d().m23008u().mo22909i(str12, "--cid=" + cid + "--isLocalChanged=true---action=update");
                                        C8725h3.m33459d().m33460a(cid, 2);
                                        C8725h3.m33459d().m33465g("");
                                        EventBus.getDefault().post(new C32603a0(cid, 2));
                                        return null;
                                    }
                                    m67627e(note);
                                }
                            } else if ("delete".equals(strOptString2)) {
                                this.f62302b.m67307R(noteM67335w);
                            } else if ("check".equals(strOptString2)) {
                                if (this.f62304d.exist(noteM67335w.getNotebookCid())) {
                                    z14 = true;
                                    z13 = z14;
                                    strOptString = null;
                                    i11 = 1;
                                } else {
                                    this.f62302b.m67307R(noteM67335w);
                                }
                            }
                        }
                        z14 = false;
                        z13 = z14;
                        strOptString = null;
                        i11 = 1;
                    } catch (Exception e17) {
                        e = e17;
                        str7 = zIsEmpty;
                        z12 = false;
                        str6 = str7;
                        i11 = 1;
                        str5 = str6;
                        e.printStackTrace();
                        C6335d.m22919d().m23008u().mo22909i(str5, "---NoteSyncLoader--e=" + e);
                        z13 = z12;
                        strOptString = null;
                        TData<String> tData = new TData<>();
                        if (z13) {
                        }
                        if (i11 == i12) {
                        }
                        EventBus.getDefault().post(new C32603a0(cid, i11));
                        return tData;
                    }
                } catch (Exception e18) {
                    e = e18;
                    str7 = str2;
                }
            } catch (Exception e19) {
                e = e19;
                str6 = str2;
                z12 = true;
            }
        } else {
            str4 = str2;
            try {
                strOptString = jSONObject3.optString("errorMsg");
                z13 = true;
                i11 = 2;
            } catch (Exception e21) {
                e = e21;
                z12 = true;
                i11 = 2;
                str5 = str4;
                e.printStackTrace();
                C6335d.m22919d().m23008u().mo22909i(str5, "---NoteSyncLoader--e=" + e);
                z13 = z12;
                strOptString = null;
                TData<String> tData2 = new TData<>();
                if (z13) {
                }
                if (i11 == i12) {
                }
                EventBus.getDefault().post(new C32603a0(cid, i11));
                return tData2;
            }
        }
        TData<String> tData22 = new TData<>();
        if (z13) {
            i12 = 1;
            tData22.setResult(0);
            tData22.setErrorMsg(strOptString);
        } else {
            i12 = 1;
            tData22.setResult(1);
        }
        if (i11 == i12) {
            C8725h3.m33459d().m33464f(cid);
        } else {
            C8725h3.m33459d().m33460a(cid, 2);
            C8725h3.m33459d().m33465g("");
        }
        EventBus.getDefault().post(new C32603a0(cid, i11));
        return tData22;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap m67625c(String path) {
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i13 < i12) {
            i11 = i13 > 1920 ? i13 / 1920 : 1;
        } else if (i12 > 1920) {
            i11 = i12 / 1920;
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i11;
        options.inPurgeable = true;
        options.inInputShareable = true;
        return NBSBitmapFactoryInstrumentation.decodeFile(path, options);
    }

    /* renamed from: d */
    public final String m67626d(String path) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        String str = options.outMimeType;
        return TextUtils.isEmpty(str) ? "" : str.substring(6, str.length());
    }

    /* renamed from: e */
    public final void m67627e(Note note) {
        if (note == null) {
            return;
        }
        this.f62302b.m67297H(note);
        m67632k(note);
    }

    /* renamed from: g */
    public final boolean m67629g(Note note) {
        Note noteM67335w = C17337i.m67293t(this.f62301a).m67335w(note.getCid());
        ContentItems contentItems = new ContentItems(this.f62301a);
        contentItems.setContentText(noteM67335w.getContent());
        ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
        ArrayList<Attachment> attachment = noteM67335w.getAttachment();
        ContentItems contentItems2 = new ContentItems(this.f62301a);
        contentItems2.setContentText(note.getContent());
        ArrayList<NoteImage> noteImages2 = contentItems2.getNoteImages();
        ArrayList<Attachment> attachment2 = note.getAttachment();
        int size = noteImages == null ? 0 : noteImages.size();
        int size2 = noteImages2 == null ? 0 : noteImages2.size();
        int size3 = attachment == null ? 0 : attachment.size();
        int size4 = attachment2 == null ? 0 : attachment2.size();
        if (size != size2 || size3 != size4) {
            return true;
        }
        if (noteImages != null && noteImages2 != null) {
            for (int i11 = 0; i11 < noteImages.size(); i11++) {
                if (!TextUtils.equals(noteImages.get(i11).getCode(), noteImages2.get(i11).getCode())) {
                    return true;
                }
            }
        }
        if (attachment != null && attachment2 != null) {
            for (int i12 = 0; i12 < attachment.size(); i12++) {
                Attachment attachment3 = attachment.get(i12);
                Attachment attachment4 = attachment2.get(i12);
                if ((attachment3.getAttachmentType() > 0 || attachment4.getAttachmentType() > 0) && !attachment3.compareTo(attachment4)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: i */
    public final Bitmap m67630i(Bitmap photoBM) {
        if (photoBM == null) {
            return null;
        }
        int width = photoBM.getWidth();
        int height = photoBM.getHeight();
        return height < width ? height > 1920 ? C26097c.m106592r(photoBM, 1920) : photoBM : width > 1920 ? C26097c.m106594t(photoBM, 1920) : photoBM;
    }

    /* renamed from: j */
    public final void m67631j(final NoteImage serverNoteImage) {
        if (serverNoteImage == null || TextUtils.isEmpty(serverNoteImage.getCode())) {
            return;
        }
        NoteImage noteImageM163666m = this.f62303c.m163666m(serverNoteImage.getCode());
        if (noteImageM163666m != null) {
            if (TextUtils.equals(serverNoteImage.getImgUrl(), noteImageM163666m.getImgUrl())) {
                serverNoteImage = noteImageM163666m;
            } else {
                serverNoteImage.setLocalPath(noteImageM163666m.getLocalPath());
                this.f62303c.m163676y(serverNoteImage);
            }
            String localPath = serverNoteImage.getLocalPath();
            if (!TextUtils.isEmpty(localPath) && new File(localPath).isFile()) {
                return;
            }
        }
        String strM4697f = C3030c.m4697f(serverNoteImage.getImgUrl());
        serverNoteImage.setLocalPath(strM4697f);
        File file = new File(strM4697f);
        this.f62303c.m163676y(serverNoteImage);
        file.isFile();
    }

    /* renamed from: k */
    public void m67632k(Note note) {
        ArrayList<NoteImage> imgs;
        if (note == null || (imgs = note.getImgs()) == null) {
            return;
        }
        Iterator<NoteImage> it = imgs.iterator();
        while (it.hasNext()) {
            m67631j(it.next());
        }
    }

    /* renamed from: l */
    public final void m67633l(JSONArray ja2) {
        if (ja2 == null || ja2.length() == 0) {
            return;
        }
        for (int i11 = 0; i11 < ja2.length(); i11++) {
            m67631j((NoteImage) C41243d.m166798a().m107935r(ja2.optJSONObject(i11).toString(), NoteImage.class));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x004a A[SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m67636o(Note note) {
        ContentItems contentItems = new ContentItems(this.f62301a);
        contentItems.setContentText(note.getContent());
        ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
        boolean z11 = true;
        if (noteImages.isEmpty()) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        if (noteImages.size() > 0) {
            for (NoteImage noteImage : noteImages) {
                if (TextUtils.isEmpty(noteImage.getImgUrl())) {
                    arrayList.add(noteImage);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        while (arrayList.size() > 0) {
            NoteImage noteImage2 = (NoteImage) arrayList.get(0);
            arrayList.remove(0);
            if (!TextUtils.isEmpty(noteImage2.getLocalPath())) {
                C26110p.m106690a(this.f62301a.getApplicationContext(), "---NoteUploadLoader----uploadNoteImage---------uploadNoteImage=====" + noteImage2.getLocalPath());
                try {
                    File file = new File(noteImage2.getLocalPath());
                    if (file.exists()) {
                        if (noteImage2.isUploadOriginal() || file.length() <= 204800 || noteImage2.getLocalPath().contains("chaoxing")) {
                            C26110p.m106690a(this.f62301a.getApplicationContext(), "---NoteUploadLoader----uploadNoteImage---------file=====" + file.getPath());
                            if (!TextUtils.isEmpty(C22798v.m91501r(this.f62301a, noteImage2, null))) {
                            }
                        } else {
                            String strM91543h = C22802x.m91543h(noteImage2.getLocalPath());
                            if (!TextUtils.isEmpty(strM91543h)) {
                                File file2 = new File(strM91543h);
                                if (file2.exists()) {
                                    noteImage2.setLocalPath(strM91543h);
                                    file = file2;
                                    C26110p.m106690a(this.f62301a.getApplicationContext(), "---NoteUploadLoader----uploadNoteImage---------file=====" + file.getPath());
                                    if (!TextUtils.isEmpty(C22798v.m91501r(this.f62301a, noteImage2, null))) {
                                    }
                                } else {
                                    C26110p.m106690a(this.f62301a.getApplicationContext(), "---NoteUploadLoader----uploadNoteImage---------!file.exists()");
                                }
                            }
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                z11 = false;
            }
        }
        return z11;
    }

    public C17375q(Context context) {
        this.f62301a = context;
        this.f62302b = C17337i.m67293t(context);
        this.f62303c = C40302u.m163653k(context);
        this.f62304d = C17334f.m67173u(context);
    }

    /* renamed from: b */
    public final ByteArrayOutputStream m67624b(Bitmap photoBM, String path) {
        String strM67626d = m67626d(path);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (TextUtils.equals(strM67626d, "png")) {
            photoBM.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
            return byteArrayOutputStream;
        }
        if (TextUtils.equals(strM67626d, "jpeg")) {
            photoBM.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
            return byteArrayOutputStream;
        }
        photoBM.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        return byteArrayOutputStream;
    }

    /* renamed from: f */
    public final boolean m67628f() {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (!TextUtils.isEmpty(uid) && !"guest".equals(uid)) {
            return true;
        }
        return false;
    }

    /* renamed from: n */
    public void m67635n(InterfaceC40499d<TData<String>> callback, String... params) {
        C40496a.m164887c().mo31222a(new a(params)).mo31205b(callback);
    }
}
