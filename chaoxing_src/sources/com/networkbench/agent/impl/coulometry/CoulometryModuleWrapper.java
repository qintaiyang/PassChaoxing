package com.networkbench.agent.impl.coulometry;

import android.content.Context;
import android.os.IBinder;
import com.networkbench.agent.impl.coulometry.p380a.p381a.C29162a;
import com.networkbench.agent.impl.coulometry.p380a.p382b.C29169e;
import com.networkbench.agent.impl.coulometry.p383b.C29174a;
import com.networkbench.agent.impl.coulometry.p383b.C29176c;
import com.networkbench.agent.impl.coulometry.p383b.C29178e;
import com.networkbench.agent.impl.coulometry.p383b.C29179f;
import com.networkbench.agent.impl.coulometry.p383b.C29184k;
import com.networkbench.agent.impl.coulometry.p383b.C29185l;
import com.networkbench.agent.impl.coulometry.p383b.InterfaceC29177d;
import com.networkbench.agent.impl.coulometry.p384c.AbstractC29213g;
import com.networkbench.agent.impl.coulometry.p384c.C29192c;
import com.networkbench.agent.impl.harvest.p406a.p407a.C29406b;
import com.networkbench.agent.impl.harvest.p406a.p407a.C29407c;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p402g.InterfaceC29379b;
import com.networkbench.agent.impl.p402g.InterfaceC29380c;
import com.networkbench.agent.impl.util.C29705p;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CoulometryModuleWrapper implements InterfaceC29380c {

    /* renamed from: f */
    private static CoulometryModuleWrapper f109986f;

    /* renamed from: b */
    C29169e f109988b;

    /* renamed from: c */
    C29162a f109989c;

    /* renamed from: d */
    C29406b f109990d;

    /* renamed from: e */
    C29176c f109991e;

    /* renamed from: h */
    private long f109993h;

    /* renamed from: g */
    private int f109992g = 300;

    /* renamed from: i */
    private boolean f109994i = false;

    /* renamed from: a */
    volatile C29179f f109987a = new C29179f();

    /* renamed from: a */
    private void m117081a(AbstractC29213g abstractC29213g, AbstractC29213g abstractC29213g2, AbstractC29213g abstractC29213g3) {
        try {
            Class<?> cls = Class.forName("android.os.ServiceManager");
            Method declaredMethod = cls.getDeclaredMethod("getService", String.class);
            Field declaredField = cls.getDeclaredField("sCache");
            declaredField.setAccessible(true);
            m117082a(cls, declaredMethod, declaredField, abstractC29213g);
            m117082a(cls, declaredMethod, declaredField, abstractC29213g2);
            m117082a(cls, declaredMethod, declaredField, abstractC29213g3);
        } catch (Throwable th2) {
            C29245h.m117499z("CoulometryModuleWrapper hookManager error:" + th2.getMessage());
        }
    }

    public synchronized InterfaceC29177d getEvent(String str) {
        try {
            if (this.f109987a == null) {
                C29245h.m117499z("CoulometryModuleWrapper getEvent eventManager is null");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f109987a.m117175a(str);
    }

    public static synchronized CoulometryModuleWrapper getInstance() {
        try {
            if (f109986f == null) {
                f109986f = new CoulometryModuleWrapper();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f109986f;
    }

    public void clearCount() {
        if (this.f109987a != null) {
            this.f109987a.m117179b();
        }
    }

    @Override // com.networkbench.agent.impl.p402g.InterfaceC29380c
    public String getModuleData() {
        String strM117080a;
        String info = "";
        if (this.f109989c == null || this.f109988b == null) {
            C29245h.m117499z("CoulometryModuleWrapper not initModule !");
            return "";
        }
        processForgetData(this.f109994i);
        if (C29705p.m119822v().m119868aE().m119992a()) {
            if (System.currentTimeMillis() - this.f109993h < (this.f109992g - 5) * 1000) {
                C29245h.m117499z("CoulometryModuleWrapper get otelMetricData  interval is not enough");
                C29245h.m117499z("applicationBackgrounded :" + this.f109994i);
                if (!this.f109994i) {
                    String strM117080a2 = m117080a();
                    C29245h.m117499z("CoulometryModuleWrapper getModuleData  otelMetricData: abnormalData:" + strM117080a2);
                    return "" + strM117080a2;
                }
            }
            strM117080a = m117080a();
            this.f109991e.m117168a().m117151a(this.f109988b);
            this.f109988b.m117131c().m117136a();
            info = this.f109988b.formatInfo();
            clearCount();
            this.f109988b.reset();
            this.f109993h = System.currentTimeMillis();
        } else {
            strM117080a = m117080a();
        }
        C29245h.m117499z("CoulometryModuleWrapper getModuleData  otelMetricData:" + info + " abnormalData:" + strM117080a);
        this.f109994i = false;
        return info + strM117080a;
    }

    @Override // com.networkbench.agent.impl.p402g.InterfaceC29380c
    public String getModuleName() {
        return InterfaceC29379b.a.f110999a;
    }

    @Override // com.networkbench.agent.impl.p402g.InterfaceC29380c
    public void harvestRestart() {
        if (this.f109987a != null) {
            this.f109991e.m117169b();
        }
    }

    @Override // com.networkbench.agent.impl.p402g.InterfaceC29380c
    public void harvestStop() {
        this.f109991e.m117170c();
    }

    @Override // com.networkbench.agent.impl.p402g.InterfaceC29380c
    public void initModule(Context context, InterfaceC29242e interfaceC29242e, C29407c c29407c, int i11) {
        try {
            C29245h.m117499z("CoulometryModuleWrapper initModule");
            this.f109993h = System.currentTimeMillis();
            this.f109990d = (C29406b) c29407c;
            this.f109988b = new C29169e(InterfaceC29161a.f109998d, this.f109992g);
            this.f109989c = new C29162a(InterfaceC29161a.f109999e, (int) C29705p.m119822v().m119970s());
            this.f109991e = new C29176c(true);
            this.f109987a.m117177a(InterfaceC29161a.f110002h, new C29184k());
            C29178e c29178e = new C29178e(this.f109989c, this.f109990d);
            C29185l c29185l = new C29185l(this.f109989c, this.f109990d);
            C29174a c29174a = new C29174a(this.f109989c, this.f109990d);
            m117081a(c29178e.m117171a(), c29185l.m117201a(), c29174a.m117158a());
            this.f109987a.m117177a("Location", c29178e);
            this.f109987a.m117177a(InterfaceC29161a.f109997c, c29185l);
            this.f109987a.m117177a(InterfaceC29161a.f109996b, c29174a);
        } catch (Throwable unused) {
        }
    }

    public void setApplicationBackgrounded(boolean z11) {
        this.f109994i = z11;
    }

    private CoulometryModuleWrapper() {
    }

    public void processForgetData(boolean z11) {
        if ((C29705p.m119822v().m119868aE().m119996c() || C29705p.m119822v().m119868aE().m119992a()) && this.f109987a != null) {
            this.f109987a.m117178a(z11);
        }
    }

    /* renamed from: a */
    private void m117082a(Class<?> cls, Method method, Field field, AbstractC29213g abstractC29213g) {
        try {
            IBinder iBinder = (IBinder) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{IBinder.class}, new C29192c((IBinder) method.invoke(null, abstractC29213g.mo117211d()), abstractC29213g));
            field.setAccessible(true);
            ((Map) field.get(null)).put(abstractC29213g.mo117211d(), iBinder);
        } catch (Throwable th2) {
            C29245h.m117499z("CoulometryModuleWrapper extracted error:" + th2.getMessage());
        }
    }

    /* renamed from: a */
    private String m117080a() {
        if (!C29705p.m119822v().m119868aE().m119996c()) {
            return "";
        }
        String info = this.f109989c.formatInfo();
        this.f109989c.reset();
        this.f109989c.m117089b();
        return info;
    }
}
