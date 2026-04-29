package com.liulishuo.okdownload.core.file;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.NonNull;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.file.InterfaceC28846c;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.file.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28847d implements InterfaceC28846c {

    /* renamed from: a */
    @NonNull
    public final FileChannel f108559a;

    /* renamed from: b */
    @NonNull
    public final ParcelFileDescriptor f108560b;

    /* renamed from: c */
    @NonNull
    public final BufferedOutputStream f108561c;

    /* renamed from: d */
    @NonNull
    public final FileOutputStream f108562d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.file.d$a */
    public static class a implements InterfaceC28846c.a {
        @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c.a
        /* renamed from: c */
        public boolean mo3043c() {
            return true;
        }

        @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c.a
        /* renamed from: a */
        public InterfaceC28846c mo3041a(Context context, Uri uri, int i11) throws FileNotFoundException {
            return new C28847d(context, uri, i11);
        }

        @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c.a
        /* renamed from: b */
        public InterfaceC28846c mo3042b(Context context, File file, int i11) throws FileNotFoundException {
            return new C28847d(context, Uri.fromFile(file), i11);
        }
    }

    public C28847d(Context context, Uri uri, int i11) throws FileNotFoundException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "rw");
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            throw new FileNotFoundException("result of " + uri + " is null!");
        }
        this.f108560b = parcelFileDescriptorOpenFileDescriptor;
        FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
        this.f108562d = fileOutputStream;
        this.f108559a = fileOutputStream.getChannel();
        this.f108561c = new BufferedOutputStream(fileOutputStream, i11);
    }

    @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c
    /* renamed from: a */
    public void mo3039a(long j11) {
        try {
            Os.posix_fallocate(this.f108560b.getFileDescriptor(), 0L, j11);
        } catch (Throwable th2) {
            if (!(th2 instanceof ErrnoException)) {
                C28829c.m115066F("DownloadUriOutputStream", "It can't pre-allocate length(" + j11 + ") on the sdk version(" + Build.VERSION.SDK_INT + "), because of " + th2);
                return;
            }
            int i11 = th2.errno;
            if (i11 == OsConstants.ENOSYS || i11 == OsConstants.ENOTSUP) {
                C28829c.m115066F("DownloadUriOutputStream", "fallocate() not supported; falling back to ftruncate()");
                try {
                    Os.ftruncate(this.f108560b.getFileDescriptor(), j11);
                } catch (Throwable th3) {
                    C28829c.m115066F("DownloadUriOutputStream", "It can't pre-allocate length(" + j11 + ") on the sdk version(" + Build.VERSION.SDK_INT + "), because of " + th3);
                }
            }
        }
    }

    @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c
    /* renamed from: b */
    public void mo3040b() throws IOException {
        this.f108561c.flush();
        this.f108560b.getFileDescriptor().sync();
    }

    @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c
    public void close() throws IOException {
        this.f108561c.close();
        this.f108562d.close();
        this.f108560b.close();
    }

    @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c
    public void seek(long j11) throws IOException {
        this.f108559a.position(j11);
    }

    @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f108561c.write(bArr, i11, i12);
    }

    public C28847d(@NonNull FileChannel fileChannel, @NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull FileOutputStream fileOutputStream, @NonNull BufferedOutputStream bufferedOutputStream) {
        this.f108559a = fileChannel;
        this.f108560b = parcelFileDescriptor;
        this.f108562d = fileOutputStream;
        this.f108561c = bufferedOutputStream;
    }
}
