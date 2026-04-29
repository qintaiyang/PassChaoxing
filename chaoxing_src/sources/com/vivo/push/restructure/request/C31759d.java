package com.vivo.push.restructure.request;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.vivo.push.ServiceConnectionC31711i;
import com.vivo.push.p480a.C31616a;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.restructure.p488a.InterfaceC31724a;
import com.vivo.push.restructure.request.p492a.C31750a;
import com.vivo.push.restructure.request.p492a.p493a.C31751a;
import com.vivo.push.util.C31802u;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.request.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31759d {

    /* renamed from: a */
    private Map<Integer, C31757b> f121588a;

    /* renamed from: b */
    private Integer f121589b;

    /* renamed from: c */
    private HandlerThread f121590c;

    /* renamed from: d */
    private Handler f121591d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.vivo.push.restructure.request.d$a */
    public static class a {

        /* renamed from: a */
        static C31759d f121592a = new C31759d(0);
    }

    public /* synthetic */ C31759d(byte b11) {
        this();
    }

    /* renamed from: b */
    private synchronized Integer m127998b() {
        int iIntValue;
        try {
            if (this.f121589b == null) {
                this.f121589b = 0;
            }
            if (this.f121589b.intValue() < 0 || this.f121589b.intValue() >= Integer.MAX_VALUE) {
                this.f121589b = 0;
            }
            iIntValue = this.f121589b.intValue() + 1;
            this.f121589b = Integer.valueOf(iIntValue);
        } catch (Throwable th2) {
            throw th2;
        }
        return new Integer(iIntValue);
    }

    private C31759d() {
        this.f121588a = new ConcurrentHashMap();
        this.f121589b = null;
        HandlerThread handlerThread = new HandlerThread("request_timer_task——thread");
        this.f121590c = handlerThread;
        handlerThread.start();
        this.f121591d = new HandlerC31760e(this, this.f121590c.getLooper());
    }

    /* renamed from: a */
    public static C31759d m127996a() {
        return a.f121592a;
    }

    /* renamed from: a */
    public final void m128000a(C31757b c31757b) {
        Integer numM127998b = m127998b();
        int iM127995a = m127995a(c31757b.m127992a().m127979a(numM127998b.intValue()));
        if (iM127995a != 0) {
            if (c31757b.m127993b() != null) {
                c31757b.m127993b().mo127779a(iM127995a);
            }
        } else {
            if (c31757b.m127994c() <= 0 || c31757b.m127993b() == null) {
                return;
            }
            this.f121588a.put(numM127998b, c31757b);
            this.f121591d.sendEmptyMessageDelayed(numM127998b.intValue(), c31757b.m127994c());
        }
    }

    /* renamed from: a */
    public final void m127999a(InterfaceC31724a interfaceC31724a) {
        C31750a c31750aMo127926h;
        int iM127981b;
        C31751a c31751a;
        if (interfaceC31724a == null || !interfaceC31724a.mo127925g() || (iM127981b = (c31750aMo127926h = interfaceC31724a.mo127926h()).m127981b()) <= 0) {
            return;
        }
        this.f121591d.removeMessages(iM127981b);
        C31757b c31757bRemove = this.f121588a.remove(Integer.valueOf(iM127981b));
        if (c31757bRemove == null || c31757bRemove.m127993b() == null || c31757bRemove.m127992a() == null) {
            return;
        }
        if (c31750aMo127926h.m127982c() == 0) {
            try {
                c31751a = new C31751a(interfaceC31724a.mo127927i());
            } catch (JSONException e11) {
                e11.printStackTrace();
                c31751a = null;
            }
            if (c31751a != null) {
                c31757bRemove.m127993b().mo127780a((InterfaceC31758c) c31757bRemove.m127992a().mo127769a(c31751a));
                return;
            } else {
                c31757bRemove.m127993b().mo127779a(8003);
                return;
            }
        }
        c31757bRemove.m127993b().mo127779a(c31750aMo127926h.m127982c());
    }

    /* renamed from: a */
    private static int m127995a(Intent intent) {
        Context contextM127912b = C31723a.m127910a().m127912b();
        if (contextM127912b == null) {
            return JosStatusCodes.RNT_CODE_NO_JOS_INFO;
        }
        ServiceConnectionC31711i serviceConnectionC31711iM127836a = ServiceConnectionC31711i.m127836a(contextM127912b, "com.vivo.vms.aidlservice");
        if (serviceConnectionC31711iM127836a.m127846a() && !"com.vivo.pushservice".equals(contextM127912b.getPackageName())) {
            if (serviceConnectionC31711iM127836a.m127847a(intent.getExtras())) {
                return 0;
            }
            C31802u.m128143b("RequestManager", "send command error by aidl");
            C31802u.m128150c(contextM127912b, "send command error by aidl");
        }
        String strMo127970k = C31723a.m127910a().m127915e().mo127970k();
        if (TextUtils.isEmpty(strMo127970k)) {
            return 8001;
        }
        Intent intent2 = new Intent("com.vivo.pushservice.action.METHOD");
        intent2.setPackage(strMo127970k);
        intent2.setClassName(strMo127970k, "com.vivo.push.sdk.service.PushService");
        try {
            C31616a.m127667a(contextM127912b, intent2);
        } catch (Exception e11) {
            C31802u.m128135a("RequestManager", "CommandBridge startService exception: ", e11);
        }
        return 0;
    }
}
