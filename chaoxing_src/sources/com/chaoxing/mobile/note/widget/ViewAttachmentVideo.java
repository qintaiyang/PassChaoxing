package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import ax.C2815a;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.clouddisk.C10381q;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.bean.FileRelation;
import com.chaoxing.mobile.note.dao.C17333e;
import com.chaoxing.mobile.note.p238ui.VideoViewActivity;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.util.UUID;
import java.util.concurrent.Executor;
import p1063wv.C41243d;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p987uf.C40506e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewAttachmentVideo extends ViewAttachment {

    /* renamed from: q */
    public static Executor f69275q = C10881c.m41487g();

    /* renamed from: h */
    public Context f69276h;

    /* renamed from: i */
    public LayoutInflater f69277i;

    /* renamed from: j */
    public ImageView f69278j;

    /* renamed from: k */
    public TextView f69279k;

    /* renamed from: l */
    public TextView f69280l;

    /* renamed from: m */
    public TextView f69281m;

    /* renamed from: n */
    public TextView f69282n;

    /* renamed from: o */
    public View f69283o;

    /* renamed from: p */
    public C10381q f69284p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentVideo$a */
    public class ViewOnClickListenerC18937a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttVideo f69285a;

        public ViewOnClickListenerC18937a(final AttVideo val$attVideo) {
            this.f69285a = val$attVideo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!CommonUtils.isFastClick(1000L)) {
                ViewAttachmentVideo.this.m74570q(this.f69285a);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentVideo$b */
    public class ViewOnLongClickListenerC18938b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18938b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ViewAttachmentVideo.this.f46800b != null) {
                ViewAttachmentVideo.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentVideo$c */
    public class C18939c implements InterfaceC40499d<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ AttVideo f69288a;

        /* renamed from: b */
        public final /* synthetic */ FileRelation f69289b;

        public C18939c(final AttVideo val$attVideo, final FileRelation val$fileRelation) {
            this.f69288a = val$attVideo;
            this.f69289b = val$fileRelation;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TMsg<String> tMsg) {
            if (tMsg == null || tMsg.getResult() != 1) {
                return;
            }
            ViewAttachmentVideo.this.m74567A(this.f69288a, this.f69289b);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentVideo$d */
    public class C18940d implements InterfaceC40499d<Result> {

        /* renamed from: a */
        public final /* synthetic */ String f69291a;

        /* renamed from: b */
        public final /* synthetic */ AttVideo f69292b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentVideo$d$a */
        public class a implements InterfaceC40499d<TMsg<String>> {

            /* renamed from: a */
            public final /* synthetic */ FileRelation f69294a;

            public a(final FileRelation val$fileRelation) {
                this.f69294a = val$fileRelation;
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(TMsg<String> tMsg) {
                if (tMsg == null || tMsg.getResult() != 1) {
                    return;
                }
                C18940d c18940d = C18940d.this;
                ViewAttachmentVideo.this.m74567A(c18940d.f69292b, this.f69294a);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        }

        public C18940d(final String val$objectId2, final AttVideo val$attVideo) {
            this.f69291a = val$objectId2;
            this.f69292b = val$attVideo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Result result) {
            if (result.getStatus() == 1) {
                if (result.getData() != null) {
                    FileRelation fileRelationM74573t = ViewAttachmentVideo.this.m74573t(this.f69291a, (String) result.getData());
                    ViewAttachmentVideo viewAttachmentVideo = ViewAttachmentVideo.this;
                    Uri uriM74574u = viewAttachmentVideo.m74574u(viewAttachmentVideo.getContext().getApplicationContext(), fileRelationM74573t);
                    if (uriM74574u != null) {
                        ViewAttachmentVideo.this.m74576w(uriM74574u.toString());
                        return;
                    }
                    if (!C33960f.m137136l(ViewAttachmentVideo.this.f69276h)) {
                        C6518a.m23606k(ViewAttachmentVideo.this.f69276h, "网络已断开").m23623s();
                        return;
                    } else if (C26117w.m106867s(fileRelationM74573t.getUrl())) {
                        ViewAttachmentVideo.this.m74577z(fileRelationM74573t, new a(fileRelationM74573t));
                        return;
                    } else {
                        ViewAttachmentVideo.this.m74567A(this.f69292b, fileRelationM74573t);
                        return;
                    }
                }
                C6518a.m23606k(ViewAttachmentVideo.this.f69276h, "暂时无法播放，请稍后再试…").m23623s();
                return;
            }
            C6518a.m23606k(ViewAttachmentVideo.this.f69276h, result.getMessage()).m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentVideo$e */
    public class DialogInterfaceOnClickListenerC18941e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ FileRelation f69296a;

        public DialogInterfaceOnClickListenerC18941e(final FileRelation val$fileRelation) {
            this.f69296a = val$fileRelation;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ViewAttachmentVideo.this.m74571r(this.f69296a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentVideo$f */
    public class C18942f implements InterfaceC40499d<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ FileRelation f69298a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC40499d f69299b;

        public C18942f(final FileRelation val$fileRelation, final InterfaceC40499d val$jobCallback) {
            this.f69298a = val$fileRelation;
            this.f69299b = val$jobCallback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TMsg<String> tMsg) throws InterruptedException {
            if (tMsg != null && tMsg.getResult() == 1) {
                C17333e c17333eM67158m = C17333e.m67158m(ViewAttachmentVideo.this.f69276h);
                FileRelation fileRelationM67162j = c17333eM67158m.m67162j(this.f69298a.getCrc());
                this.f69298a.setUrl(tMsg.getMsg());
                if (fileRelationM67162j != null) {
                    c17333eM67158m.m67166o(this.f69298a);
                } else {
                    c17333eM67158m.m67165n(this.f69298a);
                }
            }
            InterfaceC40499d interfaceC40499d = this.f69299b;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(tMsg);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC40499d interfaceC40499d = this.f69299b;
            if (interfaceC40499d != null) {
                interfaceC40499d.onError(throwable);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentVideo$g */
    public class C18943g implements InterfaceC40498c<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f69301a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentVideo$g$a */
        public class a extends C2815a<TMsg<String>> {
            public a() {
            }
        }

        public C18943g(final String val$url) {
            this.f69301a = val$url;
        }

        /* renamed from: a */
        public TMsg<String> m74582a() {
            TMsg<String> tMsg;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                tMsg = (TMsg) C41243d.m166798a().m107936s(C33627c.m135959g(this.f69301a), new a().m2969g());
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
            TMsg<String> tMsgM74582a = m74582a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgM74582a;
        }
    }

    public ViewAttachmentVideo(Context context) {
        super(context);
        m74565x(context);
    }

    /* renamed from: u */
    public final Uri m74574u(Context appContext, FileRelation relation) {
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

    /* renamed from: x */
    private void m74565x(Context context) {
        this.f69276h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f69277i = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_video_file, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m74566y(this.f46801c);
    }

    /* renamed from: y */
    private void m74566y(View mContainer) {
        this.f69278j = (ImageView) mContainer.findViewById(C8207R.id.ivImage);
        this.f69279k = (TextView) mContainer.findViewById(C8207R.id.tvSize);
        this.f69280l = (TextView) mContainer.findViewById(C8207R.id.tvTitle);
        this.f69282n = (TextView) mContainer.findViewById(C8207R.id.tvTime);
        TextView textView = (TextView) mContainer.findViewById(C8207R.id.tvProcess);
        this.f69281m = textView;
        textView.setVisibility(8);
        this.f69283o = mContainer.findViewById(C8207R.id.rlcontainer);
    }

    /* renamed from: A */
    public final void m74567A(AttVideo attVideo, FileRelation fileRelation) {
        if (!C33960f.m137135k(this.f69276h) || attVideo.getFileLength() < 1024) {
            m74571r(fileRelation);
        } else {
            m74568B(fileRelation);
        }
    }

    /* renamed from: B */
    public final void m74568B(final FileRelation fileRelation) {
        CustomerDialog customerDialog = new CustomerDialog(this.f69276h);
        customerDialog.m24858C("当前为2G/3G/4G网络,\n是否仍要播放视频?");
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC18941e(fileRelation));
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        if (attachment == null || (!(attachment.getAttachmentType() == 29 || attachment.getAttachmentType() == 28) || attachment.getAtt_video() == null)) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        AttVideo att_video = attachment.getAtt_video();
        this.f69278j.setImageResource(C8207R.drawable.icon_att_video);
        this.f69279k.setText(m74572s(att_video.getFileLength()));
        this.f69279k.setVisibility(0);
        if (C26117w.m106865q(att_video.getFileTitle())) {
            this.f69280l.setVisibility(8);
        } else {
            this.f69280l.setText(att_video.getFileTitle());
            this.f69280l.setVisibility(0);
        }
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC18937a(att_video));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC18938b());
        }
    }

    public View getRlcontainer() {
        return this.f69283o;
    }

    /* renamed from: p */
    public void m74569p() {
        this.f69283o.setBackgroundResource(C16970h.m65785g(this.f69276h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f69280l.setTextColor(C16970h.m65782d(this.f69276h, C8207R.color.textcolor_black));
        this.f69279k.setTextColor(C16970h.m65782d(this.f69276h, C8207R.color.CommentTextColor2));
    }

    /* renamed from: s */
    public String m74572s(long bytes) {
        long j11 = bytes / 1024;
        if (j11 <= 0) {
            return "" + bytes + NBSSpanMetricUnit.Byte;
        }
        long j12 = bytes / 1048576;
        if (j12 > 0) {
            return "" + j12 + C3734b.f7400h + (((bytes % 1048576) * 10) / 1048576) + NBSSpanMetricUnit.Megabytes;
        }
        return "" + j11 + C3734b.f7400h + (((bytes % 1024) * 10) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    /* renamed from: v */
    public final void m74575v(AttVideo attVideo) {
        Intent intent = new Intent(this.f69276h, (Class<?>) VideoViewActivity.class);
        intent.putExtra("attVideo", attVideo);
        getContext().startActivity(intent);
    }

    /* renamed from: w */
    public final void m74576w(String path) {
        Intent intent = new Intent(this.f69276h, (Class<?>) VideoViewActivity.class);
        intent.putExtra("attVideo_path", path);
        getContext().startActivity(intent);
    }

    public ViewAttachmentVideo(Context context, AttributeSet attrs) {
        super(context, attrs);
        m74565x(context);
    }

    /* renamed from: q */
    public final void m74570q(final AttVideo attVideo) {
        String objectId = attVideo.getObjectId();
        String url = attVideo.getUrl();
        if (!TextUtils.isEmpty(objectId) && !TextUtils.isEmpty(url)) {
            FileRelation fileRelationM74573t = m74573t(objectId, url);
            if (m74574u(getContext().getApplicationContext(), fileRelationM74573t) != null) {
                m74576w(url.toString());
                return;
            }
            if (!C33960f.m137136l(this.f69276h)) {
                C6518a.m23606k(this.f69276h, "网络已断开").m23623s();
                return;
            } else if (C26117w.m106867s(fileRelationM74573t.getUrl())) {
                m74577z(fileRelationM74573t, new C18939c(attVideo, fileRelationM74573t));
                return;
            } else {
                m74567A(attVideo, fileRelationM74573t);
                return;
            }
        }
        String objectId2 = attVideo.getObjectId2();
        C10381q c10381q = new C10381q(this.f69276h, attVideo);
        this.f69284p = c10381q;
        c10381q.m39586b((LifecycleOwner) this.f69276h, new C18940d(objectId2, attVideo));
    }

    /* renamed from: r */
    public void m74571r(final FileRelation fileRelation) {
        m74576w(fileRelation.getUrl());
    }

    /* renamed from: t */
    public final FileRelation m74573t(String objectId, String url) {
        if (C26117w.m106867s(objectId)) {
            FileRelation fileRelation = new FileRelation();
            fileRelation.setUrl(url);
            fileRelation.setCrc(UUID.randomUUID().toString());
            return fileRelation;
        }
        FileRelation fileRelationM67162j = C17333e.m67158m(this.f69276h).m67162j(objectId);
        if (fileRelationM67162j == null) {
            FileRelation fileRelation2 = new FileRelation();
            fileRelation2.setUrl(url);
            fileRelation2.setCrc(objectId);
            return fileRelation2;
        }
        return fileRelationM67162j;
    }

    /* renamed from: z */
    public final void m74577z(final FileRelation fileRelation, InterfaceC40499d<TMsg<String>> jobCallback) {
        C40496a.m164887c().mo31222a(new C18943g(C21883s.m87231r5(fileRelation.getCrc()))).mo31204a((LifecycleOwner) this.f69276h, new C18942f(fileRelation, jobCallback));
    }
}
