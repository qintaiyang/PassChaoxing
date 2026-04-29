package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.regex.Pattern;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.b7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40908b7 implements InterfaceC41010o2 {

    /* renamed from: b */
    public static final C40908b7 f148838b = new C40908b7();

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        String strPattern;
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        String name = obj.getClass().getName();
        if (name.equals("java.util.regex.Pattern")) {
            strPattern = ((Pattern) obj).pattern();
        } else {
            if (name.equals("net.sf.json.JSONNull")) {
                jSONWriter.mo10277g2();
                return;
            }
            if (name.equals("java.net.Inet6Address") || name.equals("java.net.Inet4Address")) {
                strPattern = ((InetAddress) obj).getHostName();
            } else {
                if (!name.equals("java.text.SimpleDateFormat")) {
                    if (!name.equals("java.net.InetSocketAddress")) {
                        throw new JSONException("not support class : " + name);
                    }
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) obj;
                    jSONWriter.mo10276g1();
                    jSONWriter.mo10258Z1("address");
                    jSONWriter.mo10324v1();
                    jSONWriter.mo10291l1(inetSocketAddress.getAddress());
                    jSONWriter.mo10258Z1("port");
                    jSONWriter.mo10324v1();
                    jSONWriter.mo10244O1(inetSocketAddress.getPort());
                    jSONWriter.mo10281i();
                    return;
                }
                strPattern = ((SimpleDateFormat) obj).toPattern();
            }
        }
        jSONWriter.mo10305p2(strPattern);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: C */
    public /* synthetic */ void mo9777C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        C40903b2.m166015r(this, jSONWriter, obj, obj2, type, j11);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: E */
    public /* synthetic */ AbstractC40927e mo9778E(String str) {
        return C40903b2.m166000c(this, str);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: F */
    public /* synthetic */ boolean mo9779F(JSONWriter jSONWriter) {
        return C40903b2.m166002e(this, jSONWriter);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: G */
    public /* synthetic */ boolean mo9780G(JSONWriter jSONWriter) {
        return C40903b2.m166013p(this, jSONWriter);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: H */
    public /* synthetic */ void mo9781H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        C40903b2.m166009l(this, jSONWriter, obj, obj2, type, j11);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: J */
    public /* synthetic */ List mo9782J() {
        return C40903b2.m166001d(this);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: M */
    public /* synthetic */ void mo9783M(InterfaceC0047v interfaceC0047v) {
        C40903b2.m166004g(this, interfaceC0047v);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: N */
    public /* synthetic */ AbstractC40927e mo9784N(long j11) {
        return C40903b2.m165999b(this, j11);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: R */
    public /* synthetic */ void mo9785R(InterfaceC0040o interfaceC0040o) {
        C40903b2.m166003f(this, interfaceC0040o);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: b */
    public /* synthetic */ long mo9786b() {
        return C40903b2.m165998a(this);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: h */
    public /* synthetic */ void mo9788h(InterfaceC0032g0 interfaceC0032g0) {
        C40903b2.m166007j(this, interfaceC0032g0);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: j */
    public /* synthetic */ void mo9789j(InterfaceC0050y interfaceC0050y) {
        C40903b2.m166006i(this, interfaceC0050y);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: l */
    public /* synthetic */ void mo9790l(JSONWriter jSONWriter, Object obj) {
        C40903b2.m166014q(this, jSONWriter, obj);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public /* synthetic */ void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        C40903b2.m166012o(this, jSONWriter, obj, obj2, type, j11);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: o */
    public /* synthetic */ void mo9792o(InterfaceC0049x interfaceC0049x) {
        C40903b2.m166005h(this, interfaceC0049x);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: t */
    public /* synthetic */ void mo9793t(JSONWriter jSONWriter, Object obj) {
        C40903b2.m166010m(this, jSONWriter, obj);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: y */
    public /* synthetic */ void mo9794y(JSONWriter jSONWriter, Object obj) {
        C40903b2.m166008k(this, jSONWriter, obj);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: z */
    public /* synthetic */ void mo9795z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        C40903b2.m166011n(this, jSONWriter, obj, obj2, type, j11);
    }
}
