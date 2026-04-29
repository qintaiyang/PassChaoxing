package com.baidu.p088b.p090b;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.baidu.b.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4061c {

    /* renamed from: a */
    private a f8294a;

    /* renamed from: b */
    private Map f8295b = new HashMap();

    /* renamed from: com.baidu.b.b.c$a */
    public interface a {
        /* renamed from: a */
        List mo9065a();
    }

    /* renamed from: a */
    public List m9139a() {
        return new ArrayList(this.f8295b.values());
    }

    public C4061c(a aVar) {
        this.f8294a = aVar;
        for (AbstractC4059a abstractC4059a : aVar.mo9065a()) {
            this.f8295b.put(abstractC4059a.m9125a(), abstractC4059a);
        }
    }
}
