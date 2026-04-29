package com.chaoxing.mobile.note.manager;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import ax.C2815a;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.download.C6857d;
import com.chaoxing.download.C6858e;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.clouddisk.C10381q;
import com.chaoxing.mobile.note.bean.FileRelation;
import com.chaoxing.mobile.note.dao.C17333e;
import com.chaoxing.mobile.note.p238ui.VideoViewActivity;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.util.UUID;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p987uf.C40506e;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.manager.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17363e {

    /* renamed from: a */
    public Context f62164a;

    /* renamed from: b */
    public C6857d f62165b;

    /* renamed from: c */
    public i f62166c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.e$a */
    public class a implements InterfaceC40499d<Result> {

        /* renamed from: a */
        public final /* synthetic */ FileRelation f62167a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6842a f62168b;

        /* renamed from: c */
        public final /* synthetic */ AttVideo f62169c;

        public a(final FileRelation val$fileRelation, final InterfaceC6842a val$downloadListener, final AttVideo val$attVideo) {
            this.f62167a = val$fileRelation;
            this.f62168b = val$downloadListener;
            this.f62169c = val$attVideo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Result result) throws InterruptedException {
            if (result.getStatus() == 1) {
                if (result.getData() != null) {
                    String str = (String) result.getData();
                    this.f62167a.setUrl(str);
                    C17363e.this.m67475x(this.f62167a);
                    if (C17363e.this.m67473v(C8104e.m30969l().m30979m(), this.f62167a) != null) {
                        this.f62168b.mo23739d(C17363e.this.m67470s(this.f62169c));
                    } else {
                        C17363e c17363e = C17363e.this;
                        c17363e.m67468q(c17363e.m67470s(this.f62169c), str, this.f62168b);
                    }
                } else {
                    C6518a.m23606k(C17363e.this.f62164a, "暂时无法播放，请稍后再试…").m23623s();
                }
            } else if (result.getData() != null) {
                String str2 = (String) result.getData();
                if (C26117w.m106852d("converting", str2) || C26117w.m106852d("waiting", str2)) {
                    if (C17363e.this.f62166c != null) {
                        C17363e.this.f62166c.mo67486c(this.f62169c);
                    } else {
                        C6518a.m23606k(C17363e.this.f62164a, result.getMessage()).m23623s();
                    }
                }
            } else {
                C6518a.m23606k(C17363e.this.f62164a, result.getMessage()).m23623s();
            }
            this.f62168b.mo23745j(C17363e.this.m67470s(this.f62169c), null);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.e$b */
    public class b implements InterfaceC40499d<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ FileRelation f62171a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6842a f62172b;

        /* renamed from: c */
        public final /* synthetic */ AttVideo f62173c;

        public b(final FileRelation val$fileRelation, final InterfaceC6842a val$downloadListener, final AttVideo val$attVideo) {
            this.f62171a = val$fileRelation;
            this.f62172b = val$downloadListener;
            this.f62173c = val$attVideo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TMsg<String> tMsg) {
            if (tMsg == null || tMsg.getResult() != 1) {
                return;
            }
            if (C17363e.this.m67473v(C8104e.m30969l().m30979m(), this.f62171a) != null) {
                this.f62172b.mo23739d(C17363e.this.m67470s(this.f62173c));
            } else {
                C17363e c17363e = C17363e.this;
                c17363e.m67468q(c17363e.m67470s(this.f62173c), this.f62173c.getUrl(), this.f62172b);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.e$c */
    public class c implements InterfaceC40499d<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ AttVideo f62175a;

        /* renamed from: b */
        public final /* synthetic */ FileRelation f62176b;

        public c(final AttVideo val$attVideo, final FileRelation val$fileRelation) {
            this.f62175a = val$attVideo;
            this.f62176b = val$fileRelation;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TMsg<String> tMsg) {
            if (tMsg == null || tMsg.getResult() != 1) {
                return;
            }
            C17363e.this.m67474w(this.f62175a.getFile_path(), this.f62175a);
            C17363e.this.m67461A(this.f62175a, this.f62176b);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.e$d */
    public class d implements InterfaceC40499d<Result> {

        /* renamed from: a */
        public final /* synthetic */ FileRelation f62178a;

        /* renamed from: b */
        public final /* synthetic */ AttVideo f62179b;

        public d(final FileRelation val$fileRelation, final AttVideo val$attVideo) {
            this.f62178a = val$fileRelation;
            this.f62179b = val$attVideo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Result result) throws InterruptedException {
            if (result.getStatus() == 1) {
                if (result.getData() != null) {
                    String str = (String) result.getData();
                    if (!C26117w.m106865q(str)) {
                        if (!C33960f.m137136l(C17363e.this.f62164a)) {
                            C6518a.m23606k(C17363e.this.f62164a, "网络已断开").m23623s();
                            return;
                        }
                        if (!C26117w.m106865q(str)) {
                            this.f62178a.setUrl(str);
                            C17363e.this.m67475x(this.f62178a);
                            C17363e.this.m67474w(str, this.f62179b);
                            return;
                        } else {
                            this.f62178a.setUrl(str);
                            C17363e.this.m67475x(this.f62178a);
                            C17363e.this.m67474w(str, this.f62179b);
                            return;
                        }
                    }
                    C6518a.m23606k(C17363e.this.f62164a, "暂时无法播放，请稍后再试…").m23623s();
                    return;
                }
                C6518a.m23606k(C17363e.this.f62164a, "暂时无法播放，请稍后再试…").m23623s();
                return;
            }
            if (result.getData() != null) {
                String str2 = (String) result.getData();
                if (!C26117w.m106852d("converting", str2) && !C26117w.m106852d("waiting", str2)) {
                    C6518a.m23606k(C17363e.this.f62164a, result.getMessage()).m23623s();
                } else if (C17363e.this.f62166c != null) {
                    C17363e.this.f62166c.mo67486c(this.f62179b);
                } else {
                    C6518a.m23606k(C17363e.this.f62164a, result.getMessage()).m23623s();
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.e$e */
    public class e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ FileRelation f62181a;

        /* renamed from: b */
        public final /* synthetic */ AttVideo f62182b;

        public e(final FileRelation val$fileRelation, final AttVideo val$attVideo) {
            this.f62181a = val$fileRelation;
            this.f62182b = val$attVideo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C17363e.this.m67467p(this.f62181a, this.f62182b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.e$f */
    public class f implements InterfaceC6842a {

        /* renamed from: a */
        public final /* synthetic */ AttVideo f62184a;

        /* renamed from: b */
        public final /* synthetic */ FileRelation f62185b;

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: i */
        public boolean mo23744i(String s11, Context context, long l11, long l12) {
            return false;
        }

        public f(final AttVideo val$attVideo, final FileRelation val$fileRelation) {
            this.f62184a = val$attVideo;
            this.f62185b = val$fileRelation;
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: b */
        public void mo23738b(String s11) {
            if (C17363e.this.f62166c != null) {
                C17363e.this.f62166c.mo67485b(this.f62184a);
            }
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: d */
        public void mo23739d(String s11) {
            C17363e.this.m67474w(C3030c.m4703l(this.f62185b.getUrl()), this.f62184a);
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: j */
        public void mo23745j(String s11, Throwable throwable) {
            if (C17363e.this.f62166c != null) {
                C17363e.this.f62166c.mo67485b(this.f62184a);
            }
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: e */
        public void mo23740e(String s11) {
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: f */
        public void mo23741f(String s11) {
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: h */
        public void mo23743h() {
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: g */
        public void mo23742g(String s11, long l11, long l12, long l22) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.e$g */
    public class g implements InterfaceC40499d<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ FileRelation f62187a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC40499d f62188b;

        public g(final FileRelation val$fileRelation, final InterfaceC40499d val$jobCallback) {
            this.f62187a = val$fileRelation;
            this.f62188b = val$jobCallback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TMsg<String> tMsg) throws InterruptedException {
            if (tMsg != null && tMsg.getResult() == 1) {
                C17333e.m67158m(C17363e.this.f62164a);
                this.f62187a.setUrl(tMsg.getMsg());
                C17363e.this.m67475x(this.f62187a);
            }
            InterfaceC40499d interfaceC40499d = this.f62188b;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(tMsg);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC40499d interfaceC40499d = this.f62188b;
            if (interfaceC40499d != null) {
                interfaceC40499d.onError(throwable);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.e$h */
    public class h implements InterfaceC40498c<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f62190a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.manager.e$h$a */
        public class a extends C2815a<TMsg<String>> {
            public a() {
            }
        }

        public h(final String val$url) {
            this.f62190a = val$url;
        }

        /* renamed from: a */
        public TMsg<String> m67483a() {
            TMsg<String> tMsg;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                tMsg = (TMsg) C41243d.m166798a().m107936s(C33627c.m135959g(this.f62190a), new a().m2969g());
            } catch (Exception e11) {
                e11.printStackTrace();
                tMsg = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsg;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TMsg<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TMsg<String> tMsgM67483a = m67483a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgM67483a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.e$i */
    public interface i {
        /* renamed from: a */
        boolean mo67484a(String path, AttVideo attVideo);

        /* renamed from: b */
        boolean mo67485b(AttVideo attVideo);

        /* renamed from: c */
        boolean mo67486c(AttVideo attVideo);
    }

    /* renamed from: v */
    public final Uri m67473v(Context appContext, FileRelation relation) {
        if (relation == null) {
            return null;
        }
        if (C33960f.m137137m(relation.getLocalUri())) {
            Uri uri = Uri.parse(relation.getLocalUri());
            if (C40506e.m164895d(appContext, uri)) {
                return uri;
            }
        }
        if (C33960f.m137137m(relation.getUrl())) {
            String strM4703l = C3030c.m4703l(relation.getUrl());
            if (C33960f.m137137m(strM4703l)) {
                File file = new File(strM4703l);
                if (file.exists()) {
                    return Uri.fromFile(file);
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static /* synthetic */ FileRelation m67450b(CallData callData) {
        if (callData != null) {
            return (FileRelation) callData.getData();
        }
        return null;
    }

    /* renamed from: A */
    public final void m67461A(AttVideo attVideo, FileRelation fileRelation) {
        if (!C33960f.m137135k(this.f62164a) || attVideo.getFileLength() < 1024) {
            C6518a.m23606k(this.f62164a, "走下载").m23617m(1).m23623s();
        } else {
            m67463C(fileRelation, attVideo);
        }
    }

    /* renamed from: B */
    public void m67462B(i downloadVideoLisenter) {
        this.f62166c = downloadVideoLisenter;
    }

    /* renamed from: C */
    public final void m67463C(final FileRelation fileRelation, final AttVideo attVideo) {
        CustomerDialog customerDialog = new CustomerDialog(this.f62164a);
        customerDialog.m24858C("当前为2G/3G/4G网络,\n是否仍要播放视频?");
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new e(fileRelation, attVideo));
        customerDialog.show();
    }

    /* renamed from: m */
    public final LiveData<FileRelation> m67464m(final Context appContext, final AttVideo attVideo) {
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: com.chaoxing.mobile.note.manager.a
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C17363e.m67451c(this.f62157a, attVideo, appContext);
            }
        }).execute(), new InterfaceC39210l() { // from class: com.chaoxing.mobile.note.manager.b
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C17363e.m67450b((CallData) obj);
            }
        });
    }

    /* renamed from: n */
    public void m67465n(final AttVideo attVideo, final InterfaceC6842a downloadListener) {
        if (!C33960f.m137136l(this.f62164a)) {
            C6518a.m23606k(this.f62164a, "网络已断开").m23623s();
            return;
        }
        FileRelation fileRelationM67471t = m67471t(attVideo);
        if (!C26117w.m106867s(fileRelationM67471t.getUrl())) {
            m67468q(attVideo.getObjectId2(), fileRelationM67471t.getUrl(), downloadListener);
            return;
        }
        if (!C26117w.m106867s(attVideo.getObjectId2())) {
            new C10381q(this.f62164a, attVideo).m39586b((LifecycleOwner) this.f62164a, new a(fileRelationM67471t, downloadListener, attVideo));
        } else if (!C26117w.m106867s(attVideo.getObjectId())) {
            m67476y(fileRelationM67471t, new b(fileRelationM67471t, downloadListener, attVideo));
        } else {
            C6518a.m23606k(this.f62164a, "暂时无法播放，请稍后再试…").m23623s();
            downloadListener.mo23745j(null, null);
        }
    }

    /* renamed from: s */
    public final String m67470s(AttVideo attVideo) {
        return attVideo.getObjectId() + "_" + attVideo.getObjectId2();
    }

    /* renamed from: t */
    public final FileRelation m67471t(AttVideo attVideo) {
        FileRelation fileRelationM67164l;
        FileRelation fileRelationM67162j;
        FileRelation fileRelationM67163k;
        C17333e c17333eM67158m = C17333e.m67158m(this.f62164a);
        if (!C26117w.m106867s(attVideo.getObjectId2()) && (fileRelationM67163k = c17333eM67158m.m67163k(attVideo.getObjectId2())) != null) {
            return fileRelationM67163k;
        }
        if (!C26117w.m106867s(attVideo.getObjectId()) && (fileRelationM67162j = c17333eM67158m.m67162j(attVideo.getObjectId())) != null) {
            return fileRelationM67162j;
        }
        if (!C26117w.m106867s(attVideo.getUrl()) && (fileRelationM67164l = c17333eM67158m.m67164l(attVideo.getUrl())) != null) {
            return fileRelationM67164l;
        }
        FileRelation fileRelation = new FileRelation();
        fileRelation.setUrl(attVideo.getUrl());
        fileRelation.setCrc(attVideo.getObjectId());
        fileRelation.setObjectid(attVideo.getObjectId2());
        return fileRelation;
    }

    /* renamed from: w */
    public final void m67474w(String path, AttVideo attVideo) {
        i iVar = this.f62166c;
        if (iVar == null || !iVar.mo67484a(path, attVideo)) {
            Intent intent = new Intent(this.f62164a, (Class<?>) VideoViewActivity.class);
            intent.putExtra("attVideo_path", path);
            Attachment attachment = new Attachment();
            attachment.setAttachmentType(29);
            attachment.setAtt_video(attVideo);
            intent.putExtra("videoAttachment", attachment);
            if (!Activity.class.isInstance(this.f62164a)) {
                intent.addFlags(268435456);
            }
            this.f62164a.startActivity(intent);
        }
    }

    /* renamed from: x */
    public final void m67475x(FileRelation newFileRelation) throws InterruptedException {
        C17333e c17333eM67158m = C17333e.m67158m(this.f62164a);
        if (!C26117w.m106867s(newFileRelation.getObjectid()) && c17333eM67158m.m67163k(newFileRelation.getObjectid()) != null) {
            c17333eM67158m.m67167p(newFileRelation);
            return;
        }
        if (!C26117w.m106867s(newFileRelation.getCrc()) && c17333eM67158m.m67162j(newFileRelation.getCrc()) != null) {
            c17333eM67158m.m67166o(newFileRelation);
        } else if (C26117w.m106867s(newFileRelation.getUrl()) || c17333eM67158m.m67164l(newFileRelation.getUrl()) == null) {
            c17333eM67158m.m67165n(newFileRelation);
        } else {
            c17333eM67158m.m67168q(newFileRelation);
        }
    }

    public C17363e(Context mContext) {
        this.f62164a = mContext;
        this.f62165b = new C6857d(mContext);
    }

    /* renamed from: a */
    public static /* synthetic */ void m67449a(C17363e c17363e, AttVideo attVideo, FileRelation fileRelation) {
        c17363e.getClass();
        if (fileRelation != null && fileRelation.getLocalUri() != null) {
            c17363e.m67474w(fileRelation.getLocalUri(), attVideo);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ FileRelation m67451c(C17363e c17363e, AttVideo attVideo, Context context) {
        FileRelation fileRelationM67471t = c17363e.m67471t(attVideo);
        Uri uriM67473v = c17363e.m67473v(context, fileRelationM67471t);
        if (uriM67473v != null) {
            fileRelationM67471t.setLocalUri(uriM67473v.toString());
        }
        return fileRelationM67471t;
    }

    /* renamed from: d */
    public static /* synthetic */ void m67452d(C17363e c17363e, AttVideo attVideo, FileRelation fileRelation) {
        c17363e.getClass();
        if (fileRelation != null && fileRelation.getLocalUri() != null) {
            c17363e.m67474w(fileRelation.getLocalUri(), attVideo);
            return;
        }
        String objectId = attVideo.getObjectId();
        String url = attVideo.getUrl();
        if (!TextUtils.isEmpty(objectId) && !TextUtils.isEmpty(url)) {
            if (!C33960f.m137136l(c17363e.f62164a)) {
                C6518a.m23606k(c17363e.f62164a, "网络已断开").m23623s();
                return;
            } else if (C26117w.m106867s(fileRelation.getUrl())) {
                c17363e.m67476y(fileRelation, c17363e.new c(attVideo, fileRelation));
                return;
            } else {
                c17363e.m67461A(attVideo, fileRelation);
                return;
            }
        }
        new C10381q(c17363e.f62164a, attVideo).m39586b((LifecycleOwner) c17363e.f62164a, c17363e.new d(fileRelation, attVideo));
    }

    /* renamed from: o */
    public void m67466o(final AttVideo attVideo) {
        m67464m(C8104e.m30969l().m30979m(), attVideo).observeForever(new Observer() { // from class: com.chaoxing.mobile.note.manager.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C17363e.m67452d(this.f62162a, attVideo, (FileRelation) obj);
            }
        });
    }

    /* renamed from: p */
    public void m67467p(final FileRelation fileRelation, final AttVideo attVideo) {
        if (m67473v(C8104e.m30969l().m30979m(), fileRelation) != null) {
            m67474w(fileRelation.getUrl(), attVideo);
        } else {
            if (C26117w.m106867s(fileRelation.getUrl())) {
                return;
            }
            m67468q(m67470s(attVideo), fileRelation.getUrl(), new f(attVideo, fileRelation));
        }
    }

    /* renamed from: q */
    public final void m67468q(String downLoadId, String url, InterfaceC6842a listener) {
        if (C26117w.m106867s(url)) {
            return;
        }
        this.f62165b.m25103f(downLoadId, url, C3030c.m4703l(url), listener);
    }

    /* renamed from: r */
    public C6858e m67469r(AttVideo attVideo) {
        return C6857d.m25090j(m67470s(attVideo));
    }

    /* renamed from: u */
    public final FileRelation m67472u(String objectId, String url) {
        if (C26117w.m106867s(objectId)) {
            FileRelation fileRelation = new FileRelation();
            fileRelation.setUrl(url);
            fileRelation.setCrc(UUID.randomUUID().toString());
            return fileRelation;
        }
        FileRelation fileRelationM67162j = C17333e.m67158m(this.f62164a).m67162j(objectId);
        if (fileRelationM67162j == null) {
            FileRelation fileRelation2 = new FileRelation();
            fileRelation2.setUrl(url);
            fileRelation2.setCrc(objectId);
            return fileRelation2;
        }
        return fileRelationM67162j;
    }

    /* renamed from: y */
    public final void m67476y(final FileRelation fileRelation, InterfaceC40499d<TMsg<String>> jobCallback) {
        C40496a.m164887c().mo31222a(new h(C21883s.m87231r5(fileRelation.getCrc()))).mo31204a((LifecycleOwner) this.f62164a, new g(fileRelation, jobCallback));
    }

    /* renamed from: z */
    public void m67477z(final AttVideo attVideo) {
        m67464m(C8104e.m30969l().m30979m(), attVideo).observeForever(new Observer() { // from class: com.chaoxing.mobile.note.manager.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C17363e.m67449a(this.f62160a, attVideo, (FileRelation) obj);
            }
        });
    }
}
