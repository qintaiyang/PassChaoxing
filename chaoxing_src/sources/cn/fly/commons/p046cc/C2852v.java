package cn.fly.commons.p046cc;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import cn.fly.commons.C2871n;
import cn.fly.commons.p046cc.C2854x;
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
public class C2852v {

    /* renamed from: a */
    static final HashMap<String, Class<?>> f3260a = new HashMap<>();

    /* renamed from: b */
    private final ArrayList<C2854x> f3261b;

    /* renamed from: c */
    private final ArrayList<Object> f3262c;

    /* renamed from: a */
    public void m3419a(HashMap<String, Object> map, C2850t c2850t) throws Throwable {
        C2848r c2848r = new C2848r(map, c2850t);
        m3416a(c2848r);
        m3418a(0, this.f3261b.size(), c2848r, null);
    }

    public C2852v(ArrayList<C2854x> arrayList, ArrayList<Object> arrayList2) {
        this.f3261b = arrayList;
        this.f3262c = arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        r0.f3295d = true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3418a(int i9, int i10, C2848r c2848r, List<Object> list) throws Throwable {
        String string;
        C2854x.a aVar = new C2854x.a();
        aVar.f3292a = i9;
        aVar.f3293b = c2848r;
        aVar.f3294c = list;
        aVar.f3297f = this.f3261b;
        aVar.f3298g = this.f3262c;
        while (true) {
            try {
                if (aVar.f3292a >= i10) {
                    break;
                }
                if (c2848r.m3405f()) {
                    break;
                }
                this.f3261b.get(aVar.f3292a).m3448a(aVar);
                if (aVar.f3296e) {
                    break;
                } else {
                    aVar.f3292a++;
                }
            } catch (Throwable th) {
                th = th;
                if (th instanceof C2851u) {
                    string = th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage();
                    th = th.getCause();
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Suba Runtime Error: ");
                    sb.append(th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage());
                    string = sb.toString();
                }
                throw new C2851u(string + "\r\n\tat " + this.f3261b.get(aVar.f3292a).f3274b + " (" + this.f3261b.get(aVar.f3292a).f3275c + ")", th);
            }
        }
        if (aVar.f3295d || c2848r.m3403d() <= 0 || list == null) {
            return;
        }
        try {
            list.add(c2848r.m3391a());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m3416a(C2848r c2848r) {
        c2848r.m3395a("Object", Object.class);
        c2848r.m3395a("Class", Class.class);
        c2848r.m3395a("Method", Method.class);
        c2848r.m3395a("String", String.class);
        c2848r.m3395a("Thread", Thread.class);
        c2848r.m3395a(C2871n.m3606a("008Jehbe2ccb8ddBed"), Runnable.class);
        c2848r.m3395a(C2871n.m3606a("006^cjcadg;gd,bd"), System.class);
        c2848r.m3395a("File", File.class);
        c2848r.m3395a("URL", URL.class);
        c2848r.m3395a("Double", Double.class);
        c2848r.m3395a("Float", Float.class);
        c2848r.m3395a("Long", Long.class);
        c2848r.m3395a("Integer", Integer.class);
        c2848r.m3395a(C2871n.m3606a("005$cj:f+bibh]g"), Short.class);
        c2848r.m3395a("Byte", Byte.class);
        c2848r.m3395a("Number", Number.class);
        c2848r.m3395a(C2871n.m3606a("009VcbGfb^bh^bagd?bh"), Character.class);
        c2848r.m3395a("Boolean", Boolean.class);
        c2848r.m3395a(C2871n.m3606a("006ZbabibeddFed"), Double.TYPE);
        c2848r.m3395a(C2871n.m3606a("005(cdEe4bi1bg"), Float.TYPE);
        c2848r.m3395a("long", Long.TYPE);
        c2848r.m3395a(C2871n.m3606a("003HbgIcg"), Integer.TYPE);
        c2848r.m3395a("short", Short.TYPE);
        c2848r.m3395a("byte", Byte.TYPE);
        c2848r.m3395a(C2871n.m3606a("004afbDbh"), Character.TYPE);
        c2848r.m3395a(TypedValues.Custom.S_BOOLEAN, Boolean.TYPE);
        c2848r.m3395a("bigInt", BigInteger.class);
        c2848r.m3395a("BigInteger", BigInteger.class);
        c2848r.m3395a("bigDec", BigDecimal.class);
        c2848r.m3395a("BigDecimal", BigDecimal.class);
        c2848r.m3395a("List", List.class);
        c2848r.m3395a(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL, Map.class);
        c2848r.m3395a("Function", C2855y.class);
        c2848r.m3395a("fun", C2855y.class);
        c2848r.m3395a("Range", C2856z.class);
        c2848r.m3395a("Array", Array.class);
        c2848r.m3395a("Suba", C2853w.class);
        c2848r.m3395a("VM", C2853w.class);
        for (Map.Entry<String, Class<?>> entry : f3260a.entrySet()) {
            c2848r.m3395a(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: a */
    public ArrayList<C2854x> m3417a() {
        return this.f3261b;
    }
}
