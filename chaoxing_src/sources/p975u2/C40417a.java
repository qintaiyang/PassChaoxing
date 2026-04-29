package p975u2;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40417a {

    /* renamed from: a */
    public String f147359a;

    /* renamed from: b */
    public String f147360b;

    /* renamed from: c */
    public String f147361c;

    /* renamed from: d */
    public String f147362d;

    /* renamed from: e */
    public String f147363e;

    /* renamed from: f */
    public String f147364f;

    /* renamed from: g */
    public String f147365g;

    public final String toString() {
        StringBuilder sb2;
        String strSubstring;
        StringBuilder sb3;
        String strSubstring2;
        StringBuilder sb4;
        String strSubstring3;
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Calendar.getInstance().getTime()));
        stringBuffer.append("," + this.f147359a);
        stringBuffer.append("," + this.f147360b);
        stringBuffer.append("," + this.f147361c);
        stringBuffer.append("," + this.f147362d);
        if (C39171a.m159571d(this.f147363e) || this.f147363e.length() < 20) {
            sb2 = new StringBuilder(",");
            strSubstring = this.f147363e;
        } else {
            sb2 = new StringBuilder(",");
            strSubstring = this.f147363e.substring(0, 20);
        }
        sb2.append(strSubstring);
        stringBuffer.append(sb2.toString());
        if (C39171a.m159571d(this.f147364f) || this.f147364f.length() < 20) {
            sb3 = new StringBuilder(",");
            strSubstring2 = this.f147364f;
        } else {
            sb3 = new StringBuilder(",");
            strSubstring2 = this.f147364f.substring(0, 20);
        }
        sb3.append(strSubstring2);
        stringBuffer.append(sb3.toString());
        if (C39171a.m159571d(this.f147365g) || this.f147365g.length() < 20) {
            sb4 = new StringBuilder(",");
            strSubstring3 = this.f147365g;
        } else {
            sb4 = new StringBuilder(",");
            strSubstring3 = this.f147365g.substring(0, 20);
        }
        sb4.append(strSubstring3);
        stringBuffer.append(sb4.toString());
        return stringBuffer.toString();
    }

    public C40417a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f147359a = str;
        this.f147360b = str2;
        this.f147361c = str3;
        this.f147362d = str4;
        this.f147363e = str5;
        this.f147364f = str6;
        this.f147365g = str7;
    }
}
