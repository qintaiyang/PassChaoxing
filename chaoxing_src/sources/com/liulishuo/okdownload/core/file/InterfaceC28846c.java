package com.liulishuo.okdownload.core.file;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.file.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public interface InterfaceC28846c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.file.c$a */
    public interface a {
        /* renamed from: a */
        InterfaceC28846c mo3041a(Context context, Uri uri, int i11) throws FileNotFoundException;

        /* renamed from: b */
        InterfaceC28846c mo3042b(Context context, File file, int i11) throws FileNotFoundException;

        /* renamed from: c */
        boolean mo3043c();
    }

    /* renamed from: a */
    void mo3039a(long j11) throws IOException;

    /* renamed from: b */
    void mo3040b() throws IOException;

    void close() throws IOException;

    void seek(long j11) throws IOException;

    void write(byte[] bArr, int i11, int i12) throws IOException;
}
