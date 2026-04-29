package com.baidu.p088b.p090b;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.baidu.p088b.C4098h;
import com.baidu.p088b.p090b.AbstractC4059a;
import com.baidu.p088b.p097e.C4092a;
import com.baidu.p088b.p098f.C4095b;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.b.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4062d extends AbstractC4059a {

    /* renamed from: d */
    C4092a.a f8296d;

    /* renamed from: e */
    private a f8297e;

    /* renamed from: com.baidu.b.b.d$a */
    public class a {

        /* renamed from: c */
        private long f8300c;

        /* renamed from: d */
        private C4098h.a f8301d;

        /* renamed from: e */
        private boolean f8302e;

        /* renamed from: g */
        private int f8304g;

        /* renamed from: b */
        private C4095b f8299b = new C4095b();

        /* renamed from: f */
        private boolean f8303f = true;

        /* renamed from: a */
        public long m9141a() {
            return this.f8300c;
        }

        public a() {
        }

        /* renamed from: a */
        public boolean m9142a(PackageInfo packageInfo) {
            String strM9281a = C4062d.this.f8296d.m9279a(new File(packageInfo.applicationInfo.dataDir)).m9281a("pub.dat", true);
            this.f8303f = false;
            return m9140a(strM9281a);
        }

        /* renamed from: b */
        public C4098h.a m9143b() {
            return this.f8301d;
        }

        /* renamed from: a */
        private boolean m9140a(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.f8300c = jSONObject.getLong("pub_lst_ts");
                    this.f8301d = C4098h.m9310a(jSONObject.getString("pub_info"));
                    this.f8304g = jSONObject.getInt("d_form_ver");
                    this.f8302e = false;
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }

    /* renamed from: com.baidu.b.b.d$b */
    public class b extends AbstractC4059a.b {

        /* renamed from: b */
        private int f8306b;

        /* renamed from: c */
        private String f8307c;

        /* renamed from: d */
        private long f8308d;

        /* renamed from: e */
        private long f8309e;

        /* renamed from: f */
        private long f8310f;

        /* renamed from: g */
        private C4098h.a f8311g;

        /* renamed from: a */
        public void m9144a(a aVar) {
            m9146a(aVar.m9143b());
            m9148b(aVar.m9141a());
        }

        @Override // com.baidu.p088b.p090b.AbstractC4059a.b
        /* renamed from: b */
        public void mo9132b(JSONObject jSONObject) throws JSONException {
            jSONObject.put("pkg", this.f8307c);
            jSONObject.put("last_fe_ts", this.f8308d);
            jSONObject.put("tar_pkg_lst_pub_ts", this.f8309e);
            jSONObject.put("info", this.f8311g.m9326a());
            jSONObject.put("tar_pkg_lst_up_ts", this.f8310f);
            jSONObject.put("d_form_ver", 1);
        }

        /* renamed from: c */
        public String m9149c() {
            return this.f8307c;
        }

        public b(String str) {
            super(C4062d.this.f8296d, str);
        }

        @Override // com.baidu.p088b.p090b.AbstractC4059a.b
        /* renamed from: a */
        public void mo9129a(JSONObject jSONObject) throws JSONException {
            this.f8307c = jSONObject.getString("pkg");
            this.f8309e = jSONObject.getInt("tar_pkg_lst_pub_ts");
            this.f8308d = jSONObject.getLong("last_fe_ts");
            this.f8311g = C4098h.m9310a(jSONObject.getString("info"));
            this.f8310f = jSONObject.getLong("tar_pkg_lst_up_ts");
            this.f8306b = jSONObject.getInt("d_form_ver");
        }

        /* renamed from: b */
        public boolean m9148b(long j9) {
            if (this.f8309e == j9) {
                return false;
            }
            this.f8309e = j9;
            m9130a(true);
            return true;
        }

        /* renamed from: c */
        public boolean m9150c(long j9) {
            if (this.f8310f == j9) {
                return false;
            }
            this.f8310f = j9;
            m9130a(true);
            return true;
        }

        /* renamed from: d */
        public C4098h.a m9151d() {
            return this.f8311g;
        }

        /* renamed from: e */
        public long m9152e() {
            return this.f8310f;
        }

        /* renamed from: a */
        public boolean m9145a(long j9) {
            if (this.f8308d == j9) {
                return false;
            }
            this.f8308d = j9;
            m9130a(true);
            return true;
        }

        /* renamed from: a */
        public boolean m9146a(C4098h.a aVar) {
            if (aVar.equals(this.f8311g)) {
                return false;
            }
            this.f8311g = aVar;
            m9130a(true);
            return true;
        }

        /* renamed from: a */
        public boolean m9147a(String str) {
            if (str.equals(this.f8307c)) {
                return false;
            }
            this.f8307c = str;
            m9130a(true);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[PHI: r2
  0x0042: PHI (r2v1 com.baidu.b.b.d$b) = (r2v0 com.baidu.b.b.d$b), (r2v2 com.baidu.b.b.d$b), (r2v2 com.baidu.b.b.d$b) binds: [B:11:0x001b, B:13:0x002d, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.baidu.p088b.p090b.AbstractC4059a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC4059a.e mo9124a(String str, AbstractC4059a.d dVar) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        C4098h.a aVarM9143b;
        b bVar = null;
        try {
            packageInfo = this.f8280b.f8284a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            return AbstractC4059a.e.m9135a(-2);
        }
        if (dVar.f8290a) {
            bVar = new b(str);
            bVar.m9131a();
            if (str.equals(bVar.m9149c()) && packageInfo.lastUpdateTime == bVar.m9152e()) {
                aVarM9143b = bVar.m9151d();
            } else {
                a aVar = new a();
                if (!aVar.m9142a(packageInfo)) {
                    return AbstractC4059a.e.m9135a(-2);
                }
                if (dVar.f8290a && bVar != null) {
                    bVar.m9144a(aVar);
                    bVar.m9145a(System.currentTimeMillis());
                    bVar.m9150c(packageInfo.lastUpdateTime);
                    bVar.m9147a(str);
                    bVar.m9133b();
                }
                aVarM9143b = aVar.m9143b();
            }
        }
        return AbstractC4059a.e.m9136a(aVarM9143b);
    }

    public C4062d() {
        super("isc", 8000000L);
        this.f8297e = new a();
    }

    @Override // com.baidu.p088b.p090b.AbstractC4059a
    /* renamed from: a */
    public void mo9127a(AbstractC4059a.c cVar) {
        this.f8296d = this.f8281c.m9280a("isc");
    }
}
