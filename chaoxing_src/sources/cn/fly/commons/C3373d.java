package cn.fly.commons;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import cn.fly.FlySDK;
import cn.fly.commons.p076a.AbstractRunnableC3304c;
import cn.fly.commons.p076a.C3313l;
import cn.fly.commons.p079cc.C3347a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.MDP;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.p087c.C3464a;
import cn.fly.tools.p087c.InterfaceC3465b;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.FileUtils;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.utils.SQLiteHelper;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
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
public class C3373d {

    /* renamed from: a */
    private static C3373d f5020a;

    /* renamed from: b */
    private static volatile SQLiteHelper.SingleTableDB f5021b;

    @NBSInstrumented
    /* renamed from: cn.fly.commons.d$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private static final a[] f5032a = new a[3];

        /* renamed from: b */
        private long f5033b;

        /* renamed from: c */
        private HashMap<String, Object> f5034c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private a(long j11, HashMap<String, Object> map) {
            this.f5033b = j11;
            this.f5034c = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static a m6781b(long j11, HashMap<String, Object> map) {
            a[] aVarArr = f5032a;
            synchronized (aVarArr) {
                for (int i11 = 0; i11 < 3; i11++) {
                    try {
                        a aVar = aVarArr[i11];
                        if (aVar != null) {
                            aVar.f5033b = j11;
                            HashMap<String, Object> map2 = aVar.f5034c;
                            if (map2 != null) {
                                map2.clear();
                            }
                            aVar.f5034c = map;
                            aVarArr[i11] = null;
                            return aVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return new a(j11, map);
            }
        }

        /* renamed from: a */
        private void m6780a() {
            try {
                a[] aVarArr = f5032a;
                synchronized (aVarArr) {
                    for (int i11 = 0; i11 < 3; i11++) {
                        try {
                            if (aVarArr[i11] == null) {
                                this.f5033b = 0L;
                                HashMap<String, Object> map = this.f5034c;
                                if (map != null) {
                                    map.clear();
                                }
                                this.f5034c = null;
                                aVarArr[i11] = this;
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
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
                C3395v.m6948a(C3395v.m6947a(C3395v.f5137b), new InterfaceC3394u() { // from class: cn.fly.commons.d.a.1
                    @Override // cn.fly.commons.InterfaceC3394u
                    /* renamed from: a */
                    public boolean mo6237a(FileLocker fileLocker) {
                        C3479DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.d.a.1.1
                            @Override // cn.fly.tools.utils.C3479DH.DHResponder
                            public void onResponse(C3479DH.DHResponse dHResponse) throws Throwable {
                                b bVarM6791b;
                                ContentValues contentValues = new ContentValues();
                                contentValues.put(C3387n.m6897a("004gQbgbd0d"), String.valueOf(a.this.f5033b));
                                if (a.this.f5034c != null) {
                                    a.this.f5034c.put(C3387n.m6897a("006bhh2cf.dFca"), C3390q.m6904a());
                                    a.this.f5034c.put(C3387n.m6897a("006bhhh7cfch"), C3479DH.SyncMtd.getPackageName());
                                    a.this.f5034c.put(C3387n.m6897a("006bhh.bb'dBbh"), C3479DH.SyncMtd.getAppVersionName());
                                    Long l11 = (Long) C3327c.m6532a(C3387n.m6897a("0103dgJg$bhWbgdTchcaccba"), 0L);
                                    if (l11.longValue() != 0) {
                                        a.this.f5034c.put(C3387n.m6897a("010-dg3gTbh!bgdDchcaccba"), l11);
                                    }
                                }
                                contentValues.put(C3387n.m6897a("004'ba3bgb"), Base64.encodeToString(Data.AES128Encode(Data.rawMD5(C3479DH.SyncMtd.getManufacturerForFly()), HashonHelper.fromHashMap(a.this.f5034c).getBytes("utf-8")), 2));
                                SQLiteHelper.insert(C3373d.f5021b, contentValues);
                                long jLongValue = ((Long) C3327c.m6532a(C3387n.m6897a("004<ba+d-beNh"), 2L)).longValue();
                                if (C3387n.m6897a("004cYbiLcd").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                                    jLongValue = 120;
                                }
                                if (!C3327c.m6562d() || (bVarM6791b = b.m6791b()) == null) {
                                    return;
                                }
                                if (jLongValue <= 0) {
                                    bVarM6791b.run();
                                } else {
                                    if (C3313l.m6340a().m6349a(jLongValue, bVarM6791b)) {
                                        return;
                                    }
                                    bVarM6791b.m6792c();
                                }
                            }
                        });
                        return false;
                    }
                });
            } finally {
                try {
                    m6780a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th2) {
                }
            }
            m6780a();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NBSInstrumented
    /* renamed from: cn.fly.commons.d$b */
    public static class b implements Runnable {

        /* renamed from: b */
        private static final b[] f5037b = {new b()};
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        public boolean f5038a = false;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static b m6791b() {
            b[] bVarArr = f5037b;
            synchronized (bVarArr) {
                try {
                    b bVar = bVarArr[0];
                    if (bVar == null) {
                        return null;
                    }
                    bVarArr[0] = null;
                    if (bVar.f5038a) {
                        bVar.f5038a = false;
                    }
                    return bVar;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m6792c() {
            b[] bVarArr = f5037b;
            synchronized (bVarArr) {
                try {
                    if (bVarArr[0] == null) {
                        bVarArr[0] = this;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f5038a = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C3479DH.requester(FlySDK.getContext()).getDeviceKey().getDetailNetworkTypeForStatic().getDataNtTypeStrict().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.d.b.1
                /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
                
                    cn.fly.commons.p076a.C3313l.m6340a().m6354d();
                 */
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onResponse(C3479DH.DHResponse dHResponse) {
                    try {
                        String[][] strArr = new String[50][];
                        int iM6786a = b.this.m6786a(strArr);
                        while (true) {
                            if (iM6786a <= 0) {
                                break;
                            }
                            SparseArray sparseArrayM6788a = b.this.m6788a(strArr, iM6786a, dHResponse);
                            if (sparseArrayM6788a.size() == 0 && b.this.f5038a) {
                                break;
                            }
                            if (sparseArrayM6788a.size() > 0) {
                                b.this.m6783a((SparseArray<String>) sparseArrayM6788a);
                            }
                            if (iM6786a >= 50) {
                                iM6786a = b.this.m6786a(strArr);
                            }
                        }
                    } finally {
                        b.this.m6792c();
                    }
                }
            });
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public int m6786a(String[][] strArr) {
            long j11;
            int i11 = 0;
            Cursor cursorQuery = null;
            try {
                cursorQuery = SQLiteHelper.query(C3373d.f5021b, new String[]{C3387n.m6897a("004gDbgbd;d"), C3387n.m6897a("004VbaIbgb")}, null, null, "time desc");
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
                int i12 = 0;
                try {
                    do {
                        try {
                            String[] strArr2 = {cursorQuery.getString(0), cursorQuery.getString(1)};
                            try {
                                j11 = Long.parseLong(strArr2[0]);
                            } catch (Throwable unused3) {
                                j11 = -1;
                            }
                            if (j11 <= jCurrentTimeMillis) {
                                strArr[i12] = strArr2;
                                i12++;
                            }
                            if (i12 < strArr.length) {
                            }
                            cursorQuery.close();
                            return i12;
                        } catch (Throwable th2) {
                            th = th2;
                            i11 = i12;
                            try {
                                FlyLog.getInstance().m7936w(th);
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                return i11;
                            } catch (Throwable th3) {
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Throwable unused5) {
                                    }
                                }
                                throw th3;
                            }
                        }
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return i12;
                } catch (Throwable unused6) {
                    return i12;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public int m6783a(SparseArray<String> sparseArray) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int size = sparseArray.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (sb2.length() > 0) {
                        sb2.append(", ");
                    }
                    sb2.append('\'');
                    sb2.append(sparseArray.valueAt(i11));
                    sb2.append('\'');
                }
                try {
                    return SQLiteHelper.delete(C3373d.f5021b, "time in (" + sb2.toString() + ")", null);
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7936w(th2);
                    return SQLiteHelper.delete(C3373d.f5021b, "time in (" + sb2.toString() + ")", null);
                }
            } catch (Throwable th3) {
                FlyLog.getInstance().m7936w(th3);
                return 0;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public SparseArray<String> m6788a(String[][] strArr, int i11, C3479DH.DHResponse dHResponse) {
            HashMap<String, Object> map;
            ArrayList arrayList;
            SparseArray<String> sparseArray = new SparseArray<>();
            try {
                map = new HashMap<>();
                map.put(C3387n.m6897a("004hebg"), Integer.valueOf(C3479DH.SyncMtd.getPlatformCode()));
                map.put(C3387n.m6897a("0062baRd=bbbg<ad"), dHResponse.getDeviceKey());
                map.put(C3387n.m6897a("0054bdbiba-de"), C3479DH.SyncMtd.getModelForFly());
                map.put(C3387n.m6897a("004Mbabebgba"), C3379f.m6811a((FlyProduct) null));
                map.put(C3387n.m6897a("011cdg)debibhcfGg>ca_hd"), dHResponse.getDetailNetworkTypeForStatic());
                map.put(C3387n.m6897a("015)baXbgb,ce$dg,debibhcfdacaLhd"), Integer.valueOf(dHResponse.getDataNtTypeStrict()));
                arrayList = new ArrayList();
                byte[] bArrRawMD5 = Data.rawMD5(C3479DH.SyncMtd.getManufacturerForFly());
                for (int i12 = 0; i12 < i11; i12++) {
                    String[] strArr2 = strArr[i12];
                    try {
                        HashMap mapFromJson = HashonHelper.fromJson(new String(Data.AES128Decode(bArrRawMD5, Base64.decode(strArr2[1], 2)), "utf-8").trim());
                        sparseArray.put(i12, strArr2[0]);
                        String str = (String) mapFromJson.get(C3387n.m6897a("004g_ca6hd"));
                        if (TextUtils.equals(str, "ALSAMT") || TextUtils.equals(str, "LCMT") || TextUtils.equals(str, "O_LCMT") || TextUtils.equals(str, "WIMT") || TextUtils.equals(str, "WLMT") || TextUtils.equals(str, "BSIOMT")) {
                            C3324b.m6498a().m6504a(str, mapFromJson);
                        }
                        arrayList.add(mapFromJson);
                    } catch (Throwable th2) {
                        FlyLog.getInstance().m7936w(th2);
                    }
                }
            } catch (Throwable th3) {
                FlyLog.getInstance().m7936w(th3);
            }
            if (arrayList.isEmpty()) {
                return new SparseArray<>();
            }
            map.put(C3387n.m6897a("005)ba^bgb?dg"), arrayList);
            map.put(C3387n.m6897a("005gCbicf_dc"), C3323af.m6485a().m6496b());
            HashMap<String, String> map2 = new HashMap<>();
            map2.put(C3387n.m6897a("013EcidgNd>bhficcba_dcg+bg2g[ca"), C3321ad.m6424e());
            map2.put(C3387n.m6897a("004Cbdbibgba"), C3449c.m7704a(FlySDK.getContext()).m7709d().mo7542ap());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 30000;
            networkTimeOut.connectionTimeout = 30000;
            if (!BasicPushStatus.SUCCESS_CODE.equals(String.valueOf(HashonHelper.fromJson((String) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", networkTimeOut).requestWithoutEncode(false, map2, map, C3383j.m6847a().m6855a("gclg") + "/v6/gcl", false)).get(C3387n.m6897a("006Adg'gbg>bedg"))))) {
                sparseArray.clear();
            }
            return sparseArray;
        }
    }

    /* renamed from: b */
    private static File m6774b(Object... objArr) throws Throwable {
        int i11;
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
            File file2 = new File(FlySDK.getContext().getFilesDir(), C3387n.m6897a("003WdgAaa"));
            byte[] bArr = (byte[]) objArr[2];
            try {
                i11 = Integer.parseInt(String.valueOf(objArr[3]));
            } catch (Throwable unused) {
                i11 = 0;
            }
            if (bArr == null || i11 <= 0 || bArr.length < i11 || !str.equals(Data.MD5(bArr, 0, i11))) {
                File file3 = new File(file2, C3387n.m6897a("008aIbiUcEcdbjdgTaa"));
                if (file3.exists() && str.equals(Data.MD5(file3))) {
                    fileInputStream = new FileInputStream(file3);
                } else {
                    C3382i.m6832a().m6845a(20);
                    file3.delete();
                    fileInputStream = null;
                }
            } else {
                fileInputStream = new ByteArrayInputStream(bArr, 0, i11);
            }
            if (fileInputStream != null) {
                try {
                    file = new File(file2, String.valueOf(System.currentTimeMillis()));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file4 = new File(file, file.getName() + C3387n.m6897a("004ZbjebbgQh"));
                    try {
                        fileOutputStream = new FileOutputStream(file4);
                        try {
                            Data.AES128Decode(str2, fileInputStream, fileOutputStream);
                            C3391r.m6924a(fileInputStream, fileOutputStream);
                            try {
                                if (C3384k.m6859a().m6876b()) {
                                    C3382i.m6832a().m6845a(14);
                                    AbstractRunnableC3304c.m6266a(str, file4, str3, str4);
                                } else {
                                    C3382i.m6832a().m6845a(19);
                                }
                            } finally {
                                try {
                                } finally {
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            C3391r.m6924a(fileInputStream, fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = fileInputStream;
                    C3391r.m6924a(inputStream);
                    throw th;
                }
            } else {
                file = null;
                inputStream = fileInputStream;
            }
            C3391r.m6924a(inputStream);
            return file;
        } catch (Throwable th5) {
            th = th5;
            C3391r.m6924a(inputStream);
            throw th;
        }
    }

    private C3373d() {
        try {
            Context context = FlySDK.getContext();
            String str = C3387n.f5114a;
            File dataCacheFile = ResHelper.getDataCacheFile(context, str, true);
            if (dataCacheFile.exists() && dataCacheFile.length() > 209715200) {
                dataCacheFile.delete();
                dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), str, true);
            }
            f5021b = SQLiteHelper.getDatabase(dataCacheFile.getAbsolutePath(), C3387n.m6897a("008=djSbgb?di1dbh") + "_1");
            f5021b.addField(C3387n.m6897a("004g@bgbd<d"), C3387n.m6897a("004gdCcg@g"), true);
            f5021b.addField(C3387n.m6897a("004WbaMbgb"), C3387n.m6897a("004gd=cg;g"), true);
            b bVarM6791b = b.m6791b();
            if (bVarM6791b != null) {
                C3313l.m6340a().m6346a(0L, 180, bVarM6791b);
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
        }
    }

    /* renamed from: a */
    public static synchronized C3373d m6767a() {
        try {
            if (f5020a == null) {
                f5020a = new C3373d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f5020a;
    }

    /* renamed from: a */
    public void m6777a(long j11, HashMap<String, Object> map) {
        boolean zM6553b = C3327c.m6553b();
        FlyLog.getInstance().m7919d("DH PD: " + map.get(C3387n.m6897a("004gIcaMhd")) + ", to: " + zM6553b, new Object[0]);
        if (zM6553b) {
            C3320ac.f4788b.execute(a.m6781b(j11, map));
        }
    }

    /* renamed from: a */
    public static void m6771a(Object... objArr) {
        try {
            try {
                C3382i.m6832a().m6845a(13);
                ResHelper.deleteFileAndFolder(m6774b(objArr));
            } catch (Throwable th2) {
                C3382i.m6832a().m6846a(4, th2);
            }
        } catch (Throwable th3) {
            try {
                C3382i.m6832a().m6846a(5, th3);
                ResHelper.deleteFileAndFolder(null);
            } catch (Throwable th4) {
                try {
                    ResHelper.deleteFileAndFolder(null);
                } catch (Throwable th5) {
                    C3382i.m6832a().m6846a(4, th5);
                }
                throw th4;
            }
        }
    }

    /* renamed from: a */
    public static void m6770a(final ArrayList<HashMap<String, Object>> arrayList, final AbstractC3519d<Void> abstractC3519d) throws Throwable {
        if (arrayList != null && !arrayList.isEmpty()) {
            C3479DH.requester(FlySDK.getContext()).getDeviceKey().getMIUIVersionForFly().getAdvertisingID().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.d.1
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) {
                    int i11;
                    boolean zBooleanValue;
                    String str;
                    String str2;
                    String str3;
                    Object obj;
                    try {
                        File file = new File(FlySDK.getContext().getFilesDir(), C3387n.m6897a("003TdgddHe"));
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        final ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            HashMap map = (HashMap) it.next();
                            try {
                                Boolean bool = (Boolean) map.get(C3387n.m6897a("002b@dg"));
                                zBooleanValue = bool != null ? bool.booleanValue() : false;
                                str = (String) map.get(C3387n.m6897a("002Tcd6e"));
                                str2 = (String) map.get(NBSSpanMetricUnit.Minute);
                                str3 = (String) map.get("args");
                                obj = map.get(C3387n.m6897a("0029bgba"));
                            } catch (Throwable th2) {
                                th = th2;
                                i11 = -1;
                            }
                            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                                String strM6811a = C3379f.m6811a((FlyProduct) null);
                                HashMap map2 = new HashMap();
                                i11 = -1;
                                try {
                                    map2.put(C3387n.m6897a("004Mbabebgba"), strM6811a);
                                    map2.put(C3387n.m6897a("005g%bicfTdc"), C3323af.m6485a().m6496b());
                                    map2.put(C3387n.m6897a("004$bdbibgba"), C3449c.m7704a(FlySDK.getContext()).m7709d().mo7541ao());
                                    map2.put(C3387n.m6897a("010;dgbacfei9d>bhdgbgbi4c"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                                    map2.put(C3387n.m6897a("006bhh,cf5dVca"), C3390q.m6904a());
                                    map2.put(C3387n.m6897a("009bhh!cj^daWbh?dg"), FlySDK.getAppSecret());
                                    map2.put(C3387n.m6897a("006>babibd,bLbg9c"), FlySDK.getDmn().getDomain());
                                    map2.put(C3387n.m6897a("0107cdbibh<adOdiLggh6dg"), Boolean.valueOf(FlySDK.checkForceHttps()));
                                    map2.put(C3387n.m6897a("009)cdbibh ad>ccXhLbbff"), Boolean.valueOf(FlySDK.checkV6()));
                                    Long l11 = (Long) C3327c.m6532a(C3387n.m6897a("004dadZcg"), 5L);
                                    l11.longValue();
                                    map2.put(C3387n.m6897a("004dad,cg"), l11);
                                    map2.put(C3387n.m6897a("002a ba"), (String) C3327c.m6532a(C3387n.m6897a("002aKba"), C3387n.m6897a("0066fcfcfdfdfdfd")));
                                    map2.put("usridt", C3321ad.m6426g());
                                    map2.put(C3387n.m6897a("002<bgba"), obj);
                                    if (!TextUtils.isEmpty(str3)) {
                                        map2.put("args", HashonHelper.fromJson(str3));
                                    }
                                    map2.put(C3387n.m6897a("008+ba]d%bbbg1ad%ccba"), dHResponse.getDeviceKey());
                                    map2.put("imei", null);
                                    map2.put(Constants.KEY_IMSI, null);
                                    map2.put("sno", null);
                                    map2.put("ssno", null);
                                    map2.put("miui", dHResponse.getMIUIVersionForFly());
                                    map2.put(C3387n.m6897a("005Cbdbiba*de"), C3479DH.SyncMtd.getModelForFly());
                                    map2.put(C3387n.m6897a("007Ncd bag,bibhca"), C3479DH.SyncMtd.getManufacturerForFly());
                                    map2.put(C3387n.m6897a("005Uddbh(bcKba"), C3479DH.SyncMtd.getBrandForFly());
                                    map2.put(C3387n.m6897a("005b>badgbgba"), dHResponse.getAdvertisingID());
                                    map2.put(C3387n.m6897a("006bhh=bb.dCbh"), C3479DH.SyncMtd.getAppVersionName());
                                    map2.put("appVerCode", Integer.valueOf(C3479DH.SyncMtd.getAppVersion()));
                                    map2.put(C3387n.m6897a("011hbaMcf-b-ch!dRceFbHbdOd"), C3479DH.SyncMtd.getPackageName());
                                    map2.put(C3387n.m6897a("005(dddgdgbgba"), null);
                                    map2.put("osint", Integer.valueOf(C3479DH.SyncMtd.getOSVersionIntForFly()));
                                    map2.put("osname", C3479DH.SyncMtd.getOSVersionNameForFly());
                                    map2.put("mdpName", MDP.class.getName());
                                    String strFromHashMap = HashonHelper.fromHashMap(map2);
                                    String strCheckHttpRequestUrl = NetCommunicator.checkHttpRequestUrl(str);
                                    if (!TextUtils.isEmpty(str2)) {
                                        File file2 = new File(file, str2);
                                        if (zBooleanValue) {
                                            arrayList2.add(file2.getAbsolutePath());
                                        }
                                        C3373d.m6775b(String.valueOf(obj), file2, zBooleanValue, strCheckHttpRequestUrl, str2, strFromHashMap);
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        C3381h.m6818a().m6831a(2, 50, th, ResHelper.forceCast(map.get(C3387n.m6897a("002Qbgba")), Integer.valueOf(i11)) + "");
                                    } catch (Throwable th4) {
                                        th = th4;
                                        try {
                                            C3381h.m6818a().m6831a(2, -1, th, "-1");
                                            FlyLog.getInstance().m7920d(th);
                                        } finally {
                                            abstractC3519d.mo6292a(null);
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
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            });
        } else {
            abstractC3519d.mo6292a(null);
        }
    }

    /* renamed from: a */
    public static String m6768a(int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (iArr[i11] < C3318aa.m6383f().length()) {
                sb2.append((char) (r2.charAt(iArr[i11]) - 2));
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m6775b(final String str, final File file, final boolean z11, final String str2, final String str3, final String str4) {
        new Thread(new Runnable() { // from class: cn.fly.commons.d.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                Throwable th2;
                int i11;
                FileOutputStream fileOutputStream;
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = null;
                    if (z11) {
                        try {
                            if (file.exists() && str3.equals(Data.MD5(file))) {
                                if (!C3373d.m6776b(str, 5, file.getAbsolutePath(), null, str4)) {
                                    file.delete();
                                }
                            } else {
                                int i12 = 6;
                                try {
                                    if (file.exists()) {
                                        file.delete();
                                    }
                                    i11 = 7;
                                    try {
                                        try {
                                            fileOutputStream = new FileOutputStream(file);
                                            try {
                                                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                                                networkTimeOut.readTimout = 60000;
                                                networkTimeOut.connectionTimeout = 15000;
                                                new NetworkHelper().download(str2, fileOutputStream, networkTimeOut);
                                                C3391r.m6924a(fileOutputStream);
                                                if (file.length() > 0 && TextUtils.equals(str3, Data.MD5(file))) {
                                                    if (!C3373d.m6776b(str, 7, file.getAbsolutePath(), null, str4)) {
                                                        file.delete();
                                                    }
                                                } else if (file.exists()) {
                                                    file.delete();
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                C3391r.m6924a(fileOutputStream);
                                                if (file.length() > 0 && TextUtils.equals(str3, Data.MD5(file))) {
                                                    if (!C3373d.m6776b(str, 7, file.getAbsolutePath(), null, str4)) {
                                                        file.delete();
                                                    }
                                                    i12 = 7;
                                                } else if (file.exists()) {
                                                    file.delete();
                                                }
                                                try {
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                    throw th;
                                                } catch (Throwable th4) {
                                                    i11 = i12;
                                                    th2 = th4;
                                                    C3381h.m6818a().m6831a(5, i11, th2, str);
                                                    FlyLog.getInstance().m7920d(th2);
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th2 = th5;
                                            C3381h.m6818a().m6831a(5, i11, th2, str);
                                            FlyLog.getInstance().m7920d(th2);
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        fileOutputStream = null;
                                    }
                                } catch (Throwable th7) {
                                    th2 = th7;
                                    i11 = 6;
                                }
                            }
                        } catch (Throwable th8) {
                            th2 = th8;
                            i11 = 5;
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
                                    C3391r.m6924a(byteArrayOutputStream2);
                                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                    if (byteArray.length > 0 && TextUtils.equals(str3, Data.MD5(byteArray))) {
                                        try {
                                            C3373d.m6776b(str, 9, null, byteArray, str4);
                                        } catch (Throwable th9) {
                                            th2 = th9;
                                            i11 = 9;
                                            C3381h.m6818a().m6831a(5, i11, th2, str);
                                            FlyLog.getInstance().m7920d(th2);
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                        }
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    byteArrayOutputStream = byteArrayOutputStream2;
                                    C3391r.m6924a(byteArrayOutputStream);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    throw th;
                                }
                            } catch (Throwable th11) {
                                th2 = th11;
                                i11 = 8;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                        }
                    }
                } catch (Throwable th13) {
                    th2 = th13;
                    i11 = 13;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m6776b(String str, int i11, String str2, byte[] bArr, String str3) {
        try {
            Method method = null;
            boolean z11 = false;
            for (Method method2 : C3464a.class.getMethods()) {
                Annotation[] annotations = method2.getAnnotations();
                if (annotations != null) {
                    int length = annotations.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= length) {
                            break;
                        }
                        Annotation annotation = annotations[i12];
                        if (annotation != null && annotation.annotationType() == InterfaceC3465b.class) {
                            method = method2;
                            z11 = true;
                            break;
                        }
                        i12++;
                    }
                    if (z11) {
                        break;
                    }
                }
            }
            if (bArr != null) {
                C3347a.m6644a(FlySDK.getContext(), bArr, str3, method);
            } else {
                C3347a.m6642a(FlySDK.getContext(), str2, str3, method);
            }
            return true;
        } catch (Throwable th2) {
            try {
                C3381h.m6818a().m6831a(6, i11, th2, str);
                FlyLog.getInstance().m7920d(th2);
            } catch (Throwable unused) {
            }
            return false;
        }
    }
}
