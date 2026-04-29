package com.networkbench.agent.impl.p391d;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.ext.latex.C34207e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.d.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29249l {

    /* renamed from: a */
    private static final int f110330a = 4000;

    /* renamed from: b */
    private static final int f110331b = 5;

    /* renamed from: c */
    private static final char f110332c = 9484;

    /* renamed from: d */
    private static final char f110333d = 9492;

    /* renamed from: e */
    private static final char f110334e = 9500;

    /* renamed from: f */
    private static final char f110335f = 9474;

    /* renamed from: g */
    private static final String f110336g = "────────────────────────────────────────────────────────";

    /* renamed from: h */
    private static final String f110337h = "┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";

    /* renamed from: i */
    private static final String f110338i = "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────";

    /* renamed from: j */
    private static final String f110339j = "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────";

    /* renamed from: k */
    private static final String f110340k = "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";

    /* renamed from: l */
    private final int f110341l;

    /* renamed from: m */
    private final int f110342m;

    /* renamed from: n */
    private final boolean f110343n;

    /* renamed from: o */
    @NonNull
    private final C29239b f110344o;

    /* renamed from: p */
    @Nullable
    private final String f110345p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.d.l$a */
    public static class a {

        /* renamed from: a */
        int f110346a;

        /* renamed from: b */
        int f110347b;

        /* renamed from: c */
        boolean f110348c;

        /* renamed from: d */
        @Nullable
        C29239b f110349d;

        /* renamed from: e */
        @Nullable
        String f110350e;

        @NonNull
        /* renamed from: a */
        public a m117536a(int i11) {
            this.f110346a = i11;
            return this;
        }

        private a() {
            this.f110346a = 2;
            this.f110347b = 0;
            this.f110348c = false;
            this.f110350e = "NBSAgent";
        }

        @NonNull
        /* renamed from: a */
        public a m117539a(boolean z11) {
            this.f110348c = z11;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public a m117541b(int i11) {
            this.f110347b = i11;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public a m117537a(@Nullable C29239b c29239b) {
            this.f110349d = c29239b;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public a m117538a(@Nullable String str) {
            this.f110350e = str;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C29249l m117540a() {
            if (this.f110349d == null) {
                this.f110349d = new C29239b();
            }
            return new C29249l(this);
        }
    }

    @NonNull
    /* renamed from: a */
    public static a m117526a() {
        return new a();
    }

    /* renamed from: b */
    private void m117531b(int i11, @Nullable String str) {
        m117534c(i11, str, f110339j);
    }

    /* renamed from: c */
    private void m117533c(int i11, @Nullable String str) {
        m117534c(i11, str, f110340k);
    }

    private C29249l(@NonNull a aVar) {
        C29240c.m117436b(aVar);
        this.f110341l = aVar.f110346a;
        this.f110342m = aVar.f110347b;
        this.f110343n = aVar.f110348c;
        this.f110344o = aVar.f110349d;
        this.f110345p = aVar.f110350e;
    }

    /* renamed from: b */
    private void m117532b(int i11, @Nullable String str, @NonNull String str2) {
        C29240c.m117436b(str2);
        for (String str3 : str2.split(System.getProperty("line.separator"))) {
            m117534c(i11, str, "│ " + str3);
        }
    }

    /* renamed from: c */
    private void m117534c(int i11, @Nullable String str, @NonNull String str2) {
        C29240c.m117436b(str2);
        this.f110344o.m117430a(i11, str, str2);
    }

    /* renamed from: a */
    public void m117535a(int i11, @Nullable String str, @NonNull String str2) {
        C29240c.m117436b(str2);
        String strM117530b = m117530b(str);
        m117528a(i11, strM117530b);
        m117529a(i11, strM117530b, this.f110341l);
        byte[] bytes = str2.getBytes();
        int length = bytes.length;
        if (length <= 4000) {
            if (this.f110341l > 0) {
                m117533c(i11, strM117530b);
            }
            m117532b(i11, strM117530b, str2);
            m117531b(i11, strM117530b);
            return;
        }
        if (this.f110341l > 0) {
            m117533c(i11, strM117530b);
        }
        for (int i12 = 0; i12 < length; i12 += 4000) {
            m117532b(i11, strM117530b, new String(bytes, i12, Math.min(length - i12, 4000)));
        }
        m117531b(i11, strM117530b);
    }

    @Nullable
    /* renamed from: b */
    private String m117530b(@Nullable String str) {
        if (!C29240c.m117434a((CharSequence) str) && !C29240c.m117435a(this.f110345p, str)) {
            return this.f110345p + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str;
        }
        return this.f110345p;
    }

    /* renamed from: a */
    private void m117528a(int i11, @Nullable String str) {
        m117534c(i11, str, f110338i);
    }

    /* renamed from: a */
    private void m117529a(int i11, @Nullable String str, int i12) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (this.f110343n) {
            m117534c(i11, str, "│ Thread: " + Thread.currentThread().getName());
            m117533c(i11, str);
        }
        int iM117525a = m117525a(stackTrace) + this.f110342m;
        if (i12 + iM117525a > stackTrace.length) {
            i12 = (stackTrace.length - iM117525a) - 1;
        }
        String str2 = "";
        while (i12 > 0) {
            int i13 = i12 + iM117525a;
            if (i13 < stackTrace.length) {
                str2 = str2 + "   ";
                m117534c(i11, str, (char) 9474 + C34207e.f129636e + str2 + m117527a(stackTrace[i13].getClassName()) + C3734b.f7400h + stackTrace[i13].getMethodName() + "  (" + stackTrace[i13].getFileName() + Constants.COLON_SEPARATOR + stackTrace[i13].getLineNumber() + ")");
            }
            i12--;
        }
    }

    /* renamed from: a */
    private String m117527a(@NonNull String str) {
        C29240c.m117436b(str);
        return str.substring(str.lastIndexOf(C3734b.f7400h) + 1);
    }

    /* renamed from: a */
    private int m117525a(@NonNull StackTraceElement[] stackTraceElementArr) {
        C29240c.m117436b(stackTraceElementArr);
        for (int i11 = 5; i11 < stackTraceElementArr.length; i11++) {
            String className = stackTraceElementArr[i11].getClassName();
            if (!className.equals(C29248k.class.getName()) && !className.equals(C29247j.class.getName())) {
                return i11 - 1;
            }
        }
        return -1;
    }
}
