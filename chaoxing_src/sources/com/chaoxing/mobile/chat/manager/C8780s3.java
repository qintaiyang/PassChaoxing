package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.MediaMetadata;
import com.chaoxing.android.media.composer.C6431e;
import com.chaoxing.android.media.composer.C6438l;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.chat.C8619e;
import com.chaoxing.mobile.chat.manager.C8780s3;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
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
import com.chaoxing.mobile.util.C22795t0;
import com.chaoxing.mobile.util.C22798v;
import com.chaoxing.mobile.util.C22802x;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.task.AsyncTaskC26059c;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32603a0;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import ne.InterfaceC37924t;
import org.greenrobot.eventbus.EventBus;
import p510da.C32512d;
import p878q9.C39261d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.chat.manager.s3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8780s3 {

    /* renamed from: c */
    public static Context f29324c;

    /* renamed from: g */
    public static C8780s3 f29328g;

    /* renamed from: a */
    public static ArrayList<UploadAttachment> f29322a = new ArrayList<>();

    /* renamed from: b */
    public static ArrayList<UploadAttachment> f29323b = new ArrayList<>();

    /* renamed from: d */
    public static Set<InterfaceC37924t> f29325d = new HashSet();

    /* renamed from: e */
    public static Executor f29326e = C10881c.m41488h(99);

    /* renamed from: f */
    public static Executor f29327f = C10881c.m41488h(99);

    /* renamed from: h */
    public static Handler f29329h = new Handler(Looper.getMainLooper());

    /* renamed from: i */
    public static boolean f29330i = false;

    /* renamed from: j */
    public static float f29331j = 0.2f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.s3$a */
    public class a implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f29332a;

        public a(final MutableLiveData val$liveData) {
            this.f29332a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            this.f29332a.postValue(uriFile);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.s3$b */
    public class b implements C6438l.c {

        /* renamed from: a */
        public final /* synthetic */ UploadAttachment f29333a;

        /* renamed from: d */
        public static /* synthetic */ void m34076d(File file, UploadAttachment uploadAttachment) {
            boolean unused = C8780s3.f29330i = false;
            if (file == null || !file.isFile()) {
                C8780s3.m34045H(uploadAttachment);
            } else {
                uploadAttachment.getAttachment().getAtt_video().setCompressPath(file.getPath());
                uploadAttachment.getAttachment().getAtt_video().setFileLength(file.length());
                C8780s3.m34045H(uploadAttachment);
            }
            if (C8780s3.m34065x(uploadAttachment)) {
                C8780s3.f29323b.remove(uploadAttachment);
            }
            if (C8780s3.f29323b == null || C8780s3.f29323b.isEmpty()) {
                return;
            }
            C8780s3.m34058o((UploadAttachment) C8780s3.f29323b.get(0));
        }

        /* renamed from: e */
        public static /* synthetic */ void m34077e(UploadAttachment uploadAttachment) {
            boolean unused = C8780s3.f29330i = false;
            C8780s3.m34045H(uploadAttachment);
            if (C8780s3.m34065x(uploadAttachment)) {
                C8780s3.f29323b.remove(uploadAttachment);
            }
            if (C8780s3.f29323b == null || C8780s3.f29323b.isEmpty()) {
                return;
            }
            C8780s3.m34058o((UploadAttachment) C8780s3.f29323b.get(0));
        }

        /* renamed from: f */
        public static /* synthetic */ void m34078f(UploadAttachment uploadAttachment) {
            boolean unused = C8780s3.f29330i = false;
            if (C8780s3.m34065x(uploadAttachment)) {
                C8780s3.f29323b.remove(uploadAttachment);
            }
            if (C8780s3.f29323b == null || C8780s3.f29323b.isEmpty()) {
                return;
            }
            C8780s3.m34058o((UploadAttachment) C8780s3.f29323b.get(0));
        }

        public b(final UploadAttachment val$uploadAttachment) {
            this.f29333a = val$uploadAttachment;
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: b */
        public void mo23414b(@NonNull final File outputFile) {
            Handler handler = C8780s3.f29329h;
            final UploadAttachment uploadAttachment = this.f29333a;
            handler.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.t3
                @Override // java.lang.Runnable
                public final void run() {
                    C8780s3.b.m34076d(outputFile, uploadAttachment);
                }
            });
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: c */
        public void mo23415c(@Nullable Exception exception) {
            Handler handler = C8780s3.f29329h;
            final UploadAttachment uploadAttachment = this.f29333a;
            handler.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.v3
                @Override // java.lang.Runnable
                public final void run() {
                    C8780s3.b.m34077e(uploadAttachment);
                }
            });
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        public void onCanceled() {
            Handler handler = C8780s3.f29329h;
            final UploadAttachment uploadAttachment = this.f29333a;
            handler.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.u3
                @Override // java.lang.Runnable
                public final void run() {
                    C8780s3.b.m34078f(uploadAttachment);
                }
            });
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: a */
        public void mo23413a(long timeUs) {
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        public void onProgress(double progress) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.s3$c */
    public class c implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ UploadAttachment f29334a;

        /* renamed from: b */
        public final /* synthetic */ long f29335b;

        /* renamed from: c */
        public final /* synthetic */ String f29336c;

        /* renamed from: d */
        public final /* synthetic */ String f29337d;

        /* renamed from: e */
        public final /* synthetic */ String f29338e;

        /* renamed from: f */
        public final /* synthetic */ float f29339f;

        public c(final UploadAttachment val$uploadAttachment, final long val$duration, final String val$title, final String val$suffix, final String val$thumbnails_url, final float val$pp) {
            this.f29334a = val$uploadAttachment;
            this.f29335b = val$duration;
            this.f29336c = val$title;
            this.f29337d = val$suffix;
            this.f29338e = val$thumbnails_url;
            this.f29339f = val$pp;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            if (result.getStatus() == 1) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (cloudDiskFile1 != null && !C33960f.m137127c(cloudDiskFile1.getObjectId())) {
                    Attachment attachment = this.f29334a.getAttachment();
                    if (attachment != null && this.f29334a.getAttachmentType() == 29) {
                        AttVideo att_video = attachment.getAtt_video();
                        if (att_video == null) {
                            C8780s3.m34066y(att_video, this.f29334a);
                        } else {
                            att_video.setResid(cloudDiskFile1.getResid());
                            att_video.setCreateTime(System.currentTimeMillis());
                            att_video.setVideoLength(this.f29335b);
                            att_video.setUrl(null);
                            att_video.setObjectId(null);
                            att_video.setObjectId2(cloudDiskFile1.getObjectId());
                            att_video.setFileTitle(this.f29336c);
                            att_video.setType(this.f29337d);
                            att_video.setCoverUrl(this.f29338e);
                            if (!TextUtils.isEmpty(this.f29334a.getId())) {
                                if (!TextUtils.equals(this.f29334a.getId(), CreateCooperateNoteEditorFragment.f62891O1) && !TextUtils.equals(this.f29334a.getId(), CreateNoteEditorFragment.f63082L1)) {
                                    C8780s3.m34064w(att_video, this.f29334a, false, this.f29337d);
                                } else {
                                    C8780s3.m34066y(att_video, this.f29334a);
                                }
                            }
                        }
                    } else {
                        C6335d.m22919d().m23008u().mo22907e("VideoUploadUtils", "----onComplete---" + result);
                        String id2 = this.f29334a.getId();
                        if (!TextUtils.isEmpty(id2)) {
                            C8725h3.m33459d().m33460a(id2, 2);
                            C8725h3.m33459d().m33465g("");
                            EventBus.getDefault().post(new C32603a0(id2, 2));
                        }
                        for (InterfaceC37924t interfaceC37924t : C8780s3.f29325d) {
                            if (interfaceC37924t != null) {
                                interfaceC37924t.mo29573e0(this.f29334a);
                            }
                        }
                    }
                } else {
                    C6335d.m22919d().m23008u().mo22907e("VideoUploadUtils", "----onComplete---" + result);
                    String id3 = this.f29334a.getId();
                    if (!TextUtils.isEmpty(id3)) {
                        C8725h3.m33459d().m33460a(id3, 2);
                        C8725h3.m33459d().m33465g("");
                        EventBus.getDefault().post(new C32603a0(id3, 2));
                    }
                    for (InterfaceC37924t interfaceC37924t2 : C8780s3.f29325d) {
                        if (interfaceC37924t2 != null) {
                            interfaceC37924t2.mo29573e0(this.f29334a);
                        }
                    }
                }
            } else {
                C6335d.m22919d().m23008u().mo22907e("VideoUploadUtils", "----onComplete---" + result);
                String id4 = this.f29334a.getId();
                if (!TextUtils.isEmpty(id4)) {
                    C8725h3.m33459d().m33460a(id4, 2);
                    C8725h3.m33459d().m33465g("");
                    EventBus.getDefault().post(new C32603a0(id4, 2));
                }
                for (InterfaceC37924t interfaceC37924t3 : C8780s3.f29325d) {
                    if (interfaceC37924t3 != null) {
                        interfaceC37924t3.mo29573e0(this.f29334a);
                    }
                }
            }
            this.f29334a.setIsUploaded(1);
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
            for (InterfaceC37924t interfaceC37924t : C8780s3.f29325d) {
                if (interfaceC37924t != null) {
                    UploadAttachment uploadAttachment = this.f29334a;
                    float f11 = this.f29339f;
                    interfaceC37924t.mo29602l0(uploadAttachment, (int) (((1.0f - f11) * upload) + (f11 * total)), total);
                }
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.s3$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ AttVideo val$attVideo;
        final /* synthetic */ boolean val$isRemove;
        final /* synthetic */ String val$suffix;
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.s3$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Note val$note;

            public a(final Note val$note) {
                this.val$note = val$note;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C17353h.m67404p(C8780s3.f29324c).m67416w(this.val$note.getCid());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.s3$d$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Note val$note;

            public b(final Note val$note) {
                this.val$note = val$note;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C17353h.m67404p(C8780s3.f29324c).m67416w(this.val$note.getCid());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.s3$d$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                d dVar = d.this;
                C8780s3.m34066y(dVar.val$attVideo, dVar.val$uploadAttachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.s3$d$d, reason: collision with other inner class name */
        public class RunnableC42070d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Note val$note;

            public RunnableC42070d(final Note val$note) {
                this.val$note = val$note;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C17373o.m67576n(C8780s3.f29324c).m67579j(this.val$note.getCid(), null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.s3$d$e */
        public class e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Note val$note;

            public e(final Note val$note) {
                this.val$note = val$note;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C17373o.m67576n(C8780s3.f29324c).m67579j(this.val$note.getCid(), null);
                d dVar = d.this;
                C8780s3.m34066y(dVar.val$attVideo, dVar.val$uploadAttachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.s3$d$f */
        public class f implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                d dVar = d.this;
                C8780s3.m34066y(dVar.val$attVideo, dVar.val$uploadAttachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public d(final UploadAttachment val$uploadAttachment, final boolean val$isRemove, final AttVideo val$attVideo, final String val$suffix) {
            this.val$uploadAttachment = val$uploadAttachment;
            this.val$isRemove = val$isRemove;
            this.val$attVideo = val$attVideo;
            this.val$suffix = val$suffix;
        }

        @Override // java.lang.Runnable
        public void run() {
            AttVideo att_video;
            ArrayList<Attachment> attachment;
            AttVideo att_video2;
            AttVideo att_video3;
            ArrayList<Attachment> attachment2;
            AttVideo att_video4;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$uploadAttachment.getFrom() == C10883e.f36837U) {
                if (this.val$isRemove) {
                    Note noteM67270u = C17335g.m67238p(C8780s3.f29324c).m67270u(this.val$uploadAttachment.getId());
                    if (noteM67270u != null && (attachment2 = noteM67270u.getAttachment()) != null) {
                        Iterator<Attachment> it = attachment2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Attachment next = it.next();
                            if (next.getAttachmentType() == 29 && (att_video4 = next.getAtt_video()) != null && TextUtils.equals(att_video4.getFile_path(), this.val$attVideo.getFile_path())) {
                                att_video4.setStatus(2);
                                noteM67270u.setAttachment(attachment2);
                                if (noteM67270u.getEditorData() != null) {
                                    Attachment attachment3 = this.val$uploadAttachment.getAttachment();
                                    attachment3.getAtt_video().setStatus(2);
                                    EditorData editorDataM29105t = C7684a.m29093o(C8780s3.f29324c).m29105t(noteM67270u.getEditorData().getId(), attachment3);
                                    if (editorDataM29105t != null) {
                                        editorDataM29105t.setAttachmentList(attachment2);
                                    }
                                    noteM67270u.setEditorData(editorDataM29105t);
                                }
                                C17335g.m67238p(C8780s3.f29324c).m67243F(noteM67270u);
                                C8780s3.f29329h.post(new a(noteM67270u));
                            }
                        }
                    }
                } else {
                    Note noteM67270u2 = C17335g.m67238p(C8780s3.f29324c).m67270u(this.val$uploadAttachment.getId());
                    if (noteM67270u2 != null && noteM67270u2.getAttachment() != null) {
                        ArrayList<Attachment> attachment4 = noteM67270u2.getAttachment();
                        if (!attachment4.isEmpty()) {
                            Iterator<Attachment> it2 = attachment4.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Attachment next2 = it2.next();
                                if (next2.getAttachmentType() == 29 && (att_video3 = next2.getAtt_video()) != null && TextUtils.equals(next2.getAtt_video().getFile_path(), this.val$attVideo.getFile_path())) {
                                    att_video3.setResid(this.val$attVideo.getResid());
                                    att_video3.setUrl(null);
                                    att_video3.setObjectId(null);
                                    att_video3.setObjectId2(this.val$attVideo.getObjectId2());
                                    att_video3.setType(this.val$suffix);
                                    att_video3.setFile_path(null);
                                    att_video3.setCoverUrl(this.val$attVideo.getCoverUrl());
                                    att_video3.setFileLength(this.val$attVideo.getFileLength());
                                    att_video3.setVideoLength(this.val$attVideo.getVideoLength());
                                    att_video3.setCreateTime(this.val$attVideo.getCreateTime());
                                    next2.setAtt_video(att_video3);
                                    noteM67270u2.setAttachment(attachment4);
                                    if (noteM67270u2.getEditorData() != null) {
                                        EditorData editorDataM29105t2 = C7684a.m29093o(C8780s3.f29324c).m29105t(noteM67270u2.getEditorData().getId(), this.val$uploadAttachment.getAttachment());
                                        if (editorDataM29105t2 != null) {
                                            editorDataM29105t2.setAttachmentList(attachment4);
                                        }
                                        noteM67270u2.setEditorData(editorDataM29105t2);
                                    }
                                    C17335g.m67238p(C8780s3.f29324c).m67243F(noteM67270u2);
                                    C8780s3.f29329h.post(new b(noteM67270u2));
                                }
                            }
                        }
                    } else {
                        C8780s3.f29329h.post(new c());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (this.val$isRemove) {
                Note noteM67335w = C17337i.m67293t(C8780s3.f29324c).m67335w(this.val$uploadAttachment.getId());
                if (noteM67335w != null && (attachment = noteM67335w.getAttachment()) != null) {
                    Iterator<Attachment> it3 = attachment.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Attachment next3 = it3.next();
                        if (next3.getAttachmentType() == 29 && (att_video2 = next3.getAtt_video()) != null && TextUtils.equals(att_video2.getFile_path(), this.val$attVideo.getFile_path())) {
                            att_video2.setStatus(2);
                            noteM67335w.setAttachment(attachment);
                            if (noteM67335w.getEditorData() != null) {
                                Attachment attachment5 = this.val$uploadAttachment.getAttachment();
                                attachment5.getAtt_video().setStatus(2);
                                EditorData editorDataM29104s = C7684a.m29093o(C8780s3.f29324c).m29104s(noteM67335w.getEditorData().getId(), attachment5);
                                if (editorDataM29104s != null) {
                                    editorDataM29104s.setAttachmentList(attachment);
                                }
                                noteM67335w.setEditorData(editorDataM29104s);
                            }
                            C17337i.m67293t(C8780s3.f29324c).m67295F(noteM67335w);
                            C8780s3.f29329h.post(new RunnableC42070d(noteM67335w));
                        }
                    }
                }
            } else {
                Note noteM67335w2 = C17337i.m67293t(C8780s3.f29324c).m67335w(this.val$uploadAttachment.getId());
                this.val$uploadAttachment.getId();
                if (noteM67335w2 != null && noteM67335w2.getAttachment() != null) {
                    ArrayList<Attachment> attachment6 = noteM67335w2.getAttachment();
                    if (!attachment6.isEmpty()) {
                        Iterator<Attachment> it4 = attachment6.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            Attachment next4 = it4.next();
                            if (next4.getAttachmentType() == 29 && (att_video = next4.getAtt_video()) != null && TextUtils.equals(next4.getAtt_video().getFile_path(), this.val$attVideo.getFile_path())) {
                                att_video.setResid(this.val$attVideo.getResid());
                                att_video.setUrl(null);
                                att_video.setObjectId(null);
                                att_video.setObjectId2(this.val$attVideo.getObjectId2());
                                att_video.setType(this.val$suffix);
                                att_video.setFile_path(null);
                                att_video.setCoverUrl(this.val$attVideo.getCoverUrl());
                                att_video.setFileLength(this.val$attVideo.getFileLength());
                                att_video.setVideoLength(this.val$attVideo.getVideoLength());
                                att_video.setCreateTime(this.val$attVideo.getCreateTime());
                                next4.setAtt_video(att_video);
                                noteM67335w2.setAttachment(attachment6);
                                if (noteM67335w2.getEditorData() != null) {
                                    EditorData editorDataM29104s2 = C7684a.m29093o(C8780s3.f29324c).m29104s(noteM67335w2.getEditorData().getId(), this.val$uploadAttachment.getAttachment());
                                    if (editorDataM29104s2 != null) {
                                        editorDataM29104s2.setAttachmentList(attachment6);
                                    }
                                    noteM67335w2.setEditorData(editorDataM29104s2);
                                }
                                C17337i.m67293t(C8780s3.f29324c).m67295F(noteM67335w2);
                                C8780s3.f29329h.post(new e(noteM67335w2));
                            }
                        }
                    }
                } else {
                    C8780s3.f29329h.post(new f());
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.s3$e */
    public class e implements C22798v.m {

        /* renamed from: a */
        public final /* synthetic */ UploadAttachment f29340a;

        /* renamed from: b */
        public final /* synthetic */ long f29341b;

        /* renamed from: c */
        public final /* synthetic */ String f29342c;

        /* renamed from: d */
        public final /* synthetic */ String f29343d;

        public e(final UploadAttachment val$uploadAttachment, final long val$duration, final String val$filename, final String val$suffix) {
            this.f29340a = val$uploadAttachment;
            this.f29341b = val$duration;
            this.f29342c = val$filename;
            this.f29343d = val$suffix;
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: a */
        public void mo29108a(String errorMsg) {
            C8780s3.m34040B("----------uploadThumbnails-----onUploadFail--------errorMsg==" + errorMsg);
            C8780s3.m34044G(this.f29340a, this.f29341b, this.f29342c, this.f29343d, "");
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: b */
        public void mo29109b(List<String> listUrl) {
            if (listUrl == null || listUrl.isEmpty()) {
                return;
            }
            for (String str : listUrl) {
                C8780s3.m34040B("----------uploadThumbnails------onUploadSuccess-------url===" + str);
                C8780s3.m34044G(this.f29340a, this.f29341b, this.f29342c, this.f29343d, str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.s3$f */
    public class f implements InterfaceC40499d<TDataList<String>> {

        /* renamed from: a */
        public final /* synthetic */ C22798v.m f29344a;

        public f(final C22798v.m val$listener) {
            this.f29344a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C22798v.m mVar = this.f29344a;
            if (mVar != null) {
                mVar.mo29108a("");
            }
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TDataList<String> tDataList) {
            if (tDataList.getResult() == 1) {
                C22798v.m mVar = this.f29344a;
                if (mVar != null) {
                    mVar.mo29109b(tDataList.getData().getList());
                    return;
                }
                return;
            }
            C22798v.m mVar2 = this.f29344a;
            if (mVar2 != null) {
                mVar2.mo29108a(tDataList.getErrorMsg());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.s3$g */
    public class g implements InterfaceC40498c<TDataList<String>> {

        /* renamed from: a */
        public final /* synthetic */ UploadAttachment f29345a;

        /* renamed from: b */
        public final /* synthetic */ Context f29346b;

        public g(final UploadAttachment val$uploadAttachment, final Context val$context) {
            this.f29345a = val$uploadAttachment;
            this.f29346b = val$context;
        }

        /* renamed from: a */
        public TDataList<String> m34080a() {
            TDataList<String> tDataList;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM91542g = C22802x.m91542g(C8780s3.m34061r(this.f29345a), this.f29345a.getAttachment().getCid());
                if (!TextUtils.isEmpty(strM91542g)) {
                    File file = new File(strM91542g);
                    if (file.exists()) {
                        String strM91502s = C22798v.m91502s(this.f29346b, file);
                        if (!TextUtils.isEmpty(strM91502s)) {
                            tDataList = new TDataList<>();
                            tDataList.setResult(1);
                            TList<String> tList = new TList<>();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(strM91502s);
                            tList.setList(arrayList);
                            tDataList.setData(tList);
                        } else {
                            tDataList = new TDataList<>();
                            tDataList.setResult(0);
                            TList<String> tList2 = new TList<>();
                            tList2.setList(new ArrayList());
                            tDataList.setData(tList2);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return tDataList;
                    }
                    Context context = this.f29346b;
                    TDataList<String> tDataListGenerateErrorResult = AsyncTaskC26059c.generateErrorResult(context, null, context.getString(C25727R.string.exception_data_is_empty));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return tDataListGenerateErrorResult;
                }
                C8780s3.m34040B("----------uploadImages-----------" + this.f29346b.getString(C25727R.string.exception_data_json_error));
                Context context2 = this.f29346b;
                TDataList<String> tDataListGenerateErrorResult2 = AsyncTaskC26059c.generateErrorResult(context2, null, context2.getString(C25727R.string.exception_data_json_error));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataListGenerateErrorResult2;
            } catch (Exception e11) {
                e11.printStackTrace();
                TDataList<String> tDataListGenerateErrorResult3 = AsyncTaskC26059c.generateErrorResult(this.f29346b, e11, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataListGenerateErrorResult3;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TDataList<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TDataList<String> tDataListM34080a = m34080a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataListM34080a;
        }
    }

    /* renamed from: G */
    public static void m34044G(final UploadAttachment uploadAttachment, final long duration, final String title, final String suffix, final String thumbnails_url) {
        m34041D(uploadAttachment, duration, title, suffix, thumbnails_url, 0.0f);
    }

    /* renamed from: t */
    public int m34072t(Attachment attachment, int from, String id2) {
        if (attachment != null && attachment.getAttachmentType() == 29) {
            for (int i11 = 0; i11 < f29322a.size(); i11++) {
                UploadAttachment uploadAttachment = f29322a.get(i11);
                if (!TextUtils.isEmpty(attachment.getAtt_video().getFile_path()) && TextUtils.equals(attachment.getAtt_video().getFile_path(), uploadAttachment.getAttachment().getAtt_video().getFile_path()) && uploadAttachment.getFrom() == from && TextUtils.equals(id2, uploadAttachment.getId())) {
                    return uploadAttachment.getIsUploaded();
                }
            }
        }
        return -1;
    }

    /* renamed from: E */
    public static void m34042E(Context context, UploadAttachment uploadAttachment, C22798v.m listener) {
        if (uploadAttachment != null && uploadAttachment.getAttachment() != null && uploadAttachment.getAttachment().getAtt_video() != null) {
            C40496a.m164887c().m31224b(new g(uploadAttachment, context), f29327f).mo31205b(new f(listener));
            return;
        }
        m34040B("----------uploadImages-----------bitmap == null--");
        if (listener != null) {
            listener.mo29108a("");
        }
    }

    /* renamed from: F */
    public static void m34043F(UploadAttachment uploadAttachment, long duration, String filename, String suffix) {
        m34040B("----------uploadThumbnails-----------------");
        if (uploadAttachment.getAttachment() == null) {
            return;
        }
        m34042E(f29324c, uploadAttachment, new e(uploadAttachment, duration, filename, suffix));
    }

    /* renamed from: H */
    public static void m34045H(UploadAttachment uploadAttachment) {
        if (uploadAttachment == null || uploadAttachment.getAttachment() == null || uploadAttachment.getAttachment().getAtt_video() == null) {
            for (InterfaceC37924t interfaceC37924t : f29325d) {
                if (interfaceC37924t != null) {
                    interfaceC37924t.mo29639t1(uploadAttachment);
                }
            }
            f29322a.remove(uploadAttachment);
            return;
        }
        for (InterfaceC37924t interfaceC37924t2 : f29325d) {
            if (interfaceC37924t2 != null) {
                interfaceC37924t2.mo29650v1(uploadAttachment);
            }
        }
        AttVideo att_video = uploadAttachment.getAttachment().getAtt_video();
        String coverUrl = att_video.getCoverUrl();
        if (TextUtils.isEmpty(coverUrl) || !coverUrl.startsWith("http")) {
            m34043F(uploadAttachment, att_video.getVideoLength(), att_video.getFileTitle(), att_video.getType());
        } else {
            m34044G(uploadAttachment, att_video.getVideoLength(), att_video.getFileTitle(), att_video.getType(), coverUrl);
        }
    }

    @RequiresApi(api = 19)
    /* renamed from: I */
    public static void m34046I(ArrayList<UploadAttachment> attachmentArrayList) {
        Attachment attachment;
        AttVideo att_video;
        if (attachmentArrayList == null || attachmentArrayList.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < attachmentArrayList.size(); i11++) {
            UploadAttachment uploadAttachment = attachmentArrayList.get(i11);
            if (uploadAttachment != null && uploadAttachment.getAttachmentType() == 29 && (att_video = (attachment = uploadAttachment.getAttachment()).getAtt_video()) != null && TextUtils.isEmpty(att_video.getObjectId2()) && !TextUtils.isEmpty(attachment.getAtt_video().getFile_path())) {
                m34058o(uploadAttachment);
            }
        }
    }

    /* renamed from: o */
    public static void m34058o(UploadAttachment uploadAttachment) {
        if (uploadAttachment == null || uploadAttachment.getAttachment() == null || uploadAttachment.getAttachment().getAtt_video() == null) {
            for (InterfaceC37924t interfaceC37924t : f29325d) {
                if (interfaceC37924t != null) {
                    interfaceC37924t.mo29639t1(uploadAttachment);
                }
            }
            f29322a.remove(uploadAttachment);
            return;
        }
        String file_path = uploadAttachment.getAttachment().getAtt_video().getFile_path();
        if (TextUtils.isEmpty(file_path)) {
            m34045H(uploadAttachment);
            return;
        }
        File file = new File(file_path);
        Uri uriFromFile = file.exists() ? Uri.fromFile(file) : Uri.parse(file_path);
        if (uriFromFile == null) {
            m34045H(uploadAttachment);
            return;
        }
        if (!f29330i) {
            f29330i = true;
            C6431e.m23383b(f29324c).m23370d(uriFromFile).m23407f(new File(((C8619e) C32512d.m132358b(C8619e.class)).m132348b().m132352b("video_transcoding"), C39261d.m159734k("mp4"))).m23402a(540).m23405d(new b(uploadAttachment)).m23410i();
        } else {
            if (m34065x(uploadAttachment)) {
                return;
            }
            f29323b.add(uploadAttachment);
        }
    }

    /* renamed from: q */
    public static LiveData<UriFile> m34060q(Uri videoUri) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (videoUri == null) {
            mutableLiveData.postValue(null);
            return mutableLiveData;
        }
        UriFile.factory().mo22841d().mo22828a(f29324c, videoUri).observeForever(new a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: r */
    public static Bitmap m34061r(UploadAttachment uploadAttachment) {
        Bitmap bitmapDecodeFile;
        if (uploadAttachment == null || uploadAttachment.getAttachment() == null || uploadAttachment.getAttachment().getAtt_video() == null) {
            return null;
        }
        AttVideo att_video = uploadAttachment.getAttachment().getAtt_video();
        String coverUrl = att_video.getCoverUrl();
        if (TextUtils.isEmpty(coverUrl)) {
            String compressPath = att_video.getCompressPath();
            if (TextUtils.isEmpty(compressPath)) {
                compressPath = att_video.getFile_path();
            }
            return m34063u(compressPath);
        }
        File file = new File(coverUrl);
        if (file.exists() && (bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(file.getPath())) != null) {
            return bitmapDecodeFile;
        }
        String compressPath2 = att_video.getCompressPath();
        if (TextUtils.isEmpty(compressPath2)) {
            compressPath2 = att_video.getFile_path();
        }
        return m34063u(compressPath2);
    }

    /* renamed from: s */
    public static C8780s3 m34062s(Context context) {
        if (f29328g == null) {
            f29328g = new C8780s3(context.getApplicationContext());
        }
        return f29328g;
    }

    /* renamed from: w */
    public static void m34064w(AttVideo attVideo, UploadAttachment uploadAttachment, boolean isRemove, String suffix) {
        if (attVideo == null || uploadAttachment == null) {
            return;
        }
        f29326e.execute(new d(uploadAttachment, isRemove, attVideo, suffix));
    }

    /* renamed from: x */
    public static boolean m34065x(UploadAttachment uploadAttachment) {
        if (f29323b.isEmpty()) {
            return false;
        }
        Iterator<UploadAttachment> it = f29323b.iterator();
        while (it.hasNext()) {
            UploadAttachment next = it.next();
            AttVideo att_video = uploadAttachment.getAttachment().getAtt_video();
            AttVideo att_video2 = next.getAttachment().getAtt_video();
            if (TextUtils.equals(next.getId(), uploadAttachment.getId()) && att_video != null && att_video2 != null && TextUtils.equals(att_video.getFile_path(), att_video2.getFile_path())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: y */
    public static void m34066y(AttVideo attVideo, UploadAttachment uploadAttachment) {
        Attachment attachment;
        if (attVideo == null || uploadAttachment == null || (attachment = uploadAttachment.getAttachment()) == null) {
            return;
        }
        attachment.setAtt_video(attVideo);
        for (InterfaceC37924t interfaceC37924t : f29325d) {
            if (interfaceC37924t != null) {
                interfaceC37924t.mo29611n1(uploadAttachment);
            }
        }
        attachment.getAtt_video().setFile_path(null);
        f29322a.remove(uploadAttachment);
    }

    @RequiresApi(api = 19)
    /* renamed from: A */
    public void m34067A(Attachment attachment, String id2, int from) {
        if (attachment == null || attachment.getAttachmentType() != 29 || TextUtils.isEmpty(id2) || !TextUtils.isEmpty(attachment.getAtt_video().getObjectId2()) || TextUtils.isEmpty(attachment.getAtt_video().getFile_path())) {
            return;
        }
        for (int i11 = 0; i11 < f29322a.size(); i11++) {
            UploadAttachment uploadAttachment = f29322a.get(i11);
            if (!TextUtils.isEmpty(attachment.getAtt_video().getFile_path()) && TextUtils.equals(attachment.getAtt_video().getFile_path(), uploadAttachment.getAttachment().getAtt_video().getFile_path()) && from == uploadAttachment.getFrom() && TextUtils.equals(id2, uploadAttachment.getId())) {
                f29322a.remove(i11);
                uploadAttachment.setIsUploaded(0);
                m34069l(uploadAttachment);
                return;
            }
        }
        UploadAttachment uploadAttachment2 = new UploadAttachment();
        uploadAttachment2.setAttachment(attachment);
        uploadAttachment2.setId(id2);
        uploadAttachment2.setFrom(from);
        uploadAttachment2.setAttachmentType(29);
        uploadAttachment2.setIsUploaded(0);
        m34069l(uploadAttachment2);
    }

    /* renamed from: C */
    public void m34068C() {
        f29322a.clear();
    }

    /* renamed from: n */
    public void m34071n(InterfaceC37924t listener) {
        f29325d.add(listener);
    }

    /* renamed from: v */
    public int m34073v() {
        int i11 = 0;
        if (f29322a.isEmpty()) {
            return 0;
        }
        Iterator<UploadAttachment> it = f29322a.iterator();
        while (it.hasNext()) {
            UploadAttachment next = it.next();
            if (next != null && next.getIsUploaded() != 1) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: z */
    public void m34074z(InterfaceC37924t listener) {
        f29325d.remove(listener);
    }

    public C8780s3(Context mContext) {
        f29324c = mContext;
    }

    /* renamed from: D */
    public static void m34041D(final UploadAttachment uploadAttachment, final long duration, final String title, final String suffix, final String thumbnails_url, final float pp2) {
        Uri uriFromFile;
        String compressPath = uploadAttachment.getAttachment().getAtt_video().getCompressPath();
        if (!TextUtils.isEmpty(compressPath)) {
            File file = new File(compressPath);
            if (file.exists()) {
                uriFromFile = Uri.fromFile(file);
            } else {
                uriFromFile = null;
            }
        } else {
            String file_path = uploadAttachment.getAttachment().getAtt_video().getFile_path();
            File file2 = new File(file_path);
            if (file2.exists()) {
                uriFromFile = Uri.fromFile(file2);
            } else {
                uriFromFile = Uri.parse(file_path);
            }
        }
        if (uriFromFile == null) {
            for (InterfaceC37924t interfaceC37924t : f29325d) {
                if (interfaceC37924t != null) {
                    interfaceC37924t.mo29639t1(uploadAttachment);
                }
            }
            if (!TextUtils.isEmpty(uploadAttachment.getId()) && uploadAttachment.getAttachment() != null && uploadAttachment.getAttachment().getAtt_video() != null && uploadAttachment.getFrom() == C10883e.f36851e) {
                m34064w(uploadAttachment.getAttachment().getAtt_video(), uploadAttachment, true, uploadAttachment.getAttachment().getAtt_video().getType());
                return;
            } else {
                f29322a.remove(uploadAttachment);
                return;
            }
        }
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        cloudUploadConfig.putRequestParams("srcAsHd", "1");
        C10807b.m41066p().m41068B(uriFromFile, cloudUploadConfig, new c(uploadAttachment, duration, title, suffix, thumbnails_url, pp2));
    }

    /* renamed from: p */
    public static UploadAttachment m34059p(Context context, Uri videoUri, String note_cid, int from) {
        return C22795t0.m91472b(context, videoUri, note_cid, from);
    }

    /* renamed from: u */
    public static Bitmap m34063u(String path) throws IOException {
        if (!TextUtils.isEmpty(path) && !new File(path).exists()) {
            return MediaMetadata.getVideoFrameAtTime(f29324c, Uri.parse(path));
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(path);
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
                m34040B("----------getVideoBitmap-----------------Bitmap==" + frameAtTime.toString());
                try {
                    mediaMetadataRetriever.release();
                    return frameAtTime;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    return frameAtTime;
                }
            } catch (IOException e12) {
                e12.printStackTrace();
                return null;
            }
        } catch (Exception unused) {
            mediaMetadataRetriever.release();
            return null;
        } catch (Throwable th2) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009a, code lost:
    
        com.chaoxing.mobile.chat.manager.C8780s3.f29322a.add(r5);
        r0 = new java.util.ArrayList();
        r0.add(r5);
        m34046I(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00aa, code lost:
    
        return;
     */
    @RequiresApi(api = 19)
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m34069l(UploadAttachment uploadAttachment) {
        if (TextUtils.isEmpty(uploadAttachment.getAttachment().getAtt_video().getObjectId2()) && !TextUtils.isEmpty(uploadAttachment.getAttachment().getAtt_video().getFile_path())) {
            Iterator<UploadAttachment> it = f29322a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                UploadAttachment next = it.next();
                if (next.getAttachmentType() == uploadAttachment.getAttachmentType() && TextUtils.equals(uploadAttachment.getAttachment().getAtt_video().getFile_path(), next.getAttachment().getAtt_video().getFile_path()) && uploadAttachment.getFrom() == next.getFrom() && TextUtils.equals(next.getId(), uploadAttachment.getId()) && TextUtils.equals(next.getAttachment().getCid(), uploadAttachment.getAttachment().getCid())) {
                    if (next.getIsUploaded() != 0) {
                        f29322a.remove(next);
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @RequiresApi(api = 19)
    /* renamed from: m */
    public void m34070m(ArrayList<UploadAttachment> uploadAttachments) {
        if (!uploadAttachments.isEmpty()) {
            int i11 = 0;
            while (i11 < uploadAttachments.size()) {
                UploadAttachment uploadAttachment = uploadAttachments.get(i11);
                if (TextUtils.isEmpty(uploadAttachment.getAttachment().getAtt_video().getObjectId2()) && !TextUtils.isEmpty(uploadAttachment.getAttachment().getAtt_video().getFile_path())) {
                    Iterator<UploadAttachment> it = f29322a.iterator();
                    while (it.hasNext()) {
                        UploadAttachment next = it.next();
                        if (next.getAttachmentType() == uploadAttachment.getAttachmentType() && TextUtils.equals(uploadAttachment.getAttachment().getAtt_video().getFile_path(), next.getAttachment().getAtt_video().getFile_path()) && uploadAttachment.getFrom() == next.getFrom() && TextUtils.equals(next.getId(), uploadAttachment.getId())) {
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
                f29322a.addAll(uploadAttachments);
                m34046I(uploadAttachments);
            }
        }
    }

    /* renamed from: B */
    public static void m34040B(String msg) {
    }
}
