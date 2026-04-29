package com.meizu.p365r;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.meizu.p365r.C29014b;
import com.meizu.p366s.C29018a;
import com.meizu.p367t.AbstractC29028j;
import com.meizu.p367t.C29020b;
import com.meizu.p367t.C29021c;
import com.meizu.p367t.C29024f;
import com.meizu.p367t.C29025g;
import com.meizu.p367t.C29026h;
import com.meizu.p367t.C29029k;
import com.meizu.p367t.InterfaceC29019a;
import com.meizu.p368u.InterfaceC29032a;
import com.meizu.p369v.C29035c;
import com.meizu.p371x.C29044g;
import com.meizu.p372y.C29054b;
import java.io.File;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.r.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29014b<T extends C29014b> {

    /* renamed from: I */
    private static final C29025g f109145I = C29025g.m116346a("application/json; charset=utf-8");

    /* renamed from: J */
    private static final C29025g f109146J = C29025g.m116346a("text/x-markdown; charset=utf-8");

    /* renamed from: K */
    private static final Object f109147K = new Object();

    /* renamed from: A */
    private InterfaceC29032a f109148A;

    /* renamed from: B */
    private Bitmap.Config f109149B;

    /* renamed from: C */
    private int f109150C;

    /* renamed from: D */
    private int f109151D;

    /* renamed from: E */
    private ImageView.ScaleType f109152E;

    /* renamed from: F */
    private final Executor f109153F;

    /* renamed from: G */
    private String f109154G;

    /* renamed from: H */
    private Type f109155H;

    /* renamed from: a */
    private final int f109156a;

    /* renamed from: b */
    private final EnumC29016d f109157b;

    /* renamed from: c */
    private final int f109158c;

    /* renamed from: d */
    private final String f109159d;

    /* renamed from: e */
    private int f109160e;

    /* renamed from: f */
    private final Object f109161f;

    /* renamed from: g */
    private EnumC29017e f109162g;

    /* renamed from: h */
    private final HashMap<String, String> f109163h;

    /* renamed from: i */
    private HashMap<String, String> f109164i;

    /* renamed from: j */
    private HashMap<String, String> f109165j;

    /* renamed from: k */
    private HashMap<String, String> f109166k;

    /* renamed from: l */
    private final HashMap<String, String> f109167l;

    /* renamed from: m */
    private final HashMap<String, String> f109168m;

    /* renamed from: n */
    private HashMap<String, File> f109169n;

    /* renamed from: o */
    private String f109170o;

    /* renamed from: p */
    private String f109171p;

    /* renamed from: q */
    private JSONObject f109172q;

    /* renamed from: r */
    private JSONArray f109173r;

    /* renamed from: s */
    private String f109174s;

    /* renamed from: t */
    private byte[] f109175t;

    /* renamed from: u */
    private File f109176u;

    /* renamed from: v */
    private C29025g f109177v;

    /* renamed from: w */
    private InterfaceC29019a f109178w;

    /* renamed from: x */
    private int f109179x;

    /* renamed from: y */
    private boolean f109180y;

    /* renamed from: z */
    private int f109181z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.r.b$a */
    public class a implements InterfaceC29032a {
        public a() {
        }

        @Override // com.meizu.p368u.InterfaceC29032a
        /* renamed from: a */
        public void mo116197a(long j11, long j12) {
            C29014b.this.f109179x = (int) ((100 * j11) / j12);
            if (C29014b.this.f109148A == null || C29014b.this.f109180y) {
                return;
            }
            C29014b.this.f109148A.mo116197a(j11, j12);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.r.b$c */
    public static class c<T extends c> {

        /* renamed from: b */
        private final String f109185b;

        /* renamed from: c */
        private Object f109186c;

        /* renamed from: g */
        private final String f109190g;

        /* renamed from: h */
        private final String f109191h;

        /* renamed from: j */
        private Executor f109193j;

        /* renamed from: k */
        private String f109194k;

        /* renamed from: a */
        private EnumC29016d f109184a = EnumC29016d.MEDIUM;

        /* renamed from: d */
        private final HashMap<String, String> f109187d = new HashMap<>();

        /* renamed from: e */
        private final HashMap<String, String> f109188e = new HashMap<>();

        /* renamed from: f */
        private final HashMap<String, String> f109189f = new HashMap<>();

        /* renamed from: i */
        private int f109192i = 0;

        /* renamed from: a */
        public C29014b m116209a() {
            return new C29014b(this);
        }

        public c(String str, String str2, String str3) {
            this.f109185b = str;
            this.f109190g = str2;
            this.f109191h = str3;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.r.b$d */
    public static class d<T extends d> {

        /* renamed from: c */
        private final String f109197c;

        /* renamed from: d */
        private Object f109198d;

        /* renamed from: e */
        private Bitmap.Config f109199e;

        /* renamed from: f */
        private int f109200f;

        /* renamed from: g */
        private int f109201g;

        /* renamed from: h */
        private ImageView.ScaleType f109202h;

        /* renamed from: l */
        private Executor f109206l;

        /* renamed from: m */
        private String f109207m;

        /* renamed from: a */
        private EnumC29016d f109195a = EnumC29016d.MEDIUM;

        /* renamed from: i */
        private final HashMap<String, String> f109203i = new HashMap<>();

        /* renamed from: j */
        private final HashMap<String, String> f109204j = new HashMap<>();

        /* renamed from: k */
        private final HashMap<String, String> f109205k = new HashMap<>();

        /* renamed from: b */
        private final int f109196b = 0;

        /* renamed from: a */
        public T m116223a(HashMap<String, String> map) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    this.f109204j.put(entry.getKey(), entry.getValue());
                }
            }
            return this;
        }

        public d(String str) {
            this.f109197c = str;
        }

        /* renamed from: a */
        public C29014b m116224a() {
            return new C29014b(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.r.b$e */
    public static class e<T extends e> {

        /* renamed from: b */
        private final String f109209b;

        /* renamed from: c */
        private Object f109210c;

        /* renamed from: j */
        private Executor f109217j;

        /* renamed from: k */
        private String f109218k;

        /* renamed from: l */
        private String f109219l;

        /* renamed from: a */
        private EnumC29016d f109208a = EnumC29016d.MEDIUM;

        /* renamed from: d */
        private final HashMap<String, String> f109211d = new HashMap<>();

        /* renamed from: e */
        private final HashMap<String, String> f109212e = new HashMap<>();

        /* renamed from: f */
        private final HashMap<String, String> f109213f = new HashMap<>();

        /* renamed from: g */
        private final HashMap<String, String> f109214g = new HashMap<>();

        /* renamed from: h */
        private final HashMap<String, File> f109215h = new HashMap<>();

        /* renamed from: i */
        private int f109216i = 0;

        /* renamed from: a */
        public T m116237a(String str, File file) {
            this.f109215h.put(str, file);
            return this;
        }

        /* renamed from: a */
        public T m116238a(HashMap<String, String> map) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    this.f109212e.put(entry.getKey(), entry.getValue());
                }
            }
            return this;
        }

        public e(String str) {
            this.f109209b = str;
        }

        /* renamed from: a */
        public C29014b m116239a() {
            return new C29014b(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.r.b$f */
    public static class f<T extends f> {

        /* renamed from: c */
        private final String f109222c;

        /* renamed from: d */
        private Object f109223d;

        /* renamed from: o */
        private Executor f109234o;

        /* renamed from: p */
        private String f109235p;

        /* renamed from: q */
        private String f109236q;

        /* renamed from: a */
        private EnumC29016d f109220a = EnumC29016d.MEDIUM;

        /* renamed from: e */
        private JSONObject f109224e = null;

        /* renamed from: f */
        private JSONArray f109225f = null;

        /* renamed from: g */
        private String f109226g = null;

        /* renamed from: h */
        private byte[] f109227h = null;

        /* renamed from: i */
        private File f109228i = null;

        /* renamed from: j */
        private final HashMap<String, String> f109229j = new HashMap<>();

        /* renamed from: k */
        private final HashMap<String, String> f109230k = new HashMap<>();

        /* renamed from: l */
        private final HashMap<String, String> f109231l = new HashMap<>();

        /* renamed from: m */
        private final HashMap<String, String> f109232m = new HashMap<>();

        /* renamed from: n */
        private final HashMap<String, String> f109233n = new HashMap<>();

        /* renamed from: b */
        private final int f109221b = 1;

        /* renamed from: a */
        public T m116257a(HashMap<String, String> map) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    this.f109230k.put(entry.getKey(), entry.getValue());
                }
            }
            return this;
        }

        public f(String str) {
            this.f109222c = str;
        }

        /* renamed from: a */
        public C29014b m116258a() {
            return new C29014b(this);
        }
    }

    public C29014b(c cVar) {
        this.f109164i = new HashMap<>();
        this.f109165j = new HashMap<>();
        this.f109166k = new HashMap<>();
        this.f109169n = new HashMap<>();
        this.f109172q = null;
        this.f109173r = null;
        this.f109174s = null;
        this.f109175t = null;
        this.f109176u = null;
        this.f109177v = null;
        this.f109181z = 0;
        this.f109155H = null;
        this.f109158c = 1;
        this.f109156a = 0;
        this.f109157b = cVar.f109184a;
        this.f109159d = cVar.f109185b;
        this.f109161f = cVar.f109186c;
        this.f109170o = cVar.f109190g;
        this.f109171p = cVar.f109191h;
        this.f109163h = cVar.f109187d;
        this.f109167l = cVar.f109188e;
        this.f109168m = cVar.f109189f;
        this.f109181z = cVar.f109192i;
        this.f109153F = cVar.f109193j;
        this.f109154G = cVar.f109194k;
    }

    /* renamed from: b */
    public C29015c m116182b() {
        return C29035c.m116417a(this);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.r.b$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f109183a;

        static {
            int[] iArr = new int[EnumC29017e.values().length];
            f109183a = iArr;
            try {
                iArr[EnumC29017e.JSON_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f109183a[EnumC29017e.JSON_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f109183a[EnumC29017e.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f109183a[EnumC29017e.BITMAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f109183a[EnumC29017e.PREFETCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C29014b(d dVar) {
        this.f109164i = new HashMap<>();
        this.f109165j = new HashMap<>();
        this.f109166k = new HashMap<>();
        this.f109169n = new HashMap<>();
        this.f109172q = null;
        this.f109173r = null;
        this.f109174s = null;
        this.f109175t = null;
        this.f109176u = null;
        this.f109177v = null;
        this.f109181z = 0;
        this.f109155H = null;
        this.f109158c = 0;
        this.f109156a = dVar.f109196b;
        this.f109157b = dVar.f109195a;
        this.f109159d = dVar.f109197c;
        this.f109161f = dVar.f109198d;
        this.f109163h = dVar.f109203i;
        this.f109149B = dVar.f109199e;
        this.f109151D = dVar.f109201g;
        this.f109150C = dVar.f109200f;
        this.f109152E = dVar.f109202h;
        this.f109167l = dVar.f109204j;
        this.f109168m = dVar.f109205k;
        this.f109153F = dVar.f109206l;
        this.f109154G = dVar.f109207m;
    }

    /* renamed from: a */
    public C29015c m116177a() {
        this.f109162g = EnumC29017e.BITMAP;
        return C29035c.m116417a(this);
    }

    /* renamed from: c */
    public C29015c m116183c() {
        this.f109162g = EnumC29017e.JSON_OBJECT;
        return C29035c.m116417a(this);
    }

    /* renamed from: d */
    public C29015c m116184d() {
        this.f109162g = EnumC29017e.STRING;
        return C29035c.m116417a(this);
    }

    /* renamed from: e */
    public InterfaceC29019a m116185e() {
        return this.f109178w;
    }

    /* renamed from: f */
    public String m116186f() {
        return this.f109170o;
    }

    /* renamed from: g */
    public String m116187g() {
        return this.f109171p;
    }

    /* renamed from: h */
    public C29021c m116188h() {
        C29021c.b bVar = new C29021c.b();
        try {
            for (Map.Entry<String, String> entry : this.f109163h.entrySet()) {
                bVar.m116289a(entry.getKey(), entry.getValue());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return bVar.m116290a();
    }

    /* renamed from: i */
    public int m116189i() {
        return this.f109156a;
    }

    /* renamed from: j */
    public AbstractC29028j m116190j() {
        C29026h.a aVarM116351a = new C29026h.a().m116351a(C29026h.f109300j);
        try {
            for (Map.Entry<String, String> entry : this.f109166k.entrySet()) {
                aVarM116351a.m116350a(C29021c.m116279a("Content-Disposition", "form-data; name=\"" + entry.getKey() + "\""), AbstractC29028j.m116381a((C29025g) null, entry.getValue()));
            }
            for (Map.Entry<String, File> entry2 : this.f109169n.entrySet()) {
                if (entry2.getValue() != null) {
                    String name = entry2.getValue().getName();
                    aVarM116351a.m116350a(C29021c.m116279a("Content-Disposition", "form-data; name=\"" + entry2.getKey() + "\"; filename=\"" + name + "\""), AbstractC29028j.m116380a(C29025g.m116346a(C29054b.m116493a(name)), entry2.getValue()));
                    C29025g c29025g = this.f109177v;
                    if (c29025g != null) {
                        aVarM116351a.m116351a(c29025g);
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return aVarM116351a.m116353a();
    }

    /* renamed from: k */
    public AbstractC29028j m116191k() {
        JSONObject jSONObject = this.f109172q;
        if (jSONObject != null) {
            C29025g c29025g = this.f109177v;
            return c29025g != null ? AbstractC29028j.m116381a(c29025g, jSONObject.toString()) : AbstractC29028j.m116381a(f109145I, jSONObject.toString());
        }
        JSONArray jSONArray = this.f109173r;
        if (jSONArray != null) {
            C29025g c29025g2 = this.f109177v;
            return c29025g2 != null ? AbstractC29028j.m116381a(c29025g2, jSONArray.toString()) : AbstractC29028j.m116381a(f109145I, jSONArray.toString());
        }
        String str = this.f109174s;
        if (str != null) {
            C29025g c29025g3 = this.f109177v;
            return c29025g3 != null ? AbstractC29028j.m116381a(c29025g3, str) : AbstractC29028j.m116381a(f109146J, str);
        }
        File file = this.f109176u;
        if (file != null) {
            C29025g c29025g4 = this.f109177v;
            return c29025g4 != null ? AbstractC29028j.m116380a(c29025g4, file) : AbstractC29028j.m116380a(f109146J, file);
        }
        byte[] bArr = this.f109175t;
        if (bArr != null) {
            C29025g c29025g5 = this.f109177v;
            return c29025g5 != null ? AbstractC29028j.m116382a(c29025g5, bArr) : AbstractC29028j.m116382a(f109146J, bArr);
        }
        C29020b.b bVar = new C29020b.b();
        try {
            for (Map.Entry<String, String> entry : this.f109164i.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    bVar.m116276a(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry<String, String> entry2 : this.f109165j.entrySet()) {
                if (!TextUtils.isEmpty(entry2.getKey()) && !TextUtils.isEmpty(entry2.getValue())) {
                    bVar.m116278b(entry2.getKey(), entry2.getValue());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return bVar.m116277a();
    }

    /* renamed from: l */
    public int m116192l() {
        return this.f109158c;
    }

    /* renamed from: m */
    public EnumC29017e m116193m() {
        return this.f109162g;
    }

    /* renamed from: n */
    public InterfaceC29032a m116194n() {
        return new a();
    }

    /* renamed from: o */
    public String m116195o() {
        String strReplace = this.f109159d;
        for (Map.Entry<String, String> entry : this.f109168m.entrySet()) {
            strReplace = strReplace.replace("{" + entry.getKey() + C37850f.f139769d, String.valueOf(entry.getValue()));
        }
        C29024f.b bVarM116327f = C29024f.m116315b(strReplace).m116327f();
        for (Map.Entry<String, String> entry2 : this.f109167l.entrySet()) {
            bVarM116327f.m116343a(entry2.getKey(), entry2.getValue());
        }
        return bVarM116327f.m116344a().toString();
    }

    /* renamed from: p */
    public String m116196p() {
        return this.f109154G;
    }

    public String toString() {
        return "ANRequest{sequenceNumber='" + this.f109160e + ", mMethod=" + this.f109156a + ", mPriority=" + this.f109157b + ", mRequestType=" + this.f109158c + ", mUrl=" + this.f109159d + '}';
    }

    public C29014b(e eVar) {
        this.f109164i = new HashMap<>();
        this.f109165j = new HashMap<>();
        this.f109166k = new HashMap<>();
        this.f109169n = new HashMap<>();
        this.f109172q = null;
        this.f109173r = null;
        this.f109174s = null;
        this.f109175t = null;
        this.f109176u = null;
        this.f109177v = null;
        this.f109181z = 0;
        this.f109155H = null;
        this.f109158c = 2;
        this.f109156a = 1;
        this.f109157b = eVar.f109208a;
        this.f109159d = eVar.f109209b;
        this.f109161f = eVar.f109210c;
        this.f109163h = eVar.f109211d;
        this.f109167l = eVar.f109213f;
        this.f109168m = eVar.f109214g;
        this.f109166k = eVar.f109212e;
        this.f109169n = eVar.f109215h;
        this.f109181z = eVar.f109216i;
        this.f109153F = eVar.f109217j;
        this.f109154G = eVar.f109218k;
        if (eVar.f109219l != null) {
            this.f109177v = C29025g.m116346a(eVar.f109219l);
        }
    }

    /* renamed from: a */
    public C29015c m116178a(C29029k c29029k) {
        C29015c<Bitmap> c29015cM116489a;
        int i11 = b.f109183a[this.f109162g.ordinal()];
        if (i11 == 1) {
            try {
                return C29015c.m116260a(new JSONArray(C29044g.m116464a(c29029k.m116384a().mo116300f()).mo116443d()));
            } catch (Exception e11) {
                return C29015c.m116259a(C29054b.m116496b(new C29018a(e11)));
            }
        }
        if (i11 == 2) {
            try {
                return C29015c.m116260a(new JSONObject(C29044g.m116464a(c29029k.m116384a().mo116300f()).mo116443d()));
            } catch (Exception e12) {
                return C29015c.m116259a(C29054b.m116496b(new C29018a(e12)));
            }
        }
        if (i11 == 3) {
            try {
                return C29015c.m116260a(C29044g.m116464a(c29029k.m116384a().mo116300f()).mo116443d());
            } catch (Exception e13) {
                return C29015c.m116259a(C29054b.m116496b(new C29018a(e13)));
            }
        }
        if (i11 != 4) {
            if (i11 != 5) {
                return null;
            }
            return C29015c.m116260a("prefetch");
        }
        synchronized (f109147K) {
            try {
                try {
                    c29015cM116489a = C29054b.m116489a(c29029k, this.f109150C, this.f109151D, this.f109149B, this.f109152E);
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Exception e14) {
                return C29015c.m116259a(C29054b.m116496b(new C29018a(e14)));
            }
        }
        return c29015cM116489a;
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public C29014b(f fVar) {
        this.f109164i = new HashMap<>();
        this.f109165j = new HashMap<>();
        this.f109166k = new HashMap<>();
        this.f109169n = new HashMap<>();
        this.f109172q = null;
        this.f109173r = null;
        this.f109174s = null;
        this.f109175t = null;
        this.f109176u = null;
        this.f109177v = null;
        this.f109181z = 0;
        this.f109155H = null;
        this.f109158c = 0;
        this.f109156a = fVar.f109221b;
        this.f109157b = fVar.f109220a;
        this.f109159d = fVar.f109222c;
        this.f109161f = fVar.f109223d;
        this.f109163h = fVar.f109229j;
        this.f109164i = fVar.f109230k;
        this.f109165j = fVar.f109231l;
        this.f109167l = fVar.f109232m;
        this.f109168m = fVar.f109233n;
        this.f109172q = fVar.f109224e;
        this.f109173r = fVar.f109225f;
        this.f109174s = fVar.f109226g;
        this.f109176u = fVar.f109228i;
        this.f109175t = fVar.f109227h;
        this.f109153F = fVar.f109234o;
        this.f109154G = fVar.f109235p;
        if (fVar.f109236q != null) {
            this.f109177v = C29025g.m116346a(fVar.f109236q);
        }
    }

    /* renamed from: a */
    public C29018a m116179a(C29018a c29018a) {
        try {
            if (c29018a.m116270c() == null || c29018a.m116270c().m116384a() == null || c29018a.m116270c().m116384a().mo116300f() == null) {
                return c29018a;
            }
            c29018a.m116267a(C29044g.m116464a(c29018a.m116270c().m116384a().mo116300f()).mo116443d());
            return c29018a;
        } catch (Exception e11) {
            e11.printStackTrace();
            return c29018a;
        }
    }

    /* renamed from: a */
    public void m116180a(InterfaceC29019a interfaceC29019a) {
        this.f109178w = interfaceC29019a;
    }

    /* renamed from: a */
    public void m116181a(String str) {
        this.f109154G = str;
    }
}
