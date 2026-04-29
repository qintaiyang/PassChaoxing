package com.umeng.commonsdk.statistics.idtracking;

import com.umeng.commonsdk.statistics.proto.C30957a;
import com.umeng.commonsdk.statistics.proto.C30958b;
import com.umeng.commonsdk.statistics.proto.C30959c;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.idtracking.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC30934a {

    /* renamed from: a */
    private final int f119217a = 10;

    /* renamed from: b */
    private final int f119218b = 100;

    /* renamed from: c */
    private final String f119219c;

    /* renamed from: d */
    private List<C30957a> f119220d;

    /* renamed from: e */
    private C30958b f119221e;

    /* renamed from: a */
    public boolean m126248a() {
        return m126243g();
    }

    /* renamed from: f */
    public abstract String mo126253f();

    /* renamed from: g */
    private boolean m126243g() {
        C30958b c30958b = this.f119221e;
        String strM126356b = c30958b == null ? null : c30958b.m126356b();
        int iM126364h = c30958b == null ? 0 : c30958b.m126364h();
        String strM126244a = m126244a(mo126253f());
        if (strM126244a == null || strM126244a.equals(strM126356b)) {
            return false;
        }
        if (c30958b == null) {
            c30958b = new C30958b();
        }
        c30958b.m126353a(strM126244a);
        c30958b.m126352a(System.currentTimeMillis());
        c30958b.m126351a(iM126364h + 1);
        C30957a c30957a = new C30957a();
        c30957a.m126315a(this.f119219c);
        c30957a.m126320c(strM126244a);
        c30957a.m126317b(strM126356b);
        c30957a.m126314a(c30958b.m126361e());
        if (this.f119220d == null) {
            this.f119220d = new ArrayList(2);
        }
        this.f119220d.add(c30957a);
        if (this.f119220d.size() > 10) {
            this.f119220d.remove(0);
        }
        this.f119221e = c30958b;
        return true;
    }

    /* renamed from: a */
    public void m126245a(C30958b c30958b) {
        this.f119221e = c30958b;
    }

    /* renamed from: b */
    public String m126249b() {
        return this.f119219c;
    }

    /* renamed from: c */
    public boolean m126250c() {
        C30958b c30958b = this.f119221e;
        return c30958b == null || c30958b.m126364h() <= 100;
    }

    /* renamed from: d */
    public C30958b m126251d() {
        return this.f119221e;
    }

    /* renamed from: e */
    public List<C30957a> m126252e() {
        return this.f119220d;
    }

    public AbstractC30934a(String str) {
        this.f119219c = str;
    }

    /* renamed from: a */
    public void m126247a(List<C30957a> list) {
        this.f119220d = list;
    }

    /* renamed from: a */
    public String m126244a(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0 || "0".equals(strTrim) || "unknown".equals(strTrim.toLowerCase(Locale.US))) {
            return null;
        }
        return strTrim;
    }

    /* renamed from: a */
    public void m126246a(C30959c c30959c) {
        this.f119221e = c30959c.m126393c().get(this.f119219c);
        List<C30957a> listM126399h = c30959c.m126399h();
        if (listM126399h == null || listM126399h.size() <= 0) {
            return;
        }
        if (this.f119220d == null) {
            this.f119220d = new ArrayList();
        }
        for (C30957a c30957a : listM126399h) {
            if (this.f119219c.equals(c30957a.f119287a)) {
                this.f119220d.add(c30957a);
            }
        }
    }
}
