package com.liulishuo.okdownload.core.file;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import java.io.File;
import java.io.IOException;
import p559ez.C32918c;
import p559ez.InterfaceC32924i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.file.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28850g {

    /* renamed from: a */
    public final C28848e f108596a = new C28848e();

    @NonNull
    /* renamed from: b */
    public C28849f mo115225b(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @NonNull InterfaceC32924i interfaceC32924i) {
        return new C28849f(c28854g, c32918c, interfaceC32924i);
    }

    @NonNull
    /* renamed from: d */
    public C28848e m115259d() {
        return this.f108596a;
    }

    /* renamed from: c */
    public void m115258c(@NonNull C28854g c28854g) throws IOException {
        File fileM115298t = c28854g.m115298t();
        if (fileM115298t != null && fileM115298t.exists() && !fileM115298t.delete()) {
            throw new IOException("Delete file failed!");
        }
    }

    /* renamed from: e */
    public boolean m115260e(@NonNull C28854g c28854g) {
        if (!C28856i.m115325l().m115333h().mo3043c()) {
            return false;
        }
        if (c28854g.m115271H() != null) {
            return c28854g.m115271H().booleanValue();
        }
        return true;
    }

    /* renamed from: a */
    public void m115257a(@NonNull C28849f c28849f, @NonNull C28854g c28854g) {
    }
}
