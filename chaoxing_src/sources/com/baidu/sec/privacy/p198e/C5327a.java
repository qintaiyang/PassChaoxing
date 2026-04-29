package com.baidu.sec.privacy.p198e;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.sec.privacy.p196b.C5323b;
import com.baidu.sec.privacy.p196b.InterfaceC5322a;
import com.baidu.sec.privacy.p197d.C5325a;
import com.baidu.sec.privacy.p197d.C5326b;
import com.baidu.sec.privacy.p198e.p199d.InterfaceC5330a;
import com.baidu.sec.privacy.p200f.C5332b;
import com.baidu.sec.privacy.p200f.C5333c;
import com.baidu.sec.privacy.p200f.C5334d;
import com.baidu.sec.privacy.p200f.C5335e;
import com.baidu.sec.privacy.p200f.C5336f;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5327a implements InterfaceC5322a {

    /* renamed from: a */
    public static volatile C5327a f15377a;

    /* renamed from: b */
    public static Context f15378b;

    /* renamed from: c */
    public InterfaceC5330a<String> f15379c;

    /* renamed from: d */
    public InterfaceC5330a<Integer> f15380d;

    /* renamed from: e */
    public InterfaceC5330a<Integer> f15381e;

    /* renamed from: f */
    public InterfaceC5330a<String> f15382f;

    /* renamed from: g */
    public InterfaceC5330a<String> f15383g;

    /* renamed from: h */
    public InterfaceC5330a<String> f15384h;

    /* renamed from: i */
    public InterfaceC5330a<String> f15385i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$a */
    public class a implements InterfaceC5330a<String> {
        public a() {
        }

        @Override // com.baidu.sec.privacy.p198e.p199d.InterfaceC5330a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo16840a(String str, Object... objArr) {
            return (String) C5327a.this.m16831d(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$b */
    public class b implements InterfaceC5330a<Integer> {
        public b() {
        }

        @Override // com.baidu.sec.privacy.p198e.p199d.InterfaceC5330a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer mo16840a(String str, Object... objArr) {
            return (Integer) C5327a.this.m16831d(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$d */
    public class d implements InterfaceC5330a<String> {
        public d() {
        }

        @Override // com.baidu.sec.privacy.p198e.p199d.InterfaceC5330a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo16840a(String str, Object... objArr) {
            return C5327a.this.m16836f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$e */
    public class e implements InterfaceC5330a<String> {
        public e() {
        }

        @Override // com.baidu.sec.privacy.p198e.p199d.InterfaceC5330a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo16840a(String str, Object... objArr) {
            return C5327a.this.m16834e();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$f */
    public class f implements InterfaceC5330a<String> {
        public f() {
        }

        @Override // com.baidu.sec.privacy.p198e.p199d.InterfaceC5330a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo16840a(String str, Object... objArr) {
            return C5327a.this.m16832d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$g */
    public class g implements InterfaceC5330a<String> {
        @Override // com.baidu.sec.privacy.p198e.p199d.InterfaceC5330a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo16840a(String str, Object... objArr) {
            return Build.MANUFACTURER;
        }

        public g(C5327a c5327a) {
        }
    }

    /* renamed from: d */
    public final Object m16831d(String str) {
        try {
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("&&");
        if (strArrSplit.length != 2) {
            return null;
        }
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        if ("1".equals(str2)) {
            return m16839h(str3);
        }
        if ("2".equals(str2)) {
            return Integer.valueOf(m16835f(str3));
        }
        return null;
    }

    /* renamed from: e */
    public final int m16833e(String str) {
        try {
            return Settings.Secure.getInt(f15378b.getContentResolver(), str);
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    /* renamed from: f */
    public final int m16835f(String str) {
        try {
            return Settings.System.getInt(f15378b.getContentResolver(), str);
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    /* renamed from: g */
    public boolean m16838g() {
        if (C5333c.m16875d(f15378b)) {
            return true;
        }
        return C5325a.m16796a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$c */
    public class c implements InterfaceC5330a<Integer> {
        public c(C5327a c5327a) {
        }

        @Override // com.baidu.sec.privacy.p198e.p199d.InterfaceC5330a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer mo16840a(String str, Object... objArr) {
            return (Integer) C5327a.m16818c(str);
        }
    }

    /* renamed from: c */
    public String m16829c(String str, boolean z11) {
        return m16830c(str, z11, false);
    }

    /* renamed from: e */
    public final String m16834e() {
        return C5332b.m16858a(f15378b);
    }

    /* renamed from: f */
    public final String m16836f() {
        return C5332b.m16869b(f15378b);
    }

    /* renamed from: h */
    public final String m16839h(String str) {
        try {
            return Settings.System.getString(f15378b.getContentResolver(), str);
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return "";
        }
    }

    public C5327a(Context context) {
        f15378b = context;
    }

    /* renamed from: a */
    public static C5327a m16813a(Context context) {
        if (f15377a == null) {
            synchronized (C5327a.class) {
                f15377a = new C5327a(context);
            }
        }
        return f15377a;
    }

    /* renamed from: b */
    public int m16824b(String str, boolean z11) {
        return m16825b(str, z11, false);
    }

    /* renamed from: c */
    public String m16830c(String str, boolean z11, boolean z12) {
        if (z11) {
            if (this.f15379c == null) {
                this.f15379c = new a();
            }
            return C5336f.m16912a(f15378b, 42, "1&&" + str, z12, this.f15379c, new Object[0]);
        }
        if (C5336f.m16915a(f15378b, 42)) {
            return m16839h(str);
        }
        return C5336f.m16914a(f15378b, z12);
    }

    /* renamed from: g */
    public final String m16837g(String str) {
        try {
            return Settings.Secure.getString(f15378b.getContentResolver(), str);
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return "";
        }
    }

    /* renamed from: b */
    public int m16825b(String str, boolean z11, boolean z12) {
        if (z11) {
            if (this.f15380d == null) {
                this.f15380d = new b();
            }
            return C5336f.m16910a(f15378b, 42, "2&&" + str, -1, z12, this.f15380d, new Object[0]);
        }
        if (C5336f.m16915a(f15378b, 42)) {
            return m16835f(str);
        }
        return C5336f.m16911a(f15378b, -1, z12);
    }

    @Override // com.baidu.sec.privacy.p196b.InterfaceC5322a
    /* renamed from: a */
    public boolean mo16780a() {
        return C5326b.m16811b(C5325a.f15367e);
    }

    /* renamed from: c */
    public static Object m16818c(String str) {
        try {
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("&&");
        if (strArrSplit.length != 2) {
            return null;
        }
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        if ("1".equals(str2)) {
            return m16813a(C5323b.m16781a()).m16837g(str3);
        }
        if ("2".equals(str2)) {
            return Integer.valueOf(m16813a(C5323b.m16781a()).m16833e(str3));
        }
        return null;
    }

    @Override // com.baidu.sec.privacy.p196b.InterfaceC5322a
    /* renamed from: a */
    public File mo16778a(String str) {
        try {
            if (C5336f.m16915a(f15378b, 44)) {
                return new File(str);
            }
            return null;
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return null;
        }
    }

    /* renamed from: b */
    public String m16827b(boolean z11) {
        if (this.f15382f == null) {
            this.f15382f = new d();
        }
        return C5336f.m16913a(f15378b, 7, z11, this.f15382f, new Object[0]);
    }

    /* renamed from: d */
    public final String m16832d() {
        try {
            return C5334d.m16882b(f15378b);
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return "";
        }
    }

    @Override // com.baidu.sec.privacy.p196b.InterfaceC5322a
    /* renamed from: a */
    public Class mo16779a(ClassLoader classLoader, String str) throws ClassNotFoundException {
        if (C5336f.m16915a(f15378b, 54)) {
            return classLoader.loadClass(str);
        }
        return null;
    }

    /* renamed from: b */
    public String m16826b() {
        if (this.f15385i == null) {
            this.f15385i = new g(this);
        }
        return C5336f.m16913a(f15378b, 71, false, this.f15385i, new Object[0]);
    }

    /* renamed from: a */
    public boolean m16823a(String str, String str2) {
        try {
            if (C5336f.m16915a(f15378b, 42) && C5335e.m16909a(f15378b, new String[]{"android.permission.WRITE_SETTINGS"})) {
                return Settings.System.putString(f15378b.getContentResolver(), str, str2);
            }
            return false;
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return false;
        }
    }

    /* renamed from: a */
    public int m16820a(String str, boolean z11) {
        return m16821a(str, z11, false);
    }

    /* renamed from: a */
    public int m16821a(String str, boolean z11, boolean z12) {
        if (z11) {
            if (this.f15381e == null) {
                this.f15381e = new c(this);
            }
            return C5336f.m16910a(f15378b, 48, "2&&" + str, -1, z12, this.f15381e, new Object[0]);
        }
        if (C5336f.m16915a(f15378b, 48)) {
            return m16833e(str);
        }
        return C5336f.m16911a(f15378b, -1, z12);
    }

    /* renamed from: c */
    public Pair<String, String> m16828c() {
        if (this.f15384h == null) {
            this.f15384h = new f();
        }
        String strM16913a = C5336f.m16913a(f15378b, 64, false, this.f15384h, new Object[0]);
        String str = "";
        if (C5336f.m16916a("64")) {
            str = "" + C5325a.m16794a("64la_in", 0L);
        }
        return new Pair<>(strM16913a, str);
    }

    /* renamed from: a */
    public String m16822a(boolean z11) {
        if (this.f15383g == null) {
            this.f15383g = new e();
        }
        return C5336f.m16913a(f15378b, 8, z11, this.f15383g, new Object[0]);
    }
}
