package cn.fly.mgs.p084a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.apc.C3290a;
import cn.fly.apc.C3297b;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3384k;
import cn.fly.commons.C3390q;
import cn.fly.commons.C3397x;
import cn.fly.mcl.C3402a;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.p082b.C3405a;
import cn.fly.mgs.FlyMGS;
import cn.fly.tools.C3463c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.ActivityTracker;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ResHelper;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.heytap.mcssdk.constant.C27108b;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.mgs.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3421c implements C3297b.a, C3297b.b, C3297b.c {

    /* renamed from: a */
    private static final String[] f5383a = {"cn.fly.intent.FLY_ID_SERVICE", C3397x.m6972b("029bXcjceckcecjeeckchEdhedh1ckgbfgeicgddekcgdkfhfifjdddcfh")};

    /* renamed from: b */
    private static final String[] f5384b = {"cn.fly.id.FlyIDActivity", C3397x.m6972b("024b_cjceckcecjeeckchcbckgbcjeeddekec+bhLchccchXhYdb")};

    /* renamed from: c */
    private static C3421c f5385c = new C3421c();

    /* renamed from: d */
    private static AtomicBoolean f5386d = new AtomicBoolean(false);

    /* renamed from: l */
    private boolean f5394l;

    /* renamed from: m */
    private boolean f5395m;

    /* renamed from: e */
    private ExecutorService f5387e = Executors.newSingleThreadExecutor();

    /* renamed from: f */
    private String f5388f = null;

    /* renamed from: g */
    private boolean f5389g = false;

    /* renamed from: h */
    private int f5390h = 0;

    /* renamed from: i */
    private int f5391i = 0;

    /* renamed from: j */
    private List<HashMap<String, Object>> f5392j = null;

    /* renamed from: k */
    private HashMap<String, Integer> f5393k = null;

    /* renamed from: n */
    private Context f5396n = FlySDK.getContext();

    /* renamed from: cn.fly.mgs.a.c$6, reason: invalid class name */
    public class AnonymousClass6 extends AbstractC3519d<Boolean> {

        /* renamed from: a */
        final /* synthetic */ String f5428a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3519d f5429b;

        /* renamed from: c */
        final /* synthetic */ int f5430c;

        /* renamed from: d */
        final /* synthetic */ String f5431d;

        /* renamed from: e */
        final /* synthetic */ String f5432e;

        public AnonymousClass6(String str, AbstractC3519d abstractC3519d, int i11, String str2, String str3) {
            this.f5428a = str;
            this.f5429b = abstractC3519d;
            this.f5430c = i11;
            this.f5431d = str2;
            this.f5432e = str3;
        }

        @Override // cn.fly.tools.utils.AbstractC3519d
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo6292a(Boolean bool) {
            C3423e.m7241a().m7242a("[GD]target: " + this.f5428a + ", isLv: " + bool);
            if (bool.booleanValue()) {
                AbstractC3519d abstractC3519d = this.f5429b;
                if (abstractC3519d != null) {
                    abstractC3519d.mo6292a(new HashMap());
                    return;
                }
                return;
            }
            if (C3421c.this.f5393k == null) {
                C3421c.this.m7208a(new AbstractC3519d<List<HashMap<String, String>>>() { // from class: cn.fly.mgs.a.c.6.1
                    @Override // cn.fly.tools.utils.AbstractC3519d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo6292a(List<HashMap<String, String>> list) {
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        if (anonymousClass6.f5429b != null) {
                            C3421c.this.m7217b(anonymousClass6.f5430c, anonymousClass6.f5428a, anonymousClass6.f5431d, anonymousClass6.f5432e, new AbstractC3519d<HashMap<String, Object>>() { // from class: cn.fly.mgs.a.c.6.1.1
                                @Override // cn.fly.tools.utils.AbstractC3519d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo6292a(HashMap<String, Object> map) {
                                    AnonymousClass6.this.f5429b.mo6292a(map);
                                }
                            });
                        }
                    }
                });
            } else if (this.f5429b != null) {
                C3421c.this.m7217b(this.f5430c, this.f5428a, this.f5431d, this.f5432e, new AbstractC3519d<HashMap<String, Object>>() { // from class: cn.fly.mgs.a.c.6.2
                    @Override // cn.fly.tools.utils.AbstractC3519d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo6292a(HashMap<String, Object> map) {
                        AnonymousClass6.this.f5429b.mo6292a(map);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m7222c(String str) {
        try {
            String string = Settings.Secure.getString(FlySDK.getContext().getContentResolver(), "app_lock_list");
            if (!TextUtils.isEmpty(string)) {
                for (String str2 : string.split(";")) {
                    if (str2 != null && str2.equals(str)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: f */
    private void m7226f() {
        try {
            if (f5386d.compareAndSet(false, true)) {
                FlySDK.init(FlySDK.getContext());
                C3297b.m6199a(FlySDK.getContext());
                String strM7253f = C3424f.m7247a().m7253f();
                C3297b.m6203a(FlyMGS.MGS_TAG, this);
                C3297b.m6201a((C3297b.c) this);
                C3297b.m6200a((C3297b.b) this);
                C3405a.m7041a(FlySDK.getContext(), C3390q.m6904a(), strM7253f);
                FlyMCL.getSuid();
                C3423e.m7241a().m7242a("init guardId:" + FlyMCL.getSuid() + ", time: " + FlyMCL.getCreateSuidTime());
            }
        } catch (Throwable th2) {
            C3423e.m7241a().m7246b(th2);
        }
    }

    /* renamed from: d */
    public void m7233d() {
        if (this.f5389g) {
            m7227g();
        }
    }

    private C3421c() {
        ActivityTracker.getInstance(FlySDK.getContext()).addTracker(C3402a.m7015a(new C3402a.a() { // from class: cn.fly.mgs.a.c.1
            @Override // cn.fly.mcl.C3402a.a
            /* renamed from: a */
            public void mo7016a() {
                if (C3421c.this.f5394l) {
                    C3421c.this.m7229a((String) null, true);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m7227g() {
        Bundle bundle;
        C3423e.m7241a().m7242a("[SYN] frm: " + this.f5392j);
        List<HashMap<String, Object>> list = this.f5392j;
        if (list != null && list.size() != 0) {
            String suid = FlyMCL.getSuid();
            long createSuidTime = FlyMCL.getCreateSuidTime();
            Iterator<HashMap<String, Object>> it = this.f5392j.iterator();
            String str = suid;
            while (it.hasNext()) {
                C3290a c3290aM6198a = null;
                String str2 = (String) ResHelper.forceCast(it.next().get(C3397x.m6972b("003iKdgdi")), null);
                C3290a c3290a = new C3290a();
                c3290a.f4615a = 1001;
                try {
                    c3290aM6198a = C3297b.m6198a(1, str2, FlyMGS.MGS_TAG, c3290a, 5000L);
                } catch (Throwable th2) {
                    C3423e.m7241a().m7246b(th2);
                }
                C3423e.m7241a().m7242a("[SYN] clt svr ids: " + str2 + ", response:" + c3290aM6198a);
                if (c3290aM6198a != null && (bundle = c3290aM6198a.f4619e) != null) {
                    String string = bundle.getString("guardId");
                    long j11 = bundle.getLong(C3397x.m6972b("009h6chce[e?eh4hc ce@i"));
                    if (!TextUtils.isEmpty(string) && j11 > 0 && j11 < createSuidTime) {
                        str = string;
                        createSuidTime = j11;
                    }
                }
            }
            C3423e.m7241a().m7242a("[SYN] clt done nid :" + str + ", oid: " + suid);
            if (!str.equals(suid)) {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                C3405a.m7045a(str, createSuidTime, new AbstractC3519d<Boolean>() { // from class: cn.fly.mgs.a.c.16
                    @Override // cn.fly.tools.utils.AbstractC3519d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo6292a(Boolean bool) {
                        linkedBlockingQueue.offer(bool);
                    }
                });
                try {
                    ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).getClass();
                } catch (Throwable th3) {
                    FlyLog.getInstance().m7920d(th3);
                }
            }
            m7209a(str, createSuidTime);
        }
    }

    /* renamed from: b */
    public void m7230b() throws Throwable {
        m7226f();
        if (!FlyMGS.getDS()) {
            C3423e.m7241a().m7242a("DS off");
        } else {
            C3479DH.requester(FlySDK.getContext()).getAInfoForPkg(FlySDK.getContext().getPackageName(), 128).request(new C3479DH.DHResponder() { // from class: cn.fly.mgs.a.c.9
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) {
                    Bundle bundle;
                    ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(new int[0]);
                    String strValueOf = null;
                    if (aInfoForPkg != null && (bundle = aInfoForPkg.metaData) != null && !bundle.isEmpty()) {
                        Object obj = bundle.get("disable_fly_a_guard");
                        if (obj == null) {
                            obj = bundle.get(C3397x.m6972b("019Jcbcheh6c6ee3fe$cgcecjeecg$c9cgdicf*c1cicb"));
                        }
                        if (obj != null) {
                            strValueOf = String.valueOf(obj);
                        }
                    }
                    C3423e.m7241a().m7242a("active disable gd:" + strValueOf);
                    if (C3397x.m6972b("004h[cicfUe").equals(strValueOf)) {
                        return;
                    }
                    C3327c.m6533a(C3397x.m6972b("002bDcb"), C3397x.m6972b("006Jgdgdgegegege"), 0L);
                    boolean zM6876b = C3384k.m6859a().m6876b();
                    C3423e.m7241a().m7242a("[EC] isClear init: " + zM6876b);
                    if (zM6876b) {
                        boolean z11 = ((Integer) C3327c.m6533a(C3397x.m6972b("003cff"), 1, 0L)).intValue() == 1;
                        C3423e.m7241a().m7242a("als on: " + z11);
                        if (z11) {
                            C3421c.this.m7219b(new AbstractC3519d<Boolean>() { // from class: cn.fly.mgs.a.c.9.1
                                @Override // cn.fly.tools.utils.AbstractC3519d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo6292a(Boolean bool) {
                                    try {
                                        C3423e.m7241a().m7242a("[GD] need to gd:" + bool);
                                        if (bool.booleanValue()) {
                                            if (C3421c.this.m7232c()) {
                                                LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                                                C3423e.m7241a().m7242a("[GD] reg main node");
                                                C3419a.m7173a().m7192a(linkedBlockingQueue);
                                                boolean zBooleanValue = ((Boolean) linkedBlockingQueue.take()).booleanValue();
                                                C3423e.m7241a().m7242a("[GD] reg main node suc: " + zBooleanValue);
                                                if (zBooleanValue) {
                                                    C3423e.m7241a().m7242a("=> gd");
                                                    C3421c c3421c = C3421c.this;
                                                    c3421c.m7211a(c3421c.f5389g, (String) null);
                                                    C3423e.m7241a().m7242a("<= gd");
                                                    C3423e.m7241a().m7242a("syn state: " + C3421c.this.f5389g);
                                                    if (C3421c.this.f5389g) {
                                                        Thread.sleep(500L);
                                                        C3423e.m7241a().m7242a("=> syn");
                                                        C3421c.this.m7227g();
                                                        C3423e.m7241a().m7242a("<= syn");
                                                        return;
                                                    }
                                                    return;
                                                }
                                            }
                                            C3423e.m7241a().m7242a("[GD] reg sub node");
                                            C3419a.m7173a().m7193b();
                                        }
                                    } catch (Throwable th2) {
                                        FlyLog.getInstance().m7920d(th2);
                                    }
                                }
                            });
                        }
                    }
                }
            });
        }
    }

    /* renamed from: c */
    public boolean m7232c() {
        return this.f5391i == 1;
    }

    /* renamed from: a */
    public static C3421c m7200a() {
        return f5385c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* renamed from: a */
    public void m7208a(final AbstractC3519d<List<HashMap<String, String>>> abstractC3519d) {
        AbstractC3519d<List<HashMap<String, String>>> abstractC3519d2;
        final ArrayList arrayList = new ArrayList();
        try {
            final String packageName = FlySDK.getContext().getPackageName();
            final HashSet hashSet = new HashSet();
            final ArrayList arrayList2 = new ArrayList();
            C3479DH.RequestBuilder requestBuilderQueryIntentServices = null;
            int i11 = 0;
            while (true) {
                ?? r62 = f5383a;
                if (i11 < r62.length) {
                    Intent intent = new Intent((String) r62[i11]);
                    if (requestBuilderQueryIntentServices == null) {
                        requestBuilderQueryIntentServices = C3479DH.requester(FlySDK.getContext());
                    }
                    requestBuilderQueryIntentServices = requestBuilderQueryIntentServices.queryIntentServices(intent, 0);
                    i11++;
                } else {
                    try {
                        break;
                    } catch (Throwable th2) {
                        th = th2;
                        abstractC3519d2 = r62;
                        C3423e.m7241a().m7246b(th);
                        if (abstractC3519d2 != null) {
                            abstractC3519d2.mo6292a(arrayList);
                            return;
                        }
                        return;
                    }
                }
            }
            if (requestBuilderQueryIntentServices != null) {
                requestBuilderQueryIntentServices.request(new C3479DH.DHResponder() { // from class: cn.fly.mgs.a.c.10
                    @Override // cn.fly.tools.utils.C3479DH.DHResponder
                    public void onResponse(C3479DH.DHResponse dHResponse) {
                        for (int i12 = 0; i12 < C3421c.f5383a.length; i12++) {
                            try {
                                List<ResolveInfo> listQueryIntentServices = dHResponse.queryIntentServices(i12);
                                if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                                    for (ResolveInfo resolveInfo : listQueryIntentServices) {
                                        if (!packageName.equals(resolveInfo.serviceInfo.packageName)) {
                                            arrayList2.add(resolveInfo);
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                FlyLog.getInstance().m7920d(th3);
                                AbstractC3519d abstractC3519d3 = abstractC3519d;
                                if (abstractC3519d3 != null) {
                                    abstractC3519d3.mo6292a(arrayList);
                                    return;
                                }
                                return;
                            }
                        }
                        C3421c.this.f5393k = new HashMap();
                        if (arrayList2 == null || C3421c.this.f5393k == null) {
                            AbstractC3519d abstractC3519d4 = abstractC3519d;
                            if (abstractC3519d4 != null) {
                                abstractC3519d4.mo6292a(arrayList);
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList3 = new ArrayList();
                        C3479DH.RequestBuilder mpfof = null;
                        for (ResolveInfo resolveInfo2 : arrayList2) {
                            ServiceInfo serviceInfo = resolveInfo2.serviceInfo;
                            if (serviceInfo.exported && !packageName.equals(serviceInfo.packageName)) {
                                if (mpfof == null) {
                                    mpfof = C3479DH.requester(FlySDK.getContext());
                                }
                                mpfof = mpfof.getMpfof(true, resolveInfo2.serviceInfo.packageName, 128);
                                arrayList3.add(resolveInfo2.serviceInfo.packageName);
                            }
                        }
                        if (mpfof != null) {
                            mpfof.request(new C3479DH.DHResponder() { // from class: cn.fly.mgs.a.c.10.1
                                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                                public void onResponse(C3479DH.DHResponse dHResponse2) {
                                    int i13;
                                    for (int i14 = 0; i14 < arrayList3.size(); i14++) {
                                        try {
                                            ApplicationInfo applicationInfoM7896a = C3463c.m7896a(dHResponse2.getMpfof(i14), (String) arrayList3.get(i14));
                                            Bundle bundle = applicationInfoM7896a != null ? applicationInfoM7896a.metaData : null;
                                            if (bundle != null && !bundle.isEmpty()) {
                                                Object obj = bundle.get("fly_id_ver");
                                                if (obj == null) {
                                                    obj = bundle.get(C3397x.m6972b("010Ycecjeecgchcbcgcc4eZci"));
                                                    i13 = 1;
                                                } else {
                                                    i13 = 0;
                                                }
                                                if (obj != null) {
                                                    AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                                    if (!hashSet.contains(((ResolveInfo) arrayList2.get(i14)).serviceInfo.packageName)) {
                                                        AnonymousClass10 anonymousClass102 = AnonymousClass10.this;
                                                        if (!C3421c.this.m7222c(((ResolveInfo) arrayList2.get(i14)).serviceInfo.packageName)) {
                                                            AnonymousClass10 anonymousClass103 = AnonymousClass10.this;
                                                            hashSet.add(((ResolveInfo) arrayList2.get(i14)).serviceInfo.packageName);
                                                            String strValueOf = String.valueOf(obj);
                                                            HashMap map = new HashMap();
                                                            map.put(C27108b.f102098e, ((ResolveInfo) arrayList2.get(i14)).serviceInfo.packageName);
                                                            map.put("targetVer", strValueOf);
                                                            arrayList.add(map);
                                                            C3421c.this.f5393k.put(((ResolveInfo) arrayList2.get(i14)).serviceInfo.packageName, Integer.valueOf(i13));
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            FlyLog.getInstance().m7920d(th4);
                                            AnonymousClass10 anonymousClass104 = AnonymousClass10.this;
                                            AbstractC3519d abstractC3519d5 = abstractC3519d;
                                            if (abstractC3519d5 != null) {
                                                abstractC3519d5.mo6292a(arrayList);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                    AbstractC3519d abstractC3519d6 = abstractC3519d;
                                    if (abstractC3519d6 != null) {
                                        abstractC3519d6.mo6292a(arrayList);
                                    }
                                }
                            });
                        }
                    }
                });
            } else if (abstractC3519d != null) {
                abstractC3519d.mo6292a(arrayList);
            }
        } catch (Throwable th3) {
            th = th3;
            abstractC3519d2 = abstractC3519d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7219b(final AbstractC3519d<Boolean> abstractC3519d) {
        m7208a(new AbstractC3519d<List<HashMap<String, String>>>() { // from class: cn.fly.mgs.a.c.11
            @Override // cn.fly.tools.utils.AbstractC3519d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo6292a(List<HashMap<String, String>> list) {
                boolean z11 = false;
                try {
                    C3423e.m7241a().m7242a("[GD] avlb uplv tg: " + list);
                    HashMap map = (HashMap) C3422d.m7237a(list, FlyMCL.getSuid(), FlyMGS.getDS());
                    C3423e.m7241a().m7242a("[GD] gd resp:" + map);
                    if (map != null && !map.isEmpty()) {
                        C3421c.this.f5388f = (String) ResHelper.forceCast(map.get("workId"), null);
                        C3421c.this.f5389g = ((Boolean) ResHelper.forceCast(map.get("syncIdState"), Boolean.FALSE)).booleanValue();
                        C3421c.this.f5391i = ((Integer) ResHelper.forceCast(map.get("asMaster"), 0)).intValue();
                        C3421c.this.f5390h = ((Integer) ResHelper.forceCast(map.get("pollTotal"), 0)).intValue();
                        C3421c.this.f5392j = (List) map.get("pkgList");
                        z11 = true;
                    }
                    AbstractC3519d abstractC3519d2 = abstractC3519d;
                    if (abstractC3519d2 != null) {
                        abstractC3519d2.mo6292a(Boolean.valueOf(z11));
                    }
                } catch (Throwable th2) {
                    try {
                        C3423e.m7241a().m7246b(th2);
                    } finally {
                        AbstractC3519d abstractC3519d3 = abstractC3519d;
                        if (abstractC3519d3 != null) {
                            abstractC3519d3.mo6292a(Boolean.FALSE);
                        }
                    }
                }
            }
        });
    }

    /* renamed from: b */
    public void m7231b(String str) {
        C3423e.m7241a().m7242a("[GD] syn newC : " + str + " synFld : " + this.f5395m);
        if (this.f5395m) {
            this.f5387e.execute(new Runnable() { // from class: cn.fly.mgs.a.c.15
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C3421c.this.f5395m) {
                        C3421c.this.m7233d();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7217b(int i11, final String str, String str2, String str3, final AbstractC3519d<HashMap<String, Object>> abstractC3519d) {
        final HashMap<String, Object> map = new HashMap<>();
        try {
            ComponentName componentName = new ComponentName(str, f5384b[((Integer) ResHelper.forceCast(this.f5393k.get(str), 0)).intValue()]);
            Intent intent = new Intent();
            intent.addFlags(411041792);
            intent.setComponent(componentName);
            intent.putExtra("workId", str2);
            intent.putExtra(C3397x.m6972b("004=cbcfchcb"), str3);
            intent.putExtra(C3397x.m6972b("006cii>dgZe;db"), C3390q.m6904a());
            intent.putExtra(C3397x.m6972b("003i,dgdi"), FlySDK.getContext().getPackageName());
            intent.putExtra("guardId", FlyMCL.getSuid());
            intent.putExtra("busType", i11);
            long jCurrentTimeMillis = System.currentTimeMillis();
            map.put("startActivityTime", Long.valueOf(jCurrentTimeMillis));
            FlySDK.getContext().startActivity(intent);
            map.put("startActivityDuration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            Thread.sleep(320L);
            m7204a(FlySDK.getContext(), str, new AbstractC3519d<Boolean>() { // from class: cn.fly.mgs.a.c.7
                @Override // cn.fly.tools.utils.AbstractC3519d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo6292a(Boolean bool) {
                    C3423e.m7241a().m7242a("[GD] stAct rst. pkg: " + str + ", lv: " + bool);
                    if (bool.booleanValue()) {
                        map.put("executeResult", "success");
                    } else {
                        map.put("executeResult", "uncertain");
                    }
                    AbstractC3519d abstractC3519d2 = abstractC3519d;
                    if (abstractC3519d2 != null) {
                        abstractC3519d2.mo6292a(map);
                    }
                }
            });
        } catch (Throwable th2) {
            C3423e.m7241a().m7244a(th2);
            C3423e.m7241a().m7242a("[GD] stAct rst.  pkg: " + str + ", exception: " + th2.getMessage());
            map.put("executeResult", "fail");
            if (abstractC3519d != null) {
                abstractC3519d.mo6292a(map);
            }
        }
    }

    /* renamed from: a */
    public void m7229a(final String str, final boolean z11) {
        this.f5387e.execute(new Runnable() { // from class: cn.fly.mgs.a.c.12
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    Thread.sleep(200L);
                    C3421c.this.m7211a(false, str);
                    if (z11) {
                        Thread.sleep(500L);
                        C3421c.this.m7233d();
                    }
                } catch (Throwable unused) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01ca A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:3:0x0007, B:6:0x002c, B:8:0x0033, B:11:0x003d, B:14:0x006b, B:15:0x0076, B:17:0x007c, B:20:0x00b1, B:23:0x00c5, B:26:0x00d4, B:31:0x0117, B:33:0x011d, B:43:0x019a, B:45:0x01ca, B:47:0x01f4, B:49:0x01fc, B:51:0x0205, B:52:0x0208, B:54:0x0223, B:53:0x021c, B:37:0x0167, B:39:0x0173, B:41:0x0179, B:55:0x0238, B:57:0x0257), top: B:61:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x021c A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:3:0x0007, B:6:0x002c, B:8:0x0033, B:11:0x003d, B:14:0x006b, B:15:0x0076, B:17:0x007c, B:20:0x00b1, B:23:0x00c5, B:26:0x00d4, B:31:0x0117, B:33:0x011d, B:43:0x019a, B:45:0x01ca, B:47:0x01f4, B:49:0x01fc, B:51:0x0205, B:52:0x0208, B:54:0x0223, B:53:0x021c, B:37:0x0167, B:39:0x0173, B:41:0x0179, B:55:0x0238, B:57:0x0257), top: B:61:0x0007 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m7211a(boolean z11, String str) {
        ArrayList arrayList;
        boolean zBooleanValue;
        int i11;
        try {
            boolean zM6876b = C3384k.m6859a().m6876b();
            C3423e.m7241a().m7242a("[EC] isClear upl: " + zM6876b);
            if (zM6876b) {
                int i12 = 0;
                this.f5394l = false;
                int size = this.f5390h;
                if (z11) {
                    size = this.f5392j.size();
                }
                C3423e.m7241a().m7242a("[GD] pu whole: " + z11 + ", pucnt: " + size + ", frm: " + this.f5392j);
                if (size == 0) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (HashMap<String, Object> map : this.f5392j) {
                    String str2 = (String) ResHelper.forceCast(map.get(C3397x.m6972b("003i7dgdi")), null);
                    int iIntValue = ((Integer) ResHelper.forceCast(map.get(C3397x.m6972b("005hHchceIeWeh")), Integer.valueOf(i12))).intValue();
                    if (str2 != null) {
                        HashMap map2 = new HashMap();
                        map2.put(C3397x.m6972b("003iZdgdi"), str2);
                        if (iIntValue <= 0) {
                            map2.put("executeResult", "ooo");
                            arrayList2.add(map2);
                        } else {
                            if (size <= 0) {
                                break;
                            }
                            int i13 = size - 1;
                            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                            int iM7191a = C3419a.m7173a().m7191a(str2, linkedBlockingQueue);
                            C3423e.m7241a().m7242a("[GD] chkAlv_SndTp : " + str2 + ", status: " + iM7191a + ", whole: " + z11);
                            if (iM7191a == 0 && !z11) {
                                if (!str2.equals(str)) {
                                    final LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
                                    m7204a(FlySDK.getContext(), str2, new AbstractC3519d<Boolean>() { // from class: cn.fly.mgs.a.c.13
                                        @Override // cn.fly.tools.utils.AbstractC3519d
                                        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                        public void mo6292a(Boolean bool) {
                                            linkedBlockingQueue2.offer(bool);
                                        }
                                    });
                                    arrayList = arrayList2;
                                    zBooleanValue = ((Boolean) linkedBlockingQueue2.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
                                    C3423e.m7241a().m7242a("[GD] chkAlv_Ap : " + str2 + ", alv: " + zBooleanValue);
                                }
                                C3423e.m7241a().m7242a("[GD] Proc gd: " + str2 + ", alv: " + zBooleanValue + ", times: " + iIntValue + ", pucnt: " + i13);
                                if (!zBooleanValue) {
                                    i11 = i13;
                                    map2.put("executeResult", "alive");
                                } else {
                                    final LinkedBlockingQueue linkedBlockingQueue3 = new LinkedBlockingQueue();
                                    i11 = i13;
                                    m7203a(2000, str2, this.f5388f, C3424f.m7247a().m7253f(), new AbstractC3519d<HashMap<String, Object>>() { // from class: cn.fly.mgs.a.c.14
                                        @Override // cn.fly.tools.utils.AbstractC3519d
                                        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                        public void mo6292a(HashMap<String, Object> map3) {
                                            linkedBlockingQueue3.offer(map3);
                                        }
                                    });
                                    HashMap map3 = (HashMap) linkedBlockingQueue3.poll(3000L, TimeUnit.MILLISECONDS);
                                    if ("uncertain".equals(map3.get("executeResult") != null ? (String) map3.get("executeResult") : null)) {
                                        this.f5394l = true;
                                    }
                                    map2.putAll(map3);
                                    iIntValue--;
                                    map.put(C3397x.m6972b("005h4chce<eGeh"), Integer.valueOf(iIntValue));
                                }
                                map2.put("remainCount", Integer.valueOf(iIntValue));
                                ArrayList arrayList3 = arrayList;
                                arrayList3.add(map2);
                                int i14 = i11;
                                arrayList2 = arrayList3;
                                size = i14;
                                i12 = 0;
                            }
                            arrayList = arrayList2;
                            if (iM7191a == 1) {
                                Boolean bool = (Boolean) linkedBlockingQueue.poll(C23470c.f86893b, TimeUnit.MILLISECONDS);
                                zBooleanValue = bool != null ? bool.booleanValue() : false;
                                C3423e.m7241a().m7242a("[GD] chkAlv_Tp : " + str2 + ", alv: " + zBooleanValue);
                            } else {
                                zBooleanValue = false;
                            }
                            C3423e.m7241a().m7242a("[GD] Proc gd: " + str2 + ", alv: " + zBooleanValue + ", times: " + iIntValue + ", pucnt: " + i13);
                            if (!zBooleanValue) {
                            }
                            map2.put("remainCount", Integer.valueOf(iIntValue));
                            ArrayList arrayList32 = arrayList;
                            arrayList32.add(map2);
                            int i142 = i11;
                            arrayList2 = arrayList32;
                            size = i142;
                            i12 = 0;
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                C3423e.m7241a().m7242a("[GD] pu rst: " + arrayList4);
                if (arrayList4.size() > 0) {
                    C3422d.m7236a(arrayList4, FlyMCL.getSuid(), this.f5388f);
                }
            }
        } catch (Throwable th2) {
            C3423e.m7241a().m7242a("[GD] pu excp: " + th2.getMessage());
            C3423e.m7241a().m7244a(th2);
        }
    }

    /* renamed from: a */
    private void m7209a(String str, long j11) {
        this.f5395m = false;
        Iterator<HashMap<String, Object>> it = this.f5392j.iterator();
        while (it.hasNext()) {
            String str2 = (String) ResHelper.forceCast(it.next().get(C3397x.m6972b("003i!dgdi")), null);
            try {
                C3290a c3290a = new C3290a();
                c3290a.f4615a = 1003;
                Bundle bundle = new Bundle();
                bundle.putString("guardId", str);
                bundle.putLong(C3397x.m6972b("009hEchce(e6ehWhcPceIi"), j11);
                bundle.putString("workId", this.f5388f);
                c3290a.f4619e = bundle;
                C3290a c3290aM6198a = C3297b.m6198a(1, str2, FlyMGS.MGS_TAG, c3290a, 5000L);
                C3423e.m7241a().m7242a("[SYN] snd nid to svr :" + str2 + ", response: " + c3290aM6198a);
            } catch (Throwable th2) {
                C3423e.m7241a().m7244a(th2);
                this.f5395m = true;
            }
        }
    }

    @Override // cn.fly.apc.C3297b.a
    /* renamed from: a */
    public C3290a mo6204a(String str, C3290a c3290a, long j11) {
        Bundle bundle;
        C3423e.m7241a().m7242a("[SYN] onAPCMessageReceive APCMessage:" + c3290a + ", pkg:" + str);
        C3290a c3290a2 = new C3290a();
        String suid = FlyMCL.getSuid();
        long createSuidTime = FlyMCL.getCreateSuidTime();
        int i11 = c3290a.f4615a;
        if (i11 == 1001) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("guardId", suid);
            bundle2.putLong(C3397x.m6972b("009hMchce]e+eh@hc6ceVi"), createSuidTime);
            bundle2.putString(C3397x.m6972b("003i*dgdi"), FlySDK.getContext().getPackageName());
            c3290a2.f4619e = bundle2;
            return c3290a2;
        }
        if (i11 == 1003 && (bundle = c3290a.f4619e) != null) {
            final String string = bundle.getString("guardId");
            final long j12 = bundle.getLong(C3397x.m6972b("009hMchce$e4eh,hc;ce7i"));
            bundle.getString("workId");
            if (string != null && j12 > 0 && !suid.equals(string) && j12 < createSuidTime) {
                new AbstractC3426h() { // from class: cn.fly.mgs.a.c.2
                    @Override // cn.fly.tools.utils.AbstractC3525j
                    /* renamed from: a */
                    public void mo6390a() throws Throwable {
                        C3405a.m7045a(string, j12, new AbstractC3519d<Boolean>() { // from class: cn.fly.mgs.a.c.2.1
                            @Override // cn.fly.tools.utils.AbstractC3519d
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo6292a(Boolean bool) {
                            }
                        });
                    }
                }.start();
            }
        }
        return c3290a2;
    }

    @Override // cn.fly.apc.C3297b.c
    /* renamed from: a */
    public void mo6207a(Bundle bundle) {
        if (bundle != null) {
            Intent intent = new Intent();
            intent.putExtra("workId", bundle.getString("workId"));
            intent.putExtra(C3397x.m6972b("006cii0dg8eVdb"), bundle.getString(C3397x.m6972b("006cii0dg8eVdb")));
            intent.putExtra(C3397x.m6972b("004[cbcfchcb"), bundle.getString(C3397x.m6972b("004[cbcfchcb")));
            intent.putExtra("guardId", bundle.getString("guardId"));
            intent.putExtra(C3397x.m6972b("003iZdgdi"), bundle.getString(C3397x.m6972b("003iZdgdi")));
            intent.putExtra("acServiceType", bundle.getInt("acsActType"));
        }
    }

    @Override // cn.fly.apc.C3297b.b
    /* renamed from: a */
    public HashMap<String, Object> mo6205a(int i11, String str) {
        int i12 = i11 == 1 ? 2001 : i11 == 2 ? 2002 : -1;
        C3423e.m7241a().m7242a("[requestInvokeGd]finalBusType: " + i12);
        if (i12 != -1) {
            HashMap<String, Object> map = new HashMap<>();
            try {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                m7228a(i12, str, new AbstractC3519d<HashMap<String, Object>>() { // from class: cn.fly.mgs.a.c.3
                    @Override // cn.fly.tools.utils.AbstractC3519d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo6292a(HashMap<String, Object> map2) {
                        linkedBlockingQueue.offer(map2);
                    }
                });
                return (HashMap) linkedBlockingQueue.poll(C23470c.f86893b, TimeUnit.MILLISECONDS);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return map;
            }
        }
        return new HashMap<>();
    }

    @Override // cn.fly.apc.C3297b.b
    /* renamed from: a */
    public boolean mo6206a(String str) {
        try {
            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            m7210a(str, new AbstractC3519d<Boolean>() { // from class: cn.fly.mgs.a.c.4
                @Override // cn.fly.tools.utils.AbstractC3519d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo6292a(Boolean bool) {
                    linkedBlockingQueue.offer(bool);
                }
            });
            return ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static void m7204a(Context context, final String str, final AbstractC3519d<Boolean> abstractC3519d) {
        C3479DH.requester(context).getMpfof(true, str, 0).request(new C3479DH.DHResponder() { // from class: cn.fly.mgs.a.c.5
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                try {
                    Object mpfof = dHResponse.getMpfof(new int[0]);
                    if (mpfof == null) {
                        AbstractC3519d abstractC3519d2 = abstractC3519d;
                        if (abstractC3519d2 != null) {
                            abstractC3519d2.mo6292a(Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                    int i11 = C3463c.m7896a(mpfof, str).flags;
                    boolean z11 = (i11 & 1) == 0 && (i11 & 128) == 0;
                    boolean z12 = (i11 & 2097152) == 0;
                    if (z11 && z12) {
                        AbstractC3519d abstractC3519d3 = abstractC3519d;
                        if (abstractC3519d3 != null) {
                            abstractC3519d3.mo6292a(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    AbstractC3519d abstractC3519d4 = abstractC3519d;
                    if (abstractC3519d4 != null) {
                        abstractC3519d4.mo6292a(Boolean.FALSE);
                    }
                } catch (Throwable th2) {
                    C3423e.m7241a().m7246b(th2);
                    AbstractC3519d abstractC3519d5 = abstractC3519d;
                    if (abstractC3519d5 != null) {
                        abstractC3519d5.mo6292a(Boolean.FALSE);
                    }
                }
            }
        });
    }

    /* renamed from: a */
    private void m7203a(int i11, String str, String str2, String str3, AbstractC3519d<HashMap<String, Object>> abstractC3519d) {
        C3423e.m7241a().m7242a("[GD]busType: " + i11 + ", target: " + str + ", workId: " + str2 + ", duid: " + str3);
        m7204a(FlySDK.getContext(), str, new AnonymousClass6(str, abstractC3519d, i11, str2, str3));
    }

    /* renamed from: a */
    public void m7228a(int i11, String str, AbstractC3519d<HashMap<String, Object>> abstractC3519d) {
        m7203a(i11, str, this.f5388f, C3424f.m7247a().m7253f(), abstractC3519d);
    }

    /* renamed from: a */
    private void m7210a(String str, final AbstractC3519d<Boolean> abstractC3519d) {
        C3423e c3423eM7241a;
        StringBuilder sb2;
        boolean z11;
        final boolean[] zArr = {false};
        try {
            if (this.f5396n.equals(str) && abstractC3519d != null) {
                zArr[0] = true;
                abstractC3519d.mo6292a(true);
            }
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            int iM7191a = C3419a.m7173a().m7191a(str, linkedBlockingQueue);
            if (iM7191a == 0) {
                m7204a(this.f5396n, str, new AbstractC3519d<Boolean>() { // from class: cn.fly.mgs.a.c.8
                    @Override // cn.fly.tools.utils.AbstractC3519d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo6292a(Boolean bool) {
                        if (abstractC3519d != null) {
                            zArr[0] = bool.booleanValue();
                            abstractC3519d.mo6292a(Boolean.valueOf(zArr[0]));
                        }
                    }
                });
            } else if (iM7191a == 1) {
                Boolean bool = (Boolean) linkedBlockingQueue.poll(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (bool != null) {
                    zArr[0] = bool.booleanValue();
                }
                if (abstractC3519d != null) {
                    abstractC3519d.mo6292a(Boolean.valueOf(zArr[0]));
                }
            }
            c3423eM7241a = C3423e.m7241a();
            sb2 = new StringBuilder();
            sb2.append("checkAppLive appStatus: ");
            sb2.append(iM7191a);
            sb2.append(", isLive: ");
            z11 = zArr[0];
        } catch (Throwable th2) {
            try {
                C3423e.m7241a().m7244a(th2);
                if (abstractC3519d != null) {
                    abstractC3519d.mo6292a(Boolean.valueOf(zArr[0]));
                }
                c3423eM7241a = C3423e.m7241a();
                sb2 = new StringBuilder();
                sb2.append("checkAppLive appStatus: ");
                sb2.append(-1);
                sb2.append(", isLive: ");
                z11 = zArr[0];
            } catch (Throwable th3) {
                C3423e.m7241a().m7242a("checkAppLive appStatus: -1, isLive: " + zArr[0]);
                throw th3;
            }
        }
        sb2.append(z11);
        c3423eM7241a.m7242a(sb2.toString());
    }
}
