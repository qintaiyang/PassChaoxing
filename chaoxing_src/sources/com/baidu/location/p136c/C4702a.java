package com.baidu.location.p136c;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import androidx.activity.C0264s;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.p135b.C4698w;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4806i;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;
import p921rh.C39569b;

@NBSInstrumented
/* renamed from: com.baidu.location.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4702a {

    /* renamed from: c */
    private static C4702a f11147c;

    /* renamed from: b */
    private static Object f11146b = new Object();

    /* renamed from: d */
    private static final String f11148d = C4806i.m13899g() + "/gal.db";

    /* renamed from: f */
    private static Lock f11149f = new ReentrantLock();

    /* renamed from: e */
    private SQLiteDatabase f11151e = null;

    /* renamed from: g */
    private boolean f11152g = false;

    /* renamed from: a */
    a f11150a = null;

    /* renamed from: h */
    private Map<String, Integer> f11153h = new HashMap();

    /* renamed from: i */
    private String f11154i = null;

    /* renamed from: j */
    private int f11155j = -1;

    /* renamed from: k */
    private String f11156k = null;

    /* renamed from: l */
    private double f11157l = Double.MAX_VALUE;

    /* renamed from: m */
    private double f11158m = Double.MAX_VALUE;

    @NBSInstrumented
    /* renamed from: com.baidu.location.c.a$a */
    public class a extends AbstractC4804g {

        /* renamed from: a */
        int f11159a;

        /* renamed from: b */
        int f11160b;

        /* renamed from: c */
        int f11161c;

        /* renamed from: d */
        int f11162d;

        /* renamed from: e */
        double f11163e;

        /* renamed from: a */
        public void m13220a(double d11, double d12, double d13) {
            if (C4702a.this.f11152g) {
                return;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(d11, d12, "gcj2wgs");
            this.f11159a = (int) Math.floor(dArrCoorEncrypt[0] * 100.0d);
            this.f11160b = (int) Math.floor(dArrCoorEncrypt[1] * 100.0d);
            this.f11161c = (int) Math.floor(d11 * 100.0d);
            this.f11162d = (int) Math.floor(d12 * 100.0d);
            this.f11163e = d13;
            C4702a.this.f11152g = true;
            if (C4806i.m13885b()) {
                return;
            }
            ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
            if (executorServiceM13171c != null) {
                m13859a(executorServiceM13171c, "https://loc.map.baidu.com/gpsz");
            } else {
                m13863e("https://loc.map.baidu.com/gpsz");
            }
        }

        public a() {
            this.f11769dR = new HashMap();
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x0177  */
        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo12653a(boolean z11) throws NumberFormatException {
            JSONObject jSONObject;
            char c11;
            JSONObject jSONObject2;
            Integer numValueOf;
            int iUpdate;
            int i11;
            String str;
            String str2 = Constants.COLON_SEPARATOR;
            Double dValueOf = Double.valueOf(10000.0d);
            if (z11 && this.f11767dP != null) {
                C4702a.f11149f.lock();
                try {
                    jSONObject = new JSONObject(this.f11767dP);
                } catch (Exception unused) {
                }
                if (jSONObject.has("height")) {
                    String string = jSONObject.getString("height");
                    if (string.contains(",")) {
                        String[] strArrSplit = string.trim().split(",");
                        int length = strArrSplit.length;
                        c11 = 0;
                        try {
                            int iSqrt = (int) Math.sqrt(length);
                            if (iSqrt * iSqrt == length) {
                                int i12 = iSqrt - 1;
                                int i13 = this.f11161c - (i12 / 2);
                                int i14 = this.f11162d - (i12 / 2);
                                int i15 = 0;
                                while (i15 < iSqrt) {
                                    int i16 = 0;
                                    while (i16 < iSqrt) {
                                        String[] strArr = strArrSplit;
                                        ContentValues contentValues = new ContentValues();
                                        int i17 = (i15 * iSqrt) + i16;
                                        int i18 = iSqrt;
                                        int i19 = i13;
                                        if (strArr[i17].contains(ExifInterface.LONGITUDE_EAST)) {
                                            contentValues.put("aldata", dValueOf);
                                            contentValues.put("sigma", dValueOf);
                                            str = str2;
                                            i11 = i15;
                                        } else {
                                            i11 = i15;
                                            if (strArr[i17].contains(str2)) {
                                                String[] strArrSplit2 = strArr[i17].split(str2);
                                                str = str2;
                                                if (strArrSplit2.length == 2) {
                                                    contentValues.put("aldata", Double.valueOf(strArrSplit2[0]));
                                                    contentValues.put("sigma", strArrSplit2[1]);
                                                } else {
                                                    contentValues.put("aldata", dValueOf);
                                                    contentValues.put("sigma", dValueOf);
                                                }
                                            } else {
                                                contentValues.put("aldata", Double.valueOf(strArr[i17]));
                                                contentValues.put("sigma", dValueOf);
                                                str = str2;
                                            }
                                        }
                                        contentValues.put(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                        Double d11 = dValueOf;
                                        String str3 = String.format(Locale.CHINESE, "%d,%d", Integer.valueOf(i19 + i16), Integer.valueOf(i14 + i11));
                                        try {
                                            SQLiteDatabase sQLiteDatabase = C4702a.this.f11151e;
                                            String str4 = "id = \"" + str3 + "\"";
                                            if ((!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update("galdata_new", contentValues, str4, null) : NBSSQLiteInstrumentation.update(sQLiteDatabase, "galdata_new", contentValues, str4, null)) <= 0) {
                                                contentValues.put("id", str3);
                                                SQLiteDatabase sQLiteDatabase2 = C4702a.this.f11151e;
                                                if (C0264s.m968a(sQLiteDatabase2)) {
                                                    NBSSQLiteInstrumentation.insert(sQLiteDatabase2, "galdata_new", null, contentValues);
                                                } else {
                                                    sQLiteDatabase2.insert("galdata_new", null, contentValues);
                                                }
                                            }
                                        } catch (Exception unused2) {
                                        }
                                        i16++;
                                        strArrSplit = strArr;
                                        str2 = str;
                                        iSqrt = i18;
                                        i15 = i11;
                                        i13 = i19;
                                        dValueOf = d11;
                                    }
                                    i15++;
                                }
                            }
                            jSONObject2 = jSONObject;
                        } catch (Exception unused3) {
                        }
                    } else {
                        c11 = 0;
                        jSONObject2 = jSONObject;
                    }
                    if (jSONObject2.has(C39569b.a.f143600m)) {
                        String string2 = jSONObject2.getString(C39569b.a.f143600m);
                        if (string2.contains(",")) {
                            String[] strArrSplit3 = string2.trim().split(",");
                            int length2 = strArrSplit3.length;
                            int iSqrt2 = (int) Math.sqrt(length2);
                            if (iSqrt2 * iSqrt2 == length2) {
                                int i21 = iSqrt2 - 1;
                                int i22 = this.f11161c - (i21 / 2);
                                int i23 = this.f11162d - (i21 / 2);
                                for (int i24 = 0; i24 < iSqrt2; i24++) {
                                    int i25 = 0;
                                    while (i25 < iSqrt2) {
                                        ContentValues contentValues2 = new ContentValues();
                                        int i26 = (i24 * iSqrt2) + i25;
                                        if (strArrSplit3[i26].contains(ExifInterface.LONGITUDE_EAST)) {
                                            numValueOf = -1;
                                        } else {
                                            numValueOf = Integer.valueOf(strArrSplit3[i26]);
                                            numValueOf.intValue();
                                        }
                                        contentValues2.put("state", numValueOf);
                                        Locale locale = Locale.CHINESE;
                                        Integer numValueOf2 = Integer.valueOf(i22 + i25);
                                        Integer numValueOf3 = Integer.valueOf(i23 + i24);
                                        String[] strArr2 = strArrSplit3;
                                        int i27 = i22;
                                        Object[] objArr = new Object[2];
                                        objArr[c11] = numValueOf2;
                                        objArr[1] = numValueOf3;
                                        String str5 = String.format(locale, "%d,%d", objArr);
                                        try {
                                            SQLiteDatabase sQLiteDatabase3 = C4702a.this.f11151e;
                                            String str6 = "id = \"" + str5 + "\"";
                                            if (C0264s.m968a(sQLiteDatabase3)) {
                                                iUpdate = NBSSQLiteInstrumentation.update(sQLiteDatabase3, "locStateData", contentValues2, str6, null);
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
                                            SQLiteDatabase sQLiteDatabase4 = C4702a.this.f11151e;
                                            if (C0264s.m968a(sQLiteDatabase4)) {
                                                NBSSQLiteInstrumentation.insert(sQLiteDatabase4, "locStateData", null, contentValues2);
                                            } else {
                                                sQLiteDatabase4.insert("locStateData", null, contentValues2);
                                            }
                                        }
                                        i25++;
                                        strArrSplit3 = strArr2;
                                        i22 = i27;
                                    }
                                }
                            }
                        }
                    }
                    C4702a.f11149f.unlock();
                }
            }
            Map<String, Object> map = this.f11769dR;
            if (map != null) {
                map.clear();
            }
            C4702a.this.f11152g = false;
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            Map<String, Object> map;
            String str;
            this.f11765dN = "https://loc.map.baidu.com/gpsz";
            String str2 = String.format(Locale.CHINESE, "&is_vdr=1&x=%d&y=%d%s", Integer.valueOf(this.f11159a), Integer.valueOf(this.f11160b), C4797b.m13822a().m13831d());
            String strEncode = Jni.encode(str2);
            if (strEncode.contains("err!")) {
                try {
                    strEncode = new String(Base64.encode(str2.getBytes(), 0), "UTF-8");
                } catch (Exception unused) {
                    strEncode = "err2!";
                }
                map = this.f11769dR;
                str = "gpszb";
            } else {
                map = this.f11769dR;
                str = "gpsz";
            }
            map.put(str, strEncode);
        }
    }

    /* renamed from: a */
    public int m13216a(BDLocation bDLocation) {
        double altitude;
        float radius;
        if (bDLocation != null) {
            radius = bDLocation.getRadius();
            altitude = bDLocation.getAltitude();
        } else {
            altitude = 0.0d;
            radius = 0.0f;
        }
        if (this.f11151e != null && radius > 0.0f && altitude > 0.0d && bDLocation != null) {
            double d11 = m13217a(bDLocation.getLongitude(), bDLocation.getLatitude())[0];
            if (d11 != Double.MAX_VALUE) {
                double gpsSwiftRadius = Jni.getGpsSwiftRadius(radius, altitude, d11);
                if (gpsSwiftRadius > 50.0d) {
                    return 3;
                }
                return gpsSwiftRadius > 20.0d ? 2 : 1;
            }
        }
        return 0;
    }

    /* renamed from: b */
    public void m13218b() {
        SQLiteDatabase sQLiteDatabase;
        try {
            File file = new File(f11148d);
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.f11151e = sQLiteDatabaseOpenOrCreateDatabase;
                Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseOpenOrCreateDatabase) ? sQLiteDatabaseOpenOrCreateDatabase.rawQuery("SELECT count(*) FROM sqlite_master WHERE type='table' AND name='galdata'", null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseOpenOrCreateDatabase, "SELECT count(*) FROM sqlite_master WHERE type='table' AND name='galdata'", null);
                if (cursorRawQuery.moveToFirst()) {
                    if (cursorRawQuery.getInt(0) == 0) {
                        SQLiteDatabase sQLiteDatabase2 = this.f11151e;
                        if (C0264s.m968a(sQLiteDatabase2)) {
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, "CREATE TABLE IF NOT EXISTS galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                        } else {
                            sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                        }
                        sQLiteDatabase = this.f11151e;
                        if (C0264s.m968a(sQLiteDatabase)) {
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS locStateData(id CHAR(40) PRIMARY KEY,state INT);");
                        } else {
                            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS locStateData(id CHAR(40) PRIMARY KEY,state INT);");
                        }
                    } else {
                        SQLiteDatabase sQLiteDatabase3 = this.f11151e;
                        if (C0264s.m968a(sQLiteDatabase3)) {
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase3, "DROP TABLE galdata");
                        } else {
                            sQLiteDatabase3.execSQL("DROP TABLE galdata");
                        }
                        SQLiteDatabase sQLiteDatabase4 = this.f11151e;
                        if (C0264s.m968a(sQLiteDatabase4)) {
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase4, "CREATE TABLE galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                        } else {
                            sQLiteDatabase4.execSQL("CREATE TABLE galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                        }
                        sQLiteDatabase = this.f11151e;
                        if (!C0264s.m968a(sQLiteDatabase)) {
                            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS locStateData(id CHAR(40) PRIMARY KEY,state INT);");
                        }
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS locStateData(id CHAR(40) PRIMARY KEY,state INT);");
                    }
                }
                this.f11151e.setVersion(1);
                cursorRawQuery.close();
            }
        } catch (Exception unused) {
            this.f11151e = null;
        }
    }

    /* renamed from: c */
    public void m13219c() {
        SQLiteDatabase sQLiteDatabase = this.f11151e;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            } finally {
                this.f11151e = null;
            }
        }
    }

    /* renamed from: a */
    public static C4702a m13211a() {
        C4702a c4702a;
        synchronized (f11146b) {
            try {
                if (f11147c == null) {
                    f11147c = new C4702a();
                }
                c4702a = f11147c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4702a;
    }

    /* renamed from: a */
    private void m13212a(double d11, double d12, double d13) {
        if (this.f11150a == null) {
            this.f11150a = new a();
        }
        this.f11150a.m13220a(d11, d12, d13);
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
    public double[] m13217a(double d11, double d12) throws Throwable {
        double d13;
        char c11;
        char c12;
        double d14;
        double d15;
        double d16;
        long jCurrentTimeMillis;
        Cursor cursor;
        double[] dArr = new double[2];
        if (this.f11151e == null || d11 <= 0.1d || d12 <= 0.1d) {
            d13 = 10000.0d;
            c11 = 0;
            c12 = 1;
            d14 = Double.MAX_VALUE;
        } else {
            String str = String.format(Locale.CHINESE, "%d,%d", Integer.valueOf((int) Math.floor(d11 * 100.0d)), Integer.valueOf((int) Math.floor(100.0d * d12)));
            String str2 = this.f11156k;
            if (str2 == null || !str2.equals(str)) {
                f11149f.lock();
                Cursor cursorRawQuery = null;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = this.f11151e;
                        String str3 = "select * from galdata_new where id = \"" + str + "\";";
                        if (C0264s.m968a(sQLiteDatabase)) {
                            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str3, null);
                        } else {
                            try {
                                cursorRawQuery = sQLiteDatabase.rawQuery(str3, null);
                            } catch (Exception unused) {
                                d13 = 10000.0d;
                                d15 = Double.MAX_VALUE;
                                c11 = 0;
                                c12 = 1;
                                if (cursorRawQuery != null) {
                                    try {
                                        cursorRawQuery.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                d14 = d15;
                                f11149f.unlock();
                                if (d > d13) {
                                }
                                if (d14 > d13) {
                                }
                                return dArr;
                            }
                        }
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                            cursorRawQuery = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception unused3) {
                }
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                double d17 = cursorRawQuery.getDouble(1);
                                try {
                                    d15 = cursorRawQuery.getDouble(2);
                                    try {
                                        int i11 = cursorRawQuery.getInt(3);
                                        if (d17 == 10000.0d) {
                                            d17 = Double.MAX_VALUE;
                                        }
                                        d = d15 > 0.0d ? d15 : Double.MAX_VALUE;
                                        try {
                                            c11 = 0;
                                            c12 = 1;
                                            jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - i11;
                                        } catch (Exception unused4) {
                                            d13 = 10000.0d;
                                            c11 = 0;
                                            c12 = 1;
                                        }
                                    } catch (Exception unused5) {
                                        d13 = 10000.0d;
                                        c11 = 0;
                                        c12 = 1;
                                        d = d17;
                                        if (cursorRawQuery != null) {
                                        }
                                        d14 = d15;
                                        f11149f.unlock();
                                        if (d > d13) {
                                        }
                                        if (d14 > d13) {
                                        }
                                        return dArr;
                                    }
                                } catch (Exception unused6) {
                                    d13 = 10000.0d;
                                    c11 = 0;
                                    c12 = 1;
                                    d15 = Double.MAX_VALUE;
                                }
                                try {
                                    if (this.f11152g || jCurrentTimeMillis <= 604800) {
                                        cursor = cursorRawQuery;
                                        d13 = 10000.0d;
                                        d16 = d17;
                                    } else {
                                        cursor = cursorRawQuery;
                                        d13 = 10000.0d;
                                        d16 = d17;
                                        try {
                                            m13212a(d11, d12, 9.571000099182129d);
                                        } catch (Exception unused7) {
                                            cursorRawQuery = cursor;
                                            d15 = d;
                                            d = d16;
                                            if (cursorRawQuery != null) {
                                            }
                                            d14 = d15;
                                            f11149f.unlock();
                                            if (d > d13) {
                                            }
                                            if (d14 > d13) {
                                            }
                                            return dArr;
                                        }
                                    }
                                    this.f11156k = str;
                                    this.f11157l = d16;
                                    this.f11158m = d;
                                    d14 = d;
                                    d = d16;
                                } catch (Exception unused8) {
                                    d13 = 10000.0d;
                                    d16 = d17;
                                    d15 = d;
                                    d = d16;
                                    if (cursorRawQuery != null) {
                                    }
                                    d14 = d15;
                                    f11149f.unlock();
                                    if (d > d13) {
                                    }
                                    if (d14 > d13) {
                                    }
                                    return dArr;
                                }
                            } else {
                                cursor = cursorRawQuery;
                                d13 = 10000.0d;
                                c11 = 0;
                                c12 = 1;
                                try {
                                    if (!this.f11152g) {
                                        m13212a(d11, d12, 9.571000099182129d);
                                    }
                                    d14 = Double.MAX_VALUE;
                                } catch (Exception unused9) {
                                    cursorRawQuery = cursor;
                                    d15 = Double.MAX_VALUE;
                                    if (cursorRawQuery != null) {
                                    }
                                    d14 = d15;
                                    f11149f.unlock();
                                    if (d > d13) {
                                    }
                                    if (d14 > d13) {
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
                        } catch (Throwable th4) {
                            th = th4;
                            if (cursorRawQuery != null) {
                                try {
                                    cursorRawQuery.close();
                                } catch (Exception unused11) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception unused12) {
                        d13 = 10000.0d;
                        c11 = 0;
                        c12 = 1;
                        d15 = Double.MAX_VALUE;
                        if (cursorRawQuery != null) {
                        }
                        d14 = d15;
                        f11149f.unlock();
                        if (d > d13) {
                        }
                        if (d14 > d13) {
                        }
                        return dArr;
                    }
                    f11149f.unlock();
                }
            } else {
                d = this.f11157l;
                d14 = this.f11158m;
                d13 = 10000.0d;
                c11 = 0;
                c12 = 1;
            }
        }
        if (d > d13) {
            dArr[c11] = d13;
        } else {
            dArr[c11] = d;
        }
        if (d14 > d13) {
            dArr[c12] = d13;
        } else {
            dArr[c12] = d14;
        }
        return dArr;
    }
}
