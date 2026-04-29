package yt;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import tv.danmaku.ijk.media.player.misc.IMediaDataSource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yt.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41770h implements IMediaDataSource {

    /* renamed from: a */
    public AssetFileDescriptor f151516a;

    /* renamed from: b */
    public byte[] f151517b;

    /* renamed from: b */
    public final byte[] m168977b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    @Override // tv.danmaku.ijk.media.player.misc.IMediaDataSource
    public void close() throws IOException {
        AssetFileDescriptor assetFileDescriptor = this.f151516a;
        if (assetFileDescriptor != null) {
            assetFileDescriptor.close();
        }
        this.f151516a = null;
        this.f151517b = null;
    }

    @Override // tv.danmaku.ijk.media.player.misc.IMediaDataSource
    public long getSize() throws IOException {
        long length = this.f151516a.getLength();
        if (this.f151517b == null) {
            this.f151517b = m168977b(this.f151516a.createInputStream());
        }
        return length;
    }

    @Override // tv.danmaku.ijk.media.player.misc.IMediaDataSource
    public int readAt(long position, byte[] buffer, int offset, int size) throws IOException {
        long j11 = 1 + position;
        byte[] bArr = this.f151517b;
        if (j11 >= bArr.length) {
            return -1;
        }
        if (size + position >= bArr.length) {
            int length = (int) (bArr.length - position);
            if (length > buffer.length) {
                length = buffer.length;
            }
            size = length - 1;
        }
        System.arraycopy(bArr, (int) position, buffer, offset, size);
        return size;
    }

    public C41770h(AssetFileDescriptor descriptor) {
        this.f151516a = descriptor;
    }

    /* renamed from: a */
    public static C41770h m168976a(Context context, Uri uri) {
        try {
            return new C41770h(context.getApplicationContext().getContentResolver().openAssetFileDescriptor(uri, "r"));
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
