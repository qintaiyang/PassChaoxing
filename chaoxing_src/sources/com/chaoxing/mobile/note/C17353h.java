package com.chaoxing.mobile.note;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8780s3;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.p238ui.CreateCooperateNoteEditorFragment;
import com.chaoxing.mobile.note.p238ui.CreateNoteFragment;
import com.chaoxing.mobile.note.util.C18583a;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.util.C22762d;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22798v;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import fk.InterfaceC33095a;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17353h {

    /* renamed from: g */
    public static C17353h f62119g = null;

    /* renamed from: h */
    public static final String f62120h = "notedraft_last_update_time";

    /* renamed from: i */
    public static final int f62121i = 1920;

    /* renamed from: a */
    public Context f62122a;

    /* renamed from: e */
    public C17335g f62126e;

    /* renamed from: b */
    public List<String> f62123b = new ArrayList();

    /* renamed from: c */
    public boolean f62124c = false;

    /* renamed from: d */
    public boolean f62125d = false;

    /* renamed from: f */
    public Handler f62127f = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.h$a */
    public class a implements Observer<C32518b<TDataList<NoteDraft>>> {

        /* renamed from: a */
        public final /* synthetic */ String f62128a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.h$a$a, reason: collision with other inner class name */
        public class RunnableC42114a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C32518b val$apiResponse;

            public RunnableC42114a(final C32518b val$apiResponse) {
                this.val$apiResponse = val$apiResponse;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                C17353h.this.m67412s((TDataList) this.val$apiResponse.f125855c, aVar.f62128a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final String val$puid) {
            this.f62128a = val$puid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<NoteDraft>> apiResponse) {
            if (apiResponse.m132376g()) {
                new Thread(new RunnableC42114a(apiResponse)).start();
            } else if (apiResponse.m132373d()) {
                C17353h.this.f62125d = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.h$b */
    public class b implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40499d f62130a;

        public b(final InterfaceC40499d val$jobCallback) {
            this.f62130a = val$jobCallback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            InterfaceC40499d interfaceC40499d = this.f62130a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC40499d interfaceC40499d = this.f62130a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.h$c */
    public class c implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Note f62132a;

        public c(final Note val$note) {
            this.f62132a = val$note;
        }

        /* JADX WARN: Removed duplicated region for block: B:63:0x00bd A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0066 A[SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Boolean m67421a() {
            File file;
            NBSRunnableInstrumentation.preRunMethod(this);
            ContentItems contentItems = new ContentItems(C17353h.this.f62122a);
            contentItems.setContentText(this.f62132a.getContent());
            ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
            if (noteImages.isEmpty()) {
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            boolean z11 = true;
            if (this.f62132a.getEditStatus() != 2) {
                ArrayList arrayList = new ArrayList();
                if (noteImages.size() > 0) {
                    for (NoteImage noteImage : noteImages) {
                        if (TextUtils.isEmpty(noteImage.getImgUrl())) {
                            arrayList.add(noteImage);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    Boolean bool2 = Boolean.TRUE;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return bool2;
                }
                while (arrayList.size() > 0) {
                    NoteImage noteImage2 = (NoteImage) arrayList.get(0);
                    arrayList.remove(0);
                    if (!TextUtils.isEmpty(noteImage2.getLocalPath())) {
                        try {
                            file = new File(noteImage2.getLocalPath());
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        if (file.exists()) {
                            if (!noteImage2.isUploadOriginal() && file.length() > 204800) {
                                String strM91543h = C22802x.m91543h(noteImage2.getLocalPath());
                                if (!TextUtils.isEmpty(strM91543h)) {
                                    if (!new File(strM91543h).exists()) {
                                        z11 = false;
                                    } else {
                                        noteImage2.setLocalPath(strM91543h);
                                        if (!TextUtils.isEmpty(C22798v.m91501r(C17353h.this.f62122a, noteImage2, null))) {
                                        }
                                    }
                                }
                            } else if (!TextUtils.isEmpty(C22798v.m91501r(C17353h.this.f62122a, noteImage2, null))) {
                                z11 = false;
                            }
                        }
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM67421a = m67421a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM67421a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.h$d */
    public class d implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ Note f62134a;

        public d(final Note val$note) {
            this.f62134a = val$note;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            if (s11 == null) {
                return;
            }
            String attachments = this.f62134a.getAttachments() != null ? this.f62134a.getAttachments() : "";
            String content = this.f62134a.getEditorData() != null ? this.f62134a.getEditorData().getContent() : null;
            if (C26117w.m106867s(this.f62134a.getNote_uuid())) {
                if (TextUtils.isEmpty(this.f62134a.getCid())) {
                    String string = UUID.randomUUID().toString();
                    this.f62134a.setNote_uuid(string);
                    this.f62134a.setCid(string);
                } else {
                    Note note = this.f62134a;
                    note.setNote_uuid(note.getCid());
                }
            }
            C17353h.this.m67413t(AccountManager.m97946E().m97969F().getPuid(), this.f62134a.getNote_uuid(), this.f62134a.getCid(), this.f62134a.getNotebookCid(), this.f62134a.getTitle(), this.f62134a.getContent(), s11, attachments, content, this.f62134a.getIsRtf(), 0, 1, this.f62134a.getExtension(), this.f62134a.getIsNewNote(), this.f62134a.getCoopResource(), this.f62134a.getIsCover());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.h$e */
    public class e implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ Note f62136a;

        public e(final Note val$note) {
            this.f62136a = val$note;
        }

        /* renamed from: a */
        public String m67423a() {
            String string;
            NBSRunnableInstrumentation.preRunMethod(this);
            ContentItems contentItems = new ContentItems(C17353h.this.f62122a);
            contentItems.setContentText(this.f62136a.getContent());
            ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
            ArrayList arrayList = new ArrayList();
            if (noteImages != null && noteImages.size() > 0) {
                JSONObject jSONObject = new JSONObject();
                for (NoteImage noteImage : noteImages) {
                    if (TextUtils.isEmpty(noteImage.getImgUrl())) {
                        arrayList.add(noteImage);
                    } else {
                        try {
                            jSONObject.put(noteImage.getCode(), noteImage.getImgUrl());
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
                string = jSONObject.toString();
            } else {
                string = "";
            }
            if (!C26117w.m106867s(this.f62136a.getCoopResource())) {
                this.f62136a.setCoopResource(C17353h.this.m67406k(this.f62136a.getCoopResource(), noteImages));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return string;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM67423a = m67423a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM67423a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.h$f */
    public class f implements Observer<C32518b<TData<String>>> {
        public f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.h$g */
    public class g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17353h.this.m67411r();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.h$h */
    public class h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Note val$note;

        public h(final Note val$note) {
            this.val$note = val$note;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17353h.this.m67416w(this.val$note.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.h$i */
    public class i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Note val$note;

        public i(final Note val$note) {
            this.val$note = val$note;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17353h.this.m67416w(this.val$note.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.h$j */
    public class j implements InterfaceC40499d<Note> {
        public j() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            String string;
            if (note == null) {
                C17353h.this.f62124c = false;
                if (C17353h.this.f62123b.isEmpty()) {
                    return;
                }
                C17353h.this.m67416w((String) C17353h.this.f62123b.remove(0));
                return;
            }
            if (note.getDelete() != 0) {
                C17353h.this.m67415v(AccountManager.m97946E().m97969F().getPuid(), note.getNote_uuid(), note.getCid(), note.getNotebookCid(), note.getTitle(), note.getContent(), null, null, null, note.getIsRtf(), 1, note.getCategory() == 2 ? 2 : 0, note.getExtension(), note.getIsNewNote(), note.getCoopResource(), note.getIsCover());
                return;
            }
            ArrayList<NoteImage> imgs = note.getImgs();
            ArrayList arrayList = new ArrayList();
            if (imgs == null || imgs.size() <= 0) {
                string = "";
            } else {
                JSONObject jSONObject = new JSONObject();
                Iterator<NoteImage> it = imgs.iterator();
                while (it.hasNext()) {
                    NoteImage next = it.next();
                    if (TextUtils.isEmpty(next.getImgUrl())) {
                        arrayList.add(next);
                    } else {
                        try {
                            jSONObject.put(next.getCode(), next.getImgUrl());
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
                string = jSONObject.toString();
            }
            C17353h.this.m67415v(AccountManager.m97946E().m97969F().getPuid(), note.getNote_uuid(), note.getCid(), note.getNotebookCid(), note.getTitle(), note.getContent(), string, note.getAttachments() != null ? note.getAttachments() : "", note.getEditorData() != null ? note.getEditorData().getContent() : "", note.getIsRtf(), 0, note.getCategory() == 2 ? 2 : 0, note.getExtension(), note.getIsNewNote(), note.getCoopResource(), note.getIsCover());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.h$k */
    public class k implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ String f62140a;

        public k(final String val$cid) {
            this.f62140a = val$cid;
        }

        /* renamed from: a */
        public Note m67426a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM67270u = C17353h.this.f62126e.m67270u(this.f62140a);
            if (noteM67270u != null && (noteM67270u.getIsNormalSave() != 1 || noteM67270u.getTempAttachment() == null)) {
                if (C26117w.m106867s(noteM67270u.getNote_uuid())) {
                    if (!TextUtils.isEmpty(noteM67270u.getCid())) {
                        noteM67270u.setNote_uuid(noteM67270u.getCid());
                    } else {
                        String string = UUID.randomUUID().toString();
                        noteM67270u.setNote_uuid(string);
                        noteM67270u.setCid(string);
                    }
                    C17353h.this.f62126e.m67243F(noteM67270u);
                }
                if (noteM67270u.getDelete() == 0) {
                    if (!C17353h.this.m67408m(noteM67270u)) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                    ArrayList<Attachment> attachment = noteM67270u.getAttachment();
                    boolean z11 = false;
                    if (attachment != null && !attachment.isEmpty()) {
                        Iterator<Attachment> it = attachment.iterator();
                        boolean z12 = false;
                        while (it.hasNext()) {
                            Attachment next = it.next();
                            if (next.getAttachmentType() == 26) {
                                if (next.getAtt_voice() == null || next.getAtt_voice().getStatus() != 2) {
                                    if (TextUtils.isEmpty(next.getAtt_voice().getObjectId2()) && !TextUtils.isEmpty(next.getAtt_voice().getLocal_Path())) {
                                        UploadAttachment uploadAttachment = new UploadAttachment();
                                        uploadAttachment.setAttachment(next);
                                        uploadAttachment.setIsUploaded(0);
                                        uploadAttachment.setId(noteM67270u.getCid());
                                        uploadAttachment.setFrom(C10883e.f36837U);
                                        uploadAttachment.setAttachmentType(26);
                                        C8700c4.m33018k(C17353h.this.f62122a).m33022g(uploadAttachment);
                                        z12 = true;
                                    } else {
                                        next.getAtt_voice().setLocal_Path(null);
                                    }
                                }
                            } else if (next.getAttachmentType() == 29 && (next.getAtt_video() == null || next.getAtt_video().getStatus() != 2)) {
                                if (TextUtils.isEmpty(next.getAtt_video().getObjectId2()) && !TextUtils.isEmpty(next.getAtt_video().getFile_path())) {
                                    UploadAttachment uploadAttachment2 = new UploadAttachment();
                                    uploadAttachment2.setAttachment(next);
                                    uploadAttachment2.setIsUploaded(0);
                                    uploadAttachment2.setId(noteM67270u.getCid());
                                    uploadAttachment2.setFrom(C10883e.f36837U);
                                    uploadAttachment2.setAttachmentType(29);
                                    C8780s3.m34062s(C17353h.this.f62122a).m34069l(uploadAttachment2);
                                    z12 = true;
                                } else {
                                    next.getAtt_video().setFile_path(null);
                                }
                            }
                        }
                        z11 = z12;
                    }
                    if (z11) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                    if (!C17353h.this.m67418y(noteM67270u)) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                    ContentItems contentItems = new ContentItems(C17353h.this.f62122a);
                    contentItems.setContentText(noteM67270u.getContent());
                    ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
                    noteM67270u.setImgs(noteImages);
                    if (!C26117w.m106867s(noteM67270u.getCoopResource())) {
                        noteM67270u.setCoopResource(C18593k.m73109f(C18593k.m73110g(noteM67270u.getCoopResource(), noteImages, noteM67270u.getCid()), noteM67270u.getAttachment(), noteM67270u.getCid()));
                    }
                    C17353h.this.f62126e.m67243F(noteM67270u);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return noteM67270u;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM67426a = m67426a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM67426a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.h$l */
    public class l implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ int f62142a;

        /* renamed from: b */
        public final /* synthetic */ String f62143b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.h$l$a */
        public class a implements InterfaceC40499d<Object> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            public void onComplete(Object object) {
                C17353h.this.f62124c = false;
                if (C17353h.this.f62123b.isEmpty()) {
                    return;
                }
                C17353h.this.m67416w((String) C17353h.this.f62123b.remove(0));
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable tr2) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.h$l$b */
        public class b implements InterfaceC40498c<Object> {
            public b() {
            }

            @Override // p985ud.InterfaceC40498c
            public Object doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    l lVar = l.this;
                    if (lVar.f62142a == 1) {
                        C17353h.this.f62126e.m67247J(l.this.f62143b);
                    } else {
                        C17353h.this.f62126e.m67256S(1, l.this.f62143b);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        public l(final int val$delete, final String val$noteCid) {
            this.f62142a = val$delete;
            this.f62143b = val$noteCid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            if (apiResponse.m132376g()) {
                TData<String> tData = apiResponse.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    C17353h.this.f62124c = false;
                    if (!C17353h.this.f62123b.isEmpty()) {
                        C17353h.this.m67416w((String) C17353h.this.f62123b.remove(0));
                        return;
                    }
                    return;
                }
                C40496a.m164886b().mo31222a(new b()).mo31205b(new a());
                return;
            }
            if (apiResponse.m132373d()) {
                C17353h.this.f62124c = false;
                if (!C17353h.this.f62123b.isEmpty()) {
                    C17353h.this.m67416w((String) C17353h.this.f62123b.remove(0));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.h$m */
    public class m implements InterfaceC40499d<Note> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40499d f62147a;

        public m(final InterfaceC40499d val$jobCallback) {
            this.f62147a = val$jobCallback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            InterfaceC40499d interfaceC40499d = this.f62147a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(note);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC40499d interfaceC40499d = this.f62147a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.h$n */
    public class n implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ Note f62149a;

        public n(final Note val$note) {
            this.f62149a = val$note;
        }

        /* renamed from: a */
        public Note m67429a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f62149a.getEditorData() == null) {
                Note note = this.f62149a;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return note;
            }
            String strM29099m = C7684a.m29093o(C17353h.this.f62122a).m29099m(this.f62149a.getEditorData().getContent());
            if (C26117w.m106867s(strM29099m)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            this.f62149a.getEditorData().setContent(strM29099m);
            Note note2 = this.f62149a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return note2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM67429a = m67429a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM67429a;
        }
    }

    /* renamed from: q */
    public static int m67405q(String path) {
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

    /* renamed from: s */
    public final void m67412s(TDataList<NoteDraft> data, String puid) {
        TList<NoteDraft> data2;
        try {
            if (data != null) {
                try {
                    if (data.getResult() == 1 && (data2 = data.getData()) != null) {
                        int lastPage = data2.getLastPage();
                        String lastValue = data2.getLastValue();
                        List<NoteDraft> list = data2.getList();
                        if (list != null && !list.isEmpty()) {
                            for (NoteDraft noteDraft : list) {
                                if (!C26117w.m106867s(noteDraft.getNoteCid()) || !C26117w.m106867s(noteDraft.getCid())) {
                                    if (noteDraft.getDeleted() == 1) {
                                        if (C26117w.m106867s(noteDraft.getNoteCid()) && !C26117w.m106867s(noteDraft.getCid())) {
                                            noteDraft.setNoteCid(noteDraft.getCid());
                                        }
                                        if (this.f62126e.exist(noteDraft.getNoteCid())) {
                                            this.f62126e.m67247J(noteDraft.getNoteCid());
                                        }
                                    } else {
                                        if (C26117w.m106867s(noteDraft.getNoteCid()) && !C26117w.m106867s(noteDraft.getCid())) {
                                            noteDraft.setNoteCid(noteDraft.getCid());
                                        }
                                        Note noteM67270u = this.f62126e.m67270u(noteDraft.getNoteCid());
                                        Note noteM67409n = m67409n(noteDraft);
                                        if (noteM67270u == null) {
                                            this.f62126e.m67243F(noteM67409n);
                                        } else if (noteM67409n.getUpdateTime() > noteM67270u.getUpdateTime() && noteM67270u.getDelete() != 1 && !C26117w.m106852d(noteM67270u.getCid(), CreateNoteFragment.f63284u2) && !C26117w.m106852d(noteM67270u.getCid(), CreateCooperateNoteEditorFragment.f62891O1) && !C26117w.m106852d(noteM67270u.getCid(), C23913a.m97494i0())) {
                                            noteM67409n.setRelationId(noteM67270u.getRelationId());
                                            noteM67409n.setIsNormalSave(noteM67270u.getIsNormalSave());
                                            this.f62126e.m67243F(noteM67409n);
                                        }
                                    }
                                }
                            }
                        }
                        if (!C26117w.m106867s(lastValue)) {
                            C22775j0.m91371j(this.f62122a, f62120h + puid, lastValue);
                        }
                        if (lastPage != 1) {
                            this.f62127f.post(new g());
                        } else {
                            List<Note> listM67272w = this.f62126e.m67272w();
                            if (listM67272w != null && !listM67272w.isEmpty()) {
                                for (Note note : listM67272w) {
                                    if (!C26117w.m106867s(note.getTitle()) || !C26117w.m106867s(note.getContent()) || !C26117w.m106867s(note.getAttachments()) || !C26117w.m106867s(note.getTempAttachment_str())) {
                                        this.f62127f.post(new i(note));
                                    } else if (note.getEditorData() == null || C26117w.m106867s(note.getEditorData().getContent())) {
                                        try {
                                            this.f62126e.m67249L(note);
                                        } catch (Exception unused) {
                                        }
                                    } else {
                                        this.f62127f.post(new h(note));
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            this.f62125d = false;
        } catch (Throwable th2) {
            this.f62125d = false;
            throw th2;
        }
    }

    /* renamed from: t */
    public final void m67413t(String puid, String cid, String noteCid, String notebookCid, String title, String content, String file_url, String attachment_json, String rtf_content, int isRtf, int delete, int category, String extention, int isNewNote, String coopResource, int isCover) {
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134429a(puid, cid, noteCid, notebookCid, title, content, file_url, attachment_json, rtf_content, isRtf, delete, category, extention, isNewNote, coopResource, isCover).observeForever(new f());
    }

    /* renamed from: v */
    public final void m67415v(String puid, String cid, String noteCid, String notebookCid, String title, String content, String file_url, String attachment_json, String rtf_content, int isRtf, int delete, int category, String extention, int isNewNote, String coopResource, int isCover) {
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134429a(puid, cid, noteCid, notebookCid, title, content, file_url, attachment_json, rtf_content, isRtf, delete, category, extention, isNewNote, coopResource, isCover).observeForever(new l(delete, noteCid));
    }

    /* renamed from: p */
    public static C17353h m67404p(Context context) {
        if (f62119g == null) {
            f62119g = new C17353h(context.getApplicationContext());
        }
        return f62119g;
    }

    /* renamed from: n */
    public final Note m67409n(NoteDraft noteDraft) {
        Note note = new Note();
        note.setUpdateTime(noteDraft.getUpdateTime());
        note.setCreateTime(noteDraft.getCreateTime());
        note.setEditStatus(5);
        ArrayList<NoteImage> imgs = noteDraft.getImgs();
        note.setImgs(noteDraft.getImgs());
        if (imgs != null && !imgs.isEmpty()) {
            Iterator<NoteImage> it = imgs.iterator();
            while (it.hasNext()) {
                C40302u.m163653k(this.f62122a).m163676y(it.next());
            }
        }
        note.setNote_uuid(noteDraft.getCid());
        note.setCid(noteDraft.getNoteCid());
        ArrayList<Attachment> attachment = noteDraft.getAttachment();
        note.setAttachment(attachment);
        if (attachment != null && !attachment.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<Attachment> it2 = attachment.iterator();
            while (it2.hasNext()) {
                String strM31747b = C8280a.m31747b(it2.next());
                if (!C26117w.m106867s(strM31747b)) {
                    jSONArray.put(strM31747b);
                }
            }
            if (jSONArray.length() > 0) {
                note.setAttachTitles(jSONArray.toString());
            }
        }
        note.setNotebookCid(noteDraft.getNotebookCid());
        if (noteDraft.getIsRtf() == 1) {
            EditorData editorData = new EditorData();
            editorData.setId(noteDraft.getNoteCid());
            editorData.setContent(noteDraft.getRtf_content());
            editorData.setNoteContent(noteDraft.getContent());
            editorData.setTitle(noteDraft.getTitle());
            editorData.setAttachmentList(noteDraft.getAttachment());
            note.setEditorId(noteDraft.getNoteCid());
            note.setEditorData(editorData);
        }
        note.setContent(noteDraft.getContent());
        note.setTitle(noteDraft.getTitle());
        note.setDelete(noteDraft.getDeleted());
        note.setIsSync(1);
        note.setCategory(noteDraft.getCategory());
        note.setExtension(noteDraft.getExtension());
        note.setUserId(AccountManager.m97946E().m97969F().getUid());
        note.setIsNewNote(noteDraft.getIsNewNote());
        note.setCoopResource(noteDraft.getCoopResource());
        note.setIsCover(noteDraft.getIsCover());
        return note;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap m67410o(String path) {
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

    /* renamed from: r */
    public void m67411r() {
        if (this.f62125d) {
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        this.f62125d = true;
        long j11 = 0;
        try {
            String strM91367f = C22775j0.m91367f(this.f62122a, f62120h + puid, "");
            if (!C26117w.m106867s(strM91367f)) {
                j11 = Long.parseLong(strM91367f);
            }
        } catch (Exception unused) {
            C22775j0.m91372k(this.f62122a, f62120h + puid);
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134414L(puid, null, 100, j11, 1000, 1).observeForever(new a(puid));
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0051 A[SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m67418y(Note note) {
        File file;
        ContentItems contentItems = new ContentItems(this.f62122a);
        contentItems.setContentText(note.getContent());
        ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
        boolean z11 = true;
        if (noteImages.isEmpty()) {
            return true;
        }
        if (note.getEditStatus() != 2) {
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
                    try {
                        file = new File(noteImage2.getLocalPath());
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    if (file.exists()) {
                        if (!noteImage2.isUploadOriginal() && file.length() > 204800) {
                            String strM91543h = C22802x.m91543h(noteImage2.getLocalPath());
                            if (!TextUtils.isEmpty(strM91543h)) {
                                if (new File(strM91543h).exists()) {
                                    noteImage2.setLocalPath(strM91543h);
                                    if (!TextUtils.isEmpty(C22798v.m91501r(this.f62122a, noteImage2, null))) {
                                    }
                                } else {
                                    z11 = false;
                                }
                            }
                        } else if (!TextUtils.isEmpty(C22798v.m91501r(this.f62122a, noteImage2, null))) {
                            z11 = false;
                        }
                    }
                }
            }
        }
        return z11;
    }

    public C17353h(Context mContext) {
        this.f62122a = mContext;
        this.f62126e = C17335g.m67238p(mContext);
    }

    /* renamed from: k */
    public final String m67406k(String coopResource, List<NoteImage> list) {
        C6335d.m22919d().mo22909i("converCoopResource", "--coopResource=" + coopResource);
        if (!TextUtils.isEmpty(coopResource) && list != null && !list.isEmpty()) {
            byte[] bArrM91316a = C22762d.m91316a(coopResource);
            C6335d.m22919d().mo22909i("converCoopResource", "--cooByte=" + bArrM91316a);
            for (NoteImage noteImage : list) {
                String localPath = noteImage.getLocalPath();
                String imgUrl = noteImage.getImgUrl();
                C6335d.m22919d().mo22909i("converCoopResource", "--path=" + localPath + "---url=" + imgUrl);
                if (!TextUtils.isEmpty(localPath) && !TextUtils.isEmpty(imgUrl)) {
                    if (localPath.startsWith("/")) {
                        localPath = "file://" + localPath;
                    }
                    byte[] bytes = localPath.getBytes();
                    byte[] bytes2 = imgUrl.getBytes();
                    byte length = (byte) localPath.length();
                    byte length2 = (byte) imgUrl.length();
                    byte[] bArr = {(byte) localPath.length(), 1};
                    if (length >= 0) {
                        bArr = new byte[]{length};
                    }
                    byte[] bArr2 = {(byte) imgUrl.length(), 1};
                    if (length2 >= 0) {
                        bArr2 = new byte[]{length2};
                    }
                    try {
                        bArrM91316a = C18583a.m73041d(bArrM91316a, C18583a.m73040c(bArr, bytes), C18583a.m73040c(bArr2, bytes2), 0);
                    } catch (UnsupportedEncodingException unused) {
                    }
                }
            }
            String strM91317b = C22762d.m91317b(bArrM91316a);
            C6335d.m22919d().mo22909i("converCoopResource", "--coopResource22222=" + strM91317b);
            return strM91317b;
        }
        return coopResource;
    }

    /* renamed from: l */
    public void m67407l(Note note, InterfaceC40499d<Note> jobCallback) {
        C40496a.m164886b().mo31222a(new n(note)).mo31205b(new m(jobCallback));
    }

    /* renamed from: m */
    public boolean m67408m(Note note) {
        if (note.getEditorData() == null) {
            return true;
        }
        String strM29099m = C7684a.m29093o(this.f62122a).m29099m(note.getEditorData().getContent());
        if (C26117w.m106867s(strM29099m)) {
            return false;
        }
        note.getEditorData().setContent(strM29099m);
        return true;
    }

    /* renamed from: u */
    public void m67414u(Note note) {
        C40496a.m164887c().mo31222a(new e(note)).mo31205b(new d(note));
    }

    /* renamed from: w */
    public void m67416w(String cid) {
        if (C26117w.m106867s(cid)) {
            if (!this.f62123b.isEmpty()) {
                m67416w(this.f62123b.remove(0));
            }
        } else {
            if (this.f62124c) {
                if (!C26117w.m106852d(cid, CreateNoteFragment.f63284u2) && !C26117w.m106852d(cid, CreateCooperateNoteEditorFragment.f62891O1) && !C26117w.m106852d(cid, C23913a.m97494i0()) && !this.f62123b.contains(cid)) {
                    this.f62123b.add(cid);
                    return;
                }
                return;
            }
            this.f62124c = true;
            C40496a.m164886b().mo31222a(new k(cid)).mo31205b(new j());
        }
    }

    /* renamed from: x */
    public final void m67417x(Note note, InterfaceC40499d<Boolean> jobCallback) {
        C40496a.m164886b().mo31222a(new c(note)).mo31205b(new b(jobCallback));
    }
}
