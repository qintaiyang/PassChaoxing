package cn.fly.mgs.p036a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import cn.fly.FlySDK;
import cn.fly.apc.C2691a;
import cn.fly.apc.C2698b;
import cn.fly.commons.C2728c;
import cn.fly.commons.C2785k;
import cn.fly.commons.C2791q;
import cn.fly.commons.C2798x;
import cn.fly.mcl.C2803a;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.p034b.C2806a;
import cn.fly.mgs.FlyMGS;
import cn.fly.tools.C2848c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.ActivityTracker;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.utils.d;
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
public class C2822c implements C2698b.a, C2698b.b, C2698b.c {

    /* renamed from: a */
    private static final String[] f3434a = {"cn.fly.intent.FLY_ID_SERVICE", C2798x.m3412b("029bXcjceckcecjeeckchEdhedh1ckgbfgeicgddekcgdkfhfifjdddcfh")};

    /* renamed from: b */
    private static final String[] f3435b = {"cn.fly.id.FlyIDActivity", C2798x.m3412b("024b_cjceckcecjeeckchcbckgbcjeeddekec+bhLchccchXhYdb")};

    /* renamed from: c */
    private static C2822c f3436c = new C2822c();

    /* renamed from: d */
    private static AtomicBoolean f3437d = new AtomicBoolean(false);

    /* renamed from: l */
    private boolean f3445l;

    /* renamed from: m */
    private boolean f3446m;

    /* renamed from: e */
    private ExecutorService f3438e = Executors.newSingleThreadExecutor();

    /* renamed from: f */
    private String f3439f = null;

    /* renamed from: g */
    private boolean f3440g = false;

    /* renamed from: h */
    private int f3441h = 0;

    /* renamed from: i */
    private int f3442i = 0;

    /* renamed from: j */
    private List<HashMap<String, Object>> f3443j = null;

    /* renamed from: k */
    private HashMap<String, Integer> f3444k = null;

    /* renamed from: n */
    private Context f3447n = FlySDK.getContext();

    /* renamed from: cn.fly.mgs.a.c$6, reason: invalid class name */
    public class AnonymousClass6 extends d<Boolean> {

        /* renamed from: a */
        final /* synthetic */ String f3479a;

        /* renamed from: b */
        final /* synthetic */ d f3480b;

        /* renamed from: c */
        final /* synthetic */ int f3481c;

        /* renamed from: d */
        final /* synthetic */ String f3482d;

        /* renamed from: e */
        final /* synthetic */ String f3483e;

