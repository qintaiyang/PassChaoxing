package com.baidu.location.p110h;

import android.content.Context;
import android.os.Build;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.p106f.C4238d;
import com.chaoxing.aicore.persistent.guide.AiChannelData;

/* renamed from: com.baidu.location.h.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4271b {

    /* renamed from: e */
    public static String f9963e = null;

    /* renamed from: f */
    public static String f9964f = null;

    /* renamed from: g */
    public static String f9965g = null;

    /* renamed from: h */
    public static String f9966h = null;

    /* renamed from: i */
    public static String f9967i = null;

    /* renamed from: j */
    public static int f9968j = 0;

    /* renamed from: k */
    public static int f9969k = -2;

    /* renamed from: l */
    public static long f9970l = -1;

    /* renamed from: a */
    public String f9971a;

    /* renamed from: b */
    public String f9972b;

    /* renamed from: c */
    public String f9973c;

    /* renamed from: d */
    public String f9974d;

    /* renamed from: m */
    private boolean f9975m;

    /* renamed from: com.baidu.location.h.b$a */
    public static class a {

        /* renamed from: a */
        public static final C4271b f9976a = new C4271b();
    }

    private C4271b() {
        this.f9971a = null;
        this.f9972b = null;
        this.f9973c = null;
        this.f9974d = null;
        this.f9975m = false;
        if (ServiceC4190f.getServiceContext() != null) {
            m10545a(ServiceC4190f.getServiceContext());
        }
    }

    /* renamed from: a */
    public static C4271b m10541a() {
        return a.f9976a;
    }

    /* renamed from: f */
    private boolean m10542f() {
        return false;
    }

    /* renamed from: a */
    public String m10543a(boolean z9) {
        return m10544a(z9, (String) null);
    }

    /* renamed from: b */
    public String m10548b() {
        return this.f9973c;
    }

    /* renamed from: c */
    public String m10549c() {
        StringBuilder sb;
        String str;
        if (this.f9973c != null) {
            sb = new StringBuilder();
            sb.append("v9.571|");
            str = this.f9973c;
        } else {
            sb = new StringBuilder();
            sb.append("v9.571|");
            str = this.f9971a;
        }
        sb.append(str);
        sb.append("|");
        sb.append(Build.MODEL);
        return sb.toString();
    }

    /* renamed from: d */
    public String m10550d() {
        String str;
        StringBuffer stringBuffer = new StringBuffer(200);
        if (this.f9973c != null) {
            stringBuffer.append("&cu=");
            str = this.f9973c;
        } else {
            stringBuffer.append("&im=");
            str = this.f9971a;
        }
        stringBuffer.append(str);
        try {
            stringBuffer.append("&mb=");
            stringBuffer.append(Build.MODEL);
        } catch (Exception unused) {
        }
        stringBuffer.append("&pack=");
        try {
            stringBuffer.append(f9963e);
        } catch (Exception unused2) {
        }
        stringBuffer.append("&sdk=");
        stringBuffer.append(9.571f);
        return stringBuffer.toString();
    }

    /* renamed from: e */
    public String m10551e() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f9973c == null) {
            stringBuffer.append("&im=");
            str = this.f9971a;
        } else {
            stringBuffer.append("&cu=");
            str = this.f9973c;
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
        stringBuffer.append(f9964f + ":" + f9963e);
        stringBuffer.append(C4280i.m10617f(ServiceC4190f.getServiceContext()));
        stringBuffer.append("&resid=");
        stringBuffer.append(AiChannelData.channel_text_to_image);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m10544a(boolean z9, String str) {
        String str2;
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("&sdk=");
        stringBuffer.append(9.571f);
        if (z9) {
            if (C4280i.f10158e.equals("all")) {
                stringBuffer.append("&addr=allj2");
            }
            if (C4280i.f10161h) {
                stringBuffer.append("&adtp=n2");
            }
            if (C4280i.f10160g || C4280i.f10163j || C4280i.f10164k || C4280i.f10162i || m10542f()) {
                stringBuffer.append("&sema=");
                if (C4280i.f10160g) {
                    stringBuffer.append("aptag|");
                }
                if (C4280i.f10162i || m10542f()) {
                    stringBuffer.append("aptagd2|");
                }
                if (C4280i.f10163j) {
                    stringBuffer.append("poiregion|");
                }
                if (C4280i.f10164k) {
                    stringBuffer.append("regular");
                }
            }
        }
        if (z9) {
            if (str == null) {
                str = "&coor=gcj02";
            } else {
                stringBuffer.append("&coor=");
            }
            stringBuffer.append(str);
            String strM10390m = C4238d.m10390m();
            if (strM10390m != null) {
                stringBuffer.append(strM10390m);
            }
        }
        if (this.f9973c != null) {
            stringBuffer.append("&cu=");
            stringBuffer.append(this.f9973c);
            String str3 = this.f9971a;
            str2 = (str3 == null || str3.equals("NULL") || this.f9973c.contains(new StringBuffer(this.f9971a).reverse().toString())) ? "&im=" : "&Aim=";
            if (this.f9972b != null) {
                stringBuffer.append("&snd=");
                stringBuffer.append(this.f9972b);
            }
            if (this.f9974d != null) {
                stringBuffer.append("&Aid=");
                stringBuffer.append(this.f9974d);
            }
            stringBuffer.append("&fw=");
            stringBuffer.append(ServiceC4190f.getFrameVersion());
            stringBuffer.append("&lt=1");
            stringBuffer.append("&mb=");
            stringBuffer.append(Build.MODEL);
            stringBuffer.append("&resid=");
            stringBuffer.append(AiChannelData.channel_text_to_image);
            stringBuffer.append("&os=A");
            stringBuffer.append(Build.VERSION.SDK_INT);
            if (z9) {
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
        stringBuffer.append(this.f9971a);
        if (this.f9972b != null) {
        }
        if (this.f9974d != null) {
        }
        stringBuffer.append("&fw=");
        stringBuffer.append(ServiceC4190f.getFrameVersion());
        stringBuffer.append("&lt=1");
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&resid=");
        stringBuffer.append(AiChannelData.channel_text_to_image);
        stringBuffer.append("&os=A");
        stringBuffer.append(Build.VERSION.SDK_INT);
        if (z9) {
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public void m10545a(Context context) {
        if (context == null || this.f9975m) {
            return;
        }
        try {
            f9963e = context.getPackageName();
        } catch (Exception unused) {
            f9963e = null;
        }
        try {
            f9967i = C4280i.m10619g(context);
        } catch (Exception unused2) {
            f9967i = null;
        }
        C4280i.f10167n = "" + this.f9973c;
        this.f9975m = true;
    }

    /* renamed from: a */
    public void m10546a(String str) {
        this.f9973c = str;
        C4280i.f10167n = "" + this.f9973c;
    }

    /* renamed from: a */
    public void m10547a(String str, String str2) {
        f9964f = str;
        f9963e = str2;
    }
}
