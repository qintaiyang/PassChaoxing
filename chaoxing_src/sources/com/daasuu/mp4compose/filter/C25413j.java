package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p606gv.C33413a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25413j extends C25411i {

    /* renamed from: s */
    public final Collection<C25411i> f96876s;

    /* renamed from: t */
    public final ArrayList<Pair<C25411i, C33413a>> f96877t;

    /* renamed from: u */
    public int f96878u;

    public C25413j(C25411i... c25411iArr) {
        this(Arrays.asList(c25411iArr));
    }

    public C25413j(Collection<C25411i> collection) {
        this.f96877t = new ArrayList<>();
        this.f96876s = collection;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: a */
    public void mo103942a(int i11, C33413a c33413a) {
        this.f96878u = i11;
        Iterator<Pair<C25411i, C33413a>> it = this.f96877t.iterator();
        while (it.hasNext()) {
            Pair<C25411i, C33413a> next = it.next();
            Object obj = next.second;
            if (obj != null) {
                if (next.first != null) {
                    ((C33413a) obj).m135352a();
                    GLES20.glClear(16384);
                    ((C25411i) next.first).mo103942a(this.f96878u, (C33413a) next.second);
                }
                this.f96878u = ((C33413a) next.second).m135354c();
            } else {
                if (c33413a != null) {
                    c33413a.m135352a();
                } else {
                    GLES20.glBindFramebuffer(36160, 0);
                }
                Object obj2 = next.first;
                if (obj2 != null) {
                    ((C25411i) obj2).mo103942a(this.f96878u, c33413a);
                }
            }
        }
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: f */
    public void mo103946f() {
        Iterator<Pair<C25411i, C33413a>> it = this.f96877t.iterator();
        while (it.hasNext()) {
            Pair<C25411i, C33413a> next = it.next();
            Object obj = next.first;
            if (obj != null) {
                ((C25411i) obj).mo103946f();
            }
            Object obj2 = next.second;
            if (obj2 != null) {
                ((C33413a) obj2).m135356e();
            }
        }
        this.f96877t.clear();
        super.mo103946f();
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: i */
    public void mo103909i(int i11, int i12) {
        super.mo103909i(i11, i12);
        Iterator<Pair<C25411i, C33413a>> it = this.f96877t.iterator();
        while (it.hasNext()) {
            Pair<C25411i, C33413a> next = it.next();
            Object obj = next.first;
            if (obj != null) {
                ((C25411i) obj).mo103909i(i11, i12);
            }
            Object obj2 = next.second;
            if (obj2 != null) {
                ((C33413a) obj2).m135357f(i11, i12);
            }
        }
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: j */
    public void mo103949j() {
        C33413a c33413a;
        super.mo103949j();
        Collection<C25411i> collection = this.f96876s;
        if (collection != null) {
            int size = collection.size();
            int i11 = 0;
            for (C25411i c25411i : this.f96876s) {
                c25411i.mo103949j();
                i11++;
                if (i11 < size) {
                    c33413a = new C33413a();
                } else {
                    c33413a = null;
                }
                this.f96877t.add(Pair.create(c25411i, c33413a));
            }
        }
    }
}
