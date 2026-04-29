package com.chaoxing.mobile.chat.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.widget.CircleImageView;
import com.kyleduo.switchbutton.SwitchButton;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10210f0 {

    /* renamed from: A */
    public LinearLayout f34509A;

    /* renamed from: B */
    public EditText f34510B;

    /* renamed from: C */
    public EditText f34511C;

    /* renamed from: D */
    public EditText f34512D;

    /* renamed from: E */
    public EditText f34513E;

    /* renamed from: F */
    public EditText f34514F;

    /* renamed from: G */
    public TextView f34515G;

    /* renamed from: H */
    public CircleImageView f34516H;

    /* renamed from: I */
    public ConversationAvatar2 f34517I;

    /* renamed from: J */
    public TextView f34518J;

    /* renamed from: K */
    public TextView f34519K;

    /* renamed from: L */
    public TextView f34520L;

    /* renamed from: a */
    public RelativeLayout f34521a;

    /* renamed from: b */
    public Button f34522b;

    /* renamed from: c */
    public TextView f34523c;

    /* renamed from: d */
    public LinearLayout f34524d;

    /* renamed from: e */
    public EditText f34525e;

    /* renamed from: f */
    public TextView f34526f;

    /* renamed from: g */
    public TextView f34527g;

    /* renamed from: h */
    public LinearLayout f34528h;

    /* renamed from: i */
    public TextView f34529i;

    /* renamed from: j */
    public TextView f34530j;

    /* renamed from: k */
    public EditText f34531k;

    /* renamed from: l */
    public TextView f34532l;

    /* renamed from: m */
    public LinearLayout f34533m;

    /* renamed from: n */
    public TextView f34534n;

    /* renamed from: o */
    public TextView f34535o;

    /* renamed from: p */
    public EditText f34536p;

    /* renamed from: q */
    public TextView f34537q;

    /* renamed from: r */
    public Button f34538r;

    /* renamed from: s */
    public View f34539s;

    /* renamed from: t */
    public View f34540t;

    /* renamed from: u */
    public TextView f34541u;

    /* renamed from: v */
    public ViewGroup f34542v;

    /* renamed from: w */
    public SwitchButton f34543w;

    /* renamed from: x */
    public TextView f34544x;

    /* renamed from: y */
    public LinearLayout f34545y;

    /* renamed from: z */
    public SwitchButton f34546z;

    public C10210f0(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.f152666top);
        this.f34521a = relativeLayout;
        this.f34522b = (Button) relativeLayout.findViewById(C8207R.id.btnLeft);
        this.f34523c = (TextView) this.f34521a.findViewById(C8207R.id.tvTitle);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C8207R.id.vRedPachetCount);
        this.f34524d = linearLayout;
        this.f34525e = (EditText) linearLayout.findViewById(C8207R.id.etRedPacketCount);
        this.f34526f = (TextView) this.f34524d.findViewById(C8207R.id.tvRedPacketCountHint);
        this.f34527g = (TextView) view.findViewById(C8207R.id.tvGroupPersonNum);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(C8207R.id.vRedPachetMoney);
        this.f34528h = linearLayout2;
        this.f34529i = (TextView) linearLayout2.findViewById(C8207R.id.tvRedPachetMoney);
        this.f34530j = (TextView) this.f34528h.findViewById(C8207R.id.tvPinTag);
        this.f34531k = (EditText) this.f34528h.findViewById(C8207R.id.etRedPacketMoney);
        this.f34532l = (TextView) this.f34528h.findViewById(C8207R.id.tvRedPacketMoneyHint);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(C8207R.id.vTypeTip);
        this.f34533m = linearLayout3;
        this.f34534n = (TextView) linearLayout3.findViewById(C8207R.id.tvTypeTipCur);
        this.f34535o = (TextView) this.f34533m.findViewById(C8207R.id.tvTypeTipChange);
        this.f34536p = (EditText) view.findViewById(C8207R.id.etRedPacketDesc);
        this.f34537q = (TextView) view.findViewById(C8207R.id.tvShowMoney);
        this.f34538r = (Button) view.findViewById(C8207R.id.btnOk);
        this.f34539s = view.findViewById(C8207R.id.vBtnMask);
        this.f34540t = view.findViewById(C8207R.id.viewLoading);
        this.f34541u = (TextView) view.findViewById(C8207R.id.tvErrorTip);
        this.f34542v = (ViewGroup) view.findViewById(C8207R.id.vgPrize);
        this.f34543w = (SwitchButton) view.findViewById(C8207R.id.cbPrize);
        this.f34544x = (TextView) view.findViewById(C8207R.id.tvPrizeDesc);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(C8207R.id.vgConditions);
        this.f34545y = linearLayout4;
        this.f34546z = (SwitchButton) linearLayout4.findViewById(C8207R.id.cbConditions);
        LinearLayout linearLayout5 = (LinearLayout) view.findViewById(C8207R.id.vgConditionsPanel);
        this.f34509A = linearLayout5;
        this.f34510B = (EditText) linearLayout5.findViewById(C8207R.id.etUsageCount);
        this.f34511C = (EditText) this.f34509A.findViewById(C8207R.id.etNoteCount);
        this.f34512D = (EditText) this.f34509A.findViewById(C8207R.id.etAttentionCount);
        this.f34513E = (EditText) this.f34509A.findViewById(C8207R.id.etCollect);
        this.f34514F = (EditText) this.f34509A.findViewById(C8207R.id.etReadCount);
        this.f34515G = (TextView) view.findViewById(C8207R.id.tv_send_to);
        this.f34516H = (CircleImageView) view.findViewById(C8207R.id.iv_avatar);
        this.f34517I = (ConversationAvatar2) view.findViewById(C8207R.id.iv_icon);
        this.f34518J = (TextView) view.findViewById(C8207R.id.tv_receiver_name);
        this.f34519K = (TextView) view.findViewById(C8207R.id.tv_choose_person);
        this.f34520L = (TextView) view.findViewById(C8207R.id.tvTipRewardFund);
    }
}
