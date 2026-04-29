package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.note.C17353h;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.CreateCooperateNoteEditorFragment;
import com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32603a0;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import ne.InterfaceC37924t;
import org.greenrobot.eventbus.EventBus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.c4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8700c4 {

    /* renamed from: b */
    public static Context f28524b;

    /* renamed from: e */
    public static C8700c4 f28527e;

    /* renamed from: a */
    public static ArrayList<UploadAttachment> f28523a = new ArrayList<>();

    /* renamed from: c */
    public static Set<InterfaceC37924t> f28525c = new HashSet();

    /* renamed from: d */
    public static Executor f28526d = C10881c.m41488h(99);

    /* renamed from: f */
    public static Handler f28528f = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.c4$a */
    public class a implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ File f28529a;

        /* renamed from: b */
        public final /* synthetic */ AttVoice f28530b;

        /* renamed from: c */
        public final /* synthetic */ UploadAttachment f28531c;

        public a(final File val$recordFile, final AttVoice val$attVoice, final UploadAttachment val$uploadAttachment) {
            this.f28529a = val$recordFile;
            this.f28530b = val$attVoice;
            this.f28531c = val$uploadAttachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            if (C26119y.m106919e0(C8700c4.f28524b)) {
                return;
            }
            if (result.getStatus() == 1) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (cloudDiskFile1 != null && !C33960f.m137127c(cloudDiskFile1.getObjectId())) {
                    String path = this.f28529a.getPath();
                    String strSubstring = path.substring(path.lastIndexOf("/") + 1, path.length());
                    String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(C3734b.f7400h) + 1, strSubstring.length());
                    this.f28530b.setUrl(null);
                    this.f28530b.setObjectId(null);
                    this.f28530b.setObjectId2(cloudDiskFile1.getObjectId());
                    this.f28530b.setType(strSubstring2);
                    if (TextUtils.isEmpty(this.f28531c.getId()) || TextUtils.equals(this.f28531c.getId(), CreateCooperateNoteEditorFragment.f62891O1) || TextUtils.equals(this.f28531c.getId(), CreateNoteEditorFragment.f63082L1)) {
                        C8700c4.m33020o(this.f28530b, this.f28531c);
                    } else {
                        C8700c4.m33019n(this.f28530b, this.f28531c, false);
                    }
                    C8700c4.f28523a.remove(this.f28531c);
                } else {
                    C6335d.m22919d().m23008u().mo22907e("VoiceUploadUtils", "----onComplete---" + result);
                    String id2 = this.f28531c.getId();
                    if (!TextUtils.isEmpty(id2)) {
                        C8725h3.m33459d().m33460a(id2, 2);
                        C8725h3.m33459d().m33465g("");
                        EventBus.getDefault().post(new C32603a0(id2, 2));
                    }
                    for (InterfaceC37924t interfaceC37924t : C8700c4.f28525c) {
                        if (interfaceC37924t != null) {
                            interfaceC37924t.mo29573e0(this.f28531c);
                        }
                    }
                }
            } else {
                C6335d.m22919d().m23008u().mo22907e("VoiceUploadUtils", "----onComplete---" + result);
                String id3 = this.f28531c.getId();
                if (!TextUtils.isEmpty(id3)) {
                    C8725h3.m33459d().m33460a(id3, 2);
                    C8725h3.m33459d().m33465g("");
                    EventBus.getDefault().post(new C32603a0(id3, 2));
                }
                for (InterfaceC37924t interfaceC37924t2 : C8700c4.f28525c) {
                    if (interfaceC37924t2 != null) {
                        interfaceC37924t2.mo29573e0(this.f28531c);
                    }
                }
            }
            this.f28531c.setIsUploaded(1);
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
            for (InterfaceC37924t interfaceC37924t : C8700c4.f28525c) {
                if (interfaceC37924t != null) {
                    interfaceC37924t.mo29602l0(this.f28531c, upload, total);
                }
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.c4$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ AttVoice val$attVoice;
        final /* synthetic */ boolean val$isRemove;
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.c4$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Note val$note;

            public a(final Note val$note) {
                this.val$note = val$note;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C17353h.m67404p(C8700c4.f28524b).m67416w(this.val$note.getCid());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.c4$b$b, reason: collision with other inner class name */
        public class RunnableC42069b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Note val$note;

            public RunnableC42069b(final Note val$note) {
                this.val$note = val$note;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C17353h.m67404p(C8700c4.f28524b).m67416w(this.val$note.getCid());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.c4$b$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b bVar = b.this;
                C8700c4.m33020o(bVar.val$attVoice, bVar.val$uploadAttachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.c4$b$d */
        public class d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Note val$note;

            public d(final Note val$note) {
                this.val$note = val$note;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C17373o.m67576n(C8700c4.f28524b).m67579j(this.val$note.getCid(), null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.c4$b$e */
        public class e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Note val$note;

            public e(final Note val$note) {
                this.val$note = val$note;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C17373o.m67576n(C8700c4.f28524b).m67579j(this.val$note.getCid(), null);
                b bVar = b.this;
                C8700c4.m33020o(bVar.val$attVoice, bVar.val$uploadAttachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.c4$b$f */
        public class f implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b bVar = b.this;
                C8700c4.m33020o(bVar.val$attVoice, bVar.val$uploadAttachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(final UploadAttachment val$uploadAttachment, final boolean val$isRemove, final AttVoice val$attVoice) {
            this.val$uploadAttachment = val$uploadAttachment;
            this.val$isRemove = val$isRemove;
            this.val$attVoice = val$attVoice;
        }

        @Override // java.lang.Runnable
        public void run() {
            AttVoice att_voice;
            AttVoice att_voice2;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$uploadAttachment.getFrom() == C10883e.f36837U) {
                if (this.val$isRemove) {
                    Note noteM67270u = C17335g.m67238p(C8700c4.f28524b).m67270u(this.val$uploadAttachment.getId());
                    if (noteM67270u != null) {
                        ArrayList<Attachment> attachment = noteM67270u.getAttachment();
                        Iterator<Attachment> it = attachment.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Attachment next = it.next();
                            if (next.getAttachmentType() == 26 && next.getAtt_voice() != null && TextUtils.equals(next.getAtt_voice().getLocal_Path(), this.val$attVoice.getLocal_Path())) {
                                C6335d.m22919d().m23008u().mo22907e("VoiceUploadUtils", "----handleData--444444-" + this.val$attVoice.getLocal_Path());
                                next.getAtt_voice().setStatus(2);
                                noteM67270u.setAttachment(attachment);
                                if (noteM67270u.getEditorData() != null) {
                                    Attachment attachment2 = this.val$uploadAttachment.getAttachment();
                                    attachment2.getAtt_voice().setStatus(2);
                                    EditorData editorDataM29105t = C7684a.m29093o(C8700c4.f28524b).m29105t(noteM67270u.getEditorData().getId(), attachment2);
                                    if (editorDataM29105t != null) {
                                        editorDataM29105t.setAttachmentList(attachment);
                                    }
                                    noteM67270u.setEditorData(editorDataM29105t);
                                }
                                C17335g.m67238p(C8700c4.f28524b).m67243F(noteM67270u);
                                C8700c4.f28528f.post(new a(noteM67270u));
                            }
                        }
                    }
                } else {
                    Note noteM67270u2 = C17335g.m67238p(C8700c4.f28524b).m67270u(this.val$uploadAttachment.getId());
                    this.val$uploadAttachment.getId();
                    if (noteM67270u2 != null) {
                        ArrayList<Attachment> attachment3 = noteM67270u2.getAttachment();
                        if (attachment3 != null && !attachment3.isEmpty()) {
                            Iterator<Attachment> it2 = attachment3.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Attachment next2 = it2.next();
                                if (next2.getAttachmentType() == 26 && (att_voice2 = next2.getAtt_voice()) != null && TextUtils.equals(next2.getAtt_voice().getLocal_Path(), this.val$attVoice.getLocal_Path())) {
                                    C6335d.m22919d().m23008u().mo22907e("VoiceUploadUtils", "----handleData--33333-" + this.val$attVoice.getLocal_Path());
                                    att_voice2.setUrl(null);
                                    att_voice2.setObjectId(null);
                                    att_voice2.setObjectId2(this.val$attVoice.getObjectId2());
                                    att_voice2.setType(this.val$attVoice.getType());
                                    att_voice2.setLocal_Path(null);
                                    next2.setAtt_voice(att_voice2);
                                    noteM67270u2.setAttachment(attachment3);
                                    if (noteM67270u2.getEditorData() != null) {
                                        EditorData editorDataM29105t2 = C7684a.m29093o(C8700c4.f28524b).m29105t(noteM67270u2.getEditorData().getId(), this.val$uploadAttachment.getAttachment());
                                        if (editorDataM29105t2 != null) {
                                            editorDataM29105t2.setAttachmentList(attachment3);
                                        }
                                        noteM67270u2.setEditorData(editorDataM29105t2);
                                    }
                                    C17335g.m67238p(C8700c4.f28524b).m67243F(noteM67270u2);
                                    C8700c4.f28528f.post(new RunnableC42069b(noteM67270u2));
                                }
                            }
                        }
                    } else {
                        C8700c4.f28528f.post(new c());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (this.val$isRemove) {
                Note noteM67335w = C17337i.m67293t(C8700c4.f28524b).m67335w(this.val$uploadAttachment.getId());
                if (noteM67335w != null) {
                    ArrayList<Attachment> attachment4 = noteM67335w.getAttachment();
                    Iterator<Attachment> it3 = attachment4.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Attachment next3 = it3.next();
                        if (next3.getAttachmentType() == 26 && next3.getAtt_voice() != null && TextUtils.equals(next3.getAtt_voice().getLocal_Path(), this.val$attVoice.getLocal_Path())) {
                            C6335d.m22919d().m23008u().mo22907e("VoiceUploadUtils", "----handleData--11111-" + this.val$attVoice.getLocal_Path());
                            next3.getAtt_voice().setStatus(2);
                            noteM67335w.setAttachment(attachment4);
                            if (noteM67335w.getEditorData() != null) {
                                Attachment attachment5 = this.val$uploadAttachment.getAttachment();
                                attachment5.getAtt_voice().setStatus(2);
                                EditorData editorDataM29104s = C7684a.m29093o(C8700c4.f28524b).m29104s(noteM67335w.getEditorData().getId(), attachment5);
                                if (editorDataM29104s != null) {
                                    editorDataM29104s.setAttachmentList(attachment4);
                                }
                                noteM67335w.setEditorData(editorDataM29104s);
                            }
                            C17337i.m67293t(C8700c4.f28524b).m67295F(noteM67335w);
                            C8700c4.f28528f.post(new d(noteM67335w));
                        }
                    }
                }
            } else {
                Note noteM67335w2 = C17337i.m67293t(C8700c4.f28524b).m67335w(this.val$uploadAttachment.getId());
                this.val$uploadAttachment.getId();
                if (noteM67335w2 != null) {
                    ArrayList<Attachment> attachment6 = noteM67335w2.getAttachment();
                    if (attachment6 != null && !attachment6.isEmpty()) {
                        Iterator<Attachment> it4 = attachment6.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            Attachment next4 = it4.next();
                            if (next4.getAttachmentType() == 26 && (att_voice = next4.getAtt_voice()) != null && TextUtils.equals(next4.getAtt_voice().getLocal_Path(), this.val$attVoice.getLocal_Path())) {
                                C6335d.m22919d().m23008u().mo22907e("VoiceUploadUtils", "----handleData--2222-" + this.val$attVoice.getLocal_Path());
                                att_voice.setUrl(null);
                                att_voice.setObjectId(null);
                                att_voice.setObjectId2(this.val$attVoice.getObjectId2());
                                att_voice.setType(this.val$attVoice.getType());
                                att_voice.setLocal_Path(null);
                                next4.setAtt_voice(att_voice);
                                noteM67335w2.setAttachment(attachment6);
                                if (noteM67335w2.getEditorData() != null) {
                                    EditorData editorDataM29104s2 = C7684a.m29093o(C8700c4.f28524b).m29104s(noteM67335w2.getEditorData().getId(), this.val$uploadAttachment.getAttachment());
                                    editorDataM29104s2.setAttachmentList(attachment6);
                                    noteM67335w2.setEditorData(editorDataM29104s2);
                                }
                                C17337i.m67293t(C8700c4.f28524b).m67295F(noteM67335w2);
                                C8700c4.f28528f.post(new e(noteM67335w2));
                            }
                        }
                    }
                } else {
                    C8700c4.f28528f.post(new f());
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.c4$c */
    public class c implements InterfaceC37924t {

        /* renamed from: a */
        public final /* synthetic */ UploadAttachment f28532a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC37924t f28533b;

        public c(final UploadAttachment val$uploadAttachment, final InterfaceC37924t val$listener) {
            this.f28532a = val$uploadAttachment;
            this.f28533b = val$listener;
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: e0 */
        public void mo29573e0(UploadAttachment uAttachment) {
            if (this.f28532a == uAttachment) {
                this.f28533b.mo29573e0(uAttachment);
                C8700c4.this.m33028p(this.f28533b);
            }
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: l0 */
        public void mo29602l0(UploadAttachment uAttachment, int upload, int total) {
            if (this.f28532a == uAttachment) {
                this.f28533b.mo29602l0(uAttachment, upload, total);
            }
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: n1 */
        public void mo29611n1(UploadAttachment uAttachment) {
            if (this.f28532a == uAttachment) {
                this.f28533b.mo29611n1(uAttachment);
                C8700c4.this.m33028p(this.f28533b);
            }
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: t1 */
        public void mo29639t1(UploadAttachment uAttachment) {
            if (this.f28532a == uAttachment) {
                this.f28533b.mo29639t1(uAttachment);
                C8700c4.this.m33028p(this.f28533b);
            }
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: v1 */
        public void mo29650v1(UploadAttachment uAttachment) {
            if (this.f28532a == uAttachment) {
                this.f28533b.mo29650v1(uAttachment);
            }
        }
    }

    /* renamed from: l */
    public int m33026l(Attachment attachment, int from, String id2) {
        if (attachment != null && attachment.getAttachmentType() == 26) {
            for (int i11 = 0; i11 < f28523a.size(); i11++) {
                UploadAttachment uploadAttachment = f28523a.get(i11);
                if (TextUtils.equals(attachment.getAtt_voice().getLocal_Path(), uploadAttachment.getAttachment().getAtt_voice().getLocal_Path()) && uploadAttachment.getFrom() == from && TextUtils.equals(id2, uploadAttachment.getId())) {
                    return uploadAttachment.getIsUploaded();
                }
            }
        }
        return -1;
    }

    /* renamed from: k */
    public static C8700c4 m33018k(Context context) {
        if (f28527e == null) {
            f28527e = new C8700c4(context.getApplicationContext());
        }
        return f28527e;
    }

    /* renamed from: n */
    public static void m33019n(AttVoice attVoice, UploadAttachment uploadAttachment, boolean isRemove) {
        if (attVoice == null || uploadAttachment == null) {
            return;
        }
        f28526d.execute(new b(uploadAttachment, isRemove, attVoice));
    }

    /* renamed from: o */
    public static void m33020o(AttVoice attVoice, UploadAttachment uploadAttachment) {
        Attachment attachment;
        if (attVoice == null || uploadAttachment == null || (attachment = uploadAttachment.getAttachment()) == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22907e("VoiceUploadUtils", "----onHandleDataPost---" + attachment.getAtt_voice().getLocal_Path());
        attachment.setAtt_voice(attVoice);
        for (InterfaceC37924t interfaceC37924t : f28525c) {
            if (interfaceC37924t != null) {
                interfaceC37924t.mo29611n1(uploadAttachment);
            }
        }
        attachment.getAtt_voice().setLocal_Path(null);
    }

    /* renamed from: s */
    public static void m33021s(ArrayList<UploadAttachment> attachmentArrayList) {
        AttVoice att_voice;
        if (attachmentArrayList == null || attachmentArrayList.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < attachmentArrayList.size(); i11++) {
            UploadAttachment uploadAttachment = attachmentArrayList.get(i11);
            if (uploadAttachment != null && uploadAttachment.getAttachmentType() == 26 && (att_voice = uploadAttachment.getAttachment().getAtt_voice()) != null && TextUtils.isEmpty(att_voice.getObjectId2())) {
                String local_Path = att_voice.getLocal_Path();
                if (TextUtils.isEmpty(local_Path)) {
                    C6335d.m22919d().m23008u().mo22907e("VoiceUploadUtils", "----uploadVioceFileToCloud---" + local_Path);
                } else {
                    File file = new File(local_Path);
                    if (file.exists()) {
                        for (InterfaceC37924t interfaceC37924t : f28525c) {
                            if (interfaceC37924t != null) {
                                interfaceC37924t.mo29650v1(uploadAttachment);
                            }
                        }
                        C10807b.m41066p().m41067A(Uri.fromFile(file), new a(file, att_voice, uploadAttachment));
                    } else {
                        C6335d.m22919d().m23008u().mo22907e("VoiceUploadUtils", "----recordFile == null || !recordFile.exists()---" + local_Path);
                        for (InterfaceC37924t interfaceC37924t2 : f28525c) {
                            if (interfaceC37924t2 != null) {
                                interfaceC37924t2.mo29639t1(uploadAttachment);
                            }
                        }
                        if (!TextUtils.isEmpty(uploadAttachment.getId()) && (uploadAttachment.getFrom() == C10883e.f36851e || uploadAttachment.getFrom() == C10883e.f36837U)) {
                            m33019n(att_voice, uploadAttachment, true);
                        }
                        f28523a.remove(uploadAttachment);
                    }
                }
            }
        }
    }

    /* renamed from: h */
    public void m33023h(UploadAttachment uploadAttachment, InterfaceC37924t listener) {
        if (listener != null) {
            m33025j(new c(uploadAttachment, listener));
        }
        m33022g(uploadAttachment);
    }

    /* renamed from: j */
    public void m33025j(InterfaceC37924t listener) {
        f28525c.add(listener);
    }

    /* renamed from: m */
    public int m33027m() {
        int i11 = 0;
        if (f28523a.isEmpty()) {
            return 0;
        }
        Iterator<UploadAttachment> it = f28523a.iterator();
        while (it.hasNext()) {
            UploadAttachment next = it.next();
            if (next != null && next.getIsUploaded() != 1) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: p */
    public void m33028p(InterfaceC37924t listener) {
        f28525c.remove(listener);
    }

    /* renamed from: q */
    public void m33029q(Attachment attachment, String id2, int from) {
        if (attachment == null || attachment.getAttachmentType() != 26 || TextUtils.isEmpty(id2) || !TextUtils.isEmpty(attachment.getAtt_voice().getObjectId2())) {
            return;
        }
        for (int i11 = 0; i11 < f28523a.size(); i11++) {
            UploadAttachment uploadAttachment = f28523a.get(i11);
            if (TextUtils.equals(attachment.getAtt_voice().getLocal_Path(), uploadAttachment.getAttachment().getAtt_voice().getLocal_Path()) && from == uploadAttachment.getFrom() && TextUtils.equals(id2, uploadAttachment.getId())) {
                f28523a.remove(i11);
                uploadAttachment.setIsUploaded(0);
                m33022g(uploadAttachment);
                return;
            }
        }
        UploadAttachment uploadAttachment2 = new UploadAttachment();
        uploadAttachment2.setAttachment(attachment);
        uploadAttachment2.setId(id2);
        uploadAttachment2.setFrom(from);
        uploadAttachment2.setAttachmentType(26);
        uploadAttachment2.setIsUploaded(0);
        m33022g(uploadAttachment2);
    }

    /* renamed from: r */
    public void m33030r() {
        f28523a.clear();
    }

    public C8700c4(Context mContext) {
        f28524b = mContext;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
    
        com.chaoxing.mobile.chat.manager.C8700c4.f28523a.add(r5);
        r0 = new java.util.ArrayList();
        r0.add(r5);
        m33021s(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
    
        return;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m33022g(UploadAttachment uploadAttachment) {
        if (uploadAttachment.getAttachment().getAtt_voice() != null && TextUtils.isEmpty(uploadAttachment.getAttachment().getAtt_voice().getObjectId2())) {
            Iterator<UploadAttachment> it = f28523a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                UploadAttachment next = it.next();
                if (next.getAttachmentType() == uploadAttachment.getAttachmentType() && TextUtils.equals(uploadAttachment.getAttachment().getAtt_voice().getLocal_Path(), next.getAttachment().getAtt_voice().getLocal_Path()) && uploadAttachment.getFrom() == next.getFrom() && TextUtils.equals(next.getId(), uploadAttachment.getId())) {
                    if (next.getIsUploaded() != 0) {
                        f28523a.remove(next);
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: i */
    public void m33024i(ArrayList<UploadAttachment> uploadAttachments) {
        if (!uploadAttachments.isEmpty()) {
            int i11 = 0;
            while (i11 < uploadAttachments.size()) {
                UploadAttachment uploadAttachment = uploadAttachments.get(i11);
                if (TextUtils.isEmpty(uploadAttachment.getAttachment().getAtt_voice().getObjectId2()) && !TextUtils.isEmpty(uploadAttachment.getAttachment().getAtt_voice().getLocal_Path())) {
                    Iterator<UploadAttachment> it = f28523a.iterator();
                    while (it.hasNext()) {
                        UploadAttachment next = it.next();
                        if (next.getAttachmentType() == uploadAttachment.getAttachmentType() && TextUtils.equals(uploadAttachment.getAttachment().getAtt_voice().getLocal_Path(), next.getAttachment().getAtt_voice().getLocal_Path()) && uploadAttachment.getFrom() == next.getFrom() && TextUtils.equals(next.getId(), uploadAttachment.getId())) {
                            uploadAttachments.remove(i11);
                        }
                    }
                    i11++;
                } else {
                    uploadAttachments.remove(i11);
                }
                i11--;
                i11++;
            }
            if (!uploadAttachments.isEmpty()) {
                f28523a.addAll(uploadAttachments);
                m33021s(uploadAttachments);
            }
        }
    }
}
