package com.chaoxing.mobile.webapp.jsprotocal;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.os.Build;
import android.os.Handler;
import androidx.core.content.ContextCompat;
import com.chaoxing.mobile.webapp.ExecutorData;
import com.chaoxing.mobile.webapp.LakalaBandManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.security.NoSuchAlgorithmException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLINE_WIDH_LAKALA_BAND")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23047f extends AbstractC22898a {

    /* renamed from: o */
    public static final int f85099o = 61612;

    /* renamed from: k */
    public final LakalaBandManager f85100k;

    /* renamed from: l */
    public Handler f85101l;

    /* renamed from: m */
    public LakalaBandManager.InterfaceC22858g f85102m;

    /* renamed from: n */
    public b f85103n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.f$a */
    public class a implements LakalaBandManager.InterfaceC22858g {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.f$a$a, reason: collision with other inner class name */
        public class RunnableC42160a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$data;

            public RunnableC42160a(final String val$data) {
                this.val$data = val$data;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C23047f.this.m91917r("CLINE_WIDH_LAKALA_BAND", this.val$data);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.f$a$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$cmd;
            final /* synthetic */ int val$result;

            public b(final int val$cmd, final int val$result) {
                this.val$cmd = val$cmd;
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cmd", this.val$cmd);
                    jSONObject.put("result", this.val$result);
                    C23047f.this.m91917r("CLINE_WIDH_LAKALA_BAND", jSONObject.toString());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (C23047f.this.f85103n != null) {
                    C23047f.this.f85103n.m92504a(this.val$cmd, this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a() {
        }

        @Override // com.chaoxing.mobile.webapp.LakalaBandManager.InterfaceC22858g
        /* renamed from: a */
        public void mo91809a(int cmd, int result) {
            Activity activity = C23047f.this.f84530a;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            C23047f.this.f85101l.post(new b(cmd, result));
        }

        @Override // com.chaoxing.mobile.webapp.LakalaBandManager.InterfaceC22858g
        /* renamed from: c */
        public void mo91811c(BluetoothDevice device) {
            Activity activity;
            if (device == null || (activity = C23047f.this.f84530a) == null || activity.isFinishing()) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cmd", 65281);
                jSONObject.put("name", device.getName());
                jSONObject.put("address", device.getAddress());
                C23047f.this.m91917r("CLINE_WIDH_LAKALA_BAND", jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (C23047f.this.f85103n != null) {
                C23047f.this.f85103n.m92506c(device);
            }
        }

        @Override // com.chaoxing.mobile.webapp.LakalaBandManager.InterfaceC22858g
        /* renamed from: b */
        public void mo91810b(String data) {
            Activity activity;
            if (!C26117w.m106867s(data) && (activity = C23047f.this.f84530a) != null && !activity.isFinishing()) {
                C23047f.this.f85101l.post(new RunnableC42160a(data));
                if (C23047f.this.f85103n != null) {
                    C23047f.this.f85103n.m92505b(data);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.f$b */
    public interface b {
        /* renamed from: a */
        void m92504a(int cmd, int result);

        /* renamed from: b */
        void m92505b(String data);

        /* renamed from: c */
        void m92506c(BluetoothDevice device);
    }

    /* renamed from: J */
    public void m92503J(b onGetInfoListener) {
        this.f85103n = onGetInfoListener;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        LakalaBandManager lakalaBandManager = this.f85100k;
        if (lakalaBandManager != null) {
            lakalaBandManager.m91790A(null);
        }
        super.destory();
    }

    public C23047f(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85101l = new Handler();
        this.f85102m = new a();
        LakalaBandManager lakalaBandManagerM91789u = LakalaBandManager.m91789u(activity);
        this.f85100k = lakalaBandManagerM91789u;
        lakalaBandManagerM91789u.m91790A(this.f85102m);
    }

    /* renamed from: I */
    public final ExecutorData m92502I(String value) {
        return (ExecutorData) C41243d.m166798a().m107935r(value, ExecutorData.class);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws NoSuchAlgorithmException {
        if (!C26117w.m106867s(value)) {
            if (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission(m91910k().getContext(), "android.permission.ACCESS_FINE_LOCATION") != 0) {
                m91910k().requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, f85099o);
                return;
            }
            ExecutorData executorDataM92502I = m92502I(value);
            if (executorDataM92502I == null) {
                return;
            }
            int cmd = executorDataM92502I.getCmd();
            if (cmd == 65283) {
                this.f85100k.m91795o(this.f84530a, cmd);
            } else if (cmd == 65284) {
                m91909j().finish();
            } else {
                this.f85100k.m91804y(executorDataM92502I);
            }
        }
    }
}
