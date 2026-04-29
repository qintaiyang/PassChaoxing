package com.baidu.location.p138e;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.net.wifi.ScanResult;
import android.os.AsyncTask;
import android.os.Handler;
import androidx.activity.C0264s;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.p135b.C4673b;
import com.baidu.location.p135b.C4690o;
import com.baidu.location.p139f.C4717a;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p139f.C4776k;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4805h;
import com.baidu.location.p143h.C4806i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.ccg.C30869a;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

@NBSInstrumented
/* renamed from: com.baidu.location.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4709a {

    /* renamed from: b */
    private static C4709a f11235b;

    /* renamed from: l */
    private static final String f11236l = C4805h.f11797a;

    /* renamed from: m */
    private static final String f11237m = C4805h.f11797a + "/ls.db";

    /* renamed from: c */
    private String f11239c = null;

    /* renamed from: d */
    private boolean f11240d = false;

    /* renamed from: e */
    private boolean f11241e = false;

    /* renamed from: f */
    private double f11242f = 0.0d;

    /* renamed from: g */
    private double f11243g = 0.0d;

    /* renamed from: h */
    private double f11244h = 0.0d;

    /* renamed from: i */
    private double f11245i = 0.0d;

    /* renamed from: j */
    private double f11246j = 0.0d;

    /* renamed from: k */
    private volatile boolean f11247k = false;

    /* renamed from: n */
    private Handler f11248n = null;

    /* renamed from: a */
    public boolean f11238a = false;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m13300b(boolean z11) {
        double d11;
        double d12;
        double d13;
        boolean z12;
        boolean z13;
        if (this.f11241e) {
            d11 = this.f11245i;
            d12 = this.f11246j;
            d13 = 246.4d;
        } else {
            if (!this.f11240d) {
                d11 = 0.0d;
                d12 = 0.0d;
                d13 = 0.0d;
                z12 = false;
                z13 = false;
                if (z12) {
                    if (z11) {
                        return "{\"result\":{\"time\":\"" + C4806i.m13869a() + "\",\"error\":\"67\"}}";
                    }
                    return "{\"result\":{\"time\":\"" + C4806i.m13869a() + "\",\"error\":\"63\"}}";
                }
                if (z11) {
                    return String.format(Locale.CHINA, "{\"result\":{\"time\":\"" + C4806i.m13869a() + "\",\"error\":\"66\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%f\",\"isCellChanged\":\"%b\"}}", Double.valueOf(d11), Double.valueOf(d12), Double.valueOf(d13), Boolean.TRUE);
                }
                return String.format(Locale.CHINA, "{\"result\":{\"time\":\"" + C4806i.m13869a() + "\",\"error\":\"66\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%f\",\"isCellChanged\":\"%b\"}}", Double.valueOf(d11), Double.valueOf(d12), Double.valueOf(d13), Boolean.valueOf(z13));
            }
            d11 = this.f11243g;
            d12 = this.f11244h;
            d13 = this.f11242f;
        }
        z12 = true;
        z13 = true;
        if (z12) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m13302e() {
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(f11237m, (SQLiteDatabase.CursorFactory) null);
        } catch (Exception unused) {
            sQLiteDatabaseOpenOrCreateDatabase = null;
        }
        if (sQLiteDatabaseOpenOrCreateDatabase == null) {
            return;
        }
        try {
            long jQueryNumEntries = DatabaseUtils.queryNumEntries(sQLiteDatabaseOpenOrCreateDatabase, "wof");
            long jQueryNumEntries2 = DatabaseUtils.queryNumEntries(sQLiteDatabaseOpenOrCreateDatabase, "bdcltb09");
            boolean z11 = jQueryNumEntries > 10000;
            boolean z12 = jQueryNumEntries2 > 10000;
            sQLiteDatabaseOpenOrCreateDatabase.close();
            if (z11 || z12) {
                new a().execute(Boolean.valueOf(z11), Boolean.valueOf(z12));
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: a */
    public BDLocation m13303a(String str, List<ScanResult> list, boolean z11) {
        if (!this.f11238a) {
            return new BDLocation("{\"result\":{\"time\":\"" + C4806i.m13869a() + "\",\"error\":\"67\"}}");
        }
        String str2 = "{\"result\":{\"time\":\"" + C4806i.m13869a() + "\",\"error\":\"67\"}}";
        try {
            m13297a(str, list);
            String strM13300b = m13300b(true);
            if (strM13300b != null) {
                str2 = strM13300b;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return new BDLocation(str2);
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.e.a$a */
    public class a extends AsyncTask<Boolean, Void, Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private a() {
        }

        /* renamed from: a */
        public Boolean m13308a(Boolean... boolArr) {
            if (boolArr.length != 4) {
                return Boolean.FALSE;
            }
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
            try {
                sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(C4709a.f11237m, (SQLiteDatabase.CursorFactory) null);
            } catch (Exception unused) {
            }
            if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                return Boolean.FALSE;
            }
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() >> 28);
            try {
                sQLiteDatabaseOpenOrCreateDatabase.beginTransaction();
                if (boolArr[0].booleanValue()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("delete from wof where ac < ");
                    sb2.append(iCurrentTimeMillis - 35);
                    try {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, sb2.toString());
                    } catch (Exception unused2) {
                    }
                }
                if (boolArr[1].booleanValue()) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("delete from bdcltb09 where ac is NULL or ac < ");
                    sb3.append(iCurrentTimeMillis - 130);
                    try {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, sb3.toString());
                    } catch (Exception unused3) {
                    }
                }
                sQLiteDatabaseOpenOrCreateDatabase.setTransactionSuccessful();
                sQLiteDatabaseOpenOrCreateDatabase.endTransaction();
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Exception unused4) {
            }
            return Boolean.TRUE;
        }

        @Override // android.os.AsyncTask
        public /* synthetic */ Boolean doInBackground(Boolean[] boolArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM13308a = m13308a(boolArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM13308a;
        }
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.e.a$b */
    public class b extends AsyncTask<Object, Void, Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private b() {
        }

        /* renamed from: a */
        public Boolean m13309a(Object... objArr) {
            if (objArr.length != 4) {
                C4709a.this.f11247k = false;
                return Boolean.FALSE;
            }
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
            try {
                sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(C4709a.f11237m, (SQLiteDatabase.CursorFactory) null);
            } catch (Exception unused) {
            }
            if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                C4709a.this.f11247k = false;
                return Boolean.FALSE;
            }
            try {
                sQLiteDatabaseOpenOrCreateDatabase.beginTransaction();
                C4709a.this.m13296a((String) objArr[0], (C4717a) objArr[1], sQLiteDatabaseOpenOrCreateDatabase);
                C4709a.this.m13294a((C4776k) objArr[2], (BDLocation) objArr[3], sQLiteDatabaseOpenOrCreateDatabase);
                sQLiteDatabaseOpenOrCreateDatabase.setTransactionSuccessful();
                sQLiteDatabaseOpenOrCreateDatabase.endTransaction();
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Exception unused2) {
            }
            C4709a.this.f11247k = false;
            return Boolean.TRUE;
        }

        @Override // android.os.AsyncTask
        public /* synthetic */ Boolean doInBackground(Object[] objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM13309a = m13309a(objArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM13309a;
        }
    }

    /* renamed from: a */
    public BDLocation m13304a(boolean z11) {
        if (!this.f11238a) {
            return new BDLocation("{\"result\":{\"time\":\"" + C4806i.m13869a() + "\",\"error\":\"67\"}}");
        }
        C4717a c4717aM13734f = C4768f.m13694a().m13734f();
        String strM13731d = (c4717aM13734f == null || !c4717aM13734f.m13487e()) ? null : C4768f.m13694a().m13731d(c4717aM13734f);
        C4776k c4776kM13749u = C4768f.m13694a().m13749u();
        BDLocation bDLocationM13303a = c4776kM13749u != null ? m13303a(strM13731d, c4776kM13749u.f11639a, true) : null;
        if (bDLocationM13303a != null && bDLocationM13303a.getLocType() == 66) {
            StringBuffer stringBuffer = new StringBuffer(1024);
            stringBuffer.append(String.format(Locale.CHINA, "&ofl=%f|%f|%f", Double.valueOf(bDLocationM13303a.getLatitude()), Double.valueOf(bDLocationM13303a.getLongitude()), Float.valueOf(bDLocationM13303a.getRadius())));
            if (c4776kM13749u != null && c4776kM13749u.m13783a() > 0) {
                stringBuffer.append("&wf=");
                stringBuffer.append(C4768f.m13694a().m13713a(15, c4776kM13749u));
            }
            if (c4717aM13734f != null) {
                stringBuffer.append(C4768f.m13694a().m13724b(c4717aM13734f));
            }
            stringBuffer.append("&uptype=oldoff");
            stringBuffer.append(C4806i.m13898f(ServiceC4716f.getServiceContext()));
            stringBuffer.append(C4797b.m13822a().m13824a(false));
            stringBuffer.append(C4673b.m12860a().m12878d());
        }
        return bDLocationM13303a;
    }

    /* renamed from: b */
    public void m13306b() {
        try {
            File file = new File(f11236l);
            File file2 = new File(f11237m);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (!file2.exists()) {
                file2.createNewFile();
            }
            if (file2.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file2, (SQLiteDatabase.CursorFactory) null);
                if (C0264s.m968a(sQLiteDatabaseOpenOrCreateDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "CREATE TABLE IF NOT EXISTS bdcltb09(id CHAR(40) PRIMARY KEY,time DOUBLE,tag DOUBLE, type DOUBLE , ac INT);");
                } else {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS bdcltb09(id CHAR(40) PRIMARY KEY,time DOUBLE,tag DOUBLE, type DOUBLE , ac INT);");
                }
                if (C0264s.m968a(sQLiteDatabaseOpenOrCreateDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "CREATE TABLE IF NOT EXISTS wof(id CHAR(15) PRIMARY KEY,mktime DOUBLE,time DOUBLE, ac INT, bc INT, cc INT);");
                } else {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS wof(id CHAR(15) PRIMARY KEY,mktime DOUBLE,time DOUBLE, ac INT, bc INT, cc INT);");
                }
                sQLiteDatabaseOpenOrCreateDatabase.setVersion(1);
                sQLiteDatabaseOpenOrCreateDatabase.close();
            }
            this.f11238a = true;
        } catch (Throwable unused) {
            this.f11238a = false;
        }
    }

    /* renamed from: c */
    public void m13307c() {
        if (this.f11248n == null) {
            this.f11248n = new Handler();
        }
        this.f11248n.postDelayed(new Runnable() { // from class: com.baidu.location.e.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ServiceC4716f.isServing) {
                    C4709a.this.m13302e();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 3000L);
    }

    private C4709a() {
        m13306b();
    }

    /* renamed from: a */
    public static synchronized C4709a m13290a() {
        try {
            if (f11235b == null) {
                f11235b = new C4709a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f11235b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c5  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m13294a(C4776k c4776k, BDLocation bDLocation, SQLiteDatabase sQLiteDatabase) {
        Iterator<ScanResult> it;
        Cursor cursorRawQuery;
        char c11;
        int i11;
        double d11;
        int i12;
        double d12;
        double d13;
        boolean z11;
        SQLiteDatabase sQLiteDatabase2 = sQLiteDatabase;
        int i13 = 1;
        if (bDLocation == null || bDLocation.getLocType() != 161) {
            return;
        }
        if (("wf".equals(bDLocation.getNetworkLocationType()) || bDLocation.getRadius() < 300.0f) && c4776k.f11639a != null) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() >> 28);
            System.currentTimeMillis();
            Iterator<ScanResult> it2 = c4776k.f11639a.iterator();
            int i14 = 0;
            while (it2.hasNext()) {
                ScanResult next = it2.next();
                if (next.level != 0) {
                    i14++;
                    if (i14 > 6) {
                        return;
                    }
                    ContentValues contentValues = new ContentValues();
                    String strEncode2 = Jni.encode2(next.BSSID.replace(Constants.COLON_SEPARATOR, ""));
                    try {
                        String[] strArr = {strEncode2};
                        if (C0264s.m968a(sQLiteDatabase2)) {
                            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase2, "select * from wof where id = ?", strArr);
                        } else {
                            try {
                                cursorRawQuery = sQLiteDatabase2.rawQuery("select * from wof where id = ?", strArr);
                            } catch (Exception unused) {
                                it = it2;
                            }
                        }
                    } catch (Exception unused2) {
                        it = it2;
                    }
                    if (cursorRawQuery != null) {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                double d14 = cursorRawQuery.getDouble(i13) - 113.2349d;
                                c11 = 0;
                                try {
                                    double d15 = cursorRawQuery.getDouble(2) - 432.1238d;
                                    i11 = cursorRawQuery.getInt(4);
                                    d11 = 432.1238d;
                                    i12 = cursorRawQuery.getInt(5);
                                    d12 = d14;
                                    d13 = d15;
                                    z11 = true;
                                } catch (Exception unused3) {
                                    it = it2;
                                    it2 = it;
                                    i13 = 1;
                                }
                            } else {
                                d11 = 432.1238d;
                                c11 = 0;
                                d13 = 0.0d;
                                d12 = 0.0d;
                                i11 = 0;
                                i12 = 0;
                                z11 = false;
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                        } catch (Exception unused4) {
                        }
                        if (z11) {
                            if (i12 != 0) {
                                it = it2;
                                try {
                                    float[] fArr = new float[1];
                                    Location.distanceBetween(d13, d12, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
                                    if (fArr[c11] > 1500.0f) {
                                        int i15 = i12 + 1;
                                        if (i15 <= 10 || i15 <= i11 * 3) {
                                            contentValues.put(C30869a.f118750a, Integer.valueOf(i15));
                                        } else {
                                            contentValues.put("mktime", Double.valueOf(bDLocation.getLongitude() + 113.2349d));
                                            contentValues.put("time", Double.valueOf(bDLocation.getLatitude() + d11));
                                            contentValues.put("bc", (Integer) 1);
                                            contentValues.put(C30869a.f118750a, (Integer) 1);
                                            contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                                        }
                                    } else {
                                        double d16 = i11;
                                        int i16 = i11 + 1;
                                        double d17 = i16;
                                        double longitude = ((d12 * d16) + bDLocation.getLongitude()) / d17;
                                        try {
                                            double latitude = ((d13 * d16) + bDLocation.getLatitude()) / d17;
                                            contentValues.put("mktime", Double.valueOf(longitude + 113.2349d));
                                            contentValues.put("time", Double.valueOf(latitude + d11));
                                            contentValues.put("bc", Integer.valueOf(i16));
                                            contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                                        } catch (Exception unused5) {
                                            sQLiteDatabase2 = sQLiteDatabase;
                                            it2 = it;
                                            i13 = 1;
                                        }
                                    }
                                    String str = "id = \"" + strEncode2 + "\"";
                                    if (C0264s.m968a(sQLiteDatabase)) {
                                        sQLiteDatabase2 = sQLiteDatabase;
                                        NBSSQLiteInstrumentation.update(sQLiteDatabase2, "wof", contentValues, str, null);
                                    } else {
                                        sQLiteDatabase2 = sQLiteDatabase;
                                        sQLiteDatabase2.update("wof", contentValues, str, null);
                                    }
                                } catch (Exception unused6) {
                                }
                            }
                            it2 = it;
                            i13 = 1;
                        } else {
                            contentValues.put("mktime", Double.valueOf(bDLocation.getLongitude() + 113.2349d));
                            contentValues.put("time", Double.valueOf(bDLocation.getLatitude() + d11));
                            contentValues.put("bc", (Integer) 1);
                            contentValues.put(C30869a.f118750a, (Integer) 1);
                            contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                            contentValues.put("id", strEncode2);
                            if (C0264s.m968a(sQLiteDatabase2)) {
                                NBSSQLiteInstrumentation.insert(sQLiteDatabase2, "wof", null, contentValues);
                            } else {
                                sQLiteDatabase2.insert("wof", null, contentValues);
                            }
                        }
                        it = it2;
                        it2 = it;
                        i13 = 1;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m13295a(String str, SQLiteDatabase sQLiteDatabase) {
        if (str == null || str.equals(this.f11239c)) {
            return;
        }
        this.f11240d = false;
        Cursor cursorRawQuery = null;
        try {
            try {
                String[] strArr = {str};
                cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery("select * from bdcltb09 where id = ?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "select * from bdcltb09 where id = ?", strArr);
                this.f11239c = str;
                if (cursorRawQuery.moveToFirst()) {
                    this.f11243g = cursorRawQuery.getDouble(1) - 1235.4323d;
                    this.f11242f = cursorRawQuery.getDouble(2) - 4326.0d;
                    this.f11244h = cursorRawQuery.getDouble(3) - 2367.3217d;
                    this.f11240d = true;
                }
                cursorRawQuery.close();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused3) {
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m13296a(String str, C4717a c4717a, SQLiteDatabase sQLiteDatabase) throws NumberFormatException {
        double d11;
        float f11;
        if (!c4717a.m13484b() || !C4690o.m13074c().m13101i()) {
            return;
        }
        System.currentTimeMillis();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() >> 28);
        String strM13731d = C4768f.m13694a().m13731d(c4717a);
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i11 = Integer.parseInt(jSONObject.getJSONObject("result").getString("error"));
            boolean z11 = true;
            double d12 = 0.0d;
            if (i11 == 161) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("content");
                if (jSONObject2.has("clf")) {
                    String string = jSONObject2.getString("clf");
                    if (string.equals("0")) {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("point");
                        d12 = Double.parseDouble(jSONObject3.getString("x"));
                        d11 = Double.parseDouble(jSONObject3.getString("y"));
                        f11 = Float.parseFloat(jSONObject2.getString("radius"));
                        z11 = false;
                    } else {
                        String[] strArrSplit = string.split("\\|");
                        d12 = Double.parseDouble(strArrSplit[0]);
                        double d13 = Double.parseDouble(strArrSplit[1]);
                        f11 = Float.parseFloat(strArrSplit[2]);
                        z11 = false;
                        d11 = d13;
                    }
                }
                if (z11) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("time", Double.valueOf(d12 + 1235.4323d));
                    contentValues.put("tag", Float.valueOf(f11 + 4326.0f));
                    contentValues.put("type", Double.valueOf(d11 + 2367.3217d));
                    contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                    String str2 = "id = \"" + strM13731d + "\"";
                    if ((!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update("bdcltb09", contentValues, str2, null) : NBSSQLiteInstrumentation.update(sQLiteDatabase, "bdcltb09", contentValues, str2, null)) <= 0) {
                        contentValues.put("id", strM13731d);
                        if (!C0264s.m968a(sQLiteDatabase)) {
                            sQLiteDatabase.insert("bdcltb09", null, contentValues);
                            return;
                        } else {
                            NBSSQLiteInstrumentation.insert(sQLiteDatabase, "bdcltb09", null, contentValues);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (i11 == 167) {
                String str3 = "id = \"" + strM13731d + "\"";
                if (!C0264s.m968a(sQLiteDatabase)) {
                    sQLiteDatabase.delete("bdcltb09", str3, null);
                    return;
                } else {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabase, "bdcltb09", str3, null);
                    return;
                }
            }
            d11 = 0.0d;
            f11 = 0.0f;
            if (z11) {
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m13305a(String str, C4717a c4717a, C4776k c4776k, BDLocation bDLocation) {
        if (this.f11238a) {
            boolean z11 = (c4717a.m13484b() && C4690o.m13074c().m13101i()) ? false : true;
            boolean z12 = bDLocation == null || bDLocation.getLocType() != 161 || (!"wf".equals(bDLocation.getNetworkLocationType()) && bDLocation.getRadius() >= 300.0f);
            if (c4776k.f11639a == null) {
                z12 = true;
            }
            if ((z11 && z12) || this.f11247k) {
                return;
            }
            this.f11247k = true;
            new b().execute(str, c4717a, c4776k, bDLocation);
        }
    }

    /* renamed from: a */
    private void m13297a(String str, List<ScanResult> list) {
        this.f11240d = false;
        this.f11241e = false;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(f11237m, (SQLiteDatabase.CursorFactory) null);
        } catch (Throwable unused) {
        }
        if (str != null && sQLiteDatabaseOpenOrCreateDatabase != null) {
            m13295a(str, sQLiteDatabaseOpenOrCreateDatabase);
        }
        if (list != null && sQLiteDatabaseOpenOrCreateDatabase != null) {
            m13298a(list, sQLiteDatabaseOpenOrCreateDatabase);
        }
        if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
            return;
        }
        sQLiteDatabaseOpenOrCreateDatabase.close();
    }

    /* renamed from: a */
    private void m13298a(List<ScanResult> list, SQLiteDatabase sQLiteDatabase) {
        double[] dArr;
        int i11;
        System.currentTimeMillis();
        this.f11241e = false;
        if (list == null || list.size() == 0 || sQLiteDatabase == null) {
            return;
        }
        int i12 = 8;
        double[] dArr2 = new double[8];
        StringBuffer stringBuffer = new StringBuffer();
        int i13 = 0;
        for (ScanResult scanResult : list) {
            if (i13 > 10) {
                break;
            }
            if (i13 > 0) {
                stringBuffer.append(",");
            }
            i13++;
            String strEncode2 = Jni.encode2(scanResult.BSSID.replace(Constants.COLON_SEPARATOR, ""));
            stringBuffer.append("\"");
            stringBuffer.append(strEncode2);
            stringBuffer.append("\"");
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "select * from wof where id in (" + stringBuffer.toString() + ");", null);
                if (cursorRawQuery.moveToFirst()) {
                    double d11 = 0.0d;
                    double d12 = 0.0d;
                    boolean z11 = false;
                    boolean z12 = false;
                    int i14 = 0;
                    int i15 = 0;
                    while (!cursorRawQuery.isAfterLast()) {
                        double d13 = cursorRawQuery.getDouble(1) - 113.2349d;
                        double d14 = cursorRawQuery.getDouble(2) - 432.1238d;
                        int i16 = cursorRawQuery.getInt(4);
                        int i17 = cursorRawQuery.getInt(5);
                        if (i17 <= i12 || i17 <= i16) {
                            if (this.f11240d) {
                                dArr = dArr2;
                                Location.distanceBetween(d14, d13, this.f11244h, this.f11243g, new float[1]);
                                if (r2[0] <= this.f11242f + 2000.0d) {
                                    d12 += d13;
                                    d11 += d14;
                                    i15++;
                                    z11 = true;
                                    i11 = 4;
                                }
                                cursorRawQuery.moveToNext();
                            } else {
                                dArr = dArr2;
                                if (z11) {
                                    float[] fArr = new float[1];
                                    double d15 = i15;
                                    Location.distanceBetween(d14, d13, d11 / d15, d12 / d15, fArr);
                                    if (fArr[0] > 1000.0f) {
                                        cursorRawQuery.moveToNext();
                                    }
                                } else if (z12) {
                                    for (int i18 = 0; i18 < i14; i18 += 2) {
                                        float[] fArr2 = new float[1];
                                        int i19 = i18 + 1;
                                        Location.distanceBetween(d14, d13, dArr[i19], dArr[i18], fArr2);
                                        if (fArr2[0] < 1000.0f) {
                                            d12 += dArr[i18];
                                            d11 += dArr[i19];
                                            i15++;
                                            z11 = true;
                                        }
                                    }
                                    if (!z11) {
                                        if (i14 >= 8) {
                                            break;
                                        }
                                        int i21 = i14 + 1;
                                        dArr[i14] = d13;
                                        i14 += 2;
                                        dArr[i21] = d14;
                                        i11 = 4;
                                    } else {
                                        d12 += d13;
                                        d11 += d14;
                                        i15++;
                                    }
                                } else {
                                    int i22 = i14 + 1;
                                    dArr[i14] = d13;
                                    i14 += 2;
                                    dArr[i22] = d14;
                                    i11 = 4;
                                    z12 = true;
                                }
                                i11 = 4;
                            }
                            if (i15 > i11) {
                                break;
                            }
                            cursorRawQuery.moveToNext();
                        } else {
                            cursorRawQuery.moveToNext();
                            dArr = dArr2;
                        }
                        dArr2 = dArr;
                        i12 = 8;
                    }
                    if (i15 > 0) {
                        this.f11241e = true;
                        double d16 = i15;
                        this.f11245i = d12 / d16;
                        this.f11246j = d11 / d16;
                    }
                }
                cursorRawQuery.close();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused3) {
                }
            }
            throw th2;
        }
    }
}
