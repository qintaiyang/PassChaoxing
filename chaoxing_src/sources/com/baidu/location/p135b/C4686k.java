package com.baidu.location.p135b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import androidx.activity.C0264s;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.p139f.C4717a;
import com.baidu.location.p139f.C4764d;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p139f.C4776k;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4801d;
import com.baidu.location.p143h.C4806i;
import com.googlecode.mp4parser.boxes.dece.BaseLocationBox;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

@NBSInstrumented
/* renamed from: com.baidu.location.b.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4686k {

    /* renamed from: d */
    private static C4686k f10932d;

    /* renamed from: c */
    private static Object f10931c = new Object();

    /* renamed from: e */
    private static final String f10933e = C4806i.m13899g() + "/hst.db";

    /* renamed from: f */
    private SQLiteDatabase f10936f = null;

    /* renamed from: g */
    private boolean f10937g = false;

    /* renamed from: a */
    a f10934a = null;

    /* renamed from: b */
    a f10935b = null;

    /* renamed from: h */
    private String f10938h = null;

    /* renamed from: i */
    private int f10939i = -2;

    @NBSInstrumented
    /* renamed from: com.baidu.location.b.k$a */
    public class a extends AbstractC4804g {

        /* renamed from: b */
        private String f10941b = null;

        /* renamed from: c */
        private String f10942c = null;

        /* renamed from: d */
        private boolean f10943d = true;

        /* renamed from: e */
        private boolean f10944e = false;

        /* renamed from: a */
        public void m13024a(String str, String str2) {
            if (C4686k.this.f10937g) {
                return;
            }
            C4686k.this.f10937g = true;
            this.f10941b = str;
            if (C4688m.m13032a().m13035b()) {
                this.f10942c = str2 + "&enc=2";
            } else {
                this.f10942c = str2;
            }
            ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
            if (executorServiceM13171c != null) {
                m13859a(executorServiceM13171c, C4801d.f11733c);
            } else {
                m13863e(C4801d.f11733c);
            }
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            this.f11766dO = 1;
            String strM13748t = C4768f.m13694a().m13748t();
            if (strM13748t != null) {
                this.f11775dX = Jni.encodeTp4(strM13748t);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f10942c);
            this.f10942c = null;
            this.f11769dR.put(BaseLocationBox.TYPE, strEncodeTp4);
        }

        public a() {
            this.f11769dR = new HashMap();
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
        
            r10 = r9.f11767dP;
         */
        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo12653a(boolean z11) throws NumberFormatException {
            String strM13896e;
            if (z11 && strM13896e != null) {
                try {
                    if (strM13896e.contains("enc") && C4688m.m13032a().m13035b()) {
                        try {
                            JSONObject jSONObject = new JSONObject(strM13896e);
                            if (jSONObject.has("enc")) {
                                strM13896e = C4688m.m13032a().m13034b(jSONObject.getString("enc"));
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                    if (strM13896e.contains("enc3")) {
                        strM13896e = C4806i.m13896e(strM13896e);
                    }
                    if (this.f10943d) {
                        JSONObject jSONObject2 = new JSONObject(strM13896e);
                        JSONObject jSONObject3 = jSONObject2.has("content") ? jSONObject2.getJSONObject("content") : null;
                        if (jSONObject3 != null && jSONObject3.has("imo")) {
                            Long lValueOf = Long.valueOf(jSONObject3.getJSONObject("imo").getString("mac"));
                            int i11 = jSONObject3.getJSONObject("imo").getInt("mv");
                            if (Jni.encode3(this.f10941b).longValue() == lValueOf.longValue()) {
                                ContentValues contentValues = new ContentValues();
                                contentValues.put(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                contentValues.put("hst", Integer.valueOf(i11));
                                try {
                                    SQLiteDatabase sQLiteDatabase = C4686k.this.f10936f;
                                    String str = "id = \"" + lValueOf + "\"";
                                    if ((!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update("hstdata", contentValues, str, null) : NBSSQLiteInstrumentation.update(sQLiteDatabase, "hstdata", contentValues, str, null)) <= 0) {
                                        contentValues.put("id", lValueOf);
                                        SQLiteDatabase sQLiteDatabase2 = C4686k.this.f10936f;
                                        if (C0264s.m968a(sQLiteDatabase2)) {
                                            NBSSQLiteInstrumentation.insert(sQLiteDatabase2, "hstdata", null, contentValues);
                                        } else {
                                            sQLiteDatabase2.insert("hstdata", null, contentValues);
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                                Bundle bundle = new Bundle();
                                bundle.putByteArray("mac", this.f10941b.getBytes());
                                bundle.putInt("hotspot", i11);
                                C4686k.this.m13013a(bundle);
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
            } else if (this.f10943d) {
                C4686k.this.m13018f();
            }
            Map<String, Object> map = this.f11769dR;
            if (map != null) {
                map.clear();
            }
            C4686k.this.f10937g = false;
        }
    }

    /* renamed from: b */
    public void m13020b() {
        try {
            File file = new File(f10933e);
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.f10936f = sQLiteDatabaseOpenOrCreateDatabase;
                if (C0264s.m968a(sQLiteDatabaseOpenOrCreateDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "CREATE TABLE IF NOT EXISTS hstdata(id Long PRIMARY KEY,hst INT,tt INT);");
                } else {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS hstdata(id Long PRIMARY KEY,hst INT,tt INT);");
                }
                this.f10936f.setVersion(1);
            }
        } catch (Exception unused) {
            this.f10936f = null;
        }
    }

    /* renamed from: c */
    public void m13021c() {
        SQLiteDatabase sQLiteDatabase = this.f10936f;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            } finally {
                this.f10936f = null;
            }
        }
    }

    /* renamed from: d */
    public synchronized int m13022d() {
        int i11;
        int i12 = -3;
        if (this.f10937g) {
            return -3;
        }
        try {
            if (C4768f.m13694a().m13741m() && this.f10936f != null) {
                WifiInfo wifiInfoM13746r = C4768f.m13694a().m13746r();
                Cursor cursorRawQuery = null;
                String strM13715a = C4768f.m13694a().m13715a(wifiInfoM13746r, (String) null);
                if (wifiInfoM13746r != null && strM13715a != null) {
                    String strReplace = strM13715a.replace(Constants.COLON_SEPARATOR, "");
                    Long lEncode3 = Jni.encode3(strReplace);
                    String str = this.f10938h;
                    if (str == null || !strReplace.equals(str) || (i11 = this.f10939i) <= -2) {
                        try {
                            SQLiteDatabase sQLiteDatabase = this.f10936f;
                            String[] strArr = {String.valueOf(lEncode3)};
                            cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery("select * from hstdata where id = ?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "select * from hstdata where id = ?", strArr);
                            if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                                i12 = -2;
                            } else {
                                i12 = cursorRawQuery.getInt(1);
                                this.f10938h = strReplace;
                                this.f10939i = i12;
                            }
                        } catch (Exception unused) {
                            if (cursorRawQuery != null) {
                            }
                        } catch (Throwable th2) {
                            if (cursorRawQuery != null) {
                                try {
                                    cursorRawQuery.close();
                                } catch (Exception unused2) {
                                }
                            }
                            throw th2;
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } else {
                        i12 = i11;
                    }
                }
            }
        } catch (Exception unused3) {
        }
        this.f10939i = i12;
        return i12;
    }

    /* renamed from: a */
    public static C4686k m13011a() {
        C4686k c4686k;
        synchronized (f10931c) {
            try {
                if (f10932d == null) {
                    f10932d = new C4686k();
                }
                c4686k = f10932d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4686k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m13018f() {
        Bundle bundle = new Bundle();
        bundle.putInt("hotspot", -1);
        m13013a(bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0099 A[EXC_TOP_SPLITTER, PHI: r3 r4
  0x0099: PHI (r3v3 android.database.Cursor) = (r3v2 android.database.Cursor), (r3v4 android.database.Cursor) binds: [B:40:0x00a7, B:32:0x0097] A[DONT_GENERATE, DONT_INLINE]
  0x0099: PHI (r4v1 boolean) = (r4v0 boolean), (r4v4 boolean) binds: [B:40:0x00a7, B:32:0x0097] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m13023e() {
        WifiInfo wifiInfoM13746r;
        if (this.f10937g) {
            return;
        }
        try {
            if (!C4768f.m13694a().m13741m() || this.f10936f == null || (wifiInfoM13746r = C4768f.m13694a().m13746r()) == null || wifiInfoM13746r.getBSSID() == null) {
                m13018f();
                return;
            }
            String strReplace = wifiInfoM13746r.getBSSID().replace(Constants.COLON_SEPARATOR, "");
            Long lEncode3 = Jni.encode3(strReplace);
            Cursor cursorRawQuery = null;
            boolean z11 = false;
            try {
                SQLiteDatabase sQLiteDatabase = this.f10936f;
                String[] strArr = {String.valueOf(lEncode3)};
                cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery("select * from hstdata where id = ?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "select * from hstdata where id = ?", strArr);
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                }
            } catch (Throwable th2) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th2;
            }
            if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                z11 = true;
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused3) {
                    }
                }
            } else {
                int i11 = cursorRawQuery.getInt(1);
                if ((System.currentTimeMillis() / 1000) - cursorRawQuery.getInt(2) > 259200) {
                    z11 = true;
                    if (cursorRawQuery != null) {
                    }
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("mac", strReplace.getBytes());
                    bundle.putInt("hotspot", i11);
                    m13013a(bundle);
                    if (cursorRawQuery != null) {
                    }
                }
            }
            if (z11) {
                if (this.f10934a == null) {
                    this.f10934a = new a();
                }
                a aVar = this.f10934a;
                if (aVar != null) {
                    aVar.m13024a(strReplace, m13012a(true));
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
    private String m13012a(boolean z11) {
        String strM13745q;
        int iM13888c;
        String string;
        C4717a c4717aM13734f = C4768f.m13694a().m13734f();
        C4776k c4776kM13749u = C4768f.m13694a().m13749u();
        StringBuffer stringBuffer = new StringBuffer(1024);
        if (c4717aM13734f != null && c4717aM13734f.m13484b()) {
            stringBuffer.append(C4768f.m13694a().m13724b(c4717aM13734f));
        }
        if (c4776kM13749u == null || c4776kM13749u.m13783a() <= 1) {
            strM13745q = C4768f.m13694a().m13745q();
            if (strM13745q != null) {
            }
            if (z11) {
                stringBuffer.append("&imo=1");
            }
            stringBuffer.append(C4764d.m13612a().m13686n());
            stringBuffer.append(C4797b.m13822a().m13824a(false));
            stringBuffer.append(C4673b.m12860a().m12878d());
            stringBuffer.append(C4679e.m12918a().m12929c());
            stringBuffer.append(C4806i.m13895e(ServiceC4716f.getServiceContext()));
            iM13888c = C4806i.m13888c(ServiceC4716f.getServiceContext());
            if (iM13888c >= 0) {
                stringBuffer.append("&lmd=");
                stringBuffer.append(iM13888c);
            }
            string = stringBuffer.toString();
            if (string.length() > C4806i.f11839aN) {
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
        strM13745q = C4768f.m13694a().m13714a(15, false, c4776kM13749u, C4806i.f11876ay);
        stringBuffer.append(strM13745q);
        if (z11) {
        }
        stringBuffer.append(C4764d.m13612a().m13686n());
        stringBuffer.append(C4797b.m13822a().m13824a(false));
        stringBuffer.append(C4673b.m12860a().m12878d());
        stringBuffer.append(C4679e.m12918a().m12929c());
        stringBuffer.append(C4806i.m13895e(ServiceC4716f.getServiceContext()));
        iM13888c = C4806i.m13888c(ServiceC4716f.getServiceContext());
        if (iM13888c >= 0) {
        }
        string = stringBuffer.toString();
        if (string.length() > C4806i.f11839aN) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13013a(Bundle bundle) {
        C4673b.m12860a().m12867a(bundle, 406);
    }

    /* renamed from: a */
    public void m13019a(String str) throws NumberFormatException {
        if (this.f10937g) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.has("content") ? jSONObject.getJSONObject("content") : null;
            if (jSONObject2 == null || !jSONObject2.has("imo")) {
                return;
            }
            Long lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
            int i11 = jSONObject2.getJSONObject("imo").getInt("mv");
            ContentValues contentValues = new ContentValues();
            contentValues.put(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
            contentValues.put("hst", Integer.valueOf(i11));
            SQLiteDatabase sQLiteDatabase = this.f10936f;
            String str2 = "id = \"" + lValueOf + "\"";
            if ((!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update("hstdata", contentValues, str2, null) : NBSSQLiteInstrumentation.update(sQLiteDatabase, "hstdata", contentValues, str2, null)) <= 0) {
                contentValues.put("id", lValueOf);
                SQLiteDatabase sQLiteDatabase2 = this.f10936f;
                if (C0264s.m968a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.insert(sQLiteDatabase2, "hstdata", null, contentValues);
                } else {
                    sQLiteDatabase2.insert("hstdata", null, contentValues);
                }
            }
        } catch (Exception unused) {
        }
    }
}
