package com.efs.sdk.memleaksdk.monitor;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Pair;
import com.alibaba.android.arouter.utils.C3734b;
import com.efs.sdk.memleaksdk.monitor.UMonitorHeapResult;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av;
import com.efs.sdk.memleaksdk.monitor.internal.C25572aa;
import com.efs.sdk.memleaksdk.monitor.internal.C25579ah;
import com.efs.sdk.memleaksdk.monitor.internal.C25583al;
import com.efs.sdk.memleaksdk.monitor.internal.C25589ar;
import com.efs.sdk.memleaksdk.monitor.internal.C25591at;
import com.efs.sdk.memleaksdk.monitor.internal.C25596ay;
import com.efs.sdk.memleaksdk.monitor.internal.C25605bg;
import com.efs.sdk.memleaksdk.monitor.internal.C25607bi;
import com.efs.sdk.memleaksdk.monitor.internal.C25609bk;
import com.efs.sdk.memleaksdk.monitor.internal.C25617bs;
import com.efs.sdk.memleaksdk.monitor.internal.C25659e;
import com.efs.sdk.memleaksdk.monitor.internal.C25661g;
import com.efs.sdk.memleaksdk.monitor.internal.C25680z;
import com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak;
import com.efs.sdk.memleaksdk.monitor.internal.EnumC25601bc;
import com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25592au;
import com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25614bp;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UMonitorService extends IntentService {
    private static final String ACTIVITY_CLASS_NAME = "android.app.Activity";
    private static final String ANDROIDX_FRAGMENT_CLASS_NAME = "androidx.fragment.app.Fragment";
    private static final String CURRENT_PAGE = "CURRENT_PAGE";
    private static final String DESTROYED_FIELD_NAME = "mDestroyed";

    /* renamed from: FD */
    private static final String f97349FD = "FD";
    private static final String FINISHED_FIELD_NAME = "mFinished";
    private static final String FRAGMENT_MANAGER_FIELD_NAME = "mFragmentManager";
    private static final String FRAGMENT_MCALLED_FIELD_NAME = "mCalled";
    public static final String HPROF_FILE = "HPROF_FILE";
    public static final String JSON_FILE = "JSON_FILE";
    private static final String MANUFACTURE = "MANUFACTURE";
    private static final String MODEL = "MODEL";
    private static final String NATIVE_FRAGMENT_CLASS_NAME = "android.app.Fragment";
    private static final String REASON = "REASON";
    public static final String RESULT_RECEIVER = "RESULT_RECEIVER";
    public static final String ROOT_PATH = "ROOT_PATH";
    private static final String SDK = "SDK";
    private static final String SUPPORT_FRAGMENT_CLASS_NAME = "androidx.fragment.app.Fragment";
    private static final String TAG = "UMonitor.Service";
    private static final String THREAD = "THREAD";
    private static final String TIME = "TIME";
    private static final String USAGE_TIME = "USAGE_TIME";
    private InterfaceC25592au mHeapGraph;
    private final C25572aa mLeakModel;
    private final Map<Long, String> mLeakReasonTable;
    private final Set<Long> mLeakingObjectIds;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.UMonitorService$a */
    public static final class C25569a {

        /* renamed from: a */
        int f97355a;

        /* renamed from: b */
        int f97356b;

        private C25569a() {
        }

        public /* synthetic */ C25569a(byte b11) {
            this();
        }
    }

    public UMonitorService() {
        super("UMonitorService");
        this.mLeakModel = new C25572aa();
        this.mLeakingObjectIds = new HashSet();
        this.mLeakReasonTable = new HashMap();
    }

    private void buildJson(Intent intent) throws Throwable {
        if (intent == null) {
            return;
        }
        final C25572aa.c cVar = new C25572aa.c();
        this.mLeakModel.f97359a = cVar;
        cVar.f97373a = intent.getStringExtra("THREAD");
        cVar.f97374b = intent.getStringExtra("FD");
        cVar.f97377e = intent.getStringExtra("SDK");
        cVar.f97378f = intent.getStringExtra("MANUFACTURE");
        cVar.f97379g = intent.getStringExtra("MODEL");
        cVar.f97382j = intent.getStringExtra("USAGE_TIME");
        cVar.f97381i = intent.getStringExtra("CURRENT_PAGE");
        cVar.f97383k = intent.getStringExtra("TIME");
        cVar.f97384l = intent.getStringExtra("REASON");
        File fileM104953a = C25659e.m104953a(C25659e.m104965e());
        C25659e.m104956a(fileM104953a, new C25659e.a() { // from class: com.efs.sdk.memleaksdk.monitor.UMonitorService.1
            @Override // com.efs.sdk.memleaksdk.monitor.internal.C25659e.a
            /* renamed from: a */
            public boolean mo104442a(String str) {
                cVar.f97376d.add(str);
                return true;
            }
        });
        fileM104953a.delete();
        File fileM104953a2 = C25659e.m104953a(C25659e.m104964d());
        C25659e.m104956a(fileM104953a2, new C25659e.a() { // from class: com.efs.sdk.memleaksdk.monitor.UMonitorService.2
            @Override // com.efs.sdk.memleaksdk.monitor.internal.C25659e.a
            /* renamed from: a */
            public boolean mo104442a(String str) {
                cVar.f97375c.add(str);
                return true;
            }
        });
        fileM104953a2.delete();
    }

    private void fillJsonFile(String str) throws Throwable {
        try {
            C25659e.m104957a(new File(str), this.mLeakModel.m104447b().toString());
        } catch (Exception e11) {
            C25661g.m104974b(TAG, "json write failed", e11);
        }
    }

    private void filterLeakingObjects() {
        long j11;
        C25591at c25591atM104612b;
        C25591at c25591atM104612b2;
        Boolean boolM104631a;
        C25591at c25591atM104612b3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C25661g.m104973b(TAG, "filterLeakingObjects " + Thread.currentThread());
        InterfaceC25592au interfaceC25592au = this.mHeapGraph;
        if (interfaceC25592au == null) {
            return;
        }
        AbstractC25593av.b bVarMo104577a = interfaceC25592au.mo104577a(ACTIVITY_CLASS_NAME);
        AbstractC25593av.b bVarMo104577a2 = this.mHeapGraph.mo104577a("androidx.fragment.app.Fragment");
        if (bVarMo104577a2 == null && (bVarMo104577a2 = this.mHeapGraph.mo104577a(NATIVE_FRAGMENT_CLASS_NAME)) == null) {
            bVarMo104577a2 = this.mHeapGraph.mo104577a("androidx.fragment.app.Fragment");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (AbstractC25593av.c cVar : this.mHeapGraph.mo104584e()) {
            if (!cVar.m104614f()) {
                long j12 = cVar.f97635c.f98014a;
                Pair pairCreate = (Pair) linkedHashMap.get(Long.valueOf(j12));
                if (pairCreate == null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<AbstractC25593av.b> it = cVar.m104617i().m104599k().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                    }
                    j11 = jCurrentTimeMillis;
                    pairCreate = Pair.create(Long.valueOf(arrayList.size() >= 2 ? ((AbstractC25593av.b) arrayList.get(arrayList.size() - 2)).mo104585a() : 0L), Long.valueOf(arrayList.size() >= 5 ? ((AbstractC25593av.b) arrayList.get(arrayList.size() - 5)).mo104585a() : 0L));
                    linkedHashMap.put(Long.valueOf(j12), pairCreate);
                } else {
                    j11 = jCurrentTimeMillis;
                }
                if (bVarMo104577a != null && bVarMo104577a.mo104585a() == ((Long) pairCreate.second).longValue()) {
                    C25591at c25591atM104612b4 = cVar.m104612b(ACTIVITY_CLASS_NAME, DESTROYED_FIELD_NAME);
                    if (c25591atM104612b4 != null && (c25591atM104612b3 = cVar.m104612b(ACTIVITY_CLASS_NAME, FINISHED_FIELD_NAME)) != null) {
                        Boolean boolM104631a2 = c25591atM104612b4.f97623c.m104631a();
                        Boolean boolM104631a3 = c25591atM104612b3.f97623c.m104631a();
                        Boolean bool = Boolean.TRUE;
                        if (boolM104631a2 == bool || boolM104631a3 == bool) {
                            updateClassObjectCounterMap(linkedHashMap2, j12, true);
                            C25661g.m104973b(TAG, "activity name : " + cVar.m104616h() + " mDestroyed:" + boolM104631a2 + " mFinished:" + boolM104631a3 + " objectId:" + (cVar.mo104585a() & 4294967295L));
                            this.mLeakingObjectIds.add(Long.valueOf(cVar.mo104585a()));
                            this.mLeakReasonTable.put(Long.valueOf(cVar.mo104585a()), "Activity Leak");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(cVar.m104616h());
                            sb2.append(" objectId:");
                            sb2.append(cVar.mo104585a());
                            C25661g.m104973b(TAG, sb2.toString());
                        }
                    }
                } else if (bVarMo104577a2 != null && bVarMo104577a2.mo104585a() == ((Long) pairCreate.first).longValue() && (c25591atM104612b = cVar.m104612b(bVarMo104577a2.m104594f(), FRAGMENT_MANAGER_FIELD_NAME)) != null && c25591atM104612b.f97623c.m104636f() != null && (c25591atM104612b2 = cVar.m104612b(bVarMo104577a2.m104594f(), FRAGMENT_MCALLED_FIELD_NAME)) != null && (boolM104631a = c25591atM104612b2.f97623c.m104631a()) != null) {
                    updateClassObjectCounterMap(linkedHashMap2, j12, boolM104631a.booleanValue());
                    C25661g.m104973b(TAG, "fragment name:" + cVar.m104616h() + " isLeak:" + boolM104631a);
                    if (boolM104631a.booleanValue()) {
                        this.mLeakingObjectIds.add(Long.valueOf(cVar.mo104585a()));
                        this.mLeakReasonTable.put(Long.valueOf(cVar.mo104585a()), "Fragment Leak");
                        C25661g.m104973b(TAG, cVar.m104616h() + " objectId:" + cVar.mo104585a());
                    }
                }
                jCurrentTimeMillis = j11;
            }
        }
        long j13 = jCurrentTimeMillis;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            C25572aa.a aVar = new C25572aa.a();
            AbstractC25593av.b bVarM104588d = this.mHeapGraph.mo104578a(((Long) entry.getKey()).longValue()).m104588d();
            if (bVarM104588d != null) {
                aVar.f97362a = bVarM104588d.m104594f();
            }
            aVar.f97363b = ((C25569a) entry.getValue()).f97355a + "";
            this.mLeakModel.f97361c.add(aVar);
            C25661g.m104973b(TAG, String.format(Locale.US, "class: %s, leak count:%s", aVar.f97362a, aVar.f97363b));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C25572aa.c cVar2 = this.mLeakModel.f97359a;
        if (cVar2 != null) {
            cVar2.f97387o = ((jCurrentTimeMillis2 - j13) / 1000.0f) + "";
        }
        C25661g.m104973b(TAG, "filter leaking objects cost: " + ((jCurrentTimeMillis2 - j13) / 1000.0f) + "s");
    }

    public static void startAnalysisService(Context context, String str, String str2, C25680z c25680z, UMonitorHeapResult.InterfaceC25565a interfaceC25565a) {
        try {
            C25661g.m104973b(TAG, "startService");
            UMonitorHeapResult uMonitorHeapResult = new UMonitorHeapResult();
            uMonitorHeapResult.m104439a(interfaceC25565a);
            Intent intent = new Intent(context, (Class<?>) UMonitorService.class);
            intent.putExtra("HPROF_FILE", str);
            intent.putExtra("JSON_FILE", str2);
            intent.putExtra("ROOT_PATH", C25659e.m104952a().getPath());
            intent.putExtra("RESULT_RECEIVER", uMonitorHeapResult);
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles();
            intent.putExtra("FD", String.valueOf(fileArrListFiles != null ? fileArrListFiles.length : 0));
            intent.putExtra("THREAD", String.valueOf(C25579ah.f97400e.f97415a));
            intent.putExtra("MANUFACTURE", Build.MANUFACTURER);
            intent.putExtra("SDK", String.valueOf(Build.VERSION.SDK_INT));
            intent.putExtra("MODEL", Build.MODEL);
            intent.putExtra("TIME", new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(new Date()));
            String str3 = c25680z.f98210a;
            if (str3 != null) {
                intent.putExtra("REASON", str3);
            }
            String str4 = c25680z.f98212c;
            if (str4 != null) {
                intent.putExtra("CURRENT_PAGE", str4);
            }
            String str5 = c25680z.f98211b;
            if (str5 != null) {
                intent.putExtra("USAGE_TIME", str5);
            }
            context.startService(intent);
        } catch (Throwable th2) {
            C25661g.m104974b(TAG, "startAnalysisService", th2);
        }
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        ResultReceiver resultReceiver = (ResultReceiver) intent.getParcelableExtra("RESULT_RECEIVER");
        try {
            String stringExtra = intent.getStringExtra("HPROF_FILE");
            String stringExtra2 = intent.getStringExtra("JSON_FILE");
            C25659e.m104955a(getApplicationContext(), intent.getStringExtra("ROOT_PATH"));
            buildIndex(stringExtra);
            buildJson(intent);
            filterLeakingObjects();
            findPathsToGcRoot();
            if (this.mLeakModel.m104446a()) {
                fillJsonFile(stringExtra2);
                if (resultReceiver != null) {
                    resultReceiver.send(1001, null);
                }
            } else {
                C25661g.m104973b(TAG, "not found leak");
                if (resultReceiver != null) {
                    resultReceiver.send(1003, null);
                }
            }
        } catch (Throwable th2) {
            C25661g.m104974b(TAG, "onHandleIntent", th2);
            if (resultReceiver != null) {
                try {
                    resultReceiver.send(1002, null);
                } catch (Throwable th3) {
                    C25661g.m104974b(TAG, "send result failed", th3);
                }
            }
        }
        System.exit(0);
    }

    private void buildIndex(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C25661g.m104973b(TAG, "start analyze");
        HashSet hashSet = new HashSet();
        hashSet.add(EnumC25601bc.ROOT_JNI_GLOBAL);
        hashSet.add(EnumC25601bc.ROOT_JNI_LOCAL);
        hashSet.add(EnumC25601bc.ROOT_NATIVE_STACK);
        hashSet.add(EnumC25601bc.ROOT_STICKY_CLASS);
        hashSet.add(EnumC25601bc.ROOT_THREAD_BLOCK);
        hashSet.add(EnumC25601bc.ROOT_THREAD_OBJECT);
        this.mHeapGraph = C25596ay.f97661a.m104657a(new File(str), (C25617bs) null, hashSet);
    }

    private void findPathsToGcRoot() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C25589ar.c cVarM104569a = new C25589ar(new InterfaceC25614bp() { // from class: com.efs.sdk.memleaksdk.monitor.UMonitorService.3
            @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25614bp
            /* renamed from: a */
            public void mo104443a(InterfaceC25614bp.b bVar) {
                C25661g.m104973b(UMonitorService.TAG, "heap analysis start: " + bVar.name());
            }
        }).m104569a(new C25589ar.a(this.mHeapGraph, EnumC25582ak.m104468b(), true, new ArrayList()), this.mLeakingObjectIds);
        C25661g.m104973b(TAG, "size: " + cVarM104569a.f97602a.size());
        for (C25583al c25583al : cVarM104569a.f97602a) {
            C25661g.m104973b(TAG, c25583al.m104550b() + ", signature:" + c25583al.mo104549a() + ", trace size:" + c25583al.mo104551c().size());
            List<C25605bg> listMo104551c = c25583al.mo104551c();
            if (!listMo104551c.isEmpty()) {
                C25605bg c25605bg = listMo104551c.get(0);
                String str = c25605bg.f97799a.f97813j;
                C25607bi c25607bi = c25605bg.f97801c;
                Set<String> set = c25607bi.f97820c;
                c25605bg.f97801c.m104741a(String.valueOf(this.mLeakReasonTable.get(Long.valueOf(c25607bi.f97818a))));
                C25661g.m104973b(TAG, str + ", class:" + c25605bg.f97801c.f97819b + ", type:" + c25605bg.f97801c.m104742b() + ", labels:" + set + ", reason:" + c25605bg.f97801c.f97822e + ", objId:" + (c25605bg.f97801c.f97818a & 4294967295L));
                C25572aa.b bVar = new C25572aa.b();
                bVar.f97367c = str;
                C25607bi c25607bi2 = c25605bg.f97801c;
                bVar.f97368d = c25607bi2.f97819b;
                bVar.f97366b = c25607bi2.f97822e;
                bVar.f97369e = c25583al.mo104549a();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("signature origin: \n");
                sb2.append(c25583al.mo104551c().get(0).toString());
                C25661g.m104973b(TAG, sb2.toString());
                bVar.f97365a = Integer.valueOf(c25583al.mo104551c().size());
                this.mLeakModel.f97360b.add(bVar);
                for (C25609bk c25609bk : c25605bg.f97800b) {
                    String str2 = c25609bk.f97836a.f97819b;
                    String strM104745b = c25609bk.m104745b();
                    C25572aa.b.a aVar = new C25572aa.b.a();
                    if (strM104745b.startsWith("[")) {
                        aVar.f97372a = "array " + str2 + ".[" + c25609bk.f97836a.f97824g + "]";
                    } else {
                        aVar.f97372a = str2 + C3734b.f7400h + strM104745b;
                    }
                    C25661g.m104971a(TAG, "\t" + aVar.f97372a);
                    bVar.f97371g.add(aVar);
                }
                C25572aa.b.a aVar2 = new C25572aa.b.a();
                aVar2.f97372a = c25605bg.f97801c.f97819b;
                bVar.f97370f = c25605bg.f97801c.f97823f + "";
                bVar.f97371g.add(aVar2);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C25572aa.c cVar = this.mLeakModel.f97359a;
        if (cVar != null) {
            cVar.f97388p = ((jCurrentTimeMillis2 - jCurrentTimeMillis) / 1000.0f) + "";
        }
        C25661g.m104973b(TAG, "find paths to GcRoot cost: " + ((jCurrentTimeMillis2 - jCurrentTimeMillis) / 1000.0f) + "s");
    }

    private C25569a updateClassObjectCounterMap(Map<Long, C25569a> map, long j11, boolean z11) {
        C25569a c25569a = map.get(Long.valueOf(j11));
        if (c25569a == null) {
            c25569a = new C25569a((byte) 0);
            map.put(Long.valueOf(j11), c25569a);
        }
        c25569a.f97355a++;
        if (z11) {
            c25569a.f97356b++;
        }
        return c25569a;
    }
}
