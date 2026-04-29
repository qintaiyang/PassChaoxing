package com.baidu.location.p103c;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import androidx.activity.C0069s;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationConst;
import com.baidu.location.p102b.C4172w;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4280i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

@NBSInstrumented
/* renamed from: com.baidu.location.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4176a {

    /* renamed from: c */
    private static C4176a f9420c;

    /* renamed from: b */
    private static Object f9419b = new Object();

    /* renamed from: d */
    private static final String f9421d = C4280i.m10618g() + "/gal.db";

    /* renamed from: f */
    private static Lock f9422f = new ReentrantLock();

    /* renamed from: e */
    private SQLiteDatabase f9424e = null;

    /* renamed from: g */
    private boolean f9425g = false;

    /* renamed from: a */
    a f9423a = null;

    /* renamed from: h */
    private Map<String, Integer> f9426h = new HashMap();

    /* renamed from: i */
    private String f9427i = null;

    /* renamed from: j */
    private int f9428j = -1;

    /* renamed from: k */
    private String f9429k = null;

    /* renamed from: l */
    private double f9430l = Double.MAX_VALUE;

    /* renamed from: m */
    private double f9431m = Double.MAX_VALUE;

    @NBSInstrumented
    /* renamed from: com.baidu.location.c.a$a */
    public class a extends AbstractC4278g {

        /* renamed from: a */
        int f9432a;

        /* renamed from: b */
        int f9433b;

        /* renamed from: c */
        int f9434c;

        /* renamed from: d */
        int f9435d;

        /* renamed from: e */
        double f9436e;

        /* renamed from: a */
        public void m9939a(double d10, double d11, double d12) {
            if (C4176a.this.f9425g) {
                return;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(d10, d11, "gcj2wgs");
            this.f9432a = (int) Math.floor(dArrCoorEncrypt[0] * 100.0d);
            this.f9433b = (int) Math.floor(dArrCoorEncrypt[1] * 100.0d);
            this.f9434c = (int) Math.floor(d10 * 100.0d);
            this.f9435d = (int) Math.floor(d11 * 100.0d);
            this.f9436e = d12;
            C4176a.this.f9425g = true;
            if (C4280i.m10604b()) {
                return;
            }
            ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
            if (executorServiceM9890c != null) {
                m10578a(executorServiceM9890c, "https://loc.map.baidu.com/gpsz");
            } else {
                m10582e("https://loc.map.baidu.com/gpsz");
            }
        }

        public a() {
            this.f10042dR = new HashMap();
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x0177  */
        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9372a(boolean z9) throws JSONException, NumberFormatException {
            JSONObject jSONObject;
            char c10;
            JSONObject jSONObject2;
            Integer numValueOf;
            int iUpdate;
            int i9;
            String str;
            String str2 = ":";
            Double dValueOf = Double.valueOf(10000.0d);
            if (z9 && this.f10040dP != null) {
                C4176a.f9422f.lock();
                try {
                    jSONObject = new JSONObject(this.f10040dP);
                } catch (Exception unused) {
                }
                if (jSONObject.has("height")) {
                    String string = jSONObject.getString("height");
                    if (string.contains(",")) {
                        String[] strArrSplit = string.trim().split(",");
                        int length = strArrSplit.length;
                        c10 = 0;
                        try {
                            int iSqrt = (int) Math.sqrt(length);
                            if (iSqrt * iSqrt == length) {
                                int i10 = iSqrt - 1;
                                int i11 = this.f9434c - (i10 / 2);
                                int i12 = this.f9435d - (i10 / 2);
                                int i13 = 0;
                                while (i13 < iSqrt) {
                                    int i14 = 0;
                                    while (i14 < iSqrt) {
                                        String[] strArr = strArrSplit;
                                        ContentValues contentValues = new ContentValues();
                                        int i15 = (i13 * iSqrt) + i14;
                                        int i16 = iSqrt;
                                        int i17 = i11;
                                        if (strArr[i15].contains(ExifInterface.LONGITUDE_EAST)) {
                                            contentValues.put("aldata", dValueOf);
                                            contentValues.put("sigma", dValueOf);
                                            str = str2;
                                            i9 = i13;
                                        } else {
                                            i9 = i13;
                                            if (strArr[i15].contains(str2)) {
                                                String[] strArrSplit2 = strArr[i15].split(str2);
                                                str = str2;
                                                if (strArrSplit2.length == 2) {
                                                    contentValues.put("aldata", Double.valueOf(strArrSplit2[0]));
                                                    contentValues.put("sigma", strArrSplit2[1]);
                                                } else {
                                                    contentValues.put("aldata", dValueOf);
                                                    contentValues.put("sigma", dValueOf);
                                                }
                                            } else {
                                                contentValues.put("aldata", Double.valueOf(strArr[i15]));
                                                contentValues.put("sigma", dValueOf);
                                                str = str2;
                                            }
                                        }
                                        contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                        Double d10 = dValueOf;
                                        String str3 = String.format(Locale.CHINESE, "%d,%d", Integer.valueOf(i17 + i14), Integer.valueOf(i12 + i9));
                                        try {
                                            SQLiteDatabase sQLiteDatabase = C4176a.this.f9424e;
                                            String str4 = "id = \"" + str3 + "\"";
                                            if ((!C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.update("galdata_new", contentValues, str4, null) : NBSSQLiteInstrumentation.update(sQLiteDatabase, "galdata_new", contentValues, str4, (String[]) null)) <= 0) {
                                                contentValues.put("id", str3);
                                                SQLiteDatabase sQLiteDatabase2 = C4176a.this.f9424e;
                                                if (C0069s.m32a(sQLiteDatabase2)) {
                                                    NBSSQLiteInstrumentation.insert(sQLiteDatabase2, "galdata_new", (String) null, contentValues);
                                                } else {
                                                    sQLiteDatabase2.insert("galdata_new", null, contentValues);
                                                }
                                            }
                                        } catch (Exception unused2) {
                                        }
                                        i14++;
                                        strArrSplit = strArr;
                                        str2 = str;
                                        iSqrt = i16;
                                        i13 = i9;
                                        i11 = i17;
                                        dValueOf = d10;
                                    }
                                    i13++;
                                }
                            }
                            jSONObject2 = jSONObject;
                        } catch (Exception unused3) {
                        }
                    } else {
                        c10 = 0;
                        jSONObject2 = jSONObject;
                    }
                    if (jSONObject2.has("info")) {
                        String string2 = jSONObject2.getString("info");
                        if (string2.contains(",")) {
                            String[] strArrSplit3 = string2.trim().split(",");
                            int length2 = strArrSplit3.length;
                            int iSqrt2 = (int) Math.sqrt(length2);
                            if (iSqrt2 * iSqrt2 == length2) {
                                int i18 = iSqrt2 - 1;
                                int i19 = this.f9434c - (i18 / 2);
                                int i20 = this.f9435d - (i18 / 2);
                                for (int i21 = 0; i21 < iSqrt2; i21++) {
                                    int i22 = 0;
                                    while (i22 < iSqrt2) {
                                        ContentValues contentValues2 = new ContentValues();
                                        int i23 = (i21 * iSqrt2) + i22;
                                        if (strArrSplit3[i23].contains(ExifInterface.LONGITUDE_EAST)) {
                                            numValueOf = -1;
                                        } else {
                                            numValueOf = Integer.valueOf(strArrSplit3[i23]);
                                            numValueOf.intValue();
                                        }
                                        contentValues2.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, numValueOf);
                                        Locale locale = Locale.CHINESE;
                                        Integer numValueOf2 = Integer.valueOf(i19 + i22);
                                        Integer numValueOf3 = Integer.valueOf(i20 + i21);
                                        String[] strArr2 = strArrSplit3;
                                        int i24 = i19;
                                        Object[] objArr = new Object[2];
                                        objArr[c10] = numValueOf2;
                                        objArr[1] = numValueOf3;
                                        String str5 = String.format(locale, "%d,%d", objArr);
                                        try {
                                            SQLiteDatabase sQLiteDatabase3 = C4176a.this.f9424e;
                                            String str6 = "id = \"" + str5 + "\"";
                                            if (C0069s.m32a(sQLiteDatabase3)) {
                                                iUpdate = NBSSQLiteInstrumentation.update(sQLiteDatabase3, "locStateData", contentValues2, str6, (String[]) null);
                                            } else {
                                                try {
                                                    iUpdate = sQLiteDatabase3.update("locStateData", contentValues2, str6, null);
                                                } catch (Exception unused4) {
                                                }
                                            }
                                        } catch (Exception unused5) {
                                        }
                                        if (iUpdate <= 0) {
                                            contentValues2.put("id", str5);
                                            SQLiteDatabase sQLiteDatabase4 = C4176a.this.f9424e;
                                            if (C0069s.m32a(sQLiteDatabase4)) {
                                                NBSSQLiteInstrumentation.insert(sQLiteDatabase4, "locStateData", (String) null, contentValues2);
                                            } else {
                                                sQLiteDatabase4.insert("locStateData", null, contentValues2);
                                            }
                                        }
                                        i22++;
                                        strArrSplit3 = strArr2;
                                        i19 = i24;
                                    }
                                }
                            }
                        }
                    }
                    C4176a.f9422f.unlock();
                }
            }
            Map<String, Object> map = this.f10042dR;
            if (map != null) {
                map.clear();
            }
            C4176a.this.f9425g = false;
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            Map<String, Object> map;
            String str;
            this.f10038dN = "https://loc.map.baidu.com/gpsz";
            String str2 = String.format(Locale.CHINESE, "&is_vdr=1&x=%d&y=%d%s", Integer.valueOf(this.f9432a), Integer.valueOf(this.f9433b), C4271b.m10541a().m10550d());
            String strEncode = Jni.encode(str2);
            if (strEncode.contains("err!")) {
                try {
                    strEncode = new String(Base64.encode(str2.getBytes(), 0), "UTF-8");
                } catch (Exception unused) {
                    strEncode = "err2!";
                }
                map = this.f10042dR;
                str = "gpszb";
            } else {
                map = this.f10042dR;
                str = "gpsz";
            }
            map.put(str, strEncode);
        }
    }

    /* renamed from: a */
    public int m9935a(BDLocation bDLocation) {
        double altitude;
        float radius;
        if (bDLocation != null) {
            radius = bDLocation.getRadius();
            altitude = bDLocation.getAltitude();
        } else {
            altitude = 0.0d;
            radius = 0.0f;
        }
        if (this.f9424e != null && radius > 0.0f && altitude > 0.0d && bDLocation != null) {
            double d10 = m9936a(bDLocation.getLongitude(), bDLocation.getLatitude())[0];
            if (d10 != Double.MAX_VALUE) {
                double gpsSwiftRadius = Jni.getGpsSwiftRadius(radius, altitude, d10);
                if (gpsSwiftRadius > 50.0d) {
                    return 3;
                }
                return gpsSwiftRadius > 20.0d ? 2 : 1;
            }
        }
        return 0;
    }

    /* renamed from: b */
    public void m9937b() {
        SQLiteDatabase sQLiteDatabase;
        try {
            File file = new File(f9421d);
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.f9424e = sQLiteDatabaseOpenOrCreateDatabase;
                Cursor cursorRawQuery = !C0069s.m32a(sQLiteDatabaseOpenOrCreateDatabase) ? sQLiteDatabaseOpenOrCreateDatabase.rawQuery("SELECT count(*) FROM sqlite_master WHERE type='table' AND name='galdata'", null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseOpenOrCreateDatabase, "SELECT count(*) FROM sqlite_master WHERE type='table' AND name='galdata'", (String[]) null);
                if (cursorRawQuery.moveToFirst()) {
                    if (cursorRawQuery.getInt(0) == 0) {
                        SQLiteDatabase sQLiteDatabase2 = this.f9424e;
                        if (C0069s.m32a(sQLiteDatabase2)) {
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, "CREATE TABLE IF NOT EXISTS galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                        } else {
                            sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                        }
                        sQLiteDatabase = this.f9424e;
                        if (C0069s.m32a(sQLiteDatabase)) {
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS locStateData(id CHAR(40) PRIMARY KEY,state INT);");
                        } else {
                            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS locStateData(id CHAR(40) PRIMARY KEY,state INT);");
                        }
                    } else {
                        SQLiteDatabase sQLiteDatabase3 = this.f9424e;
                        if (C0069s.m32a(sQLiteDatabase3)) {
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase3, "DROP TABLE galdata");
                        } else {
                            sQLiteDatabase3.execSQL("DROP TABLE galdata");
                        }
                        SQLiteDatabase sQLiteDatabase4 = this.f9424e;
                        if (C0069s.m32a(sQLiteDatabase4)) {
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase4, "CREATE TABLE galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                        } else {
                            sQLiteDatabase4.execSQL("CREATE TABLE galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                        }
                        sQLiteDatabase = this.f9424e;
                        if (!C0069s.m32a(sQLiteDatabase)) {
                            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS locStateData(id CHAR(40) PRIMARY KEY,state INT);");
                        }
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS locStateData(id CHAR(40) PRIMARY KEY,state INT);");
                    }
                }
                this.f9424e.setVersion(1);
                cursorRawQuery.close();
            }
        } catch (Exception unused) {
            this.f9424e = null;
        }
    }

    /* renamed from: c */
    public void m9938c() {
        SQLiteDatabase sQLiteDatabase = this.f9424e;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            } finally {
                this.f9424e = null;
            }
        }
    }

    /* renamed from: a */
    public static C4176a m9930a() {
        C4176a c4176a;
        synchronized (f9419b) {
            try {
                if (f9420c == null) {
                    f9420c = new C4176a();
                }
                c4176a = f9420c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4176a;
    }

    /* renamed from: a */
    private void m9931a(double d10, double d11, double d12) {
        if (this.f9423a == null) {
            this.f9423a = new a();
        }
        this.f9423a.m9939a(d10, d11, d12);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x015a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double[] m9936a(double d10, double d11) throws Throwable {
        double d12;
        char c10;
        char c11;
        double d13;
        double d14;
        double d15;
        long jCurrentTimeMillis;
        Cursor cursor;
        double[] dArr = new double[2];
        if (this.f9424e == null || d10 <= 0.1d || d11 <= 0.1d) {
            d12 = 10000.0d;
            c10 = 0;
            c11 = 1;
            d13 = Double.MAX_VALUE;
        } else {
            String str = String.format(Locale.CHINESE, "%d,%d", Integer.valueOf((int) Math.floor(d10 * 100.0d)), Integer.valueOf((int) Math.floor(100.0d * d11)));
            String str2 = this.f9429k;
            if (str2 == null || !str2.equals(str)) {
                f9422f.lock();
                Cursor cursorRawQuery = null;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = this.f9424e;
                        String str3 = "select * from galdata_new where id = \"" + str + "\";";
                        if (C0069s.m32a(sQLiteDatabase)) {
                            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str3, (String[]) null);
                        } else {
                            try {
                                cursorRawQuery = sQLiteDatabase.rawQuery(str3, null);
                            } catch (Exception unused) {
                                d12 = 10000.0d;
                                d14 = Double.MAX_VALUE;
                                c10 = 0;
                                c11 = 1;
                                if (cursorRawQuery != null) {
                                    try {
                                        cursorRawQuery.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                d13 = d14;
                                f9422f.unlock();
                                if (d > d12) {
                                }
                                if (d13 > d12) {
                                }
                                return dArr;
                            }
                        }
                        try {
                        } catch (Throwable th) {
                            th = th;
                            cursorRawQuery = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception unused3) {
                }
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                double d16 = cursorRawQuery.getDouble(1);
                                try {
                                    d14 = cursorRawQuery.getDouble(2);
                                    try {
                                        int i9 = cursorRawQuery.getInt(3);
                                        if (d16 == 10000.0d) {
                                            d16 = Double.MAX_VALUE;
                                        }
                                        d = d14 > 0.0d ? d14 : Double.MAX_VALUE;
                                        try {
                                            c10 = 0;
                                            c11 = 1;
                                            jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - i9;
                                        } catch (Exception unused4) {
                                            d12 = 10000.0d;
                                            c10 = 0;
                                            c11 = 1;
                                        }
                                    } catch (Exception unused5) {
                                        d12 = 10000.0d;
                                        c10 = 0;
                                        c11 = 1;
                                        d = d16;
                                        if (cursorRawQuery != null) {
                                        }
                                        d13 = d14;
                                        f9422f.unlock();
                                        if (d > d12) {
                                        }
                                        if (d13 > d12) {
                                        }
                                        return dArr;
                                    }
                                } catch (Exception unused6) {
                                    d12 = 10000.0d;
                                    c10 = 0;
                                    c11 = 1;
                                    d14 = Double.MAX_VALUE;
                                }
                                try {
                                    if (this.f9425g || jCurrentTimeMillis <= 604800) {
                                        cursor = cursorRawQuery;
                                        d12 = 10000.0d;
                                        d15 = d16;
                                    } else {
                                        cursor = cursorRawQuery;
                                        d12 = 10000.0d;
                                        d15 = d16;
                                        try {
                                            m9931a(d10, d11, 9.571000099182129d);
                                        } catch (Exception unused7) {
                                            cursorRawQuery = cursor;
                                            d14 = d;
                                            d = d15;
                                            if (cursorRawQuery != null) {
                                            }
                                            d13 = d14;
                                            f9422f.unlock();
                                            if (d > d12) {
                                            }
                                            if (d13 > d12) {
                                            }
                                            return dArr;
                                        }
                                    }
                                    this.f9429k = str;
                                    this.f9430l = d15;
                                    this.f9431m = d;
                                    d13 = d;
                                    d = d15;
                                } catch (Exception unused8) {
                                    d12 = 10000.0d;
                                    d15 = d16;
                                    d14 = d;
                                    d = d15;
                                    if (cursorRawQuery != null) {
                                    }
                                    d13 = d14;
                                    f9422f.unlock();
                                    if (d > d12) {
                                    }
                                    if (d13 > d12) {
                                    }
                                    return dArr;
                                }
                            } else {
                                cursor = cursorRawQuery;
                                d12 = 10000.0d;
                                c10 = 0;
                                c11 = 1;
                                try {
                                    if (!this.f9425g) {
                                        m9931a(d10, d11, 9.571000099182129d);
                                    }
                                    d13 = Double.MAX_VALUE;
                                } catch (Exception unused9) {
                                    cursorRawQuery = cursor;
                                    d14 = Double.MAX_VALUE;
                                    if (cursorRawQuery != null) {
                                    }
                                    d13 = d14;
                                    f9422f.unlock();
                                    if (d > d12) {
                                    }
                                    if (d13 > d12) {
                                    }
                                    return dArr;
                                }
                            }
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Exception unused10) {
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (cursorRawQuery != null) {
                                try {
                                    cursorRawQuery.close();
                                } catch (Exception unused11) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception unused12) {
                        d12 = 10000.0d;
                        c10 = 0;
                        c11 = 1;
                        d14 = Double.MAX_VALUE;
                        if (cursorRawQuery != null) {
                        }
                        d13 = d14;
                        f9422f.unlock();
                        if (d > d12) {
                        }
                        if (d13 > d12) {
                        }
                        return dArr;
                    }
                    f9422f.unlock();
                }
            } else {
                d = this.f9430l;
                d13 = this.f9431m;
                d12 = 10000.0d;
                c10 = 0;
                c11 = 1;
            }
        }
        if (d > d12) {
            dArr[c10] = d12;
        } else {
            dArr[c10] = d;
        }
        if (d13 > d12) {
            dArr[c11] = d12;
        } else {
            dArr[c11] = d13;
        }
        return dArr;
    }
}
