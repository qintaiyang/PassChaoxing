package p1131yq;

import android.graphics.PointF;
import android.text.TextUtils;
import java.util.List;
import p1059wq.C41223a;
import p1095xq.AbstractC41454a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yq.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41757d {

    /* renamed from: a */
    public String f151402a;

    /* renamed from: b */
    public String f151403b;

    /* renamed from: c */
    public String f151404c;

    /* renamed from: d */
    public String f151405d;

    /* renamed from: e */
    public int f151406e;

    /* renamed from: f */
    public String f151407f;

    /* renamed from: g */
    public float f151408g;

    /* renamed from: h */
    public int f151409h;

    /* renamed from: k */
    public float f151412k;

    /* renamed from: l */
    public float f151413l;

    /* renamed from: m */
    public List<PointF> f151414m;

    /* renamed from: n */
    public String f151415n;

    /* renamed from: o */
    public int f151416o;

    /* renamed from: p */
    public String f151417p = "";

    /* renamed from: i */
    public PointF f151410i = new PointF();

    /* renamed from: j */
    public PointF f151411j = new PointF();

    /* renamed from: a */
    public AbstractC41454a m168858a() {
        int iM168859b = m168859b(this.f151407f);
        if (iM168859b == -1) {
            return null;
        }
        C41758e c41758e = new C41758e(iM168859b);
        AbstractC41454a abstractC41454aM166657a = C41223a.m166657a(c41758e);
        abstractC41454aM166657a.m167793A(false);
        abstractC41454aM166657a.mo167805l(c41758e);
        abstractC41454aM166657a.mo167800g(this.f151408g);
        abstractC41454aM166657a.mo167802i(new C41754a(this.f151409h));
        if (iM168859b == 3) {
            abstractC41454aM166657a.mo167799f().add(this.f151410i);
            abstractC41454aM166657a.mo167799f().add(this.f151411j);
        } else if (iM168859b == 1) {
            int iAbs = (int) Math.abs(this.f151410i.x - this.f151411j.x);
            int iAbs2 = (int) Math.abs(this.f151410i.y - this.f151411j.y);
            if (iAbs > 20 && iAbs2 > 20) {
                C41758e c41758e2 = new C41758e(4);
                abstractC41454aM166657a = C41223a.m166657a(c41758e2);
                abstractC41454aM166657a.m167793A(false);
                abstractC41454aM166657a.mo167805l(c41758e2);
                abstractC41454aM166657a.mo167800g(this.f151408g);
                abstractC41454aM166657a.mo167802i(new C41754a(this.f151409h));
            }
            abstractC41454aM166657a.mo167799f().add(this.f151410i);
            abstractC41454aM166657a.mo167799f().add(this.f151411j);
        } else if (iM168859b == 5) {
            List<PointF> list = this.f151414m;
            if (list != null && list.size() > 0) {
                abstractC41454aM166657a.mo167799f().addAll(this.f151414m);
            }
        } else if (iM168859b == 2) {
            abstractC41454aM166657a.setContent(this.f151415n);
            abstractC41454aM166657a.mo167799f().add(this.f151410i);
        }
        abstractC41454aM166657a.mo167804k(this.f151417p);
        return abstractC41454aM166657a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m168859b(String type) {
        if (!TextUtils.isEmpty(type)) {
            type.getClass();
            switch (type) {
                case "Line":
                    return 3;
                case "Note":
                    return 2;
                case "HighLight":
                    return 1;
                case "FreedomLine":
                    return 5;
            }
        }
        return -1;
    }
}
