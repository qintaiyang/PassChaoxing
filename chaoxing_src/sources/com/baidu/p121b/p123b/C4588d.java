package com.baidu.p121b.p123b;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.baidu.p121b.C4624h;
import com.baidu.p121b.p123b.AbstractC4585a;
import com.baidu.p121b.p130e.C4618a;
import com.baidu.p121b.p131f.C4621b;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
import p921rh.C39569b;

/* renamed from: com.baidu.b.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4588d extends AbstractC4585a {

    /* renamed from: d */
    C4618a.a f10023d;

    /* renamed from: e */
    private a f10024e;

    /* renamed from: com.baidu.b.b.d$a */
    public class a {

        /* renamed from: c */
        private long f10027c;

        /* renamed from: d */
        private C4624h.a f10028d;

        /* renamed from: e */
        private boolean f10029e;

        /* renamed from: g */
        private int f10031g;

        /* renamed from: b */
        private C4621b f10026b = new C4621b();

        /* renamed from: f */
        private boolean f10030f = true;

        /* renamed from: a */
        public long m12422a() {
            return this.f10027c;
        }

        public a() {
        }

        /* renamed from: a */
        public boolean m12423a(PackageInfo packageInfo) {
            String strM12562a = C4588d.this.f10023d.m12560a(new File(packageInfo.applicationInfo.dataDir)).m12562a("pub.dat", true);
            this.f10030f = false;
            return m12421a(strM12562a);
        }

        /* renamed from: b */
        public C4624h.a m12424b() {
            return this.f10028d;
        }

        /* renamed from: a */
        private boolean m12421a(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.f10027c = jSONObject.getLong("pub_lst_ts");
                    this.f10028d = C4624h.m12591a(jSONObject.getString("pub_info"));
                    this.f10031g = jSONObject.getInt("d_form_ver");
                    this.f10029e = false;
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }

    /* renamed from: com.baidu.b.b.d$b */
    public class b extends AbstractC4585a.b {

        /* renamed from: b */
        private int f10033b;

        /* renamed from: c */
        private String f10034c;

        /* renamed from: d */
        private long f10035d;

        /* renamed from: e */
        private long f10036e;

        /* renamed from: f */
        private long f10037f;

        /* renamed from: g */
        private C4624h.a f10038g;

        /* renamed from: a */
        public void m12425a(a aVar) {
            m12427a(aVar.m12424b());
            m12429b(aVar.m12422a());
        }

        @Override // com.baidu.p121b.p123b.AbstractC4585a.b
        /* renamed from: b */
        public void mo12413b(JSONObject jSONObject) throws JSONException {
            jSONObject.put("pkg", this.f10034c);
            jSONObject.put("last_fe_ts", this.f10035d);
            jSONObject.put("tar_pkg_lst_pub_ts", this.f10036e);
            jSONObject.put(C39569b.a.f143600m, this.f10038g.m12607a());
            jSONObject.put("tar_pkg_lst_up_ts", this.f10037f);
            jSONObject.put("d_form_ver", 1);
        }

        /* renamed from: c */
        public String m12430c() {
            return this.f10034c;
        }

        public b(String str) {
            super(C4588d.this.f10023d, str);
        }

        @Override // com.baidu.p121b.p123b.AbstractC4585a.b
        /* renamed from: a */
        public void mo12410a(JSONObject jSONObject) throws JSONException {
            this.f10034c = jSONObject.getString("pkg");
            this.f10036e = jSONObject.getInt("tar_pkg_lst_pub_ts");
            this.f10035d = jSONObject.getLong("last_fe_ts");
            this.f10038g = C4624h.m12591a(jSONObject.getString(C39569b.a.f143600m));
            this.f10037f = jSONObject.getLong("tar_pkg_lst_up_ts");
            this.f10033b = jSONObject.getInt("d_form_ver");
        }

        /* renamed from: b */
        public boolean m12429b(long j11) {
            if (this.f10036e == j11) {
                return false;
            }
            this.f10036e = j11;
            m12411a(true);
            return true;
        }

        /* renamed from: c */
        public boolean m12431c(long j11) {
            if (this.f10037f == j11) {
                return false;
            }
            this.f10037f = j11;
            m12411a(true);
            return true;
        }

        /* renamed from: d */
        public C4624h.a m12432d() {
            return this.f10038g;
        }

        /* renamed from: e */
        public long m12433e() {
            return this.f10037f;
        }

        /* renamed from: a */
        public boolean m12426a(long j11) {
            if (this.f10035d == j11) {
                return false;
            }
            this.f10035d = j11;
            m12411a(true);
            return true;
        }

        /* renamed from: a */
        public boolean m12427a(C4624h.a aVar) {
            if (aVar.equals(this.f10038g)) {
                return false;
            }
            this.f10038g = aVar;
            m12411a(true);
            return true;
        }

        /* renamed from: a */
        public boolean m12428a(String str) {
            if (str.equals(this.f10034c)) {
                return false;
            }
            this.f10034c = str;
            m12411a(true);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[PHI: r2
  0x0042: PHI (r2v1 com.baidu.b.b.d$b) = (r2v0 com.baidu.b.b.d$b), (r2v2 com.baidu.b.b.d$b), (r2v2 com.baidu.b.b.d$b) binds: [B:11:0x001b, B:13:0x002d, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.baidu.p121b.p123b.AbstractC4585a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC4585a.e mo12405a(String str, AbstractC4585a.d dVar) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        C4624h.a aVarM12424b;
        b bVar = null;
        try {
            packageInfo = this.f10007b.f10011a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            return AbstractC4585a.e.m12416a(-2);
        }
        if (dVar.f10017a) {
            bVar = new b(str);
            bVar.m12412a();
            if (str.equals(bVar.m12430c()) && packageInfo.lastUpdateTime == bVar.m12433e()) {
                aVarM12424b = bVar.m12432d();
            } else {
                a aVar = new a();
                if (!aVar.m12423a(packageInfo)) {
                    return AbstractC4585a.e.m12416a(-2);
                }
                if (dVar.f10017a && bVar != null) {
                    bVar.m12425a(aVar);
                    bVar.m12426a(System.currentTimeMillis());
                    bVar.m12431c(packageInfo.lastUpdateTime);
                    bVar.m12428a(str);
                    bVar.m12414b();
                }
                aVarM12424b = aVar.m12424b();
            }
        }
        return AbstractC4585a.e.m12417a(aVarM12424b);
    }

    public C4588d() {
        super("isc", 8000000L);
        this.f10024e = new a();
    }

    @Override // com.baidu.p121b.p123b.AbstractC4585a
    /* renamed from: a */
    public void mo12408a(AbstractC4585a.c cVar) {
        this.f10023d = this.f10008c.m12561a("isc");
    }
}
