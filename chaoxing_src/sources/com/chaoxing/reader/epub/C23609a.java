package com.chaoxing.reader.epub;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23609a {

    /* renamed from: a */
    public final List<AbstractC23652k1> f87858a = new ArrayList();

    /* renamed from: b */
    public final List<a> f87859b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.a$a */
    public interface a {
        /* renamed from: a */
        void mo95343a(C23609a loader, int count);
    }

    /* renamed from: a */
    public void m95337a(AbstractC23652k1 executor) {
        this.f87858a.add(executor);
        for (a aVar : this.f87859b) {
            if (aVar != null) {
                aVar.mo95343a(this, this.f87858a.size());
            }
        }
    }

    /* renamed from: b */
    public void m95338b(a listener) {
        this.f87859b.add(listener);
    }

    /* renamed from: c */
    public void m95339c() {
        Iterator<AbstractC23652k1> it = this.f87858a.iterator();
        while (it.hasNext()) {
            it.next().m95502c();
        }
        this.f87858a.clear();
    }

    /* renamed from: d */
    public int m95340d() {
        return this.f87858a.size();
    }

    /* renamed from: e */
    public void m95341e(AbstractC23652k1 executor) {
        this.f87858a.remove(executor);
        for (a aVar : this.f87859b) {
            if (aVar != null) {
                aVar.mo95343a(this, this.f87858a.size());
            }
        }
    }

    /* renamed from: f */
    public void m95342f(a listener) {
        this.f87859b.remove(listener);
    }
}
