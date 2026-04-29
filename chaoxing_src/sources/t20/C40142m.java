package t20;

import java.text.SimpleDateFormat;
import java.util.TimeZone;
import t20.C40137h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t20.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40142m {

    /* renamed from: a */
    public final int f146339a;

    /* renamed from: b */
    public String f146340b;

    /* renamed from: c */
    public C40137h.c f146341c;

    /* renamed from: d */
    public C40137h.c f146342d;

    /* renamed from: e */
    public String f146343e;

    /* renamed from: f */
    public String f146344f;

    /* renamed from: g */
    public int f146345g;

    /* renamed from: h */
    public SimpleDateFormat f146346h = new SimpleDateFormat("mm:ss");

    /* renamed from: i */
    public SimpleDateFormat f146347i = new SimpleDateFormat("H:mm:ss");

    /* renamed from: a */
    public void m163125a(C40137h.c cVar, int i11, int i12) {
        if (this.f146341c == null) {
            this.f146341c = cVar;
            if (i11 <= 0) {
                this.f146343e = "unknown";
            } else {
                this.f146343e = (i11 < 3600000 ? this.f146346h : this.f146347i).format(Integer.valueOf(i11));
            }
        } else {
            this.f146342d = cVar;
            if (i11 <= 0) {
                this.f146344f = "unknown";
            } else {
                this.f146344f = (i11 < 3600000 ? this.f146346h : this.f146347i).format(Integer.valueOf(i11));
            }
        }
        this.f146345g = i12;
    }

    public C40142m(int i11, String str) {
        this.f146339a = i11;
        this.f146340b = str;
        this.f146346h.setTimeZone(TimeZone.getTimeZone("GMT+0"));
        this.f146347i.setTimeZone(TimeZone.getTimeZone("GMT+0"));
    }
}
