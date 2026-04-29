package com.coralline.sea01;

import android.text.TextUtils;
import com.umeng.analytics.pro.C30777bt;
import dalvik.system.DexClassLoader;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25321i implements InterfaceC25330l {

    /* renamed from: a */
    public final String f96368a;

    /* renamed from: b */
    public final String f96369b;

    /* renamed from: c */
    public final String f96370c;

    /* renamed from: d */
    public final f f96371d;

    /* renamed from: e */
    public final f f96372e;

    /* renamed from: f */
    public final d f96373f;

    /* renamed from: g */
    public InterfaceC25336n f96374g;

    /* renamed from: h */
    public boolean f96375h;

    /* renamed from: i */
    public int f96376i;

    /* renamed from: j */
    public String f96377j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.i$a */
    public class a implements c {
        public a() {
        }

        @Override // com.coralline.sea01.C25321i.c
        /* renamed from: a */
        public String mo103531a() {
            C25321i c25321i = C25321i.this;
            String str = c25321i.f96371d.f96391f;
            return str != null ? str : c25321i.f96372e.f96391f;
        }

        @Override // com.coralline.sea01.C25321i.c
        /* renamed from: b */
        public boolean mo103532b() {
            return C25321i.this.f96371d.m103534b() && C25321i.this.f96372e.m103534b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.i$b */
    public class b implements c {

        /* renamed from: a */
        public String f96379a = null;

        public b() {
        }

        @Override // com.coralline.sea01.C25321i.c
        /* renamed from: a */
        public String mo103531a() {
            return this.f96379a;
        }

        @Override // com.coralline.sea01.C25321i.c
        /* renamed from: b */
        public boolean mo103532b() {
            try {
                C25321i.this.f96372e.m103537d();
                C25321i.this.f96371d.m103537d();
                ClassLoader classLoader = C25321i.class.getClassLoader();
                String str = C25348r.f96470g.f96472a.getApplicationInfo().nativeLibraryDir;
                if (TextUtils.isEmpty(C25337n0.m103570a("isFirstOverlay", true))) {
                    C25337n0.m103572a("K_FLOW_CONTROL_V1");
                    C25337n0.m103575a("isFirstOverlay", C40111a.f146200j, true);
                }
                f fVar = C25321i.this.f96371d;
                DexClassLoader dexClassLoader = new DexClassLoader(fVar.f96388c, fVar.f96389d, str, classLoader);
                C25348r.f96470g.m103605a(C25321i.this.f96371d.m103537d(), C25321i.this.f96372e.m103537d());
                if (C25328k0.m103558b().m103559a()) {
                    return false;
                }
                C25342p.m103589a().m103591a(dexClassLoader, C25321i.this.f96372e.f96388c);
                return true;
            } catch (Exception e11) {
                this.f96379a = e11.getMessage();
                return false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.i$c */
    public interface c {
        /* renamed from: a */
        String mo103531a();

        /* renamed from: b */
        boolean mo103532b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.i$d */
    public class d extends e {

        /* renamed from: c */
        public final String f96381c;

        /* renamed from: d */
        public String f96382d = null;

        /* renamed from: e */
        public JSONObject f96383e = null;

        /* renamed from: f */
        public String f96384f;

        public d(String str) {
            this.f96381c = str;
        }

        @Override // com.coralline.sea01.C25321i.e
        /* renamed from: a */
        public boolean mo103533a() {
            String strMo103567c = C25321i.this.f96374g.mo103567c();
            this.f96382d = strMo103567c;
            if (strMo103567c == null) {
                this.f96384f = C25321i.this.f96374g.mo103563a();
                return false;
            }
            C25291a.m103473a("doLoad raw = ").append(this.f96382d);
            try {
                this.f96383e = new JSONObject(C25325j0.m103543a(this.f96382d));
                if (!C25321i.this.f96375h) {
                    return true;
                }
                C25337n0.m103575a(this.f96381c, this.f96382d, false);
                return true;
            } catch (Exception e11) {
                StringBuilder sbM103473a = C25291a.m103473a("descriptor decrypt error or not a valid json : ");
                sbM103473a.append(e11.getMessage());
                this.f96384f = sbM103473a.toString();
                return false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.i$e */
    public static abstract class e {

        /* renamed from: a */
        public boolean f96386a = false;

        /* renamed from: b */
        public boolean f96387b = false;

        /* renamed from: a */
        public abstract boolean mo103533a();

        /* renamed from: b */
        public boolean m103534b() {
            if (!this.f96386a) {
                this.f96387b = mo103533a();
                this.f96386a = true;
            }
            return this.f96387b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.i$f */
    public class f extends e {

        /* renamed from: c */
        public final String f96388c;

        /* renamed from: d */
        public final String f96389d;

        /* renamed from: e */
        public String f96390e;

        /* renamed from: f */
        public String f96391f;

        @Override // com.coralline.sea01.C25321i.e
        /* renamed from: a */
        public boolean mo103533a() throws Throwable {
            String strOptString;
            File file;
            BufferedOutputStream bufferedOutputStream;
            C25321i c25321i = C25321i.this;
            if (!c25321i.f96375h) {
                return true;
            }
            byte[] bArrMo103564a = c25321i.f96374g.mo103564a(this.f96390e);
            if (bArrMo103564a == null || bArrMo103564a.length == 0) {
                this.f96391f = this.f96390e + " reader error : " + C25321i.this.f96374g.mo103563a();
                return false;
            }
            C25291a.m103473a("doLoad readerTag = ").append(this.f96390e);
            if (C25354t.m103645b(bArrMo103564a) == null) {
                this.f96391f = this.f96390e + " calculate md5 failed";
                return false;
            }
            C25291a.m103473a("checksum fileLocation = ").append(this.f96388c);
            BufferedOutputStream bufferedOutputStream2 = null;
            if (this.f96388c.endsWith(".so")) {
                JSONObject jSONObject = C25321i.this.f96373f.f96383e;
                StringBuilder sbM103473a = C25291a.m103473a("md5_");
                sbM103473a.append(C25321i.this.f96370c);
                strOptString = jSONObject.optString(sbM103473a.toString());
            } else {
                strOptString = this.f96388c.endsWith(".dex") ? C25321i.this.f96373f.f96383e.optString("md5_java") : null;
            }
            if (strOptString == null) {
                this.f96391f = this.f96390e + " get expect md5 from descriptor failed";
                return false;
            }
            if (!m103536c()) {
                return false;
            }
            try {
                try {
                    if (this.f96388c.endsWith(".dex")) {
                        file = new File(this.f96388c);
                        if (file.exists()) {
                            file.delete();
                        }
                    } else {
                        file = null;
                    }
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.f96388c));
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                bufferedOutputStream.write(bArrMo103564a);
                bufferedOutputStream.flush();
                if (file != null) {
                    file.setReadOnly();
                }
                try {
                    bufferedOutputStream.close();
                    return true;
                } catch (Exception e12) {
                    this.f96391f = this.f96388c + " write error : " + e12.getMessage();
                    return true;
                }
            } catch (Exception e13) {
                e = e13;
                bufferedOutputStream2 = bufferedOutputStream;
                this.f96391f = this.f96388c + " write error : " + e.getMessage();
                if (bufferedOutputStream2 != null) {
                    try {
                        bufferedOutputStream2.close();
                    } catch (Exception e14) {
                        this.f96391f = this.f96388c + " write error : " + e14.getMessage();
                    }
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream2 = bufferedOutputStream;
                if (bufferedOutputStream2 != null) {
                    try {
                        bufferedOutputStream2.close();
                    } catch (Exception e15) {
                        this.f96391f = this.f96388c + " write error : " + e15.getMessage();
                    }
                }
                throw th;
            }
        }

        public f(String str, String str2) {
            if (!str2.endsWith(".so") && !str2.endsWith(".dex")) {
                throw new RuntimeException("loadable name invalid : " + str2);
            }
            this.f96388c = C25321i.this.f96368a + "/" + str2;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C25321i.this.f96368a);
            sb2.append("/.opt");
            this.f96389d = sb2.toString();
            this.f96390e = str;
        }

        /* renamed from: c */
        public final boolean m103536c() {
            StringBuilder sb2;
            String str;
            File file = new File(C25321i.this.f96368a);
            if (file.isDirectory() || file.mkdir()) {
                file = new File(this.f96389d);
                if (file.isDirectory() || file.mkdir()) {
                    return true;
                }
                sb2 = new StringBuilder();
                sb2.append(this.f96390e);
                str = " optimal directory create failed at ";
            } else {
                sb2 = new StringBuilder();
                sb2.append(this.f96390e);
                str = " storage directory create failed at ";
            }
            sb2.append(str);
            sb2.append(file);
            this.f96391f = sb2.toString();
            return false;
        }

        /* renamed from: d */
        public int m103537d() {
            JSONObject jSONObject;
            if (this.f96388c.endsWith(".so")) {
                JSONObject jSONObject2 = C25321i.this.f96373f.f96383e;
                if (jSONObject2 == null) {
                    return -1;
                }
                return jSONObject2.optInt(C30777bt.f118017bn, -1);
            }
            if (!this.f96388c.endsWith(".dex") || (jSONObject = C25321i.this.f96373f.f96383e) == null) {
                return -1;
            }
            return jSONObject.optInt("java_ver", -1);
        }

        /* renamed from: a */
        public boolean m103535a(f fVar) {
            if (!m103534b() || !fVar.m103536c()) {
                return false;
            }
            if (C25354t.m103641a(this.f96388c, fVar.f96388c)) {
                fVar.f96390e = this.f96390e;
                fVar.f96386a = this.f96386a;
                fVar.f96387b = this.f96387b;
                return true;
            }
            StringBuilder sbM103473a = C25291a.m103473a("loadable writeTo form <");
            sbM103473a.append(this.f96388c);
            sbM103473a.append("> to <");
            sbM103473a.append(fVar.f96388c);
            sbM103473a.append("> failed.");
            return false;
        }
    }

    /* renamed from: a */
    public int m103521a(InterfaceC25330l interfaceC25330l) {
        if (!m103524a("compare", 2) || !(interfaceC25330l instanceof C25321i)) {
            return 10013;
        }
        C25321i c25321i = (C25321i) interfaceC25330l;
        int iM103537d = this.f96371d.m103537d();
        int iM103537d2 = this.f96372e.m103537d();
        int iM103537d3 = c25321i.f96371d.m103537d();
        int iM103537d4 = c25321i.f96372e.m103537d();
        String.format(Locale.CHINA, "Extension version comparing<%s>(so : %d, java : %d), <%s>(so : %d, java : %d)", this.f96369b, Integer.valueOf(iM103537d2), Integer.valueOf(iM103537d), c25321i.f96369b, Integer.valueOf(iM103537d4), Integer.valueOf(iM103537d3));
        if (iM103537d == -1 || iM103537d2 == -1 || iM103537d3 == -1 || iM103537d4 == -1) {
            return 10013;
        }
        return (iM103537d == iM103537d3 && iM103537d2 == iM103537d4) ? 10013 : 10010;
    }

    /* renamed from: b */
    public boolean m103525b() {
        if (!m103524a("loadDescriptor", 1)) {
            return false;
        }
        if (this.f96376i > 2) {
            return true;
        }
        if (this.f96373f.m103534b()) {
            this.f96376i = 2;
            return true;
        }
        this.f96376i = -1;
        this.f96377j = this.f96369b + " extension error (loadDescriptor->" + this.f96373f.f96384f + ")";
        return false;
    }

    /* renamed from: a */
    public final boolean m103523a(c cVar, String str, int i11) {
        if (!m103524a(str, i11)) {
            return false;
        }
        int i12 = i11 + 1;
        if (this.f96376i > i12) {
            return true;
        }
        if (cVar.mo103532b()) {
            this.f96376i = i12;
            return true;
        }
        this.f96376i = -1;
        this.f96377j = this.f96369b + " extension error (" + str + "->" + cVar.mo103531a() + ")";
        return false;
    }

    /* renamed from: c */
    public boolean m103527c() {
        return m103523a(new b(), "run", 3);
    }

    /* renamed from: d */
    public boolean m103528d() {
        return this.f96376i >= 0;
    }

    /* renamed from: e */
    public boolean m103529e() {
        return m103523a(new a(), "verifyAndLoadBody", 2);
    }

    /* renamed from: f */
    public boolean m103530f() {
        if (!m103524a("verifyReader", 0)) {
            return false;
        }
        if (this.f96376i > 1) {
            return true;
        }
        if (this.f96374g.mo103565b()) {
            this.f96376i = 1;
            return true;
        }
        this.f96376i = -1;
        this.f96377j = this.f96369b + " extension error (verifyReader->" + this.f96374g.mo103563a() + ")";
        return false;
    }

    public C25321i(InterfaceC25336n interfaceC25336n, String str, String str2, String str3, List<String> list, boolean z11, String str4) {
        this.f96374g = interfaceC25336n;
        this.f96368a = str2;
        this.f96369b = str4;
        this.f96370c = str;
        if (list.size() == 2) {
            int i11 = !list.get(0).endsWith(".dex") ? 1 : 0;
            int i12 = 1 - i11;
            this.f96371d = new f(list.get(i11), list.get(i11));
            this.f96372e = new f(list.get(i12), list.get(i12));
            this.f96373f = new d(str3);
            this.f96376i = 0;
            this.f96375h = z11;
            this.f96377j = null;
            return;
        }
        throw new RuntimeException("invalid number of loadable files");
    }

    /* renamed from: a */
    public final boolean m103524a(String str, int i11) {
        if (this.f96376i >= i11) {
            return true;
        }
        this.f96377j = this.f96369b + "extension call \"" + str + "\" in unexpected status : " + this.f96376i;
        return false;
    }

    /* renamed from: a */
    public void m103522a() {
        StringBuilder sbM103473a = C25291a.m103473a("delete ");
        sbM103473a.append(this.f96369b);
        sbM103473a.append(" extension");
        C25337n0.m103572a(this.f96373f.f96381c);
        C25354t.m103637a(this.f96368a);
        this.f96376i = -2;
    }

    /* renamed from: b */
    public boolean m103526b(InterfaceC25330l interfaceC25330l) {
        boolean z11 = false;
        if (!m103524a("writeTo", 3) || !(interfaceC25330l instanceof C25321i)) {
            return false;
        }
        C25321i c25321i = (C25321i) interfaceC25330l;
        d dVar = this.f96373f;
        d dVar2 = c25321i.f96373f;
        if (dVar.m103534b()) {
            if (C25337n0.m103575a(dVar2.f96381c, dVar.f96382d, false)) {
                dVar2.f96382d = dVar.f96382d;
                dVar2.f96383e = dVar.f96383e;
                if (this.f96372e.m103535a(c25321i.f96372e) && this.f96371d.m103535a(c25321i.f96371d)) {
                    z11 = true;
                }
            } else {
                StringBuilder sbM103473a = C25291a.m103473a("descriptor writeTo form <");
                sbM103473a.append(dVar.f96381c);
                sbM103473a.append("> to <");
                sbM103473a.append(dVar2.f96381c);
                sbM103473a.append("> failed.");
            }
        }
        StringBuilder sbM103473a2 = C25291a.m103473a("writing extension form <");
        sbM103473a2.append(this.f96369b);
        sbM103473a2.append("> to <");
        sbM103473a2.append(c25321i.f96369b);
        sbM103473a2.append("> : ");
        sbM103473a2.append(z11 ? "SUCCESS" : "FAILED");
        return z11;
    }
}
