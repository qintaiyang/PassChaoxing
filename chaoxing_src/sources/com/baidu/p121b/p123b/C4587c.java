package com.baidu.p121b.p123b;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.baidu.b.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4587c {

    /* renamed from: a */
    private a f10021a;

    /* renamed from: b */
    private Map f10022b = new HashMap();

    /* renamed from: com.baidu.b.b.c$a */
    public interface a {
        /* renamed from: a */
        List mo12346a();
    }

    /* renamed from: a */
    public List m12420a() {
        return new ArrayList(this.f10022b.values());
    }

    public C4587c(a aVar) {
        this.f10021a = aVar;
        for (AbstractC4585a abstractC4585a : aVar.mo12346a()) {
            this.f10022b.put(abstractC4585a.m12406a(), abstractC4585a);
        }
    }
}
