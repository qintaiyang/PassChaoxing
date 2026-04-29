package cn.fly.mgs.p051a;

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
import cn.fly.apc.C2774a;
import cn.fly.apc.C2781b;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2868k;
import cn.fly.commons.C2874q;
import cn.fly.commons.C2881x;
import cn.fly.mcl.C2886a;
import cn.fly.mcl.FlyMCL;
import cn.fly.mcl.p049b.C2889a;
import cn.fly.mgs.FlyMGS;
import cn.fly.tools.C2947c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.ActivityTracker;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.ResHelper;
import com.alipay.sdk.app.PayTask;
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
import p284n2.C6273f;

/* renamed from: cn.fly.mgs.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2905c implements C2781b.a, C2781b.b, C2781b.c {

    /* renamed from: a */
    private static final String[] f3676a = {"cn.fly.intent.FLY_ID_SERVICE", C2881x.m3681b("029bXcjceckcecjeeckchEdhedh1ckgbfgeicgddekcgdkfhfifjdddcfh")};

    /* renamed from: b */
    private static final String[] f3677b = {"cn.fly.id.FlyIDActivity", C2881x.m3681b("024b_cjceckcecjeeckchcbckgbcjeeddekec+bhLchccchXhYdb")};

    /* renamed from: c */
    private static C2905c f3678c = new C2905c();

    /* renamed from: d */
    private static AtomicBoolean f3679d = new AtomicBoolean(false);

    /* renamed from: l */
    private boolean f3687l;

    /* renamed from: m */
    private boolean f3688m;

    /* renamed from: e */
    private ExecutorService f3680e = Executors.newSingleThreadExecutor();

    /* renamed from: f */
    private String f3681f = null;

    /* renamed from: g */
    private boolean f3682g = false;

    /* renamed from: h */
    private int f3683h = 0;

    /* renamed from: i */
    private int f3684i = 0;

    /* renamed from: j */
    private List<HashMap<String, Object>> f3685j = null;

    /* renamed from: k */
    private HashMap<String, Integer> f3686k = null;

    /* renamed from: n */
    private Context f3689n = FlySDK.getContext();

    /* renamed from: cn.fly.mgs.a.c$6, reason: invalid class name */
    public class AnonymousClass6 extends AbstractC3003d<Boolean> {

        /* renamed from: a */
        final /* synthetic */ String f3721a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3003d f3722b;

        /* renamed from: c */
        final /* synthetic */ int f3723c;

        /* renamed from: d */
        final /* synthetic */ String f3724d;

        /* renamed from: e */
        final /* synthetic */ String f3725e;

        public AnonymousClass6(String str, AbstractC3003d abstractC3003d, int i9, String str2, String str3) {
            this.f3721a = str;
            this.f3722b = abstractC3003d;
            this.f3723c = i9;
            this.f3724d = str2;
            this.f3725e = str3;
        }

        @Override // cn.fly.tools.utils.AbstractC3003d
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo3001a(Boolean bool) {
            C2907e.m3950a().m3951a("[GD]target: " + this.f3721a + ", isLv: " + bool);
            if (bool.booleanValue()) {
                AbstractC3003d abstractC3003d = this.f3722b;
                if (abstractC3003d != null) {
                    abstractC3003d.mo3001a(new HashMap());
                    return;
                }
                return;
            }
            if (C2905c.this.f3686k == null) {
                C2905c.this.m3917a(new AbstractC3003d<List<HashMap<String, String>>>() { // from class: cn.fly.mgs.a.c.6.1
                    @Override // cn.fly.tools.utils.AbstractC3003d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo3001a(List<HashMap<String, String>> list) {
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        if (anonymousClass6.f3722b != null) {
                            C2905c.this.m3926b(anonymousClass6.f3723c, anonymousClass6.f3721a, anonymousClass6.f3724d, anonymousClass6.f3725e, new AbstractC3003d<HashMap<String, Object>>() { // from class: cn.fly.mgs.a.c.6.1.1
                                @Override // cn.fly.tools.utils.AbstractC3003d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo3001a(HashMap<String, Object> map) {
                                    AnonymousClass6.this.f3722b.mo3001a(map);
                                }
                            });
                        }
                    }
                });
            } else if (this.f3722b != null) {
                C2905c.this.m3926b(this.f3723c, this.f3721a, this.f3724d, this.f3725e, new AbstractC3003d<HashMap<String, Object>>() { // from class: cn.fly.mgs.a.c.6.2
                    @Override // cn.fly.tools.utils.AbstractC3003d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo3001a(HashMap<String, Object> map) {
                        AnonymousClass6.this.f3722b.mo3001a(map);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m3931c(String str) {
        try {
            String string = Settings.Secure.getString(FlySDK.getContext().getContentResolver(), "app_lock_list");
            if (!TextUtils.isEmpty(string)) {
                for (String str2 : string.split(C6273f.f19308b)) {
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
    private void m3935f() {
        try {
            if (f3679d.compareAndSet(false, true)) {
                FlySDK.init(FlySDK.getContext());
                C2781b.m2908a(FlySDK.getContext());
                String strM3962f = C2908f.m3956a().m3962f();
                C2781b.m2912a(FlyMGS.MGS_TAG, this);
                C2781b.m2910a((C2781b.c) this);
                C2781b.m2909a((C2781b.b) this);
                C2889a.m3750a(FlySDK.getContext(), C2874q.m3613a(), strM3962f);
                FlyMCL.getSuid();
                C2907e.m3950a().m3951a("init guardId:" + FlyMCL.getSuid() + ", time: " + FlyMCL.getCreateSuidTime());
            }
        } catch (Throwable th) {
            C2907e.m3950a().m3955b(th);
        }
    }

    /* renamed from: d */
    public void m3942d() {
        if (this.f3682g) {
            m3936g();
        }
    }

    private C2905c() {
        ActivityTracker.getInstance(FlySDK.getContext()).addTracker(C2886a.m3724a(new C2886a.a() { // from class: cn.fly.mgs.a.c.1
            @Override // cn.fly.mcl.C2886a.a
            /* renamed from: a */
            public void mo3725a() {
                if (C2905c.this.f3687l) {
                    C2905c.this.m3938a((String) null, true);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m3936g() {
        Bundle bundle;
        C2907e.m3950a().m3951a("[SYN] frm: " + this.f3685j);
        List<HashMap<String, Object>> list = this.f3685j;
        if (list != null && list.size() != 0) {
            String suid = FlyMCL.getSuid();
            long createSuidTime = FlyMCL.getCreateSuidTime();
            Iterator<HashMap<String, Object>> it = this.f3685j.iterator();
            String str = suid;
            while (it.hasNext()) {
                C2774a c2774aM2907a = null;
                String str2 = (String) ResHelper.forceCast(it.next().get(C2881x.m3681b("003iKdgdi")), null);
                C2774a c2774a = new C2774a();
                c2774a.f2908a = 1001;
                try {
                    c2774aM2907a = C2781b.m2907a(1, str2, FlyMGS.MGS_TAG, c2774a, 5000L);
                } catch (Throwable th) {
                    C2907e.m3950a().m3955b(th);
                }
                C2907e.m3950a().m3951a("[SYN] clt svr ids: " + str2 + ", response:" + c2774aM2907a);
                if (c2774aM2907a != null && (bundle = c2774aM2907a.f2912e) != null) {
                    String string = bundle.getString("guardId");
                    long j9 = bundle.getLong(C2881x.m3681b("009h6chce[e?eh4hc ce@i"));
                    if (!TextUtils.isEmpty(string) && j9 > 0 && j9 < createSuidTime) {
                        str = string;
                        createSuidTime = j9;
                    }
                }
            }
            C2907e.m3950a().m3951a("[SYN] clt done nid :" + str + ", oid: " + suid);
            if (!str.equals(suid)) {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                C2889a.m3754a(str, createSuidTime, new AbstractC3003d<Boolean>() { // from class: cn.fly.mgs.a.c.16
                    @Override // cn.fly.tools.utils.AbstractC3003d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo3001a(Boolean bool) {
                        linkedBlockingQueue.offer(bool);
                    }
                });
                try {
                    ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).getClass();
                } catch (Throwable th2) {
                    FlyLog.getInstance().m4629d(th2);
                }
            }
            m3918a(str, createSuidTime);
        }
    }

    /* renamed from: b */
    public void m3939b() throws Throwable {
        m3935f();
        if (!FlyMGS.getDS()) {
            C2907e.m3950a().m3951a("DS off");
        } else {
            C2963DH.requester(FlySDK.getContext()).getAInfoForPkg(FlySDK.getContext().getPackageName(), 128).request(new C2963DH.DHResponder() { // from class: cn.fly.mgs.a.c.9
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                public void onResponse(C2963DH.DHResponse dHResponse) {
                    Bundle bundle;
                    ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(new int[0]);
                    String strValueOf = null;
                    if (aInfoForPkg != null && (bundle = aInfoForPkg.metaData) != null && !bundle.isEmpty()) {
                        Object obj = bundle.get("disable_fly_a_guard");
                        if (obj == null) {
                            obj = bundle.get(C2881x.m3681b("019Jcbcheh6c6ee3fe$cgcecjeecg$c9cgdicf*c1cicb"));
                        }
                        if (obj != null) {
                            strValueOf = String.valueOf(obj);
                        }
                    }
                    C2907e.m3950a().m3951a("active disable gd:" + strValueOf);
                    if (C2881x.m3681b("004h[cicfUe").equals(strValueOf)) {
                        return;
                    }
                    C2811c.m3242a(C2881x.m3681b("002bDcb"), C2881x.m3681b("006Jgdgdgegegege"), 0L);
                    boolean zM3585b = C2868k.m3568a().m3585b();
                    C2907e.m3950a().m3951a("[EC] isClear init: " + zM3585b);
                    if (zM3585b) {
                        boolean z9 = ((Integer) C2811c.m3242a(C2881x.m3681b("003cff"), 1, 0L)).intValue() == 1;
                        C2907e.m3950a().m3951a("als on: " + z9);
                        if (z9) {
                            C2905c.this.m3928b(new AbstractC3003d<Boolean>() { // from class: cn.fly.mgs.a.c.9.1
                                @Override // cn.fly.tools.utils.AbstractC3003d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo3001a(Boolean bool) {
                                    try {
                                        C2907e.m3950a().m3951a("[GD] need to gd:" + bool);
                                        if (bool.booleanValue()) {
                                            if (C2905c.this.m3941c()) {
                                                LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                                                C2907e.m3950a().m3951a("[GD] reg main node");
                                                C2903a.m3882a().m3901a(linkedBlockingQueue);
                                                boolean zBooleanValue = ((Boolean) linkedBlockingQueue.take()).booleanValue();
                                                C2907e.m3950a().m3951a("[GD] reg main node suc: " + zBooleanValue);
                                                if (zBooleanValue) {
                                                    C2907e.m3950a().m3951a("=> gd");
                                                    C2905c c2905c = C2905c.this;
                                                    c2905c.m3920a(c2905c.f3682g, (String) null);
                                                    C2907e.m3950a().m3951a("<= gd");
                                                    C2907e.m3950a().m3951a("syn state: " + C2905c.this.f3682g);
                                                    if (C2905c.this.f3682g) {
                                                        Thread.sleep(500L);
                                                        C2907e.m3950a().m3951a("=> syn");
                                                        C2905c.this.m3936g();
                                                        C2907e.m3950a().m3951a("<= syn");
                                                        return;
                                                    }
                                                    return;
                                                }
                                            }
                                            C2907e.m3950a().m3951a("[GD] reg sub node");
                                            C2903a.m3882a().m3902b();
                                        }
                                    } catch (Throwable th) {
                                        FlyLog.getInstance().m4629d(th);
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
    public boolean m3941c() {
        return this.f3684i == 1;
    }

    /* renamed from: a */
    public static C2905c m3909a() {
        return f3678c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* renamed from: a */
    public void m3917a(final AbstractC3003d<List<HashMap<String, String>>> abstractC3003d) {
        AbstractC3003d<List<HashMap<String, String>>> abstractC3003d2;
        final ArrayList arrayList = new ArrayList();
        try {
            final String packageName = FlySDK.getContext().getPackageName();
            final HashSet hashSet = new HashSet();
            final ArrayList arrayList2 = new ArrayList();
            C2963DH.RequestBuilder requestBuilderQueryIntentServices = null;
            int i9 = 0;
            while (true) {
                ?? r62 = f3676a;
                if (i9 < r62.length) {
                    Intent intent = new Intent((String) r62[i9]);
                    if (requestBuilderQueryIntentServices == null) {
                        requestBuilderQueryIntentServices = C2963DH.requester(FlySDK.getContext());
                    }
                    requestBuilderQueryIntentServices = requestBuilderQueryIntentServices.queryIntentServices(intent, 0);
                    i9++;
                } else {
                    try {
                        break;
                    } catch (Throwable th) {
                        th = th;
                        abstractC3003d2 = r62;
                        C2907e.m3950a().m3955b(th);
                        if (abstractC3003d2 != null) {
                            abstractC3003d2.mo3001a(arrayList);
                            return;
                        }
                        return;
                    }
                }
            }
            if (requestBuilderQueryIntentServices != null) {
                requestBuilderQueryIntentServices.request(new C2963DH.DHResponder() { // from class: cn.fly.mgs.a.c.10
                    @Override // cn.fly.tools.utils.C2963DH.DHResponder
                    public void onResponse(C2963DH.DHResponse dHResponse) {
                        for (int i10 = 0; i10 < C2905c.f3676a.length; i10++) {
                            try {
                                List<ResolveInfo> listQueryIntentServices = dHResponse.queryIntentServices(i10);
                                if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                                    for (ResolveInfo resolveInfo : listQueryIntentServices) {
                                        if (!packageName.equals(resolveInfo.serviceInfo.packageName)) {
                                            arrayList2.add(resolveInfo);
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                FlyLog.getInstance().m4629d(th2);
                                AbstractC3003d abstractC3003d3 = abstractC3003d;
                                if (abstractC3003d3 != null) {
                                    abstractC3003d3.mo3001a(arrayList);
                                    return;
                                }
                                return;
                            }
                        }
                        C2905c.this.f3686k = new HashMap();
                        if (arrayList2 == null || C2905c.this.f3686k == null) {
                            AbstractC3003d abstractC3003d4 = abstractC3003d;
                            if (abstractC3003d4 != null) {
                                abstractC3003d4.mo3001a(arrayList);
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList3 = new ArrayList();
                        C2963DH.RequestBuilder mpfof = null;
                        for (ResolveInfo resolveInfo2 : arrayList2) {
                            ServiceInfo serviceInfo = resolveInfo2.serviceInfo;
                            if (serviceInfo.exported && !packageName.equals(serviceInfo.packageName)) {
                                if (mpfof == null) {
                                    mpfof = C2963DH.requester(FlySDK.getContext());
                                }
                                mpfof = mpfof.getMpfof(true, resolveInfo2.serviceInfo.packageName, 128);
                                arrayList3.add(resolveInfo2.serviceInfo.packageName);
                            }
                        }
                        if (mpfof != null) {
                            mpfof.request(new C2963DH.DHResponder() { // from class: cn.fly.mgs.a.c.10.1
                                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                                public void onResponse(C2963DH.DHResponse dHResponse2) {
                                    int i11;
                                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                        try {
                                            ApplicationInfo applicationInfoM4605a = C2947c.m4605a(dHResponse2.getMpfof(i12), (String) arrayList3.get(i12));
                                            Bundle bundle = applicationInfoM4605a != null ? applicationInfoM4605a.metaData : null;
                                            if (bundle != null && !bundle.isEmpty()) {
                                                Object obj = bundle.get("fly_id_ver");
                                                if (obj == null) {
                                                    obj = bundle.get(C2881x.m3681b("010Ycecjeecgchcbcgcc4eZci"));
                                                    i11 = 1;
                                                } else {
                                                    i11 = 0;
                                                }
                                                if (obj != null) {
                                                    AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                                    if (!hashSet.contains(((ResolveInfo) arrayList2.get(i12)).serviceInfo.packageName)) {
                                                        AnonymousClass10 anonymousClass102 = AnonymousClass10.this;
                                                        if (!C2905c.this.m3931c(((ResolveInfo) arrayList2.get(i12)).serviceInfo.packageName)) {
                                                            AnonymousClass10 anonymousClass103 = AnonymousClass10.this;
                                                            hashSet.add(((ResolveInfo) arrayList2.get(i12)).serviceInfo.packageName);
                                                            String strValueOf = String.valueOf(obj);
                                                            HashMap map = new HashMap();
                                                            map.put("appPackage", ((ResolveInfo) arrayList2.get(i12)).serviceInfo.packageName);
                                                            map.put("targetVer", strValueOf);
                                                            arrayList.add(map);
                                                            C2905c.this.f3686k.put(((ResolveInfo) arrayList2.get(i12)).serviceInfo.packageName, Integer.valueOf(i11));
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            FlyLog.getInstance().m4629d(th3);
                                            AnonymousClass10 anonymousClass104 = AnonymousClass10.this;
                                            AbstractC3003d abstractC3003d5 = abstractC3003d;
                                            if (abstractC3003d5 != null) {
                                                abstractC3003d5.mo3001a(arrayList);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                    AbstractC3003d abstractC3003d6 = abstractC3003d;
                                    if (abstractC3003d6 != null) {
                                        abstractC3003d6.mo3001a(arrayList);
                                    }
                                }
                            });
                        }
                    }
                });
            } else if (abstractC3003d != null) {
                abstractC3003d.mo3001a(arrayList);
            }
        } catch (Throwable th2) {
            th = th2;
            abstractC3003d2 = abstractC3003d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3928b(final AbstractC3003d<Boolean> abstractC3003d) {
        m3917a(new AbstractC3003d<List<HashMap<String, String>>>() { // from class: cn.fly.mgs.a.c.11
            @Override // cn.fly.tools.utils.AbstractC3003d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo3001a(List<HashMap<String, String>> list) {
                boolean z9 = false;
                try {
                    C2907e.m3950a().m3951a("[GD] avlb uplv tg: " + list);
                    HashMap map = (HashMap) C2906d.m3946a(list, FlyMCL.getSuid(), FlyMGS.getDS());
                    C2907e.m3950a().m3951a("[GD] gd resp:" + map);
                    if (map != null && !map.isEmpty()) {
                        C2905c.this.f3681f = (String) ResHelper.forceCast(map.get("workId"), null);
                        C2905c.this.f3682g = ((Boolean) ResHelper.forceCast(map.get("syncIdState"), Boolean.FALSE)).booleanValue();
                        C2905c.this.f3684i = ((Integer) ResHelper.forceCast(map.get("asMaster"), 0)).intValue();
                        C2905c.this.f3683h = ((Integer) ResHelper.forceCast(map.get("pollTotal"), 0)).intValue();
                        C2905c.this.f3685j = (List) map.get("pkgList");
                        z9 = true;
                    }
                    AbstractC3003d abstractC3003d2 = abstractC3003d;
                    if (abstractC3003d2 != null) {
                        abstractC3003d2.mo3001a(Boolean.valueOf(z9));
                    }
                } catch (Throwable th) {
                    try {
                        C2907e.m3950a().m3955b(th);
                    } finally {
                        AbstractC3003d abstractC3003d3 = abstractC3003d;
                        if (abstractC3003d3 != null) {
                            abstractC3003d3.mo3001a(Boolean.FALSE);
                        }
                    }
                }
            }
        });
    }

    /* renamed from: b */
    public void m3940b(String str) {
        C2907e.m3950a().m3951a("[GD] syn newC : " + str + " synFld : " + this.f3688m);
        if (this.f3688m) {
            this.f3680e.execute(new Runnable() { // from class: cn.fly.mgs.a.c.15
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C2905c.this.f3688m) {
                        C2905c.this.m3942d();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3926b(int i9, final String str, String str2, String str3, final AbstractC3003d<HashMap<String, Object>> abstractC3003d) {
        final HashMap<String, Object> map = new HashMap<>();
        try {
            ComponentName componentName = new ComponentName(str, f3677b[((Integer) ResHelper.forceCast(this.f3686k.get(str), 0)).intValue()]);
            Intent intent = new Intent();
            intent.addFlags(411041792);
            intent.setComponent(componentName);
            intent.putExtra("workId", str2);
            intent.putExtra(C2881x.m3681b("004=cbcfchcb"), str3);
            intent.putExtra(C2881x.m3681b("006cii>dgZe;db"), C2874q.m3613a());
            intent.putExtra(C2881x.m3681b("003i,dgdi"), FlySDK.getContext().getPackageName());
            intent.putExtra("guardId", FlyMCL.getSuid());
            intent.putExtra("busType", i9);
            long jCurrentTimeMillis = System.currentTimeMillis();
            map.put("startActivityTime", Long.valueOf(jCurrentTimeMillis));
            FlySDK.getContext().startActivity(intent);
            map.put("startActivityDuration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            Thread.sleep(320L);
            m3913a(FlySDK.getContext(), str, new AbstractC3003d<Boolean>() { // from class: cn.fly.mgs.a.c.7
                @Override // cn.fly.tools.utils.AbstractC3003d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo3001a(Boolean bool) {
                    C2907e.m3950a().m3951a("[GD] stAct rst. pkg: " + str + ", lv: " + bool);
                    if (bool.booleanValue()) {
                        map.put("executeResult", "success");
                    } else {
                        map.put("executeResult", "uncertain");
                    }
                    AbstractC3003d abstractC3003d2 = abstractC3003d;
                    if (abstractC3003d2 != null) {
                        abstractC3003d2.mo3001a(map);
                    }
                }
            });
        } catch (Throwable th) {
            C2907e.m3950a().m3953a(th);
            C2907e.m3950a().m3951a("[GD] stAct rst.  pkg: " + str + ", exception: " + th.getMessage());
            map.put("executeResult", "fail");
            if (abstractC3003d != null) {
                abstractC3003d.mo3001a(map);
            }
        }
    }

    /* renamed from: a */
    public void m3938a(final String str, final boolean z9) {
        this.f3680e.execute(new Runnable() { // from class: cn.fly.mgs.a.c.12
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    Thread.sleep(200L);
                    C2905c.this.m3920a(false, str);
                    if (z9) {
                        Thread.sleep(500L);
                        C2905c.this.m3942d();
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
    public void m3920a(boolean z9, String str) {
        ArrayList arrayList;
        boolean zBooleanValue;
        int i9;
        try {
            boolean zM3585b = C2868k.m3568a().m3585b();
            C2907e.m3950a().m3951a("[EC] isClear upl: " + zM3585b);
            if (zM3585b) {
                int i10 = 0;
                this.f3687l = false;
                int size = this.f3683h;
                if (z9) {
                    size = this.f3685j.size();
                }
                C2907e.m3950a().m3951a("[GD] pu whole: " + z9 + ", pucnt: " + size + ", frm: " + this.f3685j);
                if (size == 0) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (HashMap<String, Object> map : this.f3685j) {
                    String str2 = (String) ResHelper.forceCast(map.get(C2881x.m3681b("003i7dgdi")), null);
                    int iIntValue = ((Integer) ResHelper.forceCast(map.get(C2881x.m3681b("005hHchceIeWeh")), Integer.valueOf(i10))).intValue();
                    if (str2 != null) {
                        HashMap map2 = new HashMap();
                        map2.put(C2881x.m3681b("003iZdgdi"), str2);
                        if (iIntValue <= 0) {
                            map2.put("executeResult", "ooo");
                            arrayList2.add(map2);
                        } else {
                            if (size <= 0) {
                                break;
                            }
                            int i11 = size - 1;
                            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                            int iM3900a = C2903a.m3882a().m3900a(str2, linkedBlockingQueue);
                            C2907e.m3950a().m3951a("[GD] chkAlv_SndTp : " + str2 + ", status: " + iM3900a + ", whole: " + z9);
                            if (iM3900a == 0 && !z9) {
                                if (!str2.equals(str)) {
                                    final LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
                                    m3913a(FlySDK.getContext(), str2, new AbstractC3003d<Boolean>() { // from class: cn.fly.mgs.a.c.13
                                        @Override // cn.fly.tools.utils.AbstractC3003d
                                        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                        public void mo3001a(Boolean bool) {
                                            linkedBlockingQueue2.offer(bool);
                                        }
                                    });
                                    arrayList = arrayList2;
                                    zBooleanValue = ((Boolean) linkedBlockingQueue2.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
                                    C2907e.m3950a().m3951a("[GD] chkAlv_Ap : " + str2 + ", alv: " + zBooleanValue);
                                }
                                C2907e.m3950a().m3951a("[GD] Proc gd: " + str2 + ", alv: " + zBooleanValue + ", times: " + iIntValue + ", pucnt: " + i11);
                                if (!zBooleanValue) {
                                    i9 = i11;
                                    map2.put("executeResult", "alive");
                                } else {
                                    final LinkedBlockingQueue linkedBlockingQueue3 = new LinkedBlockingQueue();
                                    i9 = i11;
                                    m3912a(2000, str2, this.f3681f, C2908f.m3956a().m3962f(), new AbstractC3003d<HashMap<String, Object>>() { // from class: cn.fly.mgs.a.c.14
                                        @Override // cn.fly.tools.utils.AbstractC3003d
                                        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                        public void mo3001a(HashMap<String, Object> map3) {
                                            linkedBlockingQueue3.offer(map3);
                                        }
                                    });
                                    HashMap map3 = (HashMap) linkedBlockingQueue3.poll(PayTask.f7964j, TimeUnit.MILLISECONDS);
                                    if ("uncertain".equals(map3.get("executeResult") != null ? (String) map3.get("executeResult") : null)) {
                                        this.f3687l = true;
                                    }
                                    map2.putAll(map3);
                                    iIntValue--;
                                    map.put(C2881x.m3681b("005h4chce<eGeh"), Integer.valueOf(iIntValue));
                                }
                                map2.put("remainCount", Integer.valueOf(iIntValue));
                                ArrayList arrayList3 = arrayList;
                                arrayList3.add(map2);
                                int i12 = i9;
                                arrayList2 = arrayList3;
                                size = i12;
                                i10 = 0;
                            }
                            arrayList = arrayList2;
                            if (iM3900a == 1) {
                                Boolean bool = (Boolean) linkedBlockingQueue.poll(2000L, TimeUnit.MILLISECONDS);
                                zBooleanValue = bool != null ? bool.booleanValue() : false;
                                C2907e.m3950a().m3951a("[GD] chkAlv_Tp : " + str2 + ", alv: " + zBooleanValue);
                            } else {
                                zBooleanValue = false;
                            }
                            C2907e.m3950a().m3951a("[GD] Proc gd: " + str2 + ", alv: " + zBooleanValue + ", times: " + iIntValue + ", pucnt: " + i11);
                            if (!zBooleanValue) {
                            }
                            map2.put("remainCount", Integer.valueOf(iIntValue));
                            ArrayList arrayList32 = arrayList;
                            arrayList32.add(map2);
                            int i122 = i9;
                            arrayList2 = arrayList32;
                            size = i122;
                            i10 = 0;
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                C2907e.m3950a().m3951a("[GD] pu rst: " + arrayList4);
                if (arrayList4.size() > 0) {
                    C2906d.m3945a(arrayList4, FlyMCL.getSuid(), this.f3681f);
                }
            }
        } catch (Throwable th) {
            C2907e.m3950a().m3951a("[GD] pu excp: " + th.getMessage());
            C2907e.m3950a().m3953a(th);
        }
    }

    /* renamed from: a */
    private void m3918a(String str, long j9) {
        this.f3688m = false;
        Iterator<HashMap<String, Object>> it = this.f3685j.iterator();
        while (it.hasNext()) {
            String str2 = (String) ResHelper.forceCast(it.next().get(C2881x.m3681b("003i!dgdi")), null);
            try {
                C2774a c2774a = new C2774a();
                c2774a.f2908a = 1003;
                Bundle bundle = new Bundle();
                bundle.putString("guardId", str);
                bundle.putLong(C2881x.m3681b("009hEchce(e6ehWhcPceIi"), j9);
                bundle.putString("workId", this.f3681f);
                c2774a.f2912e = bundle;
                C2774a c2774aM2907a = C2781b.m2907a(1, str2, FlyMGS.MGS_TAG, c2774a, 5000L);
                C2907e.m3950a().m3951a("[SYN] snd nid to svr :" + str2 + ", response: " + c2774aM2907a);
            } catch (Throwable th) {
                C2907e.m3950a().m3953a(th);
                this.f3688m = true;
            }
        }
    }

    @Override // cn.fly.apc.C2781b.a
    /* renamed from: a */
    public C2774a mo2913a(String str, C2774a c2774a, long j9) {
        Bundle bundle;
        C2907e.m3950a().m3951a("[SYN] onAPCMessageReceive APCMessage:" + c2774a + ", pkg:" + str);
        C2774a c2774a2 = new C2774a();
        String suid = FlyMCL.getSuid();
        long createSuidTime = FlyMCL.getCreateSuidTime();
        int i9 = c2774a.f2908a;
        if (i9 == 1001) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("guardId", suid);
            bundle2.putLong(C2881x.m3681b("009hMchce]e+eh@hc6ceVi"), createSuidTime);
            bundle2.putString(C2881x.m3681b("003i*dgdi"), FlySDK.getContext().getPackageName());
            c2774a2.f2912e = bundle2;
            return c2774a2;
        }
        if (i9 == 1003 && (bundle = c2774a.f2912e) != null) {
            final String string = bundle.getString("guardId");
            final long j10 = bundle.getLong(C2881x.m3681b("009hMchce$e4eh,hc;ce7i"));
            bundle.getString("workId");
            if (string != null && j10 > 0 && !suid.equals(string) && j10 < createSuidTime) {
                new AbstractC2910h() { // from class: cn.fly.mgs.a.c.2
                    @Override // cn.fly.tools.utils.AbstractC3009j
                    /* renamed from: a */
                    public void mo3099a() throws Throwable {
                        C2889a.m3754a(string, j10, new AbstractC3003d<Boolean>() { // from class: cn.fly.mgs.a.c.2.1
                            @Override // cn.fly.tools.utils.AbstractC3003d
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo3001a(Boolean bool) {
                            }
                        });
                    }
                }.start();
            }
        }
        return c2774a2;
    }

    @Override // cn.fly.apc.C2781b.c
    /* renamed from: a */
    public void mo2916a(Bundle bundle) {
        if (bundle != null) {
            Intent intent = new Intent();
            intent.putExtra("workId", bundle.getString("workId"));
            intent.putExtra(C2881x.m3681b("006cii0dg8eVdb"), bundle.getString(C2881x.m3681b("006cii0dg8eVdb")));
            intent.putExtra(C2881x.m3681b("004[cbcfchcb"), bundle.getString(C2881x.m3681b("004[cbcfchcb")));
            intent.putExtra("guardId", bundle.getString("guardId"));
            intent.putExtra(C2881x.m3681b("003iZdgdi"), bundle.getString(C2881x.m3681b("003iZdgdi")));
            intent.putExtra("acServiceType", bundle.getInt("acsActType"));
        }
    }

    @Override // cn.fly.apc.C2781b.b
    /* renamed from: a */
    public HashMap<String, Object> mo2914a(int i9, String str) {
        int i10 = i9 == 1 ? 2001 : i9 == 2 ? 2002 : -1;
        C2907e.m3950a().m3951a("[requestInvokeGd]finalBusType: " + i10);
        if (i10 != -1) {
            HashMap<String, Object> map = new HashMap<>();
            try {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                m3937a(i10, str, new AbstractC3003d<HashMap<String, Object>>() { // from class: cn.fly.mgs.a.c.3
                    @Override // cn.fly.tools.utils.AbstractC3003d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo3001a(HashMap<String, Object> map2) {
                        linkedBlockingQueue.offer(map2);
                    }
                });
                return (HashMap) linkedBlockingQueue.poll(2000L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
                return map;
            }
        }
        return new HashMap<>();
    }

    @Override // cn.fly.apc.C2781b.b
    /* renamed from: a */
    public boolean mo2915a(String str) {
        try {
            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            m3919a(str, new AbstractC3003d<Boolean>() { // from class: cn.fly.mgs.a.c.4
                @Override // cn.fly.tools.utils.AbstractC3003d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo3001a(Boolean bool) {
                    linkedBlockingQueue.offer(bool);
                }
            });
            return ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static void m3913a(Context context, final String str, final AbstractC3003d<Boolean> abstractC3003d) {
        C2963DH.requester(context).getMpfof(true, str, 0).request(new C2963DH.DHResponder() { // from class: cn.fly.mgs.a.c.5
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                try {
                    Object mpfof = dHResponse.getMpfof(new int[0]);
                    if (mpfof == null) {
                        AbstractC3003d abstractC3003d2 = abstractC3003d;
                        if (abstractC3003d2 != null) {
                            abstractC3003d2.mo3001a(Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                    int i9 = C2947c.m4605a(mpfof, str).flags;
                    boolean z9 = (i9 & 1) == 0 && (i9 & 128) == 0;
                    boolean z10 = (i9 & 2097152) == 0;
                    if (z9 && z10) {
                        AbstractC3003d abstractC3003d3 = abstractC3003d;
                        if (abstractC3003d3 != null) {
                            abstractC3003d3.mo3001a(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    AbstractC3003d abstractC3003d4 = abstractC3003d;
                    if (abstractC3003d4 != null) {
                        abstractC3003d4.mo3001a(Boolean.FALSE);
                    }
                } catch (Throwable th) {
                    C2907e.m3950a().m3955b(th);
                    AbstractC3003d abstractC3003d5 = abstractC3003d;
                    if (abstractC3003d5 != null) {
                        abstractC3003d5.mo3001a(Boolean.FALSE);
                    }
                }
            }
        });
    }

    /* renamed from: a */
    private void m3912a(int i9, String str, String str2, String str3, AbstractC3003d<HashMap<String, Object>> abstractC3003d) {
        C2907e.m3950a().m3951a("[GD]busType: " + i9 + ", target: " + str + ", workId: " + str2 + ", duid: " + str3);
        m3913a(FlySDK.getContext(), str, new AnonymousClass6(str, abstractC3003d, i9, str2, str3));
    }

    /* renamed from: a */
    public void m3937a(int i9, String str, AbstractC3003d<HashMap<String, Object>> abstractC3003d) {
        m3912a(i9, str, this.f3681f, C2908f.m3956a().m3962f(), abstractC3003d);
    }

    /* renamed from: a */
    private void m3919a(String str, final AbstractC3003d<Boolean> abstractC3003d) {
        C2907e c2907eM3950a;
        StringBuilder sb;
        boolean z9;
        final boolean[] zArr = {false};
        try {
            if (this.f3689n.equals(str) && abstractC3003d != null) {
                zArr[0] = true;
                abstractC3003d.mo3001a(true);
            }
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            int iM3900a = C2903a.m3882a().m3900a(str, linkedBlockingQueue);
            if (iM3900a == 0) {
                m3913a(this.f3689n, str, new AbstractC3003d<Boolean>() { // from class: cn.fly.mgs.a.c.8
                    @Override // cn.fly.tools.utils.AbstractC3003d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo3001a(Boolean bool) {
                        if (abstractC3003d != null) {
                            zArr[0] = bool.booleanValue();
                            abstractC3003d.mo3001a(Boolean.valueOf(zArr[0]));
                        }
                    }
                });
            } else if (iM3900a == 1) {
                Boolean bool = (Boolean) linkedBlockingQueue.poll(2000L, TimeUnit.MILLISECONDS);
                if (bool != null) {
                    zArr[0] = bool.booleanValue();
                }
                if (abstractC3003d != null) {
                    abstractC3003d.mo3001a(Boolean.valueOf(zArr[0]));
                }
            }
            c2907eM3950a = C2907e.m3950a();
            sb = new StringBuilder();
            sb.append("checkAppLive appStatus: ");
            sb.append(iM3900a);
            sb.append(", isLive: ");
            z9 = zArr[0];
        } catch (Throwable th) {
            try {
                C2907e.m3950a().m3953a(th);
                if (abstractC3003d != null) {
                    abstractC3003d.mo3001a(Boolean.valueOf(zArr[0]));
                }
                c2907eM3950a = C2907e.m3950a();
                sb = new StringBuilder();
                sb.append("checkAppLive appStatus: ");
                sb.append(-1);
                sb.append(", isLive: ");
                z9 = zArr[0];
            } catch (Throwable th2) {
                C2907e.m3950a().m3951a("checkAppLive appStatus: -1, isLive: " + zArr[0]);
                throw th2;
            }
        }
        sb.append(z9);
        c2907eM3950a.m3951a(sb.toString());
    }
}
