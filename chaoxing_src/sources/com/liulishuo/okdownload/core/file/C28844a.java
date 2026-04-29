package com.liulishuo.okdownload.core.file;

import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.C28829c;
import java.io.IOException;
import p559ez.C32918c;
import p559ez.InterfaceC32924i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.file.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28844a extends C28849f {

    /* renamed from: B */
    public static final String f108557B = "CustomMultiPointOutputStream";

    /* renamed from: A */
    public final C28854g f108558A;

    public C28844a(C28854g c28854g, C32918c c32918c, InterfaceC32924i interfaceC32924i, Runnable runnable) {
        super(c28854g, c32918c, interfaceC32924i, runnable);
        this.f108558A = c28854g;
    }

    @Override // com.liulishuo.okdownload.core.file.C28849f
    /* renamed from: d */
    public synchronized void mo115224d(int i11) throws IOException {
        InterfaceC28846c interfaceC28846c = this.f108569a.get(i11);
        if (interfaceC28846c != null) {
            interfaceC28846c.close();
            synchronized (this.f108570b) {
                this.f108569a.remove(i11);
                this.f108570b.remove(i11);
            }
            C28829c.m115075i(f108557B, "OutputStream close task[" + this.f108558A.mo115043c() + "] block[" + i11 + "]");
        }
    }

    public C28844a(C28854g c28854g, C32918c c32918c, InterfaceC32924i interfaceC32924i) {
        this(c28854g, c32918c, interfaceC32924i, null);
    }
}
