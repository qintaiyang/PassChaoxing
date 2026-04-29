package com.tencent.open.log;

import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.log.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30409f implements Iterable<String> {

    /* renamed from: a */
    private ConcurrentLinkedQueue<String> f115775a;

    /* renamed from: b */
    private AtomicInteger f115776b;

    /* renamed from: a */
    public int m123167a(String str) {
        int length = str.length();
        this.f115775a.add(str);
        return this.f115776b.addAndGet(length);
    }

    /* renamed from: b */
    public void m123169b() {
        this.f115775a.clear();
        this.f115776b.set(0);
    }

    @Override // java.lang.Iterable
    public Iterator<String> iterator() {
        return this.f115775a.iterator();
    }

    public C30409f() {
        this.f115775a = null;
        this.f115776b = null;
        this.f115775a = new ConcurrentLinkedQueue<>();
        this.f115776b = new AtomicInteger(0);
    }

    /* renamed from: a */
    public void m123168a(Writer writer, char[] cArr) throws IOException {
        if (writer == null || cArr == null || cArr.length == 0) {
            return;
        }
        int length = cArr.length;
        Iterator<String> it = iterator();
        int i11 = length;
        int i12 = 0;
        while (it.hasNext()) {
            String next = it.next();
            int length2 = next.length();
            int i13 = 0;
            while (length2 > 0) {
                int i14 = i11 > length2 ? length2 : i11;
                int i15 = i13 + i14;
                next.getChars(i13, i15, cArr, i12);
                i11 -= i14;
                i12 += i14;
                length2 -= i14;
                if (i11 == 0) {
                    try {
                        writer.write(cArr, 0, length);
                    } catch (Exception unused) {
                    }
                    i11 = length;
                    i13 = i15;
                    i12 = 0;
                } else {
                    i13 = i15;
                }
            }
        }
        if (i12 > 0) {
            try {
                writer.write(cArr, 0, i12);
            } catch (Exception unused2) {
            }
        }
        try {
            writer.flush();
        } catch (Exception unused3) {
        }
    }

    /* renamed from: a */
    public int m123166a() {
        return this.f115776b.get();
    }
}
