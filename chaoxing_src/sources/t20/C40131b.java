package t20;

import java.text.SimpleDateFormat;
import java.util.TimeZone;
import t20.C40137h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t20.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40131b {

    /* renamed from: a */
    public final int f146241a;

    /* renamed from: b */
    public String f146242b;

    /* renamed from: c */
    public C40137h.a f146243c;

    /* renamed from: d */
    public String f146244d;

    /* renamed from: e */
    public int f146245e;

    /* renamed from: f */
    public int f146246f;

    /* renamed from: g */
    public SimpleDateFormat f146247g = new SimpleDateFormat("mm:ss");

    /* renamed from: h */
    public SimpleDateFormat f146248h = new SimpleDateFormat("H:mm:ss");

    /* renamed from: a */
    public void m163123a(C40137h.a aVar, int i11) {
        this.f146243c = aVar;
        this.f146244d = (i11 < 3600000 ? this.f146247g : this.f146248h).format(Integer.valueOf(i11));
    }

    public String toString() {
        return this.f146242b;
    }

    public C40131b(int i11, String str) {
        this.f146241a = i11;
        this.f146242b = str;
        this.f146247g.setTimeZone(TimeZone.getTimeZone("GMT+0"));
        this.f146248h.setTimeZone(TimeZone.getTimeZone("GMT+0"));
    }
}
