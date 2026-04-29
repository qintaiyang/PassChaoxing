package com.chaoxing.mobile.webapp.jsprotocal.exam;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import com.bangcle.everisk.core.RiskStubAPI;
import com.bangcle.everisk.core.Type;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.exam.collect.C12178b;
import com.chaoxing.mobile.security.EveriskObject;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import dm.C32631a;
import dm.InterfaceC32632b;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_EVERISK_INFO_CHECK")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23032g extends AbstractC22898a {

    /* renamed from: m */
    public static final String f85055m = "EveriskInfoJsExecutor";

    /* renamed from: k */
    public String f85056k;

    /* renamed from: l */
    public Handler f85057l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.g$a */
    public class a implements InterfaceC32632b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.g$a$a, reason: collision with other inner class name */
        public class RunnableC42159a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Object val$o;
            final /* synthetic */ Type val$type;

            public RunnableC42159a(final Type val$type, final Object val$o) {
                this.val$type = val$type;
                this.val$o = val$o;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    String strName = this.val$type.name();
                    Type type = Type.STRATEGY;
                    if (Objects.equals(strName, type.name())) {
                        C32631a.m132623c().m132627f(C23032g.class.getName());
                        C6335d.m22919d().m23008u().mo22905d(C23032g.f85055m, "everisk onResult: " + Objects.equals(this.val$type.name(), type.name()));
                        C23032g.this.m92476O(this.val$o);
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("riskType", this.val$type.name());
                    jSONObject.put("riskData", C40262a.m163454g(this.val$o));
                    jSONObject.put("data", C23032g.this.f85056k);
                    C12178b.m46969d().m46971b("xxxxxx", "everiskPostWeb:" + jSONObject.toString());
                    C23032g.this.m91916q(jSONObject.toString());
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22905d(C23032g.f85055m, "everisk Exception: " + e11.getMessage());
                    e11.printStackTrace();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a() {
        }

        @Override // dm.InterfaceC32632b
        public void onResult(Type type, Object o11) {
            C23032g.this.f85057l.post(new RunnableC42159a(type, o11));
        }
    }

    /* renamed from: M */
    public final void m92474M() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put("data", this.f85056k);
            RiskStubAPI.addExtraUserData(jSONObject);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        C32631a.m132623c().m132624b(C23032g.class.getName(), new a());
    }

    public C23032g(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85057l = new Handler(Looper.getMainLooper());
        C6335d.m22919d().m23008u().mo22905d(f85055m, "EveriskInfoJsExecutor init");
        if (PrivacyPolicyHelper.m31548e(this.f84530a) && !AccountManager.m97946E().m98012c0()) {
            C6335d.m22919d().m23008u().mo22905d(f85055m, "EveriskInfoJsExecutor initBangcle");
            C32631a.m132623c().m132625d();
        }
    }

    /* renamed from: G */
    public static /* synthetic */ boolean m92468G(C23032g c23032g, CustomerDialog customerDialog, DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        c23032g.getClass();
        if (keyEvent.getKeyCode() == 4) {
            c23032g.m92475N();
            customerDialog.dismiss();
            return true;
        }
        return false;
    }

    /* renamed from: H */
    public static /* synthetic */ void m92469H(C23032g c23032g, DialogInterface dialogInterface, int i11) {
        c23032g.m92475N();
        dialogInterface.dismiss();
    }

    /* renamed from: L */
    public final void m92473L() {
        m92474M();
    }

    /* renamed from: N */
    public void m92475N() {
        ActivityManager activityManager = (ActivityManager) m91909j().getSystemService("activity");
        if (activityManager != null) {
            Iterator<ActivityManager.AppTask> it = activityManager.getAppTasks().iterator();
            while (it.hasNext()) {
                it.next().finishAndRemoveTask();
            }
        }
        System.exit(0);
    }

    /* renamed from: O */
    public final void m92476O(Object o11) {
        String strM163454g = C40262a.m163454g(o11);
        C6335d.m22919d().m23008u().mo22905d(f85055m, "everisk json: " + strM163454g);
        if (strM163454g.contains(Constants.KEY_STRATEGY)) {
            C6335d.m22919d().m23008u().mo22905d(f85055m, "everisk json contains strategy: " + strM163454g.contains(Constants.KEY_STRATEGY));
            EveriskObject everiskObject = (EveriskObject) C40262a.m163448a(C40262a.m163454g(o11), EveriskObject.class);
            if (everiskObject.getNameValuePairs() != null) {
                String title = everiskObject.getNameValuePairs().getTitle();
                String body = everiskObject.getNameValuePairs().getBody();
                final CustomerDialog customerDialog = new CustomerDialog(m91909j());
                customerDialog.m24879v(title);
                customerDialog.m24858C(body);
                customerDialog.setCanceledOnTouchOutside(false);
                customerDialog.m24866K(m91909j().getString(C8207R.string.exit), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.jsprotocal.exam.e
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        C23032g.m92469H(this.f85052a, dialogInterface, i11);
                    }
                });
                customerDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.chaoxing.mobile.webapp.jsprotocal.exam.f
                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
                        return C23032g.m92468G(this.f85053a, customerDialog, dialogInterface, i11, keyEvent);
                    }
                });
                customerDialog.show();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        C32631a.m132623c().m132627f(C23032g.class.getName());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("enable");
            this.f85056k = jSONObject.optString("data");
            if (iOptInt == 1) {
                m92473L();
            } else {
                C32631a.m132623c().m132627f(C23032g.class.getName());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
