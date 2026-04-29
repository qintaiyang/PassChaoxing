package com.baidu.location.p105e;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.net.wifi.ScanResult;
import android.os.AsyncTask;
import android.os.Handler;
import androidx.activity.C0069s;
import com.alipay.sdk.app.PayTask;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.p102b.C4147b;
import com.baidu.location.p102b.C4164o;
import com.baidu.location.p106f.C4191a;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p106f.C4250k;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4279h;
import com.baidu.location.p110h.C4280i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import p284n2.C6276i;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@NBSInstrumented
/* renamed from: com.baidu.location.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4183a {

    /* renamed from: b */
    private static C4183a f9508b;

    /* renamed from: l */
    private static final String f9509l = C4279h.f10070a;

    /* renamed from: m */
    private static final String f9510m = C4279h.f10070a + "/ls.db";

    /* renamed from: c */
    private String f9512c = null;

    /* renamed from: d */
    private boolean f9513d = false;

    /* renamed from: e */
    private boolean f9514e = false;

    /* renamed from: f */
    private double f9515f = 0.0d;

    /* renamed from: g */
    private double f9516g = 0.0d;

    /* renamed from: h */
    private double f9517h = 0.0d;

    /* renamed from: i */
    private double f9518i = 0.0d;

    /* renamed from: j */
    private double f9519j = 0.0d;

    /* renamed from: k */
    private volatile boolean f9520k = false;

    /* renamed from: n */
    private Handler f9521n = null;

    /* renamed from: a */
    public boolean f9511a = false;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m10019b(boolean z9) {
        double d10;
        double d11;
        double d12;
        boolean z10;
        boolean z11;
        if (this.f9514e) {
            d10 = this.f9518i;
            d11 = this.f9519j;
            d12 = 246.4d;
        } else {
            if (!this.f9513d) {
                d10 = 0.0d;
                d11 = 0.0d;
                d12 = 0.0d;
                z10 = false;
                z11 = false;
                if (z10) {
                    if (z9) {
                        return "{\"result\":{\"time\":\"" + C4280i.m10588a() + "\",\"error\":\"67\"}}";
                    }
                    return "{\"result\":{\"time\":\"" + C4280i.m10588a() + "\",\"error\":\"63\"}}";
                }
                if (z9) {
                    return String.format(Locale.CHINA, "{\"result\":{\"time\":\"" + C4280i.m10588a() + "\",\"error\":\"66\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%f\",\"isCellChanged\":\"%b\"}}", Double.valueOf(d10), Double.valueOf(d11), Double.valueOf(d12), Boolean.TRUE);
                }
                return String.format(Locale.CHINA, "{\"result\":{\"time\":\"" + C4280i.m10588a() + "\",\"error\":\"66\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%f\",\"isCellChanged\":\"%b\"}}", Double.valueOf(d10), Double.valueOf(d11), Double.valueOf(d12), Boolean.valueOf(z11));
            }
            d10 = this.f9516g;
            d11 = this.f9517h;
            d12 = this.f9515f;
        }
        z10 = true;
        z11 = true;
        if (z10) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m10021e() {
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(f9510m, (SQLiteDatabase.CursorFactory) null);
        } catch (Exception unused) {
            sQLiteDatabaseOpenOrCreateDatabase = null;
        }
        if (sQLiteDatabaseOpenOrCreateDatabase == null) {
            return;
        }
        try {
            long jQueryNumEntries = DatabaseUtils.queryNumEntries(sQLiteDatabaseOpenOrCreateDatabase, "wof");
            long jQueryNumEntries2 = DatabaseUtils.queryNumEntries(sQLiteDatabaseOpenOrCreateDatabase, "bdcltb09");
            boolean z9 = jQueryNumEntries > 10000;
            boolean z10 = jQueryNumEntries2 > 10000;
            sQLiteDatabaseOpenOrCreateDatabase.close();
            if (z9 || z10) {
                new a().execute(Boolean.valueOf(z9), Boolean.valueOf(z10));
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: a */
    public BDLocation m10022a(String str, List<ScanResult> list, boolean z9) {
        if (!this.f9511a) {
            return new BDLocation("{\"result\":{\"time\":\"" + C4280i.m10588a() + "\",\"error\":\"67\"}}");
        }
        String str2 = "{\"result\":{\"time\":\"" + C4280i.m10588a() + "\",\"error\":\"67\"}}";
        try {
            m10016a(str, list);
            String strM10019b = m10019b(true);
            if (strM10019b != null) {
                str2 = strM10019b;
            }
        } catch (Throwable th) {
            th.printStackTrace();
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
        public Boolean m10027a(Boolean... boolArr) {
            if (boolArr.length != 4) {
                return Boolean.FALSE;
            }
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
            try {
                sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(C4183a.f9510m, (SQLiteDatabase.CursorFactory) null);
            } catch (Exception unused) {
            }
            if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                return Boolean.FALSE;
            }
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() >> 28);
            try {
                sQLiteDatabaseOpenOrCreateDatabase.beginTransaction();
                if (boolArr[0].booleanValue()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("delete from wof where ac < ");
                    sb.append(iCurrentTimeMillis - 35);
                    try {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, sb.toString());
                    } catch (Exception unused2) {
                    }
                }
                if (boolArr[1].booleanValue()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("delete from bdcltb09 where ac is NULL or ac < ");
                    sb2.append(iCurrentTimeMillis - 130);
                    try {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, sb2.toString());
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
            Boolean boolM10027a = m10027a(boolArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM10027a;
        }
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.e.a$b */
    public class b extends AsyncTask<Object, Void, Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private b() {
        }

        /* renamed from: a */
        public Boolean m10028a(Object... objArr) {
            if (objArr.length != 4) {
                C4183a.this.f9520k = false;
                return Boolean.FALSE;
            }
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
            try {
                sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(C4183a.f9510m, (SQLiteDatabase.CursorFactory) null);
            } catch (Exception unused) {
            }
            if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                C4183a.this.f9520k = false;
                return Boolean.FALSE;
            }
            try {
                sQLiteDatabaseOpenOrCreateDatabase.beginTransaction();
                C4183a.this.m10015a((String) objArr[0], (C4191a) objArr[1], sQLiteDatabaseOpenOrCreateDatabase);
                C4183a.this.m10013a((C4250k) objArr[2], (BDLocation) objArr[3], sQLiteDatabaseOpenOrCreateDatabase);
                sQLiteDatabaseOpenOrCreateDatabase.setTransactionSuccessful();
                sQLiteDatabaseOpenOrCreateDatabase.endTransaction();
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Exception unused2) {
            }
            C4183a.this.f9520k = false;
            return Boolean.TRUE;
        }

        @Override // android.os.AsyncTask
        public /* synthetic */ Boolean doInBackground(Object[] objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM10028a = m10028a(objArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM10028a;
        }
    }

    /* renamed from: a */
    public BDLocation m10023a(boolean z9) {
        if (!this.f9511a) {
            return new BDLocation("{\"result\":{\"time\":\"" + C4280i.m10588a() + "\",\"error\":\"67\"}}");
        }
        C4191a c4191aM10453f = C4242f.m10413a().m10453f();
        String strM10450d = (c4191aM10453f == null || !c4191aM10453f.m10206e()) ? null : C4242f.m10413a().m10450d(c4191aM10453f);
        C4250k c4250kM10468u = C4242f.m10413a().m10468u();
        BDLocation bDLocationM10022a = c4250kM10468u != null ? m10022a(strM10450d, c4250kM10468u.f9912a, true) : null;
        if (bDLocationM10022a != null && bDLocationM10022a.getLocType() == 66) {
            StringBuffer stringBuffer = new StringBuffer(1024);
            stringBuffer.append(String.format(Locale.CHINA, "&ofl=%f|%f|%f", Double.valueOf(bDLocationM10022a.getLatitude()), Double.valueOf(bDLocationM10022a.getLongitude()), Float.valueOf(bDLocationM10022a.getRadius())));
            if (c4250kM10468u != null && c4250kM10468u.m10502a() > 0) {
                stringBuffer.append("&wf=");
                stringBuffer.append(C4242f.m10413a().m10432a(15, c4250kM10468u));
            }
            if (c4191aM10453f != null) {
                stringBuffer.append(C4242f.m10413a().m10443b(c4191aM10453f));
            }
            stringBuffer.append("&uptype=oldoff");
            stringBuffer.append(C4280i.m10617f(ServiceC4190f.getServiceContext()));
            stringBuffer.append(C4271b.m10541a().m10543a(false));
            stringBuffer.append(C4147b.m9579a().m9597d());
        }
        return bDLocationM10022a;
    }

    /* renamed from: b */
    public void m10025b() {
        try {
            File file = new File(f9509l);
            File file2 = new File(f9510m);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (!file2.exists()) {
                file2.createNewFile();
            }
            if (file2.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file2, (SQLiteDatabase.CursorFactory) null);
                if (C0069s.m32a(sQLiteDatabaseOpenOrCreateDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "CREATE TABLE IF NOT EXISTS bdcltb09(id CHAR(40) PRIMARY KEY,time DOUBLE,tag DOUBLE, type DOUBLE , ac INT);");
                } else {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS bdcltb09(id CHAR(40) PRIMARY KEY,time DOUBLE,tag DOUBLE, type DOUBLE , ac INT);");
                }
                if (C0069s.m32a(sQLiteDatabaseOpenOrCreateDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "CREATE TABLE IF NOT EXISTS wof(id CHAR(15) PRIMARY KEY,mktime DOUBLE,time DOUBLE, ac INT, bc INT, cc INT);");
                } else {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS wof(id CHAR(15) PRIMARY KEY,mktime DOUBLE,time DOUBLE, ac INT, bc INT, cc INT);");
                }
                sQLiteDatabaseOpenOrCreateDatabase.setVersion(1);
                sQLiteDatabaseOpenOrCreateDatabase.close();
            }
            this.f9511a = true;
        } catch (Throwable unused) {
            this.f9511a = false;
        }
    }

    /* renamed from: c */
    public void m10026c() {
        if (this.f9521n == null) {
            this.f9521n = new Handler();
        }
        this.f9521n.postDelayed(new Runnable() { // from class: com.baidu.location.e.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ServiceC4190f.isServing) {
                    C4183a.this.m10021e();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, PayTask.f7964j);
    }

    private C4183a() {
        m10025b();
    }

    /* renamed from: a */
    public static synchronized C4183a m10009a() {
        try {
            if (f9508b == null) {
                f9508b = new C4183a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f9508b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c5  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10013a(C4250k c4250k, BDLocation bDLocation, SQLiteDatabase sQLiteDatabase) {
        Iterator<ScanResult> it;
        Cursor cursorRawQuery;
        char c10;
        int i9;
        double d10;
        int i10;
        double d11;
        double d12;
        boolean z9;
        SQLiteDatabase sQLiteDatabase2 = sQLiteDatabase;
        int i11 = 1;
        if (bDLocation == null || bDLocation.getLocType() != 161) {
            return;
        }
        if (("wf".equals(bDLocation.getNetworkLocationType()) || bDLocation.getRadius() < 300.0f) && c4250k.f9912a != null) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() >> 28);
            System.currentTimeMillis();
            Iterator<ScanResult> it2 = c4250k.f9912a.iterator();
            int i12 = 0;
            while (it2.hasNext()) {
                ScanResult next = it2.next();
                if (next.level != 0) {
                    i12++;
                    if (i12 > 6) {
                        return;
                    }
                    ContentValues contentValues = new ContentValues();
                    String strEncode2 = Jni.encode2(next.BSSID.replace(":", ""));
                    try {
                        String[] strArr = {strEncode2};
                        if (C0069s.m32a(sQLiteDatabase2)) {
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
                                double d13 = cursorRawQuery.getDouble(i11) - 113.2349d;
                                c10 = 0;
                                try {
                                    double d14 = cursorRawQuery.getDouble(2) - 432.1238d;
                                    i9 = cursorRawQuery.getInt(4);
                                    d10 = 432.1238d;
                                    i10 = cursorRawQuery.getInt(5);
                                    d11 = d13;
                                    d12 = d14;
                                    z9 = true;
                                } catch (Exception unused3) {
                                    it = it2;
                                    it2 = it;
                                    i11 = 1;
                                }
                            } else {
                                d10 = 432.1238d;
                                c10 = 0;
                                d12 = 0.0d;
                                d11 = 0.0d;
                                i9 = 0;
                                i10 = 0;
                                z9 = false;
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                        } catch (Exception unused4) {
                        }
                        if (z9) {
                            if (i10 != 0) {
                                it = it2;
                                try {
                                    float[] fArr = new float[1];
                                    Location.distanceBetween(d12, d11, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
                                    if (fArr[c10] > 1500.0f) {
                                        int i13 = i10 + 1;
                                        if (i13 <= 10 || i13 <= i9 * 3) {
                                            contentValues.put("cc", Integer.valueOf(i13));
                                        } else {
                                            contentValues.put("mktime", Double.valueOf(bDLocation.getLongitude() + 113.2349d));
                                            contentValues.put("time", Double.valueOf(bDLocation.getLatitude() + d10));
                                            contentValues.put("bc", (Integer) 1);
                                            contentValues.put("cc", (Integer) 1);
                                            contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                                        }
                                    } else {
                                        double d15 = i9;
                                        int i14 = i9 + 1;
                                        double d16 = i14;
                                        double longitude = ((d11 * d15) + bDLocation.getLongitude()) / d16;
                                        try {
                                            double latitude = ((d12 * d15) + bDLocation.getLatitude()) / d16;
                                            contentValues.put("mktime", Double.valueOf(longitude + 113.2349d));
                                            contentValues.put("time", Double.valueOf(latitude + d10));
                                            contentValues.put("bc", Integer.valueOf(i14));
                                            contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                                        } catch (Exception unused5) {
                                            sQLiteDatabase2 = sQLiteDatabase;
                                            it2 = it;
                                            i11 = 1;
                                        }
                                    }
                                    String str = "id = \"" + strEncode2 + "\"";
                                    if (C0069s.m32a(sQLiteDatabase)) {
                                        sQLiteDatabase2 = sQLiteDatabase;
                                        NBSSQLiteInstrumentation.update(sQLiteDatabase2, "wof", contentValues, str, (String[]) null);
                                    } else {
                                        sQLiteDatabase2 = sQLiteDatabase;
                                        sQLiteDatabase2.update("wof", contentValues, str, null);
                                    }
                                } catch (Exception unused6) {
                                }
                            }
                            it2 = it;
                            i11 = 1;
                        } else {
                            contentValues.put("mktime", Double.valueOf(bDLocation.getLongitude() + 113.2349d));
                            contentValues.put("time", Double.valueOf(bDLocation.getLatitude() + d10));
                            contentValues.put("bc", (Integer) 1);
                            contentValues.put("cc", (Integer) 1);
                            contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                            contentValues.put("id", strEncode2);
                            if (C0069s.m32a(sQLiteDatabase2)) {
                                NBSSQLiteInstrumentation.insert(sQLiteDatabase2, "wof", (String) null, contentValues);
                            } else {
                                sQLiteDatabase2.insert("wof", null, contentValues);
                            }
                        }
                        it = it2;
                        it2 = it;
                        i11 = 1;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m10014a(String str, SQLiteDatabase sQLiteDatabase) {
        if (str == null || str.equals(this.f9512c)) {
            return;
        }
        this.f9513d = false;
        Cursor cursorRawQuery = null;
        try {
            try {
                String[] strArr = {str};
                cursorRawQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.rawQuery("select * from bdcltb09 where id = ?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "select * from bdcltb09 where id = ?", strArr);
                this.f9512c = str;
                if (cursorRawQuery.moveToFirst()) {
                    this.f9516g = cursorRawQuery.getDouble(1) - 1235.4323d;
                    this.f9515f = cursorRawQuery.getDouble(2) - 4326.0d;
                    this.f9517h = cursorRawQuery.getDouble(3) - 2367.3217d;
                    this.f9513d = true;
                }
                cursorRawQuery.close();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10015a(String str, C4191a c4191a, SQLiteDatabase sQLiteDatabase) throws JSONException, NumberFormatException {
        double d10;
        float f10;
        if (!c4191a.m10203b() || !C4164o.m9793c().m9820i()) {
            return;
        }
        System.currentTimeMillis();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() >> 28);
        String strM10450d = C4242f.m10413a().m10450d(c4191a);
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i9 = Integer.parseInt(jSONObject.getJSONObject(C6276i.f19320c).getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR));
            boolean z9 = true;
            double d11 = 0.0d;
            if (i9 == 161) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("content");
                if (jSONObject2.has("clf")) {
                    String string = jSONObject2.getString("clf");
                    if (string.equals("0")) {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("point");
                        d11 = Double.parseDouble(jSONObject3.getString("x"));
                        d10 = Double.parseDouble(jSONObject3.getString("y"));
                        f10 = Float.parseFloat(jSONObject2.getString("radius"));
                        z9 = false;
                    } else {
                        String[] strArrSplit = string.split("\\|");
                        d11 = Double.parseDouble(strArrSplit[0]);
                        double d12 = Double.parseDouble(strArrSplit[1]);
                        f10 = Float.parseFloat(strArrSplit[2]);
                        z9 = false;
                        d10 = d12;
                    }
                }
                if (z9) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("time", Double.valueOf(d11 + 1235.4323d));
                    contentValues.put("tag", Float.valueOf(f10 + 4326.0f));
                    contentValues.put("type", Double.valueOf(d10 + 2367.3217d));
                    contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                    String str2 = "id = \"" + strM10450d + "\"";
                    if ((!C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.update("bdcltb09", contentValues, str2, null) : NBSSQLiteInstrumentation.update(sQLiteDatabase, "bdcltb09", contentValues, str2, (String[]) null)) <= 0) {
                        contentValues.put("id", strM10450d);
                        if (!C0069s.m32a(sQLiteDatabase)) {
                            sQLiteDatabase.insert("bdcltb09", null, contentValues);
                            return;
                        } else {
                            NBSSQLiteInstrumentation.insert(sQLiteDatabase, "bdcltb09", (String) null, contentValues);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (i9 == 167) {
                String str3 = "id = \"" + strM10450d + "\"";
                if (!C0069s.m32a(sQLiteDatabase)) {
                    sQLiteDatabase.delete("bdcltb09", str3, null);
                    return;
                } else {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabase, "bdcltb09", str3, (String[]) null);
                    return;
                }
            }
            d10 = 0.0d;
            f10 = 0.0f;
            if (z9) {
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m10024a(String str, C4191a c4191a, C4250k c4250k, BDLocation bDLocation) {
        if (this.f9511a) {
            boolean z9 = (c4191a.m10203b() && C4164o.m9793c().m9820i()) ? false : true;
            boolean z10 = bDLocation == null || bDLocation.getLocType() != 161 || (!"wf".equals(bDLocation.getNetworkLocationType()) && bDLocation.getRadius() >= 300.0f);
            if (c4250k.f9912a == null) {
                z10 = true;
            }
            if ((z9 && z10) || this.f9520k) {
                return;
            }
            this.f9520k = true;
            new b().execute(str, c4191a, c4250k, bDLocation);
        }
    }

    /* renamed from: a */
    private void m10016a(String str, List<ScanResult> list) {
        this.f9513d = false;
        this.f9514e = false;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(f9510m, (SQLiteDatabase.CursorFactory) null);
        } catch (Throwable unused) {
        }
        if (str != null && sQLiteDatabaseOpenOrCreateDatabase != null) {
            m10014a(str, sQLiteDatabaseOpenOrCreateDatabase);
        }
        if (list != null && sQLiteDatabaseOpenOrCreateDatabase != null) {
            m10017a(list, sQLiteDatabaseOpenOrCreateDatabase);
        }
        if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
            return;
        }
        sQLiteDatabaseOpenOrCreateDatabase.close();
    }

    /* renamed from: a */
    private void m10017a(List<ScanResult> list, SQLiteDatabase sQLiteDatabase) {
        double[] dArr;
        int i9;
        System.currentTimeMillis();
        this.f9514e = false;
        if (list == null || list.size() == 0 || sQLiteDatabase == null) {
            return;
        }
        int i10 = 8;
        double[] dArr2 = new double[8];
        StringBuffer stringBuffer = new StringBuffer();
        int i11 = 0;
        for (ScanResult scanResult : list) {
            if (i11 > 10) {
                break;
            }
            if (i11 > 0) {
                stringBuffer.append(",");
            }
            i11++;
            String strEncode2 = Jni.encode2(scanResult.BSSID.replace(":", ""));
            stringBuffer.append("\"");
            stringBuffer.append(strEncode2);
            stringBuffer.append("\"");
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "select * from wof where id in (" + stringBuffer.toString() + ");", (String[]) null);
                if (cursorRawQuery.moveToFirst()) {
                    double d10 = 0.0d;
                    double d11 = 0.0d;
                    boolean z9 = false;
                    boolean z10 = false;
                    int i12 = 0;
                    int i13 = 0;
                    while (!cursorRawQuery.isAfterLast()) {
                        double d12 = cursorRawQuery.getDouble(1) - 113.2349d;
                        double d13 = cursorRawQuery.getDouble(2) - 432.1238d;
                        int i14 = cursorRawQuery.getInt(4);
                        int i15 = cursorRawQuery.getInt(5);
                        if (i15 <= i10 || i15 <= i14) {
                            if (this.f9513d) {
                                dArr = dArr2;
                                Location.distanceBetween(d13, d12, this.f9517h, this.f9516g, new float[1]);
                                if (r2[0] <= this.f9515f + 2000.0d) {
                                    d11 += d12;
                                    d10 += d13;
                                    i13++;
                                    z9 = true;
                                    i9 = 4;
                                }
                                cursorRawQuery.moveToNext();
                            } else {
                                dArr = dArr2;
                                if (z9) {
                                    float[] fArr = new float[1];
                                    double d14 = i13;
                                    Location.distanceBetween(d13, d12, d10 / d14, d11 / d14, fArr);
                                    if (fArr[0] > 1000.0f) {
                                        cursorRawQuery.moveToNext();
                                    }
                                } else if (z10) {
                                    for (int i16 = 0; i16 < i12; i16 += 2) {
                                        float[] fArr2 = new float[1];
                                        int i17 = i16 + 1;
                                        Location.distanceBetween(d13, d12, dArr[i17], dArr[i16], fArr2);
                                        if (fArr2[0] < 1000.0f) {
                                            d11 += dArr[i16];
                                            d10 += dArr[i17];
                                            i13++;
                                            z9 = true;
                                        }
                                    }
                                    if (!z9) {
                                        if (i12 >= 8) {
                                            break;
                                        }
                                        int i18 = i12 + 1;
                                        dArr[i12] = d12;
                                        i12 += 2;
                                        dArr[i18] = d13;
                                        i9 = 4;
                                    } else {
                                        d11 += d12;
                                        d10 += d13;
                                        i13++;
                                    }
                                } else {
                                    int i19 = i12 + 1;
                                    dArr[i12] = d12;
                                    i12 += 2;
                                    dArr[i19] = d13;
                                    i9 = 4;
                                    z10 = true;
                                }
                                i9 = 4;
                            }
                            if (i13 > i9) {
                                break;
                            }
                            cursorRawQuery.moveToNext();
                        } else {
                            cursorRawQuery.moveToNext();
                            dArr = dArr2;
                        }
                        dArr2 = dArr;
                        i10 = 8;
                    }
                    if (i13 > 0) {
                        this.f9514e = true;
                        double d15 = i13;
                        this.f9518i = d11 / d15;
                        this.f9519j = d10 / d15;
                    }
                }
                cursorRawQuery.close();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
    }
}
