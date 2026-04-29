package com.meizu.p344g0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.p331a.C28869a;
import com.meizu.p342f0.C28927a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.g0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC28937c<T extends BasicPushStatus> {

    /* renamed from: a */
    private ScheduledExecutorService f108889a;

    /* renamed from: b */
    protected final Context f108890b;

    /* renamed from: c */
    protected String f108891c;

    /* renamed from: d */
    protected String f108892d;

    /* renamed from: e */
    protected String f108893e;

    /* renamed from: f */
    protected final C28927a f108894f;

    /* renamed from: g */
    protected boolean f108895g = true;

    /* renamed from: h */
    private String f108896h = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.g0.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC28937c.this.m115708g();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public abstract T mo115681a();

    @SuppressLint({"QueryPermissionsNeeded"})
    /* renamed from: a */
    public String m115701a(Context context, String str) {
        String str2 = null;
        if (!TextUtils.isEmpty(str)) {
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent(str), 0);
            if (listQueryIntentServices != null) {
                Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ResolveInfo next = it.next();
                    if (PushConstants.PUSH_PACKAGE_NAME.equals(next.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = next.serviceInfo;
                        this.f108896h = serviceInfo.packageName;
                        str2 = serviceInfo.name;
                        break;
                    }
                }
                if (TextUtils.isEmpty(str2) && listQueryIntentServices.size() > 0) {
                    this.f108896h = listQueryIntentServices.get(0).serviceInfo.packageName;
                    str2 = listQueryIntentServices.get(0).serviceInfo.name;
                }
            }
        }
        DebugLogger.m115485i("Strategy", "current process packageName " + this.f108896h);
        return str2;
    }

    /* renamed from: b */
    public abstract void mo115684b(T t11);

    /* renamed from: b */
    public void m115704b(String str) {
        this.f108892d = str;
    }

    /* renamed from: c */
    public abstract T mo115685c();

    /* renamed from: c */
    public void m115706c(String str) {
        this.f108893e = str;
    }

    /* renamed from: d */
    public abstract boolean mo115687d();

    /* renamed from: e */
    public abstract T mo115688e();

    /* renamed from: h */
    public abstract Intent mo115689h();

    /* renamed from: i */
    public Intent[] mo115690i() {
        return null;
    }

    /* renamed from: j */
    public abstract int mo115691j();

    /* renamed from: k */
    private boolean m115700k() {
        return this.f108895g && !this.f108890b.getPackageName().equals(this.f108896h);
    }

    /* renamed from: a */
    public void m115702a(Intent intent) {
        try {
            intent.setPackage(this.f108896h);
            intent.setAction(PushConstants.MZ_PUSH_MANAGER_SERVICE_ACTION);
            this.f108890b.startService(intent);
        } catch (Exception e11) {
            DebugLogger.m115483e("Strategy", "start RemoteService error " + e11.getMessage());
        }
    }

    /* renamed from: b */
    public boolean m115705b() {
        return 2 == mo115691j() || 32 == mo115691j();
    }

    /* renamed from: f */
    public boolean m115707f() {
        ScheduledExecutorService scheduledExecutorService = this.f108889a;
        if (scheduledExecutorService == null) {
            return m115708g();
        }
        scheduledExecutorService.execute(new a());
        return true;
    }

    /* renamed from: l */
    public boolean m115709l() {
        return this.f108895g && !TextUtils.isEmpty(m115701a(this.f108890b, PushConstants.MZ_PUSH_MANAGER_SERVICE_ACTION));
    }

    public AbstractC28937c(Context context, String str, String str2, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        this.f108889a = scheduledExecutorService;
        this.f108890b = context;
        this.f108891c = str;
        this.f108892d = str2;
        this.f108894f = c28927a;
    }

    /* renamed from: a */
    public void m115703a(String str) {
        this.f108891c = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0129 A[RETURN] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m115708g() {
        BasicPushStatus basicPushStatusMo115685c;
        String str;
        if (!mo115687d()) {
            DebugLogger.m115483e("Strategy", "Missing required parameters");
            basicPushStatusMo115685c = mo115681a();
        } else {
            if (!m115709l()) {
                basicPushStatusMo115685c = mo115688e();
                DebugLogger.m115485i("Strategy", "real response status " + basicPushStatusMo115685c);
                if (basicPushStatusMo115685c != null) {
                    if (m115705b() && "20000".equals(basicPushStatusMo115685c.getCode())) {
                        return true;
                    }
                    if (m115700k()) {
                        str = "response all request in local app";
                    } else {
                        String code = basicPushStatusMo115685c.getCode();
                        if (TextUtils.isEmpty(code)) {
                            code = "0";
                        }
                        if (BasicPushStatus.SUCCESS_CODE.equals(basicPushStatusMo115685c.getCode())) {
                            mo115684b((AbstractC28937c<T>) basicPushStatusMo115685c);
                        }
                        int iIntValue = Integer.valueOf(code).intValue();
                        if (m115698a(iIntValue)) {
                            str = "service error so notify pushManager invoker code=" + iIntValue + " message " + basicPushStatusMo115685c.getMessage();
                        }
                    }
                    DebugLogger.m115483e("Strategy", str);
                }
            } else {
                DebugLogger.m115485i("Strategy", "send message to remote service");
                if (!m115705b()) {
                    basicPushStatusMo115685c = mo115685c();
                    if (basicPushStatusMo115685c != null) {
                        DebugLogger.m115483e("Strategy", "local response " + basicPushStatusMo115685c);
                        mo115684b((AbstractC28937c<T>) basicPushStatusMo115685c);
                    }
                } else {
                    basicPushStatusMo115685c = null;
                }
                Intent intentMo115689h = mo115689h();
                if (intentMo115689h != null) {
                    m115702a(intentMo115689h);
                }
                Intent[] intentArrMo115690i = mo115690i();
                if (intentArrMo115690i != null) {
                    DebugLogger.m115483e("Strategy", "send sendRpcRequests length " + intentArrMo115690i.length);
                    for (Intent intent : intentArrMo115690i) {
                        m115702a(intent);
                    }
                }
                C28869a.m115398a(this.f108890b);
            }
            if (basicPushStatusMo115685c != null) {
                return true;
            }
            DebugLogger.m115483e("Strategy", "current status code " + basicPushStatusMo115685c.getCode());
            return !m115699a((AbstractC28937c<T>) basicPushStatusMo115685c);
        }
        mo115684b((AbstractC28937c<T>) basicPushStatusMo115685c);
        if (basicPushStatusMo115685c != null) {
        }
    }

    /* renamed from: a */
    private boolean m115698a(int i11) {
        return i11 >= 110000 && i11 <= 200000;
    }

    /* renamed from: a */
    private boolean m115699a(T t11) {
        int iIntValue = Integer.valueOf(t11.getCode()).intValue();
        if (iIntValue <= 200 || iIntValue >= 600) {
            return (iIntValue > 1000 && iIntValue < 2000) || iIntValue == 0;
        }
        return true;
    }
}
