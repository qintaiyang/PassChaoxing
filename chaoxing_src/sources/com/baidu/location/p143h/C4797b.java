package com.baidu.location.p143h;

import android.content.Context;
import android.os.Build;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.p139f.C4764d;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: com.baidu.location.h.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4797b {

    /* renamed from: e */
    public static String f11690e = null;

    /* renamed from: f */
    public static String f11691f = null;

    /* renamed from: g */
    public static String f11692g = null;

    /* renamed from: h */
    public static String f11693h = null;

    /* renamed from: i */
    public static String f11694i = null;

    /* renamed from: j */
    public static int f11695j = 0;

    /* renamed from: k */
    public static int f11696k = -2;

    /* renamed from: l */
    public static long f11697l = -1;

    /* renamed from: a */
    public String f11698a;

    /* renamed from: b */
    public String f11699b;

    /* renamed from: c */
    public String f11700c;

    /* renamed from: d */
    public String f11701d;

    /* renamed from: m */
    private boolean f11702m;

    /* renamed from: com.baidu.location.h.b$a */
    public static class a {

        /* renamed from: a */
        public static final C4797b f11703a = new C4797b();
    }

    private C4797b() {
        this.f11698a = null;
        this.f11699b = null;
        this.f11700c = null;
        this.f11701d = null;
        this.f11702m = false;
        if (ServiceC4716f.getServiceContext() != null) {
            m13826a(ServiceC4716f.getServiceContext());
        }
    }

    /* renamed from: a */
    public static C4797b m13822a() {
        return a.f11703a;
    }

    /* renamed from: f */
    private boolean m13823f() {
        return false;
    }

    /* renamed from: a */
    public String m13824a(boolean z11) {
        return m13825a(z11, (String) null);
    }

    /* renamed from: b */
    public String m13829b() {
        return this.f11700c;
    }

    /* renamed from: c */
    public String m13830c() {
        StringBuilder sb2;
        String str;
        if (this.f11700c != null) {
            sb2 = new StringBuilder();
            sb2.append("v9.571|");
            str = this.f11700c;
        } else {
            sb2 = new StringBuilder();
            sb2.append("v9.571|");
            str = this.f11698a;
        }
        sb2.append(str);
        sb2.append("|");
        sb2.append(Build.MODEL);
        return sb2.toString();
    }

    /* renamed from: d */
    public String m13831d() {
        String str;
        StringBuffer stringBuffer = new StringBuffer(200);
        if (this.f11700c != null) {
            stringBuffer.append("&cu=");
            str = this.f11700c;
        } else {
            stringBuffer.append("&im=");
            str = this.f11698a;
        }
        stringBuffer.append(str);
        try {
            stringBuffer.append("&mb=");
            stringBuffer.append(Build.MODEL);
        } catch (Exception unused) {
        }
        stringBuffer.append("&pack=");
        try {
            stringBuffer.append(f11690e);
        } catch (Exception unused2) {
        }
        stringBuffer.append("&sdk=");
        stringBuffer.append(9.571f);
        return stringBuffer.toString();
    }

    /* renamed from: e */
    public String m13832e() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f11700c == null) {
            stringBuffer.append("&im=");
            str = this.f11698a;
        } else {
            stringBuffer.append("&cu=");
            str = this.f11700c;
        }
        stringBuffer.append(str);
        stringBuffer.append("&sdk=");
        stringBuffer.append(9.571f);
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&stp=1");
        stringBuffer.append("&os=A");
        stringBuffer.append(Build.VERSION.SDK);
        stringBuffer.append("&prod=");
        stringBuffer.append(f11691f + Constants.COLON_SEPARATOR + f11690e);
        stringBuffer.append(C4806i.m13898f(ServiceC4716f.getServiceContext()));
        stringBuffer.append("&resid=");
        stringBuffer.append("12");
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m13825a(boolean z11, String str) {
        String str2;
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("&sdk=");
        stringBuffer.append(9.571f);
        if (z11) {
            if (C4806i.f11885e.equals("all")) {
                stringBuffer.append("&addr=allj2");
            }
            if (C4806i.f11888h) {
                stringBuffer.append("&adtp=n2");
            }
            if (C4806i.f11887g || C4806i.f11890j || C4806i.f11891k || C4806i.f11889i || m13823f()) {
                stringBuffer.append("&sema=");
                if (C4806i.f11887g) {
                    stringBuffer.append("aptag|");
                }
                if (C4806i.f11889i || m13823f()) {
                    stringBuffer.append("aptagd2|");
                }
                if (C4806i.f11890j) {
                    stringBuffer.append("poiregion|");
                }
                if (C4806i.f11891k) {
                    stringBuffer.append("regular");
                }
            }
        }
        if (z11) {
            if (str == null) {
                str = "&coor=gcj02";
            } else {
                stringBuffer.append("&coor=");
            }
            stringBuffer.append(str);
            String strM13671m = C4764d.m13671m();
            if (strM13671m != null) {
                stringBuffer.append(strM13671m);
            }
        }
        if (this.f11700c != null) {
            stringBuffer.append("&cu=");
            stringBuffer.append(this.f11700c);
            String str3 = this.f11698a;
            str2 = (str3 == null || str3.equals("NULL") || this.f11700c.contains(new StringBuffer(this.f11698a).reverse().toString())) ? "&im=" : "&Aim=";
            if (this.f11699b != null) {
                stringBuffer.append("&snd=");
                stringBuffer.append(this.f11699b);
            }
            if (this.f11701d != null) {
                stringBuffer.append("&Aid=");
                stringBuffer.append(this.f11701d);
            }
            stringBuffer.append("&fw=");
            stringBuffer.append(ServiceC4716f.getFrameVersion());
            stringBuffer.append("&lt=1");
            stringBuffer.append("&mb=");
            stringBuffer.append(Build.MODEL);
            stringBuffer.append("&resid=");
            stringBuffer.append("12");
            stringBuffer.append("&os=A");
            stringBuffer.append(Build.VERSION.SDK_INT);
            if (z11) {
                stringBuffer.append("&sv=");
                String strSubstring = Build.VERSION.RELEASE;
                if (strSubstring != null && strSubstring.length() > 6) {
                    strSubstring = strSubstring.substring(0, 6);
                }
                stringBuffer.append(strSubstring);
            }
            return stringBuffer.toString();
        }
        stringBuffer.append(str2);
        stringBuffer.append(this.f11698a);
        if (this.f11699b != null) {
        }
        if (this.f11701d != null) {
        }
        stringBuffer.append("&fw=");
        stringBuffer.append(ServiceC4716f.getFrameVersion());
        stringBuffer.append("&lt=1");
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&resid=");
        stringBuffer.append("12");
        stringBuffer.append("&os=A");
        stringBuffer.append(Build.VERSION.SDK_INT);
        if (z11) {
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public void m13826a(Context context) {
        if (context == null || this.f11702m) {
            return;
        }
        try {
            f11690e = context.getPackageName();
        } catch (Exception unused) {
            f11690e = null;
        }
        try {
            f11694i = C4806i.m13900g(context);
        } catch (Exception unused2) {
            f11694i = null;
        }
        C4806i.f11894n = "" + this.f11700c;
        this.f11702m = true;
    }

    /* renamed from: a */
    public void m13827a(String str) {
        this.f11700c = str;
        C4806i.f11894n = "" + this.f11700c;
    }

    /* renamed from: a */
    public void m13828a(String str, String str2) {
        f11691f = str;
        f11690e = str2;
    }
}
