package net.lingala.zip4j.tasks;

import a80.C0109c;
import b80.AbstractC2912h;
import b80.C2915k;
import d80.C32456j;
import d80.C32458l;
import d80.C32459m;
import d80.C32464r;
import e80.C32758i0;
import java.io.IOException;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37933i extends AbstractC37926b<a> {

    /* renamed from: f */
    public final char[] f140055f;

    /* renamed from: g */
    public AbstractC2912h f140056g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lingala.zip4j.tasks.i$a */
    public static class a extends AbstractC37928d {

        /* renamed from: b */
        public final String f140057b;

        public a(String str, C32459m c32459m) {
            super(c32459m);
            this.f140057b = str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[Catch: all -> 0x0065, SYNTHETIC, TRY_LEAVE, TryCatch #0 {all -> 0x0065, blocks: (B:36:0x007b, B:35:0x0078, B:22:0x0061, B:31:0x0072), top: B:43:0x0000, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[SYNTHETIC] */
    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo156168f(a aVar, ProgressMonitor progressMonitor) throws Throwable {
        C37933i c37933i;
        AbstractC2912h abstractC2912h;
        Throwable th2;
        try {
            try {
                C2915k c2915kM156197y = m156197y(aVar.f140042a);
                try {
                    for (C32456j c32456j : m156152q().m132256b().m132151b()) {
                        if (c32456j.m132129j().startsWith("__MACOSX")) {
                            try {
                                progressMonitor.m156130x(c32456j.m132134o());
                            } catch (Throwable th3) {
                                th2 = th3;
                                c37933i = this;
                                if (c2915kM156197y != null) {
                                }
                            }
                        } else {
                            this.f140056g.mo4056a(c32456j);
                            c37933i = this;
                            ProgressMonitor progressMonitor2 = progressMonitor;
                            try {
                                c37933i.m156150o(c2915kM156197y, c32456j, aVar.f140057b, null, progressMonitor2, new byte[aVar.f140042a.m132210a()]);
                                m156190j();
                                progressMonitor = progressMonitor2;
                            } catch (Throwable th4) {
                                th = th4;
                                th2 = th;
                                if (c2915kM156197y != null) {
                                    throw th2;
                                }
                                try {
                                    c2915kM156197y.close();
                                    throw th2;
                                } catch (Throwable th5) {
                                    th2.addSuppressed(th5);
                                    throw th2;
                                }
                            }
                        }
                    }
                    if (c2915kM156197y != null) {
                        c2915kM156197y.close();
                    }
                    AbstractC2912h abstractC2912h2 = this.f140056g;
                    if (abstractC2912h2 != null) {
                        abstractC2912h2.close();
                    }
                } catch (Throwable th6) {
                    th = th6;
                    c37933i = this;
                }
            } catch (Throwable th7) {
                th = th7;
                Throwable th8 = th;
                abstractC2912h = c37933i.f140056g;
                if (abstractC2912h != null) {
                    throw th8;
                }
                abstractC2912h.close();
                throw th8;
            }
        } catch (Throwable th9) {
            th = th9;
            c37933i = this;
            Throwable th82 = th;
            abstractC2912h = c37933i.f140056g;
            if (abstractC2912h != null) {
            }
        }
    }

    public C37933i(C32464r c32464r, char[] cArr, C32458l c32458l, AbstractC37932h.b bVar) {
        super(c32464r, c32458l, bVar);
        this.f140055f = cArr;
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public long mo156167d(a aVar) {
        return C0109c.m537g(m156152q().m132256b().m132151b());
    }

    /* renamed from: x */
    public final C32456j m156196x(C32464r c32464r) {
        if (c32464r.m132256b() != null && c32464r.m132256b().m132151b() != null && c32464r.m132256b().m132151b().size() != 0) {
            return c32464r.m132256b().m132151b().get(0);
        }
        return null;
    }

    /* renamed from: y */
    public final C2915k m156197y(C32459m c32459m) throws IOException {
        this.f140056g = C32758i0.m133208b(m156152q());
        C32456j c32456jM156196x = m156196x(m156152q());
        if (c32456jM156196x != null) {
            this.f140056g.mo4056a(c32456jM156196x);
        }
        return new C2915k(this.f140056g, this.f140055f, c32459m);
    }
}
