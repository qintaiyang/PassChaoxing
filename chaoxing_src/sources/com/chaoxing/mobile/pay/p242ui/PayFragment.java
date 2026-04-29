package com.chaoxing.mobile.pay.p242ui;

import ae.C0133a;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import ax.C2815a;
import com.alipay.sdk.app.PayTask;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.RedPacketPayStatusInfo;
import com.chaoxing.mobile.util.C22775j0;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.p447mm.opensdk.modelpay.PayReq;
import com.tencent.p447mm.opensdk.openapi.IWXAPI;
import com.tencent.p447mm.opensdk.openapi.WXAPIFactory;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p1019vk.C40760a;
import p1053wk.C41212a;
import p1063wv.C41243d;
import p624he.C33627c;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PayFragment extends BaseFragment {

    /* renamed from: M */
    public static ExecutorService f74809M = Executors.newSingleThreadExecutor();

    /* renamed from: N */
    public static ExecutorService f74810N = Executors.newSingleThreadExecutor();

    /* renamed from: A */
    public String f74811A;

    /* renamed from: B */
    public String f74812B;

    /* renamed from: C */
    public String f74813C;

    /* renamed from: D */
    public int f74814D;

    /* renamed from: E */
    public IWXAPI f74815E;

    /* renamed from: H */
    public String f74818H;

    /* renamed from: I */
    public String f74819I;

    /* renamed from: J */
    public Activity f74820J;

    /* renamed from: L */
    public String f74822L;

    /* renamed from: e */
    public Button f74823e;

    /* renamed from: f */
    public TextView f74824f;

    /* renamed from: g */
    public Button f74825g;

    /* renamed from: h */
    public TextView f74826h;

    /* renamed from: i */
    public View f74827i;

    /* renamed from: j */
    public LinearLayout f74828j;

    /* renamed from: k */
    public CheckBox f74829k;

    /* renamed from: l */
    public TextView f74830l;

    /* renamed from: m */
    public View f74831m;

    /* renamed from: n */
    public LinearLayout f74832n;

    /* renamed from: o */
    public CheckBox f74833o;

    /* renamed from: p */
    public View f74834p;

    /* renamed from: q */
    public TextView f74835q;

    /* renamed from: r */
    public CheckBox f74836r;

    /* renamed from: s */
    public LinearLayout f74837s;

    /* renamed from: t */
    public CheckBox f74838t;

    /* renamed from: u */
    public Button f74839u;

    /* renamed from: v */
    public View f74840v;

    /* renamed from: w */
    public TextView f74841w;

    /* renamed from: x */
    public int f74842x;

    /* renamed from: y */
    public String f74843y;

    /* renamed from: z */
    public int f74844z;

    /* renamed from: F */
    public Handler f74816F = new Handler();

    /* renamed from: G */
    public int f74817G = 3;

    /* renamed from: K */
    public boolean f74821K = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$a */
    public class C20278a implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ int f74845a;

        public C20278a(final int val$type) {
            this.f74845a = val$type;
        }

        /* renamed from: a */
        public String m80346a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM86823P6 = C21883s.m86823P6();
            if (TextUtils.isEmpty(strM86823P6)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(PayFragment.this.f74843y);
                HashMap map = new HashMap();
                String str = "";
                map.put("versionType", C0112b.m561b() ? "" : "1");
                map.put("type", this.f74845a + "");
                map.put("params", jSONObject.optString("params"));
                map.put("chparams", jSONObject.optString("chparams"));
                map.put("params_sign", jSONObject.optString("params_sign"));
                map.put("chparams_sign", jSONObject.optString("chparams_sign"));
                map.put("uuid", PayFragment.this.f74822L);
                map.put("prize_sign", PayFragment.this.f74814D + "");
                if (PayFragment.this.f74818H != null) {
                    str = PayFragment.this.f74818H;
                }
                map.put("toUid", str);
                String strM135960h = C33627c.m135960h(strM86823P6, map);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return strM135960h;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM80346a = m80346a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM80346a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$b */
    public class C20279b implements InterfaceC40499d<Map<String, String>> {
        public C20279b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Map<String, String> rawResult) {
            C40760a c40760a = new C40760a(rawResult);
            String strM165632c = c40760a.m165632c();
            if (TextUtils.equals(c40760a.m165633d(), "9000")) {
                PayFragment.this.m80344W9(strM165632c);
                PayFragment.this.m80341T9(true, null);
            }
            PayFragment.this.m80345X9();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            PayFragment.this.m80345X9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$c */
    public class C20280c implements InterfaceC40498c<Map<String, String>> {

        /* renamed from: a */
        public final /* synthetic */ Map f74848a;

        public C20280c(final Map val$mapParms) {
            this.f74848a = val$mapParms;
        }

        /* renamed from: a */
        public Map<String, String> m80348a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Map<String, String> mapPayV2 = new PayTask(PayFragment.this.f74820J).payV2((String) this.f74848a.get("sa"), true);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return mapPayV2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Map<String, String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Map<String, String> mapM80348a = m80348a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return mapM80348a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$d */
    public class C20281d implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f74850a;

        /* renamed from: b */
        public final /* synthetic */ HashMap f74851b;

        public C20281d(final String val$url, final HashMap val$queries) {
            this.f74850a = val$url;
            this.f74851b = val$queries;
        }

        /* renamed from: a */
        public Void m80349a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C33627c.m135960h(this.f74850a, this.f74851b);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM80349a = m80349a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM80349a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$e */
    public class C20282e implements InterfaceC40499d<TMsg<RedPacketPayStatusInfo>> {
        public C20282e() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TMsg<RedPacketPayStatusInfo> tMsg) {
            if (C26119y.m106919e0(PayFragment.this.getContext())) {
                return;
            }
            if (tMsg == null) {
                PayFragment.this.m80341T9(false, null);
                return;
            }
            if (tMsg.getResult() != 1) {
                PayFragment.this.m80341T9(false, tMsg.getErrorMsg());
            } else if (tMsg.getMsg().getPayStatus() == 1) {
                PayFragment.this.m80341T9(true, null);
            } else {
                PayFragment.this.m80341T9(false, null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            PayFragment.this.m80341T9(false, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$f */
    public class C20283f implements InterfaceC40498c<TMsg<RedPacketPayStatusInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f74854a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$f$a */
        public class a extends C2815a<TMsg<RedPacketPayStatusInfo>> {
            public a() {
            }
        }

        public C20283f(final String val$url) {
            this.f74854a = val$url;
        }

        /* renamed from: a */
        public TMsg<RedPacketPayStatusInfo> m80351a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TMsg<RedPacketPayStatusInfo> tMsg = (TMsg) C0133a.m638c(C33627c.m135959g(this.f74854a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tMsg;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TMsg<RedPacketPayStatusInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TMsg<RedPacketPayStatusInfo> tMsgM80351a = m80351a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgM80351a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$g */
    public class DialogInterfaceOnClickListenerC20284g implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20284g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$h */
    public class ViewOnClickListenerC20285h implements View.OnClickListener {
        public ViewOnClickListenerC20285h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PayFragment.this.f74820J.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$i */
    public class ViewOnClickListenerC20286i implements View.OnClickListener {
        public ViewOnClickListenerC20286i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!PayFragment.this.f74829k.isChecked()) {
                PayFragment.this.f74822L = UUID.randomUUID().toString();
            }
            PayFragment.this.m80334M9();
            PayFragment.this.f74829k.setChecked(true);
            PayFragment.this.m80339R9(3);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$j */
    public class ViewOnClickListenerC20287j implements View.OnClickListener {
        public ViewOnClickListenerC20287j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (PayFragment.this.f74814D == 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (!PayFragment.this.f74833o.isChecked()) {
                PayFragment.this.f74822L = UUID.randomUUID().toString();
            }
            PayFragment.this.m80334M9();
            PayFragment.this.f74833o.setChecked(true);
            PayFragment.this.m80339R9(1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$k */
    public class ViewOnClickListenerC20288k implements View.OnClickListener {
        public ViewOnClickListenerC20288k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (PayFragment.this.f74814D == 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (!PayFragment.this.f74838t.isChecked()) {
                PayFragment.this.f74822L = UUID.randomUUID().toString();
            }
            PayFragment.this.m80334M9();
            PayFragment.this.f74838t.setChecked(true);
            PayFragment.this.m80339R9(2);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$l */
    public class ViewOnClickListenerC20289l implements View.OnClickListener {
        public ViewOnClickListenerC20289l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PayFragment.this.m80342U9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$m */
    public class C20290m implements InterfaceC40499d<TMsg<String>> {
        public C20290m() {
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onComplete(TMsg<String> tMsg) throws NumberFormatException {
            int i11;
            boolean z11;
            if (C26119y.m106919e0(PayFragment.this.getActivity())) {
                return;
            }
            PayFragment.this.f74840v.setVisibility(8);
            PayFragment.this.f74827i.setVisibility(0);
            PayFragment.this.f74839u.setVisibility(0);
            if (tMsg != null && tMsg.getResult() == 1) {
                try {
                    i11 = Integer.parseInt(tMsg.getMsg());
                } catch (Exception e11) {
                    e = e11;
                    i11 = 0;
                }
                try {
                    z11 = i11 >= PayFragment.this.f74842x;
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    PayFragment.this.f74830l.setText(String.format(PayFragment.this.getString(C8207R.string.message_current_balance), PayFragment.this.m80335N9(i11)));
                    if (z11) {
                    }
                }
                PayFragment.this.f74830l.setText(String.format(PayFragment.this.getString(C8207R.string.message_current_balance), PayFragment.this.m80335N9(i11)));
                if (z11) {
                    if (PayFragment.this.f74842x == 0) {
                        PayFragment.this.m80340S9(3);
                        return;
                    } else {
                        PayFragment payFragment = PayFragment.this;
                        payFragment.m80340S9(payFragment.f74817G);
                        return;
                    }
                }
                PayFragment.this.f74828j.setClickable(false);
                PayFragment.this.f74831m.setVisibility(0);
                if (PayFragment.this.f74817G == 3) {
                    if (TextUtils.isEmpty(PayFragment.this.f74811A) || PayFragment.this.f74811A.contains("1")) {
                        PayFragment.this.f74817G = 1;
                    } else if (PayFragment.this.f74811A.contains("2")) {
                        PayFragment.this.f74817G = 2;
                    } else {
                        PayFragment.this.m80334M9();
                        PayFragment.this.f74817G = -1;
                    }
                }
                PayFragment payFragment2 = PayFragment.this;
                payFragment2.m80340S9(payFragment2.f74817G);
                return;
            }
            i11 = 0;
            PayFragment.this.f74830l.setText(String.format(PayFragment.this.getString(C8207R.string.message_current_balance), PayFragment.this.m80335N9(i11)));
            if (z11) {
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$n */
    public class C20291n implements InterfaceC40498c<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f74864a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$n$a */
        public class a extends C2815a<TMsg<String>> {
            public a() {
            }
        }

        public C20291n(final String val$url) {
            this.f74864a = val$url;
        }

        /* renamed from: a */
        public TMsg<String> m80353a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TMsg<String> tMsg = (TMsg) C0133a.m638c(C33627c.m135959g(this.f74864a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tMsg;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TMsg<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TMsg<String> tMsgM80353a = m80353a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgM80353a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$o */
    public class DialogInterfaceOnClickListenerC20292o implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20292o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            PayFragment.this.m80343V9(3);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$p */
    public class C20293p implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ int f74868a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$p$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PayFragment.this.f74840v.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.pay.ui.PayFragment$p$b */
        public class b extends C2815a<HashMap<String, String>> {
            public b() {
            }
        }

        public C20293p(final int val$type) {
            this.f74868a = val$type;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            if (C26119y.m106919e0(PayFragment.this.getActivity())) {
                return;
            }
            PayFragment.this.f74816F.postDelayed(new a(), 1500L);
            if (TextUtils.isEmpty(s11)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(s11);
                if (jSONObject.optInt("result") != 1) {
                    PayFragment.this.m80341T9(false, jSONObject.optString("errorMsg"));
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
                int i11 = this.f74868a;
                if (i11 == 1) {
                    PayFragment.this.m80338Q9(jSONObjectOptJSONObject);
                    PayFragment.this.f74821K = true;
                    return;
                }
                if (i11 == 2) {
                    PayFragment.this.m80337P9((Map) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.toString(), new b().m2969g()));
                    PayFragment.this.f74821K = false;
                    return;
                }
                if (i11 == 3) {
                    if (PayFragment.this.f74844z == 3) {
                        PayFragment.this.m80345X9();
                    } else {
                        PayFragment.this.m80341T9(true, null);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                PayFragment.this.m80341T9(false, null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            PayFragment.this.m80341T9(false, null);
        }
    }

    /* renamed from: N9 */
    public String m80335N9(int money) {
        return new DecimalFormat("¥,###.##").format(money / 100.0d);
    }

    /* renamed from: V9 */
    public void m80343V9(final int type) {
        if (type != 1 || m80333L9()) {
            this.f74841w.setText(C8207R.string.common_please_wait);
            this.f74840v.setVisibility(0);
            C40496a.m164887c().m31224b(new C20278a(type), f74809M).mo31205b(new C20293p(type));
        }
    }

    private void initView(View view) {
        this.f74823e = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f74824f = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f74825g = (Button) view.findViewById(C8207R.id.btnRight);
        this.f74826h = (TextView) view.findViewById(C8207R.id.tvMoney);
        this.f74827i = view.findViewById(C8207R.id.vMain);
        this.f74828j = (LinearLayout) view.findViewById(C8207R.id.vg_wallet_pay);
        this.f74829k = (CheckBox) view.findViewById(C8207R.id.cb_wallet_selected);
        this.f74830l = (TextView) view.findViewById(C8207R.id.tv_balances);
        this.f74831m = view.findViewById(C8207R.id.vWalletMask);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C8207R.id.vg_wx_pay);
        this.f74832n = linearLayout;
        this.f74833o = (CheckBox) linearLayout.findViewById(C8207R.id.cb_wx_selected);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(C8207R.id.vg_ali_pay);
        this.f74837s = linearLayout2;
        this.f74838t = (CheckBox) linearLayout2.findViewById(C8207R.id.cb_ali_selected);
        this.f74839u = (Button) view.findViewById(C8207R.id.btnOk);
        this.f74840v = view.findViewById(C8207R.id.viewLoading);
        this.f74841w = (TextView) view.findViewById(C8207R.id.tvLoading);
        this.f74824f.setText("支付");
        this.f74823e.setVisibility(0);
        this.f74823e.setOnClickListener(new ViewOnClickListenerC20285h());
        if (C39327a.f143038p) {
            this.f74832n.setVisibility(8);
        }
    }

    /* renamed from: L9 */
    public boolean m80333L9() {
        if (!this.f74815E.isWXAppInstalled()) {
            C6518a.m23606k(this.f74820J, "您还未安装微信").m23623s();
            return false;
        }
        if (this.f74815E.getWXAppSupportAPI() >= 620823808) {
            return true;
        }
        C6518a.m23606k(this.f74820J, "微信版本过低，请升级微信客户端").m23623s();
        return false;
    }

    /* renamed from: M9 */
    public final void m80334M9() {
        this.f74829k.setChecked(false);
        this.f74833o.setChecked(false);
        this.f74838t.setChecked(false);
    }

    /* renamed from: O9 */
    public final void m80336O9() {
        C40496a.m164887c().m31224b(new C20291n(C21883s.m87280u9(this.f74820J)), f74809M).mo31205b(new C20290m());
    }

    /* renamed from: Q9 */
    public void m80338Q9(JSONObject jsonParms) {
        try {
            PayReq payReq = new PayReq();
            payReq.appId = jsonParms.getString("appid");
            payReq.partnerId = jsonParms.getString("partnerid");
            payReq.prepayId = jsonParms.getString("prepayid");
            payReq.nonceStr = jsonParms.getString("noncestr");
            payReq.timeStamp = jsonParms.getString("timestamp");
            payReq.packageValue = jsonParms.getString("package");
            payReq.sign = jsonParms.getString("sign");
            payReq.extData = "app data";
            this.f74815E.sendReq(payReq);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: R9 */
    public final void m80339R9(int type) {
        C22775j0.m91369h(this.f74820J, "last_pay_type", type);
    }

    /* renamed from: T9 */
    public final void m80341T9(boolean success, String tip) {
        if (C26119y.m106919e0(this.f74820J)) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f74820J);
        if (success) {
            C6518a.m23606k(this.f74820J, this.f74812B + "成功！").m23623s();
            this.f74820J.setResult(-1, null);
            this.f74820J.finish();
            return;
        }
        if (TextUtils.isEmpty(tip)) {
            tip = this.f74812B + "失败！";
        }
        customerDialog.m24858C(tip).m24867L(C25727R.string.i_know, new DialogInterfaceOnClickListenerC20284g());
        customerDialog.show();
    }

    /* renamed from: U9 */
    public void m80342U9() {
        int i11;
        if (!this.f74829k.isChecked() && !this.f74833o.isChecked() && !this.f74838t.isChecked()) {
            C6518a.m23606k(this.f74820J, "请选中支付方式").m23623s();
            return;
        }
        if (this.f74838t.isChecked()) {
            i11 = 2;
        } else {
            if (this.f74829k.isChecked()) {
                new CustomerDialog(this.f74820J).m24858C(getString(C8207R.string.confirm_pay_by_wallet_balance)).m24867L(C8207R.string.pcenter_contents_sure, new DialogInterfaceOnClickListenerC20292o()).m24862G(C8207R.string.cancel, null).show();
                return;
            }
            i11 = 1;
        }
        m80343V9(i11);
    }

    /* renamed from: X9 */
    public final void m80345X9() {
        if (TextUtils.isEmpty(this.f74819I)) {
            return;
        }
        C40496a.m164887c().m31224b(new C20283f(C21883s.m86809O6(this.f74819I)), f74810N).mo31205b(new C20282e());
    }

    /* renamed from: P9 */
    public void m80337P9(final Map<String, String> mapParms) {
        C40496a.m164887c().m31224b(new C20280c(mapParms), f74809M).mo31205b(new C20279b());
    }

    /* renamed from: S9 */
    public final void m80340S9(int type) {
        m80334M9();
        if (type == 1) {
            this.f74833o.setChecked(true);
        } else if (type == 2) {
            this.f74838t.setChecked(true);
        } else if (type == 3) {
            this.f74829k.setChecked(true);
        }
    }

    /* renamed from: W9 */
    public final void m80344W9(String result) {
        String strM86714Hd = C21883s.m86714Hd();
        HashMap map = new HashMap();
        map.put("resultString", result + "");
        C40496a.m164887c().m31224b(new C20281d(strM86714Hd, map), f74809M).execute();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        String str;
        super.onActivityCreated(savedInstanceState);
        this.f74826h.setText(m80335N9(this.f74842x));
        this.f74828j.setOnClickListener(new ViewOnClickListenerC20286i());
        this.f74832n.setOnClickListener(new ViewOnClickListenerC20287j());
        this.f74837s.setOnClickListener(new ViewOnClickListenerC20288k());
        this.f74839u.setOnClickListener(new ViewOnClickListenerC20289l());
        if (!TextUtils.isEmpty(this.f74811A)) {
            if (!this.f74811A.contains("1")) {
                this.f74832n.setVisibility(8);
                if (this.f74817G == 1) {
                    if (this.f74811A.contains("2")) {
                        this.f74817G = 2;
                    } else if (this.f74811A.contains("3")) {
                        this.f74817G = 3;
                    }
                }
                m80340S9(this.f74817G);
            }
            if (!this.f74811A.contains("2")) {
                this.f74837s.setVisibility(8);
                if (this.f74817G == 2) {
                    if (this.f74811A.contains("1")) {
                        this.f74817G = 1;
                    } else if (this.f74811A.contains("3")) {
                        this.f74817G = 3;
                    }
                }
                m80340S9(this.f74817G);
            }
            if (!this.f74811A.contains("3")) {
                this.f74828j.setVisibility(8);
                if (this.f74817G == 3) {
                    if (this.f74811A.contains("1")) {
                        this.f74817G = 1;
                    } else if (this.f74811A.contains("2")) {
                        this.f74817G = 2;
                    }
                }
                m80340S9(this.f74817G);
            } else {
                this.f74840v.setVisibility(0);
                this.f74827i.setVisibility(8);
                this.f74839u.setVisibility(8);
                m80336O9();
            }
        } else if (this.f74844z == 2) {
            this.f74828j.setVisibility(8);
            if (this.f74817G == 3) {
                this.f74817G = 1;
            }
            m80340S9(this.f74817G);
        } else {
            if (this.f74814D == 1) {
                this.f74832n.setBackgroundColor(-2236963);
                this.f74837s.setBackgroundColor(-2236963);
                m80340S9(3);
            } else {
                this.f74832n.setBackgroundColor(-1);
                this.f74837s.setBackgroundColor(-1);
            }
            this.f74840v.setVisibility(0);
            this.f74827i.setVisibility(8);
            this.f74839u.setVisibility(8);
            m80336O9();
        }
        if (this.f74844z == 3) {
            this.f74824f.setText(getString(C8207R.string.send_red_packet));
        } else if (!TextUtils.isEmpty(this.f74813C)) {
            this.f74824f.setText(this.f74813C);
        }
        if (this.f74844z == 2) {
            str = "充值";
        } else {
            str = "支付";
        }
        this.f74812B = str;
        if (this.f74842x == 0) {
            this.f74832n.setVisibility(8);
            this.f74837s.setVisibility(8);
            m80340S9(3);
        }
        this.f74822L = UUID.randomUUID().toString();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f74820J = getActivity();
        EventBus.getDefault().register(this);
        this.f74817G = C22775j0.m91364c(this.f74820J, "last_pay_type", 3);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f74842x = arguments.getInt("money");
            this.f74843y = arguments.getString("orderInfo");
            this.f74844z = arguments.getInt("category");
            this.f74811A = arguments.getString("type");
            this.f74813C = arguments.getString("orderTitle");
            this.f74814D = arguments.getInt("prize_sign");
            this.f74818H = arguments.getString("toUid");
            this.f74819I = arguments.getString("id");
        }
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(this.f74820J, null);
        this.f74815E = iwxapiCreateWXAPI;
        iwxapiCreateWXAPI.registerApp("wx8b5220847f7bb64f");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_pay, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        EventBus.getDefault().unregister(this);
        super.onDetach();
    }

    @Subscribe
    public void onPayResult(C41212a event) {
        if (event.m166625a()) {
            m80341T9(event.m166625a(), null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.f74821K) {
            m80345X9();
            this.f74821K = false;
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
