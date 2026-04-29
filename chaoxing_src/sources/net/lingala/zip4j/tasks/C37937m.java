package net.lingala.zip4j.tasks;

import a80.C0109c;
import a80.C0110d;
import c80.C3161h;
import d80.C32456j;
import d80.C32459m;
import d80.C32464r;
import e80.C32756h0;
import e80.C32760j0;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37937m extends AbstractC37927c<a> {

    /* renamed from: d */
    public final C32464r f140069d;

    /* renamed from: e */
    public final C0110d f140070e;

    /* renamed from: f */
    public final C32756h0 f140071f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lingala.zip4j.tasks.m$a */
    public static class a extends AbstractC37928d {

        /* renamed from: b */
        public final Map<String, String> f140072b;

        public a(Map<String, String> map, C32459m c32459m) {
            super(c32459m);
            this.f140072b = map;
        }
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: g */
    public ProgressMonitor.Task mo156131g() {
        return ProgressMonitor.Task.RENAME_FILE;
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public long mo156167d(a aVar) {
        return this.f140069d.m132265m().length();
    }

    /* renamed from: t */
    public final long m156226t(byte[] bArr, C32456j c32456j, long j11, long j12, RandomAccessFile randomAccessFile, OutputStream outputStream, ProgressMonitor progressMonitor, int i11) throws IOException {
        long jM156159m = j11 + m156159m(randomAccessFile, outputStream, j11, 26L, progressMonitor, i11);
        this.f140071f.m133204s(outputStream, bArr.length);
        long j13 = jM156159m + 2;
        long jM156159m2 = j13 + m156159m(randomAccessFile, outputStream, j13, 2L, progressMonitor, i11);
        outputStream.write(bArr);
        long jM132130k = jM156159m2 + c32456j.m132130k();
        return jM132130k + m156159m(randomAccessFile, outputStream, jM132130k, j12 - (jM132130k - j11), progressMonitor, i11);
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo156168f(a aVar, ProgressMonitor progressMonitor) throws IOException {
        RandomAccessFile randomAccessFile;
        Throwable th2;
        C3161h c3161h;
        Throwable th3;
        List<C32456j> list;
        C37937m c37937m = this;
        Map<String, String> mapM156228v = c37937m.m156228v(aVar.f140072b);
        if (mapM156228v.size() == 0) {
            return;
        }
        File fileM156162p = c37937m.m156162p(c37937m.f140069d.m132265m().getPath());
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(c37937m.f140069d.m132265m(), RandomAccessFileMode.WRITE.getValue());
            try {
                try {
                    C3161h c3161h2 = new C3161h(fileM156162p);
                    try {
                        Charset charsetM132211b = aVar.f140042a.m132211b();
                        List<C32456j> listM156158l = c37937m.m156158l(c37937m.f140069d.m132256b().m132151b());
                        long jM156159m = 0;
                        for (C32456j c32456j : listM156158l) {
                            Map.Entry<String, String> entryM156229w = c37937m.m156229w(c32456j, mapM156228v);
                            progressMonitor.m156124r(c32456j.m132129j());
                            long jM156161o = c37937m.m156161o(listM156158l, c32456j, c37937m.f140069d) - c3161h2.mo5316g();
                            if (entryM156229w == null) {
                                jM156159m += c37937m.m156159m(randomAccessFile2, c3161h2, jM156159m, jM156161o, progressMonitor, aVar.f140042a.m132210a());
                                randomAccessFile = randomAccessFile2;
                                c3161h = c3161h2;
                                list = listM156158l;
                            } else {
                                String strM156230x = c37937m.m156230x(entryM156229w.getValue(), entryM156229w.getKey(), c32456j.m132129j());
                                randomAccessFile = randomAccessFile2;
                                try {
                                    byte[] bArrM532b = C0109c.m532b(strM156230x, charsetM132211b);
                                    int length = bArrM532b.length - c32456j.m132130k();
                                    c3161h = c3161h2;
                                    List<C32456j> list2 = listM156158l;
                                    try {
                                        long jM156226t = c37937m.m156226t(bArrM532b, c32456j, jM156159m, jM156161o, randomAccessFile, c3161h, progressMonitor, aVar.f140042a.m132210a());
                                        c37937m = this;
                                        c37937m.m156231y(list2, c32456j, strM156230x, bArrM532b, length);
                                        list = list2;
                                        jM156159m = jM156226t;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        th3 = th;
                                        try {
                                            c3161h.close();
                                            throw th3;
                                        } catch (Throwable th5) {
                                            th3.addSuppressed(th5);
                                            throw th3;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    c3161h = c3161h2;
                                    th3 = th;
                                    c3161h.close();
                                    throw th3;
                                }
                            }
                            c37937m.m156190j();
                            randomAccessFile2 = randomAccessFile;
                            c3161h2 = c3161h;
                            listM156158l = list;
                        }
                        randomAccessFile = randomAccessFile2;
                        c3161h = c3161h2;
                        c37937m.f140070e.m541d(c37937m.f140069d, c3161h, charsetM132211b);
                        c3161h.close();
                        randomAccessFile.close();
                        c37937m.m156157k(true, c37937m.f140069d.m132265m(), fileM156162p);
                    } catch (Throwable th7) {
                        th = th7;
                        randomAccessFile = randomAccessFile2;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    randomAccessFile = randomAccessFile2;
                    th2 = th;
                    try {
                        randomAccessFile.close();
                        throw th2;
                    } catch (Throwable th9) {
                        th2.addSuppressed(th9);
                        throw th2;
                    }
                }
            } catch (Throwable th10) {
                th = th10;
                th2 = th;
                randomAccessFile.close();
                throw th2;
            }
        } catch (Throwable th11) {
            c37937m.m156157k(false, c37937m.f140069d.m132265m(), fileM156162p);
            throw th11;
        }
    }

    /* renamed from: v */
    public final Map<String, String> m156228v(Map<String, String> map) throws ZipException {
        C32456j c32456jM533c;
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (C32760j0.m133220j(entry.getKey()) && (c32456jM533c = C0109c.m533c(this.f140069d, entry.getKey())) != null) {
                if (!c32456jM533c.m132138s() || entry.getValue().endsWith("/")) {
                    map2.put(entry.getKey(), entry.getValue());
                } else {
                    map2.put(entry.getKey(), entry.getValue() + "/");
                }
            }
        }
        return map2;
    }

    /* renamed from: y */
    public final void m156231y(List<C32456j> list, C32456j c32456j, String str, byte[] bArr, int i11) throws ZipException {
        C32456j c32456jM533c = C0109c.m533c(this.f140069d, c32456j.m132129j());
        if (c32456jM533c == null) {
            throw new ZipException("could not find any header with name: " + c32456j.m132129j());
        }
        c32456jM533c.m132114F(str);
        c32456jM533c.m132115G(bArr.length);
        long j11 = i11;
        m156164r(list, this.f140069d, c32456jM533c, j11);
        this.f140069d.m132259e().m132176o(this.f140069d.m132259e().m132168g() + j11);
        if (this.f140069d.m132268p()) {
            this.f140069d.m132264l().m132232p(this.f140069d.m132264l().m132222f() + j11);
            this.f140069d.m132263k().m132217g(this.f140069d.m132263k().m132214d() + j11);
        }
    }

    public C37937m(C32464r c32464r, C0110d c0110d, C32756h0 c32756h0, AbstractC37932h.b bVar) {
        super(bVar);
        this.f140069d = c32464r;
        this.f140070e = c0110d;
        this.f140071f = c32756h0;
    }

    /* renamed from: w */
    public final Map.Entry<String, String> m156229w(C32456j c32456j, Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (c32456j.m132129j().startsWith(entry.getKey())) {
                return entry;
            }
        }
        return null;
    }

    /* renamed from: x */
    public final String m156230x(String str, String str2, String str3) throws ZipException {
        if (str3.equals(str2)) {
            return str;
        }
        if (str3.startsWith(str2)) {
            return str + str3.substring(str2.length());
        }
        throw new ZipException("old file name was neither an exact match nor a partial match");
    }
}
