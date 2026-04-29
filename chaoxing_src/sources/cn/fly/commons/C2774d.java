package cn.fly.commons;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import cn.fly.FlySDK;
import cn.fly.commons.p028a.AbstractRunnableC2705c;
import cn.fly.commons.p028a.C2714l;
import cn.fly.commons.p031cc.C2748a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.MDP;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.FileUtils;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.utils.SQLiteHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: cn.fly.commons.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2774d {

    /* renamed from: a */
    private static C2774d f3071a;

    /* renamed from: b */
    private static volatile SQLiteHelper.SingleTableDB f3072b;

    @NBSInstrumented
    /* renamed from: cn.fly.commons.d$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private static final a[] f3083a = new a[3];

        /* renamed from: b */
        private long f3084b;

        /* renamed from: c */
        private HashMap<String, Object> f3085c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private a(long j2, HashMap<String, Object> map) {
            this.f3084b = j2;
            this.f3085c = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static a m3211b(long j2, HashMap<String, Object> map) {
            a[] aVarArr = f3083a;
            synchronized (aVarArr) {
                for (int i2 = 0; i2 < 3; i2++) {
                    try {
                        a aVar = aVarArr[i2];
                        if (aVar != null) {
                            aVar.f3084b = j2;
                            HashMap<String, Object> map2 = aVar.f3085c;
                            if (map2 != null) {
                                map2.clear();
                            }
                            aVar.f3085c = map;
                            aVarArr[i2] = null;
                            return aVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new a(j2, map);
            }
        }

        /* renamed from: a */
        private void m3210a() {
            try {
                a[] aVarArr = f3083a;
                synchronized (aVarArr) {
                    for (int i2 = 0; i2 < 3; i2++) {
                        try {
                            if (aVarArr[i2] == null) {
                                this.f3084b = 0L;
                                HashMap<String, Object> map = this.f3085c;
                                if (map != null) {
                                    map.clear();
                                }
                                this.f3085c = null;
                                aVarArr[i2] = this;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C2796v.m3386a(C2796v.m3385a(C2796v.f3188b), new InterfaceC2795u() { // from class: cn.fly.commons.d.a.1
                    @Override // cn.fly.commons.InterfaceC2795u
                    /* renamed from: a */
                    public boolean mo2641a(FileLocker fileLocker) {
                        DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: cn.fly.commons.d.a.1.1
                            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                                b bVarM3221b;
                                ContentValues contentValues = new ContentValues();
                                contentValues.put(C2788n.m3334a("004gQbgbd0d"), String.valueOf(a.this.f3084b));
                                if (a.this.f3085c != null) {
                                    a.this.f3085c.put(C2788n.m3334a("006bhh2cf.dFca"), C2791q.m3341a());
                                    a.this.f3085c.put(C2788n.m3334a("006bhhh7cfch"), DH.SyncMtd.getPackageName());
                                    a.this.f3085c.put(C2788n.m3334a("006bhh.bb'dBbh"), DH.SyncMtd.getAppVersionName());
                                    Long l2 = (Long) C2728c.m2953a(C2788n.m3334a("0103dgJg$bhWbgdTchcaccba"), 0L);
                                    if (l2.longValue() != 0) {
                                        a.this.f3085c.put(C2788n.m3334a("010-dg3gTbh!bgdDchcaccba"), l2);
                                    }
                                }
                                contentValues.put(C2788n.m3334a("004'ba3bgb"), Base64.encodeToString(Data.AES128Encode(Data.rawMD5(DH.SyncMtd.getManufacturerForFly()), HashonHelper.fromHashMap(a.this.f3085c).getBytes("utf-8")), 2));
                                SQLiteHelper.insert(C2774d.f3072b, contentValues);
                                long jLongValue = ((Long) C2728c.m2953a(C2788n.m3334a("004<ba+d-beNh"), 2L)).longValue();
                                if (C2788n.m3334a("004cYbiLcd").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                                    jLongValue = 120;
                                }
                                if (!C2728c.m2983d() || (bVarM3221b = b.m3221b()) == null) {
                                    return;
                                }
                                if (jLongValue <= 0) {
                                    bVarM3221b.run();
                                } else {
                                    if (C2714l.m2749a().m2758a(jLongValue, bVarM3221b)) {
                                        return;
                                    }
                                    bVarM3221b.m3222c();
                                }
                            }
                        });
                        return false;
                    }
                });
            } finally {
                try {
                    m3210a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th) {
                }
            }
            m3210a();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NBSInstrumented
    /* renamed from: cn.fly.commons.d$b */
    public static class b implements Runnable {

        /* renamed from: b */
        private static final b[] f3088b = {new b()};
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        public boolean f3089a = false;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static b m3221b() {
            b[] bVarArr = f3088b;
            synchronized (bVarArr) {
                try {
                    b bVar = bVarArr[0];
                    if (bVar == null) {
                        return null;
                    }
                    bVarArr[0] = null;
                    if (bVar.f3089a) {
                        bVar.f3089a = false;
                    }
                    return bVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m3222c() {
            b[] bVarArr = f3088b;
            synchronized (bVarArr) {
                try {
                    if (bVarArr[0] == null) {
                        bVarArr[0] = this;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f3089a = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            DH.requester(FlySDK.getContext()).getDeviceKey().getDetailNetworkTypeForStatic().getDataNtTypeStrict().request(new DH.DHResponder() { // from class: cn.fly.commons.d.b.1
                /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
                
                    cn.fly.commons.p028a.C2714l.m2749a().m2763d();
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onResponse(DH.DHResponse dHResponse) {
                    try {
                        String[][] strArr = new String[50][];
                        int iM3216a = b.this.m3216a(strArr);
                        while (true) {
                            if (iM3216a <= 0) {
                                break;
                            }
                            SparseArray sparseArrayM3218a = b.this.m3218a(strArr, iM3216a, dHResponse);
                            if (sparseArrayM3218a.size() == 0 && b.this.f3089a) {
                                break;
                            }
                            if (sparseArrayM3218a.size() > 0) {
                                b.this.m3213a((SparseArray<String>) sparseArrayM3218a);
                            }
                            if (iM3216a >= 50) {
                                iM3216a = b.this.m3216a(strArr);
                            }
                        }
                    } finally {
                        b.this.m3222c();
                    }
                }
            });
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public int m3216a(String[][] strArr) {
            long j2;
            int i2 = 0;
            Cursor cursorQuery = null;
            try {
                cursorQuery = SQLiteHelper.query(C2774d.f3072b, new String[]{C2788n.m3334a("004gDbgbd;d"), C2788n.m3334a("004VbaIbgb")}, (String) null, (String[]) null, "time desc");
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused) {
                        }
                    }
                    return 0;
                }
                if (!cursorQuery.moveToFirst()) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable unused2) {
                    }
                    return 0;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i3 = 0;
                try {
                    do {
                        try {
                            String[] strArr2 = {cursorQuery.getString(0), cursorQuery.getString(1)};
                            try {
                                j2 = Long.parseLong(strArr2[0]);
                            } catch (Throwable unused3) {
                                j2 = -1;
                            }
                            if (j2 <= jCurrentTimeMillis) {
                                strArr[i3] = strArr2;
                                i3++;
                            }
                            if (i3 < strArr.length) {
                            }
                            cursorQuery.close();
                            return i3;
                        } catch (Throwable th) {
                            th = th;
                            i2 = i3;
                            try {
                                FlyLog.getInstance().w(th);
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                return i2;
                            } catch (Throwable th2) {
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Throwable unused5) {
                                    }
                                }
                                throw th2;
                            }
                        }
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return i3;
                } catch (Throwable unused6) {
                    return i3;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public int m3213a(SparseArray<String> sparseArray) {
            try {
                StringBuilder sb = new StringBuilder();
                int size = sparseArray.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append('\'');
                    sb.append(sparseArray.valueAt(i2));
                    sb.append('\'');
                }
                try {
                    return SQLiteHelper.delete(C2774d.f3072b, "time in (" + sb.toString() + ")", (String[]) null);
                } catch (Throwable th) {
                    FlyLog.getInstance().w(th);
                    return SQLiteHelper.delete(C2774d.f3072b, "time in (" + sb.toString() + ")", (String[]) null);
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().w(th2);
                return 0;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public SparseArray<String> m3218a(String[][] strArr, int i2, DH.DHResponse dHResponse) {
            HashMap map;
            ArrayList arrayList;
            SparseArray<String> sparseArray = new SparseArray<>();
            try {
                map = new HashMap();
                map.put(C2788n.m3334a("004hebg"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
                map.put(C2788n.m3334a("0062baRd=bbbg<ad"), dHResponse.getDeviceKey());
                map.put(C2788n.m3334a("0054bdbiba-de"), DH.SyncMtd.getModelForFly());
                map.put(C2788n.m3334a("004Mbabebgba"), C2780f.m3241a((FlyProduct) null));
                map.put(C2788n.m3334a("011cdg)debibhcfGg>ca_hd"), dHResponse.getDetailNetworkTypeForStatic());
                map.put(C2788n.m3334a("015)baXbgb,ce$dg,debibhcfdacaLhd"), Integer.valueOf(dHResponse.getDataNtTypeStrict()));
                arrayList = new ArrayList();
                byte[] bArrRawMD5 = Data.rawMD5(DH.SyncMtd.getManufacturerForFly());
                for (int i3 = 0; i3 < i2; i3++) {
                    String[] strArr2 = strArr[i3];
                    try {
                        HashMap mapFromJson = HashonHelper.fromJson(new String(Data.AES128Decode(bArrRawMD5, Base64.decode(strArr2[1], 2)), "utf-8").trim());
                        sparseArray.put(i3, strArr2[0]);
                        String str = (String) mapFromJson.get(C2788n.m3334a("004g_ca6hd"));
                        if (TextUtils.equals(str, "ALSAMT") || TextUtils.equals(str, "LCMT") || TextUtils.equals(str, "O_LCMT") || TextUtils.equals(str, "WIMT") || TextUtils.equals(str, "WLMT") || TextUtils.equals(str, "BSIOMT")) {
                            C2725b.m2917a().m2923a(str, mapFromJson);
                        }
                        arrayList.add(mapFromJson);
                    } catch (Throwable th) {
                        FlyLog.getInstance().w(th);
                    }
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().w(th2);
            }
            if (arrayList.isEmpty()) {
                return new SparseArray<>();
            }
            map.put(C2788n.m3334a("005)ba^bgb?dg"), arrayList);
            map.put(C2788n.m3334a("005gCbicf_dc"), C2724af.m2904a().m2915b());
            HashMap map2 = new HashMap();
            map2.put(C2788n.m3334a("013EcidgNd>bhficcba_dcg+bg2g[ca"), C2722ad.m2838e());
            map2.put(C2788n.m3334a("004Cbdbibgba"), cn.fly.tools.b.c.a(FlySDK.getContext()).d().ap());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 30000;
            networkTimeOut.connectionTimeout = 30000;
            if (!"200".equals(String.valueOf(HashonHelper.fromJson((String) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", networkTimeOut).requestWithoutEncode(false, map2, map, C2784j.m3284a().m3292a("gclg") + "/v6/gcl", false)).get(C2788n.m3334a("006Adg'gbg>bedg"))))) {
                sparseArray.clear();
            }
            return sparseArray;
        }
    }

    /* renamed from: b */
    private static File m3204b(Object... objArr) throws Throwable {
        int i2;
        InputStream fileInputStream;
        File file;
        FileOutputStream fileOutputStream;
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        String str3 = (String) objArr[4];
        String str4 = (String) objArr[5];
        InputStream inputStream = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            File file2 = new File(FlySDK.getContext().getFilesDir(), C2788n.m3334a("003WdgAaa"));
            byte[] bArr = (byte[]) objArr[2];
            try {
                i2 = Integer.parseInt(String.valueOf(objArr[3]));
            } catch (Throwable unused) {
                i2 = 0;
            }
            if (bArr == null || i2 <= 0 || bArr.length < i2 || !str.equals(Data.MD5(bArr, 0, i2))) {
                File file3 = new File(file2, C2788n.m3334a("008aIbiUcEcdbjdgTaa"));
                if (file3.exists() && str.equals(Data.MD5(file3))) {
                    fileInputStream = new FileInputStream(file3);
                } else {
                    C2783i.m3267a().m3280a(20);
                    file3.delete();
                    fileInputStream = null;
                }
            } else {
                fileInputStream = new ByteArrayInputStream(bArr, 0, i2);
            }
            if (fileInputStream != null) {
                try {
                    file = new File(file2, String.valueOf(System.currentTimeMillis()));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file4 = new File(file, file.getName() + C2788n.m3334a("004ZbjebbgQh"));
                    try {
                        fileOutputStream = new FileOutputStream(file4);
                        try {
                            Data.AES128Decode(str2, fileInputStream, fileOutputStream);
                            C2792r.m3361a(fileInputStream, fileOutputStream);
                            try {
                                if (C2785k.m3296a().m3313b()) {
                                    C2783i.m3267a().m3280a(14);
                                    AbstractRunnableC2705c.m2670a(str, file4, str3, str4);
                                } else {
                                    C2783i.m3267a().m3280a(19);
                                }
                            } finally {
                                try {
                                } finally {
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            C2792r.m3361a(fileInputStream, fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = fileInputStream;
                    C2792r.m3361a(inputStream);
                    throw th;
                }
            } else {
                file = null;
                inputStream = fileInputStream;
            }
            C2792r.m3361a(inputStream);
            return file;
        } catch (Throwable th4) {
            th = th4;
            C2792r.m3361a(inputStream);
            throw th;
        }
    }

    private C2774d() {
        try {
            Context context = FlySDK.getContext();
            String str = C2788n.f3165a;
            File dataCacheFile = ResHelper.getDataCacheFile(context, str, true);
            if (dataCacheFile.exists() && dataCacheFile.length() > 209715200) {
                dataCacheFile.delete();
                dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), str, true);
            }
            f3072b = SQLiteHelper.getDatabase(dataCacheFile.getAbsolutePath(), C2788n.m3334a("008=djSbgb?di1dbh") + "_1");
            f3072b.addField(C2788n.m3334a("004g@bgbd<d"), C2788n.m3334a("004gdCcg@g"), true);
            f3072b.addField(C2788n.m3334a("004WbaMbgb"), C2788n.m3334a("004gd=cg;g"), true);
            b bVarM3221b = b.m3221b();
            if (bVarM3221b != null) {
                C2714l.m2749a().m2755a(0L, 180, bVarM3221b);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
    }

    /* renamed from: a */
    public static synchronized C2774d m3197a() {
        try {
            if (f3071a == null) {
                f3071a = new C2774d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3071a;
    }

    /* renamed from: a */
    public void m3207a(long j2, HashMap<String, Object> map) {
        boolean zM2974b = C2728c.m2974b();
        FlyLog.getInstance().d("DH PD: " + map.get(C2788n.m3334a("004gIcaMhd")) + ", to: " + zM2974b, new Object[0]);
        if (zM2974b) {
            C2721ac.f2839b.execute(a.m3211b(j2, map));
        }
    }

    /* renamed from: a */
    public static void m3201a(Object... objArr) {
        try {
            try {
                C2783i.m3267a().m3280a(13);
                ResHelper.deleteFileAndFolder(m3204b(objArr));
            } catch (Throwable th) {
                C2783i.m3267a().m3281a(4, th);
            }
        } catch (Throwable th2) {
            try {
                C2783i.m3267a().m3281a(5, th2);
                ResHelper.deleteFileAndFolder((File) null);
            } catch (Throwable th3) {
                try {
                    ResHelper.deleteFileAndFolder((File) null);
                } catch (Throwable th4) {
                    C2783i.m3267a().m3281a(4, th4);
                }
                throw th3;
            }
        }
    }

    /* renamed from: a */
    public static void m3200a(final ArrayList<HashMap<String, Object>> arrayList, final cn.fly.tools.utils.d<Void> dVar) throws Throwable {
        if (arrayList != null && !arrayList.isEmpty()) {
            DH.requester(FlySDK.getContext()).getDeviceKey().getMIUIVersionForFly().getAdvertisingID().request(new DH.DHResponder() { // from class: cn.fly.commons.d.1
                public void onResponse(DH.DHResponse dHResponse) {
                    int i2;
                    boolean zBooleanValue;
                    String str;
                    String str2;
                    String str3;
                    Object obj;
                    try {
                        File file = new File(FlySDK.getContext().getFilesDir(), C2788n.m3334a("003TdgddHe"));
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        final ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            HashMap map = (HashMap) it.next();
                            try {
                                Boolean bool = (Boolean) map.get(C2788n.m3334a("002b@dg"));
                                zBooleanValue = bool != null ? bool.booleanValue() : false;
                                str = (String) map.get(C2788n.m3334a("002Tcd6e"));
                                str2 = (String) map.get("m");
                                str3 = (String) map.get("args");
                                obj = map.get(C2788n.m3334a("0029bgba"));
                            } catch (Throwable th) {
                                th = th;
                                i2 = -1;
                            }
                            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                                String strM3241a = C2780f.m3241a((FlyProduct) null);
                                HashMap map2 = new HashMap();
                                i2 = -1;
                                try {
                                    map2.put(C2788n.m3334a("004Mbabebgba"), strM3241a);
                                    map2.put(C2788n.m3334a("005g%bicfTdc"), C2724af.m2904a().m2915b());
                                    map2.put(C2788n.m3334a("004$bdbibgba"), cn.fly.tools.b.c.a(FlySDK.getContext()).d().ao());
                                    map2.put(C2788n.m3334a("010;dgbacfei9d>bhdgbgbi4c"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                                    map2.put(C2788n.m3334a("006bhh,cf5dVca"), C2791q.m3341a());
                                    map2.put(C2788n.m3334a("009bhh!cj^daWbh?dg"), FlySDK.getAppSecret());
                                    map2.put(C2788n.m3334a("006>babibd,bLbg9c"), FlySDK.getDmn().getDomain());
                                    map2.put(C2788n.m3334a("0107cdbibh<adOdiLggh6dg"), Boolean.valueOf(FlySDK.checkForceHttps()));
                                    map2.put(C2788n.m3334a("009)cdbibh ad>ccXhLbbff"), Boolean.valueOf(FlySDK.checkV6()));
                                    Long l2 = (Long) C2728c.m2953a(C2788n.m3334a("004dadZcg"), 5L);
                                    l2.longValue();
                                    map2.put(C2788n.m3334a("004dad,cg"), l2);
                                    map2.put(C2788n.m3334a("002a ba"), (String) C2728c.m2953a(C2788n.m3334a("002aKba"), C2788n.m3334a("0066fcfcfdfdfdfd")));
                                    map2.put("usridt", C2722ad.m2840g());
                                    map2.put(C2788n.m3334a("002<bgba"), obj);
                                    if (!TextUtils.isEmpty(str3)) {
                                        map2.put("args", HashonHelper.fromJson(str3));
                                    }
                                    map2.put(C2788n.m3334a("008+ba]d%bbbg1ad%ccba"), dHResponse.getDeviceKey());
                                    map2.put("imei", null);
                                    map2.put("imsi", null);
                                    map2.put("sno", null);
                                    map2.put("ssno", null);
                                    map2.put("miui", dHResponse.getMIUIVersionForFly());
                                    map2.put(C2788n.m3334a("005Cbdbiba*de"), DH.SyncMtd.getModelForFly());
                                    map2.put(C2788n.m3334a("007Ncd bag,bibhca"), DH.SyncMtd.getManufacturerForFly());
                                    map2.put(C2788n.m3334a("005Uddbh(bcKba"), DH.SyncMtd.getBrandForFly());
                                    map2.put(C2788n.m3334a("005b>badgbgba"), dHResponse.getAdvertisingID());
                                    map2.put(C2788n.m3334a("006bhh=bb.dCbh"), DH.SyncMtd.getAppVersionName());
                                    map2.put("appVerCode", Integer.valueOf(DH.SyncMtd.getAppVersion()));
                                    map2.put(C2788n.m3334a("011hbaMcf-b-ch!dRceFbHbdOd"), DH.SyncMtd.getPackageName());
                                    map2.put(C2788n.m3334a("005(dddgdgbgba"), null);
                                    map2.put("osint", Integer.valueOf(DH.SyncMtd.getOSVersionIntForFly()));
                                    map2.put("osname", DH.SyncMtd.getOSVersionNameForFly());
                                    map2.put("mdpName", MDP.class.getName());
                                    String strFromHashMap = HashonHelper.fromHashMap(map2);
                                    String strCheckHttpRequestUrl = NetCommunicator.checkHttpRequestUrl(str);
                                    if (!TextUtils.isEmpty(str2)) {
                                        File file2 = new File(file, str2);
                                        if (zBooleanValue) {
                                            arrayList2.add(file2.getAbsolutePath());
                                        }
                                        C2774d.m3205b(String.valueOf(obj), file2, zBooleanValue, strCheckHttpRequestUrl, str2, strFromHashMap);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        C2782h.m3251a().m3264a(2, 50, th, ResHelper.forceCast(map.get(C2788n.m3334a("002Qbgba")), Integer.valueOf(i2)) + "");
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            C2782h.m3251a().m3264a(2, -1, th, "-1");
                                            FlyLog.getInstance().d(th);
                                        } finally {
                                            dVar.a((Object) null);
                                        }
                                    }
                                }
                            }
                        }
                        FileUtils.deleteFilesInDirWithFilter(file, new FileFilter() { // from class: cn.fly.commons.d.1.1
                            @Override // java.io.FileFilter
                            public boolean accept(File file3) {
                                return !arrayList2.contains(file3.getAbsolutePath());
                            }
                        });
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            });
        } else {
            dVar.a((Object) null);
        }
    }

    /* renamed from: a */
    public static String m3198a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (iArr[i2] < C2719aa.m2795f().length()) {
                sb.append((char) (r2.charAt(iArr[i2]) - 2));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3205b(final String str, final File file, final boolean z, final String str2, final String str3, final String str4) {
        new Thread(new Runnable() { // from class: cn.fly.commons.d.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                Throwable th;
                int i2;
                FileOutputStream fileOutputStream;
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = null;
                    if (z) {
                        try {
                            if (file.exists() && str3.equals(Data.MD5(file))) {
                                if (!C2774d.m3206b(str, 5, file.getAbsolutePath(), null, str4)) {
                                    file.delete();
                                }
                            } else {
                                int i3 = 6;
                                try {
                                    if (file.exists()) {
                                        file.delete();
                                    }
                                    i2 = 7;
                                    try {
                                        try {
                                            fileOutputStream = new FileOutputStream(file);
                                            try {
                                                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                                                networkTimeOut.readTimout = 60000;
                                                networkTimeOut.connectionTimeout = 15000;
                                                new NetworkHelper().download(str2, fileOutputStream, networkTimeOut);
                                                C2792r.m3361a(fileOutputStream);
                                                if (file.length() > 0 && TextUtils.equals(str3, Data.MD5(file))) {
                                                    if (!C2774d.m3206b(str, 7, file.getAbsolutePath(), null, str4)) {
                                                        file.delete();
                                                    }
                                                } else if (file.exists()) {
                                                    file.delete();
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                C2792r.m3361a(fileOutputStream);
                                                if (file.length() > 0 && TextUtils.equals(str3, Data.MD5(file))) {
                                                    if (!C2774d.m3206b(str, 7, file.getAbsolutePath(), null, str4)) {
                                                        file.delete();
                                                    }
                                                    i3 = 7;
                                                } else if (file.exists()) {
                                                    file.delete();
                                                }
                                                try {
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                    throw th;
                                                } catch (Throwable th3) {
                                                    i2 = i3;
                                                    th = th3;
                                                    C2782h.m3251a().m3264a(5, i2, th, str);
                                                    FlyLog.getInstance().d(th);
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            C2782h.m3251a().m3264a(5, i2, th, str);
                                            FlyLog.getInstance().d(th);
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        fileOutputStream = null;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    i2 = 6;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            i2 = 5;
                        }
                    } else {
                        if (file.exists()) {
                            file.delete();
                        }
                        try {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                try {
                                    NetworkHelper.NetworkTimeOut networkTimeOut2 = new NetworkHelper.NetworkTimeOut();
                                    networkTimeOut2.readTimout = 60000;
                                    networkTimeOut2.connectionTimeout = 15000;
                                    new NetworkHelper().download(str2, byteArrayOutputStream2, networkTimeOut2);
                                    C2792r.m3361a(byteArrayOutputStream2);
                                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                    if (byteArray.length > 0 && TextUtils.equals(str3, Data.MD5(byteArray))) {
                                        try {
                                            C2774d.m3206b(str, 9, null, byteArray, str4);
                                        } catch (Throwable th8) {
                                            th = th8;
                                            i2 = 9;
                                            C2782h.m3251a().m3264a(5, i2, th, str);
                                            FlyLog.getInstance().d(th);
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                        }
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    byteArrayOutputStream = byteArrayOutputStream2;
                                    C2792r.m3361a(byteArrayOutputStream);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    throw th;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                i2 = 8;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                        }
                    }
                } catch (Throwable th12) {
                    th = th12;
                    i2 = 13;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m3206b(String str, int i2, String str2, byte[] bArr, String str3) {
        try {
            Method method = null;
            boolean z = false;
            for (Method method2 : cn.fly.tools.c.a.class.getMethods()) {
                Annotation[] annotations = method2.getAnnotations();
                if (annotations != null) {
                    int length = annotations.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            break;
                        }
                        Annotation annotation = annotations[i3];
                        if (annotation != null && annotation.annotationType() == cn.fly.tools.c.b.class) {
                            method = method2;
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    if (z) {
                        break;
                    }
                }
            }
            if (bArr != null) {
                C2748a.m3074a(FlySDK.getContext(), bArr, str3, method);
            } else {
                C2748a.m3072a(FlySDK.getContext(), str2, str3, method);
            }
            return true;
        } catch (Throwable th) {
            try {
                C2782h.m3251a().m3264a(6, i2, th, str);
                FlyLog.getInstance().d(th);
            } catch (Throwable unused) {
            }
            return false;
        }
    }
}
