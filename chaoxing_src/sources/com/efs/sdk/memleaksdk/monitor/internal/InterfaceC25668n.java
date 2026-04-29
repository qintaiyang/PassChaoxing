package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.IOException;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC25668n extends InterfaceC25676v, ReadableByteChannel {
    /* renamed from: a */
    long mo104991a(byte b11) throws IOException;

    /* renamed from: a */
    String mo104994a(long j11) throws IOException;

    /* renamed from: a */
    String mo104995a(long j11, Charset charset) throws IOException;

    /* renamed from: b */
    boolean mo105000b() throws IOException;

    /* renamed from: b */
    byte[] mo105001b(long j11) throws IOException;

    /* renamed from: c */
    byte mo105002c() throws IOException;

    /* renamed from: c */
    void mo105003c(long j11) throws IOException;

    /* renamed from: d */
    short mo105004d() throws IOException;

    /* renamed from: e */
    int mo105005e() throws IOException;

    /* renamed from: f */
    long mo105006f() throws IOException;
}
