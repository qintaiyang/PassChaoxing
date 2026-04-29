package com.chaoxing.mobile.forward;

import ae.C0133a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.CardInfo;
import com.chaoxing.mobile.attachment.bean.CourseList;
import com.chaoxing.mobile.attachment.bean.SubjectSettings;
import com.chaoxing.mobile.attachment.model.AppDownLoadObj;
import com.chaoxing.mobile.attachment.model.AttBook;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttClassQRCodeInfo;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.attachment.model.AttGroupInfo;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.model.AttNotice;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.attachment.model.MeetingNote;
import com.chaoxing.mobile.attachment.model.MicroCourse;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.main.Model.CurrentUserAuth;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.resource.C21232n;
import com.chaoxing.mobile.resource.ResGroup;
import com.chaoxing.mobile.resource.ResLive;
import com.chaoxing.mobile.resource.ResMicroCourse;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResNotice;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26108n;
import com.fanzhou.util.C26117w;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p584ft.C33154n;
import p899qv.C39327a;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardHeader extends LinearLayout {

    /* renamed from: f */
    public static final String f46023f = "ForwardHeader";

    /* renamed from: g */
    public static final int f46024g = 4;

    /* renamed from: a */
    public Context f46025a;

    /* renamed from: b */
    public LinearLayout f46026b;

    /* renamed from: c */
    public LinearLayout f46027c;

    /* renamed from: d */
    public TextView f46028d;

    /* renamed from: e */
    public InterfaceC13410w f46029e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$a */
    public class ViewOnClickListenerC13388a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46030a;

        public ViewOnClickListenerC13388a(final ForwardOption val$option) {
            this.f46030a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46030a.getOption());
            ForwardHeader.this.f46029e.mo51365p1();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$b */
    public class ViewOnClickListenerC13389b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46032a;

        public ViewOnClickListenerC13389b(final ForwardOption val$option) {
            this.f46032a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46032a.getOption());
            ForwardHeader.this.f46029e.mo51278E0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$c */
    public class ViewOnClickListenerC13390c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46034a;

        public ViewOnClickListenerC13390c(final ForwardOption val$option) {
            this.f46034a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46034a.getOption());
            ForwardHeader.this.f46029e.mo51279E2();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$d */
    public class ViewOnClickListenerC13391d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46036a;

        public ViewOnClickListenerC13391d(final ForwardOption val$option) {
            this.f46036a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46036a.getOption());
            ForwardHeader.this.f46029e.mo51348f4();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$e */
    public class ViewOnClickListenerC13392e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46038a;

        public ViewOnClickListenerC13392e(final ForwardOption val$option) {
            this.f46038a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46038a.getOption());
            ForwardHeader.this.f46029e.mo51350g1();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$f */
    public class ViewOnClickListenerC13393f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46040a;

        public ViewOnClickListenerC13393f(final ForwardOption val$option) {
            this.f46040a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46040a.getOption());
            ForwardHeader.this.f46029e.mo51274D3();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$g */
    public class ViewOnClickListenerC13394g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46042a;

        public ViewOnClickListenerC13394g(final ForwardOption val$option) {
            this.f46042a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46042a.getOption());
            ForwardHeader.this.f46029e.mo51297L1();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$h */
    public class ViewOnClickListenerC13395h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46044a;

        public ViewOnClickListenerC13395h(final ForwardOption val$option) {
            this.f46044a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46044a.getOption());
            ForwardHeader.this.f46029e.mo51314R0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$i */
    public class ViewOnClickListenerC13396i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46046a;

        public ViewOnClickListenerC13396i(final ForwardOption val$option) {
            this.f46046a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46046a.getOption());
            ForwardHeader.this.f46029e.mo51344d4();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$j */
    public class ViewOnClickListenerC13397j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46048a;

        public ViewOnClickListenerC13397j(final ForwardOption val$option) {
            this.f46048a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46048a.getOption());
            ForwardHeader.this.f46029e.mo51315R3("pdf");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$k */
    public class ViewOnClickListenerC13398k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46050a;

        public ViewOnClickListenerC13398k(final ForwardOption val$option) {
            this.f46050a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46050a.getOption());
            ForwardHeader.this.f46029e.mo51371s0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$l */
    public class ViewOnClickListenerC13399l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46052a;

        public ViewOnClickListenerC13399l(final ForwardOption val$option) {
            this.f46052a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46052a.getOption());
            ForwardHeader.this.f46029e.mo51315R3("word");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$m */
    public class ViewOnClickListenerC13400m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46054a;

        public ViewOnClickListenerC13400m(final ForwardOption val$option) {
            this.f46054a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46054a.getOption());
            ForwardHeader.this.f46029e.mo51387y3();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$n */
    public class ViewOnClickListenerC13401n implements View.OnClickListener {
        public ViewOnClickListenerC13401n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51338Z3();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$o */
    public class ViewOnClickListenerC13402o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46057a;

        public ViewOnClickListenerC13402o(final ForwardOption val$option) {
            this.f46057a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ForwardHeader.this.f46029e.mo51359k2(this.f46057a.getOption());
            ForwardHeader.this.f46029e.mo51325U0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$p */
    public class ViewOnClickListenerC13403p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46059a;

        public ViewOnClickListenerC13403p(final ForwardOption val$option) {
            this.f46059a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ForwardHeader.this.f46029e.mo51359k2(this.f46059a.getOption());
            ForwardHeader.this.f46029e.mo51374t2();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$q */
    public class ViewOnClickListenerC13404q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46061a;

        public ViewOnClickListenerC13404q(final ForwardOption val$option) {
            this.f46061a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ForwardHeader.this.f46029e.mo51359k2(this.f46061a.getOption());
            ForwardHeader.this.f46029e.mo51306O0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$r */
    public class ViewOnClickListenerC13405r implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46063a;

        public ViewOnClickListenerC13405r(final ForwardOption val$option) {
            this.f46063a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ForwardHeader.this.f46029e.mo51359k2(this.f46063a.getOption());
            ForwardHeader.this.f46029e.mo51377u0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$s */
    public class ViewOnClickListenerC13406s implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46065a;

        public ViewOnClickListenerC13406s(final ForwardOption val$option) {
            this.f46065a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ForwardHeader.this.f46029e.mo51359k2(this.f46065a.getOption());
            ForwardHeader.this.f46029e.mo51369r0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$t */
    public class ViewOnClickListenerC13407t implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46067a;

        public ViewOnClickListenerC13407t(final ForwardOption val$option) {
            this.f46067a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ForwardHeader.this.f46029e.mo51359k2(this.f46067a.getOption());
            ForwardHeader.this.f46029e.mo51333W1();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$u */
    public class ViewOnClickListenerC13408u implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46069a;

        public ViewOnClickListenerC13408u(final ForwardOption val$option) {
            this.f46069a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46069a.getOption());
            ForwardHeader.this.f46029e.mo51271C2();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$v */
    public class ViewOnClickListenerC13409v implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardOption f46071a;

        public ViewOnClickListenerC13409v(final ForwardOption val$option) {
            this.f46071a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardHeader.this.f46029e.mo51359k2(this.f46071a.getOption());
            ForwardHeader.this.f46029e.mo51372s4();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardHeader$w */
    public interface InterfaceC13410w {
        /* renamed from: C2 */
        void mo51271C2();

        /* renamed from: D3 */
        void mo51274D3();

        /* renamed from: E0 */
        void mo51278E0();

        /* renamed from: E2 */
        void mo51279E2();

        /* renamed from: L1 */
        void mo51297L1();

        /* renamed from: O0 */
        void mo51306O0();

        /* renamed from: R0 */
        void mo51314R0();

        /* renamed from: R3 */
        void mo51315R3(String type);

        /* renamed from: U0 */
        void mo51325U0();

        /* renamed from: W1 */
        void mo51333W1();

        /* renamed from: Z3 */
        void mo51338Z3();

        /* renamed from: d4 */
        void mo51344d4();

        /* renamed from: f4 */
        void mo51348f4();

        /* renamed from: g1 */
        void mo51350g1();

        /* renamed from: j3 */
        void mo51357j3();

        /* renamed from: k2 */
        void mo51359k2(String option);

        /* renamed from: p1 */
        void mo51365p1();

        /* renamed from: q3 */
        void mo51368q3();

        /* renamed from: r0 */
        void mo51369r0();

        /* renamed from: s0 */
        void mo51371s0();

        /* renamed from: s4 */
        void mo51372s4();

        /* renamed from: t2 */
        void mo51374t2();

        /* renamed from: u0 */
        void mo51377u0();

        /* renamed from: y3 */
        void mo51387y3();
    }

    public ForwardHeader(Context context) {
        super(context);
        m51652Y(context);
    }

    /* renamed from: y */
    public static Resource m51629y(Attachment attachment, SourceData sourceData) {
        return m51630z(attachment, sourceData, 0);
    }

    /* renamed from: N */
    public Resource m51644N(ForwardParams params) {
        return m51623O(null, params);
    }

    /* renamed from: V */
    public final WXShareBean m51649V(Attachment attachment, boolean friendsCircle, boolean isQQ) {
        if (attachment == null) {
            return null;
        }
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 1) {
            return m51646S(attachment, friendsCircle, isQQ);
        }
        if (attachmentType == 2) {
            return m51641K(attachment, friendsCircle, isQQ);
        }
        if (attachmentType == 3 || attachmentType == 4 || attachmentType == 5 || attachmentType == 6) {
            if (attachment.getAtt_subject() == null || attachment.getAtt_subject().getSettings() == null || attachment.getAtt_subject().getSettings().getLevel() > 200) {
                return null;
            }
            return m51645R(attachment, friendsCircle);
        }
        if (attachmentType == 16) {
            return m51643M(attachment, friendsCircle);
        }
        if (attachmentType == 17) {
            return m51635E(attachment, friendsCircle);
        }
        if (attachmentType == 8) {
            return m51642L(attachment, friendsCircle, isQQ);
        }
        if (attachmentType == 7) {
            return m51637G(attachment, friendsCircle);
        }
        if (attachmentType == 24) {
            return m51631A(attachment, friendsCircle);
        }
        if (attachmentType == 15) {
            if (attachment.getAtt_chat_course() != null && attachment.getAtt_chat_course().getType() == 4) {
                return m51638H(attachment, friendsCircle);
            }
        } else {
            if (attachmentType == 25) {
                return m51650W(attachment, friendsCircle);
            }
            if (attachmentType == 18) {
                return m51634D(attachment, friendsCircle);
            }
            if (attachmentType == 29) {
                return m51647T(attachment, friendsCircle);
            }
            if (attachmentType == 39) {
                return m51632B(attachment, friendsCircle);
            }
            if (attachmentType == 41) {
                return m51640J(attachment, friendsCircle);
            }
            if (attachmentType == 44) {
                return m51633C(attachment, friendsCircle);
            }
            if (attachmentType == 50) {
                return m51639I(attachment, friendsCircle);
            }
        }
        return null;
    }

    /* renamed from: g */
    public final boolean m51661g(ForwardParams params) {
        return true;
    }

    /* renamed from: h */
    public final boolean m51662h(ForwardParams params) {
        CurrentUserAuth currentUserAuthM66321e;
        boolean z11;
        int attachmentType;
        if (params == null || (currentUserAuthM66321e = C17116d.m66319d().m66321e()) == null) {
            return false;
        }
        int role = currentUserAuthM66321e.getRole();
        int sourceType = params.getSourceType();
        if (params.getAttachmentList().isEmpty()) {
            z11 = false;
            attachmentType = 0;
        } else {
            Attachment attachment = params.getAttachmentList().get(0);
            attachmentType = attachment.getAttachmentType();
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            z11 = att_chat_course != null && att_chat_course.getType() == 4;
        }
        return role == 5 && !((sourceType != 3 && sourceType != 6 && sourceType != 7 && sourceType != 1 && sourceType != 2 && sourceType != 15 && !z11 && sourceType != 25 && sourceType != 41 && (sourceType != 9 || (attachmentType != 1 && attachmentType != 2))) || params.getAttachmentList() == null || params.getAttachmentList().isEmpty());
    }

    /* renamed from: k */
    public final boolean m51665k(ForwardParams params) {
        return true;
    }

    /* renamed from: n */
    public final boolean m51668n(ForwardParams params) {
        return true;
    }

    /* renamed from: o */
    public final boolean m51669o(ForwardParams params) {
        return true;
    }

    /* renamed from: w */
    public final boolean m51677w(ForwardParams params) {
        Attachment attachment;
        AttSubject att_subject;
        if (params == null || params.getAttachmentList() == null || params.getAttachmentList().isEmpty() || params.getAttachmentList().size() > 1 || (attachment = params.getAttachmentList().get(0)) == null) {
            return false;
        }
        if (attachment.getAttachmentType() == 3) {
            AttSubject att_subject2 = attachment.getAtt_subject();
            if (att_subject2 != null && att_subject2.getCategory() == 0) {
                return true;
            }
        } else if (attachment.getAttachmentType() == 6 && (att_subject = attachment.getAtt_subject()) != null && att_subject.getSettings() != null && att_subject.getSettings().getSourceConfig() != null && !C26117w.m106867s(att_subject.getSettings().getSourceConfig().getAidEncKey())) {
            return true;
        }
        return false;
    }

    /* renamed from: P */
    public static String m51624P(String url, int attachmentType) {
        if (C26108n.f100235i == 1000) {
            return url;
        }
        if (attachmentType == 7 || attachmentType == 2 || attachmentType == 8 || attachmentType == 2 || attachmentType == 1) {
            if (url.contains("?")) {
                return url + "&a=" + C26108n.f100235i;
            }
            return url + "?a=" + C26108n.f100235i;
        }
        if (url.contains("?")) {
            return url + "&appId=" + C26108n.f100235i;
        }
        return url + "?appId=" + C26108n.f100235i;
    }

    /* renamed from: c0 */
    public static void m51628c0(List<ForwardOption> options) {
        ArrayList arrayList = new ArrayList();
        Iterator<ForwardOption> it = options.iterator();
        while (it.hasNext()) {
            ForwardOption next = it.next();
            if (!C26117w.m106852d(next.getOption(), ForwardActivity.f45713T) && !C26117w.m106852d(next.getOption(), ForwardActivity.f45726a1) && !next.isAvailable()) {
                it.remove();
                arrayList.add(next);
            }
        }
        if (7 - options.size() <= 0) {
            if (options.size() >= 8) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(options.subList(0, 7));
                options.clear();
                options.addAll(arrayList2);
                return;
            }
            return;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ForwardOption forwardOption = (ForwardOption) arrayList.get(i11);
            if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45723Z) || C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45725a0) || C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45716V0)) {
                options.add(forwardOption);
                if (options.size() >= 7) {
                    return;
                }
            }
        }
    }

    private ForwardItem getForwardMoreItem() {
        ForwardOption forwardOption = new ForwardOption();
        forwardOption.setAvailable(true);
        forwardOption.setIcon("ic_forward_more");
        forwardOption.setDisabledIcon("ic_forward_more");
        forwardOption.setOption(this.f46025a.getString(C8207R.string.forward_more));
        ForwardItem forwardItemM51651X = m51651X();
        forwardItemM51651X.setData(forwardOption);
        forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13401n());
        return forwardItemM51651X;
    }

    /* renamed from: G */
    public final WXShareBean m51637G(Attachment attachment, boolean friendsCircle) {
        AttGroupInfo att_group;
        if (C39327a.f143039q || (att_group = attachment.getAtt_group()) == null) {
            return null;
        }
        String shareUrl = att_group.getShareUrl();
        String groupName = att_group.getGroupName();
        WXShareBean wXShareBean = new WXShareBean();
        wXShareBean.setWithTargetUrl(shareUrl);
        wXShareBean.setTitleText(groupName);
        String str = att_group.getGroupLogo().get(0);
        if (C33960f.m137137m(str)) {
            wXShareBean.setWithMedia(str);
        }
        wXShareBean.setWithText(C33960f.m137127c(att_group.getCreatorName()) ? "" : att_group.getCreatorName());
        wXShareBean.setIsFrients(friendsCircle);
        wXShareBean.setAttachmentType(attachment.getAttachmentType());
        return wXShareBean;
    }

    /* renamed from: I */
    public final WXShareBean m51639I(Attachment attachment, boolean friendsCircle) {
        WXShareBean wXShareBean = new WXShareBean();
        MeetingNote att_meeting_note = attachment.getAtt_meeting_note();
        wXShareBean.setWithTargetUrl(att_meeting_note.getShareurl());
        wXShareBean.setTitleText(att_meeting_note.getTitle());
        CardInfo cardInfo = attachment.getCardInfo();
        if (cardInfo != null) {
            wXShareBean.setWithText(cardInfo.getContent());
            wXShareBean.setIsFrients(friendsCircle);
        }
        wXShareBean.setAttachmentType(attachment.getAttachmentType());
        return wXShareBean;
    }

    /* renamed from: K */
    public final WXShareBean m51641K(Attachment attachment, boolean friendsCircle, boolean isQQ) {
        WXShareBean wXShareBean = new WXShareBean();
        AttNote att_note = attachment.getAtt_note();
        String shareUrl = att_note.getShareUrl();
        if (!C26117w.m106867s(att_note.getNoteUrl())) {
            shareUrl = att_note.getNoteUrl();
        }
        String title = att_note.getTitle();
        String contentTxt = att_note.getContentTxt();
        String contentTxt2 = "";
        String creatorName = isQQ ? "" : att_note.getCreatorName();
        List<String> images = att_note.getImages();
        if (C26117w.m106865q(title)) {
            title = "笔记";
        }
        String str = (C26117w.m106865q(title) && C26117w.m106865q(contentTxt)) ? "笔记" : title;
        if (!C26117w.m106865q(creatorName) || !C26117w.m106865q(contentTxt)) {
            if (C26117w.m106865q(creatorName) && !C26117w.m106865q(contentTxt)) {
                contentTxt2 = att_note.getContentTxt();
            } else if (C26117w.m106865q(creatorName) || !C26117w.m106865q(contentTxt)) {
                contentTxt2 = creatorName + "\r\n" + att_note.getContentTxt();
            } else {
                contentTxt2 = creatorName;
            }
        }
        String strM98171b = (images == null || images.isEmpty()) ? null : ImageUrlBuilder.m98169l(images.get(0)).m98180k(120).m98171b();
        if (C33960f.m137127c(strM98171b)) {
            strM98171b = "ic_share_note";
        }
        wXShareBean.setIsFrients(friendsCircle);
        wXShareBean.setTitleText(str);
        wXShareBean.setWithText(contentTxt2);
        wXShareBean.setWithTargetUrl(shareUrl);
        wXShareBean.setWithMedia(strM98171b);
        wXShareBean.setAttachmentType(attachment.getAttachmentType());
        return wXShareBean;
    }

    /* renamed from: S */
    public final WXShareBean m51646S(Attachment attachment, boolean friendsCircle, boolean isQQ) {
        String strM98171b = null;
        if (C39327a.f143039q) {
            return null;
        }
        WXShareBean wXShareBean = new WXShareBean();
        AttTopic att_topic = attachment.getAtt_topic();
        if (att_topic == null) {
            C6335d.m22919d().m23008u().mo22907e(f46023f, "getTopicShareParam error");
            return null;
        }
        String title = att_topic.getTitle();
        String shareUrl = att_topic.getShareUrl();
        String content = att_topic.getContent();
        String content2 = "";
        String creatorName = isQQ ? "" : att_topic.getCreatorName();
        List<String> images = att_topic.getImages();
        if (C26117w.m106865q(title)) {
            title = "话题";
        }
        String str = (C26117w.m106865q(title) && C26117w.m106865q(content)) ? "话题" : title;
        if (!C26117w.m106865q(creatorName) || !C26117w.m106865q(content)) {
            if (C26117w.m106865q(creatorName) && !C26117w.m106865q(content)) {
                content2 = att_topic.getContent();
            } else if (C26117w.m106865q(creatorName) || !C26117w.m106865q(content)) {
                content2 = creatorName + "\r\n" + att_topic.getContent();
            } else {
                content2 = creatorName;
            }
        }
        if (images != null && !images.isEmpty()) {
            strM98171b = ImageUrlBuilder.m98169l(images.get(0)).m98180k(120).m98171b();
        }
        if (C33960f.m137127c(strM98171b)) {
            strM98171b = "ic_share_topic";
        }
        wXShareBean.setIsFrients(friendsCircle);
        wXShareBean.setTitleText(str);
        wXShareBean.setWithText(content2);
        wXShareBean.setWithTargetUrl(shareUrl);
        wXShareBean.setWithMedia(strM98171b);
        wXShareBean.setAttachmentType(attachment.getAttachmentType());
        return wXShareBean;
    }

    /* renamed from: T */
    public final WXShareBean m51647T(Attachment attachment, boolean friendsCircle) {
        if (C39327a.f143009O) {
            return null;
        }
        WXShareBean wXShareBean = new WXShareBean();
        AttVideo att_video = attachment.getAtt_video();
        if (att_video == null || C26117w.m106867s(att_video.getObjectId2())) {
            return null;
        }
        String str = String.format("https://sharewh.chaoxing.com/share/%s/playVideo?resid=%s&version=1", att_video.getObjectId2(), att_video.getResid());
        String fileTitle = att_video.getFileTitle();
        if (C26117w.m106865q(fileTitle)) {
            fileTitle = "视频";
        }
        String coverUrl = att_video.getCoverUrl();
        wXShareBean.setIsFrients(friendsCircle);
        wXShareBean.setTitleText("视频");
        wXShareBean.setWithText(fileTitle);
        wXShareBean.setWithTargetUrl(str);
        wXShareBean.setWithMedia(coverUrl);
        wXShareBean.setAttachmentType(attachment.getAttachmentType());
        return wXShareBean;
    }

    /* renamed from: X */
    public final ForwardItem m51651X() {
        ForwardItem forwardItem = new ForwardItem(this.f46025a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        forwardItem.setLayoutParams(layoutParams);
        return forwardItem;
    }

    /* renamed from: Y */
    public final void m51652Y(Context context) {
        this.f46025a = context;
        setOrientation(1);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(C8207R.layout.header_forward, (ViewGroup) null);
        this.f46026b = linearLayout;
        this.f46027c = (LinearLayout) linearLayout.findViewById(C8207R.id.ll_items);
        TextView textView = (TextView) this.f46026b.findViewById(C8207R.id.tv_history_tag);
        this.f46028d = textView;
        textView.setVisibility(8);
        addView(this.f46026b);
    }

    /* renamed from: Z */
    public void m51653Z(ForwardOption option) {
        if (option == null || C26117w.m106865q(option.getOption()) || !option.isAvailable()) {
            return;
        }
        this.f46029e.mo51359k2(option.getOption());
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45702C0)) {
            this.f46029e.mo51371s0();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45713T)) {
            this.f46029e.mo51325U0();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45715V)) {
            this.f46029e.mo51374t2();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45717W)) {
            this.f46029e.mo51306O0();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45721Y)) {
            this.f46029e.mo51377u0();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45729c0)) {
            this.f46029e.mo51369r0();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45727b0)) {
            this.f46029e.mo51333W1();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45723Z)) {
            this.f46029e.mo51271C2();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45725a0)) {
            this.f46029e.mo51372s4();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45719X)) {
            this.f46029e.mo51365p1();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45711P0)) {
            this.f46029e.mo51278E0();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45716V0)) {
            this.f46029e.mo51279E2();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45718W0)) {
            this.f46029e.mo51348f4();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45714U)) {
            this.f46029e.mo51350g1();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45720X0)) {
            this.f46029e.mo51274D3();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45722Y0)) {
            this.f46029e.mo51297L1();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45724Z0)) {
            this.f46029e.mo51314R0();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45726a1)) {
            this.f46029e.mo51344d4();
            return;
        }
        if (C26117w.m106852d(option.getOption(), ForwardActivity.f45730c1)) {
            this.f46029e.mo51315R3("pdf");
        } else if (C26117w.m106852d(option.getOption(), ForwardActivity.f45728b1)) {
            this.f46029e.mo51315R3("word");
        } else if (C26117w.m106852d(option.getOption(), ForwardActivity.f45731d1)) {
            this.f46029e.mo51387y3();
        }
    }

    /* renamed from: d0 */
    public void m51658d0(List<ForwardOption> forwardOptions, final ForwardParams params) {
        ArrayList<ForwardOption> arrayList = new ArrayList();
        arrayList.addAll(forwardOptions);
        m51628c0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (ForwardOption forwardOption : arrayList) {
            ForwardItem forwardItemM51651X = m51651X();
            forwardItemM51651X.setData(forwardOption);
            if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45702C0)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13398k(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45713T)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13402o(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45715V)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13403p(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45717W)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13404q(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45721Y)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13405r(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45729c0)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13406s(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45727b0)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13407t(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45723Z)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13408u(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45725a0)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13409v(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45719X)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13388a(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45711P0)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13389b(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45716V0)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13390c(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45718W0)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13391d(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45714U)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13392e(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45720X0)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13393f(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45722Y0)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13394g(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45724Z0)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13395h(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45726a1)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13396i(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45730c1)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13397j(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45728b1)) {
                if (forwardOption.isAvailable()) {
                    forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13399l(forwardOption));
                }
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45731d1) && forwardOption.isAvailable()) {
                forwardItemM51651X.setOnClickListener(new ViewOnClickListenerC13400m(forwardOption));
            }
            arrayList2.add(forwardItemM51651X);
        }
        if (forwardOptions.size() > 8) {
            arrayList2.add(getForwardMoreItem());
        }
        this.f46027c.removeAllViews();
        LinearLayout[] linearLayoutArr = new LinearLayout[(arrayList2.size() + 3) / 4];
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            if (i11 % 4 == 0) {
                LinearLayout linearLayout = new LinearLayout(this.f46025a);
                linearLayout.setOrientation(0);
                linearLayout.setPadding((int) C6514d.m23592a(this.f46025a, 12.0f), (int) C6514d.m23592a(this.f46025a, 15.0f), (int) C6514d.m23592a(this.f46025a, 12.0f), 0);
                linearLayout.setWeightSum(4.0f);
                this.f46027c.addView(linearLayout);
                linearLayoutArr[i11 / 4] = linearLayout;
            }
            linearLayoutArr[i11 / 4].addView((View) arrayList2.get(i11));
        }
    }

    /* renamed from: p */
    public final boolean m51670p(ForwardParams params) {
        if (!C39327a.f143003I) {
            return false;
        }
        int sourceType = params.getSourceType();
        return sourceType == 1 || sourceType == 2 || sourceType == 3 || sourceType == 4 || sourceType == 5 || sourceType == 6 || sourceType == 8 || sourceType == 9 || sourceType == 11 || sourceType == 17 || sourceType == 18 || sourceType == 7 || sourceType == 16 || sourceType == 20 || sourceType == 21 || sourceType == 23 || sourceType == 22 || sourceType == 10 || sourceType == 24 || sourceType == 25 || sourceType == 27 || sourceType == 37 || sourceType == 38 || sourceType == 39 || sourceType == 40 || sourceType == 41 || sourceType == 43 || sourceType == 44 || sourceType == 47 || sourceType == 52 || sourceType == 48 || sourceType == 50 || params.getForwardMode() == 2 || params.getForwardMode() == 4 || params.getForwardMode() == 5 || params.getForwardMode() == 3;
    }

    public void setHistoryTagVisibility(int visibility) {
        this.f46028d.setVisibility(visibility);
    }

    public void setOnForwardListener(InterfaceC13410w onForwardListener) {
        this.f46029e = onForwardListener;
    }

    public ForwardHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        m51652Y(context);
    }

    /* renamed from: O */
    public static Resource m51623O(SourceData sourceData, ForwardParams params) {
        Attachment attachment;
        List<Attachment> attachmentList = params.getAttachmentList();
        if (attachmentList == null || attachmentList.size() != 1 || (attachment = attachmentList.get(0)) == null) {
            return null;
        }
        return m51629y(attachment, sourceData);
    }

    /* renamed from: Q */
    public static String m51625Q(String title) {
        if (!C26117w.m106865q(title)) {
            if (title.length() > 80) {
                return title.substring(0, 80);
            }
            return title;
        }
        return null;
    }

    /* renamed from: a0 */
    public static Resource m51627a0(Attachment attachment) {
        String[] strArrSplit;
        AttSubject att_subject = attachment.getAtt_subject();
        if (att_subject == null) {
            return null;
        }
        if (att_subject.getCategory() == 0) {
            Resource resource = new Resource();
            resource.setCataid(att_subject.getUnifiedCateID());
            resource.setKey(att_subject.getAid());
            resource.setContent(C41243d.m166798a().m107913D(att_subject.getSettings()));
            return resource;
        }
        if (att_subject.getCategory() == 1) {
            if (C26117w.m106867s(att_subject.getTransferKey())) {
                Resource resource2 = new Resource();
                resource2.setCataid(att_subject.getUnifiedCateID());
                resource2.setKey(att_subject.getAid());
                resource2.setContent(C41243d.m166798a().m107913D(att_subject.getSettings()));
                return resource2;
            }
            if (!C26117w.m106865q(att_subject.getTransferKey())) {
                strArrSplit = att_subject.getTransferKey().split("_");
            } else {
                strArrSplit = null;
            }
            if (strArrSplit != null && strArrSplit.length > 1) {
                ResWeb resWeb = new ResWeb();
                resWeb.set_source_(strArrSplit[0]);
                resWeb.setResUid(att_subject.getTransferKey());
                resWeb.setToolbarType(2);
                resWeb.setResLogo(att_subject.getChapterLogo());
                resWeb.setResTitle(att_subject.getChapterTitle());
                resWeb.setResUrl(att_subject.getChapterLink());
                SubjectSettings settings = att_subject.getSettings();
                if (settings != null) {
                    resWeb.setSourceConfig(settings.getSourceConfig());
                }
                Resource resource3 = new Resource();
                resource3.setKey(att_subject.getTransferKey());
                resource3.setCataid("100000015");
                resource3.setContent(C41243d.m166798a().m107913D(resWeb));
                return resource3;
            }
        }
        return null;
    }

    /* renamed from: z */
    public static Resource m51630z(Attachment attachment, SourceData sourceData, int i11) throws NoSuchAlgorithmException {
        LiveParams liveParams;
        String strM134641f;
        String strM134641f2;
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType != 3 && attachmentType != 4 && attachmentType != 5 && attachmentType != 6) {
            String str = null;
            resource = null;
            Resource resource = null;
            str = null;
            if (attachmentType == 1) {
                AttTopic att_topic = attachment.getAtt_topic();
                if (att_topic != null && !C26117w.m106865q(att_topic.getShareUrl())) {
                    ResTopic resTopic = new ResTopic();
                    resTopic.setCircleId(att_topic.getAtt_group().getId());
                    resTopic.setBbsid(att_topic.getAtt_group().getBbsId());
                    resTopic.setCircleName(att_topic.getAtt_group().getName());
                    resTopic.setId(att_topic.getId() + "");
                    resTopic.setUuid(att_topic.getUuid());
                    List<String> images = att_topic.getImages();
                    if (images == null) {
                        images = new ArrayList<>();
                    }
                    if (!images.isEmpty() && images.size() > 5) {
                        resTopic.setImgs(images.subList(0, 5));
                    } else {
                        resTopic.setImgs(images);
                    }
                    String title = att_topic.getTitle();
                    if (C26117w.m106865q(title)) {
                        title = m51625Q(att_topic.getContent());
                    }
                    if (C26117w.m106865q(title)) {
                        title = "未命名话题";
                    }
                    resTopic.setTitle(title);
                    resTopic.setShareUrl(att_topic.getShareUrl());
                    resTopic.setCreaterId(att_topic.getCreatorId());
                    resTopic.setCreaterName(att_topic.getCreatorName());
                    Resource resource2 = new Resource();
                    resource2.setKey(att_topic.getId() + "");
                    resource2.setCataid("100000020");
                    resource2.setContent(C41243d.m166798a().m107913D(resTopic));
                    return resource2;
                }
            } else if (attachmentType == 2) {
                AttNote att_note = attachment.getAtt_note();
                if (att_note != null && !C26117w.m106865q(att_note.getShareUrl())) {
                    ResNote resNote = new ResNote();
                    resNote.setCreaterId(att_note.getCreatorId());
                    resNote.setCreaterName(att_note.getCreatorName());
                    resNote.setCid(att_note.getCid());
                    resNote.setIsRtf(att_note.getIsRtf());
                    List<String> images2 = att_note.getImages();
                    if (images2 == null) {
                        images2 = new ArrayList<>();
                    }
                    if (!images2.isEmpty() && images2.size() > 5) {
                        resNote.setImgs(images2.subList(0, 5));
                    } else {
                        resNote.setImgs(images2);
                    }
                    String title2 = att_note.getTitle();
                    if (C26117w.m106865q(title2)) {
                        title2 = m51625Q(att_note.getContentTxt());
                    }
                    if (C26117w.m106865q(title2)) {
                        title2 = "未命名笔记";
                    }
                    resNote.setTitle(title2);
                    resNote.setShareUrl(att_note.getShareUrl());
                    resNote.setExtension(att_note.getExtension());
                    Resource resource3 = new Resource();
                    resource3.setKey(att_note.getCid());
                    resource3.setCataid("100000021");
                    resource3.setContent(C41243d.m166798a().m107913D(resNote));
                    return resource3;
                }
            } else if (attachmentType == 10) {
                if (attachment.getAtt_notebook() != null) {
                    NoteBook noteBook = new NoteBook();
                    noteBook.setCid(attachment.getAtt_notebook().getCid());
                    noteBook.setName(attachment.getAtt_notebook().getName());
                    noteBook.setIntroduce(attachment.getAtt_notebook().getIntroduce());
                    noteBook.setOpenedState(attachment.getAtt_notebook().getOpenedState());
                    noteBook.setCreaterPuid(attachment.getAtt_notebook().getCreaterPuid());
                    noteBook.setCategory(attachment.getAtt_notebook().getCategory());
                    noteBook.setAuthorName(attachment.getAtt_notebook().getAuthorName());
                    noteBook.setLogo(attachment.getAtt_notebook().getLogo());
                    Resource resource4 = new Resource();
                    resource4.setCataid("100000023");
                    resource4.setKey(noteBook.getCid());
                    resource4.setContent(new Gson().m107913D(noteBook));
                    return resource4;
                }
            } else {
                if (attachmentType == 25) {
                    if (sourceData != null && !C26117w.m106865q(sourceData.getResWebJson())) {
                        try {
                            JSONObject jSONObject = new JSONObject(sourceData.getResWebJson());
                            String strOptString = jSONObject.optString("cataid");
                            if (!C26117w.m106852d(strOptString, "100000015")) {
                                return null;
                            }
                            Resource resource5 = new Resource();
                            try {
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
                                if (jSONObjectOptJSONObject != null) {
                                    ResWeb resWeb = ResWeb.parse(jSONObjectOptJSONObject.toString());
                                    resource5.setCataid(strOptString);
                                    resource5.setKey(resWeb.getResUid());
                                    resource5.setContent(jSONObjectOptJSONObject.toString());
                                    if (C33960f.m137127c(resource5.getKey())) {
                                        String resUrl = resWeb.getResUrl();
                                        if (resUrl.lastIndexOf("/") == resUrl.length() - 1) {
                                            strM134641f2 = C33154n.m134641f(resUrl.substring(0, resUrl.length() - 1));
                                        } else {
                                            strM134641f2 = C33154n.m134641f(resUrl);
                                        }
                                        resource5.setKey(strM134641f2);
                                    }
                                }
                                return resource5;
                            } catch (JSONException e11) {
                                e = e11;
                                resource = resource5;
                                e.printStackTrace();
                                return resource;
                            }
                        } catch (JSONException e12) {
                            e = e12;
                        }
                    } else {
                        try {
                            ResWeb resWeb2 = new ResWeb();
                            AttWebPage att_web = attachment.getAtt_web();
                            if (att_web != null && !C26117w.m106865q(att_web.getUrl())) {
                                resWeb2.setResTitle(att_web.getTitle());
                                resWeb2.setResType(att_web.getResType());
                                resWeb2.setResUrl(att_web.getUrl());
                                resWeb2.setResContent(att_web.getContent());
                                resWeb2.setToolbarType(att_web.getToolbarType());
                                resWeb2.setResLogo(att_web.getLogo());
                            }
                            Resource resource6 = new Resource();
                            try {
                                resource6.setCataid("100000015");
                                String resUrl2 = resWeb2.getResUrl();
                                if (resUrl2.lastIndexOf("/") == resUrl2.length() - 1) {
                                    strM134641f = C33154n.m134641f(resUrl2.substring(0, resUrl2.length() - 1));
                                } else {
                                    strM134641f = C33154n.m134641f(resUrl2);
                                }
                                resource6.setKey(strM134641f);
                                resource6.setContent(C41243d.m166798a().m107913D(resWeb2));
                                return resource6;
                            } catch (Exception e13) {
                                resource = resource6;
                                e = e13;
                                e.printStackTrace();
                                return resource;
                            }
                        } catch (Exception e14) {
                            e = e14;
                        }
                    }
                    return resource;
                }
                if (attachmentType == 41) {
                    MicroCourse att_micro_course = attachment.getAtt_micro_course();
                    if (att_micro_course == null) {
                        return null;
                    }
                    ResMicroCourse resMicroCourse = new ResMicroCourse();
                    resMicroCourse.setCover(att_micro_course.getCover());
                    resMicroCourse.setInsertTime(att_micro_course.getInsertTime());
                    resMicroCourse.setPuid(att_micro_course.getPuid());
                    resMicroCourse.setTitle(att_micro_course.getTitle());
                    resMicroCourse.setUrl(att_micro_course.getUrl());
                    resMicroCourse.setUuid(att_micro_course.getUuid());
                    Resource resource7 = new Resource();
                    resource7.setCataid("100000026");
                    resource7.setCataName(C21232n.f78072K.get("100000026"));
                    resource7.setKey(resMicroCourse.getUuid());
                    resource7.setContent(C41243d.m166798a().m107913D(resMicroCourse));
                    return resource7;
                }
                if (attachmentType == 15) {
                    AttChatCourse att_chat_course = attachment.getAtt_chat_course();
                    if (att_chat_course != null && (liveParams = (LiveParams) att_chat_course.getLiveParams(LiveParams.class)) != null) {
                        ResLive resLive = (ResLive) C0133a.m637b(C0133a.m642g(liveParams), ResLive.class);
                        Resource resource8 = new Resource();
                        resource8.setCataid("100000022");
                        resource8.setKey(liveParams.getStreamName());
                        resource8.setContent(C41243d.m166798a().m107913D(resLive));
                        return resource8;
                    }
                } else {
                    if (attachmentType == 8) {
                        AttNotice att_notice = attachment.getAtt_notice();
                        if (att_notice == null) {
                            return null;
                        }
                        ResNotice resNotice = new ResNotice();
                        resNotice.setCreaterId(att_notice.getCreaterId() + "");
                        resNotice.setCreaterName(att_notice.getCreaterName());
                        resNotice.setCreaterPuid(att_notice.getCreaterPuid() + "");
                        resNotice.setId(att_notice.getId());
                        String title3 = att_notice.getTitle();
                        if (C26117w.m106865q(title3)) {
                            title3 = m51625Q(att_notice.getContent());
                        }
                        if (C26117w.m106865q(title3)) {
                            title3 = "站内信函";
                        }
                        resNotice.setTitle(title3);
                        resNotice.setIdCode(att_notice.getIdCode());
                        resNotice.setLogo(att_notice.getLogo());
                        resNotice.setInsertTime(att_notice.getInsertTime());
                        resNotice.setSourceType(att_notice.getSourceType());
                        resNotice.setShareUrl(att_notice.getShareUrl());
                        Resource resource9 = new Resource();
                        resource9.setKey(att_notice.getId() + "");
                        resource9.setCataid("100000028");
                        resource9.setContent(C41243d.m166798a().m107913D(resNotice));
                        return resource9;
                    }
                    if (attachmentType == 7) {
                        AttGroupInfo att_group = attachment.getAtt_group();
                        if (att_group == null) {
                            return null;
                        }
                        Resource resource10 = new Resource();
                        resource10.setCataid("100000013");
                        resource10.setKey(att_group.getBbsId());
                        ResGroup resGroup = new ResGroup();
                        resGroup.setId(att_group.getGroupId());
                        resGroup.setBbsid(att_group.getBbsId());
                        resGroup.setName(att_group.getGroupName());
                        List<String> groupLogo = att_group.getGroupLogo();
                        if (groupLogo != null && !groupLogo.isEmpty()) {
                            str = groupLogo.get(0);
                        }
                        resGroup.setLogo(str);
                        resGroup.setCreaterPuid(resGroup.getCreaterPuid());
                        resGroup.setShareUrl(resGroup.getShareUrl());
                        resGroup.setCreaterId(att_group.getCreatorId());
                        resGroup.setCreateRealName(att_group.getCreatorName());
                        resGroup.setCreateTime(att_group.getCreateTime());
                        resGroup.setCtype(att_group.getCtype());
                        resGroup.setIntroduce(att_group.getIntroduce());
                        resource10.setContent(C40262a.m163454g(resGroup));
                        return resource10;
                    }
                    if (attachmentType == 18) {
                        if (attachment.getAtt_clouddisk() == null) {
                            return null;
                        }
                        return C10355f0.m39500q(C10355f0.m39518z(attachment), AccountManager.m97946E().m97969F());
                    }
                    if (attachmentType != 29 || attachment.getAtt_video() == null) {
                        return null;
                    }
                    return C10355f0.m39500q(C10355f0.m39518z(C10355f0.m39502r(attachment)), AccountManager.m97946E().m97969F());
                }
            }
            return null;
        }
        return m51627a0(attachment);
    }

    /* renamed from: A */
    public final WXShareBean m51631A(Attachment attachment, boolean friendsCircle) {
        AppDownLoadObj att_appdownload = attachment.getAtt_appdownload();
        if (att_appdownload != null) {
            String downloadUrl = att_appdownload.getDownloadUrl();
            String appTitle = att_appdownload.getAppTitle();
            WXShareBean wXShareBean = new WXShareBean();
            wXShareBean.setWithTargetUrl(downloadUrl);
            wXShareBean.setTitleText(appTitle);
            wXShareBean.setWithText(att_appdownload.getDescription());
            wXShareBean.setIsFrients(friendsCircle);
            wXShareBean.setAttachmentType(attachment.getAttachmentType());
            return wXShareBean;
        }
        return null;
    }

    /* renamed from: B */
    public final WXShareBean m51632B(Attachment attachment, boolean friendsCircle) {
        AttBook att_book = attachment.getAtt_book();
        if (att_book != null) {
            String bookUrl = att_book.getBookUrl();
            String bookTitle = att_book.getBookTitle();
            WXShareBean wXShareBean = new WXShareBean();
            wXShareBean.setWithTargetUrl(bookUrl);
            wXShareBean.setTitleText(bookTitle);
            String bookCoverUrl = att_book.getBookCoverUrl();
            if (C26117w.m106865q(bookCoverUrl)) {
                bookCoverUrl = "ic_web_link";
            }
            wXShareBean.setWithMedia(bookCoverUrl);
            wXShareBean.setWithText(att_book.getBookContent());
            wXShareBean.setIsFrients(friendsCircle);
            wXShareBean.setAttachmentType(attachment.getAttachmentType());
            return wXShareBean;
        }
        return null;
    }

    /* renamed from: C */
    public final WXShareBean m51633C(Attachment attachment, boolean friendsCircle) {
        AttClassQRCodeInfo att_class_qrcode_info = attachment.getAtt_class_qrcode_info();
        if (att_class_qrcode_info != null) {
            String url = att_class_qrcode_info.getUrl();
            String courseName = att_class_qrcode_info.getCourseName();
            WXShareBean wXShareBean = new WXShareBean();
            wXShareBean.setWithTargetUrl(url);
            wXShareBean.setTitleText(courseName);
            String courseLogo = att_class_qrcode_info.getCourseLogo();
            if (C26117w.m106865q(courseLogo)) {
                courseLogo = "ic_web_link";
            }
            wXShareBean.setWithMedia(courseLogo);
            wXShareBean.setWithText(att_class_qrcode_info.getCourseDescription());
            wXShareBean.setIsFrients(friendsCircle);
            wXShareBean.setAttachmentType(attachment.getAttachmentType());
            return wXShareBean;
        }
        return null;
    }

    /* renamed from: D */
    public final WXShareBean m51634D(Attachment attachment, boolean friendsCircle) throws NumberFormatException, UnsupportedEncodingException {
        String str;
        AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
        if (att_clouddisk == null) {
            return null;
        }
        if (C10355f0.m39511v0(att_clouddisk) && C39327a.f143009O) {
            return null;
        }
        String name = att_clouddisk.getName();
        String strM51835Y = C13449m.m51835Y(att_clouddisk);
        if (C26117w.m106865q(att_clouddisk.getSize())) {
            str = "";
        } else {
            try {
                str = getResources().getString(C8207R.string.comment_size) + "：" + C10849w.m41364a(Double.parseDouble(att_clouddisk.getSize()));
            } catch (Exception e11) {
                e11.printStackTrace();
                str = "云盘文件";
            }
        }
        String strM39450I = C10355f0.m39450I(att_clouddisk);
        WXShareBean wXShareBean = new WXShareBean();
        wXShareBean.setWithTargetUrl(strM51835Y);
        wXShareBean.setTitleText(name);
        wXShareBean.setWithMedia(strM39450I);
        wXShareBean.setWithText(str);
        wXShareBean.setIsFrients(friendsCircle);
        wXShareBean.setAttachmentType(attachment.getAttachmentType());
        return wXShareBean;
    }

    /* renamed from: E */
    public final WXShareBean m51635E(Attachment attachment, boolean friendsCircle) {
        AttCourse att_course = attachment.getAtt_course();
        if (att_course == null) {
            return null;
        }
        String knowledgeUrl = att_course.getKnowledgeUrl();
        String knowledgeLogo = att_course.getKnowledgeLogo();
        String knowledgeLabel = att_course.getKnowledgeLabel();
        String knowledgeContent = att_course.getKnowledgeContent();
        if (att_course.getforwardCourse() != null && att_course.getforwardCourse().getCourse() != null) {
            CourseList course = att_course.getforwardCourse().getCourse();
            if (course.getData() != null && !course.getData().isEmpty()) {
                knowledgeContent = course.getData().get(0).getTeacherfactor();
            }
        }
        WXShareBean wXShareBean = new WXShareBean();
        wXShareBean.setWithTargetUrl(knowledgeUrl);
        wXShareBean.setWithMedia(knowledgeLogo);
        wXShareBean.setTitleText(knowledgeLabel);
        wXShareBean.setWithText(knowledgeContent);
        wXShareBean.setIsFrients(friendsCircle);
        wXShareBean.setAttachmentType(attachment.getAttachmentType());
        return wXShareBean;
    }

    /* renamed from: F */
    public final int m51636F(ForwardParams params) {
        List<ForwardPictureInfo> pictureInfoList;
        SourceData sourceData = params.getSourceData();
        if (sourceData == null || (pictureInfoList = sourceData.getPictureInfoList()) == null || pictureInfoList.isEmpty()) {
            return 0;
        }
        return pictureInfoList.size();
    }

    /* renamed from: H */
    public WXShareBean m51638H(Attachment attachment, boolean friendsCircle) {
        String logo;
        AttChatCourse att_chat_course = attachment.getAtt_chat_course();
        if (((LiveParams) att_chat_course.getLiveParams(LiveParams.class)) != null) {
            String strM51840b0 = C13449m.m51840b0(attachment);
            WXShareBean wXShareBean = new WXShareBean();
            wXShareBean.setWithTargetUrl(strM51840b0);
            if (C26117w.m106865q(att_chat_course.getLogo())) {
                logo = C21883s.m86981aa();
            } else {
                logo = att_chat_course.getLogo();
            }
            wXShareBean.setWithMedia(logo);
            wXShareBean.setTitleText(att_chat_course.getTitle());
            if (C26117w.m106865q(wXShareBean.getTitleText())) {
                wXShareBean.setTitleText("直播");
            }
            wXShareBean.setWithText(att_chat_course.getSubTitle());
            if (C26117w.m106865q(wXShareBean.getWithText())) {
                wXShareBean.setWithText(" ");
            }
            wXShareBean.setIsFrients(friendsCircle);
            wXShareBean.setAttachmentType(attachment.getAttachmentType());
            return wXShareBean;
        }
        return null;
    }

    /* renamed from: J */
    public final WXShareBean m51640J(Attachment attachment, boolean friendsCircle) {
        String createrName;
        MicroCourse att_micro_course = attachment.getAtt_micro_course();
        if (att_micro_course != null && !C26117w.m106867s(att_micro_course.getUrl())) {
            if (att_micro_course.getCreaterName() == null) {
                createrName = "";
            } else {
                createrName = att_micro_course.getCreaterName();
            }
            WXShareBean wXShareBean = new WXShareBean();
            wXShareBean.setWithTargetUrl(att_micro_course.getUrl());
            wXShareBean.setIsFrients(friendsCircle);
            wXShareBean.setTitleText(att_micro_course.getTitle());
            String cover = att_micro_course.getCover();
            if (C26117w.m106865q(cover)) {
                cover = "ic_web_link";
            }
            wXShareBean.setWithMedia(cover);
            wXShareBean.setWithText(createrName);
            wXShareBean.setAttachmentType(attachment.getAttachmentType());
            return wXShareBean;
        }
        return null;
    }

    /* renamed from: L */
    public final WXShareBean m51642L(Attachment attachment, boolean friendsCircle, boolean isQQ) {
        String createrName;
        AttNotice att_notice = attachment.getAtt_notice();
        if (att_notice != null) {
            String shareUrl = att_notice.getShareUrl();
            String logo = att_notice.getLogo();
            if (C33960f.m137127c(logo)) {
                if (att_notice.getSourceType() == 1000) {
                    logo = "icon_att_letter";
                } else if (att_notice.getSourceType() != 4000 && att_notice.getSourceType() != 4001 && att_notice.getSourceType() != 4002) {
                    att_notice.getSend_sign();
                    logo = "icon_att_notice";
                } else {
                    logo = "icon_att_approval";
                }
            }
            String title = att_notice.getTitle();
            String content = att_notice.getContent();
            if (isQQ) {
                createrName = "";
            } else {
                createrName = att_notice.getCreaterName();
            }
            String str = "通知";
            if (C26117w.m106865q(title)) {
                title = "通知";
            }
            if (!C26117w.m106865q(title) || !C26117w.m106865q(content)) {
                str = title;
            }
            if (C26117w.m106865q(createrName) && C26117w.m106865q(content)) {
                content = "";
            } else if (!C26117w.m106865q(createrName) || C26117w.m106865q(content)) {
                if (!C26117w.m106865q(createrName) && C26117w.m106865q(content)) {
                    content = createrName;
                } else {
                    content = createrName + "\r\n" + content;
                }
            }
            WXShareBean wXShareBean = new WXShareBean();
            wXShareBean.setWithTargetUrl(shareUrl);
            wXShareBean.setWithMedia(logo);
            wXShareBean.setTitleText(str);
            wXShareBean.setWithText(content);
            wXShareBean.setIsFrients(friendsCircle);
            wXShareBean.setAttachmentType(attachment.getAttachmentType());
            return wXShareBean;
        }
        return null;
    }

    /* renamed from: M */
    public final WXShareBean m51643M(Attachment attachment, boolean friendsCircle) {
        Region att_region = attachment.getAtt_region();
        if (att_region == null) {
            return null;
        }
        String appUrl = att_region.getAppUrl();
        String appLogo = att_region.getAppLogo();
        String name = att_region.getName();
        String creatorName = att_region.getCreatorName();
        WXShareBean wXShareBean = new WXShareBean();
        wXShareBean.setWithTargetUrl(appUrl);
        wXShareBean.setWithMedia(appLogo);
        wXShareBean.setTitleText(name);
        wXShareBean.setWithText(creatorName);
        wXShareBean.setIsFrients(friendsCircle);
        wXShareBean.setAttachmentType(attachment.getAttachmentType());
        return wXShareBean;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[PHI: r0 r1 r2 r4
  0x0050: PHI (r0v9 java.lang.String) = (r0v7 java.lang.String), (r0v11 java.lang.String) binds: [B:26:0x0077, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v7 java.lang.String) binds: [B:26:0x0077, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r2v11 java.lang.String) = (r2v10 java.lang.String), (r2v12 java.lang.String) binds: [B:26:0x0077, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r4v9 java.lang.String) = (r4v7 java.lang.String), (r4v11 java.lang.String) binds: [B:26:0x0077, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af A[PHI: r1 r2 r3
  0x00af: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v3 java.lang.String) binds: [B:42:0x00d2, B:34:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r2v4 java.lang.String) = (r2v3 java.lang.String), (r2v5 java.lang.String) binds: [B:42:0x00d2, B:34:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r3v4 java.lang.String) = (r3v2 java.lang.String), (r3v6 java.lang.String) binds: [B:42:0x00d2, B:34:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d5  */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WXShareBean m51645R(Attachment attachment, boolean friendsCircle) {
        String chapterLogo;
        String chapterTitle;
        String chapterDescription;
        String categoryName;
        AttSubject att_subject = attachment.getAtt_subject();
        String chapterLink = null;
        if (att_subject == null) {
            return null;
        }
        if (attachment.getAttachmentType() == 6) {
            if (att_subject.getCategory() == 0) {
                chapterLink = att_subject.getSubjectLink();
                chapterLogo = att_subject.getSubjectLogo();
                categoryName = att_subject.getSubjectTitle();
                chapterDescription = att_subject.getSubjectDescription();
                if (C26117w.m106865q(categoryName)) {
                    categoryName = "";
                }
                if (C26117w.m106865q(chapterDescription)) {
                    chapterDescription = "";
                }
                if (friendsCircle) {
                    chapterTitle = categoryName + "\n - " + chapterDescription;
                } else {
                    chapterTitle = categoryName;
                }
            } else if (att_subject.getCategory() == 1) {
                chapterLink = att_subject.getChapterLink();
                chapterLogo = att_subject.getChapterLogo();
                categoryName = att_subject.getCategoryName();
                chapterDescription = att_subject.getChapterDescription();
                if (C26117w.m106865q(categoryName)) {
                    categoryName = "";
                }
                if (C26117w.m106865q(chapterDescription)) {
                    chapterDescription = "";
                }
                if (friendsCircle) {
                    chapterTitle = categoryName + "\n - " + chapterDescription;
                }
            } else {
                chapterDescription = null;
                chapterLogo = null;
                chapterTitle = null;
            }
        } else if (att_subject.getCategory() == 0) {
            chapterLink = att_subject.getSubjectLink();
            chapterLogo = att_subject.getSubjectLogo();
            chapterTitle = att_subject.getSubjectTitle();
            chapterDescription = att_subject.getSubjectDescription();
            if (C26117w.m106865q(chapterTitle)) {
                chapterTitle = "";
            }
            if (C26117w.m106865q(chapterDescription)) {
                chapterDescription = "";
            }
        } else if (att_subject.getCategory() == 1) {
            chapterLink = att_subject.getChapterLink();
            chapterLogo = att_subject.getChapterLogo();
            chapterTitle = att_subject.getChapterTitle();
            chapterDescription = att_subject.getChapterDescription();
            if (C26117w.m106865q(chapterTitle)) {
                chapterTitle = "";
            }
            if (C26117w.m106865q(chapterDescription)) {
            }
        }
        WXShareBean wXShareBean = new WXShareBean();
        wXShareBean.setWithTargetUrl(chapterLink);
        wXShareBean.setWithMedia(chapterLogo);
        wXShareBean.setTitleText(chapterTitle);
        wXShareBean.setWithText(chapterDescription);
        wXShareBean.setIsFrients(friendsCircle);
        wXShareBean.setAttachmentType(attachment.getAttachmentType());
        return wXShareBean;
    }

    /* renamed from: U */
    public WXShareBean m51648U(ForwardParams params, boolean friendsCircle, boolean isQQ) {
        Attachment attachment;
        WXShareBean wXShareBeanM51649V;
        List<Attachment> attachmentList = params.getAttachmentList();
        if (attachmentList == null || attachmentList.size() != 1 || (attachment = attachmentList.get(0)) == null || (wXShareBeanM51649V = m51649V(attachment, friendsCircle, isQQ)) == null || C26117w.m106865q(wXShareBeanM51649V.getWithTargetUrl())) {
            return null;
        }
        return wXShareBeanM51649V;
    }

    /* renamed from: W */
    public final WXShareBean m51650W(Attachment attachment, boolean friendsCircle) {
        AttWebPage att_web = attachment.getAtt_web();
        if (att_web != null) {
            String url = att_web.getUrl();
            String title = att_web.getTitle();
            WXShareBean wXShareBean = new WXShareBean();
            wXShareBean.setWithTargetUrl(url);
            wXShareBean.setTitleText(title);
            String logo = att_web.getLogo();
            if (C26117w.m106865q(logo)) {
                logo = "ic_web_link";
            }
            wXShareBean.setWithMedia(logo);
            wXShareBean.setWithText(att_web.getContent());
            wXShareBean.setIsFrients(friendsCircle);
            wXShareBean.setAttachmentType(attachment.getAttachmentType());
            return wXShareBean;
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m51654b(List<Attachment> attachmentList, ForwardParams params) {
        if (!attachmentList.isEmpty()) {
            Iterator<Attachment> it = attachmentList.iterator();
            if (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() != 38 && next.getAttachmentType() != 29 && next.getAttachmentType() != 26 && m51629y(next, params.getSourceData()) == null) {
                    if (next.getAttachmentType() == 18 && next.getAtt_clouddisk().getIsMirror() != 1) {
                        return true;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: b0 */
    public void m51655b0(List<ForwardOption> options, ForwardParams params) {
        for (ForwardOption forwardOption : options) {
            if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45702C0)) {
                forwardOption.setAvailable(m51663i(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45713T)) {
                forwardOption.setAvailable(m51670p(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45715V)) {
                forwardOption.setAvailable(m51667m(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45717W)) {
                forwardOption.setAvailable(m51669o(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45721Y)) {
                forwardOption.setAvailable(m51671q(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45729c0)) {
                forwardOption.setAvailable(m51664j(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45727b0)) {
                forwardOption.setAvailable(m51661g(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45723Z)) {
                forwardOption.setAvailable(m51675u(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45725a0)) {
                forwardOption.setAvailable(m51676v(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45719X)) {
                forwardOption.setAvailable(false);
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45711P0)) {
                forwardOption.setAvailable(m51666l(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45716V0)) {
                forwardOption.setAvailable(m51675u(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45718W0)) {
                forwardOption.setAvailable(m51662h(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45714U)) {
                forwardOption.setAvailable(m51665k(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45720X0)) {
                forwardOption.setAvailable(m51672r(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45722Y0)) {
                forwardOption.setAvailable(m51668n(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45724Z0)) {
                forwardOption.setAvailable(m51677w(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45726a1)) {
                forwardOption.setAvailable(m51656c(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45730c1)) {
                forwardOption.setAvailable(m51657d(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45728b1)) {
                forwardOption.setAvailable(m51657d(params));
            } else if (C26117w.m106852d(forwardOption.getOption(), ForwardActivity.f45731d1)) {
                forwardOption.setAvailable(m51678x(params));
            }
        }
    }

    /* renamed from: c */
    public boolean m51656c(ForwardParams params) {
        int size;
        List<Attachment> attachmentList = params.getAttachmentList();
        if (attachmentList == null) {
            size = 0;
        } else {
            size = attachmentList.size();
        }
        if (size > 1 && (!C33960f.m137131g(params.getSourceData().getTextContent()) || m51659e(params))) {
            return false;
        }
        if (size > 1) {
            if (attachmentList.size() > 10) {
                return false;
            }
            return m51654b(attachmentList, params);
        }
        if (params.getSourceType() == 9 && params.getSourceData() != null && params.getSourceData().getPictureInfoList() != null && params.getSourceData().getPictureInfoList().size() > 0) {
            return true;
        }
        if (params.getForwardMode() == 2) {
            return m51659e(params);
        }
        if (params.getAttachmentList() == null || params.getAttachmentList().isEmpty()) {
            return false;
        }
        Attachment attachment = params.getAttachmentList().get(0);
        if (C39327a.f143039q) {
            if (m51674t(params)) {
                return true;
            }
        } else {
            if (attachment.getAtt_cloudFolder() == null && !m51674t(params)) {
            }
            return true;
        }
        if (attachment.getAtt_clouddisk() != null) {
            if (attachment.getAtt_clouddisk().getIsMirror() == 1) {
                return false;
            }
            return true;
        }
        if (C39327a.f143039q) {
            if (attachment.getAtt_micro_course() == null) {
                return false;
            }
            return true;
        }
        if (attachment.getAtt_micro_course() == null && attachment.getAtt_cloudFolder() == null && attachment.getAtt_video() == null && attachment.getAtt_voice() == null) {
            return false;
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m51657d(ForwardParams params) {
        if ((params.getSourceType() == 9 || params.getSourceType() == 2) && params.getSourceData() != null && params.getSourceData().getChatAttachment() != null && params.getSourceData().getChatAttachment().getAtt_note() != null) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public final boolean m51659e(ForwardParams params) {
        List<ForwardPictureInfo> pictureInfoList;
        SourceData sourceData = params.getSourceData();
        if (sourceData != null && (pictureInfoList = sourceData.getPictureInfoList()) != null && !pictureInfoList.isEmpty()) {
            String localPath = pictureInfoList.get(0).getLocalPath();
            if (!C26117w.m106865q(localPath) && new File(localPath).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m51660f(ForwardParams params) {
        List<ForwardVideoInfo> videoInfoList;
        SourceData sourceData = params.getSourceData();
        if (sourceData != null && (videoInfoList = sourceData.getVideoInfoList()) != null && !videoInfoList.isEmpty()) {
            String localPath = videoInfoList.get(0).getLocalPath();
            if (!C26117w.m106865q(localPath) && new File(localPath).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final boolean m51663i(ForwardParams params) {
        if (params.getAttachmentList().size() != 1) {
            return false;
        }
        return !C26117w.m106865q(C13449m.m51836Z(r4.get(0)));
    }

    /* renamed from: j */
    public final boolean m51664j(ForwardParams params) {
        if (params.getSourceType() == 40 || params.getSourceType() == 50 || AccountManager.m97946E().m98019j0(AccountManager.m97946E().m97969F().getUnitConfigInfo()) || params.getSourceType() == 38) {
            return false;
        }
        return true;
    }

    /* renamed from: l */
    public final boolean m51666l(ForwardParams params) {
        if (params.getSourceType() == 50) {
            return false;
        }
        return m51663i(params);
    }

    /* renamed from: m */
    public final boolean m51667m(ForwardParams params) {
        int sourceType = params.getSourceType();
        if (sourceType == 1 || sourceType == 2 || sourceType == 3 || sourceType == 4 || sourceType == 5 || sourceType == 6 || sourceType == 8 || sourceType == 9 || sourceType == 11 || sourceType == 17 || sourceType == 18 || sourceType == 7 || sourceType == 16 || sourceType == 20 || sourceType == 21 || sourceType == 23 || sourceType == 22 || sourceType == 10 || sourceType == 24 || sourceType == 25 || sourceType == 27 || sourceType == 37 || sourceType == 38 || sourceType == 39 || sourceType == 40 || sourceType == 41 || sourceType == 43 || sourceType == 45 || sourceType == 44 || sourceType == 47 || sourceType == 52 || sourceType == 48 || sourceType == 50 || params.getForwardMode() == 2 || params.getForwardMode() == 4 || params.getForwardMode() == 3) {
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public final boolean m51671q(ForwardParams params) {
        if (params.getSourceType() == 50) {
            return false;
        }
        return true;
    }

    /* renamed from: r */
    public final boolean m51672r(ForwardParams params) {
        if (params.getAttachmentList().size() > 1) {
            return false;
        }
        return C13446j.m51788p().m51789a(params);
    }

    /* renamed from: s */
    public final boolean m51673s(ForwardParams params) {
        int sourceType = params.getSourceType();
        if ((sourceType == 1 || sourceType == 2 || sourceType == 8) && params.getAttachmentList() != null && !params.getAttachmentList().isEmpty()) {
            return true;
        }
        return false;
    }

    /* renamed from: t */
    public final boolean m51674t(ForwardParams params) {
        if (params.getAttachmentList().size() != 1 || m51644N(params) == null) {
            return false;
        }
        return true;
    }

    /* renamed from: u */
    public final boolean m51675u(ForwardParams params) {
        if (params.getForwardMode() == 2) {
            return m51659e(params);
        }
        if (params.getAttachmentList().size() == 1 && m51648U(params, false, false) != null) {
            return true;
        }
        return false;
    }

    /* renamed from: v */
    public final boolean m51676v(ForwardParams params) {
        if (params.getForwardMode() == 2) {
            return m51659e(params);
        }
        if (params.getAttachmentList().size() != 1 || m51648U(params, true, false) == null) {
            return false;
        }
        return true;
    }

    /* renamed from: x */
    public final boolean m51678x(ForwardParams params) {
        if (params.getSourceType() == 9 && params.getSourceData() != null && params.getSourceData().getChatAttachment() != null) {
            int attachmentType = params.getSourceData().getChatAttachment().getAttachmentType();
            if (attachmentType == 42 || attachmentType == 2 || attachmentType == 8) {
                return true;
            }
            return false;
        }
        return false;
    }
}
