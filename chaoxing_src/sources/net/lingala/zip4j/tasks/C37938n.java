package net.lingala.zip4j.tasks;

import a80.C0110d;
import c80.C3161h;
import d80.C32453g;
import d80.C32459m;
import d80.C32464r;
import java.io.IOException;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37938n extends AbstractC37932h<a> {

    /* renamed from: d */
    public final C32464r f140073d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lingala.zip4j.tasks.n$a */
    public static class a extends AbstractC37928d {

        /* renamed from: b */
        public String f140074b;

        public a(String str, C32459m c32459m) {
            super(c32459m);
            this.f140074b = str;
        }
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: g */
    public ProgressMonitor.Task mo156131g() {
        return ProgressMonitor.Task.SET_COMMENT;
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public long mo156167d(a aVar) {
        return 0L;
    }

    public C37938n(C32464r c32464r, AbstractC37932h.b bVar) {
        super(bVar);
        this.f140073d = c32464r;
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo156168f(a aVar, ProgressMonitor progressMonitor) throws IOException {
        if (aVar.f140074b != null) {
            C32453g c32453gM132259e = this.f140073d.m132259e();
            c32453gM132259e.m132172k(aVar.f140074b);
            C3161h c3161h = new C3161h(this.f140073d.m132265m());
            try {
                if (this.f140073d.m132268p()) {
                    c3161h.m5333v(this.f140073d.m132264l().m132222f());
                } else {
                    c3161h.m5333v(c32453gM132259e.m132168g());
                }
                new C0110d().m542e(this.f140073d, c3161h, aVar.f140042a.m132211b());
                c3161h.close();
                return;
            } catch (Throwable th2) {
                try {
                    c3161h.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        throw new ZipException("comment is null, cannot update Zip file with comment");
    }
}