        public AnonymousClass6(String str, d dVar, int i2, String str2, String str3) {
            this.f3479a = str;
            this.f3480b = dVar;
            this.f3481c = i2;
            this.f3482d = str2;
            this.f3483e = str3;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void m3741a(Boolean bool) {
            C2824e.m3761a().m3762a("[GD]target: " + this.f3479a + ", isLv: " + bool);
            if (bool.booleanValue()) {
                d dVar = this.f3480b;
                if (dVar != null) {
                    dVar.a(new HashMap());
                    return;
                }
                return;
            }
            if (C2822c.this.f3444k == null) {
                C2822c.this.m3699a(new d<List<HashMap<String, String>>>() { // from class: cn.fly.mgs.a.c.6.1
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void m3742a(List<HashMap<String, String>> list) {
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        if (anonymousClass6.f3480b != null) {
                            C2822c.this.m3708b(anonymousClass6.f3481c, anonymousClass6.f3479a, anonymousClass6.f3482d, anonymousClass6.f3483e, new d<HashMap<String, Object>>() { // from class: cn.fly.mgs.a.c.6.1.1
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void m3744a(HashMap<String, Object> map) {
                                    AnonymousClass6.this.f3480b.a(map);
                                }
                            });
                        }
                    }
                });
            } else if (this.f3480b != null) {
                C2822c.this.m3708b(this.f3481c, this.f3479a, this.f3482d, this.f3483e, new d<HashMap<String, Object>>() { // from class: cn.fly.mgs.a.c.6.2
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void m3746a(HashMap<String, Object> map) {
                        AnonymousClass6.this.f3480b.a(map);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m3713c(String str) {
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
    private void m3717f() {
        try {
            if (f3437d.compareAndSet(false, true)) {
                FlySDK.init(FlySDK.getContext());
                C2698b.m2603a(FlySDK.getContext());
                String strM3773f = C2825f.m3767a().m3773f();
                C2698b.m2607a(FlyMGS.MGS_TAG, this);
                C2698b.m2605a((C2698b.c) this);
                C2698b.m2604a((C2698b.b) this);
                C2806a.m3487a(FlySDK.getContext(), C2791q.m3341a(), strM3773f);
                FlyMCL.getSuid();
                C2824e.m3761a().m3762a("init guardId:" + FlyMCL.getSuid() + ", time: " + FlyMCL.getCreateSuidTime());
            }
        } catch (Throwable th) {
            C2824e.m3761a().m3766b(th);
        }
    }

    /* renamed from: d */
    public void m3724d() {
        if (this.f3440g) {
            m3718g();
        }
    }

    private C2822c() {
        ActivityTracker.getInstance(FlySDK.getContext()).addTracker(C2803a.m3459a(new C2803a.a() { // from class: cn.fly.mgs.a.c.1
            @Override // cn.fly.mcl.C2803a.a
            /* renamed from: a */
            public void mo3460a() {
                if (C2822c.this.f3445l) {
                    C2822c.this.m3720a((String) null, true);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m3718g() {
        Bundle bundle;
        C2824e.m3761a().m3762a("[SYN] frm: " + this.f3443j);
        List<HashMap<String, Object>> list = this.f3443j;
        if (list != null && list.size() != 0) {
            String suid = FlyMCL.getSuid();
            long createSuidTime = FlyMCL.getCreateSuidTime();
            Iterator<HashMap<String, Object>> it = this.f3443j.iterator();
            String str = suid;
            while (it.hasNext()) {
                C2691a c2691aM2602a = null;
                String str2 = (String) ResHelper.forceCast(it.next().get(C2798x.m3412b("003iKdgdi")), (Object) null);
                C2691a c2691a = new C2691a();
                c2691a.f2666a = PointerIconCompat.TYPE_CONTEXT_MENU;
                try {
                    c2691aM2602a = C2698b.m2602a(1, str2, FlyMGS.MGS_TAG, c2691a, 5000L);
                } catch (Throwable th) {
                    C2824e.m3761a().m3766b(th);
                }
                C2824e.m3761a().m3762a("[SYN] clt svr ids: " + str2 + ", response:" + c2691aM2602a);
                if (c2691aM2602a != null && (bundle = c2691aM2602a.f2670e) != null) {
                    String string = bundle.getString("guardId");
                    long j2 = bundle.getLong(C2798x.m3412b("009h6chce[e?eh4hc ce@i"));
                    if (!TextUtils.isEmpty(string) && j2 > 0 && j2 < createSuidTime) {
                        str = string;
                        createSuidTime = j2;
                    }
                }
            }
            C2824e.m3761a().m3762a("[SYN] clt done nid :" + str + ", oid: " + suid);
            if (!str.equals(suid)) {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                C2806a.m3491a(str, createSuidTime, new d<Boolean>() { // from class: cn.fly.mgs.a.c.16
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void m3732a(Boolean bool) {
                        linkedBlockingQueue.offer(bool);
                    }
                });
                try {
                    ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).getClass();
                } catch (Throwable th2) {
                    FlyLog.getInstance().d(th2);
                }
            }
            m3700a(str, createSuidTime);
        }
    }

    /* renamed from: b */
    public void m3721b() throws Throwable {
        m3717f();
        if (!FlyMGS.getDS()) {
            C2824e.m3761a().m3762a("DS off");
        } else {
            DH.requester(FlySDK.getContext()).getAInfoForPkg(FlySDK.getContext().getPackageName(), 128).request(new DH.DHResponder() { // from class: cn.fly.mgs.a.c.9
                public void onResponse(DH.DHResponse dHResponse) {
                    Bundle bundle;
                    ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(new int[0]);
                    String strValueOf = null;
                    if (aInfoForPkg != null && (bundle = aInfoForPkg.metaData) != null && !bundle.isEmpty()) {
                        Object obj = bundle.get("disable_fly_a_guard");
                        if (obj == null) {
                            obj = bundle.get(C2798x.m3412b("019Jcbcheh6c6ee3fe$cgcecjeecg$c9cgdicf*c1cicb"));
                        }
                        if (obj != null) {
                            strValueOf = String.valueOf(obj);
                        }
                    }
                    C2824e.m3761a().m3762a("active disable gd:" + strValueOf);
                    if (C2798x.m3412b("004h[cicfUe").equals(strValueOf)) {
                        return;
                    }
                    C2728c.m2954a(C2798x.m3412b("002bDcb"), C2798x.m3412b("006Jgdgdgegegege"), 0L);
                    boolean zM3313b = C2785k.m3296a().m3313b();
                    C2824e.m3761a().m3762a("[EC] isClear init: " + zM3313b);
                    if (zM3313b) {
                        boolean z = ((Integer) C2728c.m2954a(C2798x.m3412b("003cff"), 1, 0L)).intValue() == 1;
                        C2824e.m3761a().m3762a("als on: " + z);
                        if (z) {
                            C2822c.this.m3710b(new d<Boolean>() { // from class: cn.fly.mgs.a.c.9.1
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void m3753a(Boolean bool) {
                                    try {
                                        C2824e.m3761a().m3762a("[GD] need to gd:" + bool);
                                        if (bool.booleanValue()) {
                                            if (C2822c.this.m3723c()) {
                                                LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                                                C2824e.m3761a().m3762a("[GD] reg main node");
                                                C2820a.m3661a().m3680a(linkedBlockingQueue);
                                                boolean zBooleanValue = ((Boolean) linkedBlockingQueue.take()).booleanValue();
                                                C2824e.m3761a().m3762a("[GD] reg main node suc: " + zBooleanValue);
                                                if (zBooleanValue) {
                                                    C2824e.m3761a().m3762a("=> gd");
                                                    C2822c c2822c = C2822c.this;
                                                    c2822c.m3702a(c2822c.f3440g, (String) null);
                                                    C2824e.m3761a().m3762a("<= gd");
                                                    C2824e.m3761a().m3762a("syn state: " + C2822c.this.f3440g);
                                                    if (C2822c.this.f3440g) {
                                                        Thread.sleep(500L);
                                                        C2824e.m3761a().m3762a("=> syn");
                                                        C2822c.this.m3718g();
                                                        C2824e.m3761a().m3762a("<= syn");
                                                        return;
                                                    }
                                                    return;
                                                }
                                            }
                                            C2824e.m3761a().m3762a("[GD] reg sub node");
                                            C2820a.m3661a().m3681b();
                                        }
                                    } catch (Throwable th) {
                                        FlyLog.getInstance().d(th);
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
    public boolean m3723c() {
        return this.f3442i == 1;
    }

    /* renamed from: a */
    public static C2822c m3691a() {
        return f3436c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* renamed from: a */
    public void m3699a(final d<List<HashMap<String, String>>> dVar) {
        d<List<HashMap<String, String>>> dVar2;
        final ArrayList arrayList = new ArrayList();
        try {
            final String packageName = FlySDK.getContext().getPackageName();
            final HashSet hashSet = new HashSet();
            final ArrayList arrayList2 = new ArrayList();
            DH.RequestBuilder requestBuilderQueryIntentServices = null;
            int i2 = 0;
            while (true) {
                ?? r6 = f3434a;
                if (i2 < r6.length) {
                    Intent intent = new Intent((String) r6[i2]);
                    if (requestBuilderQueryIntentServices == null) {
                        requestBuilderQueryIntentServices = DH.requester(FlySDK.getContext());
                    }
                    requestBuilderQueryIntentServices = requestBuilderQueryIntentServices.queryIntentServices(intent, 0);
                    i2++;
                } else {
                    try {
                        break;
                    } catch (Throwable th) {
                        th = th;
                        dVar2 = r6;
                        C2824e.m3761a().m3766b(th);
                        if (dVar2 != null) {
                            dVar2.a(arrayList);
                            return;
                        }
                        return;
                    }
                }
            }
            if (requestBuilderQueryIntentServices != null) {
                requestBuilderQueryIntentServices.request(new DH.DHResponder() { // from class: cn.fly.mgs.a.c.10
                    public void onResponse(DH.DHResponse dHResponse) {
                        for (int i3 = 0; i3 < C2822c.f3434a.length; i3++) {
                            try {
                                List<ResolveInfo> listQueryIntentServices = dHResponse.queryIntentServices(new int[]{i3});
                                if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                                    for (ResolveInfo resolveInfo : listQueryIntentServices) {
                                        if (!packageName.equals(resolveInfo.serviceInfo.packageName)) {
                                            arrayList2.add(resolveInfo);
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                FlyLog.getInstance().d(th2);
                                d dVar3 = dVar;
                                if (dVar3 != null) {
                                    dVar3.a(arrayList);
                                    return;
                                }
                                return;
                            }
                        }
                        C2822c.this.f3444k = new HashMap();
                        if (arrayList2 == null || C2822c.this.f3444k == null) {
                            d dVar4 = dVar;
                            if (dVar4 != null) {
                                dVar4.a(arrayList);
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList3 = new ArrayList();
                        DH.RequestBuilder mpfof = null;
                        for (ResolveInfo resolveInfo2 : arrayList2) {
                            ServiceInfo serviceInfo = resolveInfo2.serviceInfo;
                            if (serviceInfo.exported && !packageName.equals(serviceInfo.packageName)) {
                                if (mpfof == null) {
                                    mpfof = DH.requester(FlySDK.getContext());
                                }
                                mpfof = mpfof.getMpfof(true, resolveInfo2.serviceInfo.packageName, 128);
                                arrayList3.add(resolveInfo2.serviceInfo.packageName);
                            }
                        }
                        if (mpfof != null) {
                            mpfof.request(new DH.DHResponder() { // from class: cn.fly.mgs.a.c.10.1
                                public void onResponse(DH.DHResponse dHResponse2) {
                                    int i4;
                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                        try {
                                            ApplicationInfo applicationInfoM4007a = C2848c.m4007a(dHResponse2.getMpfof(new int[]{i5}), (String) arrayList3.get(i5));
                                            Bundle bundle = applicationInfoM4007a != null ? applicationInfoM4007a.metaData : null;
                                            if (bundle != null && !bundle.isEmpty()) {
                                                Object obj = bundle.get("fly_id_ver");
                                                if (obj == null) {
                                                    obj = bundle.get(C2798x.m3412b("010Ycecjeecgchcbcgcc4eZci"));
                                                    i4 = 1;
                                                } else {
                                                    i4 = 0;
                                                }
                                                if (obj != null) {
                                                    AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                                    if (!hashSet.contains(((ResolveInfo) arrayList2.get(i5)).serviceInfo.packageName)) {
                                                        AnonymousClass10 anonymousClass102 = AnonymousClass10.this;
                                                        if (!C2822c.this.m3713c(((ResolveInfo) arrayList2.get(i5)).serviceInfo.packageName)) {
                                                            AnonymousClass10 anonymousClass103 = AnonymousClass10.this;
                                                            hashSet.add(((ResolveInfo) arrayList2.get(i5)).serviceInfo.packageName);
                                                            String strValueOf = String.valueOf(obj);
                                                            HashMap map = new HashMap();
                                                            map.put("appPackage", ((ResolveInfo) arrayList2.get(i5)).serviceInfo.packageName);
                                                            map.put("targetVer", strValueOf);
                                                            arrayList.add(map);
                                                            C2822c.this.f3444k.put(((ResolveInfo) arrayList2.get(i5)).serviceInfo.packageName, Integer.valueOf(i4));
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            FlyLog.getInstance().d(th3);
                                            AnonymousClass10 anonymousClass104 = AnonymousClass10.this;
                                            d dVar5 = dVar;
                                            if (dVar5 != null) {
                                                dVar5.a(arrayList);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                    d dVar6 = dVar;
                                    if (dVar6 != null) {
                                        dVar6.a(arrayList);
                                    }
                                }
                            });
                        }
                    }
                });
            } else if (dVar != null) {
                dVar.a(arrayList);
            }
        } catch (Throwable th2) {
            th = th2;
            dVar2 = dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3710b(final d<Boolean> dVar) {
        m3699a(new d<List<HashMap<String, String>>>() { // from class: cn.fly.mgs.a.c.11
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void m3725a(List<HashMap<String, String>> list) {
                boolean z = false;
                try {
                    C2824e.m3761a().m3762a("[GD] avlb uplv tg: " + list);
                    HashMap map = (HashMap) C2823d.m3757a(list, FlyMCL.getSuid(), FlyMGS.getDS());
                    C2824e.m3761a().m3762a("[GD] gd resp:" + map);
                    if (map != null && !map.isEmpty()) {
                        C2822c.this.f3439f = (String) ResHelper.forceCast(map.get("workId"), (Object) null);
                        C2822c.this.f3440g = ((Boolean) ResHelper.forceCast(map.get("syncIdState"), Boolean.FALSE)).booleanValue();
                        C2822c.this.f3442i = ((Integer) ResHelper.forceCast(map.get("asMaster"), 0)).intValue();
                        C2822c.this.f3441h = ((Integer) ResHelper.forceCast(map.get("pollTotal"), 0)).intValue();
                        C2822c.this.f3443j = (List) map.get("pkgList");
                        z = true;
                    }
                    d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.a(Boolean.valueOf(z));
                    }
                } catch (Throwable th) {
                    try {
                        C2824e.m3761a().m3766b(th);
                    } finally {
                        d dVar3 = dVar;
                        if (dVar3 != null) {
                            dVar3.a(Boolean.FALSE);
                        }
                    }
                }
            }
        });
    }

    /* renamed from: b */
    public void m3722b(String str) {
        C2824e.m3761a().m3762a("[GD] syn newC : " + str + " synFld : " + this.f3446m);
        if (this.f3446m) {
            this.f3438e.execute(new Runnable() { // from class: cn.fly.mgs.a.c.15
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C2822c.this.f3446m) {
                        C2822c.this.m3724d();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3708b(int i2, final String str, String str2, String str3, final d<HashMap<String, Object>> dVar) {
        final HashMap map = new HashMap();
        try {
            ComponentName componentName = new ComponentName(str, f3435b[((Integer) ResHelper.forceCast(this.f3444k.get(str), 0)).intValue()]);
            Intent intent = new Intent();
            intent.addFlags(411041792);
            intent.setComponent(componentName);
            intent.putExtra("workId", str2);
            intent.putExtra(C2798x.m3412b("004=cbcfchcb"), str3);
            intent.putExtra(C2798x.m3412b("006cii>dgZe;db"), C2791q.m3341a());
            intent.putExtra(C2798x.m3412b("003i,dgdi"), FlySDK.getContext().getPackageName());
            intent.putExtra("guardId", FlyMCL.getSuid());
            intent.putExtra("busType", i2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            map.put("startActivityTime", Long.valueOf(jCurrentTimeMillis));
            FlySDK.getContext().startActivity(intent);
            map.put("startActivityDuration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            Thread.sleep(320L);
            m3695a(FlySDK.getContext(), str, new d<Boolean>() { // from class: cn.fly.mgs.a.c.7
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void m3749a(Boolean bool) {
                    C2824e.m3761a().m3762a("[GD] stAct rst. pkg: " + str + ", lv: " + bool);
                    if (bool.booleanValue()) {
                        map.put("executeResult", "success");
                    } else {
                        map.put("executeResult", "uncertain");
                    }
                    d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.a(map);
                    }
                }
            });
        } catch (Throwable th) {
            C2824e.m3761a().m3764a(th);
            C2824e.m3761a().m3762a("[GD] stAct rst.  pkg: " + str + ", exception: " + th.getMessage());
            map.put("executeResult", "fail");
            if (dVar != null) {
                dVar.a(map);
            }
        }
    }

    /* renamed from: a */
    public void m3720a(final String str, final boolean z) {
        this.f3438e.execute(new Runnable() { // from class: cn.fly.mgs.a.c.12
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    Thread.sleep(200L);
                    C2822c.this.m3702a(false, str);
                    if (z) {
                        Thread.sleep(500L);
                        C2822c.this.m3724d();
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
    public void m3702a(boolean z, String str) {
        ArrayList arrayList;
        boolean zBooleanValue;
        int i2;
        try {
            boolean zM3313b = C2785k.m3296a().m3313b();
            C2824e.m3761a().m3762a("[EC] isClear upl: " + zM3313b);
            if (zM3313b) {
                int i3 = 0;
                this.f3445l = false;
                int size = this.f3441h;
                if (z) {
                    size = this.f3443j.size();
                }
                C2824e.m3761a().m3762a("[GD] pu whole: " + z + ", pucnt: " + size + ", frm: " + this.f3443j);
                if (size == 0) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (HashMap<String, Object> map : this.f3443j) {
                    String str2 = (String) ResHelper.forceCast(map.get(C2798x.m3412b("003i7dgdi")), (Object) null);
                    int iIntValue = ((Integer) ResHelper.forceCast(map.get(C2798x.m3412b("005hHchceIeWeh")), Integer.valueOf(i3))).intValue();
                    if (str2 != null) {
                        HashMap map2 = new HashMap();
                        map2.put(C2798x.m3412b("003iZdgdi"), str2);
                        if (iIntValue <= 0) {
                            map2.put("executeResult", "ooo");
                            arrayList2.add(map2);
                        } else {
                            if (size <= 0) {
                                break;
                            }
                            int i4 = size - 1;
                            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                            int iM3679a = C2820a.m3661a().m3679a(str2, linkedBlockingQueue);
                            C2824e.m3761a().m3762a("[GD] chkAlv_SndTp : " + str2 + ", status: " + iM3679a + ", whole: " + z);
                            if (iM3679a == 0 && !z) {
                                if (!str2.equals(str)) {
                                    final LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
                                    m3695a(FlySDK.getContext(), str2, new d<Boolean>() { // from class: cn.fly.mgs.a.c.13
                                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                        public void m3728a(Boolean bool) {
                                            linkedBlockingQueue2.offer(bool);
                                        }
                                    });
                                    arrayList = arrayList2;
                                    zBooleanValue = ((Boolean) linkedBlockingQueue2.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
                                    C2824e.m3761a().m3762a("[GD] chkAlv_Ap : " + str2 + ", alv: " + zBooleanValue);
                                }
                                C2824e.m3761a().m3762a("[GD] Proc gd: " + str2 + ", alv: " + zBooleanValue + ", times: " + iIntValue + ", pucnt: " + i4);
                                if (!zBooleanValue) {
                                    i2 = i4;
                                    map2.put("executeResult", "alive");
                                } else {
                                    final LinkedBlockingQueue linkedBlockingQueue3 = new LinkedBlockingQueue();
                                    i2 = i4;
                                    m3694a(2000, str2, this.f3439f, C2825f.m3767a().m3773f(), new d<HashMap<String, Object>>() { // from class: cn.fly.mgs.a.c.14
                                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                        public void m3729a(HashMap<String, Object> map3) {
                                            linkedBlockingQueue3.offer(map3);
                                        }
                                    });
                                    HashMap map3 = (HashMap) linkedBlockingQueue3.poll(3000L, TimeUnit.MILLISECONDS);
                                    if ("uncertain".equals(map3.get("executeResult") != null ? (String) map3.get("executeResult") : null)) {
                                        this.f3445l = true;
                                    }
                                    map2.putAll(map3);
                                    iIntValue--;
                                    map.put(C2798x.m3412b("005h4chce<eGeh"), Integer.valueOf(iIntValue));
                                }
                                map2.put("remainCount", Integer.valueOf(iIntValue));
                                ArrayList arrayList3 = arrayList;
                                arrayList3.add(map2);
                                int i5 = i2;
                                arrayList2 = arrayList3;
                                size = i5;
                                i3 = 0;
                            }
                            arrayList = arrayList2;
                            if (iM3679a == 1) {
                                Boolean bool = (Boolean) linkedBlockingQueue.poll(2000L, TimeUnit.MILLISECONDS);
                                zBooleanValue = bool != null ? bool.booleanValue() : false;
                                C2824e.m3761a().m3762a("[GD] chkAlv_Tp : " + str2 + ", alv: " + zBooleanValue);
                            } else {
                                zBooleanValue = false;
                            }
                            C2824e.m3761a().m3762a("[GD] Proc gd: " + str2 + ", alv: " + zBooleanValue + ", times: " + iIntValue + ", pucnt: " + i4);
                            if (!zBooleanValue) {
                            }
                            map2.put("remainCount", Integer.valueOf(iIntValue));
                            ArrayList arrayList32 = arrayList;
                            arrayList32.add(map2);
                            int i52 = i2;
                            arrayList2 = arrayList32;
                            size = i52;
                            i3 = 0;
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                C2824e.m3761a().m3762a("[GD] pu rst: " + arrayList4);
                if (arrayList4.size() > 0) {
                    C2823d.m3756a(arrayList4, FlyMCL.getSuid(), this.f3439f);
                }
            }
        } catch (Throwable th) {
            C2824e.m3761a().m3762a("[GD] pu excp: " + th.getMessage());
            C2824e.m3761a().m3764a(th);
        }
    }

    /* renamed from: a */
    private void m3700a(String str, long j2) {
        this.f3446m = false;
        Iterator<HashMap<String, Object>> it = this.f3443j.iterator();
        while (it.hasNext()) {
            String str2 = (String) ResHelper.forceCast(it.next().get(C2798x.m3412b("003i!dgdi")), (Object) null);
            try {
                C2691a c2691a = new C2691a();
                c2691a.f2666a = PointerIconCompat.TYPE_HELP;
                Bundle bundle = new Bundle();
                bundle.putString("guardId", str);
                bundle.putLong(C2798x.m3412b("009hEchce(e6ehWhcPceIi"), j2);
                bundle.putString("workId", this.f3439f);
                c2691a.f2670e = bundle;
                C2691a c2691aM2602a = C2698b.m2602a(1, str2, FlyMGS.MGS_TAG, c2691a, 5000L);
                C2824e.m3761a().m3762a("[SYN] snd nid to svr :" + str2 + ", response: " + c2691aM2602a);
            } catch (Throwable th) {
                C2824e.m3761a().m3764a(th);
                this.f3446m = true;
            }
        }
    }

    @Override // cn.fly.apc.C2698b.a
    /* renamed from: a */
    public C2691a mo2608a(String str, C2691a c2691a, long j2) {
        Bundle bundle;
        C2824e.m3761a().m3762a("[SYN] onAPCMessageReceive APCMessage:" + c2691a + ", pkg:" + str);
        C2691a c2691a2 = new C2691a();
        String suid = FlyMCL.getSuid();
        long createSuidTime = FlyMCL.getCreateSuidTime();
        int i2 = c2691a.f2666a;
        if (i2 == 1001) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("guardId", suid);
            bundle2.putLong(C2798x.m3412b("009hMchce]e+eh@hc6ceVi"), createSuidTime);
            bundle2.putString(C2798x.m3412b("003i*dgdi"), FlySDK.getContext().getPackageName());
            c2691a2.f2670e = bundle2;
            return c2691a2;
        }
        if (i2 == 1003 && (bundle = c2691a.f2670e) != null) {
            final String string = bundle.getString("guardId");
            final long j3 = bundle.getLong(C2798x.m3412b("009hMchce$e4eh,hc;ce7i"));
            bundle.getString("workId");
            if (string != null && j3 > 0 && !suid.equals(string) && j3 < createSuidTime) {
                new AbstractC2827h() { // from class: cn.fly.mgs.a.c.2
                    /* renamed from: a */
                    public void m3733a() throws Throwable {
                        C2806a.m3491a(string, j3, new d<Boolean>() { // from class: cn.fly.mgs.a.c.2.1
                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                            public void m3735a(Boolean bool) {
                            }
                        });
                    }
                }.start();
            }
        }
        return c2691a2;
    }

    @Override // cn.fly.apc.C2698b.c
    /* renamed from: a */
    public void mo2611a(Bundle bundle) {
        if (bundle != null) {
            Intent intent = new Intent();
            intent.putExtra("workId", bundle.getString("workId"));
            intent.putExtra(C2798x.m3412b("006cii0dg8eVdb"), bundle.getString(C2798x.m3412b("006cii0dg8eVdb")));
            intent.putExtra(C2798x.m3412b("004[cbcfchcb"), bundle.getString(C2798x.m3412b("004[cbcfchcb")));
            intent.putExtra("guardId", bundle.getString("guardId"));
            intent.putExtra(C2798x.m3412b("003iZdgdi"), bundle.getString(C2798x.m3412b("003iZdgdi")));
            intent.putExtra("acServiceType", bundle.getInt("acsActType"));
        }
    }

    @Override // cn.fly.apc.C2698b.b
    /* renamed from: a */
    public HashMap<String, Object> mo2609a(int i2, String str) {
        int i3 = i2 == 1 ? 2001 : i2 == 2 ? 2002 : -1;
        C2824e.m3761a().m3762a("[requestInvokeGd]finalBusType: " + i3);
        if (i3 != -1) {
            HashMap<String, Object> map = new HashMap<>();
            try {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                m3719a(i3, str, new d<HashMap<String, Object>>() { // from class: cn.fly.mgs.a.c.3
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void m3736a(HashMap<String, Object> map2) {
                        linkedBlockingQueue.offer(map2);
                    }
                });
                return (HashMap) linkedBlockingQueue.poll(2000L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
                return map;
            }
        }
        return new HashMap<>();
    }

    @Override // cn.fly.apc.C2698b.b
    /* renamed from: a */
    public boolean mo2610a(String str) {
        try {
            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            m3701a(str, new d<Boolean>() { // from class: cn.fly.mgs.a.c.4
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void m3739a(Boolean bool) {
                    linkedBlockingQueue.offer(bool);
                }
            });
            return ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static void m3695a(Context context, final String str, final d<Boolean> dVar) {
        DH.requester(context).getMpfof(true, str, 0).request(new DH.DHResponder() { // from class: cn.fly.mgs.a.c.5
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    Object mpfof = dHResponse.getMpfof(new int[0]);
                    if (mpfof == null) {
                        d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.a(Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                    int i2 = C2848c.m4007a(mpfof, str).flags;
                    boolean z = (i2 & 1) == 0 && (i2 & 128) == 0;
                    boolean z2 = (i2 & 2097152) == 0;
                    if (z && z2) {
                        d dVar3 = dVar;
                        if (dVar3 != null) {
                            dVar3.a(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    d dVar4 = dVar;
                    if (dVar4 != null) {
                        dVar4.a(Boolean.FALSE);
                    }
                } catch (Throwable th) {
                    C2824e.m3761a().m3766b(th);
                    d dVar5 = dVar;
                    if (dVar5 != null) {
                        dVar5.a(Boolean.FALSE);
                    }
                }
            }
        });
    }

    /* renamed from: a */
    private void m3694a(int i2, String str, String str2, String str3, d<HashMap<String, Object>> dVar) {
        C2824e.m3761a().m3762a("[GD]busType: " + i2 + ", target: " + str + ", workId: " + str2 + ", duid: " + str3);
        m3695a(FlySDK.getContext(), str, new AnonymousClass6(str, dVar, i2, str2, str3));
    }

    /* renamed from: a */
    public void m3719a(int i2, String str, d<HashMap<String, Object>> dVar) {
        m3694a(i2, str, this.f3439f, C2825f.m3767a().m3773f(), dVar);
    }

    /* renamed from: a */
    private void m3701a(String str, final d<Boolean> dVar) {
        C2824e c2824eM3761a;
        StringBuilder sb;
        boolean z;
        final boolean[] zArr = {false};
        try {
            if (this.f3447n.equals(str) && dVar != null) {
                zArr[0] = true;
                dVar.a(true);
            }
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            int iM3679a = C2820a.m3661a().m3679a(str, linkedBlockingQueue);
            if (iM3679a == 0) {
                m3695a(this.f3447n, str, new d<Boolean>() { // from class: cn.fly.mgs.a.c.8
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void m3751a(Boolean bool) {
                        if (dVar != null) {
                            zArr[0] = bool.booleanValue();
                            dVar.a(Boolean.valueOf(zArr[0]));
                        }
                    }
                });
            } else if (iM3679a == 1) {
                Boolean bool = (Boolean) linkedBlockingQueue.poll(2000L, TimeUnit.MILLISECONDS);
                if (bool != null) {
                    zArr[0] = bool.booleanValue();
                }
                if (dVar != null) {
                    dVar.a(Boolean.valueOf(zArr[0]));
                }
            }
            c2824eM3761a = C2824e.m3761a();
            sb = new StringBuilder();
            sb.append("checkAppLive appStatus: ");
            sb.append(iM3679a);
            sb.append(", isLive: ");
            z = zArr[0];
        } catch (Throwable th) {
            try {
                C2824e.m3761a().m3764a(th);
                if (dVar != null) {
                    dVar.a(Boolean.valueOf(zArr[0]));
                }
                c2824eM3761a = C2824e.m3761a();
                sb = new StringBuilder();
                sb.append("checkAppLive appStatus: ");
                sb.append(-1);
                sb.append(", isLive: ");
                z = zArr[0];
            } catch (Throwable th2) {
                C2824e.m3761a().m3762a("checkAppLive appStatus: -1, isLive: " + zArr[0]);
                throw th2;
            }
        }
        sb.append(z);
        c2824eM3761a.m3762a(sb.toString());
    }
}
