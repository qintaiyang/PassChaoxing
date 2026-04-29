package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.manager.C8725h3;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.Group4Newest;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicReaderFragment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.p238ui.NoteReaderFragment;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32603a0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import ml.C37777n;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicItemView extends LinearLayout {

    /* renamed from: l1 */
    public static Executor f69047l1 = C10881c.m41487g();

    /* renamed from: A */
    public TextView f69048A;

    /* renamed from: B */
    public TextView f69049B;

    /* renamed from: C */
    public C24207u f69050C;

    /* renamed from: C0 */
    public TextView f69051C0;

    /* renamed from: D */
    public ImageView f69052D;

    /* renamed from: E */
    public Handler f69053E;

    /* renamed from: F */
    public String f69054F;

    /* renamed from: G */
    public String f69055G;

    /* renamed from: H */
    public String f69056H;

    /* renamed from: I */
    public View f69057I;

    /* renamed from: J */
    public TextView f69058J;

    /* renamed from: K */
    public TextView f69059K;

    /* renamed from: L */
    public Context f69060L;

    /* renamed from: M */
    public View f69061M;

    /* renamed from: N */
    public View f69062N;

    /* renamed from: O */
    public LinearLayout f69063O;

    /* renamed from: P */
    public LinearLayout f69064P;

    /* renamed from: P0 */
    public TextView f69065P0;

    /* renamed from: Q */
    public String f69066Q;

    /* renamed from: R */
    public String f69067R;

    /* renamed from: S */
    public String f69068S;

    /* renamed from: T */
    public TextView f69069T;

    /* renamed from: U */
    public RelativeLayout f69070U;

    /* renamed from: V */
    public TextView f69071V;

    /* renamed from: V0 */
    public boolean f69072V0;

    /* renamed from: W */
    public View f69073W;

    /* renamed from: W0 */
    public boolean f69074W0;

    /* renamed from: X0 */
    public View f69075X0;

    /* renamed from: Y0 */
    public C17337i f69076Y0;

    /* renamed from: Z0 */
    public View f69077Z0;

    /* renamed from: a */
    public TextView f69078a;

    /* renamed from: a0 */
    public View f69079a0;

    /* renamed from: a1 */
    public TextView f69080a1;

    /* renamed from: b */
    public TextView f69081b;

    /* renamed from: b0 */
    public View f69082b0;

    /* renamed from: b1 */
    public View f69083b1;

    /* renamed from: c */
    public TextView f69084c;

    /* renamed from: c0 */
    public View f69085c0;

    /* renamed from: c1 */
    public View f69086c1;

    /* renamed from: d */
    public TextView f69087d;

    /* renamed from: d1 */
    public boolean f69088d1;

    /* renamed from: e */
    public ImageView f69089e;

    /* renamed from: e1 */
    public View f69090e1;

    /* renamed from: f */
    public TextView f69091f;

    /* renamed from: f1 */
    public ImageView f69092f1;

    /* renamed from: g */
    public ViewGroup f69093g;

    /* renamed from: g1 */
    public Handler f69094g1;

    /* renamed from: h */
    public TextView f69095h;

    /* renamed from: h1 */
    public boolean f69096h1;

    /* renamed from: i */
    public ViewGroup f69097i;

    /* renamed from: i1 */
    public CheckBox f69098i1;

    /* renamed from: j */
    public ViewGroup f69099j;

    /* renamed from: j1 */
    public View f69100j1;

    /* renamed from: k */
    public TextView f69101k;

    /* renamed from: k1 */
    public ArrayList<DynamicDataInfo> f69102k1;

    /* renamed from: l */
    public DynamicItemImageAndVideoLayout f69103l;

    /* renamed from: m */
    public CircleImageView f69104m;

    /* renamed from: n */
    public CircleImageView f69105n;

    /* renamed from: o */
    public ImageView f69106o;

    /* renamed from: p */
    public TextView f69107p;

    /* renamed from: q */
    public TextView f69108q;

    /* renamed from: r */
    public StatisUserDataView f69109r;

    /* renamed from: s */
    public DynamicDataInfo f69110s;

    /* renamed from: t */
    public C17328d f69111t;

    /* renamed from: u */
    public boolean f69112u;

    /* renamed from: v */
    public boolean f69113v;

    /* renamed from: w */
    public AttachmentViewLayout f69114w;

    /* renamed from: x */
    public View f69115x;

    /* renamed from: y */
    public TextView f69116y;

    /* renamed from: z */
    public TextView f69117z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$a */
    public class RunnableC18896a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ DynamicDataInfo val$dynamicDataInfo;
        final /* synthetic */ int val$openState;
        final /* synthetic */ boolean val$showNotebookName;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Note val$note;

            public a(final Note val$note) {
                this.val$note = val$note;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26117w.m106852d(C8725h3.m33459d().m33462c(), RunnableC18896a.this.val$dynamicDataInfo.getNote().getCid())) {
                    RunnableC18896a runnableC18896a = RunnableC18896a.this;
                    if (runnableC18896a.val$showNotebookName) {
                        ShareDynamicItemView.this.f69083b1.setVisibility(8);
                    }
                    ShareDynamicItemView.this.f69065P0.setText("同步中");
                    ShareDynamicItemView.this.f69063O.setVisibility(8);
                    ShareDynamicItemView.this.f69065P0.setVisibility(0);
                } else {
                    Note note = this.val$note;
                    if (note != null && (note.getEditStatus() == 1 || this.val$note.getEditStatus() == 3)) {
                        RunnableC18896a runnableC18896a2 = RunnableC18896a.this;
                        if (runnableC18896a2.val$showNotebookName) {
                            ShareDynamicItemView.this.f69083b1.setVisibility(8);
                        }
                        ShareDynamicItemView.this.f69063O.setVisibility(8);
                        ShareDynamicItemView.this.f69065P0.setText("未同步");
                        ShareDynamicItemView.this.f69065P0.setVisibility(0);
                    } else {
                        ShareDynamicItemView.this.f69065P0.setVisibility(8);
                        RunnableC18896a runnableC18896a3 = RunnableC18896a.this;
                        if (runnableC18896a3.val$showNotebookName) {
                            ShareDynamicItemView.this.f69083b1.setVisibility(0);
                        }
                        RunnableC18896a runnableC18896a4 = RunnableC18896a.this;
                        if (runnableC18896a4.val$openState == 0) {
                            ShareDynamicItemView.this.f69063O.setVisibility(0);
                        }
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC18896a(final DynamicDataInfo val$dynamicDataInfo, final boolean val$showNotebookName, final int val$openState) {
            this.val$dynamicDataInfo = val$dynamicDataInfo;
            this.val$showNotebookName = val$showNotebookName;
            this.val$openState = val$openState;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShareDynamicItemView.this.f69094g1.post(new a(C17337i.m67293t(ShareDynamicItemView.this.f69060L).m67335w(this.val$dynamicDataInfo.getNote().getCid())));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$b */
    public class ViewOnClickListenerC18897b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f69118a;

        public ViewOnClickListenerC18897b(final Topic4Newest val$topic) {
            this.f69118a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareDynamicItemView.this.getContext().startActivity(C24702w.m101055b(ShareDynamicItemView.this.getContext(), this.f69118a.getCreate_puid(), this.f69118a.getCreaterId() + ""));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$c */
    public class ViewOnClickListenerC18898c implements View.OnClickListener {
        public ViewOnClickListenerC18898c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareDynamicItemView.this.f69111t != null) {
                ShareDynamicItemView.this.f69111t.mo67087f(ShareDynamicItemView.this.f69110s);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$d */
    public class ViewOnClickListenerC18899d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f69121a;

        public ViewOnClickListenerC18899d(final Topic4Newest val$topic) {
            this.f69121a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Bundle bundle = new Bundle();
            bundle.putString("topicId", this.f69121a.getId() + "");
            bundle.putString("uuid", this.f69121a.getUuid() + "");
            bundle.putInt(C37777n.f139418q, this.f69121a.getReadPersonCount());
            bundle.putString("s_readCount", this.f69121a.getS_readcount());
            bundle.putString("bbsid", this.f69121a.getBbsid());
            C8107h.m31046a(ShareDynamicItemView.this.f69060L, TopicReaderFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$e */
    public class ViewOnClickListenerC18900e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PrefixItem.PrefixFolder f69123a;

        public ViewOnClickListenerC18900e(final PrefixItem.PrefixFolder val$finalPrefixFolder) {
            this.f69123a = val$finalPrefixFolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareDynamicItemView.this.m74502q(this.f69123a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$f */
    public class C18901f extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ PrefixItem.PrefixFolder f69125a;

        public C18901f(final PrefixItem.PrefixFolder val$prefixFolder) {
            this.f69125a = val$prefixFolder;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            ShareDynamicItemView.this.m74502q(this.f69125a);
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
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$g */
    public class ViewOnClickListenerC18902g implements View.OnClickListener {
        public ViewOnClickListenerC18902g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C26117w.m106867s(ShareDynamicItemView.this.f69110s.getNote().getNotebookCid())) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ShareDynamicItemView.this.f69111t != null) {
                ShareDynamicItemView.this.f69111t.mo67087f(ShareDynamicItemView.this.f69110s);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$h */
    public class ViewOnClickListenerC18903h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f69128a;

        public ViewOnClickListenerC18903h(final NoteInfo val$noteInfo) {
            this.f69128a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareDynamicItemView.this.getContext().startActivity(C24702w.m101054a(ShareDynamicItemView.this.getContext(), this.f69128a.getCreaterPuid()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$i */
    public class ViewOnClickListenerC18904i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f69130a;

        public ViewOnClickListenerC18904i(final NoteInfo val$noteInfo) {
            this.f69130a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareDynamicItemView.this.getContext().startActivity(C24702w.m101054a(ShareDynamicItemView.this.getContext(), this.f69130a.getCreaterPuid()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$j */
    public class ViewOnClickListenerC18905j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f69132a;

        public ViewOnClickListenerC18905j(final NoteInfo val$noteInfo) {
            this.f69132a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f69132a.getCanClickReadCount() != 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("noteId", this.f69132a.getCid());
            bundle.putInt(C37777n.f139418q, this.f69132a.getReadPersonCount());
            bundle.putString("s_readcount", this.f69132a.getS_readcount());
            C8107h.m31046a(ShareDynamicItemView.this.f69060L, NoteReaderFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$k */
    public class ViewOnClickListenerC18906k implements View.OnClickListener {
        public ViewOnClickListenerC18906k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareDynamicItemView.this.f69111t != null) {
                ShareDynamicItemView.this.f69111t.mo67106y(ShareDynamicItemView.this.f69110s);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$l */
    public class ViewOnClickListenerC18907l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ LastReply f69135a;

        public ViewOnClickListenerC18907l(final LastReply val$lastReply) {
            this.f69135a = val$lastReply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            String str;
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f69135a.getPuid() > 0) {
                str = this.f69135a.getPuid() + "";
            } else {
                str = null;
            }
            ShareDynamicItemView.this.getContext().startActivity(C24702w.m101055b(ShareDynamicItemView.this.getContext(), str, this.f69135a.getUid() + ""));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$m */
    public class ViewOnClickListenerC18908m implements View.OnClickListener {
        public ViewOnClickListenerC18908m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareDynamicItemView.this.f69111t != null) {
                ShareDynamicItemView.this.f69111t.mo67080A(ShareDynamicItemView.this.f69110s);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$n */
    public class ViewOnClickListenerC18909n implements View.OnClickListener {
        public ViewOnClickListenerC18909n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareDynamicItemView.this.f69111t != null) {
                ShareDynamicItemView.this.f69111t.mo67094m(ShareDynamicItemView.this.f69110s);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$o */
    public class ViewOnClickListenerC18910o implements View.OnClickListener {
        public ViewOnClickListenerC18910o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ShareDynamicItemView.this.f69111t != null) {
                ShareDynamicItemView.this.f69111t.mo67107z(ShareDynamicItemView.this.f69110s);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$p */
    public class ViewOnClickListenerC18911p implements View.OnClickListener {
        public ViewOnClickListenerC18911p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareDynamicItemView.this.f69111t != null) {
                ShareDynamicItemView.this.f69111t.mo67088g(ShareDynamicItemView.this.f69110s);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$q */
    public class ViewOnClickListenerC18912q implements View.OnClickListener {
        public ViewOnClickListenerC18912q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareDynamicItemView.this.f69111t != null) {
                ShareDynamicItemView.this.f69111t.mo67105x(ShareDynamicItemView.this.f69110s, v11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$r */
    public class ViewOnClickListenerC18913r implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f69142a;

        public ViewOnClickListenerC18913r(final DynamicDataInfo val$mNoteInfo) {
            this.f69142a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareDynamicItemView.this.f69111t != null) {
                ShareDynamicItemView.this.f69111t.mo67083b(this.f69142a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$s */
    public class ViewOnClickListenerC18914s implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f69144a;

        public ViewOnClickListenerC18914s(final DynamicDataInfo val$mNoteInfo) {
            this.f69144a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C39327a.f143003I) {
                if (C26117w.m106852d(this.f69144a.getNote().getCreaterPuid(), ShareDynamicItemView.this.f69054F)) {
                    if (ShareDynamicItemView.this.f69111t != null) {
                        ShareDynamicItemView.this.f69111t.mo67104w(this.f69144a);
                    }
                } else if (C26117w.m106867s(this.f69144a.getNote().getNotebookCid())) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else if (ShareDynamicItemView.this.f69111t != null) {
                    ShareDynamicItemView.this.f69111t.mo67087f(this.f69144a);
                }
            } else {
                C6518a.m23606k(ShareDynamicItemView.this.f69060L, "此单位不支持查看笔记本").m23623s();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicItemView$t */
    public class ViewOnClickListenerC18915t implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f69146a;

        public ViewOnClickListenerC18915t(final DynamicDataInfo val$mNoteInfo) {
            this.f69146a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareDynamicItemView.this.f69111t != null) {
                ShareDynamicItemView.this.f69111t.mo67087f(this.f69146a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public ShareDynamicItemView(Context context) {
        super(context);
        this.f69112u = false;
        this.f69113v = true;
        this.f69053E = new Handler();
        this.f69056H = "";
        this.f69068S = "";
        this.f69074W0 = false;
        this.f69094g1 = new Handler();
        this.f69096h1 = false;
        this.f69102k1 = new ArrayList<>();
        m74499n(context);
    }

    /* renamed from: u */
    public final void m74505u(int status, int openState, boolean showNotebookName) {
        if (status == 0 || status == 3) {
            if (showNotebookName) {
                this.f69083b1.setVisibility(8);
            }
            this.f69065P0.setText("同步中");
            this.f69063O.setVisibility(8);
            this.f69065P0.setVisibility(0);
            return;
        }
        if (status == 2) {
            if (showNotebookName) {
                this.f69083b1.setVisibility(8);
            }
            this.f69063O.setVisibility(8);
            this.f69065P0.setText("未同步");
            this.f69065P0.setVisibility(0);
            return;
        }
        this.f69065P0.setVisibility(8);
        if (showNotebookName) {
            this.f69083b1.setVisibility(0);
        }
        if (openState == 0 || !(this.f69110s.getNote() == null || this.f69110s.getNote().getParent() == null || this.f69110s.getNote().getParent().getCategory() != 5)) {
            this.f69063O.setVisibility(0);
        }
    }

    private void setLastReplyView(LastReply lastReply) {
        if (lastReply == null) {
            this.f69115x.setVisibility(8);
            this.f69090e1.setVisibility(8);
            return;
        }
        this.f69115x.setVisibility(0);
        this.f69090e1.setVisibility(0);
        this.f69116y.setText(lastReply.getName() + ": ");
        this.f69116y.setOnClickListener(new ViewOnClickListenerC18907l(lastReply));
        if (C26117w.m106867s(lastReply.getContent())) {
            this.f69117z.setText("[图片]");
        } else {
            this.f69117z.setText(SmileUtils.getSmiledText(getContext(), (CharSequence) lastReply.getContent(), true));
        }
        this.f69048A.setText(C22785o0.m91436c(lastReply.getTime(), getContext()));
    }

    /* renamed from: i */
    public void m74494i() {
        this.f69061M.setBackgroundResource(C16970h.m65785g(this.f69060L, C8207R.color.background));
        this.f69087d.setTextColor(C16970h.m65782d(this.f69060L, C8207R.color.ShareDynamicTitleItemColor));
        this.f69108q.setTextColor(C16970h.m65782d(this.f69060L, C8207R.color.ShareDynamicContentItemColor));
        this.f69084c.setTextColor(C16970h.m65782d(this.f69060L, C8207R.color.ShareDynamicTimeItemColor));
        this.f69117z.setTextColor(C16970h.m65782d(this.f69060L, C8207R.color.CommentTextColor2));
        this.f69104m.setBackgroundResource(C16970h.m65785g(this.f69060L, C8207R.color.background));
    }

    /* renamed from: k */
    public final int m74496k(DynamicDataInfo mNoteInfo) {
        if (this.f69102k1 == null) {
            return -1;
        }
        for (int i11 = 0; i11 < this.f69102k1.size(); i11++) {
            DynamicDataInfo dynamicDataInfo = this.f69102k1.get(i11);
            if (dynamicDataInfo.getType() == mNoteInfo.getType()) {
                if (dynamicDataInfo.getType() == 1) {
                    Topic4Newest topic = dynamicDataInfo.getTopic();
                    Topic4Newest topic2 = mNoteInfo.getTopic();
                    if (topic != null && topic2 != null && topic.getId() == topic2.getId()) {
                        return i11;
                    }
                } else if (dynamicDataInfo.getType() == 2) {
                    NoteInfo note = dynamicDataInfo.getNote();
                    NoteInfo note2 = mNoteInfo.getNote();
                    if (note != null && note2 != null && C26117w.m106852d(note.getCid(), note2.getCid())) {
                        return i11;
                    }
                } else if (dynamicDataInfo.getType() == 5) {
                    NoteBook notebook = dynamicDataInfo.getNotebook();
                    NoteBook notebook2 = mNoteInfo.getNotebook();
                    if (notebook != null && notebook2 != null && C26117w.m106852d(notebook.getCid(), notebook2.getCid())) {
                        return i11;
                    }
                } else {
                    continue;
                }
            }
        }
        return -1;
    }

    /* renamed from: l */
    public final int m74497l(List<Attachment> attachments) {
        Object obj = this.f69060L;
        String strMo31697D5 = null;
        InterfaceC10884f interfaceC10884f = obj instanceof InterfaceC10884f ? (InterfaceC10884f) obj : null;
        if (interfaceC10884f != null) {
            strMo31697D5 = interfaceC10884f.mo31697D5();
            if (strMo31697D5.contains(",")) {
                strMo31697D5 = strMo31697D5.split(",")[0];
            }
        }
        int i11 = -1;
        if (attachments != null && !attachments.isEmpty()) {
            for (int i12 = 0; i12 < attachments.size(); i12++) {
                Attachment attachment = attachments.get(i12);
                if (attachment != null && attachment.getAttachmentType() > 0) {
                    if (!C26117w.m106867s(strMo31697D5)) {
                        String strM31747b = C8280a.m31747b(attachment);
                        if (C26117w.m106867s(strM31747b) || !strM31747b.contains(strMo31697D5)) {
                            i11 = 0;
                        }
                    }
                    return i12;
                }
            }
        }
        return i11;
    }

    /* renamed from: m */
    public final void m74498m(String content, TextView tvContent, PrefixItem.PrefixFolder prefixFolder, DynamicDataInfo dataInfo) {
        if (content == null || C26117w.m106867s(content.toString())) {
            tvContent.setVisibility(8);
            return;
        }
        tvContent.setVisibility(0);
        CharSequence charSequenceM91474a = C22796u.m91474a(this.f69060L, content);
        if (prefixFolder != null) {
            try {
                if (!C26117w.m106867s(prefixFolder.folderName)) {
                    int iIndexOf = content.indexOf(prefixFolder.folderName);
                    if (iIndexOf < 0) {
                        return;
                    }
                    SpannableString spannableString = new SpannableString(charSequenceM91474a);
                    spannableString.setSpan(new C18901f(prefixFolder), iIndexOf, prefixFolder.folderName.length() + iIndexOf, 33);
                    tvContent.setMovementMethod(LinkMovementMethod.getInstance());
                    tvContent.setText(spannableString);
                    return;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        tvContent.setText(content);
    }

    /* renamed from: n */
    public final void m74499n(Context context) {
        this.f69060L = context;
        this.f69066Q = AccountManager.m97946E().m97969F().getPuid();
        this.f69067R = AccountManager.m97946E().m97969F().getUid();
        this.f69050C = C24207u.m98746M(getContext());
        this.f69076Y0 = C17337i.m67293t(this.f69060L);
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_share_dynamic_new, this);
        this.f69104m = (CircleImageView) findViewById(C8207R.id.ivAvatar);
        this.f69105n = (CircleImageView) findViewById(C8207R.id.ga_avatar);
        this.f69082b0 = findViewById(C8207R.id.rl_icon);
        View viewFindViewById = findViewById(C8207R.id.cover);
        this.f69075X0 = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f69100j1 = findViewById(C8207R.id.rlCheckContainer);
        this.f69098i1 = (CheckBox) findViewById(C8207R.id.cb_selected);
        this.f69106o = (ImageView) findViewById(C8207R.id.ivAttention);
        this.f69107p = (TextView) findViewById(C8207R.id.iv_icon);
        this.f69052D = (ImageView) findViewById(C8207R.id.ivDown);
        this.f69049B = (TextView) findViewById(C8207R.id.tvAddFriend);
        this.f69085c0 = findViewById(C8207R.id.rl_right);
        this.f69071V = (TextView) findViewById(C8207R.id.tvRecommend);
        this.f69078a = (TextView) findViewById(C8207R.id.tv_creator);
        this.f69081b = (TextView) findViewById(C8207R.id.tv_creator2);
        this.f69084c = (TextView) findViewById(C8207R.id.tv_time);
        this.f69087d = (TextView) findViewById(C8207R.id.tv_note_title);
        this.f69108q = (TextView) findViewById(C8207R.id.tv_note_content);
        this.f69080a1 = (TextView) findViewById(C8207R.id.tv_Folder);
        this.f69077Z0 = findViewById(C8207R.id.rlContent);
        this.f69089e = (ImageView) findViewById(C8207R.id.ivPraise);
        this.f69091f = (TextView) findViewById(C8207R.id.tvPraise);
        this.f69095h = (TextView) findViewById(C8207R.id.tvReply);
        this.f69101k = (TextView) findViewById(C8207R.id.tv_notebook);
        this.f69103l = (DynamicItemImageAndVideoLayout) findViewById(C8207R.id.vg_images);
        this.f69114w = (AttachmentViewLayout) C6783l.m24761k(this, C8207R.id.view_forward_info);
        this.f69051C0 = (TextView) findViewById(C8207R.id.tvReadCount);
        this.f69092f1 = (ImageView) findViewById(C8207R.id.iv_private);
        this.f69070U = (RelativeLayout) C6783l.m24761k(this, C8207R.id.ll_bottom);
        this.f69073W = findViewById(C8207R.id.ll_unit);
        this.f69093g = (ViewGroup) findViewById(C8207R.id.rlPraise);
        this.f69097i = (ViewGroup) findViewById(C8207R.id.rlReply);
        this.f69099j = (ViewGroup) findViewById(C8207R.id.rlShare);
        this.f69115x = findViewById(C8207R.id.llComment);
        this.f69116y = (TextView) findViewById(C8207R.id.tvCommentName);
        this.f69117z = (TextView) findViewById(C8207R.id.tvComment);
        this.f69048A = (TextView) findViewById(C8207R.id.tvCommentTime);
        this.f69090e1 = findViewById(C8207R.id.bottomLine);
        this.f69109r = (StatisUserDataView) findViewById(C8207R.id.userFlower);
        this.f69057I = findViewById(C8207R.id.llRight);
        this.f69086c1 = findViewById(C8207R.id.view);
        this.f69058J = (TextView) findViewById(C8207R.id.tv_Note_Topic);
        this.f69083b1 = findViewById(C8207R.id.ll_Note_Topic);
        this.f69059K = (TextView) findViewById(C8207R.id.tvPrivateNote);
        this.f69061M = findViewById(C8207R.id.container);
        this.f69062N = findViewById(C8207R.id.content_view);
        TextView textView = (TextView) findViewById(C8207R.id.tvUploading);
        this.f69065P0 = textView;
        textView.setVisibility(8);
        this.f69057I.setVisibility(8);
        this.f69086c1.setVisibility(8);
        this.f69054F = AccountManager.m97946E().m97969F().getPuid();
        this.f69055G = AccountManager.m97946E().m97969F().getUid();
        this.f69063O = (LinearLayout) findViewById(C8207R.id.iv_icon_private);
        this.f69064P = (LinearLayout) findViewById(C8207R.id.ll_buttom_rlayout);
        this.f69069T = (TextView) findViewById(C8207R.id.tv_unit);
        this.f69079a0 = findViewById(C8207R.id.viewline1);
        m74494i();
    }

    /* renamed from: q */
    public final void m74502q(PrefixItem.PrefixFolder prefixFolder) {
        C14125v.m54301p(this.f69060L, prefixFolder.circleId, (int) prefixFolder.folderId, prefixFolder.folderName, null);
    }

    /* renamed from: s */
    public final void m74503s() {
        this.f69100j1.setOnClickListener(new ViewOnClickListenerC18906k());
        this.f69093g.setOnClickListener(new ViewOnClickListenerC18908m());
        this.f69097i.setOnClickListener(new ViewOnClickListenerC18909n());
        this.f69099j.setOnClickListener(new ViewOnClickListenerC18910o());
        this.f69115x.setOnClickListener(new ViewOnClickListenerC18911p());
        this.f69052D.setOnClickListener(new ViewOnClickListenerC18912q());
    }

    public void setChoiceModel(boolean choiceModel) {
        this.f69096h1 = choiceModel;
    }

    public void setContentItemListener(C17328d contentItemListener) {
        this.f69111t = contentItemListener;
    }

    public void setDynamicDataInfo(final DynamicDataInfo mNoteInfo) throws Resources.NotFoundException {
        this.f69110s = mNoteInfo;
        int type = mNoteInfo.getType();
        int isRecom = mNoteInfo.getIsRecom();
        int recommend = mNoteInfo.getRecommend();
        this.f69106o.setVisibility(8);
        this.f69052D.setVisibility(0);
        this.f69059K.setVisibility(8);
        this.f69097i.setVisibility(0);
        this.f69093g.setVisibility(0);
        this.f69107p.setVisibility(8);
        this.f69101k.setVisibility(8);
        this.f69069T.setVisibility(8);
        this.f69049B.setVisibility(8);
        this.f69071V.setVisibility(8);
        this.f69071V.setText(C8207R.string.btn_Recommend_text);
        this.f69064P.setVisibility(0);
        this.f69073W.setVisibility(0);
        this.f69082b0.setVisibility(0);
        this.f69114w.setVisibility(0);
        this.f69114w.setCurrentId(null);
        this.f69114w.setFrom(-1);
        this.f69084c.setVisibility(0);
        this.f69069T.setVisibility(8);
        this.f69077Z0.setVisibility(0);
        this.f69080a1.setOnClickListener(null);
        this.f69051C0.setVisibility(8);
        this.f69049B.setText(this.f69060L.getString(C8207R.string.pcenter_contents_addFocus));
        this.f69088d1 = false;
        if (m74496k(mNoteInfo) < 0) {
            this.f69098i1.setChecked(false);
        } else {
            this.f69098i1.setChecked(true);
        }
        if (this.f69096h1) {
            this.f69100j1.setVisibility(0);
        } else {
            this.f69100j1.setVisibility(8);
        }
        if (type == 1) {
            this.f69057I.setVisibility(8);
            this.f69086c1.setVisibility(0);
            this.f69107p.setVisibility(8);
            this.f69063O.setVisibility(8);
            Topic4Newest topic = mNoteInfo.getTopic();
            topic.addDataTrackToAttachemt();
            if (isRecom != 1) {
                this.f69107p.setVisibility(8);
                this.f69107p.setText("小组");
            }
            Group4Newest circle = mNoteInfo.getCircle();
            if (circle != null) {
                if (circle.getAttention() == 0) {
                    this.f69049B.setVisibility(8);
                    this.f69106o.setVisibility(8);
                    this.f69049B.setOnClickListener(new ViewOnClickListenerC18913r(mNoteInfo));
                } else if (circle.getAttention() == 1) {
                    this.f69106o.setVisibility(8);
                    this.f69049B.setVisibility(8);
                }
            }
            m74506v(topic, mNoteInfo.getCircle(), false);
            if (C26117w.m106852d(this.f69068S, "10")) {
                this.f69052D.setVisibility(0);
            }
            if (recommend == 1 && !C26117w.m106852d(this.f69068S, "10")) {
                if (this.f69050C.m98822j0(topic.getCreate_puid())) {
                    this.f69071V.setVisibility(8);
                } else {
                    this.f69071V.setVisibility(0);
                }
                this.f69057I.setVisibility(8);
                this.f69086c1.setVisibility(0);
            }
        } else if (type == 2) {
            NoteInfo note = mNoteInfo.getNote();
            m74504t(note, false);
            if (C26117w.m106852d(note.getCreaterPuid(), this.f69054F)) {
                this.f69052D.setVisibility(8);
                if (C26117w.m106852d(this.f69068S, "10")) {
                    this.f69057I.setVisibility(8);
                    this.f69086c1.setVisibility(0);
                } else {
                    this.f69057I.setVisibility(0);
                    this.f69086c1.setVisibility(8);
                }
                this.f69074W0 = true;
                this.f69083b1.setVisibility(0);
                this.f69107p.setVisibility(8);
                if (note.getParent() == null || note.getParent().getCategory() != 5) {
                    this.f69092f1.setImageResource(C8207R.drawable.ic_private_dynamic);
                    this.f69058J.setText(C26117w.m106867s(note.getNotebookCid()) ? "根目录" : note.getNotebookName());
                    if (note.getOpenedState() == 0) {
                        this.f69063O.setVisibility(0);
                        this.f69088d1 = true;
                    } else if (note.getOpenedState() == 2) {
                        this.f69063O.setVisibility(8);
                    } else {
                        this.f69063O.setVisibility(8);
                    }
                } else {
                    this.f69063O.setVisibility(0);
                    this.f69092f1.setImageResource(C8207R.drawable.ic_dynamic_subject_right);
                    this.f69058J.setText(C26117w.m106867s(note.getParent().getCid()) ? "根目录" : note.getParent().getName());
                }
            } else {
                this.f69049B.setVisibility(8);
                this.f69052D.setVisibility(8);
                if (C26117w.m106852d(this.f69068S, "10")) {
                    this.f69057I.setVisibility(8);
                    this.f69086c1.setVisibility(0);
                    if (!C26117w.m106852d(note.getCreaterPuid(), this.f69066Q)) {
                        this.f69052D.setVisibility(0);
                    }
                    String schoolname = note.getSchoolname();
                    if (!C26117w.m106867s(schoolname) && !C26117w.m106852d(schoolname, "超星集团")) {
                        this.f69069T.setVisibility(8);
                        this.f69069T.setText(schoolname);
                    }
                } else {
                    this.f69057I.setVisibility(0);
                    this.f69086c1.setVisibility(8);
                }
                if (note.getParent() == null || note.getParent().getCategory() != 5) {
                    this.f69063O.setVisibility(8);
                    this.f69083b1.setVisibility(0);
                    this.f69074W0 = true;
                    this.f69058J.setText(C26117w.m106867s(note.getNotebookName()) ? "" : note.getNotebookName());
                } else {
                    this.f69083b1.setVisibility(0);
                    this.f69063O.setVisibility(0);
                    this.f69092f1.setImageResource(C8207R.drawable.ic_dynamic_subject_right);
                    this.f69058J.setText(C26117w.m106867s(note.getParent().getCid()) ? "根目录" : note.getParent().getName());
                }
            }
            this.f69083b1.setOnClickListener(new ViewOnClickListenerC18914s(mNoteInfo));
            if (recommend == 1 && !C26117w.m106852d(this.f69068S, "10")) {
                this.f69071V.setVisibility(0);
                this.f69057I.setVisibility(8);
                this.f69086c1.setVisibility(0);
            }
        }
        if (type == 1 || type == 2) {
            this.f69106o.setVisibility(8);
            if (this.f69112u) {
                this.f69101k.setVisibility(8);
            } else {
                this.f69101k.setOnClickListener(new ViewOnClickListenerC18915t(mNoteInfo));
            }
        }
        if (C26117w.m106852d(this.f69068S, "12")) {
            this.f69073W.setVisibility(8);
            if (type != 2) {
                this.f69074W0 = false;
                this.f69083b1.setVisibility(8);
            } else if (C26117w.m106867s(this.f69058J.getText().toString())) {
                this.f69083b1.setVisibility(8);
                this.f69074W0 = false;
            } else {
                this.f69083b1.setVisibility(0);
                this.f69074W0 = true;
            }
            this.f69071V.setVisibility(8);
        }
        if (type == 2) {
            int iM33463e = C8725h3.m33459d().m33463e(mNoteInfo.getNote().getCid());
            if (iM33463e == -1) {
                m74507w(mNoteInfo, this.f69074W0);
            } else {
                m74505u(iM33463e, mNoteInfo.getNote().getOpenedState(), this.f69074W0);
            }
        }
        m74503s();
    }

    public void setFromHomeDynamic(boolean fromHomeDynamic) {
        this.f69113v = fromHomeDynamic;
    }

    public void setFromNoteBook(boolean fromNoteBook) {
        this.f69112u = fromNoteBook;
    }

    public void setListSelected(ArrayList<DynamicDataInfo> listSelected) {
        this.f69102k1 = listSelected;
    }

    public void setPaddingLeft(int paddingLeft) {
        View view = this.f69062N;
        view.setPadding(paddingLeft, view.getPaddingTop(), this.f69062N.getPaddingRight(), this.f69062N.getPaddingBottom());
    }

    public void setPaddingRight(int paddingRight) {
        View view = this.f69062N;
        view.setPadding(view.getPaddingLeft(), this.f69062N.getPaddingTop(), paddingRight, this.f69062N.getPaddingBottom());
    }

    public void setTag(String tag) {
        this.f69056H = tag;
    }

    public void setTitle_type(String title_type) {
        this.f69068S = title_type;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void showUploadingSign(C32603a0 uploadNoteEvent) throws Resources.NotFoundException {
        if (this.f69072V0 && this.f69110s.getType() == 2 && C26117w.m106852d(this.f69110s.getNote().getCid(), uploadNoteEvent.m132543a())) {
            setDynamicDataInfo(this.f69110s);
        }
    }

    /* renamed from: t */
    public final void m74504t(NoteInfo noteInfo, boolean z11) throws Resources.NotFoundException {
        Resources resources;
        int i11;
        this.f69104m.setVisibility(0);
        this.f69105n.setVisibility(8);
        this.f69081b.setVisibility(8);
        this.f69078a.setVisibility(0);
        this.f69078a.setMaxEms(6);
        this.f69106o.setImageResource(C8207R.drawable.icon_attention_avatars);
        if (!C26117w.m106867s(this.f69056H) && (this.f69056H.equals(UserFlowerDetailDialog.f77516A) || this.f69056H.equals("note") || this.f69056H.equals("topic"))) {
            this.f69057I.setVisibility(0);
            this.f69086c1.setVisibility(8);
            this.f69107p.setVisibility(8);
            this.f69052D.setVisibility(8);
            this.f69106o.setVisibility(8);
            this.f69058J.setText(noteInfo.getNotebookName());
            this.f69083b1.setOnClickListener(new ViewOnClickListenerC18902g());
        }
        ArrayList<NoteImage> imgs = noteInfo.getImgs();
        ArrayList<Attachment> attachment = noteInfo.getAttachment();
        if (attachment != null) {
            attachment = new ArrayList<>(attachment);
        }
        if (noteInfo.getTag() != null) {
            try {
                this.f69103l.setTagType(new JSONObject(noteInfo.getTag()).optInt("type"));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        } else {
            this.f69103l.setTagType(0);
        }
        this.f69103l.m74131l(imgs, noteInfo.getImgs_size(), attachment);
        if ((imgs == null || imgs.isEmpty()) && (attachment == null || attachment.isEmpty())) {
            this.f69087d.setMaxLines(3);
            this.f69108q.setMaxLines(5);
        } else {
            this.f69087d.setMaxLines(2);
            this.f69108q.setMaxLines(3);
        }
        this.f69078a.setText(noteInfo.getCreaterName());
        this.f69078a.setOnClickListener(new ViewOnClickListenerC18903h(noteInfo));
        this.f69084c.setText(C22785o0.m91435b(noteInfo.getUpdateTime()));
        this.f69104m.setOnClickListener(new ViewOnClickListenerC18904i(noteInfo));
        if (noteInfo.getFlowerData() != null) {
            Account account = new Account();
            account.setUid(noteInfo.getCreaterId());
            account.setName(noteInfo.getCreaterName());
            account.setPuid(noteInfo.getFlowerData().getPuid());
            account.setSex(-1);
            this.f69109r.m83335l(noteInfo.getFlowerData().getCount(), account, z11 ? 1 : 0);
            this.f69109r.setVisibility(0);
        } else {
            this.f69109r.setVisibility(8);
        }
        if (C26117w.m106852d(noteInfo.getCreaterPuid() + "", this.f69066Q) && noteInfo.isShowReadCount()) {
            this.f69051C0.setVisibility(0);
            this.f69051C0.setText(getResources().getString(C8207R.string.topiclist_code_Read) + noteInfo.getS_readcount());
            TextView textView = this.f69051C0;
            if (noteInfo.getCanClickReadCount() == 1) {
                resources = this.f69060L.getResources();
                i11 = C8207R.color.chaoxing_blue;
            } else {
                resources = this.f69060L.getResources();
                i11 = C25727R.color.color_999999;
            }
            textView.setTextColor(resources.getColor(i11));
            this.f69051C0.setOnClickListener(new ViewOnClickListenerC18905j(noteInfo));
        } else {
            this.f69051C0.setVisibility(8);
            this.f69051C0.setOnClickListener(null);
        }
        m74501p(noteInfo.getCreaterPic());
        String content = noteInfo.getContent();
        String title = noteInfo.getTitle();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f69077Z0.getLayoutParams();
        if (C26117w.m106865q(title)) {
            this.f69087d.setVisibility(8);
            layoutParams.topMargin = 0;
        } else {
            this.f69087d.setVisibility(0);
            layoutParams.topMargin = (int) C6514d.m23592a(this.f69060L, 10.0f);
            C22796u.m91480g(this.f69087d, title);
        }
        if (TextUtils.isEmpty(content)) {
            this.f69108q.setVisibility(8);
            this.f69077Z0.setVisibility(8);
        } else {
            this.f69108q.setVisibility(0);
            this.f69080a1.setVisibility(8);
            String strM74493r = m74493r(content);
            if (C26117w.m106867s(strM74493r)) {
                this.f69108q.setVisibility(8);
                this.f69077Z0.setVisibility(8);
            } else {
                C22796u.m91480g(this.f69108q, strM74493r);
            }
        }
        if (attachment == null || attachment.isEmpty()) {
            this.f69114w.setVisibility(8);
        } else {
            boolean z12 = !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), noteInfo.getCreaterPuid());
            this.f69114w.setCurrentId(noteInfo.getCid());
            this.f69114w.setFrom(C10883e.f36851e);
            this.f69114w.setVisibility(0);
            if (C26117w.m106852d(noteInfo.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                C17351f.m67364B(attachment.get(0));
            }
            this.f69114w.m31948n(attachment, 0);
            C17351f.m67375k(this.f69114w, z12);
        }
        setLastReplyView(noteInfo.getLastReply());
        if (noteInfo.getIsPraise() == 0) {
            this.f69089e.setImageResource(C8207R.drawable.dynamic_prise);
        } else {
            this.f69089e.setImageResource(C8207R.drawable.dynamic_prised);
        }
        if (noteInfo.isShowPraiseCount2()) {
            this.f69091f.setText(noteInfo.getShowSpraisecount());
        } else {
            this.f69091f.setText(C8207R.string.topic_like);
        }
        if (noteInfo.isShowReplyCount()) {
            this.f69095h.setText(noteInfo.getS_replycount());
        } else {
            this.f69095h.setText(C8207R.string.topic_review);
        }
        Drawable drawable = getResources().getDrawable(C8207R.drawable.dynamic_down_arrow_ss);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        this.f69101k.setCompoundDrawables(null, null, drawable, null);
        this.f69101k.setText(noteInfo.getNotebookName());
        this.f69109r.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00f3  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m74506v(final Topic4Newest topic, Group4Newest group, boolean isMyFriend) {
        PrefixItem.PrefixFolder prefixFolder;
        String str;
        int iM74497l;
        this.f69104m.setVisibility(8);
        this.f69105n.setVisibility(0);
        this.f69081b.setVisibility(0);
        this.f69078a.setVisibility(8);
        this.f69052D.setVisibility(8);
        this.f69106o.setVisibility(8);
        List<TopicImage> content_imgs = topic.getContent_imgs();
        List<Attachment> attachment = topic.getAttachment();
        if (attachment != null) {
            attachment = new ArrayList(attachment);
        }
        this.f69103l.m74131l(content_imgs, topic.getContent_imgs_size(), attachment);
        if ((content_imgs == null || content_imgs.isEmpty()) && (attachment == null || attachment.isEmpty())) {
            this.f69087d.setMaxLines(3);
            this.f69108q.setMaxLines(5);
            this.f69080a1.setMaxLines(5);
        } else {
            this.f69087d.setMaxLines(2);
            this.f69108q.setMaxLines(3);
            this.f69080a1.setMaxLines(3);
        }
        if (group != null) {
            this.f69101k.setText(group.getName());
        }
        this.f69101k.setVisibility(0);
        this.f69081b.setText(topic.getCreaterName());
        this.f69081b.setOnClickListener(new ViewOnClickListenerC18897b(topic));
        this.f69084c.setText(C22785o0.m91435b(topic.getUpdate_time()));
        this.f69105n.setOnClickListener(new ViewOnClickListenerC18898c());
        if (!C26117w.m106852d(topic.getCreaterId() + "", this.f69067R)) {
            if (C26117w.m106852d(topic.getCreate_puid() + "", this.f69066Q) && topic.isShowReadCount()) {
                this.f69051C0.setVisibility(0);
                this.f69051C0.setText(getResources().getString(C8207R.string.topiclist_code_Read) + topic.getS_readCount2());
                if (topic.getCanClickReadCount() == 1) {
                    this.f69051C0.setOnClickListener(new ViewOnClickListenerC18899d(topic));
                } else {
                    this.f69051C0.setOnClickListener(null);
                }
            } else {
                this.f69051C0.setVisibility(8);
                this.f69051C0.setOnClickListener(null);
            }
        }
        this.f69109r.setVisibility(8);
        if (group != null) {
            m74500o(group);
        }
        String strM74493r = m74493r(topic.getContent());
        String title = topic.getTitle();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f69077Z0.getLayoutParams();
        if (C26117w.m106865q(title)) {
            this.f69087d.setVisibility(8);
            layoutParams.topMargin = 0;
        } else {
            this.f69087d.setVisibility(0);
            layoutParams.topMargin = (int) C6514d.m23592a(this.f69060L, 10.0f);
            C22796u.m91480g(this.f69087d, title);
        }
        List<PrefixItem> prefix = topic.getPrefix();
        if (prefix == null || prefix.isEmpty() || prefix.get(0) == null || prefix.get(0).getPrefixType() != 1) {
            prefixFolder = null;
            str = null;
        } else {
            prefixFolder = prefix.get(0).getPrefixFolder();
            str = prefixFolder.folderName;
        }
        if ((prefix == null || prefix.isEmpty()) && C26117w.m106867s(strM74493r)) {
            this.f69077Z0.setVisibility(8);
        } else {
            this.f69077Z0.setVisibility(0);
            if (C26117w.m106867s(str)) {
                this.f69080a1.setVisibility(8);
            } else {
                this.f69080a1.setVisibility(0);
                this.f69080a1.setText(str);
                this.f69080a1.setOnClickListener(new ViewOnClickListenerC18900e(prefixFolder));
            }
            if (TextUtils.isEmpty(strM74493r)) {
                this.f69108q.setVisibility(8);
                try {
                    if (!C26117w.m106867s(str) && str != null) {
                        this.f69108q.setVisibility(0);
                        SpannableString spannableString = new SpannableString(str);
                        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#ffffffff")), 0, str.length(), 33);
                        this.f69108q.setText(spannableString);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } else {
                this.f69108q.setVisibility(0);
                try {
                    if (C26117w.m106867s(str) || str == null) {
                        this.f69108q.setText(strM74493r);
                    } else {
                        SpannableString spannableString2 = new SpannableString(str + strM74493r);
                        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#ffffffff")), 0, str.length(), 33);
                        this.f69108q.setText(spannableString2);
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
        }
        if (attachment == null || attachment.isEmpty() || (iM74497l = m74497l(attachment)) < 0) {
            this.f69114w.setVisibility(8);
        } else {
            boolean z11 = !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), topic.getCreate_puid());
            this.f69114w.setCurrentId(String.valueOf(topic.getId()));
            this.f69114w.setVisibility(0);
            if (C26117w.m106852d(topic.getCreate_puid(), AccountManager.m97946E().m97969F().getPuid())) {
                C17351f.m67364B(attachment.get(iM74497l));
            }
            this.f69114w.m31948n(attachment, iM74497l);
            C17351f.m67375k(this.f69114w, z11);
        }
        setLastReplyView(topic.getLastReply());
        if (topic.getIsPraise() == 0) {
            this.f69089e.setImageResource(C8207R.drawable.dynamic_prise);
        } else {
            this.f69089e.setImageResource(C8207R.drawable.dynamic_prised);
        }
        if (topic.isShowPraiseCount()) {
            this.f69091f.setText(topic.getS_praiseCount2());
        } else {
            this.f69091f.setText(C8207R.string.topic_like);
        }
        if (topic.isShowReplyCount()) {
            this.f69095h.setText(topic.getS_replyCount2());
        } else {
            this.f69095h.setText(C8207R.string.topic_review);
        }
        this.f69101k.setCompoundDrawables(null, null, null, null);
        this.f69101k.setText(topic.getCircleName());
        this.f69109r.setVisibility(8);
    }

    /* renamed from: r */
    public static String m74493r(String str) {
        if (C26117w.m106867s(str)) {
            return "";
        }
        String strTrim = Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(str).replaceAll("\n").trim();
        if (C26117w.m106867s(strTrim)) {
            return "";
        }
        return strTrim;
    }

    /* renamed from: j */
    public final void m74495j(TextView textView) {
        try {
            SpannableString spannableString = new SpannableString(textView.getText());
            spannableString.setSpan(null, 0, 0, 33);
            textView.setMovementMethod(null);
            textView.setText(spannableString);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: o */
    public final void m74500o(Group4Newest group) {
        C26119y.m106942q(getContext(), group.getLogo(), this.f69105n, C25727R.drawable.icon_user_head_portrait);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f69072V0 = true;
        EventBus.getDefault().register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f69072V0 = false;
        EventBus.getDefault().unregister(this);
    }

    /* renamed from: p */
    public final void m74501p(String imageUrl) {
        C26119y.m106942q(getContext(), imageUrl, this.f69104m, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: w */
    public final void m74507w(DynamicDataInfo dynamicDataInfo, boolean showNotebookName) {
        int openedState = dynamicDataInfo.getNote().getOpenedState();
        if (C26117w.m106852d(dynamicDataInfo.getNote().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            f69047l1.execute(new RunnableC18896a(dynamicDataInfo, showNotebookName, openedState));
            return;
        }
        this.f69065P0.setVisibility(8);
        if (showNotebookName) {
            this.f69083b1.setVisibility(0);
        }
        if (openedState == 0) {
            this.f69063O.setVisibility(0);
        }
    }

    public ShareDynamicItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f69112u = false;
        this.f69113v = true;
        this.f69053E = new Handler();
        this.f69056H = "";
        this.f69068S = "";
        this.f69074W0 = false;
        this.f69094g1 = new Handler();
        this.f69096h1 = false;
        this.f69102k1 = new ArrayList<>();
        m74499n(context);
    }
}
