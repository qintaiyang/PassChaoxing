package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.tencent.connect.common.Constants;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27020j {

    /* renamed from: a */
    public final C33701a f101755a;

    /* renamed from: b */
    public final C27028r f101756b;

    /* renamed from: a */
    public static AbstractC27020j m108706a(C33701a c33701a) {
        if (c33701a.m136446j(1)) {
            return new C27017g(c33701a);
        }
        if (!c33701a.m136446j(2)) {
            return new C27021k(c33701a);
        }
        int iM108727g = C27028r.m108727g(c33701a, 1, 4);
        if (iM108727g == 4) {
            return new C27011a(c33701a);
        }
        if (iM108727g == 5) {
            return new C27012b(c33701a);
        }
        int iM108727g2 = C27028r.m108727g(c33701a, 1, 5);
        if (iM108727g2 == 12) {
            return new C27013c(c33701a);
        }
        if (iM108727g2 == 13) {
            return new C27014d(c33701a);
        }
        switch (C27028r.m108727g(c33701a, 1, 7)) {
            case 56:
                return new C27015e(c33701a, "310", "11");
            case 57:
                return new C27015e(c33701a, "320", "11");
            case 58:
                return new C27015e(c33701a, "310", "13");
            case 59:
                return new C27015e(c33701a, "320", "13");
            case 60:
                return new C27015e(c33701a, "310", "15");
            case 61:
                return new C27015e(c33701a, "320", "15");
            case 62:
                return new C27015e(c33701a, "310", Constants.VIA_REPORT_TYPE_START_GROUP);
            case 63:
                return new C27015e(c33701a, "320", Constants.VIA_REPORT_TYPE_START_GROUP);
            default:
                throw new IllegalStateException("unknown decoder: " + c33701a);
        }
    }

    /* renamed from: d */
    public abstract String mo108700d() throws NotFoundException, FormatException;

    /* renamed from: b */
    public final C27028r m108707b() {
        return this.f101756b;
    }

    /* renamed from: c */
    public final C33701a m108708c() {
        return this.f101755a;
    }

    public AbstractC27020j(C33701a c33701a) {
        this.f101755a = c33701a;
        this.f101756b = new C27028r(c33701a);
    }
}
