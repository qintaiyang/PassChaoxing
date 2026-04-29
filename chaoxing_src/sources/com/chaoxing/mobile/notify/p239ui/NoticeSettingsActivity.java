package com.chaoxing.mobile.notify.p239ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.DateUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.notify.bean.NoticeRemindInfo;
import com.chaoxing.mobile.notify.bean.NoticeSelectSendTypeInfoList;
import com.chaoxing.mobile.notify.bean.NoticeSelectSenderInfo;
import com.chaoxing.mobile.notify.bean.NoticeSelectSenderInfoList;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19733i;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.pickerview.TimePickerView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import lr.ViewOnClickListenerC37550a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeSettingsActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: C0 */
    public static final String f70937C0 = "showRead";

    /* renamed from: P0 */
    public static final String f70938P0 = "sendTime";

    /* renamed from: V0 */
    public static final String f70939V0 = "creatorId";

    /* renamed from: W0 */
    public static final String f70940W0 = "sendType";

    /* renamed from: X0 */
    public static final String f70941X0 = "from";

    /* renamed from: Y0 */
    public static final String f70942Y0 = "showComments";

    /* renamed from: Z0 */
    public static final String f70943Z0 = "noticeFrom";

    /* renamed from: a1 */
    public static final String f70944a1 = "isGroupNotice";

    /* renamed from: b1 */
    public static final int f70945b1 = 1044784;

    /* renamed from: c0 */
    public static final String f70946c0 = "NoticeSettingsActivity";

    /* renamed from: A */
    public TextView f70947A;

    /* renamed from: B */
    public RelativeLayout f70948B;

    /* renamed from: C */
    public int f70949C;

    /* renamed from: D */
    public int f70950D;

    /* renamed from: E */
    public int f70951E;

    /* renamed from: F */
    public boolean f70952F;

    /* renamed from: G */
    public boolean f70953G;

    /* renamed from: H */
    public int f70954H;

    /* renamed from: I */
    public int f70955I;

    /* renamed from: J */
    public int f70956J;

    /* renamed from: K */
    public String f70957K;

    /* renamed from: L */
    public long f70958L;

    /* renamed from: M */
    public int f70959M;

    /* renamed from: N */
    public ViewOnClickListenerC19733i f70960N;

    /* renamed from: Q */
    public NoticeRemindInfo f70963Q;

    /* renamed from: R */
    public NoticeSendAuthInfo f70964R;

    /* renamed from: S */
    public NoticeSendAuthInfo f70965S;

    /* renamed from: U */
    public int f70967U;

    /* renamed from: Z */
    public Date f70972Z;

    /* renamed from: a */
    public ImageView f70973a;

    /* renamed from: b */
    public ImageView f70975b;

    /* renamed from: c */
    public LinearLayout f70977c;

    /* renamed from: d */
    public LinearLayout f70978d;

    /* renamed from: e */
    public LinearLayout f70979e;

    /* renamed from: f */
    public TextView f70980f;

    /* renamed from: g */
    public TextView f70981g;

    /* renamed from: h */
    public LinearLayout f70982h;

    /* renamed from: i */
    public LinearLayout f70983i;

    /* renamed from: j */
    public RelativeLayout f70984j;

    /* renamed from: k */
    public RelativeLayout f70985k;

    /* renamed from: l */
    public RelativeLayout f70986l;

    /* renamed from: m */
    public RelativeLayout f70987m;

    /* renamed from: n */
    public RelativeLayout f70988n;

    /* renamed from: o */
    public SwitchButton f70989o;

    /* renamed from: p */
    public SwitchButton f70990p;

    /* renamed from: q */
    public SwitchButton f70991q;

    /* renamed from: r */
    public SwitchButton f70992r;

    /* renamed from: s */
    public SwitchButton f70993s;

    /* renamed from: t */
    public SwitchButton f70994t;

    /* renamed from: u */
    public LinearLayout f70995u;

    /* renamed from: v */
    public LinearLayout f70996v;

    /* renamed from: w */
    public LinearLayout f70997w;

    /* renamed from: x */
    public LinearLayout f70998x;

    /* renamed from: y */
    public LinearLayout f70999y;

    /* renamed from: z */
    public TextView f71000z;

    /* renamed from: O */
    public boolean f70961O = false;

    /* renamed from: P */
    public boolean f70962P = false;

    /* renamed from: T */
    public boolean f70966T = false;

    /* renamed from: V */
    public boolean f70968V = true;

    /* renamed from: W */
    public int f70969W = 0;

    /* renamed from: X */
    public CToolbar.InterfaceC8173c f70970X = new C19389c();

    /* renamed from: Y */
    public CompoundButton.OnCheckedChangeListener f70971Y = new C19390d();

    /* renamed from: a0 */
    public ViewOnClickListenerC19733i.b f70974a0 = new C19391e();

    /* renamed from: b0 */
    public final long f70976b0 = 1200000;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSettingsActivity$a */
    public class C19387a implements Observer<C32518b<TData<List<NoticeSendAuthInfo>>>> {
        public C19387a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<List<NoticeSendAuthInfo>>> response) {
            List<NoticeSendAuthInfo> data;
            if (response.m132376g()) {
                TData<List<NoticeSendAuthInfo>> tData = response.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1 && (data = tData.getData()) != null) {
                        for (NoticeSendAuthInfo noticeSendAuthInfo : data) {
                            if (noticeSendAuthInfo != null) {
                                NoticeSettingsActivity.this.m76379I5(noticeSendAuthInfo);
                                String remindType = noticeSendAuthInfo.getRemindType();
                                if (C26117w.m106852d(remindType, "2")) {
                                    NoticeSettingsActivity.this.f70964R = noticeSendAuthInfo;
                                } else if (C26117w.m106852d(remindType, "3")) {
                                    NoticeSettingsActivity.this.f70965S = noticeSendAuthInfo;
                                }
                            }
                        }
                    }
                    NoticeSettingsActivity.this.m76351J5();
                } else {
                    return;
                }
            }
            if (response.m132373d()) {
                NoticeSettingsActivity.this.m76351J5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSettingsActivity$b */
    public class C19388b implements Observer<C32518b<TData<NoticeSelectSenderInfoList>>> {
        public C19388b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<NoticeSelectSenderInfoList>> response) {
            int i11 = 0;
            if (response.m132376g()) {
                TData<NoticeSelectSenderInfoList> tData = response.f125855c;
                if (tData != null) {
                    C6335d.m22919d().m23008u().mo22909i(NoticeSettingsActivity.f70946c0, " result " + tData.getResult() + " mCreatorId= " + NoticeSettingsActivity.this.f70949C);
                    if (tData.getResult() == 1) {
                        if (NoticeSettingsActivity.this.f70956J != C10883e.f36850d0) {
                            LinearLayout linearLayout = NoticeSettingsActivity.this.f70995u;
                            if (NoticeSettingsActivity.this.f70952F) {
                                i11 = 8;
                            }
                            C6784m.m24778n(linearLayout, i11);
                        }
                        NoticeSettingsActivity.this.m76385T5(tData.getData());
                        return;
                    }
                    C6784m.m24778n(NoticeSettingsActivity.this.f70995u, 8);
                    C6784m.m24778n(NoticeSettingsActivity.this.f70996v, 8);
                    RelativeLayout relativeLayout = NoticeSettingsActivity.this.f70948B;
                    if (NoticeSettingsActivity.this.f70956J == C10883e.f36850d0) {
                        i11 = 8;
                    }
                    C6784m.m24778n(relativeLayout, i11);
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                C6335d.m22919d().m23008u().mo22909i(NoticeSettingsActivity.f70946c0, " getSelectSenderInfo onError ");
                C6784m.m24778n(NoticeSettingsActivity.this.f70995u, 8);
                C6784m.m24778n(NoticeSettingsActivity.this.f70996v, 8);
                RelativeLayout relativeLayout2 = NoticeSettingsActivity.this.f70948B;
                if (NoticeSettingsActivity.this.f70956J == C10883e.f36850d0) {
                    i11 = 8;
                }
                C6784m.m24778n(relativeLayout2, i11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSettingsActivity$c */
    public class C19389c implements CToolbar.InterfaceC8173c {
        public C19389c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                NoticeSettingsActivity.this.onBackPressed();
            } else if (view == cToolbar.getRightAction()) {
                NoticeSettingsActivity.this.m76356X5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSettingsActivity$d */
    public class C19390d implements CompoundButton.OnCheckedChangeListener {
        public C19390d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            int i11;
            int id2 = compoundButton.getId();
            if (id2 == C8207R.id.sb_forbid_reply) {
                NoticeSettingsActivity.this.f70954H = !z11 ? 1 : 0;
                NoticeSettingsActivity.this.m76396g6(z11);
                return;
            }
            if (id2 == C8207R.id.sb_hide_read) {
                NoticeSettingsActivity noticeSettingsActivity = NoticeSettingsActivity.this;
                if (z11) {
                    i11 = 2;
                } else {
                    i11 = 0;
                }
                noticeSettingsActivity.f70959M = i11;
                return;
            }
            if (id2 == C8207R.id.sb_time_send) {
                NoticeSettingsActivity.this.m76380K5(z11);
                return;
            }
            if (id2 == C8207R.id.sb_visible_all_comment) {
                NoticeSettingsActivity.this.f70955I = z11 ? 1 : 0;
            } else if (id2 == C8207R.id.sb_no_receiver_read_attachment) {
                NoticeSettingsActivity.this.f70967U = z11 ? 1 : 0;
            } else if (id2 == C8207R.id.sb_no_forward) {
                NoticeSettingsActivity.this.f70969W = z11 ? 1 : 0;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSettingsActivity$e */
    public class C19391e implements ViewOnClickListenerC19733i.b {
        public C19391e() {
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19733i.b
        /* renamed from: a */
        public void mo76402a(NoticeSelectSenderInfo selectSenderInfo) {
            NoticeSettingsActivity.this.f71000z.setText(selectSenderInfo.getName());
            NoticeSettingsActivity.this.f70949C = selectSenderInfo.getCreatorId();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19733i.b
        /* renamed from: b */
        public void mo76403b(NoticeSelectSendTypeInfoList info) {
            NoticeSettingsActivity.this.f70947A.setText(info.getSendName());
            NoticeSettingsActivity.this.f70950D = info.getSendType();
            NoticeSettingsActivity noticeSettingsActivity = NoticeSettingsActivity.this;
            noticeSettingsActivity.m76393c6(noticeSettingsActivity.f70950D == 0);
            NoticeSettingsActivity noticeSettingsActivity2 = NoticeSettingsActivity.this;
            noticeSettingsActivity2.m76395e6(noticeSettingsActivity2.f70950D == 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSettingsActivity$f */
    public class C19392f implements TimePickerView.InterfaceC23491b {

        /* renamed from: a */
        public final /* synthetic */ TextView f71006a;

        public C19392f(final TextView val$tvShowTime) {
            this.f71006a = val$tvShowTime;
        }

        @Override // com.chaoxing.pickerview.TimePickerView.InterfaceC23491b
        /* renamed from: M */
        public void mo56619M(Date date, View v11) {
            if (date.getTime() < System.currentTimeMillis()) {
                NoticeSettingsActivity noticeSettingsActivity = NoticeSettingsActivity.this;
                new ViewOnClickListenerC37550a(noticeSettingsActivity, noticeSettingsActivity.getString(C8207R.string.message_notice_remind_not_valid));
            } else {
                String timedSendTime = DateUtils.getTimedSendTime(date);
                C6784m.m24777m(this.f71006a, timedSendTime);
                C6784m.m24776l(NoticeSettingsActivity.this.f70981g, NoticeSettingsActivity.this.m76384R5(timedSendTime));
                NoticeSettingsActivity.this.m76392b6(date);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J5 */
    public void m76351J5() {
        C6784m.m24779o(this.f70978d, this.f70961O);
        C6784m.m24779o(this.f70979e, this.f70950D != 1 && this.f70962P);
        C6784m.m24779o(this.f70977c, m76367m6(this.f70979e) || m76367m6(this.f70978d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X5 */
    public void m76356X5() {
        Intent intent = new Intent();
        intent.putExtra("allowComments", this.f70954H);
        intent.putExtra("replyMode", this.f70957K);
        intent.putExtra("sendTime", this.f70958L);
        intent.putExtra(f70937C0, this.f70959M);
        intent.putExtra(MapBundleKey.MapObjKey.OBJ_SL_VISI, this.f70969W);
        intent.putExtra(f70939V0, this.f70949C);
        intent.putExtra("sendType", this.f70950D);
        intent.putExtra(f70942Y0, this.f70955I);
        intent.putExtra("nonRecCanReadAttachment", this.f70967U);
        intent.putExtra("noticeRemindInfo", this.f70963Q);
        setResult(-1, intent);
        super.finish();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.cToolBar);
        cToolbar.setTitle(C8207R.string.setting);
        cToolbar.getRightAction().setActionText(getString(C8207R.string.pcenter_contents_sure));
        cToolbar.setOnActionClickListener(this.f70970X);
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.ll_reply_mode);
        View viewFindViewById = findViewById(C8207R.id.rl_reply);
        View viewFindViewById2 = findViewById(C8207R.id.rl_comment);
        this.f70973a = (ImageView) findViewById(C8207R.id.iv_reply);
        this.f70975b = (ImageView) findViewById(C8207R.id.iv_comment);
        this.f70984j = (RelativeLayout) findViewById(C8207R.id.rl_forbid_reply);
        this.f70987m = (RelativeLayout) findViewById(C8207R.id.rl_visible_all_comment);
        this.f70988n = (RelativeLayout) findViewById(C8207R.id.rl_no_receiver_can_read);
        SwitchButton switchButton = (SwitchButton) findViewById(C8207R.id.sb_forbid_reply);
        this.f70989o = switchButton;
        switchButton.setOnCheckedChangeListener(this.f70971Y);
        SwitchButton switchButton2 = (SwitchButton) findViewById(C8207R.id.sb_visible_all_comment);
        this.f70993s = switchButton2;
        switchButton2.setOnCheckedChangeListener(this.f70971Y);
        SwitchButton switchButton3 = (SwitchButton) findViewById(C8207R.id.sb_no_receiver_read_attachment);
        this.f70994t = switchButton3;
        switchButton3.setOnCheckedChangeListener(this.f70971Y);
        this.f70994t.setChecked(this.f70967U == 1);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rl_hide_read);
        this.f70986l = relativeLayout;
        C6784m.m24778n(relativeLayout, this.f70959M == 1 ? 8 : 0);
        SwitchButton switchButton4 = (SwitchButton) findViewById(C8207R.id.sb_hide_read);
        this.f70990p = switchButton4;
        switchButton4.setChecked(this.f70959M == 2);
        this.f70990p.setOnCheckedChangeListener(this.f70971Y);
        SwitchButton switchButton5 = (SwitchButton) findViewById(C8207R.id.sb_no_forward);
        this.f70991q = switchButton5;
        switchButton5.setChecked(this.f70969W == 1);
        this.f70991q.setOnCheckedChangeListener(this.f70971Y);
        viewFindViewById.setOnClickListener(this);
        viewFindViewById2.setOnClickListener(this);
        linearLayout.setVisibility(0);
        m76378H5("1".equals(this.f70957K));
        viewFindViewById.setVisibility(this.f70953G ? 0 : 8);
        viewFindViewById2.setVisibility(this.f70953G ? 0 : 8);
        this.f70977c = (LinearLayout) findViewById(C8207R.id.ll_unread_remind);
        this.f70978d = (LinearLayout) findViewById(C8207R.id.ll_unread_remind_receive);
        this.f70979e = (LinearLayout) findViewById(C8207R.id.ll_unread_remind_send);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(C8207R.id.unread_remind_receive_check);
        this.f70982h = linearLayout2;
        linearLayout2.setOnClickListener(this);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(C8207R.id.unread_remind_send_check);
        this.f70983i = linearLayout3;
        linearLayout3.setOnClickListener(this);
        SwitchButton switchButton6 = (SwitchButton) findViewById(C8207R.id.sb_time_send);
        this.f70992r = switchButton6;
        switchButton6.setOnCheckedChangeListener(this.f70971Y);
        this.f70985k = (RelativeLayout) findViewById(C8207R.id.rl_time_send);
        this.f70980f = (TextView) findViewById(C8207R.id.tv_timed_send);
        this.f70981g = (TextView) findViewById(C8207R.id.tv_time_send_tip);
        this.f70980f.setOnClickListener(this);
        this.f70995u = (LinearLayout) findViewById(C8207R.id.ll_chose_send);
        LinearLayout linearLayout4 = (LinearLayout) findViewById(C8207R.id.select_send_check);
        this.f70997w = linearLayout4;
        linearLayout4.setOnClickListener(this);
        this.f71000z = (TextView) findViewById(C8207R.id.tv_select_sender_name);
        this.f70996v = (LinearLayout) findViewById(C8207R.id.ll_send_type);
        LinearLayout linearLayout5 = (LinearLayout) findViewById(C8207R.id.select_send_type);
        this.f70998x = linearLayout5;
        linearLayout5.setOnClickListener(this);
        this.f70948B = (RelativeLayout) findViewById(C8207R.id.rv_send_time);
        this.f70947A = (TextView) findViewById(C8207R.id.tv_send_type_name);
    }

    /* renamed from: m6 */
    private boolean m76367m6(View view) {
        return view != null && view.getVisibility() == 0;
    }

    /* renamed from: H5 */
    public final void m76378H5(boolean isReply) {
        this.f70973a.setImageResource(isReply ? C8207R.drawable.ic_notice_setting_right : 0);
        this.f70975b.setImageResource(!isReply ? C8207R.drawable.ic_notice_setting_right : 0);
        this.f70957K = isReply ? "1" : "0";
        this.f70988n.setVisibility((!this.f70968V || isReply) ? 8 : 0);
        if (this.f70968V && isReply && this.f70967U == 1) {
            this.f70967U = 0;
            this.f70994t.setChecked(false);
        }
        C6784m.m24779o(this.f70984j, !isReply);
        C6784m.m24769e(this.f70989o, this.f70954H == 0);
        if (isReply) {
            C6784m.m24779o(this.f70987m, false);
        } else {
            C6784m.m24779o(this.f70987m, this.f70954H == 0);
            C6784m.m24769e(this.f70993s, this.f70955I == 1);
        }
    }

    /* renamed from: I5 */
    public final void m76379I5(NoticeSendAuthInfo authInfo) {
        if (authInfo != null) {
            boolean z11 = true;
            if (authInfo.getShowEmailRemindSet() != 1 && authInfo.getShowSmsRemindSet() != 1 && authInfo.getShowVoiceRemindSet() != 1 && authInfo.getShowAppRemindSet() != 1 && authInfo.getShowWxRemindSet() != 1) {
                z11 = false;
            }
            if (C26117w.m106852d(authInfo.getRemindType(), "3")) {
                this.f70962P = z11;
            } else if (C26117w.m106852d(authInfo.getRemindType(), "2")) {
                this.f70961O = z11;
            }
        }
    }

    /* renamed from: K5 */
    public final void m76380K5(boolean isChecked) {
        C6784m.m24779o(this.f70985k, isChecked);
        m76394d6(!isChecked);
        if (isChecked) {
            m76392b6(this.f70972Z);
        } else {
            this.f70958L = 0L;
        }
        m76386U5();
    }

    /* renamed from: R5 */
    public final SpannableStringBuilder m76384R5(String tag) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tag);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(C25727R.color.color_666666)), 0, tag.length(), 33);
        if (this.f70953G) {
            spannableStringBuilder.insert(0, (CharSequence) "该信函将在 ");
        } else {
            spannableStringBuilder.insert(0, (CharSequence) "该通知将在 ");
        }
        spannableStringBuilder.append((CharSequence) " 发送给对方。");
        return spannableStringBuilder;
    }

    /* renamed from: T5 */
    public final void m76385T5(NoticeSelectSenderInfoList infos) {
        if (infos != null) {
            if (!C33960f.m137131g(infos.getSendTypes())) {
                ArrayList arrayList = new ArrayList(infos.getSendTypes());
                if (this.f70950D != -1) {
                    m76381L5(arrayList);
                    Iterator<NoticeSelectSendTypeInfoList> it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        NoticeSelectSendTypeInfoList next = it.next();
                        if (this.f70950D == next.getSendType()) {
                            this.f70947A.setText(next.getSendName());
                            next.setChecked(1);
                            break;
                        }
                    }
                } else {
                    Iterator<NoticeSelectSendTypeInfoList> it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        NoticeSelectSendTypeInfoList next2 = it2.next();
                        if (next2.getChecked() == 1) {
                            this.f70947A.setText(next2.getSendName());
                            this.f70950D = next2.getSendType();
                            break;
                        }
                    }
                }
                this.f70960N.m77725i(arrayList);
            }
            if (C6784m.m24768d(this.f70992r) || m76388W5() || this.f70951E == 1 || this.f70952F) {
                C6784m.m24778n(this.f70996v, 8);
            } else if (this.f70956J != C10883e.f36850d0) {
                C6784m.m24778n(this.f70996v, 0);
            }
            if (this.f70956J != C10883e.f36850d0) {
                C6784m.m24778n(this.f70948B, this.f70950D != 1 ? 0 : 8);
            }
            m76395e6(this.f70950D == 0);
            if (C33960f.m137131g(infos.getSenderIdentity())) {
                return;
            }
            if (this.f70949C != 0) {
                m76382O5(infos.getSenderIdentity());
                Iterator<NoticeSelectSenderInfo> it3 = infos.getSenderIdentity().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    NoticeSelectSenderInfo next3 = it3.next();
                    if (this.f70949C == next3.getCreatorId()) {
                        this.f71000z.setText(next3.getName());
                        next3.setChecked(1);
                        break;
                    }
                }
            } else {
                Iterator<NoticeSelectSenderInfo> it4 = infos.getSenderIdentity().iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    NoticeSelectSenderInfo next4 = it4.next();
                    if (next4.getChecked() == 1) {
                        this.f70949C = next4.getCreatorId();
                        this.f71000z.setText(next4.getName());
                        break;
                    }
                }
            }
            this.f70960N.m77726j(infos.getSenderIdentity());
        }
    }

    /* renamed from: U5 */
    public final void m76386U5() {
        if (this.f70958L > 0) {
            String timedSendTime = DateUtils.getTimedSendTime(new Date(this.f70958L));
            C6784m.m24777m(this.f70980f, timedSendTime);
            C6784m.m24776l(this.f70981g, m76384R5(timedSendTime));
        }
    }

    /* renamed from: V5 */
    public final boolean m76387V5() {
        return this.f70962P;
    }

    /* renamed from: W5 */
    public final boolean m76388W5() {
        return this.f70966T;
    }

    /* renamed from: Y5 */
    public final void m76389Y5() {
        this.f70960N.m77727k(1);
        this.f70960N.showAtLocation(this.f70996v, 80, 0, 0);
    }

    /* renamed from: Z5 */
    public final void m76390Z5() {
        this.f70960N.m77727k(0);
        this.f70960N.showAtLocation(this.f70996v, 80, 0, 0);
    }

    /* renamed from: b6 */
    public final void m76392b6(Date date) {
        if (date == null) {
            date = new Date(System.currentTimeMillis() + 3600000);
        }
        C6335d.m22919d().m23008u().mo22909i(f70946c0, "setSendTime...." + date.getTime());
        this.f70972Z = date;
        this.f70958L = date.getTime();
    }

    /* renamed from: c6 */
    public final void m76393c6(boolean isVisibility) {
        C6784m.m24778n(this.f70948B, isVisibility ? 0 : 8);
        C6784m.m24778n(this.f70985k, 8);
    }

    /* renamed from: d6 */
    public final void m76394d6(boolean isVisibility) {
        if (this.f70956J != C10883e.f36850d0) {
            C6784m.m24778n(this.f70996v, isVisibility ? 0 : 8);
        }
    }

    /* renamed from: e6 */
    public final void m76395e6(boolean isVisibility) {
        if (!isVisibility) {
            C6784m.m24778n(this.f70979e, 8);
        } else if (m76387V5()) {
            C6784m.m24778n(this.f70979e, 0);
        }
    }

    /* renamed from: g6 */
    public final void m76396g6(boolean visibleAllowComments) {
        C6784m.m24779o(this.f70987m, visibleAllowComments);
    }

    /* renamed from: j6 */
    public final boolean m76398j6() {
        return this.f70958L > 0;
    }

    /* renamed from: k6 */
    public final void m76399k6(int type) {
        Intent intent = new Intent(this, (Class<?>) NoticeRemindInfoActivity.class);
        intent.putExtra("noticeRemindInfo", this.f70963Q);
        intent.putExtra("type", type);
        intent.putExtra("sendTime", this.f70958L);
        intent.putExtra("sendAuthInfo", type == 0 ? this.f70964R : this.f70965S);
        startActivityForResult(intent, f70945b1);
    }

    private void initData() {
        NoticeRemindInfo noticeRemindInfo = (NoticeRemindInfo) getIntent().getParcelableExtra("noticeRemindInfo");
        this.f70963Q = noticeRemindInfo;
        if (noticeRemindInfo != null) {
            boolean z11 = true;
            if (noticeRemindInfo.getSend_msg_email_self() != 1 && this.f70963Q.getSend_msg_sms_self() != 1 && this.f70963Q.getSend_msg_voice_self() != 1 && this.f70963Q.getSend_msg_app_self() != 1 && this.f70963Q.getSend_msg_wx_self() != 1) {
                z11 = false;
            }
            this.f70966T = z11;
        }
        C6784m.m24769e(this.f70992r, m76398j6());
        m76386U5();
    }

    /* renamed from: L5 */
    public final void m76381L5(List<NoticeSelectSendTypeInfoList> infoLists) {
        Iterator<NoticeSelectSendTypeInfoList> it = infoLists.iterator();
        while (it.hasNext()) {
            it.next().setChecked(0);
        }
    }

    /* renamed from: O5 */
    public final void m76382O5(List<NoticeSelectSenderInfo> list) {
        Iterator<NoticeSelectSenderInfo> it = list.iterator();
        while (it.hasNext()) {
            it.next().setChecked(0);
        }
    }

    /* renamed from: P5 */
    public final void m76383P5() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else {
            ((NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class)).m77451D().observe(this, new C19388b());
        }
    }

    /* renamed from: a6 */
    public final void m76391a6() {
        String str;
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        if (!C26117w.m106867s(C22775j0.m91367f(this, "ds", null))) {
            str = "14";
        } else {
            str = "";
        }
        ((NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class)).m77486u(str, "", "", "", "2,3").observe(this, new C19387a());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i6 */
    public final void m76397i6(Date selectedTime, TextView tvShowTime) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(new Date().getYear() + 1, 11, 31, 23, 59);
        TimePickerView timePickerViewM94380M = new TimePickerView.C23490a(this, new C19392f(tvShowTime)).m94408o0(TimePickerView.Type.YEAR_MONTH_DAY_HOUR_MIN).m94382O(true).m94397d0(calendar, calendar2).m94394a0(2.0f).m94407n0(getString(C8207R.string.pcenter_contents_sendtime)).m94405l0(getResources().getColor(C8207R.color.color_333333)).m94386S(getResources().getColor(C8207R.color.chaoxing_blue)).m94400g0(getResources().getColor(C8207R.color.chaoxing_blue)).m94380M();
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTime(selectedTime);
        timePickerViewM94380M.m94341z(calendar3);
        timePickerViewM94380M.m94443t();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1044784 && data != null) {
            this.f70963Q = (NoticeRemindInfo) data.getParcelableExtra("noticeRemindInfo");
            boolean booleanExtra = data.getBooleanExtra("isRemind", false);
            this.f70966T = booleanExtra;
            m76394d6(!booleanExtra);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.rl_reply) {
            if ("0".equals(this.f70957K)) {
                m76378H5(true);
            }
        } else if (v11.getId() == C8207R.id.rl_comment) {
            if ("1".equals(this.f70957K)) {
                m76378H5(false);
            }
        } else if (v11.getId() == C8207R.id.unread_remind_receive_check) {
            m76399k6(0);
        } else if (v11.getId() == C8207R.id.unread_remind_send_check) {
            m76399k6(1);
        } else if (v11.getId() == C8207R.id.tv_timed_send) {
            m76397i6(new Date(this.f70958L), this.f70980f);
        } else if (v11.getId() == C8207R.id.select_send_check) {
            m76389Y5();
        } else if (v11.getId() == C8207R.id.select_send_type) {
            m76390Z5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_notice_settings);
        ViewOnClickListenerC19733i viewOnClickListenerC19733i = new ViewOnClickListenerC19733i(this);
        this.f70960N = viewOnClickListenerC19733i;
        viewOnClickListenerC19733i.m77724h(this.f70974a0);
        this.f70953G = getIntent().getBooleanExtra("isLetter", false);
        this.f70954H = getIntent().getIntExtra("allowComments", 0);
        this.f70959M = getIntent().getIntExtra(f70937C0, 0);
        this.f70969W = getIntent().getIntExtra(MapBundleKey.MapObjKey.OBJ_SL_VISI, 0);
        this.f70957K = getIntent().getStringExtra("replyMode");
        this.f70958L = getIntent().getLongExtra("sendTime", 0L);
        this.f70949C = getIntent().getIntExtra(f70939V0, 0);
        this.f70950D = getIntent().getIntExtra("sendType", 0);
        this.f70951E = getIntent().getIntExtra("from", 0);
        this.f70952F = getIntent().getBooleanExtra(f70944a1, false);
        this.f70955I = getIntent().getIntExtra(f70942Y0, 0);
        this.f70956J = getIntent().getIntExtra(f70943Z0, 0);
        this.f70967U = getIntent().getIntExtra("nonRecCanReadAttachment", 0);
        this.f70968V = getIntent().getBooleanExtra("isRef", true);
        if (this.f70958L > 0) {
            m76392b6(new Date(this.f70958L));
        }
        initView();
        initData();
        m76391a6();
        m76383P5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
