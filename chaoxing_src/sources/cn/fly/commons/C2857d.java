package cn.fly.commons;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import cn.fly.FlySDK;
import cn.fly.commons.p043a.AbstractRunnableC2788c;
import cn.fly.commons.p043a.C2797l;
import cn.fly.commons.p046cc.C2831a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.MDP;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p053b.C2933c;
import cn.fly.tools.p054c.C2948a;
import cn.fly.tools.p054c.InterfaceC2949b;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.C2963DH;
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
import p179d1.InterfaceC5687r;

/* renamed from: cn.fly.commons.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2857d {

    /* renamed from: a */
    private static C2857d f3313a;

    /* renamed from: b */
    private static volatile SQLiteHelper.SingleTableDB f3314b;

    @NBSInstrumented
    /* renamed from: cn.fly.commons.d$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private static final a[] f3325a = new a[3];

        /* renamed from: b */
        private long f3326b;

        /* renamed from: c */
        private HashMap<String, Object> f3327c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private a(long j9, HashMap<String, Object> map) {
            this.f3326b = j9;
            this.f3327c = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static a m3490b(long j9, HashMap<String, Object> map) {
            a[] aVarArr = f3325a;
            synchronized (aVarArr) {
                for (int i9 = 0; i9 < 3; i9++) {
                    try {
                        a aVar = aVarArr[i9];
                        if (aVar != null) {
                            aVar.f3326b = j9;
                            HashMap<String, Object> map2 = aVar.f3327c;
                            if (map2 != null) {
                                map2.clear();
                            }
                            aVar.f3327c = map;
                            aVarArr[i9] = null;
                            return aVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new a(j9, map);
            }
        }

        /* renamed from: a */
        private void m3489a() {
            try {
                a[] aVarArr = f3325a;
                synchronized (aVarArr) {
                    for (int i9 = 0; i9 < 3; i9++) {
                        try {
                            if (aVarArr[i9] == null) {
                                this.f3326b = 0L;
                                HashMap<String, Object> map = this.f3327c;
                                if (map != null) {
                                    map.clear();
                                }
                                this.f3327c = null;
                                aVarArr[i9] = this;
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
                C2879v.m3657a(C2879v.m3656a(C2879v.f3430b), new InterfaceC2878u() { // from class: cn.fly.commons.d.a.1
                    @Override // cn.fly.commons.InterfaceC2878u
                    /* renamed from: a */
                    public boolean mo2946a(FileLocker fileLocker) {
                        C2963DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.d.a.1.1
                            @Override // cn.fly.tools.utils.C2963DH.DHResponder
                            public void onResponse(C2963DH.DHResponse dHResponse) throws Throwable {
                                b bVarM3500b;
                                ContentValues contentValues = new ContentValues();
                                contentValues.put(C2871n.m3606a("004gQbgbd0d"), String.valueOf(a.this.f3326b));
                                if (a.this.f3327c != null) {
                                    a.this.f3327c.put(C2871n.m3606a("006bhh2cf.dFca"), C2874q.m3613a());
                                    a.this.f3327c.put(C2871n.m3606a("006bhhh7cfch"), C2963DH.SyncMtd.getPackageName());
                                    a.this.f3327c.put(C2871n.m3606a("006bhh.bb'dBbh"), C2963DH.SyncMtd.getAppVersionName());
                                    Long l9 = (Long) C2811c.m3241a(C2871n.m3606a("0103dgJg$bhWbgdTchcaccba"), 0L);
                                    if (l9.longValue() != 0) {
                                        a.this.f3327c.put(C2871n.m3606a("010-dg3gTbh!bgdDchcaccba"), l9);
                                    }
                                }
                                contentValues.put(C2871n.m3606a("004'ba3bgb"), Base64.encodeToString(Data.AES128Encode(Data.rawMD5(C2963DH.SyncMtd.getManufacturerForFly()), HashonHelper.fromHashMap(a.this.f3327c).getBytes("utf-8")), 2));
                                SQLiteHelper.insert(C2857d.f3314b, contentValues);
                                long jLongValue = ((Long) C2811c.m3241a(C2871n.m3606a("004<ba+d-beNh"), 2L)).longValue();
                                if (C2871n.m3606a("004cYbiLcd").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                                    jLongValue = 120;
                                }
                                if (!C2811c.m3271d() || (bVarM3500b = b.m3500b()) == null) {
                                    return;
                                }
                                if (jLongValue <= 0) {
                                    bVarM3500b.run();
                                } else {
                                    if (C2797l.m3049a().m3058a(jLongValue, bVarM3500b)) {
                                        return;
                                    }
                                    bVarM3500b.m3501c();
                                }
                            }
                        });
                        return false;
                    }
                });
            } finally {
                try {
                    m3489a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th) {
                }
            }
            m3489a();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NBSInstrumented
    /* renamed from: cn.fly.commons.d$b */
    public static class b implements Runnable {

        /* renamed from: b */
        private static final b[] f3330b = {new b()};
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        public boolean f3331a = false;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static b m3500b() {
            b[] bVarArr = f3330b;
            synchronized (bVarArr) {
                try {
                    b bVar = bVarArr[0];
                    if (bVar == null) {
                        return null;
                    }
                    bVarArr[0] = null;
                    if (bVar.f3331a) {
                        bVar.f3331a = false;
                    }
                    return bVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m3501c() {
            b[] bVarArr = f3330b;
            synchronized (bVarArr) {
                try {
                    if (bVarArr[0] == null) {
                        bVarArr[0] = this;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f3331a = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C2963DH.requester(FlySDK.getContext()).getDeviceKey().getDetailNetworkTypeForStatic().getDataNtTypeStrict().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.d.b.1
                /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
                
                    cn.fly.commons.p043a.C2797l.m3049a().m3063d();
                 */
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onResponse(C2963DH.DHResponse dHResponse) {
                    try {
                        String[][] strArr = new String[50][];
                        int iM3495a = b.this.m3495a(strArr);
                        while (true) {
                            if (iM3495a <= 0) {
                                break;
                            }
                            SparseArray sparseArrayM3497a = b.this.m3497a(strArr, iM3495a, dHResponse);
                            if (sparseArrayM3497a.size() == 0 && b.this.f3331a) {
                                break;
                            }
                            if (sparseArrayM3497a.size() > 0) {
                                b.this.m3492a((SparseArray<String>) sparseArrayM3497a);
                            }
                            if (iM3495a >= 50) {
                                iM3495a = b.this.m3495a(strArr);
                            }
                        }
                    } finally {
                        b.this.m3501c();
                    }
                }
            });
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public int m3495a(String[][] strArr) {
            long j9;
            int i9 = 0;
            Cursor cursorQuery = null;
            try {
                cursorQuery = SQLiteHelper.query(C2857d.f3314b, new String[]{C2871n.m3606a("004gDbgbd;d"), C2871n.m3606a("004VbaIbgb")}, null, null, "time desc");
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
                int i10 = 0;
                try {
                    do {
                        try {
                            String[] strArr2 = {cursorQuery.getString(0), cursorQuery.getString(1)};
                            try {
                                j9 = Long.parseLong(strArr2[0]);
                            } catch (Throwable unused3) {
                                j9 = -1;
                            }
                            if (j9 <= jCurrentTimeMillis) {
                                strArr[i10] = strArr2;
                                i10++;
                            }
                            if (i10 < strArr.length) {
                            }
                            cursorQuery.close();
                            return i10;
                        } catch (Throwable th) {
                            th = th;
                            i9 = i10;
                            try {
                                FlyLog.getInstance().m4645w(th);
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                return i9;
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
                    return i10;
                } catch (Throwable unused6) {
                    return i10;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public int m3492a(SparseArray<String> sparseArray) {
            try {
                StringBuilder sb = new StringBuilder();
                int size = sparseArray.size();
                for (int i9 = 0; i9 < size; i9++) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append('\'');
                    sb.append(sparseArray.valueAt(i9));
                    sb.append('\'');
                }
                try {
                    return SQLiteHelper.delete(C2857d.f3314b, "time in (" + sb.toString() + ")", null);
                } catch (Throwable th) {
                    FlyLog.getInstance().m4645w(th);
                    return SQLiteHelper.delete(C2857d.f3314b, "time in (" + sb.toString() + ")", null);
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m4645w(th2);
                return 0;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public SparseArray<String> m3497a(String[][] strArr, int i9, C2963DH.DHResponse dHResponse) {
            HashMap<String, Object> map;
            ArrayList arrayList;
            SparseArray<String> sparseArray = new SparseArray<>();
            try {
                map = new HashMap<>();
                map.put(C2871n.m3606a("004hebg"), Integer.valueOf(C2963DH.SyncMtd.getPlatformCode()));
                map.put(C2871n.m3606a("0062baRd=bbbg<ad"), dHResponse.getDeviceKey());
                map.put(C2871n.m3606a("0054bdbiba-de"), C2963DH.SyncMtd.getModelForFly());
                map.put(C2871n.m3606a("004Mbabebgba"), C2863f.m3520a((FlyProduct) null));
                map.put(C2871n.m3606a("011cdg)debibhcfGg>ca_hd"), dHResponse.getDetailNetworkTypeForStatic());
                map.put(C2871n.m3606a("015)baXbgb,ce$dg,debibhcfdacaLhd"), Integer.valueOf(dHResponse.getDataNtTypeStrict()));
                arrayList = new ArrayList();
                byte[] bArrRawMD5 = Data.rawMD5(C2963DH.SyncMtd.getManufacturerForFly());
                for (int i10 = 0; i10 < i9; i10++) {
                    String[] strArr2 = strArr[i10];
                    try {
                        HashMap mapFromJson = HashonHelper.fromJson(new String(Data.AES128Decode(bArrRawMD5, Base64.decode(strArr2[1], 2)), "utf-8").trim());
                        sparseArray.put(i10, strArr2[0]);
                        String str = (String) mapFromJson.get(C2871n.m3606a("004g_ca6hd"));
                        if (TextUtils.equals(str, "ALSAMT") || TextUtils.equals(str, "LCMT") || TextUtils.equals(str, "O_LCMT") || TextUtils.equals(str, "WIMT") || TextUtils.equals(str, "WLMT") || TextUtils.equals(str, "BSIOMT")) {
                            C2808b.m3207a().m3213a(str, mapFromJson);
                        }
                        arrayList.add(mapFromJson);
                    } catch (Throwable th) {
                        FlyLog.getInstance().m4645w(th);
                    }
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m4645w(th2);
            }
            if (arrayList.isEmpty()) {
                return new SparseArray<>();
            }
            map.put(C2871n.m3606a("005)ba^bgb?dg"), arrayList);
            map.put(C2871n.m3606a("005gCbicf_dc"), C2807af.m3194a().m3205b());
            HashMap<String, String> map2 = new HashMap<>();
            map2.put(C2871n.m3606a("013EcidgNd>bhficcba_dcg+bg2g[ca"), C2805ad.m3133e());
            map2.put(C2871n.m3606a("004Cbdbibgba"), C2933c.m4413a(FlySDK.getContext()).m4418d().mo4251ap());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 30000;
            networkTimeOut.connectionTimeout = 30000;
            if (!"200".equals(String.valueOf(HashonHelper.fromJson((String) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", networkTimeOut).requestWithoutEncode(false, map2, map, C2867j.m3556a().m3564a("gclg") + "/v6/gcl", false)).get(C2871n.m3606a("006Adg'gbg>bedg"))))) {
                sparseArray.clear();
            }
            return sparseArray;
        }
    }

    /* renamed from: b */
    private static File m3483b(Object... objArr) throws Throwable {
        int i9;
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
            File file2 = new File(FlySDK.getContext().getFilesDir(), C2871n.m3606a("003WdgAaa"));
            byte[] bArr = (byte[]) objArr[2];
            try {
                i9 = Integer.parseInt(String.valueOf(objArr[3]));
            } catch (Throwable unused) {
                i9 = 0;
            }
            if (bArr == null || i9 <= 0 || bArr.length < i9 || !str.equals(Data.MD5(bArr, 0, i9))) {
                File file3 = new File(file2, C2871n.m3606a("008aIbiUcEcdbjdgTaa"));
                if (file3.exists() && str.equals(Data.MD5(file3))) {
                    fileInputStream = new FileInputStream(file3);
                } else {
                    C2866i.m3541a().m3554a(20);
                    file3.delete();
                    fileInputStream = null;
                }
            } else {
                fileInputStream = new ByteArrayInputStream(bArr, 0, i9);
            }
            if (fileInputStream != null) {
                try {
                    file = new File(file2, String.valueOf(System.currentTimeMillis()));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file4 = new File(file, file.getName() + C2871n.m3606a("004ZbjebbgQh"));
                    try {
                        fileOutputStream = new FileOutputStream(file4);
                        try {
                            Data.AES128Decode(str2, fileInputStream, fileOutputStream);
                            C2875r.m3633a(fileInputStream, fileOutputStream);
                            try {
                                if (C2868k.m3568a().m3585b()) {
                                    C2866i.m3541a().m3554a(14);
                                    AbstractRunnableC2788c.m2975a(str, file4, str3, str4);
                                } else {
                                    C2866i.m3541a().m3554a(19);
                                }
                            } finally {
                                try {
                                } finally {
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            C2875r.m3633a(fileInputStream, fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = fileInputStream;
                    C2875r.m3633a(inputStream);
                    throw th;
                }
            } else {
                file = null;
                inputStream = fileInputStream;
            }
            C2875r.m3633a(inputStream);
            return file;
        } catch (Throwable th4) {
            th = th4;
            C2875r.m3633a(inputStream);
            throw th;
        }
    }

    private C2857d() {
        try {
            Context context = FlySDK.getContext();
            String str = C2871n.f3407a;
            File dataCacheFile = ResHelper.getDataCacheFile(context, str, true);
            if (dataCacheFile.exists() && dataCacheFile.length() > 209715200) {
                dataCacheFile.delete();
                dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), str, true);
            }
            f3314b = SQLiteHelper.getDatabase(dataCacheFile.getAbsolutePath(), C2871n.m3606a("008=djSbgb?di1dbh") + "_1");
            f3314b.addField(C2871n.m3606a("004g@bgbd<d"), C2871n.m3606a("004gdCcg@g"), true);
            f3314b.addField(C2871n.m3606a("004WbaMbgb"), C2871n.m3606a("004gd=cg;g"), true);
            b bVarM3500b = b.m3500b();
            if (bVarM3500b != null) {
                C2797l.m3049a().m3055a(0L, InterfaceC5687r.f17547g1, bVarM3500b);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
        }
    }

    /* renamed from: a */
    public static synchronized C2857d m3476a() {
        try {
            if (f3313a == null) {
                f3313a = new C2857d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3313a;
    }

    /* renamed from: a */
    public void m3486a(long j9, HashMap<String, Object> map) {
        boolean zM3262b = C2811c.m3262b();
        FlyLog.getInstance().m4628d("DH PD: " + map.get(C2871n.m3606a("004gIcaMhd")) + ", to: " + zM3262b, new Object[0]);
        if (zM3262b) {
            C2804ac.f3081b.execute(a.m3490b(j9, map));
        }
    }

    /* renamed from: a */
    public static void m3480a(Object... objArr) {
        try {
            try {
                C2866i.m3541a().m3554a(13);
                ResHelper.deleteFileAndFolder(m3483b(objArr));
            } catch (Throwable th) {
                C2866i.m3541a().m3555a(4, th);
            }
        } catch (Throwable th2) {
            try {
                C2866i.m3541a().m3555a(5, th2);
                ResHelper.deleteFileAndFolder(null);
            } catch (Throwable th3) {
                try {
                    ResHelper.deleteFileAndFolder(null);
                } catch (Throwable th4) {
                    C2866i.m3541a().m3555a(4, th4);
                }
                throw th3;
            }
        }
    }

    /* renamed from: a */
    public static void m3479a(final ArrayList<HashMap<String, Object>> arrayList, final AbstractC3003d<Void> abstractC3003d) throws Throwable {
        if (arrayList != null && !arrayList.isEmpty()) {
            C2963DH.requester(FlySDK.getContext()).getDeviceKey().getMIUIVersionForFly().getAdvertisingID().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.d.1
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                public void onResponse(C2963DH.DHResponse dHResponse) {
                    int i9;
                    boolean zBooleanValue;
                    String str;
                    String str2;
                    String str3;
                    Object obj;
                    try {
                        File file = new File(FlySDK.getContext().getFilesDir(), C2871n.m3606a("003TdgddHe"));
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        final ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            HashMap map = (HashMap) it.next();
                            try {
                                Boolean bool = (Boolean) map.get(C2871n.m3606a("002b@dg"));
                                zBooleanValue = bool != null ? bool.booleanValue() : false;
                                str = (String) map.get(C2871n.m3606a("002Tcd6e"));
                                str2 = (String) map.get("m");
                                str3 = (String) map.get("args");
                                obj = map.get(C2871n.m3606a("0029bgba"));
                            } catch (Throwable th) {
                                th = th;
                                i9 = -1;
                            }
                            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                                String strM3520a = C2863f.m3520a((FlyProduct) null);
                                HashMap map2 = new HashMap();
                                i9 = -1;
                                try {
                                    map2.put(C2871n.m3606a("004Mbabebgba"), strM3520a);
                                    map2.put(C2871n.m3606a("005g%bicfTdc"), C2807af.m3194a().m3205b());
                                    map2.put(C2871n.m3606a("004$bdbibgba"), C2933c.m4413a(FlySDK.getContext()).m4418d().mo4250ao());
                                    map2.put(C2871n.m3606a("010;dgbacfei9d>bhdgbgbi4c"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                                    map2.put(C2871n.m3606a("006bhh,cf5dVca"), C2874q.m3613a());
                                    map2.put(C2871n.m3606a("009bhh!cj^daWbh?dg"), FlySDK.getAppSecret());
                                    map2.put(C2871n.m3606a("006>babibd,bLbg9c"), FlySDK.getDmn().getDomain());
                                    map2.put(C2871n.m3606a("0107cdbibh<adOdiLggh6dg"), Boolean.valueOf(FlySDK.checkForceHttps()));
                                    map2.put(C2871n.m3606a("009)cdbibh ad>ccXhLbbff"), Boolean.valueOf(FlySDK.checkV6()));
                                    Long l9 = (Long) C2811c.m3241a(C2871n.m3606a("004dadZcg"), 5L);
                                    l9.longValue();
                                    map2.put(C2871n.m3606a("004dad,cg"), l9);
                                    map2.put(C2871n.m3606a("002a ba"), (String) C2811c.m3241a(C2871n.m3606a("002aKba"), C2871n.m3606a("0066fcfcfdfdfdfd")));
                                    map2.put("usridt", C2805ad.m3135g());
                                    map2.put(C2871n.m3606a("002<bgba"), obj);
                                    if (!TextUtils.isEmpty(str3)) {
                                        map2.put("args", HashonHelper.fromJson(str3));
                                    }
                                    map2.put(C2871n.m3606a("008+ba]d%bbbg1ad%ccba"), dHResponse.getDeviceKey());
                                    map2.put("imei", null);
                                    map2.put("imsi", null);
                                    map2.put("sno", null);
                                    map2.put("ssno", null);
                                    map2.put("miui", dHResponse.getMIUIVersionForFly());
                                    map2.put(C2871n.m3606a("005Cbdbiba*de"), C2963DH.SyncMtd.getModelForFly());
                                    map2.put(C2871n.m3606a("007Ncd bag,bibhca"), C2963DH.SyncMtd.getManufacturerForFly());
                                    map2.put(C2871n.m3606a("005Uddbh(bcKba"), C2963DH.SyncMtd.getBrandForFly());
                                    map2.put(C2871n.m3606a("005b>badgbgba"), dHResponse.getAdvertisingID());
                                    map2.put(C2871n.m3606a("006bhh=bb.dCbh"), C2963DH.SyncMtd.getAppVersionName());
                                    map2.put("appVerCode", Integer.valueOf(C2963DH.SyncMtd.getAppVersion()));
                                    map2.put(C2871n.m3606a("011hbaMcf-b-ch!dRceFbHbdOd"), C2963DH.SyncMtd.getPackageName());
                                    map2.put(C2871n.m3606a("005(dddgdgbgba"), null);
                                    map2.put("osint", Integer.valueOf(C2963DH.SyncMtd.getOSVersionIntForFly()));
                                    map2.put("osname", C2963DH.SyncMtd.getOSVersionNameForFly());
                                    map2.put("mdpName", MDP.class.getName());
                                    String strFromHashMap = HashonHelper.fromHashMap(map2);
                                    String strCheckHttpRequestUrl = NetCommunicator.checkHttpRequestUrl(str);
                                    if (!TextUtils.isEmpty(str2)) {
                                        File file2 = new File(file, str2);
                                        if (zBooleanValue) {
                                            arrayList2.add(file2.getAbsolutePath());
                                        }
                                        C2857d.m3484b(String.valueOf(obj), file2, zBooleanValue, strCheckHttpRequestUrl, str2, strFromHashMap);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        C2865h.m3527a().m3540a(2, 50, th, ResHelper.forceCast(map.get(C2871n.m3606a("002Qbgba")), Integer.valueOf(i9)) + "");
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            C2865h.m3527a().m3540a(2, -1, th, "-1");
                                            FlyLog.getInstance().m4629d(th);
                                        } finally {
                                            abstractC3003d.mo3001a(null);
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
            abstractC3003d.mo3001a(null);
        }
    }

    /* renamed from: a */
    public static String m3477a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < iArr.length; i9++) {
            if (iArr[i9] < C2802aa.m3092f().length()) {
                sb.append((char) (r2.charAt(iArr[i9]) - 2));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3484b(final String str, final File file, final boolean z9, final String str2, final String str3, final String str4) {
        new Thread(new Runnable() { // from class: cn.fly.commons.d.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                Throwable th;
                int i9;
                FileOutputStream fileOutputStream;
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = null;
                    if (z9) {
                        try {
                            if (file.exists() && str3.equals(Data.MD5(file))) {
                                if (!C2857d.m3485b(str, 5, file.getAbsolutePath(), null, str4)) {
                                    file.delete();
                                }
                            } else {
                                int i10 = 6;
                                try {
                                    if (file.exists()) {
                                        file.delete();
                                    }
                                    i9 = 7;
                                    try {
                                        try {
                                            fileOutputStream = new FileOutputStream(file);
                                            try {
                                                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                                                networkTimeOut.readTimout = 60000;
                                                networkTimeOut.connectionTimeout = 15000;
                                                new NetworkHelper().download(str2, fileOutputStream, networkTimeOut);
                                                C2875r.m3633a(fileOutputStream);
                                                if (file.length() > 0 && TextUtils.equals(str3, Data.MD5(file))) {
                                                    if (!C2857d.m3485b(str, 7, file.getAbsolutePath(), null, str4)) {
                                                        file.delete();
                                                    }
                                                } else if (file.exists()) {
                                                    file.delete();
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                C2875r.m3633a(fileOutputStream);
                                                if (file.length() > 0 && TextUtils.equals(str3, Data.MD5(file))) {
                                                    if (!C2857d.m3485b(str, 7, file.getAbsolutePath(), null, str4)) {
                                                        file.delete();
                                                    }
                                                    i10 = 7;
                                                } else if (file.exists()) {
                                                    file.delete();
                                                }
                                                try {
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                    throw th;
                                                } catch (Throwable th3) {
                                                    i9 = i10;
                                                    th = th3;
                                                    C2865h.m3527a().m3540a(5, i9, th, str);
                                                    FlyLog.getInstance().m4629d(th);
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            C2865h.m3527a().m3540a(5, i9, th, str);
                                            FlyLog.getInstance().m4629d(th);
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        fileOutputStream = null;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    i9 = 6;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            i9 = 5;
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
                                    C2875r.m3633a(byteArrayOutputStream2);
                                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                    if (byteArray.length > 0 && TextUtils.equals(str3, Data.MD5(byteArray))) {
                                        try {
                                            C2857d.m3485b(str, 9, null, byteArray, str4);
                                        } catch (Throwable th8) {
                                            th = th8;
                                            i9 = 9;
                                            C2865h.m3527a().m3540a(5, i9, th, str);
                                            FlyLog.getInstance().m4629d(th);
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                        }
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    byteArrayOutputStream = byteArrayOutputStream2;
                                    C2875r.m3633a(byteArrayOutputStream);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    throw th;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                i9 = 8;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                        }
                    }
                } catch (Throwable th12) {
                    th = th12;
                    i9 = 13;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m3485b(String str, int i9, String str2, byte[] bArr, String str3) {
        try {
            Method method = null;
            boolean z9 = false;
            for (Method method2 : C2948a.class.getMethods()) {
                Annotation[] annotations = method2.getAnnotations();
                if (annotations != null) {
                    int length = annotations.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        }
                        Annotation annotation = annotations[i10];
                        if (annotation != null && annotation.annotationType() == InterfaceC2949b.class) {
                            method = method2;
                            z9 = true;
                            break;
                        }
                        i10++;
                    }
                    if (z9) {
                        break;
                    }
                }
            }
            if (bArr != null) {
                C2831a.m3353a(FlySDK.getContext(), bArr, str3, method);
            } else {
                C2831a.m3351a(FlySDK.getContext(), str2, str3, method);
            }
            return true;
        } catch (Throwable th) {
            try {
                C2865h.m3527a().m3540a(6, i9, th, str);
                FlyLog.getInstance().m4629d(th);
            } catch (Throwable unused) {
            }
            return false;
        }
    }
}
