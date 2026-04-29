package com.chaoxing.mobile.group.p230ui;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import bi.C2979d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.TopicKeyWordView;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttResource;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.common.C10889k;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.C14173g;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.bean.RewardListUserBean;
import com.chaoxing.mobile.group.bean.RewardUserInfo;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.util.C22806z;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26101g;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import ml.C37777n;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1135yv.C41774a;
import p1135yv.C41778e;
import p540e9.C32778a;
import p624he.C33627c;
import p740le.C37442g;
import p770mj.C37762k;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewTopicBody extends RelativeLayout implements View.OnClickListener {

    /* renamed from: A */
    public TextView f55532A;

    /* renamed from: B */
    public Button f55533B;

    /* renamed from: C */
    public TextView f55534C;

    /* renamed from: C0 */
    public RelativeLayout f55535C0;

    /* renamed from: D */
    public RelativeLayout f55536D;

    /* renamed from: E */
    public boolean f55537E;

    /* renamed from: F */
    public Button f55538F;

    /* renamed from: G */
    public View f55539G;

    /* renamed from: H */
    public int f55540H;

    /* renamed from: I */
    public View f55541I;

    /* renamed from: J */
    public TextView f55542J;

    /* renamed from: K */
    public TextView f55543K;

    /* renamed from: L */
    public int f55544L;

    /* renamed from: M */
    public TextView f55545M;

    /* renamed from: N */
    public TopicFolder f55546N;

    /* renamed from: O */
    public RelativeLayout f55547O;

    /* renamed from: P */
    public boolean f55548P;

    /* renamed from: P0 */
    public TextView f55549P0;

    /* renamed from: Q */
    public int f55550Q;

    /* renamed from: R */
    public TextView f55551R;

    /* renamed from: S */
    public int f55552S;

    /* renamed from: T */
    public TextView f55553T;

    /* renamed from: U */
    public View f55554U;

    /* renamed from: V */
    public TextView f55555V;

    /* renamed from: V0 */
    public TopicKeyWordView f55556V0;

    /* renamed from: W */
    public TextView f55557W;

    /* renamed from: W0 */
    public AttachmentViewLayout f55558W0;

    /* renamed from: X0 */
    public View f55559X0;

    /* renamed from: Y0 */
    public View f55560Y0;

    /* renamed from: Z0 */
    public TextView f55561Z0;

    /* renamed from: a */
    public Context f55562a;

    /* renamed from: a0 */
    public View f55563a0;

    /* renamed from: a1 */
    public String f55564a1;

    /* renamed from: b */
    public HandlerC15814k0 f55565b;

    /* renamed from: b0 */
    public TextView f55566b0;

    /* renamed from: b1 */
    public boolean f55567b1;

    /* renamed from: c */
    public C16694s1 f55568c;

    /* renamed from: c0 */
    public C24207u f55569c0;

    /* renamed from: d */
    public View f55570d;

    /* renamed from: e */
    public int f55571e;

    /* renamed from: f */
    public CircleImageView f55572f;

    /* renamed from: g */
    public TextView f55573g;

    /* renamed from: h */
    public TextView f55574h;

    /* renamed from: i */
    public TextView f55575i;

    /* renamed from: j */
    public TextView f55576j;

    /* renamed from: k */
    public TextView f55577k;

    /* renamed from: l */
    public TextView f55578l;

    /* renamed from: m */
    public LinearLayout f55579m;

    /* renamed from: n */
    public RelativeLayout f55580n;

    /* renamed from: o */
    public TextView f55581o;

    /* renamed from: p */
    public TextView f55582p;

    /* renamed from: q */
    public LayoutInflater f55583q;

    /* renamed from: r */
    public ArrayList<TopicImage> f55584r;

    /* renamed from: s */
    public InterfaceC15816l0 f55585s;

    /* renamed from: t */
    public C41778e f55586t;

    /* renamed from: u */
    public C41774a f55587u;

    /* renamed from: v */
    public Topic f55588v;

    /* renamed from: w */
    public OperationAuth f55589w;

    /* renamed from: x */
    public TextView f55590x;

    /* renamed from: y */
    public TextView f55591y;

    /* renamed from: z */
    public Button f55592z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$a */
    public class ViewOnLongClickListenerC15793a implements View.OnLongClickListener {
        public ViewOnLongClickListenerC15793a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            ViewTopicBody.this.m60996N();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$a0 */
    public class C15794a0 implements AttachmentViewLayout.InterfaceC8393h {
        public C15794a0() {
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            ViewTopicBody.this.m61039a0(attachmentView, attachmentView.getAttachment());
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$b */
    public class ViewOnClickListenerC15795b implements View.OnClickListener {
        public ViewOnClickListenerC15795b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC15816l0 interfaceC15816l0 = ViewTopicBody.this.f55585s;
            if (interfaceC15816l0 != null) {
                interfaceC15816l0.mo59583d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$b0 */
    public class C15796b0 implements C14173g.c {

        /* renamed from: a */
        public final /* synthetic */ Attachment f55596a;

        public C15796b0(final Attachment val$attachment) {
            this.f55596a = val$attachment;
        }

        @Override // com.chaoxing.mobile.group.C14173g.c
        /* renamed from: a */
        public void mo54633a(String menu) {
            ViewTopicBody.this.m61051z(menu, this.f55596a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$c */
    public class C15797c implements C10889k.b {
        public C15797c() {
        }

        @Override // com.chaoxing.mobile.common.C10889k.b
        /* renamed from: a */
        public void mo41506a(PopupWindow pw2, String option) {
            InterfaceC15816l0 interfaceC15816l0;
            pw2.dismiss();
            if (C26117w.m106852d(ViewTopicBody.this.f55562a.getString(C8207R.string.topiclist_code_Copy), option)) {
                ViewTopicBody.this.m61014x();
            }
            if (C26117w.m106852d(ViewTopicBody.this.f55562a.getString(C8207R.string.topiclist_code_Edit), option)) {
                InterfaceC15816l0 interfaceC15816l02 = ViewTopicBody.this.f55585s;
                if (interfaceC15816l02 != null) {
                    interfaceC15816l02.mo59595p();
                    return;
                }
                return;
            }
            if (C26117w.m106852d(ViewTopicBody.this.f55562a.getString(C8207R.string.topic_Unpin), option)) {
                InterfaceC15816l0 interfaceC15816l03 = ViewTopicBody.this.f55585s;
                if (interfaceC15816l03 != null) {
                    interfaceC15816l03.mo59592m();
                    return;
                }
                return;
            }
            if (C26117w.m106852d(ViewTopicBody.this.f55562a.getString(C8207R.string.topic_Top), option)) {
                InterfaceC15816l0 interfaceC15816l04 = ViewTopicBody.this.f55585s;
                if (interfaceC15816l04 != null) {
                    interfaceC15816l04.mo59596q();
                    return;
                }
                return;
            }
            if (C26117w.m106852d(ViewTopicBody.this.f55562a.getString(C8207R.string.topiclist_code_Move), option)) {
                InterfaceC15816l0 interfaceC15816l05 = ViewTopicBody.this.f55585s;
                if (interfaceC15816l05 != null) {
                    interfaceC15816l05.mo59590k();
                    return;
                }
                return;
            }
            if (C26117w.m106852d(ViewTopicBody.this.f55562a.getString(C8207R.string.topiclist_code_Delete), option)) {
                InterfaceC15816l0 interfaceC15816l06 = ViewTopicBody.this.f55585s;
                if (interfaceC15816l06 != null) {
                    interfaceC15816l06.mo59585f();
                    return;
                }
                return;
            }
            if (C26117w.m106852d(ViewTopicBody.this.f55562a.getString(C8207R.string.topic_Report), option) && (interfaceC15816l0 = ViewTopicBody.this.f55585s) != null) {
                interfaceC15816l0.mo59594o();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$c0 */
    public class C15798c0 implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f55599a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$c0$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(ViewTopicBody.this.getContext(), message).m23623s();
            }
        }

        public C15798c0(final Attachment val$attachment) {
            this.f55599a = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(ViewTopicBody.this.getContext()).m39680s(ViewTopicBody.this.getContext(), this.f55599a, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$d */
    public class C15799d implements PopupWindow.OnDismissListener {
        public C15799d() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ViewTopicBody.this.f55539G.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$d0 */
    public class ViewOnClickListenerC15800d0 implements View.OnClickListener {
        public ViewOnClickListenerC15800d0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC15816l0 interfaceC15816l0 = ViewTopicBody.this.f55585s;
            if (interfaceC15816l0 != null) {
                interfaceC15816l0.mo59595p();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$e */
    public class ViewOnClickListenerC15801e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f55604a;

        /* renamed from: b */
        public final /* synthetic */ int f55605b;

        /* renamed from: c */
        public final /* synthetic */ String f55606c;

        /* renamed from: d */
        public final /* synthetic */ Group f55607d;

        public ViewOnClickListenerC15801e(final Topic val$topic, final int val$readCount, final String val$s_readCount, final Group val$group) {
            this.f55604a = val$topic;
            this.f55605b = val$readCount;
            this.f55606c = val$s_readCount;
            this.f55607d = val$group;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(ViewTopicBody.this.f55562a, (Class<?>) TopicReaderFragment.class);
            intent.putExtra("topicId", this.f55604a.getId() + "");
            intent.putExtra("uuid", this.f55604a.getUuid() + "");
            intent.putExtra(C37777n.f139418q, this.f55605b);
            intent.putExtra("s_readCount", this.f55606c);
            Group group = this.f55607d;
            if (group != null) {
                intent.putExtra("bbsid", group.getBbsid());
            }
            C37442g.m153804b(ViewTopicBody.this.f55562a, intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$e0 */
    public class ViewOnLongClickListenerC15802e0 implements View.OnLongClickListener {
        public ViewOnLongClickListenerC15802e0() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            ViewTopicBody.this.m60996N();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$f */
    public class ViewOnClickListenerC15803f implements View.OnClickListener {
        public ViewOnClickListenerC15803f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC15816l0 interfaceC15816l0 = ViewTopicBody.this.f55585s;
            if (interfaceC15816l0 != null) {
                interfaceC15816l0.mo59587h();
                ViewTopicBody.this.f55585s.mo59584e();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$f0 */
    public class ViewOnLongClickListenerC15804f0 implements View.OnLongClickListener {
        public ViewOnLongClickListenerC15804f0() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            ViewTopicBody.this.m60996N();
            v11.setTag(C25727R.id.tag_on_long_clicked, Boolean.TRUE);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$g */
    public class ViewOnClickListenerC15805g implements View.OnClickListener {
        public ViewOnClickListenerC15805g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC15816l0 interfaceC15816l0 = ViewTopicBody.this.f55585s;
            if (interfaceC15816l0 != null) {
                interfaceC15816l0.mo59584e();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$g0 */
    public class ViewOnLongClickListenerC15806g0 implements View.OnLongClickListener {
        public ViewOnLongClickListenerC15806g0() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            ViewTopicBody.this.m60996N();
            v11.setTag(C25727R.id.tag_on_long_clicked, Boolean.TRUE);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$h */
    public class ViewOnClickListenerC15807h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f55614a;

        public ViewOnClickListenerC15807h(final Group val$group) {
            this.f55614a = val$group;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!C26117w.m106865q(this.f55614a.getId())) {
                C14125v.m54296k(ViewTopicBody.this.f55562a, this.f55614a.getId(), null, null);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$h0 */
    public class ViewOnClickListenerC15808h0 implements View.OnClickListener {
        public ViewOnClickListenerC15808h0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC15816l0 interfaceC15816l0 = ViewTopicBody.this.f55585s;
            if (interfaceC15816l0 != null) {
                interfaceC15816l0.mo59581b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$i */
    public class ViewOnClickListenerC15809i implements View.OnClickListener {
        public ViewOnClickListenerC15809i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC15816l0 interfaceC15816l0 = ViewTopicBody.this.f55585s;
            if (interfaceC15816l0 != null) {
                interfaceC15816l0.mo59589j();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$i0 */
    public class ViewOnClickListenerC15810i0 implements View.OnClickListener {
        public ViewOnClickListenerC15810i0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC15816l0 interfaceC15816l0 = ViewTopicBody.this.f55585s;
            if (interfaceC15816l0 != null) {
                interfaceC15816l0.mo59582c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$j */
    public class C15811j implements C26101g.d {
        public C15811j() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: a */
        public void mo54694a(String email) {
            ViewTopicBody.this.m61024K(email);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            C23366y.m93668b(ViewTopicBody.this.f55562a, link);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: c */
        public void mo54696c(String phone) {
            ViewTopicBody.this.m61025L(phone);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$j0 */
    public class ViewOnClickListenerC15812j0 implements View.OnClickListener {
        public ViewOnClickListenerC15812j0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewTopicBody.this.f55585s.mo59593n();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$k */
    public class ViewTreeObserverOnGlobalLayoutListenerC15813k implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC15813k() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTopicBody viewTopicBody = ViewTopicBody.this;
            viewTopicBody.f55571e = viewTopicBody.getHeight();
            ViewTopicBody.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$k0 */
    public class HandlerC15814k0 extends Handler {
        public static final int MSG_GET_NAME = 0;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$k0$a */
        public class a extends ClickableSpan {

            /* renamed from: a */
            public final /* synthetic */ String f55622a;

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds2) {
                ds2.setUnderlineText(false);
            }

            public a(final String val$uid) {
                this.f55622a = val$uid;
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                NBSActionInstrumentation.onClickEventEnter(widget);
                ViewTopicBody.this.m61026M(Integer.parseInt(this.f55622a));
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public HandlerC15814k0() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 0) {
                String str = (String) msg.obj;
                if (str != null && str.length() != 0) {
                    try {
                        JSONObject jSONObject = new JSONObject(new JSONObject(str).getString("msg"));
                        String string = jSONObject.getString("name");
                        String string2 = jSONObject.getString("uid");
                        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                            String string3 = ViewTopicBody.this.f55562a.getString(C8207R.string.topiclist_code_from);
                            String str2 = string3 + string + "的文件夹";
                            SpannableString spannableString = new SpannableString(str2);
                            spannableString.setSpan(new a(string2), string3.length(), string3.length() + string.length(), 17);
                            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), string3.length(), string3.length() + string.length(), 33);
                            spannableString.setSpan(new StyleSpan(2), 0, str2.length(), 33);
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                } else {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$l */
    public class RunnableC15815l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15815l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ViewTopicBody.this.f55567b1 = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$l0 */
    public interface InterfaceC15816l0 {
        /* renamed from: a */
        CourseGroupClassItem mo59580a();

        /* renamed from: b */
        void mo59581b();

        /* renamed from: c */
        void mo59582c();

        /* renamed from: d */
        void mo59583d();

        /* renamed from: e */
        void mo59584e();

        /* renamed from: f */
        void mo59585f();

        /* renamed from: g */
        void mo59586g();

        /* renamed from: h */
        void mo59587h();

        /* renamed from: i */
        void mo59588i(boolean editable);

        /* renamed from: j */
        void mo59589j();

        /* renamed from: k */
        void mo59590k();

        /* renamed from: l */
        void mo59591l(String userId, String puid);

        /* renamed from: m */
        void mo59592m();

        /* renamed from: n */
        void mo59593n();

        /* renamed from: o */
        void mo59594o();

        /* renamed from: p */
        void mo59595p();

        /* renamed from: q */
        void mo59596q();

        /* renamed from: r */
        void mo59597r();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$m */
    public class C15817m implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ String f55624a;

        public C15817m(final String val$phone) {
            this.f55624a = val$phone;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            ViewTopicBody.this.m61050y(this.f55624a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            ViewTopicBody.this.m61044r(this.f55624a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$n */
    public class ViewOnLongClickListenerC15818n implements View.OnLongClickListener {
        public ViewOnLongClickListenerC15818n() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            ViewTopicBody.this.m60996N();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$o */
    public class C15819o implements C26101g.d {
        public C15819o() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: a */
        public void mo54694a(String email) {
            ViewTopicBody.this.m61024K(email);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            C23366y.m93668b(ViewTopicBody.this.f55562a, link);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: c */
        public void mo54696c(String phone) {
            ViewTopicBody.this.m61025L(phone);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$p */
    public class C15820p extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ PrefixItem.PrefixFolder f55628a;

        public C15820p(final PrefixItem.PrefixFolder val$finalPrefixFolder) {
            this.f55628a = val$finalPrefixFolder;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            ViewTopicBody viewTopicBody = ViewTopicBody.this;
            if (viewTopicBody.f55585s != null) {
                Context context = viewTopicBody.f55562a;
                PrefixItem.PrefixFolder prefixFolder = this.f55628a;
                C14125v.m54301p(context, prefixFolder.circleId, (int) prefixFolder.folderId, prefixFolder.folderName, ViewTopicBody.this.f55585s.mo59580a());
            } else {
                Context context2 = viewTopicBody.f55562a;
                PrefixItem.PrefixFolder prefixFolder2 = this.f55628a;
                C14125v.m54301p(context2, prefixFolder2.circleId, (int) prefixFolder2.folderId, prefixFolder2.folderName, null);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.setColor(Color.parseColor(WheelView.f45509w));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$q */
    public class C15821q extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ AtToInfo f55630a;

        public C15821q(final AtToInfo val$info) {
            this.f55630a = val$info;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null) {
                ViewTopicBody.this.f55585s.mo59591l(this.f55630a.getUid(), this.f55630a.getPuid());
            }
            widget.setTag(C25727R.id.tag_on_long_clicked, null);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$r */
    public class ViewOnClickListenerC15822r implements View.OnClickListener {
        public ViewOnClickListenerC15822r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC15816l0 interfaceC15816l0 = ViewTopicBody.this.f55585s;
            if (interfaceC15816l0 != null) {
                interfaceC15816l0.mo59586g();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$s */
    public class ViewTreeObserverOnGlobalLayoutListenerC15823s implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC15823s() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTopicBody.this.f55547O.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            ViewGroup.LayoutParams layoutParams = ViewTopicBody.this.f55573g.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = ViewTopicBody.this.f55532A.getLayoutParams();
            String string = ViewTopicBody.this.f55573g.getText().toString();
            String string2 = ViewTopicBody.this.f55532A.getText().toString();
            int iMeasureText = !C26117w.m106867s(string) ? (int) ViewTopicBody.this.f55573g.getPaint().measureText(string) : 0;
            int iMeasureText2 = C26117w.m106867s(string2) ? 0 : (int) ViewTopicBody.this.f55573g.getPaint().measureText(string2);
            if (ViewTopicBody.this.f55555V.getVisibility() == 0) {
                iMeasureText2 = (int) (iMeasureText2 + C6514d.m23592a(ViewTopicBody.this.f55562a, 30.0f));
            }
            int width = ViewTopicBody.this.f55547O.getWidth();
            int iM23592a = (int) C6514d.m23592a(ViewTopicBody.this.f55562a, 12.0f);
            int iM23592a2 = (int) C6514d.m23592a(ViewTopicBody.this.f55562a, 6.0f);
            int i11 = width / 2;
            if (iMeasureText >= i11 && iMeasureText2 >= i11) {
                int i12 = i11 - iM23592a2;
                layoutParams.width = i12;
                layoutParams2.width = i12;
            } else if (iMeasureText >= i11) {
                layoutParams.width = (width - iMeasureText2) - iM23592a;
            } else if (iMeasureText2 >= i11) {
                layoutParams2.width = (width - iMeasureText) - iM23592a;
            }
            ViewTopicBody.this.f55532A.setLayoutParams(layoutParams2);
            ViewTopicBody.this.f55573g.setLayoutParams(layoutParams);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$t */
    public class C15824t extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ TopicBody f55634a;

        public C15824t(final TopicBody val$topicBody) {
            this.f55634a = val$topicBody;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C37762k.m155292b(ViewTopicBody.this.f55562a, this.f55634a.getSource_createrId());
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.bgColor = Color.parseColor("#00000000");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$u */
    public class C15825u extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ TopicBody f55636a;

        public C15825u(final TopicBody val$topicBody) {
            this.f55636a = val$topicBody;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C37762k.m155292b(ViewTopicBody.this.f55562a, this.f55636a.getSource_createrId());
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.bgColor = Color.parseColor("#00000000");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$v */
    public class ViewOnClickListenerC15826v implements View.OnClickListener {
        public ViewOnClickListenerC15826v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC15816l0 interfaceC15816l0 = ViewTopicBody.this.f55585s;
            if (interfaceC15816l0 != null) {
                interfaceC15816l0.mo59585f();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$w */
    public class RunnableC15827w implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$id;
        final /* synthetic */ String val$uid;

        public RunnableC15827w(final String val$uid, final String val$id) {
            this.val$uid = val$uid;
            this.val$id = val$id;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM135959g = null;
            try {
                strM135959g = C33627c.m135959g(C21883s.m86684Fd(this.val$uid, this.val$id, null));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (C26117w.m106867s(strM135959g)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 0;
            messageObtain.obj = strM135959g;
            ViewTopicBody.this.f55565b.sendMessage(messageObtain);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$x */
    public class C15828x extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ TopicBody f55639a;

        public C15828x(final TopicBody val$topicBody) {
            this.f55639a = val$topicBody;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C37762k.m155292b(ViewTopicBody.this.f55562a, this.f55639a.getSource_createrId());
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.bgColor = Color.parseColor("#00000000");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$y */
    public class ViewOnClickListenerC15829y implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f55641a;

        public ViewOnClickListenerC15829y(final int val$offset) {
            this.f55641a = val$offset;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewTopicBody.this.m61040b0(this.f55641a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicBody$z */
    public class ViewOnClickListenerC15830z implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicBody f55643a;

        /* renamed from: b */
        public final /* synthetic */ Topic f55644b;

        public ViewOnClickListenerC15830z(final TopicBody val$topicBody, final Topic val$topic) {
            this.f55643a = val$topicBody;
            this.f55644b = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(ViewTopicBody.this.f55562a, (Class<?>) PraiseUserActivity.class);
            intent.putExtra("topicId", this.f55643a.getId());
            intent.putExtra(C37777n.f139416o, this.f55643a.getPraise_count());
            intent.putExtra("s_praiseCount", this.f55643a.getS_praiseCount2());
            Topic topic = this.f55644b;
            if (topic != null && topic.getGroup() != null) {
                intent.putExtra("bbsid", this.f55644b.getGroup().getBbsid());
            }
            ViewTopicBody.this.f55562a.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public ViewTopicBody(Context context) {
        super(context);
        this.f55548P = false;
        this.f55567b1 = false;
        mo61021G(context);
    }

    /* renamed from: C */
    public final int m61017C(View v11) {
        int[] iArr = new int[2];
        v11.getLocationOnScreen(iArr);
        return iArr[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0318  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m61031S(final Topic topic, String searchContent, final Group group, boolean showFrom, RewardUserInfo rewardUserInfo, TopicFolder folder, C16694s1 liveHelper, int from) {
        TopicBody topicBody;
        boolean z11;
        boolean z12;
        Group group2;
        OperationAuth operationAuth;
        C24207u c24207u;
        this.f55568c = liveHelper;
        this.f55588v = topic;
        this.f55546N = folder;
        this.f55550Q = from;
        if (topic == null || (topicBody = topic.getTopicBody()) == null) {
            return;
        }
        String string = this.f55562a.getString(C8207R.string.topiclist_code_Read);
        int readPersonCount = topicBody.getReadPersonCount();
        String s_readCount2 = topicBody.getS_readCount2();
        if (this.f55588v.getUserAuth() != null && this.f55588v.getUserAuth().getOperationAuth() != null) {
            z11 = this.f55588v.getUserAuth().getOperationAuth().getCanSeeReadCount() == 1;
            if (this.f55588v.getUserAuth().getOperationAuth().getCanClickReadCount() != 1) {
                z12 = false;
            }
            if (z11 || C26117w.m106852d(s_readCount2, "0")) {
                group2 = group;
                this.f55582p.setVisibility(8);
            } else {
                this.f55582p.setText(string + s_readCount2);
                if (z12) {
                    this.f55582p.setTextColor(Color.parseColor("#FF0099FF"));
                    group2 = group;
                    this.f55582p.setOnClickListener(new ViewOnClickListenerC15801e(topic, readPersonCount, s_readCount2, group2));
                } else {
                    group2 = group;
                    this.f55582p.setTextColor(Color.parseColor("#999999"));
                    this.f55582p.setOnClickListener(null);
                }
            }
            m61043e0(this.f55588v.getS_replyCount2());
            if (topic.isShowReplyCount()) {
                this.f55566b0.setVisibility(8);
            } else {
                this.f55566b0.setText("回复:" + this.f55588v.getS_replyCount2());
                this.f55566b0.setVisibility(0);
            }
            if (this.f55588v.getUserAuth() == null) {
                this.f55589w = this.f55588v.getUserAuth().getOperationAuth();
            } else {
                this.f55589w = new OperationAuth();
            }
            if ((AccountManager.m97946E().m97969F().getUid() + "").equals(topicBody.getCreaterId() + "") && C26117w.m106867s(topicBody.getTitle())) {
                C26117w.m106867s(topicBody.getText_content());
            }
            operationAuth = this.f55589w;
            if ((operationAuth != null || operationAuth.getDelete() != 1) && !this.f55548P) {
                if ((AccountManager.m97946E().m97969F().getUid() + "").equals(this.f55588v.getTopicBody().getCreaterId() + "")) {
                    this.f55576j.setVisibility(0);
                } else {
                    this.f55576j.setVisibility(8);
                }
            }
            if ((AccountManager.m97946E().m97969F().getUid() + "").equals(this.f55588v.getTopicBody().getCreaterId() + "")) {
                this.f55545M.setVisibility(8);
            } else {
                this.f55545M.setVisibility(0);
            }
            C26119y.m106942q(this.f55562a, ImageUrlBuilder.m98169l(topicBody.getPhoto()).m98180k(120).m98171b(), this.f55572f, C25727R.drawable.icon_user_head_portrait);
            this.f55572f.setOnClickListener(new ViewOnClickListenerC15803f());
            c24207u = this.f55569c0;
            if (c24207u == null) {
                this.f55573g.setText(c24207u.m98815b0(topicBody.getCreaterId() + "", topicBody.getCreaterName()));
            } else {
                this.f55573g.setText(topicBody.getCreaterName());
            }
            this.f55573g.setOnClickListener(new ViewOnClickListenerC15805g());
            this.f55574h.setText(m61018D(topicBody.getCreate_time()));
            if (showFrom || group2 == null || C26117w.m106867s(group2.getName())) {
                this.f55575i.setVisibility(8);
            } else {
                String str = "来自" + group2.getName();
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 2, str.length(), 33);
                this.f55575i.setText(spannableString);
                this.f55575i.setOnClickListener(new ViewOnClickListenerC15807h(group2));
            }
            if (topic.getGroup() == null && topic.getGroup().getIsShowCompanyValue() == 1) {
                this.f55532A.setVisibility(0);
                this.f55532A.setText(topicBody.getCreaterFacility());
            } else {
                this.f55532A.setVisibility(8);
            }
            m61048v();
            setTopicTitle(topicBody);
            m61036X(topicBody, topic.getPrefix());
            if (C26117w.m106865q(topicBody.getUpdateText())) {
                this.f55591y.setText(topicBody.getUpdateText());
                this.f55591y.setVisibility(0);
            } else {
                this.f55591y.setVisibility(8);
            }
            setTopicContextImages(topic);
            if (topicBody.getIsPraise() != 0) {
                this.f55590x.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praise), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                this.f55590x.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praised), (Drawable) null, (Drawable) null, (Drawable) null);
            }
            if (this.f55588v.getUserAuth() != null && group2.getIsShowPrice() == 1) {
                int scoreSet = this.f55588v.getUserAuth().getOperationAuth().getScoreSet();
                if (group2.getDeptId() == 10000 && scoreSet == 1) {
                    this.f55537E = true;
                    this.f55538F.setVisibility(0);
                    this.f55592z.setVisibility(8);
                    this.f55538F.setOnClickListener(new ViewOnClickListenerC15809i());
                }
            }
            setScore(topic);
            m61033U(topic, topicBody);
            setPraiseUsers(topic);
            topicBody.getType();
            setAttachment(topic);
            setRewardText(rewardUserInfo);
            m61042d0(this.f55588v.getS_praiseCount2());
            setTopicClazz(this.f55564a1);
        }
        z11 = true;
        z12 = true;
        if (z11) {
            group2 = group;
            this.f55582p.setVisibility(8);
        }
        m61043e0(this.f55588v.getS_replyCount2());
        if (topic.isShowReplyCount()) {
        }
        if (this.f55588v.getUserAuth() == null) {
        }
        if ((AccountManager.m97946E().m97969F().getUid() + "").equals(topicBody.getCreaterId() + "")) {
            C26117w.m106867s(topicBody.getText_content());
        }
        operationAuth = this.f55589w;
        if (operationAuth != null) {
            if ((AccountManager.m97946E().m97969F().getUid() + "").equals(this.f55588v.getTopicBody().getCreaterId() + "")) {
            }
        } else {
            if ((AccountManager.m97946E().m97969F().getUid() + "").equals(this.f55588v.getTopicBody().getCreaterId() + "")) {
            }
        }
        if ((AccountManager.m97946E().m97969F().getUid() + "").equals(this.f55588v.getTopicBody().getCreaterId() + "")) {
        }
        C26119y.m106942q(this.f55562a, ImageUrlBuilder.m98169l(topicBody.getPhoto()).m98180k(120).m98171b(), this.f55572f, C25727R.drawable.icon_user_head_portrait);
        this.f55572f.setOnClickListener(new ViewOnClickListenerC15803f());
        c24207u = this.f55569c0;
        if (c24207u == null) {
        }
        this.f55573g.setOnClickListener(new ViewOnClickListenerC15805g());
        this.f55574h.setText(m61018D(topicBody.getCreate_time()));
        if (showFrom) {
            this.f55575i.setVisibility(8);
        }
        if (topic.getGroup() == null) {
            this.f55532A.setVisibility(8);
        }
        m61048v();
        setTopicTitle(topicBody);
        m61036X(topicBody, topic.getPrefix());
        if (C26117w.m106865q(topicBody.getUpdateText())) {
        }
        setTopicContextImages(topic);
        if (topicBody.getIsPraise() != 0) {
        }
        if (this.f55588v.getUserAuth() != null) {
            int scoreSet2 = this.f55588v.getUserAuth().getOperationAuth().getScoreSet();
            if (group2.getDeptId() == 10000) {
                this.f55537E = true;
                this.f55538F.setVisibility(0);
                this.f55592z.setVisibility(8);
                this.f55538F.setOnClickListener(new ViewOnClickListenerC15809i());
            }
        }
        setScore(topic);
        m61033U(topic, topicBody);
        setPraiseUsers(topic);
        topicBody.getType();
        setAttachment(topic);
        setRewardText(rewardUserInfo);
        m61042d0(this.f55588v.getS_praiseCount2());
        setTopicClazz(this.f55564a1);
    }

    public int[] getContentHeightOnScreen() {
        int[] iArr = new int[2];
        View view = this.f55554U;
        if (view == null) {
            return iArr;
        }
        view.getLocationOnScreen(iArr);
        iArr[0] = this.f55554U.getHeight();
        return iArr;
    }

    public void setPraiseState(int state) {
        if (state == 0) {
            this.f55590x.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praise), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f55590x.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: H */
    private void m60995H(View view) {
        this.f55582p = (TextView) view.findViewById(C8207R.id.tvReadCount);
        this.f55539G = view.findViewById(C8207R.id.viewCover);
        CircleImageView circleImageView = (CircleImageView) view.findViewById(C8207R.id.ivAvatar);
        this.f55572f = circleImageView;
        circleImageView.setImportantForAccessibility(2);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvAuthor);
        this.f55573g = textView;
        textView.setImportantForAccessibility(2);
        this.f55574h = (TextView) view.findViewById(C8207R.id.tvPublishTime);
        this.f55575i = (TextView) view.findViewById(C8207R.id.tvFrom);
        this.f55576j = (TextView) view.findViewById(C8207R.id.btnDel);
        this.f55553T = (TextView) view.findViewById(C8207R.id.tvReplyCount);
        this.f55576j.setOnClickListener(new ViewOnClickListenerC15826v());
        TextView textView2 = (TextView) view.findViewById(C8207R.id.btnEdit);
        this.f55545M = textView2;
        textView2.setOnClickListener(new ViewOnClickListenerC15800d0());
        this.f55545M.setVisibility(8);
        this.f55576j.setVisibility(8);
        TextView textView3 = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f55577k = textView3;
        textView3.setOnClickListener(this);
        TextView textView4 = (TextView) view.findViewById(C8207R.id.tvContent);
        this.f55578l = textView4;
        textView4.setOnClickListener(this);
        this.f55578l.setImportantForAccessibility(2);
        this.f55579m = (LinearLayout) view.findViewById(C8207R.id.llImage);
        this.f55591y = (TextView) view.findViewById(C8207R.id.TvTopicEditTip);
        this.f55579m.setOnLongClickListener(new ViewOnLongClickListenerC15802e0());
        this.f55580n = (RelativeLayout) view.findViewById(C8207R.id.rlPraiseUser);
        this.f55581o = (TextView) view.findViewById(C8207R.id.tvPraiseUser);
        this.f55577k.setOnLongClickListener(new ViewOnLongClickListenerC15804f0());
        this.f55578l.setOnLongClickListener(new ViewOnLongClickListenerC15806g0());
        this.f55590x = (TextView) view.findViewById(C8207R.id.btnPraise);
        View viewFindViewById = view.findViewById(C8207R.id.rlPraise);
        this.f55563a0 = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC15808h0());
        Button button = (Button) view.findViewById(C8207R.id.btnReplyOrder);
        this.f55592z = button;
        button.setOnClickListener(new ViewOnClickListenerC15810i0());
        this.f55592z.setEnabled(false);
        this.f55580n.setVisibility(8);
        this.f55532A = (TextView) view.findViewById(C8207R.id.tvOrganization);
        Button button2 = (Button) view.findViewById(C8207R.id.btnShare);
        this.f55533B = button2;
        button2.setOnClickListener(new ViewOnClickListenerC15812j0());
        this.f55534C = (TextView) view.findViewById(C8207R.id.tvForwardTip);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rlTop);
        this.f55536D = relativeLayout;
        relativeLayout.setOnLongClickListener(new ViewOnLongClickListenerC15793a());
        View viewFindViewById2 = view.findViewById(C8207R.id.viewLoadAll);
        this.f55541I = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC15795b());
        TextView textView5 = (TextView) view.findViewById(C8207R.id.tvReward);
        this.f55542J = textView5;
        textView5.setOnClickListener(this);
        TextView textView6 = (TextView) view.findViewById(C8207R.id.tvRewardList);
        this.f55543K = textView6;
        textView6.setOnClickListener(this);
        this.f55547O = (RelativeLayout) view.findViewById(C8207R.id.rlTopRoom);
        this.f55542J.setVisibility(8);
        this.f55543K.setVisibility(8);
        this.f55551R = (TextView) view.findViewById(C8207R.id.tvPraiseUserTag);
        this.f55554U = view.findViewById(C8207R.id.rlContent);
        TextView textView7 = (TextView) view.findViewById(C8207R.id.btnFriends);
        this.f55555V = textView7;
        textView7.setVisibility(8);
        this.f55555V.setOnClickListener(this);
        this.f55566b0 = (TextView) view.findViewById(C8207R.id.tvShowReplyCount);
        TextView textView8 = (TextView) view.findViewById(C8207R.id.tv_praise_count);
        this.f55557W = textView8;
        textView8.setVisibility(8);
        this.f55535C0 = (RelativeLayout) view.findViewById(C8207R.id.rlTitleRight);
        TextView textView9 = (TextView) view.findViewById(C8207R.id.ivMark);
        this.f55549P0 = textView9;
        textView9.setVisibility(8);
        this.f55556V0 = (TopicKeyWordView) view.findViewById(C8207R.id.keyWordView);
        this.f55558W0 = (AttachmentViewLayout) view.findViewById(C8207R.id.attachmentLayout);
        this.f55559X0 = view.findViewById(C8207R.id.attachmentCover);
        this.f55560Y0 = view.findViewById(C8207R.id.TvTopicClazzLine1);
        this.f55561Z0 = (TextView) view.findViewById(C8207R.id.TvTopicClazzInfo1);
        this.f55538F = (Button) view.findViewById(C8207R.id.btnBatchSorce);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01be  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m60996N() {
        boolean z11;
        OperationAuth operationAuth;
        OperationAuth operationAuth2;
        InterfaceC15816l0 interfaceC15816l0 = this.f55585s;
        if (interfaceC15816l0 != null) {
            interfaceC15816l0.mo59587h();
        }
        Topic topic = this.f55588v;
        if (topic == null) {
            return;
        }
        boolean z12 = (topic.isActiveTopic() || (C26117w.m106867s(this.f55588v.getTitle()) && C26117w.m106867s(this.f55588v.getContent()))) ? false : true;
        if (this.f55588v.getUserAuth() != null) {
            this.f55589w = this.f55588v.getUserAuth().getOperationAuth();
        } else {
            this.f55589w = new OperationAuth();
        }
        if (!this.f55548P) {
            String str = AccountManager.m97946E().m97969F().getUid() + "";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f55588v.getTopicBody().getCreaterId());
            sb2.append("");
            z11 = str.equals(sb2.toString()) || ((operationAuth2 = this.f55589w) != null && operationAuth2.getDelete() == 1);
        }
        OperationAuth operationAuth3 = this.f55589w;
        boolean z13 = operationAuth3 != null && operationAuth3.getTopSet() == 1 && this.f55546N == null;
        String str2 = AccountManager.m97946E().m97969F().getUid() + "";
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.f55588v.getTopicBody().getCreaterId());
        sb3.append("");
        boolean z14 = (str2.equals(sb3.toString()) || ((operationAuth = this.f55589w) != null && operationAuth.getUpdate() == 1)) && !this.f55588v.isActiveTopic();
        ArrayList arrayList = new ArrayList();
        C10889k c10889k = new C10889k();
        if (z12) {
            arrayList.add(this.f55562a.getString(C8207R.string.topiclist_code_Copy));
        }
        if (z14) {
            arrayList.add(this.f55562a.getString(C8207R.string.topiclist_code_Edit));
        }
        if (z13) {
            if (this.f55588v.getTopicBody().getTop() == 1) {
                arrayList.add(this.f55562a.getString(C8207R.string.topic_Unpin));
            } else {
                arrayList.add(this.f55562a.getString(C8207R.string.topic_Top));
            }
        }
        if (z11) {
            arrayList.add(this.f55562a.getString(C8207R.string.topiclist_code_Delete));
        }
        if (!this.f55588v.isActiveTopic()) {
            if (C26117w.m106867s(this.f55588v.getCreate_puid()) || C26117w.m106852d(this.f55588v.getCreate_puid(), AccountManager.m97946E().m97969F().getPuid())) {
                if (!C26117w.m106867s(this.f55588v.getCreaterId() + "")) {
                    if (!C26117w.m106852d(this.f55588v.getCreaterId() + "", AccountManager.m97946E().m97969F().getUid())) {
                        arrayList.add(this.f55562a.getString(C8207R.string.topic_Report));
                    }
                }
            }
        }
        c10889k.m41503c(this.f55562a, arrayList, new C15797c());
        c10889k.m41502b().setOnDismissListener(new C15799d());
        this.f55539G.setVisibility(0);
        c10889k.m41505e(this.f55562a, this.f55570d);
    }

    private String getResTitle() {
        return this.f55588v.getTitle() != null ? this.f55588v.getTitle() : this.f55588v.getContent() != null ? this.f55588v.getContent() : this.f55588v.getContent_imgs() != null ? "[图片]" : (this.f55588v.getAttachment() == null || this.f55588v.getAttachment().get(0).getAtt_red_packet() == null) ? "[附件]" : "[红包]";
    }

    @NonNull
    private String getRewardLogoInfo() {
        Group group = this.f55588v.getGroup();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        if (group != null) {
            if (group.getLogo() != null) {
                arrayList.add(group.getLogo());
            } else if (group.getPhotoList() != null) {
                arrayList.addAll(group.getPhotoList());
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                String str = (String) arrayList.get(i11);
                if (i11 == arrayList.size() - 1) {
                    sb2.append(str);
                } else {
                    sb2.append(str);
                    sb2.append(";");
                }
            }
        }
        return sb2.toString();
    }

    private String getRewardRes() {
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setName(this.f55588v.getGroup().getName());
        String resTitle = getResTitle();
        if (resTitle.length() > 10) {
            resTitle = resTitle.substring(0, 9);
        }
        redPaperParam.setName2(resTitle);
        redPaperParam.setDiscription(getContext().getString(C8207R.string.topic_reward));
        redPaperParam.setStype("3");
        redPaperParam.setSid(this.f55588v.getGroup().getId());
        redPaperParam.setSid2(this.f55588v.getId() + "");
        redPaperParam.setAttachment(C13449m.m51853n(this.f55588v));
        redPaperParam.setLogo(getRewardLogoInfo());
        return C41243d.m166798a().m107913D(redPaperParam);
    }

    private void setButtonState(boolean visible) {
        if (this.f55537E) {
            this.f55538F.setVisibility(visible ? 0 : 8);
        } else {
            this.f55592z.setVisibility(visible ? 0 : 8);
        }
    }

    private void setTopicTitle(TopicBody topicBody) {
        this.f55577k.setVisibility(8);
        String title = topicBody.getTitle();
        if (C26117w.m106865q(title)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(title);
        m61029Q(spannableStringBuilder, topicBody.getAtTo());
        C26101g.m106626d(spannableStringBuilder, new C15811j(), C22806z.f84259a);
        this.f55577k.setText(spannableStringBuilder);
        this.f55577k.setMovementMethod(LinkMovementMethod.getInstance());
        this.f55577k.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m61014x() {
        String str;
        C32778a c32778aM133243c = C32778a.m133243c(this.f55562a);
        String string = this.f55577k.getText().toString();
        String string2 = this.f55578l.getText().toString();
        if (C26117w.m106865q(string) || C26117w.m106865q(string2)) {
            str = string + string2;
        } else {
            str = string + "\n" + string2;
        }
        c32778aM133243c.m133251i(ClipData.newPlainText(null, str));
        C6518a.m23605j(this.f55562a, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: A */
    public final void m61015A() {
        Intent intent = new Intent(this.f55562a, (Class<?>) RewardUserListActivity.class);
        Topic topic = this.f55588v;
        if (topic != null) {
            if (topic.getTopicBody() != null) {
                intent.putExtra("id", this.f55588v.getTopicBody().getId() + "");
            }
            intent.putExtra("category", "8");
            intent.putExtra("rewardCount", this.f55544L);
            intent.putExtra("createid", this.f55588v.getCreaterId() + "");
        }
        this.f55562a.startActivity(intent);
    }

    /* renamed from: B */
    public final boolean m61016B(int attachmentType) {
        return attachmentType == 29 || attachmentType == 18 || attachmentType == 38 || attachmentType == 26;
    }

    /* renamed from: D */
    public final String m61018D(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: G */
    public void mo61021G(Context context) {
        this.f55565b = new HandlerC15814k0();
        this.f55569c0 = C24207u.m98746M(context);
        this.f55562a = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f55583q = layoutInflaterFrom;
        this.f55570d = layoutInflaterFrom.inflate(C8207R.layout.view_topic_body, (ViewGroup) null);
        addView(this.f55570d, new RelativeLayout.LayoutParams(-1, -2));
        this.f55586t = new C41778e(this.f55562a.getResources().getInteger(C8207R.integer.avatar_width), this.f55562a.getResources().getInteger(C8207R.integer.avatar_height));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.f55587u = new C41774a.b().m169018m(false).m169019n(false).m169020o(options).m169017l();
        m60995H(this.f55570d);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC15813k());
    }

    /* renamed from: J */
    public void m61023J() {
        if (this.f55588v == null) {
            return;
        }
        this.f55555V.setVisibility(8);
    }

    /* renamed from: L */
    public void m61025L(final String phone) {
        this.f55565b.postDelayed(new RunnableC15815l(), 1000L);
        this.f55567b1 = true;
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = new ViewOnClickListenerC18493b0(this.f55562a);
        viewOnClickListenerC18493b0.m72525a(this.f55562a.getResources().getString(C8207R.string.chat_phone_call));
        viewOnClickListenerC18493b0.m72528d(this.f55562a.getResources().getString(C8207R.string.chat_phone_copy));
        viewOnClickListenerC18493b0.m72527c(new C15817m(phone));
        viewOnClickListenerC18493b0.showAtLocation(getRootView(), 80, 0, 0);
        C6778g.m24682d().m24684b(viewOnClickListenerC18493b0);
    }

    /* renamed from: O */
    public final void m61027O() {
        Topic topic = this.f55588v;
        if (topic == null || topic.getGroup() == null) {
            return;
        }
        if (AccountManager.m97946E().m97969F().getUid().equals(this.f55588v.getCreaterId() + "")) {
            C6518a.m23605j(this.f55562a, C8207R.string.topic_reward_toast).m23623s();
            return;
        }
        String rewardRes = getRewardRes();
        String strM86757Kb = C21883s.m86757Kb();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("category", "8");
        linkedHashMap.put("sid", this.f55588v.getId() + "");
        linkedHashMap.put(Constants.SEND_TYPE_RES, rewardRes);
        linkedHashMap.put("inUid", this.f55588v.getCreaterId() + "");
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(this.f55562a.getString(C8207R.string.common_reward));
        webViewerParams.setUrl(strM86757Kb);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(linkedHashMap);
        Intent intent = new Intent(this.f55562a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f55562a.startActivity(intent);
    }

    /* renamed from: Q */
    public final void m61029Q(SpannableStringBuilder ss2, List<AtToInfo> atToList) {
        int iIndexOf;
        if (atToList == null || atToList.isEmpty()) {
            return;
        }
        for (AtToInfo atToInfo : atToList) {
            if (atToInfo != null) {
                for (String str : atToInfo.getDisplayNames()) {
                    int length = 0;
                    while (length < ss2.length() && (iIndexOf = ss2.toString().indexOf(str, length)) >= 0) {
                        ss2.setSpan(new C15821q(atToInfo), iIndexOf, str.length() + iIndexOf, 33);
                        length = iIndexOf + str.length();
                    }
                }
            }
        }
    }

    /* renamed from: R */
    public void m61030R() {
        View view;
        if (this.f55562a == null || (view = this.f55554U) == null || this.f55573g == null || this.f55574h == null || this.f55578l == null) {
            return;
        }
        view.setImportantForAccessibility(1);
        CharSequence text = this.f55573g.getText();
        String string = this.f55562a.getString(C8207R.string.sometime_publish_topic, this.f55574h.getText());
        CharSequence text2 = this.f55578l.getText();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(text);
        sb2.append(string);
        sb2.append(text2);
        this.f55554U.setContentDescription(sb2);
    }

    /* renamed from: T */
    public final void m61032T(final int offset, final ImageView ivImage, final TopicImage topicImage) {
        ivImage.setOnClickListener(new ViewOnClickListenerC15829y(offset));
        C26119y.m106944r(this.f55562a, ImageUrlBuilder.m98169l(topicImage.getLitimg()).m98175f(topicImage.getWidth(), topicImage.getHeight(), 1080).m98171b(), ivImage, 0, C8207R.drawable.bg_img_default);
    }

    /* renamed from: U */
    public final void m61033U(Topic topic, TopicBody topicBody) {
        if (topic == null || topic.getGroup() == null) {
            return;
        }
        this.f55556V0.setTopicId(topic.getId());
    }

    /* renamed from: V */
    public void m61034V(boolean replyContent, Topic topic) {
        if (topic == null || topic.getGroup() == null) {
            return;
        }
        TopicBody topicBody = topic.getTopicBody();
        this.f55556V0.setTopicId(topic.getId());
        if (topic.getGroup().getShowWordCloud() != 1 || C26117w.m106867s(topicBody.getUuid()) || C14108f0.m54200m(this.f55588v)) {
            return;
        }
        if (!replyContent) {
            this.f55556V0.setVisibility(8);
            return;
        }
        this.f55556V0.setVisibility(0);
        TopicKeyWordView topicKeyWordView = this.f55556V0;
        topicKeyWordView.m25945c(topicKeyWordView.f22104f);
    }

    /* renamed from: W */
    public final void m61035W() {
        int i11 = this.f55540H;
        if (i11 == 0) {
            this.f55592z.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.icon_topic_reply_position), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f55592z.setText(C8207R.string.topic_body_order_tag_time);
            this.f55592z.setContentDescription("时间排序");
        } else if (i11 != 1) {
            this.f55592z.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.icon_topic_reply_position), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f55592z.setText(C8207R.string.topic_body_order_tag_parise);
        } else {
            this.f55592z.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.icon_topic_reply_invert), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f55592z.setText(C8207R.string.topic_body_order_tag_time);
            this.f55592z.setContentDescription("时间排序");
        }
    }

    /* renamed from: X */
    public final void m61036X(TopicBody topicBody, List<PrefixItem> prefixItems) {
        PrefixItem.PrefixFolder prefixFolder;
        this.f55578l.setVisibility(8);
        String text_content = topicBody.getText_content();
        if (prefixItems == null || prefixItems.isEmpty() || prefixItems.get(0) == null || prefixItems.get(0).getPrefixType() != 1) {
            prefixFolder = null;
        } else {
            prefixFolder = prefixItems.get(0).getPrefixFolder();
            text_content = prefixFolder.folderName + text_content;
        }
        if (C26117w.m106865q(text_content)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text_content);
        m61029Q(spannableStringBuilder, topicBody.getAtTo());
        C26101g.m106626d(spannableStringBuilder, new C15819o(), C22806z.f84259a);
        if (prefixFolder != null && !C26117w.m106867s(prefixFolder.folderName)) {
            int iIndexOf = text_content.indexOf(prefixFolder.folderName);
            if (iIndexOf < 0) {
                return;
            } else {
                spannableStringBuilder.setSpan(new C15820p(prefixFolder), iIndexOf, prefixFolder.folderName.length() + iIndexOf, 33);
            }
        }
        this.f55578l.setText(spannableStringBuilder);
        this.f55578l.setMovementMethod(LinkMovementMethod.getInstance());
        this.f55578l.setVisibility(0);
    }

    /* renamed from: Y */
    public final void m61037Y(final TopicBody topicBody, int type) {
        SpannableString spannableString;
        if (type == 1) {
            String string = this.f55562a.getString(C8207R.string.topiclist_code_from);
            String source_createrName = topicBody.getSource_createrName();
            String str = string + source_createrName + ("的" + topicBody.getSource_circleName()) + "小组";
            spannableString = new SpannableString(str);
            spannableString.setSpan(new C15824t(topicBody), string.length(), string.length() + source_createrName.length(), 17);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), string.length(), string.length() + source_createrName.length(), 33);
            spannableString.setSpan(new StyleSpan(2), 0, str.length(), 33);
        } else if (type == 2) {
            String string2 = this.f55562a.getString(C8207R.string.topiclist_code_from);
            String source_createrName2 = topicBody.getSource_createrName();
            String str2 = string2 + source_createrName2 + "的笔记";
            spannableString = new SpannableString(str2);
            spannableString.setSpan(new C15825u(topicBody), string2.length(), string2.length() + source_createrName2.length(), 17);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), string2.length(), string2.length() + source_createrName2.length(), 33);
            spannableString.setSpan(new StyleSpan(2), 0, str2.length(), 33);
        } else {
            spannableString = null;
            if (type == 3 || type == 4 || type == 5 || type == 6) {
                Attachment attachment = (topicBody.getAttachment() == null || topicBody.getAttachment().isEmpty()) ? null : topicBody.getAttachment().get(0);
                if (attachment != null && attachment.getAtt_subject() != null) {
                    AttSubject att_subject = attachment.getAtt_subject();
                    String subjectTitle = att_subject.getCategory() == 0 ? att_subject.getSubjectTitle() : att_subject.getCategory() == 1 ? att_subject.getChapterTitle() : null;
                    if (subjectTitle != null) {
                        spannableString = new SpannableString(this.f55562a.getString(C8207R.string.topiclist_code_from) + "\"" + subjectTitle + "\"");
                    }
                }
            } else if (type == 11) {
                Attachment attachment2 = (topicBody.getAttachment() == null || topicBody.getAttachment().isEmpty()) ? null : topicBody.getAttachment().get(0);
                if (attachment2 != null && attachment2.getAtt_resource() != null) {
                    AttResource att_resource = attachment2.getAtt_resource();
                    String puid = AccountManager.m97946E().m97969F().getPuid();
                    if (!C26117w.m106865q(att_resource.getCreatorId())) {
                        new Thread(new RunnableC15827w(att_resource.getCreatorId(), puid)).start();
                    }
                }
            } else if (type == 18) {
                Attachment attachment3 = (topicBody.getAttachment() == null || topicBody.getAttachment().isEmpty()) ? null : topicBody.getAttachment().get(0);
                if (attachment3 != null && attachment3.getAtt_clouddisk() != null) {
                    String string3 = this.f55562a.getString(C8207R.string.topiclist_code_from);
                    String author = attachment3.getAtt_clouddisk().getAuthor();
                    if (C26117w.m106865q(author)) {
                        author = "";
                    }
                    String str3 = string3 + author + "的云盘";
                    spannableString = new SpannableString(str3);
                    spannableString.setSpan(new C15828x(topicBody), string3.length(), string3.length() + author.length(), 17);
                    spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), string3.length(), string3.length() + author.length(), 33);
                    spannableString.setSpan(new StyleSpan(2), 0, str3.length(), 33);
                }
            } else if (type == 17) {
                Attachment attachment4 = (topicBody.getAttachment() == null || topicBody.getAttachment().isEmpty()) ? null : topicBody.getAttachment().get(0);
                String courseName = (attachment4 == null || attachment4.getAtt_course() == null) ? null : attachment4.getAtt_course().getCourseName();
                if (courseName != null) {
                    spannableString = new SpannableString("此话题转自课程《" + courseName + "》");
                }
            }
        }
        if (spannableString != null) {
            this.f55534C.setText(spannableString);
            this.f55534C.setMovementMethod(new LinkMovementMethod());
            this.f55534C.setVisibility(0);
        }
    }

    /* renamed from: Z */
    public final void m61038Z(Attachment attachment) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(1);
        sourceData.setTopic(this.f55588v);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C13449m.m51820J(this.f55562a, 1, sourceData, arrayList);
    }

    /* renamed from: a0 */
    public final void m61039a0(final View view, final Attachment attachment) {
        if (this.f55588v == null) {
            return;
        }
        C14173g c14173g = new C14173g();
        if (m61016B(attachment.getAttachmentType())) {
            if (C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), this.f55588v.getCreaterId() + "") || !C17351f.m67366b(attachment)) {
                if (C39327a.f143039q) {
                    Context context = this.f55562a;
                    c14173g.m54630b(context, view, new String[]{context.getString(C8207R.string.grouplist_forward)}, 32);
                } else {
                    Context context2 = this.f55562a;
                    c14173g.m54630b(context2, view, new String[]{context2.getString(C8207R.string.save_to_cloud), this.f55562a.getString(C8207R.string.grouplist_forward)}, 32);
                }
            } else if (C39327a.f143039q) {
                Context context3 = this.f55562a;
                c14173g.m54630b(context3, view, new String[]{context3.getString(C8207R.string.grouplist_forward), this.f55562a.getString(C8207R.string.topic_Report)}, 32);
            } else {
                Context context4 = this.f55562a;
                c14173g.m54630b(context4, view, new String[]{context4.getString(C8207R.string.save_to_cloud), this.f55562a.getString(C8207R.string.grouplist_forward), this.f55562a.getString(C8207R.string.topic_Report)}, 32);
            }
        } else {
            Context context5 = this.f55562a;
            c14173g.m54630b(context5, view, new String[]{context5.getString(C8207R.string.grouplist_forward)}, 32);
        }
        c14173g.m54631c(new C15796b0(attachment));
    }

    /* renamed from: b0 */
    public final void m61040b0(int offset) {
        InterfaceC15816l0 interfaceC15816l0 = this.f55585s;
        if (interfaceC15816l0 != null) {
            interfaceC15816l0.mo59587h();
        }
        TopicImageViewerActivity.m60135G5(this.f55562a, this.f55584r, offset, true);
    }

    /* renamed from: c0 */
    public void mo61041c0(int count) {
        if (count <= 0) {
            this.f55557W.setVisibility(8);
        } else {
            this.f55557W.setText(C2979d.m4410a(count));
            this.f55557W.setVisibility(0);
        }
    }

    /* renamed from: e0 */
    public void m61043e0(String count) {
        Topic topic;
        if (C14108f0.m54200m(this.f55588v) || ((topic = this.f55588v) != null && topic.getShowReplyPart() == 0)) {
            this.f55553T.setVisibility(8);
            return;
        }
        if (C26117w.m106867s(count) || count.equals("0")) {
            this.f55553T.setVisibility(8);
            return;
        }
        C6784m.m24777m(this.f55553T, "回复:" + count);
        this.f55553T.setVisibility(0);
    }

    public View getMenuView() {
        return this.f55538F;
    }

    /* renamed from: r */
    public final void m61044r(String mphone) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + mphone));
        intent.addFlags(268435456);
        this.f55562a.startActivity(intent);
    }

    /* renamed from: s */
    public final boolean m61045s() {
        Topic topic = this.f55588v;
        if (topic == null) {
            return false;
        }
        String uuid = topic.getUuid();
        if (C26117w.m106867s(uuid)) {
            return false;
        }
        return uuid.endsWith("_topicDiscuss");
    }

    public void setIsSuperMan(boolean isSuperMan) {
        this.f55548P = isSuperMan;
    }

    public void setLoadAllVisibility(int visibility) {
        View view = this.f55541I;
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    public void setMainTitleBarHeight(int height) {
        this.f55552S = height;
        this.f55552S = (int) (height + C6514d.m23592a(this.f55562a, 30.0f));
    }

    public void setMarkScoreView(double score) {
        if (score != 0.0d) {
            this.f55549P0.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.icon_res_marked), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f55549P0.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.icon_res_unmark), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        String strValueOf = String.valueOf(score);
        if (strValueOf.endsWith(".0")) {
            strValueOf = this.f55562a.getString(C8207R.string.topiclist_rate) + com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR + strValueOf.substring(0, strValueOf.indexOf(".0"));
        }
        if (score == 0.0d) {
            strValueOf = this.f55562a.getString(C8207R.string.topiclist_rate);
        }
        this.f55549P0.setText(strValueOf);
    }

    public void setPraisePanelVisiable(int visibility) {
        this.f55580n.setVisibility(visibility);
    }

    public void setReplyOrder(int order) {
        this.f55540H = order;
        m61035W();
    }

    public void setReplyOrderEnable(boolean enable) {
        this.f55592z.setEnabled(enable);
        this.f55538F.setEnabled(enable);
        m61035W();
    }

    public void setReplyOrderVisiable(int visibility) {
        this.f55592z.setVisibility(visibility);
    }

    public void setTopicBodyListener(InterfaceC15816l0 topicBodyListener) {
        this.f55585s = topicBodyListener;
    }

    public void setTopicClazzText(String clazzInfo) {
        this.f55564a1 = clazzInfo;
    }

    /* renamed from: t */
    public void m61046t(int praiseCount, int replyCount) {
        Topic topic;
        if (praiseCount <= 0 && replyCount <= 1) {
            this.f55580n.setVisibility(8);
            return;
        }
        this.f55580n.setVisibility(0);
        int iM101129m = ClassCastScreenManager.m101093h().m101129m();
        if (m61045s() && iM101129m == 1) {
            setButtonState(false);
            if (praiseCount <= 0 || (topic = this.f55588v) == null || topic.getShowPraise() != 1) {
                this.f55581o.setVisibility(8);
                return;
            } else {
                this.f55581o.setVisibility(0);
                return;
            }
        }
        if (replyCount <= 1) {
            setButtonState(false);
        } else if (this.f55550Q == 14) {
            setButtonState(false);
        } else {
            setButtonState(true);
        }
    }

    /* renamed from: u */
    public boolean m61047u() {
        return C26117w.m106865q(this.f55588v.getTopicBody().getTitle()) && C26117w.m106865q(this.f55588v.getTopicBody().getText_content()) && (this.f55588v.getTopicBody().getImg_data().size() == 0);
    }

    /* renamed from: v */
    public final void m61048v() {
        this.f55547O.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC15823s());
    }

    /* renamed from: w */
    public final Topic m61049w(Topic mTopic, Attachment attachment) {
        Topic topic = new Topic();
        TopicBody topicBody = new TopicBody();
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        topicBody.setImg_data(mTopic.getContent_imgs());
        topicBody.setText_content("");
        topicBody.setTitle("");
        topicBody.setType(1);
        topicBody.setChoice(mTopic.getChoice());
        topicBody.setCreate_time(mTopic.getCreate_time());
        topicBody.setCreaterFacility(mTopic.getCreaterFacility());
        topicBody.setCreaterName(mTopic.getCreaterName());
        topicBody.setCreaterId(mTopic.getCreaterId());
        topicBody.setId(mTopic.getId());
        topicBody.setIsPraise(mTopic.getIsPraise());
        topicBody.setIsRepost(mTopic.getIsRepost());
        topicBody.setPhoto(mTopic.getPhoto());
        topicBody.setPraise_count(mTopic.getPraise_count());
        topicBody.setReadPersonCount(mTopic.getReadPersonCount());
        topicBody.setShareUrl("");
        topicBody.setReply_count(mTopic.getReply_count());
        topic.setAttachment(arrayList);
        topic.setTopicBody(topicBody);
        topic.setChoice(mTopic.getChoice());
        topic.setContent("");
        topic.setContent_imgs(mTopic.getContent_imgs());
        topic.setCreaterId(mTopic.getCreaterId());
        topic.setCreaterName(mTopic.getCreaterName());
        topic.setCreate_time(mTopic.getCreate_time());
        topic.setId(mTopic.getId());
        topic.setIsPraise(mTopic.getIsPraise());
        topic.setPhoto(mTopic.getPhoto());
        topic.setPraise_count(mTopic.getPraise_count());
        topic.setReply_count(mTopic.getReply_count());
        topic.setTitle("");
        topic.setTop(mTopic.getTop());
        topic.setCreaterFacility(mTopic.getCreaterFacility());
        topic.setIsRepost(mTopic.getIsRepost());
        topic.setType(mTopic.getType());
        topic.setReadPersonCount(mTopic.getReadPersonCount());
        topic.setShareUrl("");
        topic.setGroup(mTopic.getGroup());
        return topic;
    }

    /* renamed from: y */
    public final void m61050y(String text) {
        C32778a.m133243c(this.f55562a).m133251i(ClipData.newPlainText(null, text));
        C6518a.m23605j(this.f55562a, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: z */
    public final void m61051z(String menu, Attachment attachment) {
        if (C26117w.m106852d(this.f55562a.getString(C8207R.string.save_to_cloud), menu)) {
            m61028P(attachment);
            return;
        }
        if (C26117w.m106852d(this.f55562a.getString(C8207R.string.grouplist_forward), menu)) {
            m61038Z(attachment);
            return;
        }
        if (C26117w.m106852d(this.f55562a.getString(C8207R.string.topiclist_code_Edit), menu)) {
            InterfaceC15816l0 interfaceC15816l0 = this.f55585s;
            if (interfaceC15816l0 != null) {
                interfaceC15816l0.mo59595p();
                return;
            }
            return;
        }
        if (C26117w.m106852d(this.f55562a.getString(C8207R.string.grouplist_Delete), menu)) {
            InterfaceC15816l0 interfaceC15816l02 = this.f55585s;
            if (interfaceC15816l02 != null) {
                interfaceC15816l02.mo59585f();
                return;
            }
            return;
        }
        if (C26117w.m106852d(this.f55562a.getString(C8207R.string.grouplist_Top), menu)) {
            InterfaceC15816l0 interfaceC15816l03 = this.f55585s;
            if (interfaceC15816l03 != null) {
                interfaceC15816l03.mo59596q();
                return;
            }
            return;
        }
        if (C26117w.m106852d(this.f55562a.getString(C8207R.string.grouplist_Unpin), menu)) {
            InterfaceC15816l0 interfaceC15816l04 = this.f55585s;
            if (interfaceC15816l04 != null) {
                interfaceC15816l04.mo59592m();
                return;
            }
            return;
        }
        if (!C26117w.m106852d(this.f55562a.getString(C8207R.string.common_move), menu)) {
            if (C26117w.m106852d(this.f55562a.getString(C8207R.string.topic_Report), menu)) {
                C17351f.m67385u(this.f55562a, attachment);
            }
        } else {
            InterfaceC15816l0 interfaceC15816l05 = this.f55585s;
            if (interfaceC15816l05 != null) {
                interfaceC15816l05.mo59590k();
            }
        }
    }

    private void setAttachment(Topic topic) throws Resources.NotFoundException {
        if (topic.getAttachment() != null && !topic.getAttachment().isEmpty()) {
            this.f55558W0.setVisibility(0);
            this.f55558W0.setShowTailView(false);
            this.f55558W0.setAttachmentList(topic.getAttachment());
            this.f55558W0.setOnItemLongClickListener(new C15794a0());
            return;
        }
        this.f55558W0.setVisibility(8);
    }

    private void setScore(Topic topic) {
        ScoreItem score = topic.getScore();
        if (score != null) {
            if (score.getAvg_score() > 0.0d) {
                if (AccountManager.m97946E().m97969F().getPuid().equals(topic.getCreate_puid())) {
                    this.f55549P0.setVisibility(0);
                }
                String strValueOf = String.valueOf(score.getAvg_score());
                if (strValueOf.endsWith(".0")) {
                    strValueOf = strValueOf.substring(0, strValueOf.indexOf(".0"));
                }
                String string = this.f55562a.getString(C8207R.string.topiclist_rate) + com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR + strValueOf;
                if (score.getAvg_score() == 0.0d) {
                    string = this.f55562a.getString(C8207R.string.topiclist_rate);
                }
                this.f55549P0.setText(string);
                this.f55549P0.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.icon_res_marked), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                this.f55549P0.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.icon_res_unmark), (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
        if (topic.getUserAuth() != null && topic.getGroup() != null && topic.getGroup().getIsShowPrice() == 1 && topic.getUserAuth().getOperationAuth().getScoreSet() == 1) {
            this.f55549P0.setVisibility(0);
            this.f55549P0.setOnClickListener(new ViewOnClickListenerC15822r());
        }
    }

    private void setTopicClazz(String clazzInfo) {
        if (C26117w.m106867s(clazzInfo)) {
            this.f55560Y0.setVisibility(8);
            this.f55561Z0.setVisibility(8);
        } else {
            this.f55560Y0.setVisibility(0);
            this.f55561Z0.setVisibility(0);
            this.f55561Z0.setText(clazzInfo);
        }
    }

    private void setTopicContextImages(Topic topic) {
        List<TopicImage> img_data = topic.getTopicBody().getImg_data();
        this.f55584r = new ArrayList<>();
        this.f55579m.removeAllViews();
        int width = (int) (C6515e.m23597b(C6515e.m23600e(this.f55562a)).getWidth() - C6514d.m23592a(this.f55562a, 24.0f));
        if (img_data != null && img_data.size() > 0) {
            for (int i11 = 0; i11 < img_data.size(); i11++) {
                TopicImage topicImage = img_data.get(i11);
                View viewInflate = this.f55583q.inflate(C8207R.layout.topic_image, (ViewGroup) null);
                if (i11 == img_data.size() - 1) {
                    viewInflate.findViewById(C8207R.id.ivLine).setVisibility(8);
                }
                this.f55579m.addView(viewInflate);
                ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.ivImage);
                imageView.setOnLongClickListener(new ViewOnLongClickListenerC15818n());
                if (topicImage.getWidth() == 0 && topicImage.getHeight() == 0) {
                    topicImage.setWidth(width);
                    topicImage.setHeight(width);
                    topicImage.setLitHeight(width);
                    topicImage.setLitWidth(width);
                }
                float litHeight = (topicImage.getLitHeight() / topicImage.getLitWidth()) * width;
                if (topicImage.getLitHeight() > 0) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if ((width > topicImage.getLitWidth() && topicImage.getLitWidth() > width / 3) || width < topicImage.getLitWidth()) {
                        layoutParams.width = width;
                        layoutParams.height = (int) litHeight;
                    } else {
                        layoutParams.width = topicImage.getLitWidth();
                        layoutParams.height = topicImage.getLitHeight();
                    }
                    imageView.setLayoutParams(layoutParams);
                }
                PreviewConfig previewConfig = new PreviewConfig();
                previewConfig.setEdit(1);
                previewConfig.setShowOpt(1);
                topicImage.setConfig(previewConfig);
                this.f55584r.add(topicImage);
                m61032T(i11, imageView, topicImage);
            }
        }
        if (img_data != null && !img_data.isEmpty()) {
            this.f55579m.setVisibility(0);
        } else {
            this.f55579m.setVisibility(8);
        }
    }

    /* renamed from: E */
    public final SpannableStringBuilder m61019E(String content) {
        SparseIntArray sparseIntArrayM106688h = C26109o.m106688h(content);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
        spannableStringBuilder.setSpan(null, 0, content.length(), 33);
        if (sparseIntArrayM106688h != null && sparseIntArrayM106688h.size() > 0) {
            for (int i11 = 0; i11 < sparseIntArrayM106688h.size(); i11++) {
                int iKeyAt = sparseIntArrayM106688h.keyAt(i11);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iKeyAt, sparseIntArrayM106688h.get(iKeyAt), 33);
            }
        }
        return spannableStringBuilder;
    }

    /* renamed from: I */
    public final boolean m61022I(Attachment attachment) {
        AttChatCourse att_chat_course;
        if (attachment.getAttachmentType() == 15 && (att_chat_course = attachment.getAtt_chat_course()) != null && att_chat_course.getType() == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: K */
    public void m61024K(String email) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("plain/text");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{email});
        intent.addFlags(268435456);
        this.f55562a.startActivity(Intent.createChooser(intent, "发送"));
    }

    /* renamed from: M */
    public final void m61026M(int uId) {
        getContext().startActivity(C24702w.m101055b(getContext(), null, uId + ""));
    }

    /* renamed from: P */
    public final void m61028P(final Attachment attachment) {
        C10365p.m39541a(getContext(), new C15798c0(attachment));
    }

    /* renamed from: d0 */
    public void m61042d0(String count) {
        if (!C26117w.m106867s(count) && !count.equals("0")) {
            this.f55557W.setText(count);
            this.f55557W.setVisibility(0);
        } else {
            this.f55557W.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View v11) {
        boolean z11;
        OperationAuth operationAuth;
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (this.f55588v != null && this.f55589w != null) {
            z11 = true;
            if (!AccountManager.m97946E().m97969F().getUid().equals(this.f55588v.getTopicBody().getCreaterId() + "") && ((operationAuth = this.f55589w) == null || operationAuth.getUpdate() != 1)) {
            }
        } else {
            z11 = false;
        }
        if (id2 == C8207R.id.tvTitle) {
            if (this.f55567b1) {
                this.f55567b1 = false;
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else {
                InterfaceC15816l0 interfaceC15816l0 = this.f55585s;
                if (interfaceC15816l0 != null) {
                    interfaceC15816l0.mo59588i(z11);
                }
            }
        } else if (id2 == C8207R.id.tvContent) {
            if (this.f55567b1) {
                this.f55567b1 = false;
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else {
                InterfaceC15816l0 interfaceC15816l02 = this.f55585s;
                if (interfaceC15816l02 != null) {
                    interfaceC15816l02.mo59588i(z11);
                }
            }
        } else if (v11 == this.f55542J) {
            m61027O();
        } else if (v11 == this.f55543K) {
            m61015A();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public void setPraiseUsers(final Topic topic) {
        SpannableString spannableString;
        String uname;
        TopicBody topicBody = topic.getTopicBody();
        if (topicBody == null) {
            return;
        }
        if (topicBody.getPraise_users() != null && !topicBody.getPraise_users().isEmpty() && topicBody.getShowPraise() != 0) {
            if (topicBody.getClickPraise() == 1) {
                this.f55580n.setOnClickListener(new ViewOnClickListenerC15830z(topicBody, topic));
            }
            List<PraiseUser> praise_users = topicBody.getPraise_users();
            String str = "";
            for (int i11 = 0; i11 < praise_users.size() && i11 < 3; i11++) {
                PraiseUser praiseUser = praise_users.get(i11);
                C24207u c24207u = this.f55569c0;
                if (c24207u != null) {
                    uname = c24207u.m98815b0(praiseUser.getUid() + "", praiseUser.getUname());
                } else {
                    uname = praiseUser.getUname();
                }
                if (uname != null) {
                    if (i11 < 2 && i11 < praise_users.size() - 1) {
                        str = str + uname + "、";
                    } else {
                        str = str + uname;
                    }
                }
            }
            String str2 = str + " ";
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f55551R.getLayoutParams();
            int iM23592a = (int) C6514d.m23592a(this.f55562a, 100.0f);
            if (topicBody.getPraise_count() <= 3) {
                if (topicBody.getPraise_count() > 0 && !C26117w.m106852d(topicBody.getS_praiseCount2(), "0")) {
                    spannableString = new SpannableString(topicBody.getS_praiseCount2() + this.f55562a.getString(C8207R.string.pcenter_contents_peoplelikethis));
                } else {
                    spannableString = new SpannableString("");
                }
            } else {
                spannableString = new SpannableString(this.f55562a.getString(C8207R.string.pcenter_contents_and) + topicBody.getPraise_count() + this.f55562a.getString(C8207R.string.pcenter_contents_peoplelikethis));
                iM23592a = (int) C6514d.m23592a(this.f55562a, 160.0f);
            }
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, spannableString.length(), 33);
            this.f55581o.setText(str2);
            this.f55551R.setText(spannableString);
            this.f55581o.setPadding((int) C6514d.m23592a(this.f55562a, 12.0f), 0, iM23592a, 0);
            marginLayoutParams.leftMargin = -iM23592a;
            this.f55551R.setLayoutParams(marginLayoutParams);
            this.f55580n.setVisibility(0);
            return;
        }
        this.f55581o.setText("");
        this.f55551R.setText("");
    }

    public void setRewardText(RewardUserInfo rewardUserInfo) {
        String name;
        this.f55544L = rewardUserInfo.getRewardCount();
        List<RewardListUserBean> rewardLists = rewardUserInfo.getRewardLists();
        int size = rewardLists.size();
        String str = String.format(getContext().getString(C8207R.string.how_user_reward), Integer.valueOf(this.f55544L));
        if (size == 0) {
            this.f55543K.setVisibility(8);
            return;
        }
        String str2 = "";
        for (int i11 = 0; i11 < rewardLists.size(); i11++) {
            RewardListUserBean rewardListUserBean = rewardLists.get(i11);
            C24207u c24207u = this.f55569c0;
            if (c24207u != null) {
                name = c24207u.m98815b0(rewardListUserBean.getUid() + "", rewardListUserBean.getName());
            } else {
                name = rewardListUserBean.getName();
            }
            if (i11 == 2) {
                str2 = str2 + name + "等";
            } else if (i11 == rewardLists.size() - 1) {
                str2 = str2 + name;
            } else {
                str2 = str2 + name + ",";
            }
        }
        SpannableString spannableString = new SpannableString(str2 + str);
        int length = str2.length();
        int length2 = str2.length() + str.length();
        if (length >= length2) {
            this.f55543K.setText(spannableString);
            return;
        }
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(WheelView.f45509w)), length, length2, 33);
        this.f55543K.setText(spannableString);
        this.f55543K.setVisibility(8);
    }

    public ViewTopicBody(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f55548P = false;
        this.f55567b1 = false;
        mo61021G(context);
    }

    public ViewTopicBody(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f55548P = false;
        this.f55567b1 = false;
        mo61021G(context);
    }

    /* renamed from: F */
    public void m61020F() {
    }
}
