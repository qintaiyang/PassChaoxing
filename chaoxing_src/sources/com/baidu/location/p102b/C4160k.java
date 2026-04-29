package com.baidu.location.p102b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import androidx.activity.C0069s;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.p106f.C4191a;
import com.baidu.location.p106f.C4238d;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p106f.C4250k;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4275d;
import com.baidu.location.p110h.C4280i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

@NBSInstrumented
/* renamed from: com.baidu.location.b.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4160k {

    /* renamed from: d */
    private static C4160k f9205d;

    /* renamed from: c */
    private static Object f9204c = new Object();

    /* renamed from: e */
    private static final String f9206e = C4280i.m10618g() + "/hst.db";

    /* renamed from: f */
    private SQLiteDatabase f9209f = null;

    /* renamed from: g */
    private boolean f9210g = false;

    /* renamed from: a */
    a f9207a = null;

    /* renamed from: b */
    a f9208b = null;

    /* renamed from: h */
    private String f9211h = null;

    /* renamed from: i */
    private int f9212i = -2;

    @NBSInstrumented
    /* renamed from: com.baidu.location.b.k$a */
    public class a extends AbstractC4278g {

        /* renamed from: b */
        private String f9214b = null;

        /* renamed from: c */
        private String f9215c = null;

        /* renamed from: d */
        private boolean f9216d = true;

        /* renamed from: e */
        private boolean f9217e = false;

        /* renamed from: a */
        public void m9743a(String str, String str2) {
            if (C4160k.this.f9210g) {
                return;
            }
            C4160k.this.f9210g = true;
            this.f9214b = str;
            if (C4162m.m9751a().m9754b()) {
                this.f9215c = str2 + "&enc=2";
            } else {
                this.f9215c = str2;
            }
            ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
            if (executorServiceM9890c != null) {
                m10578a(executorServiceM9890c, C4275d.f10006c);
            } else {
                m10582e(C4275d.f10006c);
            }
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            this.f10039dO = 1;
            String strM10467t = C4242f.m10413a().m10467t();
            if (strM10467t != null) {
                this.f10048dX = Jni.encodeTp4(strM10467t);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f9215c);
            this.f9215c = null;
            this.f10042dR.put("bloc", strEncodeTp4);
        }

        public a() {
            this.f10042dR = new HashMap();
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
        
            r10 = r9.f10040dP;
         */
        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9372a(boolean z9) throws JSONException, NumberFormatException {
            String strM10615e;
            if (z9 && strM10615e != null) {
                try {
                    if (strM10615e.contains("enc") && C4162m.m9751a().m9754b()) {
                        try {
                            JSONObject jSONObject = new JSONObject(strM10615e);
                            if (jSONObject.has("enc")) {
                                strM10615e = C4162m.m9751a().m9753b(jSONObject.getString("enc"));
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                    if (strM10615e.contains("enc3")) {
                        strM10615e = C4280i.m10615e(strM10615e);
                    }
                    if (this.f9216d) {
                        JSONObject jSONObject2 = new JSONObject(strM10615e);
                        JSONObject jSONObject3 = jSONObject2.has("content") ? jSONObject2.getJSONObject("content") : null;
                        if (jSONObject3 != null && jSONObject3.has("imo")) {
                            Long lValueOf = Long.valueOf(jSONObject3.getJSONObject("imo").getString("mac"));
                            int i9 = jSONObject3.getJSONObject("imo").getInt("mv");
                            if (Jni.encode3(this.f9214b).longValue() == lValueOf.longValue()) {
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                contentValues.put("hst", Integer.valueOf(i9));
                                try {
                                    SQLiteDatabase sQLiteDatabase = C4160k.this.f9209f;
                                    String str = "id = \"" + lValueOf + "\"";
                                    if ((!C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.update("hstdata", contentValues, str, null) : NBSSQLiteInstrumentation.update(sQLiteDatabase, "hstdata", contentValues, str, (String[]) null)) <= 0) {
                                        contentValues.put("id", lValueOf);
                                        SQLiteDatabase sQLiteDatabase2 = C4160k.this.f9209f;
                                        if (C0069s.m32a(sQLiteDatabase2)) {
                                            NBSSQLiteInstrumentation.insert(sQLiteDatabase2, "hstdata", (String) null, contentValues);
                                        } else {
                                            sQLiteDatabase2.insert("hstdata", null, contentValues);
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                                Bundle bundle = new Bundle();
                                bundle.putByteArray("mac", this.f9214b.getBytes());
                                bundle.putInt("hotspot", i9);
                                C4160k.this.m9732a(bundle);
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
            } else if (this.f9216d) {
                C4160k.this.m9737f();
            }
            Map<String, Object> map = this.f10042dR;
            if (map != null) {
                map.clear();
            }
            C4160k.this.f9210g = false;
        }
    }

    /* renamed from: b */
    public void m9739b() {
        try {
            File file = new File(f9206e);
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.f9209f = sQLiteDatabaseOpenOrCreateDatabase;
                if (C0069s.m32a(sQLiteDatabaseOpenOrCreateDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "CREATE TABLE IF NOT EXISTS hstdata(id Long PRIMARY KEY,hst INT,tt INT);");
                } else {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS hstdata(id Long PRIMARY KEY,hst INT,tt INT);");
                }
                this.f9209f.setVersion(1);
            }
        } catch (Exception unused) {
            this.f9209f = null;
        }
    }

    /* renamed from: c */
    public void m9740c() {
        SQLiteDatabase sQLiteDatabase = this.f9209f;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            } finally {
                this.f9209f = null;
            }
        }
    }

    /* renamed from: d */
    public synchronized int m9741d() {
        int i9;
        int i10 = -3;
        if (this.f9210g) {
            return -3;
        }
        try {
            if (C4242f.m10413a().m10460m() && this.f9209f != null) {
                WifiInfo wifiInfoM10465r = C4242f.m10413a().m10465r();
                Cursor cursorRawQuery = null;
                String strM10434a = C4242f.m10413a().m10434a(wifiInfoM10465r, (String) null);
                if (wifiInfoM10465r != null && strM10434a != null) {
                    String strReplace = strM10434a.replace(":", "");
                    Long lEncode3 = Jni.encode3(strReplace);
                    String str = this.f9211h;
                    if (str == null || !strReplace.equals(str) || (i9 = this.f9212i) <= -2) {
                        try {
                            SQLiteDatabase sQLiteDatabase = this.f9209f;
                            String[] strArr = {String.valueOf(lEncode3)};
                            cursorRawQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.rawQuery("select * from hstdata where id = ?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "select * from hstdata where id = ?", strArr);
                            if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                                i10 = -2;
                            } else {
                                i10 = cursorRawQuery.getInt(1);
                                this.f9211h = strReplace;
                                this.f9212i = i10;
                            }
                        } catch (Exception unused) {
                            if (cursorRawQuery != null) {
                            }
                        } catch (Throwable th) {
                            if (cursorRawQuery != null) {
                                try {
                                    cursorRawQuery.close();
                                } catch (Exception unused2) {
                                }
                            }
                            throw th;
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } else {
                        i10 = i9;
                    }
                }
            }
        } catch (Exception unused3) {
        }
        this.f9212i = i10;
        return i10;
    }

    /* renamed from: a */
    public static C4160k m9730a() {
        C4160k c4160k;
        synchronized (f9204c) {
            try {
                if (f9205d == null) {
                    f9205d = new C4160k();
                }
                c4160k = f9205d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4160k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m9737f() {
        Bundle bundle = new Bundle();
        bundle.putInt("hotspot", -1);
        m9732a(bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0099 A[EXC_TOP_SPLITTER, PHI: r3 r4
  0x0099: PHI (r3v3 android.database.Cursor) = (r3v2 android.database.Cursor), (r3v4 android.database.Cursor) binds: [B:40:0x00a7, B:32:0x0097] A[DONT_GENERATE, DONT_INLINE]
  0x0099: PHI (r4v1 boolean) = (r4v0 boolean), (r4v4 boolean) binds: [B:40:0x00a7, B:32:0x0097] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m9742e() {
        WifiInfo wifiInfoM10465r;
        if (this.f9210g) {
            return;
        }
        try {
            if (!C4242f.m10413a().m10460m() || this.f9209f == null || (wifiInfoM10465r = C4242f.m10413a().m10465r()) == null || wifiInfoM10465r.getBSSID() == null) {
                m9737f();
                return;
            }
            String strReplace = wifiInfoM10465r.getBSSID().replace(":", "");
            Long lEncode3 = Jni.encode3(strReplace);
            Cursor cursorRawQuery = null;
            boolean z9 = false;
            try {
                SQLiteDatabase sQLiteDatabase = this.f9209f;
                String[] strArr = {String.valueOf(lEncode3)};
                cursorRawQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.rawQuery("select * from hstdata where id = ?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "select * from hstdata where id = ?", strArr);
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
            if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                z9 = true;
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused3) {
                    }
                }
            } else {
                int i9 = cursorRawQuery.getInt(1);
                if ((System.currentTimeMillis() / 1000) - cursorRawQuery.getInt(2) > 259200) {
                    z9 = true;
                    if (cursorRawQuery != null) {
                    }
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("mac", strReplace.getBytes());
                    bundle.putInt("hotspot", i9);
                    m9732a(bundle);
                    if (cursorRawQuery != null) {
                    }
                }
            }
            if (z9) {
                if (this.f9207a == null) {
                    this.f9207a = new a();
                }
                a aVar = this.f9207a;
                if (aVar != null) {
                    aVar.m9743a(strReplace, m9731a(true));
                }
            }
        } catch (Exception unused4) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m9731a(boolean z9) {
        String strM10464q;
        int iM10607c;
        String string;
        C4191a c4191aM10453f = C4242f.m10413a().m10453f();
        C4250k c4250kM10468u = C4242f.m10413a().m10468u();
        StringBuffer stringBuffer = new StringBuffer(1024);
        if (c4191aM10453f != null && c4191aM10453f.m10203b()) {
            stringBuffer.append(C4242f.m10413a().m10443b(c4191aM10453f));
        }
        if (c4250kM10468u == null || c4250kM10468u.m10502a() <= 1) {
            strM10464q = C4242f.m10413a().m10464q();
            if (strM10464q != null) {
            }
            if (z9) {
                stringBuffer.append("&imo=1");
            }
            stringBuffer.append(C4238d.m10331a().m10405n());
            stringBuffer.append(C4271b.m10541a().m10543a(false));
            stringBuffer.append(C4147b.m9579a().m9597d());
            stringBuffer.append(C4153e.m9637a().m9648c());
            stringBuffer.append(C4280i.m10614e(ServiceC4190f.getServiceContext()));
            iM10607c = C4280i.m10607c(ServiceC4190f.getServiceContext());
            if (iM10607c >= 0) {
                stringBuffer.append("&lmd=");
                stringBuffer.append(iM10607c);
            }
            string = stringBuffer.toString();
            if (string.length() > C4280i.f10112aN) {
                return string;
            }
            String[] strArrSplit = string.split("&cl_list=");
            if (strArrSplit.length != 2) {
                return string;
            }
            String[] strArrSplit2 = strArrSplit[1].split("&", 2);
            if (strArrSplit2.length != 2) {
                return strArrSplit[0] + "&cl_list=null";
            }
            return strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
        }
        strM10464q = C4242f.m10413a().m10433a(15, false, c4250kM10468u, C4280i.f10149ay);
        stringBuffer.append(strM10464q);
        if (z9) {
        }
        stringBuffer.append(C4238d.m10331a().m10405n());
        stringBuffer.append(C4271b.m10541a().m10543a(false));
        stringBuffer.append(C4147b.m9579a().m9597d());
        stringBuffer.append(C4153e.m9637a().m9648c());
        stringBuffer.append(C4280i.m10614e(ServiceC4190f.getServiceContext()));
        iM10607c = C4280i.m10607c(ServiceC4190f.getServiceContext());
        if (iM10607c >= 0) {
        }
        string = stringBuffer.toString();
        if (string.length() > C4280i.f10112aN) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9732a(Bundle bundle) {
        C4147b.m9579a().m9586a(bundle, 406);
    }

    /* renamed from: a */
    public void m9738a(String str) throws JSONException, NumberFormatException {
        if (this.f9210g) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.has("content") ? jSONObject.getJSONObject("content") : null;
            if (jSONObject2 == null || !jSONObject2.has("imo")) {
                return;
            }
            Long lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
            int i9 = jSONObject2.getJSONObject("imo").getInt("mv");
            ContentValues contentValues = new ContentValues();
            contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
            contentValues.put("hst", Integer.valueOf(i9));
            SQLiteDatabase sQLiteDatabase = this.f9209f;
            String str2 = "id = \"" + lValueOf + "\"";
            if ((!C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.update("hstdata", contentValues, str2, null) : NBSSQLiteInstrumentation.update(sQLiteDatabase, "hstdata", contentValues, str2, (String[]) null)) <= 0) {
                contentValues.put("id", lValueOf);
                SQLiteDatabase sQLiteDatabase2 = this.f9209f;
                if (C0069s.m32a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.insert(sQLiteDatabase2, "hstdata", (String) null, contentValues);
                } else {
                    sQLiteDatabase2.insert("hstdata", null, contentValues);
                }
            }
        } catch (Exception unused) {
        }
    }
}
