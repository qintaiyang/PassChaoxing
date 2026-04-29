package cn.fly.commons.p031cc;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import cn.fly.commons.C2788n;
import cn.fly.commons.p031cc.C2771x;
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

/* renamed from: cn.fly.commons.cc.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2769v {

    /* renamed from: a */
    static final HashMap<String, Class<?>> f3018a = new HashMap<>();

    /* renamed from: b */
    private final ArrayList<C2771x> f3019b;

    /* renamed from: c */
    private final ArrayList<Object> f3020c;

    /* renamed from: a */
    public void m3140a(HashMap<String, Object> map, C2767t c2767t) throws Throwable {
        C2765r c2765r = new C2765r(map, c2767t);
        m3137a(c2765r);
        m3139a(0, this.f3019b.size(), c2765r, null);
    }

    public C2769v(ArrayList<C2771x> arrayList, ArrayList<Object> arrayList2) {
        this.f3019b = arrayList;
        this.f3020c = arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        r0.f3053d = true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3139a(int i2, int i3, C2765r c2765r, List<Object> list) throws Throwable {
        String string;
        C2771x.a aVar = new C2771x.a();
        aVar.f3050a = i2;
        aVar.f3051b = c2765r;
        aVar.f3052c = list;
        aVar.f3055f = this.f3019b;
        aVar.f3056g = this.f3020c;
        while (true) {
            try {
                if (aVar.f3050a >= i3) {
                    break;
                }
                if (c2765r.m3126f()) {
                    break;
                }
                this.f3019b.get(aVar.f3050a).m3169a(aVar);
                if (aVar.f3054e) {
                    break;
                } else {
                    aVar.f3050a++;
                }
            } catch (Throwable th) {
                th = th;
                if (th instanceof C2768u) {
                    string = th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage();
                    th = th.getCause();
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Suba Runtime Error: ");
                    sb.append(th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage());
                    string = sb.toString();
                }
                throw new C2768u(string + "\r\n\tat " + this.f3019b.get(aVar.f3050a).f3032b + " (" + this.f3019b.get(aVar.f3050a).f3033c + ")", th);
            }
        }
        if (aVar.f3053d || c2765r.m3124d() <= 0 || list == null) {
            return;
        }
        try {
            list.add(c2765r.m3112a());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m3137a(C2765r c2765r) {
        c2765r.m3116a("Object", Object.class);
        c2765r.m3116a("Class", Class.class);
        c2765r.m3116a("Method", Method.class);
        c2765r.m3116a("String", String.class);
        c2765r.m3116a("Thread", Thread.class);
        c2765r.m3116a(C2788n.m3334a("008Jehbe2ccb8ddBed"), Runnable.class);
        c2765r.m3116a(C2788n.m3334a("006^cjcadg;gd,bd"), System.class);
        c2765r.m3116a("File", File.class);
        c2765r.m3116a("URL", URL.class);
        c2765r.m3116a("Double", Double.class);
        c2765r.m3116a("Float", Float.class);
        c2765r.m3116a("Long", Long.class);
        c2765r.m3116a("Integer", Integer.class);
        c2765r.m3116a(C2788n.m3334a("005$cj:f+bibh]g"), Short.class);
        c2765r.m3116a("Byte", Byte.class);
        c2765r.m3116a("Number", Number.class);
        c2765r.m3116a(C2788n.m3334a("009VcbGfb^bh^bagd?bh"), Character.class);
        c2765r.m3116a("Boolean", Boolean.class);
        c2765r.m3116a(C2788n.m3334a("006ZbabibeddFed"), Double.TYPE);
        c2765r.m3116a(C2788n.m3334a("005(cdEe4bi1bg"), Float.TYPE);
        c2765r.m3116a("long", Long.TYPE);
        c2765r.m3116a(C2788n.m3334a("003HbgIcg"), Integer.TYPE);
        c2765r.m3116a("short", Short.TYPE);
        c2765r.m3116a("byte", Byte.TYPE);
        c2765r.m3116a(C2788n.m3334a("004afbDbh"), Character.TYPE);
        c2765r.m3116a(TypedValues.Custom.S_BOOLEAN, Boolean.TYPE);
        c2765r.m3116a("bigInt", BigInteger.class);
        c2765r.m3116a("BigInteger", BigInteger.class);
        c2765r.m3116a("bigDec", BigDecimal.class);
        c2765r.m3116a("BigDecimal", BigDecimal.class);
        c2765r.m3116a("List", List.class);
        c2765r.m3116a("Map", Map.class);
        c2765r.m3116a("Function", C2772y.class);
        c2765r.m3116a("fun", C2772y.class);
        c2765r.m3116a("Range", C2773z.class);
        c2765r.m3116a("Array", Array.class);
        c2765r.m3116a("Suba", C2770w.class);
        c2765r.m3116a("VM", C2770w.class);
        for (Map.Entry<String, Class<?>> entry : f3018a.entrySet()) {
            c2765r.m3116a(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: a */
    public ArrayList<C2771x> m3138a() {
        return this.f3019b;
    }
}
