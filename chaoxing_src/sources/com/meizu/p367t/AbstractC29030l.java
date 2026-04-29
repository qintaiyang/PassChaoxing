package com.meizu.p367t;

import com.meizu.p371x.InterfaceC29041d;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.t.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC29030l implements Closeable {
    /* renamed from: f */
    public abstract InterfaceC29041d mo116300f();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        C29031m.m116406a(mo116300f());
    }

    /* renamed from: e */
    public final InputStream m116400e() {
        return mo116300f().mo116440c();
    }
}
