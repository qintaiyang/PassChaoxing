package com.huawei.secure.android.common.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.secure.android.common.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27886a {

    /* renamed from: a */
    private String f105472a;

    /* renamed from: b */
    private Character f105473b;

    /* renamed from: c */
    private Character f105474c;

    /* renamed from: d */
    private int f105475d = 0;

    /* renamed from: e */
    private int f105476e = 0;

    /* renamed from: c */
    public static boolean m112879c(Character ch2) {
        char cCharValue;
        return ch2 != null && (cCharValue = ch2.charValue()) >= '0' && cCharValue <= '7';
    }

    /* renamed from: a */
    public void m112880a(Character ch2) {
        this.f105473b = ch2;
    }

    /* renamed from: b */
    public int m112883b() {
        return this.f105475d;
    }

    /* renamed from: b */
    public static boolean m112878b(Character ch2) {
        if (ch2 == null) {
            return false;
        }
        char cCharValue = ch2.charValue();
        if (cCharValue >= '0' && cCharValue <= '9') {
            return true;
        }
        if (cCharValue < 'a' || cCharValue > 'f') {
            return cCharValue >= 'A' && cCharValue <= 'F';
        }
        return true;
    }

    /* renamed from: a */
    public boolean m112881a() {
        if (this.f105473b != null) {
            return true;
        }
        String str = this.f105472a;
        return (str == null || str.length() == 0 || this.f105475d >= this.f105472a.length()) ? false : true;
    }

    /* renamed from: c */
    public void m112884c() {
        this.f105474c = this.f105473b;
        this.f105476e = this.f105475d;
    }

    /* renamed from: d */
    public Character m112885d() {
        Character ch2 = this.f105473b;
        if (ch2 != null) {
            this.f105473b = null;
            return ch2;
        }
        String str = this.f105472a;
        if (str == null || str.length() == 0 || this.f105475d >= this.f105472a.length()) {
            return null;
        }
        String str2 = this.f105472a;
        int i11 = this.f105475d;
        this.f105475d = i11 + 1;
        return Character.valueOf(str2.charAt(i11));
    }

    /* renamed from: g */
    public Character m112888g() {
        Character ch2 = this.f105473b;
        if (ch2 != null) {
            return ch2;
        }
        String str = this.f105472a;
        if (str == null || str.length() == 0 || this.f105475d >= this.f105472a.length()) {
            return null;
        }
        return Character.valueOf(this.f105472a.charAt(this.f105475d));
    }

    /* renamed from: h */
    public String m112889h() {
        String strSubstring = this.f105472a.substring(this.f105475d);
        if (this.f105473b == null) {
            return strSubstring;
        }
        return this.f105473b + strSubstring;
    }

    /* renamed from: i */
    public void m112890i() {
        this.f105473b = this.f105474c;
        this.f105475d = this.f105476e;
    }

    public C27886a(String str) {
        this.f105472a = str;
    }

    /* renamed from: e */
    public Character m112886e() {
        Character chM112885d = m112885d();
        if (chM112885d == null || !m112878b(chM112885d)) {
            return null;
        }
        return chM112885d;
    }

    /* renamed from: f */
    public Character m112887f() {
        Character chM112885d = m112885d();
        if (chM112885d == null || !m112879c(chM112885d)) {
            return null;
        }
        return chM112885d;
    }

    /* renamed from: a */
    public boolean m112882a(char c11) {
        Character ch2 = this.f105473b;
        if (ch2 != null && ch2.charValue() == c11) {
            return true;
        }
        String str = this.f105472a;
        return str != null && str.length() != 0 && this.f105475d < this.f105472a.length() && this.f105472a.charAt(this.f105475d) == c11;
    }
}
