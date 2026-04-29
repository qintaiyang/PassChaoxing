package com.chaoxing.mobile.chat.p217ui;

import ae.C0133a;
import af.C0139f;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.annotation.Nullable;
import ax.C2815a;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.RedPacketForPay;
import com.chaoxing.mobile.chat.bean.RedPacketBless;
import com.chaoxing.mobile.chat.bean.RedPacketCfg;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.widget.C10210f0;
import com.chaoxing.mobile.chat.widget.ConversationAvatar2;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.p230ui.AddGroupNewMember2Activity;
import com.chaoxing.mobile.pay.p242ui.PayFragment;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26119y;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;
import p740le.C37442g;
import p790ns.C38006a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CreateRedPacketFragment extends BaseFragment {

    /* renamed from: x */
    public static final int f32134x = 65521;

    /* renamed from: y */
    public static final int f32135y = 65522;

    /* renamed from: z */
    public static final int f32136z = 65523;

    /* renamed from: e */
    public C10210f0 f32137e;

    /* renamed from: f */
    public String f32138f;

    /* renamed from: h */
    public int f32140h;

    /* renamed from: j */
    public AttRedPacket f32142j;

    /* renamed from: k */
    public int f32143k;

    /* renamed from: m */
    public RedPaperParam f32145m;

    /* renamed from: o */
    public RedPacketBless f32147o;

    /* renamed from: r */
    public Activity f32150r;

    /* renamed from: s */
    public String f32151s;

    /* renamed from: t */
    public ArrayList<String> f32152t;

    /* renamed from: u */
    public int f32153u;

    /* renamed from: v */
    public int f32154v;

    /* renamed from: g */
    public int f32139g = 1;

    /* renamed from: i */
    public ExecutorService f32141i = Executors.newFixedThreadPool(2);

    /* renamed from: l */
    public int f32144l = 0;

    /* renamed from: n */
    public RedPacketCfg f32146n = new RedPacketCfg();

    /* renamed from: p */
    public String f32148p = null;

    /* renamed from: q */
    public Handler f32149q = new Handler();

    /* renamed from: w */
    public TextWatcher f32155w = new C9623b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$a */
    public class ViewOnClickListenerC9622a implements View.OnClickListener {
        public ViewOnClickListenerC9622a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CreateRedPacketFragment.this.f32139g == 3) {
                CreateRedPacketFragment.this.m37110J9();
            } else {
                CreateRedPacketFragment.this.m37109I9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$b */
    public class C9623b implements TextWatcher {
        public C9623b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            CreateRedPacketFragment.this.m37085F9();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            CreateRedPacketFragment.this.f32148p = null;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$c */
    public class C9624c implements InterfaceC40499d<TData<RedPacketCfg>> {
        public C9624c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<RedPacketCfg> tData) {
            if (C26119y.m106919e0(CreateRedPacketFragment.this.getActivity())) {
                return;
            }
            CreateRedPacketFragment.this.f32137e.f34540t.setVisibility(8);
            if (tData == null || tData.getResult() != 1) {
                CreateRedPacketFragment.this.f32146n = new RedPacketCfg();
            } else {
                CreateRedPacketFragment.this.f32146n = tData.getData();
                if (CreateRedPacketFragment.this.f32146n.getShowPrize() == 1) {
                    RedPacketCfg redPacketCfg = CreateRedPacketFragment.this.f32146n;
                    StringBuilder sb2 = new StringBuilder();
                    CreateRedPacketFragment createRedPacketFragment = CreateRedPacketFragment.this;
                    sb2.append(createRedPacketFragment.m37116P9(createRedPacketFragment.f32146n.getPrizeFee()));
                    sb2.append("元");
                    redPacketCfg.setFormartPrizeFee(sb2.toString());
                }
            }
            if (CreateRedPacketFragment.this.f32146n.getFee() == 0) {
                CreateRedPacketFragment.this.f32146n.setFee(20000);
                CreateRedPacketFragment.this.f32146n.setFormartFee("200元");
            }
            if (CreateRedPacketFragment.this.f32146n.getSize() == 0) {
                CreateRedPacketFragment.this.f32146n.setSize(200);
            }
            if (CreateRedPacketFragment.this.f32139g == 3 && CreateRedPacketFragment.this.f32146n.getShowPrize() == 1) {
                CreateRedPacketFragment.this.f32137e.f34542v.setVisibility(0);
                CreateRedPacketFragment.this.m37108H9();
            }
            if (CreateRedPacketFragment.this.f32146n.getPermission() == 1) {
                CreateRedPacketFragment.this.f32137e.f34545y.setVisibility(0);
            }
            if (CreateRedPacketFragment.this.f32139g != 3) {
                C26119y.m106951u0(CreateRedPacketFragment.this.f32150r, CreateRedPacketFragment.this.f32137e.f34525e);
            } else {
                C26119y.m106951u0(CreateRedPacketFragment.this.f32150r, CreateRedPacketFragment.this.f32137e.f34531k);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            CreateRedPacketFragment.this.f32137e.f34540t.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$d */
    public class C9625d implements InterfaceC40498c<TData<RedPacketCfg>> {

        /* renamed from: a */
        public final /* synthetic */ String f32159a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$d$a */
        public class a extends C2815a<TData<RedPacketCfg>> {
            public a() {
            }
        }

        public C9625d(final String val$url) {
            this.f32159a = val$url;
        }

        /* renamed from: a */
        public TData<RedPacketCfg> m37125a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<RedPacketCfg> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f32159a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<RedPacketCfg> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<RedPacketCfg> tDataM37125a = m37125a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM37125a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$e */
    public class RunnableC9626e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9626e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C26119y.m106911a0(CreateRedPacketFragment.this.f32150r, CreateRedPacketFragment.this.f32137e.f34536p);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$f */
    public class C9627f implements InterfaceC40499d<TData<RedPacketBless>> {
        public C9627f() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<RedPacketBless> data) {
            if (C26119y.m106919e0(CreateRedPacketFragment.this.getActivity()) || data == null || data.getResult() != 1) {
                return;
            }
            CreateRedPacketFragment.this.f32147o = data.getData();
            CreateRedPacketFragment.this.m37122Y9();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$g */
    public class C9628g implements InterfaceC40498c<TData<RedPacketBless>> {

        /* renamed from: a */
        public final /* synthetic */ String f32163a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$g$a */
        public class a extends C2815a<TData<RedPacketBless>> {
            public a() {
            }
        }

        public C9628g(final String val$url) {
            this.f32163a = val$url;
        }

        /* renamed from: a */
        public TData<RedPacketBless> m37127a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<RedPacketBless> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f32163a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<RedPacketBless> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<RedPacketBless> tDataM37127a = m37127a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM37127a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$h */
    public class C9629h implements InterfaceC40499d<TMsg<RedPacketForPay>> {
        public C9629h() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TMsg<RedPacketForPay> tMsg) {
            if (C26119y.m106919e0(CreateRedPacketFragment.this.getActivity())) {
                return;
            }
            CreateRedPacketFragment.this.f32137e.f34540t.setVisibility(8);
            if (tMsg == null) {
                C6518a.m23606k(CreateRedPacketFragment.this.f32150r, "创建红包失败").m23623s();
                return;
            }
            if (tMsg.getResult() != 1) {
                String errorMsg = tMsg.getErrorMsg();
                C6518a.m23606k(CreateRedPacketFragment.this.f32150r, TextUtils.isEmpty(errorMsg) ? "创建红包失败" : errorMsg).m23623s();
                return;
            }
            RedPacketForPay msg = tMsg.getMsg();
            CreateRedPacketFragment.this.f32142j = msg;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("params", msg.getParams());
                jSONObject.put("params_sign", msg.getParams_sign());
                String string = jSONObject.toString();
                Intent intent = new Intent(CreateRedPacketFragment.this.f32150r, (Class<?>) PayFragment.class);
                Bundle bundle = new Bundle();
                bundle.putInt("money", CreateRedPacketFragment.this.f32140h);
                bundle.putString("orderInfo", string);
                bundle.putString("orderTitle", CreateRedPacketFragment.this.getString(C8207R.string.send_red_packet));
                bundle.putInt("category", 3);
                bundle.putInt("prize_sign", CreateRedPacketFragment.this.f32137e.f34543w.isChecked() ? 1 : 0);
                bundle.putString("toUid", CreateRedPacketFragment.this.f32138f);
                bundle.putString("id", msg.getId());
                bundle.putString("type", CreateRedPacketFragment.this.f32146n.getPayMent());
                intent.putExtras(bundle);
                C37442g.m153806d(CreateRedPacketFragment.this, intent, 65521);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            CreateRedPacketFragment.this.f32148p = null;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(CreateRedPacketFragment.this.f32150r, "创建红包失败").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$i */
    public class C9630i implements InterfaceC40498c<TMsg<RedPacketForPay>> {

        /* renamed from: a */
        public final /* synthetic */ String f32167a;

        /* renamed from: b */
        public final /* synthetic */ HashMap f32168b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$i$a */
        public class a extends C2815a<TMsg<RedPacketForPay>> {
            public a() {
            }
        }

        public C9630i(final String val$url, final HashMap val$queries) {
            this.f32167a = val$url;
            this.f32168b = val$queries;
        }

        /* renamed from: a */
        public TMsg<RedPacketForPay> m37129a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TMsg<RedPacketForPay> tMsg = (TMsg) C0133a.m638c(C33627c.m135960h(this.f32167a, this.f32168b), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tMsg;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TMsg<RedPacketForPay> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TMsg<RedPacketForPay> tMsgM37129a = m37129a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgM37129a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$j */
    public class ViewOnClickListenerC9631j implements View.OnClickListener {
        public ViewOnClickListenerC9631j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CreateRedPacketFragment.this.f32150r.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$k */
    public class ViewOnClickListenerC9632k implements View.OnClickListener {
        public ViewOnClickListenerC9632k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CreateRedPacketFragment.this.f32148p = null;
            CreateRedPacketFragment createRedPacketFragment = CreateRedPacketFragment.this;
            createRedPacketFragment.f32139g = 3 - createRedPacketFragment.f32139g;
            CreateRedPacketFragment.this.m37119U9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$l */
    public class ViewOnClickListenerC9633l implements View.OnClickListener {
        public ViewOnClickListenerC9633l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CreateRedPacketFragment.this.m37112L9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$m */
    public class C9634m implements TextWatcher {
        public C9634m() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            CreateRedPacketFragment.this.f32148p = null;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String string = s11.toString();
            if (!string.isEmpty()) {
                try {
                    CreateRedPacketFragment.this.f32137e.f34526f.setVisibility(8);
                    if (Integer.parseInt(string) <= CreateRedPacketFragment.this.f32146n.getSize()) {
                        CreateRedPacketFragment.this.f32137e.f34525e.setTextColor(-13421773);
                    } else {
                        throw new NumberFormatException("");
                    }
                } catch (NumberFormatException unused) {
                    CreateRedPacketFragment.this.f32137e.f34525e.setTextColor(-2534840);
                }
            } else {
                CreateRedPacketFragment.this.f32137e.f34526f.setVisibility(0);
            }
            CreateRedPacketFragment.this.m37085F9();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$n */
    public class C9635n implements InputFilter {
        public C9635n() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            String string = source.toString();
            String string2 = dest.toString();
            if (string2.length() == 0 && string.equals(C3734b.f7400h)) {
                return "0" + string;
            }
            if (string2.contains(C3734b.f7400h) && string2.length() - string2.indexOf(C3734b.f7400h) > 2 && CreateRedPacketFragment.this.f32137e.f34531k.getSelectionStart() > string2.indexOf(C3734b.f7400h)) {
                return "";
            }
            return string;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$o */
    public class C9636o implements TextWatcher {
        public C9636o() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            CreateRedPacketFragment.this.f32148p = null;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String string = s11.toString();
            if (!string.isEmpty()) {
                try {
                    CreateRedPacketFragment.this.f32137e.f34532l.setVisibility(8);
                    CreateRedPacketFragment.this.f32137e.f34531k.setTextColor(-13421773);
                    int iM37111K9 = CreateRedPacketFragment.this.m37111K9(string);
                    int i11 = 1;
                    if (CreateRedPacketFragment.this.f32139g != 1) {
                        int iM37117Q9 = CreateRedPacketFragment.this.m37117Q9();
                        if (iM37117Q9 != 0) {
                            i11 = iM37117Q9;
                        }
                        iM37111K9 = new BigDecimal(iM37111K9).multiply(new BigDecimal(i11)).intValue();
                    }
                    if (iM37111K9 <= CreateRedPacketFragment.this.m37114N9()) {
                        CreateRedPacketFragment.this.m37123Z9(iM37111K9);
                    } else {
                        throw new NumberFormatException("");
                    }
                } catch (NumberFormatException unused) {
                    CreateRedPacketFragment.this.f32137e.f34531k.setTextColor(-2534840);
                }
            } else {
                CreateRedPacketFragment.this.f32137e.f34532l.setVisibility(0);
            }
            CreateRedPacketFragment.this.m37085F9();
            CreateRedPacketFragment.this.m37108H9();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$p */
    public class C9637p implements TextWatcher {
        public C9637p() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            CreateRedPacketFragment.this.f32148p = null;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$q */
    public class C9638q implements CompoundButton.OnCheckedChangeListener {
        public C9638q() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CreateRedPacketFragment.this.m37085F9();
            CreateRedPacketFragment.this.m37122Y9();
            CreateRedPacketFragment.this.m37108H9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateRedPacketFragment$r */
    public class C9639r implements CompoundButton.OnCheckedChangeListener {
        public C9639r() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                CreateRedPacketFragment.this.f32137e.f34509A.setVisibility(0);
            } else {
                CreateRedPacketFragment.this.f32137e.f34509A.setVisibility(8);
            }
            CreateRedPacketFragment.this.m37085F9();
        }
    }

    /* renamed from: S9 */
    private void m37086S9() {
        if (this.f32139g != 3) {
            int i11 = this.f32144l;
            if (i11 > 0) {
                this.f32137e.f34527g.setText(this.f32143k == C10883e.f36853f ? String.format("本小组共%d人", Integer.valueOf(i11)) : String.format(getString(C8207R.string.red_packet_group_person), Integer.valueOf(this.f32144l)));
            } else {
                this.f32137e.f34527g.setVisibility(8);
            }
            m37119U9();
            this.f32137e.f34525e.requestFocus();
            return;
        }
        this.f32137e.f34524d.setVisibility(8);
        this.f32137e.f34527g.setVisibility(8);
        this.f32137e.f34533m.setVisibility(8);
        this.f32137e.f34529i.setText(getString(C8207R.string.red_packet_total_sum));
        this.f32137e.f34530j.setVisibility(8);
        this.f32137e.f34531k.requestFocus();
    }

    /* renamed from: T9 */
    private void m37087T9() {
        this.f32137e.f34522b.setOnClickListener(new ViewOnClickListenerC9631j());
        this.f32137e.f34535o.setOnClickListener(new ViewOnClickListenerC9632k());
        this.f32137e.f34538r.setOnClickListener(new ViewOnClickListenerC9633l());
        this.f32137e.f34538r.setClickable(false);
        this.f32137e.f34525e.addTextChangedListener(new C9634m());
        this.f32137e.f34531k.setFilters(new InputFilter[]{new C9635n()});
        this.f32137e.f34531k.addTextChangedListener(new C9636o());
        this.f32137e.f34536p.addTextChangedListener(new C9637p());
        this.f32137e.f34510B.addTextChangedListener(this.f32155w);
        this.f32137e.f34511C.addTextChangedListener(this.f32155w);
        this.f32137e.f34512D.addTextChangedListener(this.f32155w);
        this.f32137e.f34513E.addTextChangedListener(this.f32155w);
        this.f32137e.f34514F.addTextChangedListener(this.f32155w);
        this.f32137e.f34543w.setOnCheckedChangeListener(new C9638q());
        this.f32137e.f34546z.setOnCheckedChangeListener(new C9639r());
        this.f32137e.f34519K.setOnClickListener(new ViewOnClickListenerC9622a());
    }

    /* renamed from: V9 */
    private void m37088V9() {
        String strM87113j7 = C21883s.m87113j7(this.f32150r);
        this.f32137e.f34540t.setVisibility(0);
        C40496a.m164887c().m31224b(new C9625d(strM87113j7), this.f32141i).mo31205b(new C9624c());
        this.f32149q.postDelayed(new RunnableC9626e(), 100L);
        m37120W9();
    }

    /* renamed from: E9 */
    public void m37106E9() {
        int i11;
        String string = this.f32137e.f34525e.getText().toString();
        if (!string.isEmpty()) {
            try {
                if (Integer.parseInt(string) > this.f32146n.getSize()) {
                    this.f32137e.f34541u.setVisibility(0);
                    this.f32137e.f34541u.setText("一次最多可发" + this.f32146n.getSize() + "个红包");
                    m37123Z9(0);
                    return;
                }
            } catch (NumberFormatException unused) {
                m37123Z9(0);
            }
        }
        String string2 = this.f32137e.f34531k.getText().toString();
        if (string2.isEmpty()) {
            m37123Z9(0);
        } else {
            try {
                this.f32137e.f34531k.setTextColor(-13421773);
                int iM37111K9 = m37111K9(string2);
                if (this.f32139g != 1) {
                    int iM37117Q9 = m37117Q9();
                    if (iM37117Q9 == 0) {
                        iM37117Q9 = 1;
                    }
                    iM37111K9 = new BigDecimal(iM37111K9).multiply(new BigDecimal(iM37117Q9)).intValue();
                }
                if (iM37111K9 > m37114N9()) {
                    this.f32137e.f34541u.setVisibility(0);
                    this.f32137e.f34541u.setText("单次支付总额不可超过" + m37115O9());
                    m37123Z9(0);
                    return;
                }
                m37123Z9(iM37111K9);
            } catch (NumberFormatException unused2) {
                m37123Z9(0);
            }
        }
        int iM37117Q92 = m37117Q9();
        if (this.f32139g != 1 || (i11 = this.f32140h) <= 0 || iM37117Q92 <= 0 || i11 >= iM37117Q92) {
            this.f32137e.f34541u.setVisibility(8);
            return;
        }
        this.f32137e.f34541u.setVisibility(0);
        this.f32137e.f34541u.setText("单个红包金额不可低于0.01元");
        m37123Z9(0);
    }

    /* renamed from: G9 */
    public final boolean m37107G9() {
        RedPaperParam redPaperParam;
        if (!this.f32137e.f34546z.isChecked() || (redPaperParam = this.f32145m) == null) {
            return true;
        }
        RedPaperParam.Permission permission = redPaperParam.getPermission();
        if (permission == null) {
            permission = new RedPaperParam.Permission();
            this.f32145m.setPermission(permission);
        }
        UserFlowerData flower = permission.getFlower();
        if (flower == null) {
            flower = new UserFlowerData();
            permission.setFlower(flower);
        }
        flower.setPv(m37113M9(this.f32137e.f34510B));
        flower.setNoteCount(m37113M9(this.f32137e.f34511C));
        flower.setFolowCount(m37113M9(this.f32137e.f34512D));
        flower.setSubCount(m37113M9(this.f32137e.f34513E));
        flower.setReadDuration(m37113M9(this.f32137e.f34514F) * 60);
        return (((flower.getPv() + flower.getNoteCount()) + flower.getFolowCount()) + flower.getSubCount()) + flower.getReadDuration() != 0;
    }

    /* renamed from: H9 */
    public final void m37108H9() {
        this.f32137e.f34520L.setVisibility(this.f32137e.f34542v.getVisibility() == 0 && !this.f32137e.f34543w.isChecked() && this.f32139g == 3 && this.f32140h > 20000 ? 0 : 8);
    }

    /* renamed from: I9 */
    public final void m37109I9() {
        Intent intent = new Intent(this.f32150r, (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra("title", this.f32150r.getString(C8207R.string.red_packet_choose_group_chat));
        intent.putExtra(C10883e.f36843a, C10883e.f36866l0);
        startActivityForResult(intent, 65523);
    }

    /* renamed from: J9 */
    public final void m37110J9() {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(this.f32150r, (Class<?>) AddGroupNewMember2Activity.class);
        C38006a.m156581c(new ArrayList());
        bundle.putParcelableArrayList("selectedDeptItems", new ArrayList<>());
        bundle.putInt("NEWJSP", 1);
        bundle.putBoolean("onlyChoicePerson", false);
        bundle.putInt(C10883e.f36843a, C10883e.f36871o);
        bundle.putString("pageTitle", this.f32150r.getString(C8207R.string.red_packet_choose_person));
        intent.putExtras(bundle);
        startActivityForResult(intent, 65522);
    }

    /* renamed from: K9 */
    public final int m37111K9(String yuan) {
        try {
            return new BigDecimal(yuan).multiply(new BigDecimal(100)).intValue();
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: L9 */
    public final void m37112L9() {
        String str;
        String str2;
        String strTrim = this.f32137e.f34536p.getText().toString().trim();
        if (this.f32137e.f34543w.isChecked() && TextUtils.isEmpty(strTrim)) {
            C6518a.m23606k(this.f32150r, "奖金说明不能为空").m23623s();
            return;
        }
        String strM87147lb = C21883s.m87147lb();
        this.f32137e.f34540t.setVisibility(0);
        if (TextUtils.isEmpty(strTrim)) {
            strTrim = this.f32137e.f34536p.getHint().toString();
        }
        int iM37117Q9 = m37117Q9();
        int iIntValue = this.f32139g != 1 ? new BigDecimal(this.f32140h).divide(new BigDecimal(iM37117Q9), 0, 4).intValue() : 0;
        if (this.f32148p == null) {
            this.f32148p = UUID.randomUUID().toString();
        }
        HashMap map = new HashMap();
        map.put("packetType", this.f32139g + "");
        int i11 = this.f32139g;
        if (i11 == 1 || i11 == 3) {
            str = this.f32140h + "";
        } else {
            str = "";
        }
        map.put("total_fee", str);
        if (this.f32139g == 1) {
            str2 = "";
        } else {
            str2 = iIntValue + "";
        }
        map.put("fee", str2);
        map.put("size", iM37117Q9 + "");
        map.put("title", strTrim + "");
        map.put("attachs", this.f32145m != null ? C41243d.m166798a().m107913D(this.f32145m) : "");
        map.put("uuid", this.f32148p);
        C40496a.m164887c().m31224b(new C9630i(strM87147lb, map), this.f32141i).mo31205b(new C9629h());
        C26119y.m106911a0(this.f32150r, this.f32137e.f34536p);
    }

    /* renamed from: N9 */
    public final int m37114N9() {
        return this.f32137e.f34543w.isChecked() ? this.f32146n.getPrizeFee() : this.f32146n.getFee();
    }

    /* renamed from: O9 */
    public final String m37115O9() {
        return this.f32137e.f34543w.isChecked() ? this.f32146n.getFormartPrizeFee() : this.f32146n.getFormartFee();
    }

    /* renamed from: P9 */
    public String m37116P9(int money) {
        return new DecimalFormat(",##0.00").format(new BigDecimal(money).divide(new BigDecimal(100), 2, 4).doubleValue());
    }

    /* renamed from: Q9 */
    public final int m37117Q9() {
        if (this.f32139g == 3) {
            return 1;
        }
        try {
            return Integer.parseInt(this.f32137e.f34525e.getText().toString());
        } catch (NumberFormatException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: R9 */
    public int m37118R9(double money) {
        return new BigDecimal(money).setScale(0, 4).intValue();
    }

    /* renamed from: U9 */
    public final void m37119U9() {
        int iM37117Q9;
        if (this.f32139g == 1) {
            this.f32137e.f34529i.setText(getString(C8207R.string.red_packet_total_sum));
            this.f32137e.f34530j.setVisibility(0);
            int i11 = this.f32140h;
            if (i11 > 0) {
                this.f32137e.f34531k.setText(m37116P9(i11));
            }
            this.f32137e.f34534n.setText(getString(C8207R.string.is_hand_air_red_packet));
            this.f32137e.f34535o.setText(getString(C8207R.string.change_common_red_packet));
            return;
        }
        this.f32137e.f34529i.setText(getString(C8207R.string.red_packet_single_amount));
        this.f32137e.f34530j.setVisibility(8);
        if (this.f32140h > 0 && (iM37117Q9 = m37117Q9()) > 1) {
            BigDecimal bigDecimalDivide = new BigDecimal(this.f32140h).divide(new BigDecimal(iM37117Q9), 0, 4);
            int iIntValue = bigDecimalDivide.intValue();
            this.f32140h = bigDecimalDivide.multiply(new BigDecimal(iM37117Q9)).intValue();
            this.f32137e.f34531k.setText(m37116P9(iIntValue));
            this.f32137e.f34537q.setText("￥" + m37116P9(this.f32140h));
        }
        this.f32137e.f34534n.setText(getString(C8207R.string.is_common_red_packet));
        this.f32137e.f34535o.setText(getString(C8207R.string.change_hand_air_red_packet));
    }

    /* renamed from: W9 */
    public final void m37120W9() {
        C40496a.m164887c().m31224b(new C9628g(C21883s.m87098i7(this.f32150r)), this.f32141i).mo31205b(new C9627f());
    }

    /* renamed from: X9 */
    public void m37121X9() {
        Intent intent = new Intent();
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(19);
        attachment.setAtt_red_packet(this.f32142j);
        intent.putExtra("attachment", attachment);
        intent.putExtra("packetType", this.f32139g);
        intent.putExtra("attachs", this.f32145m);
        this.f32150r.setResult(-1, intent);
        this.f32150r.finish();
    }

    /* renamed from: Y9 */
    public final void m37122Y9() {
        String bless;
        if (this.f32137e.f34543w.isChecked()) {
            bless = this.f32147o.getPrizeBless();
        } else {
            this.f32137e.f34544x.setVisibility(8);
            bless = null;
        }
        if (TextUtils.isEmpty(bless)) {
            bless = this.f32147o.getBless();
        }
        this.f32137e.f34536p.setHint(bless);
    }

    /* renamed from: Z9 */
    public void m37123Z9(int money) {
        this.f32140h = money;
        this.f32137e.f34537q.setText("￥" + m37116P9(this.f32140h));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f32141i.shutdownNow();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m37085F9() {
        int i11;
        m37106E9();
        int iM37117Q9 = m37117Q9();
        if (iM37117Q9 >= 1 && iM37117Q9 <= this.f32146n.getSize() && (i11 = this.f32140h) > 0 && i11 <= m37114N9() && iM37117Q9 <= this.f32140h && m37107G9()) {
            this.f32137e.f34539s.setVisibility(8);
            this.f32137e.f34538r.setBackgroundResource(C8207R.drawable.bg_btn_quit_group);
            this.f32137e.f34538r.setClickable(true);
        } else {
            this.f32137e.f34539s.setVisibility(0);
            this.f32137e.f34538r.setBackgroundResource(C8207R.drawable.bg_btn_packet_disable);
            this.f32137e.f34538r.setClickable(false);
        }
    }

    /* renamed from: M9 */
    public final int m37113M9(EditText editText) {
        try {
            return Integer.parseInt(editText.getText().toString().trim());
        } catch (NumberFormatException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f32137e.f34523c.setText(getString(C8207R.string.send_red_packet));
        int i11 = this.f32143k;
        if (i11 != C10883e.f36853f && i11 != C10883e.f36851e && i11 != C10883e.f36822F && i11 != C10883e.f36852e0 && this.f32144l == 0 && TextUtils.isEmpty(this.f32138f)) {
            C6518a.m23606k(this.f32150r, "获取信息失败！").m23623s();
            this.f32150r.finish();
            return;
        }
        if (!TextUtils.isEmpty(this.f32138f)) {
            this.f32139g = 3;
            this.f32137e.f34516H.setVisibility(0);
            this.f32137e.f34517I.setVisibility(8);
            C26119y.m106942q(this.f32150r, this.f32151s, this.f32137e.f34516H, C25727R.drawable.icon_user_head_portrait);
        } else {
            this.f32137e.f34516H.setVisibility(8);
            this.f32137e.f34517I.setVisibility(0);
            if (this.f32153u == 11) {
                ConversationAvatar2 conversationAvatar2 = this.f32137e.f34517I;
                int i12 = this.f32154v;
                if (i12 <= 0) {
                    i12 = C8207R.drawable.resource_course_logo;
                }
                conversationAvatar2.setImageResource(i12);
            } else {
                this.f32137e.f34517I.setImage(this.f32152t);
            }
        }
        RedPaperParam redPaperParam = this.f32145m;
        if (redPaperParam != null) {
            this.f32137e.f34518J.setText(redPaperParam.getName());
        }
        m37086S9();
        m37087T9();
        m37088V9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        ConversationInfo conversationInfo;
        ContactPersonInfo contactPersonInfo;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65521) {
            if (resultCode == -1) {
                m37121X9();
                return;
            }
            return;
        }
        if (requestCode == 65522) {
            if (resultCode == -1) {
                ArrayList<ContactPersonInfo> parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra2 == null) {
                    parcelableArrayListExtra2 = C38006a.m156580b(true);
                }
                if (parcelableArrayListExtra2 != null && !parcelableArrayListExtra2.isEmpty() && (contactPersonInfo = parcelableArrayListExtra2.get(0)) != null) {
                    this.f32138f = contactPersonInfo.getUid();
                    this.f32137e.f34518J.setText(contactPersonInfo.getShowName());
                    C26119y.m106942q(this.f32150r, contactPersonInfo.getPic(), this.f32137e.f34516H, C25727R.drawable.icon_user_head_portrait);
                    RedPaperParam redPaperParam = this.f32145m;
                    if (redPaperParam != null) {
                        redPaperParam.setSid(contactPersonInfo.getUid());
                        this.f32145m.setName(contactPersonInfo.getShowName());
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65523 && resultCode == -1 && (parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems")) != null && !parcelableArrayListExtra.isEmpty() && (conversationInfo = (ConversationInfo) parcelableArrayListExtra.get(0)) != null) {
            C0139f c0139fM33295m0 = C8717g0.m33295m0(conversationInfo.getId());
            this.f32137e.f34518J.setText(conversationInfo.getTitle());
            if (conversationInfo.getType() == 11) {
                if (C8768q1.m33755k1(c0139fM33295m0)) {
                    this.f32137e.f34517I.setImageResource(C8207R.drawable.icon_class_chat);
                } else {
                    this.f32137e.f34517I.setImageResource(C8207R.drawable.resource_course_logo);
                }
            } else {
                this.f32137e.f34517I.setImage(C8768q1.m33733O0(this.f32150r).m33813I0(c0139fM33295m0, new ArrayList()));
            }
            RedPaperParam redPaperParam2 = this.f32145m;
            if (redPaperParam2 != null) {
                redPaperParam2.setSid(conversationInfo.getId());
                this.f32145m.setName(conversationInfo.getTitle());
            }
            EMGroup eMGroupM33298n0 = C8717g0.m33298n0(conversationInfo.getId());
            if (eMGroupM33298n0 != null) {
                this.f32144l = C8717g0.m33289k0(eMGroupM33298n0);
                m37086S9();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f32150r = getActivity();
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(activity.getWindow(), C8104e.m30969l().m30982p(), -2534840, false);
        } else {
            C8163b.m31317j(activity.getWindow(), -2534840, false);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f32143k = arguments.getInt(C10883e.f36843a);
            this.f32144l = arguments.getInt("memberCount");
            String string = arguments.getString("emGroupId");
            this.f32145m = (RedPaperParam) arguments.getParcelable("attachs");
            this.f32151s = arguments.getString("pic");
            this.f32152t = arguments.getStringArrayList("listPic");
            this.f32153u = arguments.getInt("chatType");
            this.f32154v = arguments.getInt("imageResource");
            if (!TextUtils.isEmpty(string)) {
                EMGroup eMGroupM33298n0 = C8717g0.m33298n0(string);
                if (eMGroupM33298n0 == null) {
                    C6518a.m23606k(this.f32150r, getString(C8207R.string.fail_to_get_group_chat_info)).m23623s();
                    this.f32150r.finish();
                    return;
                }
                this.f32144l = C8717g0.m33289k0(eMGroupM33298n0);
            } else {
                this.f32138f = arguments.getString("personId");
            }
            RedPacketBless redPacketBless = new RedPacketBless();
            this.f32147o = redPacketBless;
            redPacketBless.setBless(getString(C8207R.string.red_packet_default_tip));
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_create_red_packet, (ViewGroup) null);
        this.f32137e = new C10210f0(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f32148p = null;
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
