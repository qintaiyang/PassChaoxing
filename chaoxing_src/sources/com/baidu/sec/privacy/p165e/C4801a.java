package com.baidu.sec.privacy.p165e;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.sec.privacy.p163b.C4797b;
import com.baidu.sec.privacy.p163b.InterfaceC4796a;
import com.baidu.sec.privacy.p164d.C4799a;
import com.baidu.sec.privacy.p164d.C4800b;
import com.baidu.sec.privacy.p165e.p166d.InterfaceC4804a;
import com.baidu.sec.privacy.p167f.C4806b;
import com.baidu.sec.privacy.p167f.C4807c;
import com.baidu.sec.privacy.p167f.C4808d;
import com.baidu.sec.privacy.p167f.C4809e;
import com.baidu.sec.privacy.p167f.C4810f;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4801a implements InterfaceC4796a {

    /* renamed from: a */
    public static volatile C4801a f13650a;

    /* renamed from: b */
    public static Context f13651b;

    /* renamed from: c */
    public InterfaceC4804a<String> f13652c;

    /* renamed from: d */
    public InterfaceC4804a<Integer> f13653d;

    /* renamed from: e */
    public InterfaceC4804a<Integer> f13654e;

    /* renamed from: f */
    public InterfaceC4804a<String> f13655f;

    /* renamed from: g */
    public InterfaceC4804a<String> f13656g;

    /* renamed from: h */
    public InterfaceC4804a<String> f13657h;

    /* renamed from: i */
    public InterfaceC4804a<String> f13658i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$a */
    public class a implements InterfaceC4804a<String> {
        public a() {
        }

        @Override // com.baidu.sec.privacy.p165e.p166d.InterfaceC4804a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo13559a(String str, Object... objArr) {
            return (String) C4801a.this.m13550d(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$b */
    public class b implements InterfaceC4804a<Integer> {
        public b() {
        }

        @Override // com.baidu.sec.privacy.p165e.p166d.InterfaceC4804a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer mo13559a(String str, Object... objArr) {
            return (Integer) C4801a.this.m13550d(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$d */
    public class d implements InterfaceC4804a<String> {
        public d() {
        }

        @Override // com.baidu.sec.privacy.p165e.p166d.InterfaceC4804a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo13559a(String str, Object... objArr) {
            return C4801a.this.m13555f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$e */
    public class e implements InterfaceC4804a<String> {
        public e() {
        }

        @Override // com.baidu.sec.privacy.p165e.p166d.InterfaceC4804a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo13559a(String str, Object... objArr) {
            return C4801a.this.m13553e();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$f */
    public class f implements InterfaceC4804a<String> {
        public f() {
        }

        @Override // com.baidu.sec.privacy.p165e.p166d.InterfaceC4804a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo13559a(String str, Object... objArr) {
            return C4801a.this.m13551d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$g */
    public class g implements InterfaceC4804a<String> {
        @Override // com.baidu.sec.privacy.p165e.p166d.InterfaceC4804a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo13559a(String str, Object... objArr) {
            return Build.MANUFACTURER;
        }

        public g(C4801a c4801a) {
        }
    }

    /* renamed from: d */
    public final Object m13550d(String str) {
        try {
        } catch (Throwable th) {
            C4807c.m13589a(th);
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
            return m13558h(str3);
        }
        if ("2".equals(str2)) {
            return Integer.valueOf(m13554f(str3));
        }
        return null;
    }

    /* renamed from: e */
    public final int m13552e(String str) {
        try {
            return Settings.Secure.getInt(f13651b.getContentResolver(), str);
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    /* renamed from: f */
    public final int m13554f(String str) {
        try {
            return Settings.System.getInt(f13651b.getContentResolver(), str);
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    /* renamed from: g */
    public boolean m13557g() {
        if (C4807c.m13594d(f13651b)) {
            return true;
        }
        return C4799a.m13515a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.e.a$c */
    public class c implements InterfaceC4804a<Integer> {
        public c(C4801a c4801a) {
        }

        @Override // com.baidu.sec.privacy.p165e.p166d.InterfaceC4804a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer mo13559a(String str, Object... objArr) {
            return (Integer) C4801a.m13537c(str);
        }
    }

    /* renamed from: c */
    public String m13548c(String str, boolean z9) {
        return m13549c(str, z9, false);
    }

    /* renamed from: e */
    public final String m13553e() {
        return C4806b.m13577a(f13651b);
    }

    /* renamed from: f */
    public final String m13555f() {
        return C4806b.m13588b(f13651b);
    }

    /* renamed from: h */
    public final String m13558h(String str) {
        try {
            return Settings.System.getString(f13651b.getContentResolver(), str);
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return "";
        }
    }

    public C4801a(Context context) {
        f13651b = context;
    }

    /* renamed from: a */
    public static C4801a m13532a(Context context) {
        if (f13650a == null) {
            synchronized (C4801a.class) {
                f13650a = new C4801a(context);
            }
        }
        return f13650a;
    }

    /* renamed from: b */
    public int m13543b(String str, boolean z9) {
        return m13544b(str, z9, false);
    }

    /* renamed from: c */
    public String m13549c(String str, boolean z9, boolean z10) {
        if (z9) {
            if (this.f13652c == null) {
                this.f13652c = new a();
            }
            return C4810f.m13631a(f13651b, 42, "1&&" + str, z10, this.f13652c, new Object[0]);
        }
        if (C4810f.m13634a(f13651b, 42)) {
            return m13558h(str);
        }
        return C4810f.m13633a(f13651b, z10);
    }

    /* renamed from: g */
    public final String m13556g(String str) {
        try {
            return Settings.Secure.getString(f13651b.getContentResolver(), str);
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return "";
        }
    }

    /* renamed from: b */
    public int m13544b(String str, boolean z9, boolean z10) {
        if (z9) {
            if (this.f13653d == null) {
                this.f13653d = new b();
            }
            return C4810f.m13629a(f13651b, 42, "2&&" + str, -1, z10, this.f13653d, new Object[0]);
        }
        if (C4810f.m13634a(f13651b, 42)) {
            return m13554f(str);
        }
        return C4810f.m13630a(f13651b, -1, z10);
    }

    @Override // com.baidu.sec.privacy.p163b.InterfaceC4796a
    /* renamed from: a */
    public boolean mo13499a() {
        return C4800b.m13530b(C4799a.f13640e);
    }

    /* renamed from: c */
    public static Object m13537c(String str) {
        try {
        } catch (Throwable th) {
            C4807c.m13589a(th);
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
            return m13532a(C4797b.m13500a()).m13556g(str3);
        }
        if ("2".equals(str2)) {
            return Integer.valueOf(m13532a(C4797b.m13500a()).m13552e(str3));
        }
        return null;
    }

    @Override // com.baidu.sec.privacy.p163b.InterfaceC4796a
    /* renamed from: a */
    public File mo13497a(String str) {
        try {
            if (C4810f.m13634a(f13651b, 44)) {
                return new File(str);
            }
            return null;
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return null;
        }
    }

    /* renamed from: b */
    public String m13546b(boolean z9) {
        if (this.f13655f == null) {
            this.f13655f = new d();
        }
        return C4810f.m13632a(f13651b, 7, z9, this.f13655f, new Object[0]);
    }

    /* renamed from: d */
    public final String m13551d() {
        try {
            return C4808d.m13601b(f13651b);
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return "";
        }
    }

    @Override // com.baidu.sec.privacy.p163b.InterfaceC4796a
    /* renamed from: a */
    public Class mo13498a(ClassLoader classLoader, String str) throws ClassNotFoundException {
        if (C4810f.m13634a(f13651b, 54)) {
            return classLoader.loadClass(str);
        }
        return null;
    }

    /* renamed from: b */
    public String m13545b() {
        if (this.f13658i == null) {
            this.f13658i = new g(this);
        }
        return C4810f.m13632a(f13651b, 71, false, this.f13658i, new Object[0]);
    }

    /* renamed from: a */
    public boolean m13542a(String str, String str2) {
        try {
            if (C4810f.m13634a(f13651b, 42) && C4809e.m13628a(f13651b, new String[]{"android.permission.WRITE_SETTINGS"})) {
                return Settings.System.putString(f13651b.getContentResolver(), str, str2);
            }
            return false;
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return false;
        }
    }

    /* renamed from: a */
    public int m13539a(String str, boolean z9) {
        return m13540a(str, z9, false);
    }

    /* renamed from: a */
    public int m13540a(String str, boolean z9, boolean z10) {
        if (z9) {
            if (this.f13654e == null) {
                this.f13654e = new c(this);
            }
            return C4810f.m13629a(f13651b, 48, "2&&" + str, -1, z10, this.f13654e, new Object[0]);
        }
        if (C4810f.m13634a(f13651b, 48)) {
            return m13552e(str);
        }
        return C4810f.m13630a(f13651b, -1, z10);
    }

    /* renamed from: c */
    public Pair<String, String> m13547c() {
        if (this.f13657h == null) {
            this.f13657h = new f();
        }
        String strM13632a = C4810f.m13632a(f13651b, 64, false, this.f13657h, new Object[0]);
        String str = "";
        if (C4810f.m13635a("64")) {
            str = "" + C4799a.m13513a("64la_in", 0L);
        }
        return new Pair<>(strM13632a, str);
    }

    /* renamed from: a */
    public String m13541a(boolean z9) {
        if (this.f13656g == null) {
            this.f13656g = new e();
        }
        return C4810f.m13632a(f13651b, 8, z9, this.f13656g, new Object[0]);
    }
}
