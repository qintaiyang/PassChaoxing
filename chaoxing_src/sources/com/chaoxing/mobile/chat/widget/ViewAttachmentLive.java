package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttCourseInfo;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.chat.manager.C8784t2;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.LargeCourseMessageActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.group.widget.BadgeView;
import com.chaoxing.mobile.live.C16622e;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.live.InterfaceC16603a3;
import com.chaoxing.mobile.live.LiveException;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.rklive.C21727k1;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p1063wv.C41243d;
import p514df.C32580v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentLive extends ViewAttachment implements InterfaceC16603a3 {

    /* renamed from: h */
    public Context f34354h;

    /* renamed from: i */
    public LayoutInflater f34355i;

    /* renamed from: j */
    public View f34356j;

    /* renamed from: k */
    public ViewGroup f34357k;

    /* renamed from: l */
    public ImageView f34358l;

    /* renamed from: m */
    public TextView f34359m;

    /* renamed from: n */
    public TextView f34360n;

    /* renamed from: o */
    public BadgeView f34361o;

    /* renamed from: p */
    public View f34362p;

    /* renamed from: q */
    public TextView f34363q;

    /* renamed from: r */
    public TextView f34364r;

    /* renamed from: s */
    public TextView f34365s;

    /* renamed from: t */
    public C8784t2 f34366t;

    /* renamed from: u */
    public AttChatCourse f34367u;

    /* renamed from: v */
    public boolean f34368v;

    /* renamed from: w */
    public LiveStatus f34369w;

    /* renamed from: x */
    public View f34370x;

    /* renamed from: y */
    public RelativeLayout f34371y;

    /* renamed from: z */
    public boolean f34372z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentLive$a */
    public class ViewOnClickListenerC10187a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttChatCourse f34373a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentLive$a$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentLive$a$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentLive$a$c */
        public class c implements DialogInterface.OnClickListener {
            public c() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentLive$a$d */
        public class d implements DialogInterface.OnClickListener {
            public d() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentLive$a$e */
        public class e implements DialogInterface.OnClickListener {
            public e() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        public ViewOnClickListenerC10187a(final AttChatCourse val$attChatCourse) {
            this.f34373a = val$attChatCourse;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String strM107913D;
            LiveParams liveParams;
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ViewAttachmentLive.this.f34369w == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            HashMap description = this.f34373a.getDescription();
            if (description != null && (strM107913D = C41243d.m166798a().m107913D(description)) != null) {
                String m3u8Url = null;
                if (C16689r1.m64771c()) {
                    if (ViewAttachmentLive.this.f34369w.getLivestatus() == 4) {
                        C16689r1.m64774f(ViewAttachmentLive.this.f34354h);
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    if (C16689r1.m64770b() == 1) {
                        LiveParams liveParams2 = (LiveParams) this.f34373a.getLiveParams(LiveParams.class);
                        if (liveParams2 == null) {
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                        if (liveParams2.equals(C16622e.m64612a().m64616c().getLiveParams())) {
                            CustomerDialog customerDialog = new CustomerDialog(ViewAttachmentLive.this.getContext());
                            customerDialog.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new a());
                            customerDialog.show();
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                        try {
                            C16622e.m64612a().m64616c().m63987C(liveParams2, this.f34373a.getSubTitle());
                        } catch (LiveException e11) {
                            C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
                        }
                    } else {
                        C16689r1.m64774f(ViewAttachmentLive.this.f34354h);
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                } else {
                    if (ViewAttachmentLive.this.f34369w.getIsDelete() == 1) {
                        ViewAttachmentLive.this.m38913r();
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    if (ViewAttachmentLive.this.f34369w.getLivestatus() == 4) {
                        if (ViewAttachmentLive.this.f34369w.getIfreview() == 1) {
                            CustomerDialog customerDialog2 = new CustomerDialog(ViewAttachmentLive.this.getContext());
                            customerDialog2.m24879v("此直播不支持回看").m24869N(C7649b.f24733I, new b());
                            customerDialog2.show();
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                        if (ViewAttachmentLive.this.f34369w.getReviewCount() == 1) {
                            if (this.f34373a.getLiveParams(LiveParams.class) != null && ((LiveParams) this.f34373a.getLiveParams(LiveParams.class)).getDownUrl() != null) {
                                m3u8Url = ((LiveParams) this.f34373a.getLiveParams(LiveParams.class)).getDownUrl().getM3u8Url();
                            }
                            if (C26117w.m106865q(m3u8Url)) {
                                CustomerDialog customerDialog3 = new CustomerDialog(ViewAttachmentLive.this.f34354h);
                                customerDialog3.m24879v("此直播不支持回看").m24869N(C7649b.f24733I, new c());
                                customerDialog3.show();
                                NBSActionInstrumentation.onClickEventExit();
                                return;
                            }
                            try {
                                liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strM107913D).toString(), LiveParams.class);
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                            if (liveParams == null) {
                                NBSActionInstrumentation.onClickEventExit();
                                return;
                            }
                            if (liveParams.getIsYunShi() == 1) {
                                C21727k1.m86033i(ViewAttachmentLive.this.f34354h, liveParams, this.f34373a.getSubTitle());
                            } else {
                                C16651j3.m64717k(ViewAttachmentLive.this.f34354h, strM107913D, this.f34373a.getSubTitle());
                            }
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                        LiveParams liveParams3 = (LiveParams) this.f34373a.getLiveParams(LiveParams.class);
                        if (liveParams3 != null) {
                            String strM87096i5 = C21883s.m87096i5(liveParams3.getStreamName());
                            WebViewerParams webViewerParams = new WebViewerParams();
                            webViewerParams.setUrl(strM87096i5);
                            webViewerParams.setToolbarType(this.f34373a.getToolbarType());
                            Intent intent = new Intent(ViewAttachmentLive.this.f34354h, (Class<?>) WebAppCommonViewer.class);
                            intent.putExtra("webViewerParams", webViewerParams);
                            intent.putExtra(C10883e.f36843a, C10883e.f36879s);
                            ViewAttachmentLive.this.getContext().startActivity(intent);
                        }
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    LiveParams liveParams4 = (LiveParams) this.f34373a.getLiveParams(LiveParams.class);
                    if (liveParams4 != null && liveParams4.getLivestatus() != 0 && liveParams4.getModeType() == 1) {
                        if (C26117w.m106852d(liveParams4.getPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                            CustomerDialog customerDialog4 = new CustomerDialog(ViewAttachmentLive.this.getContext());
                            customerDialog4.m24879v("你正在其他设备开启直播");
                            customerDialog4.m24869N(C7649b.f24733I, new d());
                            customerDialog4.show();
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                    }
                    if (ViewAttachmentLive.this.f34369w.getLivestatus() == 1) {
                        if (C26117w.m106852d(liveParams4.getPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                            CustomerDialog customerDialog5 = new CustomerDialog(ViewAttachmentLive.this.getContext());
                            customerDialog5.m24879v("你正在其他设备开启直播");
                            customerDialog5.m24869N(C7649b.f24733I, new e());
                            customerDialog5.show();
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                    }
                    if (ViewAttachmentLive.this.getContext() instanceof ChattingActivity) {
                        EventBus.getDefault().post(new C32580v(ViewAttachmentLive.this.getContext(), strM107913D, this.f34373a, ViewAttachmentLive.this.f34369w.getLivestatus()));
                    } else {
                        try {
                            LiveParams liveParams5 = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strM107913D).toString(), LiveParams.class);
                            if (liveParams5 == null) {
                                NBSActionInstrumentation.onClickEventExit();
                                return;
                            } else if (liveParams5.getIsYunShi() == 1) {
                                C21727k1.m86033i(ViewAttachmentLive.this.f34354h, liveParams5, this.f34373a.getSubTitle());
                            } else {
                                C16651j3.m64722p(ViewAttachmentLive.this.f34354h, strM107913D, this.f34373a.getSubTitle());
                            }
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                    }
                }
            }
            ViewAttachmentLive.this.f34361o.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentLive$b */
    public class ViewOnLongClickListenerC10188b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10188b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentLive.this.f46800b != null) {
                ViewAttachmentLive.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentLive$c */
    public class DialogInterfaceOnClickListenerC10189c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10189c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    public ViewAttachmentLive(Context context) {
        super(context);
        this.f34368v = true;
        this.f34372z = false;
        m38907o(context);
    }

    public void setCardStatus(LiveStatus liveStatus) {
        if (liveStatus == null) {
            liveStatus = new LiveStatus();
            liveStatus.setLivestatus(-1);
        }
        this.f34369w = liveStatus;
        int livestatus = liveStatus.getLivestatus();
        if (this.f46804f != C10883e.f36879s && !this.f34368v) {
            this.f46801c.setBackgroundColor(0);
            this.f34362p.setVisibility(8);
            return;
        }
        if (liveStatus.getIsDelete() == 1) {
            this.f46801c.setBackgroundResource(C8207R.drawable.bg_live_not_start);
            this.f34358l.setImageResource(C8207R.drawable.icon_live_not_start);
            this.f34359m.setTextColor(-6710887);
            this.f34360n.setTextColor(-6710887);
            this.f34365s.setText(this.f34354h.getString(C8207R.string.live_status_delete));
            return;
        }
        if (livestatus == 1) {
            this.f46801c.setBackgroundResource(C8207R.drawable.bg_live_streaming);
            this.f34362p.setBackgroundResource(C8207R.drawable.bg_live_streaming_tip);
            this.f34365s.setText("正在直播");
            this.f34358l.setImageResource(C8207R.drawable.icon_live_steaming);
            this.f34359m.setTextColor(-1);
            this.f34360n.setTextColor(-1);
            this.f34371y.setBackgroundResource(C8207R.drawable.bg_circle_border_white);
            return;
        }
        if (livestatus == 3) {
            this.f46801c.setBackgroundResource(C8207R.drawable.bg_live_end);
            this.f34362p.setBackgroundResource(C8207R.drawable.bg_live_streaming_tip);
            this.f34371y.setBackgroundResource(C8207R.drawable.bg_circle_border_white);
            this.f34365s.setText("直播中断");
            this.f34358l.setImageResource(C8207R.drawable.icon_live_end);
            this.f34359m.setTextColor(-13421773);
            this.f34360n.setTextColor(-6710887);
            return;
        }
        if (livestatus == 4) {
            this.f46801c.setBackgroundResource(C8207R.drawable.bg_live_end);
            this.f34362p.setBackgroundResource(C8207R.drawable.bg_live_streaming_tip);
            this.f34371y.setBackgroundResource(C8207R.drawable.bg_circle_border_white);
            if (liveStatus.getIfreview() == 0) {
                this.f34365s.setText("直播回看");
                this.f46801c.setBackgroundResource(C8207R.drawable.bg_live_end);
                this.f34358l.setImageResource(C8207R.drawable.icon_live_end);
                this.f34359m.setTextColor(-16777216);
                this.f34360n.setTextColor(-16777216);
                return;
            }
            this.f46801c.setBackgroundResource(C8207R.drawable.bg_live_not_start);
            this.f34358l.setImageResource(C8207R.drawable.icon_live_not_start);
            this.f34359m.setTextColor(-6710887);
            this.f34360n.setTextColor(-6710887);
            this.f34365s.setText("直播结束");
            return;
        }
        if (livestatus == 0) {
            this.f46801c.setBackgroundResource(C8207R.drawable.bg_live_not_start);
            this.f34362p.setBackgroundResource(C8207R.drawable.bg_live_streaming_tip);
            this.f34365s.setText("直播未开始");
            this.f34358l.setImageResource(C8207R.drawable.icon_live_not_start);
            this.f34371y.setBackgroundResource(C8207R.drawable.bg_circle_border_white);
            this.f34359m.setTextColor(-6710887);
            this.f34360n.setTextColor(-6710887);
            return;
        }
        this.f46801c.setBackgroundResource(C8207R.drawable.bg_live_not_start);
        this.f34362p.setBackgroundResource(C8207R.drawable.bg_live_streaming_tip);
        this.f34371y.setBackgroundResource(C8207R.drawable.bg_circle_border_white);
        this.f34365s.setText("查看详情");
        this.f34358l.setImageResource(C8207R.drawable.icon_live_not_start);
        this.f34359m.setTextColor(-13421773);
        this.f34360n.setTextColor(-6710887);
    }

    /* renamed from: o */
    private void m38907o(Context context) {
        this.f34354h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f34355i = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_live, (ViewGroup) null);
        this.f46801c = viewInflate;
        viewInflate.setMinimumHeight((int) C6514d.m23592a(this.f34354h, 70.0f));
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m38908p(this.f46801c);
        this.f34366t = C8784t2.m34122d(context);
    }

    /* renamed from: p */
    private void m38908p(View view) {
        this.f34358l = (ImageView) view.findViewById(C8207R.id.ivImage);
        this.f34359m = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f34360n = (TextView) view.findViewById(C8207R.id.tvContent);
        this.f34357k = (ViewGroup) view.findViewById(C8207R.id.llImage);
        this.f34362p = view.findViewById(C8207R.id.llSeeDetails);
        this.f34365s = (TextView) view.findViewById(C8207R.id.tvTip);
        this.f34356j = view.findViewById(C8207R.id.vMainContent);
        this.f34363q = (TextView) view.findViewById(C8207R.id.tvTime);
        this.f34364r = (TextView) view.findViewById(C8207R.id.tvAnchor);
        this.f34370x = view.findViewById(C8207R.id.rlcontainer);
        this.f34371y = (RelativeLayout) view.findViewById(C8207R.id.rlBottomBackgroud);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: a */
    public boolean mo38909a(boolean show) {
        this.f34368v = show;
        if (this.f34367u == null) {
            return true;
        }
        setCardStatus(this.f34369w);
        return true;
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        if (attachment == null || (!(attachment.getAttachmentType() == 15 || attachment.getAttachmentType() == 30) || attachment.getAtt_chat_course() == null)) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        if (this.f34361o == null) {
            BadgeView badgeView = new BadgeView(getContext());
            this.f34361o = badgeView;
            badgeView.setTargetView(this);
        }
        AttChatCourse att_chat_course = attachment.getAtt_chat_course();
        this.f34367u = att_chat_course;
        if (C26117w.m106865q(att_chat_course.getSubTitle())) {
            this.f34360n.setVisibility(8);
        } else {
            this.f34360n.setText(this.f34367u.getSubTitle());
            this.f34360n.setVisibility(0);
        }
        if (C26117w.m106865q(this.f34367u.getTitle())) {
            this.f34359m.setText("直播");
        } else {
            this.f34359m.setText(this.f34367u.getTitle());
            this.f34359m.setVisibility(0);
            this.f34359m.setSingleLine();
        }
        if (this.f34367u.getStatus() == 0 && (this.f34354h instanceof LargeCourseMessageActivity)) {
            this.f34361o.setVisibility(0);
        } else {
            this.f34361o.setVisibility(8);
        }
        if (!C26117w.m106867s(this.f34367u.getCardStatusTip())) {
            this.f34365s.setText(this.f34367u.getCardStatusTip());
        }
        AttCourseInfo courseInfo = this.f34367u.getCourseInfo();
        this.f34363q.setVisibility(8);
        LiveStatus liveStatus = (LiveStatus) this.f34367u.getLiveStatus(LiveStatus.class);
        this.f34369w = liveStatus;
        if (liveStatus == null) {
            this.f34372z = true;
        }
        setCardStatus(liveStatus);
        LiveParams liveParams = (LiveParams) this.f34367u.getLiveParams(LiveParams.class);
        if (liveParams != null) {
            if (this.f34372z) {
                this.f34366t.m34130j(liveParams, this);
            }
            String userName = liveParams.getUserName();
            if (C26117w.m106865q(userName)) {
                userName = "";
            }
            this.f34364r.setText("主播:" + userName);
        }
        if (clickable) {
            m38911n(this.f34367u, courseInfo);
        }
    }

    public View getRlcontainer() {
        return this.f34370x;
    }

    /* renamed from: m */
    public void m38910m() {
        this.f34370x.setBackgroundResource(C16970h.m65785g(this.f34354h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f34359m.setTextColor(C16970h.m65782d(this.f34354h, C8207R.color.CommentTextColor));
        this.f34360n.setTextColor(C16970h.m65782d(this.f34354h, C8207R.color.CommentTextColor2));
    }

    /* renamed from: n */
    public final void m38911n(final AttChatCourse attChatCourse, final AttCourseInfo attCourseInfo) {
        this.f46801c.setOnClickListener(new ViewOnClickListenerC10187a(attChatCourse));
        this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC10188b());
    }

    /* renamed from: r */
    public final void m38913r() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24879v("该直播已删除");
        customerDialog.m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC10189c());
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16603a3
    /* renamed from: f */
    public void mo29278f(LiveStatus liveStatus) {
        setCardStatus(liveStatus);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        boolean z11;
        LiveParams liveParams;
        super.onWindowVisibilityChanged(visibility);
        if (this.f34372z) {
            if (visibility == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            C6335d.m22919d().mo22905d("ViewAttachmentLive", this.f34359m.getText().toString() + Constants.COLON_SEPARATOR + z11);
            if (z11) {
                AttChatCourse attChatCourse = this.f34367u;
                if (attChatCourse != null && (liveParams = (LiveParams) attChatCourse.getLiveParams(LiveParams.class)) != null) {
                    this.f34366t.m34130j(liveParams, this);
                    return;
                }
                return;
            }
            this.f34366t.m34135o(this);
        }
    }

    /* renamed from: q */
    public void m38912q(int paddingLeft, int paddingRight) {
        int iM23592a = (int) C6514d.m23592a(getContext(), 10.0f);
        this.f34356j.setPadding(paddingLeft + iM23592a, 0, iM23592a + paddingRight, 0);
        this.f34362p.setPadding(paddingLeft, 0, paddingRight, 0);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    public void setFrom(int from) {
        super.setFrom(from);
        int i11 = C10883e.f36879s;
    }

    public ViewAttachmentLive(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f34368v = true;
        this.f34372z = false;
        m38907o(context);
    }
}
