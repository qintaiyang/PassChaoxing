package com.chaoxing.mobile.note.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import bw.C3030c;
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
import com.chaoxing.mobile.note.p238ui.CreateNoteFragment;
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
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.manager.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17364f {

    /* renamed from: f */
    public static final int f62193f = 1920;

    /* renamed from: a */
    public Context f62194a;

    /* renamed from: b */
    public C17337i f62195b;

    /* renamed from: c */
    public C40302u f62196c;

    /* renamed from: d */
    public C17334f f62197d;

    /* renamed from: e */
    public Handler f62198e = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.f$a */
    public class a implements InterfaceC40498c<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ Note[] f62199a;

        public a(final Note[] val$params) {
            this.f62199a = val$params;
        }

        /* renamed from: a */
        public TData<String> m67501a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM67498l = C17364f.this.m67498l(this.f62199a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM67498l;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM67501a = m67501a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM67501a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.f$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        public b(final UploadAttachment val$uploadAttachment) {
            this.val$uploadAttachment = val$uploadAttachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8700c4.m33018k(C17364f.this.f62194a).m33022g(this.val$uploadAttachment);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.f$c */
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
            C8780s3.m34062s(C17364f.this.f62194a).m34069l(this.val$uploadAttachment);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: g */
    public static int m67488g(String path) {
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

    /* JADX WARN: Removed duplicated region for block: B:174:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0592  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TData<String> m67498l(Note... noteArr) {
        Note note;
        boolean z11;
        int i11;
        String strOptString;
        boolean z12;
        int i12;
        String strM135960h;
        if (!C33960f.m137136l(this.f62194a) || (note = noteArr[0]) == null || TextUtils.equals(note.getCid(), CreateNoteFragment.f63284u2) || AccountManager.m97946E().m98012c0() || !m67493f()) {
            return null;
        }
        String cid = note.getCid();
        int iM33463e = C8725h3.m33459d().m33463e(cid);
        C26110p.m106690a(this.f62194a.getApplicationContext(), "---CooperateNoteUploadLoader----currentStatus=====" + iM33463e);
        if (iM33463e == 0) {
            return null;
        }
        C26110p.m106690a(this.f62194a.getApplicationContext(), "---CooperateNoteUploadLoader----noteCid=====" + cid + "---------note.getEditStatus()===" + note.getEditStatus());
        C8725h3.m33459d().m33460a(cid, 0);
        EventBus.getDefault().post(new C32603a0(cid, 0));
        if (note.getEditorData() != null && note.getEditStatus() != 4 && !TextUtils.isEmpty(note.getEditorData().getContent())) {
            String strM29099m = C7684a.m29093o(this.f62194a).m29099m(note.getEditorData().getContent());
            if (TextUtils.isEmpty(strM29099m)) {
                C26110p.m106690a(this.f62194a.getApplicationContext(), "---CooperateNoteUploadLoader----note=====null");
                C8725h3.m33459d().m33460a(cid, 2);
                C8725h3.m33459d().m33465g("");
                EventBus.getDefault().post(new C32603a0(cid, 2));
                return null;
            }
            note.getEditorData().setContent(strM29099m);
        }
        ArrayList<Attachment> attachment = note.getAttachment();
        if (attachment == null || attachment.isEmpty()) {
            z11 = false;
        } else {
            Iterator<Attachment> it = attachment.iterator();
            z11 = false;
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 26) {
                    if (next.getAtt_voice() == null || next.getAtt_voice().getStatus() != 2) {
                        if (!TextUtils.isEmpty(next.getAtt_voice().getObjectId2()) || TextUtils.isEmpty(next.getAtt_voice().getLocal_Path())) {
                            next.getAtt_voice().setLocal_Path(null);
                        } else {
                            UploadAttachment uploadAttachment = new UploadAttachment();
                            uploadAttachment.setAttachment(next);
                            uploadAttachment.setIsUploaded(0);
                            uploadAttachment.setId(note.getCid());
                            uploadAttachment.setFrom(C10883e.f36851e);
                            uploadAttachment.setAttachmentType(26);
                            this.f62198e.post(new b(uploadAttachment));
                            z11 = true;
                        }
                    }
                } else if (next.getAttachmentType() == 29 && (next.getAtt_video() == null || next.getAtt_video().getStatus() != 2)) {
                    if (!TextUtils.isEmpty(next.getAtt_video().getObjectId2()) || TextUtils.isEmpty(next.getAtt_video().getFile_path())) {
                        next.getAtt_video().setFile_path(null);
                    } else {
                        UploadAttachment uploadAttachment2 = new UploadAttachment();
                        uploadAttachment2.setAttachment(next);
                        uploadAttachment2.setIsUploaded(0);
                        uploadAttachment2.setId(note.getCid());
                        uploadAttachment2.setFrom(C10883e.f36851e);
                        uploadAttachment2.setAttachmentType(29);
                        this.f62198e.post(new c(uploadAttachment2));
                        z11 = true;
                    }
                }
            }
        }
        if (z11) {
            C8725h3.m33459d().m33460a(cid, 3);
            C8725h3.m33459d().m33465g("");
            return null;
        }
        if (note.getEditorData() != null) {
            note.setPicture_uploaded(1);
        } else {
            boolean zM67500n = m67500n(note);
            C26110p.m106690a(this.f62194a.getApplicationContext(), "---CooperateNoteUploadLoader----uploadImageSuccess=====" + zM67500n);
            note.setPicture_uploaded(zM67500n ? 1 : 0);
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String notebookCid = note.getNotebookCid();
        String title = note.getTitle();
        String content = note.getContent();
        int top2 = note.getTop();
        ContentItems contentItems = new ContentItems(this.f62194a);
        contentItems.setContentText(note.getContent());
        ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
        String strM86995b9 = C21883s.m86995b9(cid);
        HashMap map = new HashMap();
        Note noteM67335w = C17337i.m67293t(this.f62194a).m67335w(note.getCid());
        if (noteM67335w != null && noteM67335w.getEditStatus() == 4) {
            note.setNotebookCid(noteM67335w.getNotebookCid());
            note.setTop(noteM67335w.getTop());
            note.setSort(noteM67335w.getSort());
        }
        if (!C26115u.m106829l(puid)) {
            map.put("puid", puid);
        }
        map.put("version", note.getVersion() + "");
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
        if (note.getAttachments() != null) {
            map.put("attachment", note.getAttachments());
        } else {
            map.put("attachment", "");
        }
        map.put("top", top2 + "");
        map.put("category", note.getCategory() + "");
        map.put("sort", note.getSort() + "");
        map.put("isRtf", note.getIsRtf() + "");
        if (note.getEditStatus() == 4) {
            map.put("action", "2");
        } else {
            map.put("action", note.getAction() + "");
        }
        map.put("resourcesType", note.getResourcesType() + "");
        map.put("resourcesId", note.getResourcesId());
        map.put("extension", note.getExtension());
        map.put("transInfo", note.getTransInfo());
        if (C26115u.m106829l(note.getTag())) {
            map.put("tag", "");
        } else {
            map.put("tag", note.getTag());
        }
        map.put("delete", note.getEditStatus() == 2 ? "1" : "0");
        try {
            ArrayList arrayList = new ArrayList();
            if (noteImages == null || noteImages.size() <= 0) {
                map.put("files_url", "");
            } else {
                JSONObject jSONObject = new JSONObject();
                for (NoteImage noteImage : noteImages) {
                    if (TextUtils.isEmpty(noteImage.getImgUrl())) {
                        arrayList.add(noteImage);
                    } else {
                        jSONObject.put(noteImage.getCode(), noteImage.getImgUrl());
                    }
                }
                map.put("files_url", jSONObject.toString());
            }
            strM135960h = C33627c.m135960h(strM86995b9, map);
            C26110p.m106693d(this.f62194a.getApplicationContext(), "---CooperateNoteUploadLoader----serverResponse=====" + strM135960h, "note");
        } catch (Exception e11) {
            e = e11;
            i11 = 2;
        }
        if (TextUtils.isEmpty(strM135960h)) {
            C8725h3.m33459d().m33460a(cid, 2);
            C8725h3.m33459d().m33465g("");
            EventBus.getDefault().post(new C32603a0(cid, 2));
            return null;
        }
        JSONObject jSONObject2 = new JSONObject(strM135960h);
        if (jSONObject2.optInt("result", 0) == 1) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                String strOptString2 = jSONObjectOptJSONObject.optString("action");
                if (TextUtils.isEmpty(strOptString2)) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("version");
                    long jOptLong = jSONObjectOptJSONObject.optLong("updateTime");
                    note.setVersion(iOptInt);
                    note.setUpdateTime(jOptLong);
                    note.setAction(0);
                    note.setIsNormalSave(0);
                    m67497k(jSONObjectOptJSONObject.optJSONArray("imgs"));
                    if (this.f62195b.exist(cid)) {
                        this.f62195b.m67297H(note);
                    }
                } else if ("update".equals(strOptString2)) {
                    Note note2 = (Note) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.optString("note"), Note.class);
                    if (note2 != null && !TextUtils.isEmpty(note2.getCid())) {
                        note2.setPicture_uploaded(note.getPicture_uploaded());
                        note2.setAttachTitles(note.getAttachTitles());
                        m67492e(note2);
                    }
                } else if ("delete".equals(strOptString2)) {
                    if (this.f62195b.exist(cid)) {
                        this.f62195b.m67307R(note);
                    }
                } else if ("check".equals(strOptString2) && this.f62195b.exist(cid)) {
                    if (!this.f62197d.exist(note.getNotebookCid())) {
                        this.f62195b.m67307R(note);
                    }
                }
                strOptString = null;
                z12 = false;
                i11 = 1;
            } catch (Exception e12) {
                e = e12;
                i11 = 1;
                e.printStackTrace();
                strOptString = null;
                z12 = true;
                TData<String> tData = new TData<>();
                if (z12) {
                }
                if (i11 != i12) {
                }
                EventBus.getDefault().post(new C32603a0(cid, i11));
                return tData;
            }
        } else {
            strOptString = jSONObject2.optString("errorMsg");
            z12 = true;
            i11 = 2;
        }
        TData<String> tData2 = new TData<>();
        if (z12) {
            i12 = 1;
            tData2.setResult(1);
        } else {
            i12 = 1;
            tData2.setResult(0);
            tData2.setErrorMsg(strOptString);
        }
        if (i11 != i12) {
            C8725h3.m33459d().m33464f(cid);
        } else {
            C8725h3.m33459d().m33460a(cid, 2);
            C8725h3.m33459d().m33465g("");
        }
        EventBus.getDefault().post(new C32603a0(cid, i11));
        return tData2;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap m67490c(String path) {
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
    public final String m67491d(String path) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        String str = options.outMimeType;
        return TextUtils.isEmpty(str) ? "" : str.substring(6, str.length());
    }

    /* renamed from: e */
    public final void m67492e(Note note) {
        if (note == null) {
            return;
        }
        m67496j(note);
        if (this.f62195b.exist(note.getCid())) {
            this.f62195b.m67297H(note);
        }
    }

    /* renamed from: h */
    public final Bitmap m67494h(Bitmap photoBM) {
        if (photoBM == null) {
            return null;
        }
        int width = photoBM.getWidth();
        int height = photoBM.getHeight();
        return height < width ? height > 1920 ? C26097c.m106592r(photoBM, 1920) : photoBM : width > 1920 ? C26097c.m106594t(photoBM, 1920) : photoBM;
    }

    /* renamed from: i */
    public final void m67495i(final NoteImage serverNoteImage) {
        if (serverNoteImage == null || TextUtils.isEmpty(serverNoteImage.getCode())) {
            return;
        }
        NoteImage noteImageM163666m = this.f62196c.m163666m(serverNoteImage.getCode());
        if (noteImageM163666m != null) {
            if (TextUtils.equals(serverNoteImage.getImgUrl(), noteImageM163666m.getImgUrl())) {
                serverNoteImage = noteImageM163666m;
            } else {
                serverNoteImage.setLocalPath(noteImageM163666m.getLocalPath());
                this.f62196c.m163676y(serverNoteImage);
            }
            String localPath = serverNoteImage.getLocalPath();
            if (!TextUtils.isEmpty(localPath) && new File(localPath).isFile()) {
                return;
            }
        }
        String strM4697f = C3030c.m4697f(serverNoteImage.getImgUrl());
        serverNoteImage.setLocalPath(strM4697f);
        File file = new File(strM4697f);
        this.f62196c.m163676y(serverNoteImage);
        file.isFile();
    }

    /* renamed from: j */
    public void m67496j(Note note) {
        ArrayList<NoteImage> imgs;
        if (note == null || (imgs = note.getImgs()) == null) {
            return;
        }
        Iterator<NoteImage> it = imgs.iterator();
        while (it.hasNext()) {
            m67495i(it.next());
        }
    }

    /* renamed from: k */
    public final void m67497k(JSONArray ja2) {
        if (ja2 == null || ja2.length() == 0) {
            return;
        }
        for (int i11 = 0; i11 < ja2.length(); i11++) {
            m67495i((NoteImage) C41243d.m166798a().m107935r(ja2.optJSONObject(i11).toString(), NoteImage.class));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x004a A[SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m67500n(Note note) {
        ContentItems contentItems = new ContentItems(this.f62194a);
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
                C26110p.m106690a(this.f62194a.getApplicationContext(), "---NoteUploadTask----uploadNoteImage---------uploadNoteImage=====" + noteImage2.getLocalPath());
                try {
                    File file = new File(noteImage2.getLocalPath());
                    if (file.exists()) {
                        if (noteImage2.isUploadOriginal() || file.length() <= 204800) {
                            C26110p.m106690a(this.f62194a.getApplicationContext(), "---NoteUploadTask----uploadNoteImage---------file=====" + file.getPath());
                            if (!TextUtils.isEmpty(C22798v.m91501r(this.f62194a, noteImage2, null))) {
                            }
                        } else {
                            String strM91543h = C22802x.m91543h(noteImage2.getLocalPath());
                            if (!TextUtils.isEmpty(strM91543h)) {
                                File file2 = new File(strM91543h);
                                if (file2.exists()) {
                                    noteImage2.setLocalPath(strM91543h);
                                    file = file2;
                                    C26110p.m106690a(this.f62194a.getApplicationContext(), "---NoteUploadTask----uploadNoteImage---------file=====" + file.getPath());
                                    if (!TextUtils.isEmpty(C22798v.m91501r(this.f62194a, noteImage2, null))) {
                                    }
                                } else {
                                    C26110p.m106690a(this.f62194a.getApplicationContext(), "---NoteUploadTask----uploadNoteImage---------!file.exists()");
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

    public C17364f(Context context) {
        this.f62194a = context;
        this.f62195b = C17337i.m67293t(context);
        this.f62196c = C40302u.m163653k(context);
        this.f62197d = C17334f.m67173u(context);
    }

    /* renamed from: b */
    public final ByteArrayOutputStream m67489b(Bitmap photoBM, String path) {
        String strM67491d = m67491d(path);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (TextUtils.equals(strM67491d, "png")) {
            photoBM.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
            return byteArrayOutputStream;
        }
        if (TextUtils.equals(strM67491d, "jpeg")) {
            photoBM.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
            return byteArrayOutputStream;
        }
        photoBM.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        return byteArrayOutputStream;
    }

    /* renamed from: f */
    public final boolean m67493f() {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (!TextUtils.isEmpty(uid) && !"guest".equals(uid)) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public void m67499m(InterfaceC40499d<TData<String>> callback, Note... params) {
        C40496a.m164887c().mo31222a(new a(params)).mo31205b(callback);
    }
}
