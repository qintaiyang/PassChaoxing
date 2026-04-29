package net.lingala.zip4j.tasks;

import a80.C0110d;
import d80.C32459m;
import d80.C32464r;
import e80.C32750e0;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37929e extends AbstractC37925a<a> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lingala.zip4j.tasks.e$a */
    public static class a extends AbstractC37928d {

        /* renamed from: b */
        public final List<File> f140043b;

        /* renamed from: c */
        public final ZipParameters f140044c;

        public a(List<File> list, ZipParameters zipParameters, C32459m c32459m) {
            super(c32459m);
            this.f140043b = list;
            this.f140044c = zipParameters;
        }
    }

    /* renamed from: z */
    public final List<File> m156170z(a aVar) throws ZipException {
        ArrayList arrayList = new ArrayList();
        for (File file : aVar.f140043b) {
            arrayList.add(file);
            boolean zM133180x = C32750e0.m133180x(file);
            ZipParameters.SymbolicLinkAction symbolicLinkActionM156094n = aVar.f140044c.m156094n();
            if (zM133180x && !ZipParameters.SymbolicLinkAction.INCLUDE_LINK_ONLY.equals(symbolicLinkActionM156094n)) {
                arrayList.addAll(C32750e0.m133170n(file, aVar.f140044c));
            }
        }
        return arrayList;
    }

    public C37929e(C32464r c32464r, char[] cArr, C0110d c0110d, AbstractC37932h.b bVar) {
        super(c32464r, cArr, c0110d, bVar);
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo156168f(a aVar, ProgressMonitor progressMonitor) throws IOException {
        m156145x(aVar.f140044c);
        m156133l(m156170z(aVar), progressMonitor, aVar.f140044c, aVar.f140042a);
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37925a, net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: g */
    public ProgressMonitor.Task mo156131g() {
        return super.mo156131g();
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public long mo156167d(a aVar) throws ZipException {
        return m156136o(aVar.f140043b, aVar.f140044c);
    }
}
