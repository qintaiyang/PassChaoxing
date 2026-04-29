package cn.fly.commons.p079cc;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import cn.fly.commons.C3387n;
import cn.fly.commons.p079cc.C3370x;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.scilab.forge.jlatexmath.TeXFormulaSettingsParser;

/* renamed from: cn.fly.commons.cc.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3368v {

    /* renamed from: a */
    static final HashMap<String, Class<?>> f4967a = new HashMap<>();

    /* renamed from: b */
    private final ArrayList<C3370x> f4968b;

    /* renamed from: c */
    private final ArrayList<Object> f4969c;

    /* renamed from: a */
    public void m6710a(HashMap<String, Object> map, C3366t c3366t) throws Throwable {
        C3364r c3364r = new C3364r(map, c3366t);
        m6707a(c3364r);
        m6709a(0, this.f4968b.size(), c3364r, null);
    }

    public C3368v(ArrayList<C3370x> arrayList, ArrayList<Object> arrayList2) {
        this.f4968b = arrayList;
        this.f4969c = arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        r0.f5002d = true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m6709a(int i11, int i12, C3364r c3364r, List<Object> list) throws Throwable {
        String string;
        C3370x.a aVar = new C3370x.a();
        aVar.f4999a = i11;
        aVar.f5000b = c3364r;
        aVar.f5001c = list;
        aVar.f5004f = this.f4968b;
        aVar.f5005g = this.f4969c;
        while (true) {
            try {
                if (aVar.f4999a >= i12) {
                    break;
                }
                if (c3364r.m6696f()) {
                    break;
                }
                this.f4968b.get(aVar.f4999a).m6739a(aVar);
                if (aVar.f5003e) {
                    break;
                } else {
                    aVar.f4999a++;
                }
            } catch (Throwable th2) {
                th = th2;
                if (th instanceof C3367u) {
                    string = th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage();
                    th = th.getCause();
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Suba Runtime Error: ");
                    sb2.append(th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage());
                    string = sb2.toString();
                }
                throw new C3367u(string + "\r\n\tat " + this.f4968b.get(aVar.f4999a).f4981b + " (" + this.f4968b.get(aVar.f4999a).f4982c + ")", th);
            }
        }
        if (aVar.f5002d || c3364r.m6694d() <= 0 || list == null) {
            return;
        }
        try {
            list.add(c3364r.m6682a());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m6707a(C3364r c3364r) {
        c3364r.m6686a("Object", Object.class);
        c3364r.m6686a("Class", Class.class);
        c3364r.m6686a("Method", Method.class);
        c3364r.m6686a("String", String.class);
        c3364r.m6686a("Thread", Thread.class);
        c3364r.m6686a(C3387n.m6897a("008Jehbe2ccb8ddBed"), Runnable.class);
        c3364r.m6686a(C3387n.m6897a("006^cjcadg;gd,bd"), System.class);
        c3364r.m6686a("File", File.class);
        c3364r.m6686a("URL", URL.class);
        c3364r.m6686a("Double", Double.class);
        c3364r.m6686a("Float", Float.class);
        c3364r.m6686a("Long", Long.class);
        c3364r.m6686a("Integer", Integer.class);
        c3364r.m6686a(C3387n.m6897a("005$cj:f+bibh]g"), Short.class);
        c3364r.m6686a("Byte", Byte.class);
        c3364r.m6686a("Number", Number.class);
        c3364r.m6686a(C3387n.m6897a("009VcbGfb^bh^bagd?bh"), Character.class);
        c3364r.m6686a("Boolean", Boolean.class);
        c3364r.m6686a(C3387n.m6897a("006ZbabibeddFed"), Double.TYPE);
        c3364r.m6686a(C3387n.m6897a("005(cdEe4bi1bg"), Float.TYPE);
        c3364r.m6686a("long", Long.TYPE);
        c3364r.m6686a(C3387n.m6897a("003HbgIcg"), Integer.TYPE);
        c3364r.m6686a("short", Short.TYPE);
        c3364r.m6686a("byte", Byte.TYPE);
        c3364r.m6686a(C3387n.m6897a("004afbDbh"), Character.TYPE);
        c3364r.m6686a(TypedValues.Custom.S_BOOLEAN, Boolean.TYPE);
        c3364r.m6686a("bigInt", BigInteger.class);
        c3364r.m6686a("BigInteger", BigInteger.class);
        c3364r.m6686a("bigDec", BigDecimal.class);
        c3364r.m6686a("BigDecimal", BigDecimal.class);
        c3364r.m6686a("List", List.class);
        c3364r.m6686a(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL, Map.class);
        c3364r.m6686a("Function", C3371y.class);
        c3364r.m6686a("fun", C3371y.class);
        c3364r.m6686a("Range", C3372z.class);
        c3364r.m6686a("Array", Array.class);
        c3364r.m6686a("Suba", C3369w.class);
        c3364r.m6686a("VM", C3369w.class);
        for (Map.Entry<String, Class<?>> entry : f4967a.entrySet()) {
            c3364r.m6686a(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: a */
    public ArrayList<C3370x> m6708a() {
        return this.f4968b;
    }
}
