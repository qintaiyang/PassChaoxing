package com.chaoxing.mobile.note.manager;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import ax.C2815a;
import bw.C3030c;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.activity.EpubSharedNoteActivity;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8725h3;
import com.chaoxing.mobile.chat.manager.C8780s3;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.DataListBean;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteVersion;
import com.chaoxing.mobile.note.TListData;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.dao.C17346r;
import com.chaoxing.mobile.note.p238ui.CreateCooperateNoteEditorFragment;
import com.chaoxing.mobile.note.p238ui.CreateNoteFragment;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.util.C22762d;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22798v;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32603a0;
import dk.C32617o;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;
import p951t.C40111a;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.manager.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17374p {

    /* renamed from: k */
    public static final String f62278k = "type_commit_note";

    /* renamed from: l */
    public static final int f62279l = 1920;

    /* renamed from: m */
    public static final String f62280m = "note_last_update_time";

    /* renamed from: n */
    public static final String f62281n = "note_last_aux_value";

    /* renamed from: o */
    public static C17374p f62282o = null;

    /* renamed from: p */
    public static final int f62283p = 30;

    /* renamed from: a */
    public Context f62284a;

    /* renamed from: b */
    public C17337i f62285b;

    /* renamed from: c */
    public C40302u f62286c;

    /* renamed from: d */
    public C17334f f62287d;

    /* renamed from: f */
    public long f62289f;

    /* renamed from: g */
    public String f62290g;

    /* renamed from: e */
    public boolean f62288e = false;

    /* renamed from: h */
    public boolean f62291h = true;

    /* renamed from: i */
    public Handler f62292i = new Handler();

    /* renamed from: j */
    public int f62293j = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.p$a */
    public class a implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40499d f62294a;

        public a(final InterfaceC40499d val$callback) {
            this.f62294a = val$callback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            C17374p.this.f62293j = 0;
            InterfaceC40499d interfaceC40499d = this.f62294a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(s11);
            }
            C17374p.this.f62288e = false;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C17374p.this.f62293j = 0;
            InterfaceC40499d interfaceC40499d = this.f62294a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(throwable);
            }
            C17374p.this.f62288e = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.p$b */
    public class b implements InterfaceC40498c<String> {
        public b() {
        }

        /* renamed from: a */
        public String m67621a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17374p.this.f62288e = true;
            C17374p.this.f62293j = 0;
            String strM67615s = C17374p.this.m67615s();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM67615s;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM67621a = m67621a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM67621a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.p$c */
    public class c extends C2815a<TData<DataListBean<NoteVersion>>> {
        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.p$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        public d(final UploadAttachment val$uploadAttachment) {
            this.val$uploadAttachment = val$uploadAttachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8700c4.m33018k(C17374p.this.f62284a).m33022g(this.val$uploadAttachment);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.p$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        public e(final UploadAttachment val$uploadAttachment) {
            this.val$uploadAttachment = val$uploadAttachment;
        }

        @Override // java.lang.Runnable
        @RequiresApi(api = 19)
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8780s3.m34062s(C17374p.this.f62284a).m34069l(this.val$uploadAttachment);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.p$f */
    public class f implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f62298a;

        /* renamed from: b */
        public final /* synthetic */ Class f62299b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public f(final Type[] val$args, final Class val$raw) {
            this.f62298a = val$args;
            this.f62299b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f62298a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f62299b;
        }
    }

    /* renamed from: q */
    public static int m67601q(String path) {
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

    /* JADX WARN: Removed duplicated region for block: B:272:0x07be A[Catch: Exception -> 0x09ab, TRY_ENTER, TryCatch #0 {Exception -> 0x09ab, blocks: (B:256:0x0770, B:273:0x07c4, B:278:0x0810, B:272:0x07be), top: B:348:0x0770 }] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x09d3  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0a02 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0a05  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m67604f(Note note) {
        int editStatus;
        boolean z11;
        String str;
        String str2;
        int i11;
        boolean z12;
        boolean z13;
        JSONArray jSONArray;
        String string;
        String str3;
        ArrayList<Attachment> attachment;
        if (note == null || (editStatus = note.getEditStatus()) == 5) {
            return;
        }
        if (editStatus == 0) {
            C8725h3.m33459d().m33464f(note.getCid());
            return;
        }
        String cid = note.getCid();
        if (TextUtils.equals(cid, CreateNoteFragment.f63284u2) || TextUtils.equals(cid, CreateCooperateNoteEditorFragment.f62891O1) || AccountManager.m97946E().m98012c0()) {
            return;
        }
        if (!TextUtils.isEmpty(note.getRelationId())) {
            note.setRelationId("");
            this.f62285b.m67295F(note);
        }
        String cid2 = note.getCid();
        int iM33463e = C8725h3.m33459d().m33463e(cid2);
        C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--currentStatus=" + iM33463e + "---cid=" + cid2);
        if (iM33463e == 0) {
            return;
        }
        C8725h3.m33459d().m33460a(cid2, 0);
        EventBus.getDefault().post(new C32603a0(cid2, 0));
        if (note.getEditorData() != null && note.getEditStatus() != 4 && !TextUtils.isEmpty(note.getEditorData().getContent())) {
            String strM29099m = C7684a.m29093o(this.f62284a).m29099m(note.getEditorData().getContent());
            if (TextUtils.isEmpty(strM29099m)) {
                C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--note=null");
                C8725h3.m33459d().m33460a(cid2, 2);
                C8725h3.m33459d().m33465g("");
                EventBus.getDefault().post(new C32603a0(cid2, 2));
                return;
            }
            note.getEditorData().setContent(strM29099m);
        }
        ArrayList<Attachment> attachment2 = note.getAttachment();
        if (attachment2 == null || attachment2.isEmpty()) {
            z11 = false;
        } else {
            C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--uploadAttachment---");
            Iterator<Attachment> it = attachment2.iterator();
            z11 = false;
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 26) {
                    if (next.getAtt_voice() != null) {
                        C6335d.m22919d().m23008u().mo22907e("NoteSyncLoader", "----attachment.getAtt_voice()---path=" + next.getAtt_voice().getLocal_Path() + "---objectid2==" + next.getAtt_voice().getObjectId2());
                        if (next.getAtt_voice() != null && next.getAtt_voice().getStatus() == 2) {
                            C6335d.m22919d().m23008u().mo22907e("NoteSyncLoader", "----attachment.getAtt_voice().getStatus() == 2---");
                        } else if (!TextUtils.isEmpty(next.getAtt_voice().getObjectId2()) || TextUtils.isEmpty(next.getAtt_voice().getLocal_Path())) {
                            next.getAtt_voice().setLocal_Path(null);
                        } else {
                            String local_Path = next.getAtt_voice().getLocal_Path();
                            File file = new File(local_Path);
                            if (UriFile.factory().mo22838a(this.f62284a, file.exists() ? Uri.fromFile(file) : Uri.parse(local_Path)) == null) {
                                C6335d.m22919d().m23008u().mo22907e("NoteSyncLoader", "--attachment.getAtt_voice()--uriFile == null---");
                            } else {
                                UploadAttachment uploadAttachment = new UploadAttachment();
                                uploadAttachment.setAttachment(next);
                                uploadAttachment.setIsUploaded(0);
                                uploadAttachment.setId(note.getCid());
                                uploadAttachment.setFrom(C10883e.f36851e);
                                uploadAttachment.setAttachmentType(26);
                                this.f62292i.post(new d(uploadAttachment));
                                z11 = true;
                            }
                        }
                    }
                } else if (next.getAttachmentType() == 29 && next.getAtt_video() != null) {
                    C6335d.m22919d().m23008u().mo22907e("NoteSyncLoader", "----attachment.getAtt_video()---path=" + next.getAtt_video().getFile_path() + "---objectid2==" + next.getAtt_video().getObjectId2());
                    if (next.getAtt_video() != null && next.getAtt_video().getStatus() == 2) {
                        C6335d.m22919d().m23008u().mo22907e("NoteSyncLoader", "----attachment.getAtt_video().getStatus() == 2---");
                    } else if (!TextUtils.isEmpty(next.getAtt_video().getObjectId2()) || TextUtils.isEmpty(next.getAtt_video().getFile_path())) {
                        next.getAtt_video().setFile_path(null);
                    } else {
                        String file_path = next.getAtt_video().getFile_path();
                        File file2 = new File(file_path);
                        if (UriFile.factory().mo22838a(this.f62284a, file2.exists() ? Uri.fromFile(file2) : Uri.parse(file_path)) == null) {
                            C6335d.m22919d().m23008u().mo22907e("NoteSyncLoader", "--attachment.getAtt_video()--uriFile == null---");
                        } else {
                            UploadAttachment uploadAttachment2 = new UploadAttachment();
                            uploadAttachment2.setAttachment(next);
                            uploadAttachment2.setIsUploaded(0);
                            uploadAttachment2.setId(note.getCid());
                            uploadAttachment2.setFrom(C10883e.f36851e);
                            uploadAttachment2.setAttachmentType(29);
                            this.f62292i.post(new e(uploadAttachment2));
                            z11 = true;
                        }
                    }
                }
            }
        }
        if (z11) {
            C8725h3.m33459d().m33460a(cid2, 3);
            C8725h3.m33459d().m33465g("");
            this.f62291h = false;
            return;
        }
        if (note.getEditorData() != null) {
            note.setPicture_uploaded(1);
        } else {
            boolean zM67619x = m67619x(note);
            C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "--NoteSyncLoader--uploadImageSuccess=" + zM67619x);
            note.setPicture_uploaded(zM67619x ? 1 : 0);
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String notebookCid = note.getNotebookCid();
        String title = note.getTitle();
        String content = note.getContent();
        ContentItems contentItems = new ContentItems(this.f62284a);
        contentItems.setContentText(note.getContent());
        ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
        String strM86995b9 = C21883s.m86995b9(cid2);
        HashMap map = new HashMap();
        Note noteM67335w = C17337i.m67293t(this.f62284a).m67335w(note.getCid());
        if (noteM67335w != null && noteM67335w.getEditStatus() == 4) {
            note.setNotebookCid(noteM67335w.getNotebookCid());
            note.setTop(noteM67335w.getTop());
            note.setSort(noteM67335w.getSort());
        }
        if (!C26115u.m106829l(puid)) {
            map.put("puid", puid);
        }
        map.put("version", note.getVersion() + "");
        String str4 = "0";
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
        EditorData editorData = note.getEditorData();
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
        map.put("top", note.getTop() + "");
        map.put("category", note.getCategory() + "");
        if (note.getSort() != 0.0d) {
            map.put("sort", note.getSort() + "");
        }
        map.put("isRtf", note.getIsRtf() + "");
        if (note.getEditStatus() == 4) {
            map.put("action", "2");
        } else {
            map.put("action", note.getAction() + "");
        }
        map.put("resourcesType", note.getResourcesType() + "");
        map.put("resourcesId", note.getResourcesId());
        String str5 = "extension";
        if (note.getCategory() != 2) {
            map.put("extension", note.getExtension());
        }
        map.put("transInfo", note.getTransInfo());
        if (C26115u.m106829l(note.getTag())) {
            map.put("tag", "");
        } else {
            map.put("tag", note.getTag());
        }
        if (TextUtils.isEmpty(note.getAdditionCoopResource())) {
            map.put("additionCoopResource", "");
        } else {
            map.put("additionCoopResource", note.getAdditionCoopResource());
        }
        if (note.isCooperate()) {
            JSONObject jSONObject = new JSONObject();
            if (note.getAttachments() != null && (attachment = note.getAttachment()) != null && !attachment.isEmpty()) {
                Iterator<Attachment> it2 = attachment.iterator();
                while (it2.hasNext()) {
                    Attachment next2 = it2.next();
                    String str6 = str4;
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
                    str4 = str6;
                }
            }
            str = str4;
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
                                str3 = str5;
                                try {
                                    sb2.append("file://");
                                    sb2.append(localPath);
                                    localPath = sb2.toString();
                                } catch (JSONException e13) {
                                    e = e13;
                                    e.printStackTrace();
                                    it3 = it4;
                                    str5 = str3;
                                }
                            } else {
                                str3 = str5;
                            }
                            jSONObject.put(localPath, imgUrl);
                        } catch (JSONException e14) {
                            e = e14;
                            str3 = str5;
                        }
                        it3 = it4;
                        str5 = str3;
                    }
                }
            }
            str2 = str5;
            map.put("replaceCoopResource", jSONObject.toString());
        } else {
            str = "0";
            str2 = "extension";
            map.put("replaceCoopResource", "");
        }
        if (C26115u.m106829l(note.getCoopResource())) {
            map.put(C17346r.f61987I, "");
        } else {
            String strM73109f = C18593k.m73109f(C18593k.m73110g(note.getCoopResource(), noteImages, note.getCid()), note.getAttachment(), note.getCid());
            note.setCoopResource(strM73109f);
            map.put(C17346r.f61987I, strM73109f);
        }
        if (note.getAttachments() != null) {
            ArrayList<Attachment> attachment5 = note.getAttachment();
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
        map.put(C17346r.f61989K, note.getIsNewNote() + "");
        map.put(C17346r.f61990L, note.getIsCover() + "");
        map.put("delete", note.getEditStatus() == 2 ? "1" : str);
        try {
            ArrayList arrayList = new ArrayList();
            if (noteImages != null) {
                try {
                    if (noteImages.size() > 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (NoteImage noteImage : noteImages) {
                            if (TextUtils.isEmpty(noteImage.getImgUrl())) {
                                arrayList.add(noteImage);
                            } else {
                                jSONObject2.put(noteImage.getCode(), noteImage.getImgUrl());
                            }
                        }
                        map.put("files_url", jSONObject2.toString());
                    } else {
                        map.put("files_url", "");
                    }
                    String strM135960h = C33627c.m135960h(strM86995b9, map);
                    C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--serverResponse==" + strM135960h);
                    if (TextUtils.isEmpty(strM135960h)) {
                        this.f62291h = false;
                        C8725h3.m33459d().m33460a(cid2, 2);
                        C8725h3.m33459d().m33465g("");
                        EventBus.getDefault().post(new C32603a0(note.getCid(), 2));
                        return;
                    }
                    JSONObject jSONObject3 = new JSONObject(strM135960h);
                    try {
                        if (jSONObject3.optInt("result", 0) == 1) {
                            try {
                                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("data");
                                String strOptString = jSONObjectOptJSONObject.optString("action");
                                try {
                                    if (TextUtils.isEmpty(strOptString)) {
                                        try {
                                            int iOptInt = jSONObjectOptJSONObject.optInt("version");
                                            long jOptLong = jSONObjectOptJSONObject.optLong("updateTime");
                                            double dOptDouble = jSONObjectOptJSONObject.optDouble("sort");
                                            note.setVersion(iOptInt);
                                            note.setUpdateTime(jOptLong);
                                            note.setAction(0);
                                            note.setIsNormalSave(0);
                                            note.setHejiCid("");
                                            note.setAdditionCoopResource("");
                                            if (dOptDouble > 0.0d) {
                                                note.setSort(dOptDouble);
                                            }
                                            String strOptString2 = jSONObjectOptJSONObject.optString(str2);
                                            if (!TextUtils.isEmpty(strOptString2)) {
                                                note.setExtension(strOptString2);
                                            }
                                            m67618w(jSONObjectOptJSONObject.optJSONArray("imgs"));
                                            if (m67612o(note)) {
                                                this.f62291h = false;
                                                C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "--cid=" + cid2 + "--isLocalChanged=true");
                                                C8725h3.m33459d().m33460a(cid2, 2);
                                                C8725h3.m33459d().m33465g("");
                                                EventBus.getDefault().post(new C32603a0(note.getCid(), 2));
                                                return;
                                            }
                                            this.f62285b.m67297H(note);
                                        } catch (Exception e16) {
                                            e = e16;
                                            i11 = 1;
                                            z13 = false;
                                            e.printStackTrace();
                                            C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--e=" + e);
                                            z12 = z13;
                                            if (i11 != 1) {
                                            }
                                            EventBus.getDefault().post(new C32603a0(note.getCid(), i11));
                                            this.f62291h = (this.f62291h || z12) ? false : true;
                                        }
                                    } else {
                                        try {
                                            if ("update".equals(strOptString)) {
                                                Note note2 = (Note) C40262a.m163448a(jSONObjectOptJSONObject.optString("note"), Note.class);
                                                if (note2 != null && !TextUtils.isEmpty(note2.getCid())) {
                                                    note2.setPicture_uploaded(note.getPicture_uploaded());
                                                    note2.setAttachTitles(note.getAttachTitles());
                                                    note2.setHejiCid("");
                                                    if (m67612o(note)) {
                                                        this.f62291h = false;
                                                        C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "--cid=" + cid2 + "--isLocalChanged=true---action=update");
                                                        C8725h3.m33459d().m33460a(cid2, 2);
                                                        C8725h3.m33459d().m33465g("");
                                                        EventBus.getDefault().post(new C32603a0(note.getCid(), 2));
                                                        return;
                                                    }
                                                    m67609l(note2);
                                                }
                                            } else if ("delete".equals(strOptString)) {
                                                this.f62285b.m67307R(note);
                                            } else if ("check".equals(strOptString)) {
                                                if (this.f62287d.exist(note.getNotebookCid())) {
                                                    z12 = true;
                                                    i11 = 1;
                                                } else {
                                                    this.f62285b.m67307R(note);
                                                }
                                            }
                                            z12 = false;
                                            i11 = 1;
                                        } catch (Exception e17) {
                                            e = e17;
                                            i11 = 1;
                                            z13 = false;
                                            e.printStackTrace();
                                            C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--e=" + e);
                                            z12 = z13;
                                            if (i11 != 1) {
                                            }
                                            EventBus.getDefault().post(new C32603a0(note.getCid(), i11));
                                            this.f62291h = (this.f62291h || z12) ? false : true;
                                        }
                                    }
                                    z12 = false;
                                    i11 = 1;
                                } catch (Exception e18) {
                                    e = e18;
                                }
                            } catch (Exception e19) {
                                e = e19;
                                i11 = 1;
                                z13 = true;
                                e.printStackTrace();
                                C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--e=" + e);
                                z12 = z13;
                                if (i11 != 1) {
                                }
                                EventBus.getDefault().post(new C32603a0(note.getCid(), i11));
                                this.f62291h = (this.f62291h || z12) ? false : true;
                            }
                        } else {
                            z12 = true;
                            i11 = 2;
                        }
                    } catch (Exception e21) {
                        e = e21;
                        i11 = 2;
                        z13 = true;
                        e.printStackTrace();
                        C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--e=" + e);
                        z12 = z13;
                        if (i11 != 1) {
                        }
                        EventBus.getDefault().post(new C32603a0(note.getCid(), i11));
                        this.f62291h = (this.f62291h || z12) ? false : true;
                    }
                } catch (Exception e22) {
                    e = e22;
                    i11 = 2;
                    z13 = true;
                    e.printStackTrace();
                    C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--e=" + e);
                    z12 = z13;
                    if (i11 != 1) {
                    }
                    EventBus.getDefault().post(new C32603a0(note.getCid(), i11));
                    this.f62291h = (this.f62291h || z12) ? false : true;
                }
            }
        } catch (Exception e23) {
            e = e23;
        }
        if (i11 != 1) {
            C8725h3.m33459d().m33464f(note.getCid());
        } else {
            C8725h3.m33459d().m33460a(cid2, 2);
            C8725h3.m33459d().m33465g("");
        }
        EventBus.getDefault().post(new C32603a0(note.getCid(), i11));
        this.f62291h = (this.f62291h || z12) ? false : true;
    }

    /* renamed from: u */
    public final NoteImage m67616u(final NoteImage serverNoteImage) {
        if (serverNoteImage == null || TextUtils.isEmpty(serverNoteImage.getCode())) {
            return null;
        }
        NoteImage noteImageM163666m = this.f62286c.m163666m(serverNoteImage.getCode());
        if (noteImageM163666m != null) {
            if (TextUtils.equals(serverNoteImage.getImgUrl(), noteImageM163666m.getImgUrl())) {
                serverNoteImage = noteImageM163666m;
            } else {
                serverNoteImage.setLocalPath(noteImageM163666m.getLocalPath());
                this.f62286c.m163676y(serverNoteImage);
            }
            String localPath = serverNoteImage.getLocalPath();
            if (!TextUtils.isEmpty(localPath) && new File(localPath).isFile()) {
                return null;
            }
        }
        String strM4697f = C3030c.m4697f(serverNoteImage.getImgUrl());
        serverNoteImage.setLocalPath(strM4697f);
        File file = new File(strM4697f);
        this.f62286c.m163676y(serverNoteImage);
        if (file.isFile()) {
            return null;
        }
        return serverNoteImage;
    }

    /* renamed from: h */
    public static synchronized C17374p m67600h(Context context) {
        try {
            if (f62282o == null) {
                f62282o = new C17374p(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f62282o;
    }

    /* renamed from: t */
    public static ParameterizedType m67602t(final Class raw, final Type... args) {
        return new f(args, raw);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        r5 = false;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<String> m67603e(List<NoteVersion> listNoteVersion, List<Note> listLocalChanged) {
        boolean z11;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        while (i12 < listNoteVersion.size()) {
            NoteVersion noteVersion = listNoteVersion.get(i12);
            int i13 = 0;
            while (true) {
                if (i13 >= listLocalChanged.size()) {
                    break;
                }
                Note note = listLocalChanged.get(i13);
                long updateTime = note.getUpdateTime() / 1000;
                long updateTime2 = noteVersion.getUpdateTime() / 1000;
                if (!TextUtils.equals(noteVersion.getNoteCid(), note.getCid())) {
                    i13++;
                } else if (noteVersion.getDeleted() != 1 && updateTime2 <= updateTime) {
                    listNoteVersion.remove(noteVersion);
                    i12--;
                    z11 = true;
                } else {
                    listLocalChanged.remove(note);
                }
            }
            if (!z11) {
                if (noteVersion.getDeleted() == 1) {
                    listNoteVersion.remove(noteVersion);
                    i12--;
                    Note noteM67335w = this.f62285b.m67335w(noteVersion.getNoteCid());
                    if (noteM67335w != null) {
                        this.f62285b.m67307R(noteM67335w);
                    }
                } else {
                    arrayList.add(noteVersion.getNoteCid());
                }
            }
            i12++;
        }
        List<Note> listM67334v = this.f62285b.m67334v(arrayList);
        if (!listM67334v.isEmpty()) {
            while (i11 < listNoteVersion.size()) {
                NoteVersion noteVersion2 = listNoteVersion.get(i11);
                Iterator<Note> it = listM67334v.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Note next = it.next();
                        if (TextUtils.equals(noteVersion2.getNoteCid(), next.getCid())) {
                            if (noteVersion2.getVersion() <= next.getVersion()) {
                                listNoteVersion.remove(noteVersion2);
                                arrayList.remove(noteVersion2.getNoteCid());
                                i11--;
                            }
                        }
                    }
                }
                i11++;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap m67605g(String path) {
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

    /* renamed from: i */
    public final void m67606i(String noteCids) {
        boolean zM67610m;
        String strM135960h;
        String strM87067g6 = C21883s.m87067g6(this.f62284a, "", "", 1, 30, 1000);
        try {
            HashMap map = new HashMap();
            map.put(EpubSharedNoteActivity.f26865a, noteCids);
            C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--getNoteFromServer==noteCids===" + noteCids);
            strM135960h = C33627c.m135960h(strM87067g6, map);
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--getNoteFromServer==e===" + e11);
            zM67610m = false;
        }
        if (TextUtils.isEmpty(strM135960h)) {
            this.f62291h = false;
            C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--getNoteFromServer==response===" + ((Object) null));
            return;
        }
        JSONObject jSONObject = new JSONObject(strM135960h);
        if (jSONObject.optInt("result", 0) == 0) {
            this.f62291h = false;
            C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--getNoteFromServer==response===" + strM135960h);
            return;
        }
        TListData tListData = (TListData) C40262a.m163449b(jSONObject.optString("data"), m67602t(TListData.class, Note.class));
        if (tListData != null) {
            zM67610m = m67610m(tListData.getList());
            this.f62291h = zM67610m && this.f62291h;
            return;
        }
        this.f62291h = false;
        C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--getNoteFromServer==response===" + strM135960h);
    }

    /* renamed from: l */
    public final void m67609l(Note note) {
        if (note == null) {
            return;
        }
        this.f62285b.m67297H(note);
        m67617v(note);
    }

    /* renamed from: m */
    public final boolean m67610m(List<Note> notes) {
        if (notes == null || notes.isEmpty()) {
            return true;
        }
        for (Note note : notes) {
            ArrayList<Attachment> attachment = note.getAttachment();
            if (attachment != null && !attachment.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<Attachment> it = attachment.iterator();
                while (it.hasNext()) {
                    String strM31747b = C8280a.m31747b(it.next());
                    if (!TextUtils.isEmpty(strM31747b)) {
                        jSONArray.put(strM31747b);
                    }
                }
                if (jSONArray.length() > 0) {
                    note.setAttachTitles(jSONArray.toString());
                }
            }
        }
        return this.f62285b.m67298I(notes);
    }

    /* renamed from: o */
    public final boolean m67612o(Note note) {
        Note noteM67335w = C17337i.m67293t(this.f62284a).m67335w(note.getCid());
        ContentItems contentItems = new ContentItems(this.f62284a);
        contentItems.setContentText(noteM67335w.getContent());
        ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
        ArrayList<Attachment> attachment = noteM67335w.getAttachment();
        ContentItems contentItems2 = new ContentItems(this.f62284a);
        contentItems2.setContentText(note.getContent());
        ArrayList<NoteImage> noteImages2 = contentItems2.getNoteImages();
        ArrayList<Attachment> attachment2 = note.getAttachment();
        int size = noteImages == null ? 0 : noteImages.size();
        int size2 = noteImages2 == null ? 0 : noteImages2.size();
        int size3 = attachment == null ? 0 : attachment.size();
        int size4 = attachment2 == null ? 0 : attachment2.size();
        if (size != size2) {
            C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "isLocalChanged--size1=" + size + "--size2=" + size2);
            return true;
        }
        if (size3 != size4) {
            C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "isLocalChanged--length1=" + size3 + "--length2=" + size4);
            return true;
        }
        if (noteImages != null && noteImages2 != null) {
            for (int i11 = 0; i11 < noteImages.size(); i11++) {
                NoteImage noteImage = noteImages.get(i11);
                NoteImage noteImage2 = noteImages2.get(i11);
                if (!TextUtils.equals(noteImage.getCode(), noteImage2.getCode())) {
                    C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "isLocalChanged--noteImage.getCode()=" + noteImage.getCode() + "--noteImage1.getCode()=" + noteImage2.getCode());
                    return true;
                }
            }
        }
        if (attachment != null && attachment2 != null) {
            for (int i12 = 0; i12 < attachment.size(); i12++) {
                Attachment attachment3 = attachment.get(i12);
                Attachment attachment4 = attachment2.get(i12);
                if ((attachment3.getAttachmentType() > 0 || attachment4.getAttachmentType() > 0) && !attachment3.compareTo(attachment4)) {
                    try {
                        C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "isLocalChanged--attachment=" + C41243d.m166798a().m107913D(attachment3) + "--attachment1=" + C41243d.m166798a().m107913D(attachment4));
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "isLocalChanged--e=" + e11.getMessage());
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: p */
    public boolean m67613p() {
        return this.f62288e;
    }

    /* renamed from: s */
    public final String m67615s() {
        if (C33960f.m137136l(this.f62284a)) {
            String uid = AccountManager.m97946E().m97969F().getUid();
            return (TextUtils.isEmpty(uid) || "guest".equals(uid) || !m67608k()) ? "false" : C40111a.f146200j;
        }
        EventBus.getDefault().postSticky(new C32617o(null, System.currentTimeMillis(), this.f62291h, false));
        return "false";
    }

    /* renamed from: v */
    public void m67617v(Note note) {
        ArrayList<NoteImage> imgs;
        if (note == null || (imgs = note.getImgs()) == null) {
            return;
        }
        Iterator<NoteImage> it = imgs.iterator();
        while (it.hasNext()) {
            m67616u(it.next());
        }
    }

    /* renamed from: w */
    public final void m67618w(JSONArray ja2) {
        if (ja2 == null || ja2.length() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < ja2.length(); i11++) {
            NoteImage noteImageM67616u = m67616u((NoteImage) C41243d.m166798a().m107935r(ja2.optJSONObject(i11).toString(), NoteImage.class));
            if (noteImageM67616u != null) {
                arrayList.add(noteImageM67616u);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x004a A[SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m67619x(Note note) {
        ContentItems contentItems = new ContentItems(this.f62284a);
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
                C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "--NoteSyncLoader--uploadNoteImage--uploadNoteImage=" + noteImage2.getLocalPath());
                try {
                    File file = new File(noteImage2.getLocalPath());
                    if (file.exists()) {
                        if (!noteImage2.isUploadOriginal() && file.length() > 204800 && !noteImage2.getLocalPath().contains("chaoxing")) {
                            String strM91543h = C22802x.m91543h(noteImage2.getLocalPath());
                            if (!TextUtils.isEmpty(strM91543h)) {
                                if (new File(strM91543h).exists()) {
                                    noteImage2.setLocalPath(strM91543h);
                                    if (!TextUtils.isEmpty(C22798v.m91501r(this.f62284a, noteImage2, null))) {
                                    }
                                } else {
                                    C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader---uploadNoteImage----!file.exists()--");
                                }
                            }
                        } else if (!TextUtils.isEmpty(C22798v.m91501r(this.f62284a, noteImage2, null))) {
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

    public C17374p(Context context) {
        this.f62284a = context;
        this.f62285b = C17337i.m67293t(context);
        this.f62286c = C40302u.m163653k(context);
        this.f62287d = C17334f.m67173u(context);
    }

    /* renamed from: j */
    public final void m67607j(List<String> listNeedUpdate) {
        int i11;
        C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader----getNoteList----");
        if (listNeedUpdate != null && !listNeedUpdate.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList();
            int size = listNeedUpdate.size();
            if (size % 30 == 0) {
                i11 = size / 30;
            } else {
                i11 = (size / 30) + 1;
            }
            int i12 = 0;
            while (i12 < i11) {
                StringBuilder sb2 = new StringBuilder();
                int i13 = i12 + 1;
                int i14 = i13 * 30;
                if (i14 > size) {
                    i14 = size;
                }
                for (int i15 = i12 * 30; i15 < i14; i15++) {
                    sb2.append(listNeedUpdate.get(i15));
                    sb2.append(",");
                }
                if (sb2.length() > 0) {
                    arrayList.add(sb2.toString());
                }
                i12 = i13;
            }
            for (String str : arrayList) {
                if (!m67611n()) {
                    this.f62291h = false;
                    return;
                }
                m67606i(str);
            }
        }
    }

    /* renamed from: k */
    public final boolean m67608k() throws SQLiteException, IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
        C6335d.m22919d().mo22935D("getNoteVersionList...");
        List<Note> listM67294A = this.f62285b.m67294A();
        int iM67328o = this.f62285b.m67328o();
        int size = listM67294A.size();
        List<String> arrayList = new ArrayList<>();
        this.f62289f = C22775j0.m91365d(this.f62284a, f62280m + AccountManager.m97946E().m97969F().getPuid(), 0L);
        this.f62290g = C22775j0.m91367f(this.f62284a, f62281n + AccountManager.m97946E().m97969F().getPuid(), "");
        int i11 = 0;
        int i12 = 1;
        while (i11 != 1) {
            if (!m67611n()) {
                return false;
            }
            String strM87262t6 = C21883s.m87262t6(this.f62289f + "", this.f62290g + "", "500", i12);
            C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--getNoteVersionList==url=" + strM87262t6);
            try {
                String strM135959g = C33627c.m135959g(strM87262t6);
                if (TextUtils.isEmpty(strM135959g)) {
                    return false;
                }
                C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--getNoteVersionList==response=" + strM135959g);
                TData tData = (TData) C41243d.m166798a().m107936s(strM135959g, new c().m2969g());
                if (tData.getResult() != 1 || tData.getData() == null) {
                    return false;
                }
                if (((DataListBean) tData.getData()).getList() == null || ((DataListBean) tData.getData()).getList().isEmpty()) {
                    if (i12 == 1 && this.f62293j < 3 && ((DataListBean) tData.getData()).getRealCount() - (size + iM67328o) > 20) {
                        this.f62293j++;
                        C22775j0.m91372k(this.f62284a, f62280m + AccountManager.m97946E().m97969F().getPuid());
                        C22775j0.m91372k(this.f62284a, f62281n + AccountManager.m97946E().m97969F().getPuid());
                        return m67608k();
                    }
                }
                if (((DataListBean) tData.getData()).getList() != null) {
                    List<String> listM67603e = m67603e(((DataListBean) tData.getData()).getList(), listM67294A);
                    if (!listM67603e.isEmpty()) {
                        arrayList.addAll(listM67603e);
                    }
                }
                this.f62290g = ((DataListBean) tData.getData()).getLastAuxValue();
                int lastPage = ((DataListBean) tData.getData()).getLastPage();
                this.f62289f = ((DataListBean) tData.getData()).getLastUpdateTime();
                i11 = lastPage;
                i12 = 0;
            } catch (Exception e11) {
                e11.printStackTrace();
                C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--getNoteVersionList==catch e==" + e11.getMessage());
                return false;
            }
        }
        this.f62291h = this.f62291h;
        if (!listM67294A.isEmpty()) {
            Iterator<Note> it = listM67294A.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Note next = it.next();
                if (!m67611n()) {
                    this.f62291h = false;
                    break;
                }
                m67604f(next);
            }
        }
        m67607j(arrayList);
        if (this.f62291h) {
            C8725h3.m33459d().m33461b();
            C6335d.m22919d().m23008u().mo22909i("NoteSyncLoader", "---NoteSyncLoader--getNoteVersionList==-lastUpdateTime=" + this.f62289f + "--lastAuxValue==" + this.f62290g);
            Context context = this.f62284a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f62280m);
            sb2.append(AccountManager.m97946E().m97969F().getPuid());
            C22775j0.m91370i(context, sb2.toString(), Long.valueOf(this.f62289f));
            C22775j0.m91371j(this.f62284a, f62281n + AccountManager.m97946E().m97969F().getPuid(), this.f62290g);
            List<NoteBook> listM67221p = this.f62287d.m67221p(1);
            if (listM67221p != null && !listM67221p.isEmpty()) {
                for (NoteBook noteBook : listM67221p) {
                    noteBook.setCanSync(0);
                    this.f62287d.m67208i0(noteBook);
                }
                C17373o.m67576n(this.f62284a).m67592x();
            }
        }
        if (listM67294A.isEmpty() && arrayList.isEmpty()) {
            EventBus.getDefault().postSticky(new C32617o(null, System.currentTimeMillis(), this.f62291h, false));
        } else {
            EventBus.getDefault().postSticky(new C32617o(null, System.currentTimeMillis(), this.f62291h, true));
        }
        return this.f62291h;
    }

    /* renamed from: n */
    public final boolean m67611n() {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (!TextUtils.isEmpty(uid) && !"guest".equals(uid)) {
            return true;
        }
        return false;
    }

    /* renamed from: r */
    public void m67614r(InterfaceC40499d callback) {
        C6335d.m22919d().mo22935D("sync..");
        if (this.f62288e) {
            return;
        }
        C40496a.m164887c().mo31222a(new b()).mo31205b(new a(callback));
    }
}
