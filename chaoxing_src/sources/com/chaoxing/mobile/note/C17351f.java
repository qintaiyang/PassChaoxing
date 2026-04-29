package com.chaoxing.mobile.note;

import android.R;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import bw.C3030c;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttNoteVideo;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.attachment.view.AttachmentViewLive;
import com.chaoxing.mobile.attachment.view.AttachmentViewUnsupportedType;
import com.chaoxing.mobile.chat.PopupItemButton;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import fj.InterfaceC33089b;
import fj.InterfaceC33090c;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import ne.C37914j;
import o40.C38092b;
import org.json.JSONException;
import org.json.JSONObject;
import p1028vv.C40808a;
import p1028vv.C40809b;
import p540e9.C32778a;
import p899qv.C39327a;
import p961t9.C40262a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17351f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62061a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC33089b f62062b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f62063c;

        /* renamed from: d */
        public final /* synthetic */ String f62064d;

        public a(final PopupWindow val$pw, final InterfaceC33089b val$listener, final Attachment val$attachment, final String val$id) {
            this.f62061a = val$pw;
            this.f62062b = val$listener;
            this.f62063c = val$attachment;
            this.f62064d = val$id;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62061a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62061a.dismiss();
            }
            InterfaceC33089b interfaceC33089b = this.f62062b;
            if (interfaceC33089b != null) {
                interfaceC33089b.mo30055b(this.f62063c, this.f62064d);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62065a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f62066b;

        /* renamed from: c */
        public final /* synthetic */ Context f62067c;

        public b(final PopupWindow val$pw, final Attachment val$attachment, final Context val$context) {
            this.f62065a = val$pw;
            this.f62066b = val$attachment;
            this.f62067c = val$context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62065a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62065a.dismiss();
            }
            if (!C17351f.m67383s(this.f62066b)) {
                C17351f.m67386v(this.f62067c, this.f62066b);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C6518a.m23605j(this.f62067c, C8207R.string.attachment_forbidedownload_tip).m23623s();
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62068a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f62069b;

        /* renamed from: c */
        public final /* synthetic */ Context f62070c;

        public c(final PopupWindow val$pw, final Attachment val$attachment, final Context val$context) {
            this.f62068a = val$pw;
            this.f62069b = val$attachment;
            this.f62070c = val$context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62068a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62068a.dismiss();
            }
            if (C17351f.m67383s(this.f62069b)) {
                C6518a.m23605j(this.f62070c, C8207R.string.attachment_forbidedownload_tip).m23623s();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C17351f.m67373i(this.f62070c, this.f62069b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62071a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f62072b;

        /* renamed from: c */
        public final /* synthetic */ Context f62073c;

        public d(final PopupWindow val$pw, final Attachment val$attachment, final Context val$context) {
            this.f62071a = val$pw;
            this.f62072b = val$attachment;
            this.f62073c = val$context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62071a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62071a.dismiss();
            }
            if (C17351f.m67383s(this.f62072b)) {
                C6518a.m23605j(this.f62073c, C8207R.string.attachment_forbidedownload_tip).m23623s();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C17351f.m67367c(this.f62073c, this.f62072b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62074a;

        /* renamed from: b */
        public final /* synthetic */ Context f62075b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f62076c;

        public e(final PopupWindow val$pw, final Context val$context, final Attachment val$attachment) {
            this.f62074a = val$pw;
            this.f62075b = val$context;
            this.f62076c = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62074a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62074a.dismiss();
            }
            C17351f.m67385u(this.f62075b, this.f62076c);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62077a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f62078b;

        /* renamed from: c */
        public final /* synthetic */ Context f62079c;

        public f(final PopupWindow val$pw, final Attachment val$attachment, final Context val$context) {
            this.f62077a = val$pw;
            this.f62078b = val$attachment;
            this.f62079c = val$context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62077a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62077a.dismiss();
            }
            if (C17351f.m67383s(this.f62078b)) {
                C6518a.m23605j(this.f62079c, C8207R.string.attachment_forbidedownload_tip).m23623s();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C17351f.m67369e(this.f62079c, this.f62078b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62080a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f62081b;

        /* renamed from: c */
        public final /* synthetic */ Context f62082c;

        public g(final PopupWindow val$pw, final Attachment val$attachment, final Context val$context) {
            this.f62080a = val$pw;
            this.f62081b = val$attachment;
            this.f62082c = val$context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62080a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62080a.dismiss();
            }
            if (!C17351f.m67383s(this.f62081b)) {
                C17351f.m67386v(this.f62082c, this.f62081b);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C6518a.m23605j(this.f62082c, C8207R.string.attachment_forbidedownload_tip).m23623s();
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62083a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f62084b;

        /* renamed from: c */
        public final /* synthetic */ Context f62085c;

        public h(final PopupWindow val$pw, final Attachment val$attachment, final Context val$context) {
            this.f62083a = val$pw;
            this.f62084b = val$attachment;
            this.f62085c = val$context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62083a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62083a.dismiss();
            }
            if (C17351f.m67383s(this.f62084b)) {
                C6518a.m23605j(this.f62085c, C8207R.string.attachment_forbidedownload_tip).m23623s();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C17351f.m67373i(this.f62085c, this.f62084b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62086a;

        /* renamed from: b */
        public final /* synthetic */ Context f62087b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f62088c;

        public i(final PopupWindow val$pw, final Context val$context, final Attachment val$attachment) {
            this.f62086a = val$pw;
            this.f62087b = val$context;
            this.f62088c = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62086a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62086a.dismiss();
            }
            C17351f.m67385u(this.f62087b, this.f62088c);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.f$j */
    public class j implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Context f62089a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f62090b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.f$j$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(j.this.f62089a, message).m23623s();
            }
        }

        public j(final Context val$context, final Attachment val$attachment) {
            this.f62089a = val$context;
            this.f62090b = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(this.f62089a).m39680s(this.f62089a, this.f62090b, chooseFolder, chooseFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.f$k */
    public class k implements ViewAttachment.InterfaceC13654a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f62092a;

        /* renamed from: b */
        public final /* synthetic */ ViewAttachment f62093b;

        public k(final Attachment val$attachment, final ViewAttachment val$viewAttachment) {
            this.f62092a = val$attachment;
            this.f62093b = val$viewAttachment;
        }

        @Override // com.chaoxing.mobile.group.ViewAttachment.InterfaceC13654a
        /* renamed from: a */
        public void mo52512a() {
            if (this.f62092a.getAttachmentType() != 19) {
                C17351f.m67389y(this.f62093b, this.f62092a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.f$l */
    public class l implements InterfaceC39432g<String> {

        /* renamed from: a */
        public final /* synthetic */ Context f62094a;

        /* renamed from: b */
        public final /* synthetic */ String f62095b;

        public l(final Context val$context, final String val$imgUrl) {
            this.f62094a = val$context;
            this.f62095b = val$imgUrl;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String s11) throws Exception {
            if (!TextUtils.isEmpty(s11)) {
                C17351f.m67381q(this.f62094a, s11, this.f62095b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.f$m */
    public class m implements InterfaceC34336c0<String> {

        /* renamed from: a */
        public final /* synthetic */ Context f62096a;

        /* renamed from: b */
        public final /* synthetic */ String f62097b;

        /* renamed from: c */
        public final /* synthetic */ File f62098c;

        public m(final Context val$context, final String val$imgUrl, final File val$oriFile) {
            this.f62096a = val$context;
            this.f62097b = val$imgUrl;
            this.f62098c = val$oriFile;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<String> emitter) throws Exception {
            try {
                File file = ComponentCallbacks2C5403c.m17354E(this.f62096a).load(this.f62097b).m17534a1(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                if (file == null || !file.exists()) {
                    return;
                }
                C22784o.m91408h(file, this.f62098c);
                emitter.onNext(this.f62098c.getPath());
                emitter.onComplete();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            } catch (ExecutionException e12) {
                e12.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.f$o */
    public class o implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ boolean f62100a;

        public o(final boolean val$showReport) {
            this.f62100a = val$showReport;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            Attachment attachmentM156009a;
            if (attachmentView.getAttachment().getAttachmentType() != 19 && !(attachmentView instanceof AttachmentViewUnsupportedType)) {
                if (attachmentView.getAttachment().getAttachmentType() == 26) {
                    if (C26117w.m106867s(attachmentView.getAttachment().getAtt_voice().getObjectId2()) && C26117w.m106867s(attachmentView.getAttachment().getAtt_voice().getObjectId())) {
                        return true;
                    }
                } else if (attachmentView.getAttachment().getAttachmentType() == 29) {
                    if (C26117w.m106867s(attachmentView.getAttachment().getAtt_video().getObjectId2()) && C26117w.m106867s(attachmentView.getAttachment().getAtt_video().getObjectId())) {
                        return true;
                    }
                } else if (attachmentView instanceof AttachmentViewLive) {
                    if (!((AttachmentViewLive) attachmentView).m31960j()) {
                        return true;
                    }
                } else if (attachmentView.getAttachment().getAttachmentType() == 39 && (attachmentView.getAttachment().getAtt_book().getBookType() == 4 || attachmentView.getAttachment().getAtt_book().getBookType() == 5 || attachmentView.getAttachment().getAtt_book().getBookType() == 6)) {
                    C6518a.m23606k(attachmentView.getContext(), "不支持转发").m23623s();
                    return true;
                }
                Attachment attachment = attachmentView.getAttachment();
                if (attachment.getAttachmentType() == 51) {
                    AttNoteVideo att_noteVideo = attachment.getAtt_noteVideo();
                    if (att_noteVideo != null) {
                        String subObjectJsonString = att_noteVideo.getSubObjectJsonString();
                        if (!C26117w.m106867s(subObjectJsonString) && (attachmentM156009a = C37914j.m156009a(subObjectJsonString)) != null) {
                            C17351f.m67390z(attachmentView, attachmentM156009a, this.f62100a);
                        }
                    }
                } else {
                    C17351f.m67390z(attachmentView, attachment, this.f62100a);
                }
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$p */
    public class p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62101a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC33090c f62102b;

        public p(final PopupWindow val$pw, final InterfaceC33090c val$listener) {
            this.f62101a = val$pw;
            this.f62102b = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62101a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62101a.dismiss();
            }
            InterfaceC33090c interfaceC33090c = this.f62102b;
            if (interfaceC33090c != null) {
                interfaceC33090c.mo29723d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$q */
    public class q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62103a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC33090c f62104b;

        public q(final PopupWindow val$pw, final InterfaceC33090c val$listener) {
            this.f62103a = val$pw;
            this.f62104b = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62103a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62103a.dismiss();
            }
            InterfaceC33090c interfaceC33090c = this.f62104b;
            if (interfaceC33090c != null) {
                interfaceC33090c.mo29722c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$r */
    public class r implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62105a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC33090c f62106b;

        public r(final PopupWindow val$pw, final InterfaceC33090c val$listener) {
            this.f62105a = val$pw;
            this.f62106b = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62105a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62105a.dismiss();
            }
            InterfaceC33090c interfaceC33090c = this.f62106b;
            if (interfaceC33090c != null) {
                interfaceC33090c.mo29720a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$s */
    public class s implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62107a;

        /* renamed from: b */
        public final /* synthetic */ String f62108b;

        /* renamed from: c */
        public final /* synthetic */ Context f62109c;

        /* renamed from: d */
        public final /* synthetic */ String f62110d;

        public s(final PopupWindow val$pw, final String val$path, final Context val$context, final String val$imageHtml) {
            this.f62107a = val$pw;
            this.f62108b = val$path;
            this.f62109c = val$context;
            this.f62110d = val$imageHtml;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62107a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62107a.dismiss();
            }
            if (!C26117w.m106867s(this.f62108b)) {
                C17351f.m67371g(this.f62109c, this.f62108b);
            } else {
                C17351f.m67370f(this.f62109c, this.f62110d, "[图片]");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$t */
    public class t implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62111a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC33090c f62112b;

        public t(final PopupWindow val$pw, final InterfaceC33090c val$listener) {
            this.f62111a = val$pw;
            this.f62112b = val$listener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62111a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62111a.dismiss();
            }
            InterfaceC33090c interfaceC33090c = this.f62112b;
            if (interfaceC33090c != null) {
                interfaceC33090c.mo29721b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$u */
    public class u implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62113a;

        /* renamed from: b */
        public final /* synthetic */ Context f62114b;

        /* renamed from: c */
        public final /* synthetic */ String f62115c;

        public u(final PopupWindow val$pw, final Context val$context, final String val$html) {
            this.f62113a = val$pw;
            this.f62114b = val$context;
            this.f62115c = val$html;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62113a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62113a.dismiss();
            }
            C32778a.m133243c(this.f62114b).m133251i(ClipData.newPlainText("text", this.f62115c));
            C6518a.m23605j(this.f62114b, C8207R.string.copy_success_tip).m23623s();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.f$v */
    public class v implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62116a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f62117b;

        /* renamed from: c */
        public final /* synthetic */ Context f62118c;

        public v(final PopupWindow val$pw, final Attachment val$attachment, final Context val$context) {
            this.f62116a = val$pw;
            this.f62117b = val$attachment;
            this.f62118c = val$context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62116a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62116a.dismiss();
            }
            if (C17351f.m67383s(this.f62117b)) {
                C6518a.m23605j(this.f62118c, C8207R.string.attachment_forbidedownload_tip).m23623s();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C17351f.m67367c(this.f62118c, this.f62117b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.f$w */
    public interface w {
        /* renamed from: N */
        void m67392N();

        void onDismiss();
    }

    /* renamed from: b */
    public static boolean m67366b(Attachment attachment) {
        if (attachment == null) {
            return false;
        }
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType != 26 || attachment.getAtt_voice() == null) {
            return attachmentType == 18 && C10355f0.m39454M(attachment);
        }
        return true;
    }

    /* renamed from: c */
    public static void m67367c(Context context, Attachment attachment) {
        m67368d(context, attachment, false);
    }

    /* renamed from: g */
    public static void m67371g(Context context, String imgPath) {
        m67372h(context, imgPath, false);
    }

    /* renamed from: j */
    public static void m67374j(final AttachmentViewLayout viewAttachmentLayout) {
        m67375k(viewAttachmentLayout, false);
    }

    /* renamed from: m */
    public static PopupWindow m67377m(View view, Attachment attachment, int y11, Context context, boolean showReport) {
        Attachment attachmentM156009a;
        try {
            if (!C26119y.m106919e0(context) && attachment != null && y11 >= 0 && attachment.getAttachmentType() != 19) {
                if (attachment.getAttachmentType() == 26) {
                    if (C26117w.m106867s(attachment.getAtt_voice().getObjectId2()) && C26117w.m106867s(attachment.getAtt_voice().getObjectId())) {
                        return null;
                    }
                } else if (attachment.getAttachmentType() == 29) {
                    if (C26117w.m106867s(attachment.getAtt_video().getObjectId2()) && C26117w.m106867s(attachment.getAtt_video().getObjectId())) {
                        return null;
                    }
                } else if (attachment.getAttachmentType() == 39 && (attachment.getAtt_book().getBookType() == 4 || attachment.getAtt_book().getBookType() == 5 || attachment.getAtt_book().getBookType() == 6)) {
                    C6518a.m23606k(context, "不支持转发").m23623s();
                    return null;
                }
                if (attachment.getAttachmentType() != 51) {
                    return m67387w(view, attachment, y11, context, showReport);
                }
                AttNoteVideo att_noteVideo = attachment.getAtt_noteVideo();
                if (att_noteVideo != null) {
                    String subObjectJsonString = att_noteVideo.getSubObjectJsonString();
                    if (!C26117w.m106867s(subObjectJsonString) && (attachmentM156009a = C37914j.m156009a(subObjectJsonString)) != null) {
                        return m67387w(view, attachmentM156009a, y11, context, showReport);
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return null;
    }

    /* renamed from: n */
    public static PopupWindow m67378n(View view, Attachment attachment, int y11, String id2, Context context, boolean canDel, InterfaceC33089b listener) {
        Attachment attachmentM156009a;
        try {
            if (!C26119y.m106919e0(context) && attachment != null && y11 >= 0 && attachment.getAttachmentType() != 19) {
                if (attachment.getAttachmentType() == 26) {
                    if (C26117w.m106867s(attachment.getAtt_voice().getObjectId2()) && C26117w.m106867s(attachment.getAtt_voice().getObjectId())) {
                        return null;
                    }
                } else if (attachment.getAttachmentType() == 29) {
                    if (C26117w.m106867s(attachment.getAtt_video().getObjectId2()) && C26117w.m106867s(attachment.getAtt_video().getObjectId())) {
                        return null;
                    }
                } else if (attachment.getAttachmentType() == 39 && (attachment.getAtt_book().getBookType() == 4 || attachment.getAtt_book().getBookType() == 5 || attachment.getAtt_book().getBookType() == 6)) {
                    C6518a.m23606k(context, "不支持转发").m23623s();
                    return null;
                }
                if (attachment.getAttachmentType() != 51) {
                    return m67388x(view, attachment, y11, id2, context, canDel, listener);
                }
                AttNoteVideo att_noteVideo = attachment.getAtt_noteVideo();
                if (att_noteVideo != null) {
                    String subObjectJsonString = att_noteVideo.getSubObjectJsonString();
                    if (!C26117w.m106867s(subObjectJsonString) && (attachmentM156009a = C37914j.m156009a(subObjectJsonString)) != null) {
                        return m67388x(view, attachmentM156009a, y11, id2, context, canDel, listener);
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return null;
    }

    /* renamed from: o */
    public static PopupWindow m67379o(View rootView, String imageHtml, String path, int y11, boolean isEdit, Context context, InterfaceC33090c listener) {
        return m67380p(rootView, imageHtml, path, y11, isEdit, false, context, listener);
    }

    /* renamed from: s */
    public static boolean m67383s(Attachment attachment) {
        if (attachment != null) {
            int attachmentType = attachment.getAttachmentType();
            if (attachmentType == 18 && attachment.getAtt_clouddisk() != null) {
                return attachment.getAtt_clouddisk().getForbidDownload() == 1;
            }
            if (attachmentType == 26 && attachment.getAtt_voice() != null) {
                return attachment.getAtt_voice().getForbidDownload() == 1;
            }
            if (attachmentType == 29 && attachment.getAtt_video() != null && attachment.getAtt_video().getForbidDownload() == 1) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: w */
    public static PopupWindow m67387w(View rootview, Attachment attachment, int y11, Context context, boolean showReport) {
        Button button;
        try {
            if (C26119y.m106919e0(context)) {
                return null;
            }
            int attachmentType = attachment.getAttachmentType();
            ArrayList arrayList = new ArrayList();
            arrayList.add(PopupItemButton.BUTTON_COPY);
            if (!C39327a.f143039q && (attachmentType == 18 || attachmentType == 26 || attachmentType == 29)) {
                arrayList.add(PopupItemButton.BUTTON_SAVE_TO_CLOUD);
            }
            arrayList.add(PopupItemButton.BUTTON_FORWARD);
            if (showReport && m67366b(attachment)) {
                arrayList.add(PopupItemButton.BUTTON_REPORT);
            }
            View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_1, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
            PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
            popupWindow.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
            popupWindow.setOutsideTouchable(true);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                PopupItemButton popupItemButton = (PopupItemButton) arrayList.get(i11);
                if (i11 == 0) {
                    button = (Button) viewInflate.findViewById(C8207R.id.btn);
                } else {
                    View viewInflate2 = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                    Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
                    linearLayout.addView(viewInflate2);
                    button = button2;
                }
                int i12 = n.f62099a[popupItemButton.ordinal()];
                if (i12 == 4) {
                    button.setText(C8207R.string.topiclist_code_Copy);
                    button.setOnClickListener(new d(popupWindow, attachment, context));
                } else if (i12 == 6) {
                    button.setText(C8207R.string.save_to_cloud);
                    button.setOnClickListener(new b(popupWindow, attachment, context));
                } else if (i12 == 7) {
                    button.setText(C8207R.string.forward_shard);
                    button.setOnClickListener(new c(popupWindow, attachment, context));
                } else if (i12 == 8) {
                    button.setText(C8207R.string.topic_Report);
                    button.setOnClickListener(new e(popupWindow, context, attachment));
                }
            }
            popupWindow.showAtLocation(rootview, 49, 0, y11);
            C6778g.m24682d().m24684b(popupWindow);
            return popupWindow;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: x */
    public static PopupWindow m67388x(View rootview, Attachment attachment, int y11, String id2, Context context, boolean canDel, InterfaceC33089b listener) {
        Button button;
        try {
            if (C26119y.m106919e0(context)) {
                return null;
            }
            attachment.getAttachmentType();
            ArrayList arrayList = new ArrayList();
            arrayList.add(PopupItemButton.BUTTON_COPY);
            if (canDel) {
                arrayList.add(PopupItemButton.BUTTON_DELETE);
            }
            View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_1, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
            PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
            popupWindow.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
            popupWindow.setOutsideTouchable(true);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                PopupItemButton popupItemButton = (PopupItemButton) arrayList.get(i11);
                if (i11 == 0) {
                    button = (Button) viewInflate.findViewById(C8207R.id.btn);
                } else {
                    View viewInflate2 = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                    Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
                    linearLayout.addView(viewInflate2);
                    button = button2;
                }
                int i12 = n.f62099a[popupItemButton.ordinal()];
                if (i12 == 2) {
                    button.setText(C8207R.string.topiclist_code_Delete);
                    button.setOnClickListener(new a(popupWindow, listener, attachment, id2));
                } else if (i12 == 4) {
                    button.setText(C8207R.string.topiclist_code_Copy);
                    button.setOnClickListener(new v(popupWindow, attachment, context));
                }
            }
            popupWindow.showAtLocation(rootview, 49, 0, y11);
            C6778g.m24682d().m24684b(popupWindow);
            return popupWindow;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: y */
    public static void m67389y(View viewAttachment, final Attachment attachment) {
        m67390z(viewAttachment, attachment, false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.f$n */
    public static /* synthetic */ class n {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62099a;

        static {
            int[] iArr = new int[PopupItemButton.values().length];
            f62099a = iArr;
            try {
                iArr[PopupItemButton.BUTTON_EDIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62099a[PopupItemButton.BUTTON_DELETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62099a[PopupItemButton.BUTTON_SELECT_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62099a[PopupItemButton.BUTTON_COPY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62099a[PopupItemButton.BUTTON_REPLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f62099a[PopupItemButton.BUTTON_SAVE_TO_CLOUD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f62099a[PopupItemButton.BUTTON_FORWARD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f62099a[PopupItemButton.BUTTON_REPORT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: B */
    public static void m67364B(Attachment attachment) {
        if (attachment == null) {
            return;
        }
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 18 && attachment.getAtt_clouddisk() != null) {
            attachment.getAtt_clouddisk().setForbidDownload(0);
            return;
        }
        if (attachmentType == 26 && attachment.getAtt_voice() != null) {
            attachment.getAtt_voice().setForbidDownload(0);
        } else {
            if (attachmentType != 29 || attachment.getAtt_video() == null) {
                return;
            }
            attachment.getAtt_video().setForbidDownload(0);
        }
    }

    /* renamed from: k */
    public static void m67375k(final AttachmentViewLayout viewAttachmentLayout, boolean showReport) {
        if (viewAttachmentLayout == null) {
            return;
        }
        viewAttachmentLayout.setOnItemLongClickListener(new o(showReport));
    }

    /* renamed from: l */
    public static void m67376l(final ViewAttachment viewAttachment, final Attachment attachment) {
        if (viewAttachment == null || attachment == null) {
            return;
        }
        viewAttachment.setOnContentLongClickListener(new k(attachment, viewAttachment));
    }

    /* renamed from: p */
    public static PopupWindow m67380p(View rootView, String imageHtml, String path, int y11, boolean isEdit, boolean canComment, Context context, InterfaceC33090c listener) {
        Button button;
        if (!C26119y.m106919e0(context) && !C26117w.m106867s(imageHtml) && y11 >= 0) {
            try {
                ArrayList arrayList = new ArrayList();
                if (isEdit) {
                    arrayList.add(PopupItemButton.BUTTON_EDIT);
                    arrayList.add(PopupItemButton.BUTTON_DELETE);
                } else {
                    arrayList.add(PopupItemButton.BUTTON_COPY);
                }
                if (canComment) {
                    arrayList.add(PopupItemButton.BUTTON_REPLY);
                }
                View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_1, (ViewGroup) null);
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
                PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
                popupWindow.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
                popupWindow.setOutsideTouchable(true);
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    PopupItemButton popupItemButton = (PopupItemButton) arrayList.get(i11);
                    if (i11 == 0) {
                        button = (Button) viewInflate.findViewById(C8207R.id.btn);
                    } else {
                        View viewInflate2 = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                        Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
                        linearLayout.addView(viewInflate2);
                        button = button2;
                    }
                    int i12 = n.f62099a[popupItemButton.ordinal()];
                    if (i12 == 1) {
                        button.setText(C8207R.string.edit);
                        button.setOnClickListener(new p(popupWindow, listener));
                    } else if (i12 == 2) {
                        button.setText(C25727R.string.delete);
                        button.setOnClickListener(new q(popupWindow, listener));
                    } else if (i12 == 3) {
                        button.setText(C8207R.string.cc_select_all);
                        button.setOnClickListener(new r(popupWindow, listener));
                    } else if (i12 == 4) {
                        button.setText(C8207R.string.topiclist_code_Copy);
                        button.setOnClickListener(new s(popupWindow, path, context, imageHtml));
                    } else if (i12 == 5) {
                        button.setText(C8207R.string.tab_Comments);
                        button.setOnClickListener(new t(popupWindow, listener));
                    }
                }
                popupWindow.showAtLocation(rootView, 49, 0, y11);
                C6778g.m24682d().m24684b(popupWindow);
                return popupWindow;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: q */
    public static void m67381q(Context context, String imagePath, String url) {
        ArrayList arrayList = new ArrayList();
        ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
        forwardPictureInfo.setLocalPath(imagePath);
        forwardPictureInfo.setImgUrl(url);
        arrayList.add(forwardPictureInfo);
        SourceData sourceData = new SourceData();
        sourceData.setPictureInfoList(arrayList);
        C13449m.m51820J(context, 2, sourceData, null);
    }

    /* renamed from: r */
    public static void m67382r(Context context, TopicImage topicImage) {
        if (topicImage != null) {
            String localPath = topicImage.getLocalPath();
            String imgUrl = topicImage.getImgUrl();
            if (!TextUtils.isEmpty(localPath)) {
                m67381q(context, localPath, imgUrl);
                return;
            }
            if (TextUtils.isEmpty(imgUrl)) {
                return;
            }
            File file = new File(C3030c.m4697f(imgUrl));
            if (file.exists()) {
                m67381q(context, file.getPath(), imgUrl);
            } else {
                AbstractC34882z.create(new m(context, imgUrl, file)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new l(context, imgUrl));
            }
        }
    }

    /* renamed from: t */
    public static void m67384t(Context context, String type, String sourceIdstr, String sourceContent) {
        Intent intent = new Intent(context, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putString("sourceIdstr", sourceIdstr);
        bundle.putString("sourceContent", sourceContent);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: v */
    public static void m67386v(Context context, final Attachment attachment) {
        C10365p.m39541a(context, new j(context, attachment));
    }

    /* renamed from: A */
    public static PopupWindow m67363A(View rootView, String html, int centX, int y11, Context context) {
        Button button;
        if (!C26119y.m106919e0(context) && !C26117w.m106867s(html) && y11 >= 0) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(PopupItemButton.BUTTON_COPY);
                View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_1, (ViewGroup) null);
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
                PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
                popupWindow.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
                popupWindow.setOutsideTouchable(true);
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    PopupItemButton popupItemButton = (PopupItemButton) arrayList.get(i11);
                    if (i11 == 0) {
                        button = (Button) viewInflate.findViewById(C8207R.id.btn);
                    } else {
                        View viewInflate2 = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                        Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
                        linearLayout.addView(viewInflate2);
                        button = button2;
                    }
                    if (n.f62099a[popupItemButton.ordinal()] == 4) {
                        button.setText(C8207R.string.topiclist_code_Copy);
                        button.setOnClickListener(new u(popupWindow, context, html));
                    }
                }
                popupWindow.showAtLocation(rootView, 49, centX - (rootView.getWidth() / 2), y11);
                C6778g.m24682d().m24684b(popupWindow);
                return popupWindow;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: d */
    public static void m67368d(Context context, Attachment attachment, boolean isBatch) {
        C32778a.m133243c(context).m133251i(ClipData.newPlainText("attachment", "不支持在此处粘贴附件"));
        C40809b c40809bM165757d = C40809b.m165757d();
        C40808a c40808aM165747f = C40808a.m165747f(C40262a.m163454g(attachment));
        c40808aM165747f.m165755i("attachment");
        if (isBatch) {
            c40809bM165757d.m165766j(c40808aM165747f);
        } else {
            c40809bM165757d.m165765i(c40808aM165747f);
        }
        C6518a.m23605j(context, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: e */
    public static void m67369e(Context context, Attachment attachment) {
        C6335d.m22919d().mo22935D("copyAttachment...");
        C32778a.m133243c(context).m133251i(ClipData.newPlainText("attachment", "不支持在此处粘贴附件"));
        C40809b c40809bM165757d = C40809b.m165757d();
        C40808a c40808aM165747f = C40808a.m165747f(C40262a.m163454g(attachment));
        c40808aM165747f.m165755i("attachment");
        c40809bM165757d.m165765i(c40808aM165747f);
        C6518a.m23605j(context, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: f */
    public static void m67370f(Context context, String html, String text) {
        C32778a.m133243c(context).m133251i(ClipData.newPlainText("html", text));
        C40809b c40809bM165757d = C40809b.m165757d();
        C40808a c40808aM165747f = C40808a.m165747f(html);
        c40808aM165747f.m165755i("html");
        c40809bM165757d.m165765i(c40808aM165747f);
        C6518a.m23605j(context, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: h */
    public static void m67372h(Context context, String imgPath, boolean isBatch) {
        C32778a.m133243c(context).m133251i(ClipData.newPlainText("image", "[图片]"));
        C40809b c40809bM165757d = C40809b.m165757d();
        if (isBatch) {
            C40808a c40808aM165748g = C40808a.m165748g(imgPath);
            c40808aM165748g.m165755i("image");
            c40809bM165757d.m165766j(c40808aM165748g);
        } else {
            C40808a c40808aM165747f = C40808a.m165747f(imgPath);
            c40808aM165747f.m165755i("image");
            c40809bM165757d.m165765i(c40808aM165747f);
        }
        C6518a.m23605j(context, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: i */
    public static void m67373i(Context context, Attachment attachment) {
        LiveStatus liveStatus;
        AttChatCourse att_chat_course = attachment.getAtt_chat_course();
        if (att_chat_course != null && att_chat_course.getType() == 4 && ((liveStatus = (LiveStatus) att_chat_course.getLiveStatus(LiveStatus.class)) == null || liveStatus.getForward() == 0)) {
            C6518a.m23606k(context, "该直播不允许转发").m23623s();
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(attachment);
        C13449m.m51823M(context, sourceData);
    }

    /* renamed from: u */
    public static void m67385u(Context context, Attachment attachment) {
        String objectId;
        if (attachment.getAttachmentType() == 26) {
            objectId = attachment.getAtt_voice().getObjectId2();
        } else {
            objectId = attachment.getAtt_clouddisk().getObjectId();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("puid", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put("objectid", objectId);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        m67384t(context, "recording", objectId, jSONObject.toString());
    }

    /* renamed from: z */
    public static void m67390z(View viewAttachment, final Attachment attachment, boolean showReport) {
        Button button;
        int attachmentType = attachment.getAttachmentType();
        ArrayList arrayList = new ArrayList();
        arrayList.add(PopupItemButton.BUTTON_COPY);
        if (!C39327a.f143039q && (attachmentType == 18 || attachmentType == 26 || attachmentType == 29)) {
            arrayList.add(PopupItemButton.BUTTON_SAVE_TO_CLOUD);
        }
        arrayList.add(PopupItemButton.BUTTON_FORWARD);
        if (showReport && m67366b(attachment)) {
            arrayList.add(PopupItemButton.BUTTON_REPORT);
        }
        Context context = viewAttachment.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_1, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            PopupItemButton popupItemButton = (PopupItemButton) arrayList.get(i11);
            if (i11 == 0) {
                button = (Button) viewInflate.findViewById(C8207R.id.btn);
            } else {
                View viewInflate2 = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
                linearLayout.addView(viewInflate2);
                button = button2;
            }
            int i12 = n.f62099a[popupItemButton.ordinal()];
            if (i12 != 4) {
                if (i12 != 6) {
                    if (i12 != 7) {
                        if (i12 == 8) {
                            button.setText(C8207R.string.topic_Report);
                            button.setOnClickListener(new i(popupWindow, context, attachment));
                        }
                    } else {
                        button.setText(C8207R.string.forward_shard);
                        button.setOnClickListener(new h(popupWindow, attachment, context));
                    }
                } else {
                    button.setText(C8207R.string.save_to_cloud);
                    button.setOnClickListener(new g(popupWindow, attachment, context));
                }
            } else {
                button.setText(C8207R.string.forward_copy);
                button.setOnClickListener(new f(popupWindow, attachment, context));
            }
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        popupWindow.showAsDropDown(viewAttachment, (viewAttachment.getWidth() / 2) - (viewInflate.getMeasuredWidth() / 2), (-viewInflate.getMeasuredHeight()) - viewAttachment.getHeight());
        C6778g.m24682d().m24684b(popupWindow);
    }
}
