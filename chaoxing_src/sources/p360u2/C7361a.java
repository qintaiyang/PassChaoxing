package p360u2;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import p319q2.C6671a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7361a {

    /* renamed from: a */
    public String f22922a;

    /* renamed from: b */
    public String f22923b;

    /* renamed from: c */
    public String f22924c;

    /* renamed from: d */
    public String f22925d;

    /* renamed from: e */
    public String f22926e;

    /* renamed from: f */
    public String f22927f;

    /* renamed from: g */
    public String f22928g;

    public final String toString() {
        StringBuilder sb;
        String strSubstring;
        StringBuilder sb2;
        String strSubstring2;
        StringBuilder sb3;
        String strSubstring3;
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Calendar.getInstance().getTime()));
        stringBuffer.append("," + this.f22922a);
        stringBuffer.append("," + this.f22923b);
        stringBuffer.append("," + this.f22924c);
        stringBuffer.append("," + this.f22925d);
        if (C6671a.m22033d(this.f22926e) || this.f22926e.length() < 20) {
            sb = new StringBuilder(",");
            strSubstring = this.f22926e;
        } else {
            sb = new StringBuilder(",");
            strSubstring = this.f22926e.substring(0, 20);
        }
        sb.append(strSubstring);
        stringBuffer.append(sb.toString());
        if (C6671a.m22033d(this.f22927f) || this.f22927f.length() < 20) {
            sb2 = new StringBuilder(",");
            strSubstring2 = this.f22927f;
        } else {
            sb2 = new StringBuilder(",");
            strSubstring2 = this.f22927f.substring(0, 20);
        }
        sb2.append(strSubstring2);
        stringBuffer.append(sb2.toString());
        if (C6671a.m22033d(this.f22928g) || this.f22928g.length() < 20) {
            sb3 = new StringBuilder(",");
            strSubstring3 = this.f22928g;
        } else {
            sb3 = new StringBuilder(",");
            strSubstring3 = this.f22928g.substring(0, 20);
        }
        sb3.append(strSubstring3);
        stringBuffer.append(sb3.toString());
        return stringBuffer.toString();
    }

    public C7361a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f22922a = str;
        this.f22923b = str2;
        this.f22924c = str3;
        this.f22925d = str4;
        this.f22926e = str5;
        this.f22927f = str6;
        this.f22928g = str7;
    }
}
