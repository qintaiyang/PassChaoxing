package net.lingala.zip4j.tasks;

import a80.C0109c;
import b80.AbstractC2912h;
import b80.C2915k;
import d80.C32456j;
import d80.C32458l;
import d80.C32459m;
import d80.C32464r;
import e80.C32750e0;
import e80.C32758i0;
import e80.C32760j0;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37934j extends AbstractC37926b<a> {

    /* renamed from: f */
    public char[] f140058f;

    /* renamed from: g */
    public AbstractC2912h f140059g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lingala.zip4j.tasks.j$a */
    public static class a extends AbstractC37928d {

        /* renamed from: b */
        public String f140060b;

        /* renamed from: c */
        public String f140061c;

        /* renamed from: d */
        public String f140062d;

        public a(String str, String str2, String str3, C32459m c32459m) {
            super(c32459m);
            this.f140060b = str;
            this.f140061c = str2;
            this.f140062d = str3;
        }
    }

    public C37934j(C32464r c32464r, char[] cArr, C32458l c32458l, AbstractC37932h.b bVar) {
        super(c32464r, c32458l, bVar);
        this.f140058f = cArr;
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public long mo156167d(a aVar) throws ZipException {
        return C0109c.m537g(m156203z(aVar.f140061c));
    }

    /* renamed from: w */
    public final C2915k m156200w(C32459m c32459m) throws IOException {
        this.f140059g = C32758i0.m133208b(m156152q());
        return new C2915k(this.f140059g, this.f140058f, c32459m);
    }

    /* renamed from: x */
    public final String m156201x(String str, String str2, C32456j c32456j) {
        if (!C32760j0.m133220j(str) || !C32750e0.m133151A(str2)) {
            return str;
        }
        String str3 = "/";
        if (str.endsWith("/")) {
            str3 = "";
        }
        return c32456j.m132129j().replaceFirst(str2, str + str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[SYNTHETIC] */
    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo156168f(a aVar, ProgressMonitor progressMonitor) throws Throwable {
        C37934j c37934j;
        AbstractC2912h abstractC2912h;
        List<C32456j> listM156203z = m156203z(aVar.f140061c);
        try {
            try {
                C2915k c2915kM156200w = m156200w(aVar.f140042a);
                try {
                    byte[] bArr = new byte[aVar.f140042a.m132210a()];
                    for (C32456j c32456j : listM156203z) {
                        this.f140059g.mo4056a(c32456j);
                        c37934j = this;
                        ProgressMonitor progressMonitor2 = progressMonitor;
                        try {
                            c37934j.m156150o(c2915kM156200w, c32456j, aVar.f140060b, m156201x(aVar.f140062d, aVar.f140061c, c32456j), progressMonitor2, bArr);
                            progressMonitor = progressMonitor2;
                        } catch (Throwable th2) {
                            th = th2;
                            Throwable th3 = th;
                            if (c2915kM156200w != null) {
                                try {
                                    c2915kM156200w.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                            throw th3;
                        }
                    }
                    if (c2915kM156200w != null) {
                        c2915kM156200w.close();
                    }
                    AbstractC2912h abstractC2912h2 = this.f140059g;
                    if (abstractC2912h2 != null) {
                        abstractC2912h2.close();
                    }
                } catch (Throwable th5) {
                    th = th5;
                    c37934j = this;
                }
            } catch (Throwable th6) {
                th = th6;
                Throwable th7 = th;
                abstractC2912h = c37934j.f140059g;
                if (abstractC2912h == null) {
                    abstractC2912h.close();
                    throw th7;
                }
                throw th7;
            }
        } catch (Throwable th8) {
            th = th8;
            c37934j = this;
            Throwable th72 = th;
            abstractC2912h = c37934j.f140059g;
            if (abstractC2912h == null) {
            }
        }
    }

    /* renamed from: z */
    public final List<C32456j> m156203z(String str) throws ZipException {
        if (!C32750e0.m133151A(str)) {
            C32456j c32456jM533c = C0109c.m533c(m156152q(), str);
            if (c32456jM533c != null) {
                return Collections.singletonList(c32456jM533c);
            }
            throw new ZipException("No file found with name " + str + " in zip file", ZipException.Type.FILE_NOT_FOUND);
        }
        return C0109c.m535e(m156152q().m132256b().m132151b(), str);
    }
}
