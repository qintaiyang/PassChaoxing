package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.C4892a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C4904k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p028c4.C2658a;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC4982c0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.resource.bitmap.c0$a */
    public static final class a implements InterfaceC4982c0 {

        /* renamed from: a */
        public final byte[] f14502a;

        /* renamed from: b */
        public final List<ImageHeaderParser> f14503b;

        /* renamed from: c */
        public final InterfaceC4918b f14504c;

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: b */
        public int mo14711b() throws IOException {
            return C4892a.m14343c(this.f14503b, ByteBuffer.wrap(this.f14502a), this.f14504c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        @Nullable
        /* renamed from: c */
        public Bitmap mo14712c(BitmapFactory.Options options) {
            byte[] bArr = this.f14502a;
            return NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo14713d() throws IOException {
            return C4892a.m14347g(this.f14503b, ByteBuffer.wrap(this.f14502a));
        }

        public a(byte[] bArr, List<ImageHeaderParser> list, InterfaceC4918b interfaceC4918b) {
            this.f14502a = bArr;
            this.f14503b = list;
            this.f14504c = interfaceC4918b;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: a */
        public void mo14710a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.resource.bitmap.c0$b */
    public static final class b implements InterfaceC4982c0 {

        /* renamed from: a */
        public final ByteBuffer f14505a;

        /* renamed from: b */
        public final List<ImageHeaderParser> f14506b;

        /* renamed from: c */
        public final InterfaceC4918b f14507c;

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: b */
        public int mo14711b() throws IOException {
            return C4892a.m14343c(this.f14506b, C2658a.m2106d(this.f14505a), this.f14507c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo14713d() throws IOException {
            return C4892a.m14347g(this.f14506b, C2658a.m2106d(this.f14505a));
        }

        /* renamed from: e */
        public final InputStream m14714e() {
            return C2658a.m2109g(C2658a.m2106d(this.f14505a));
        }

        public b(ByteBuffer byteBuffer, List<ImageHeaderParser> list, InterfaceC4918b interfaceC4918b) {
            this.f14505a = byteBuffer;
            this.f14506b = list;
            this.f14507c = interfaceC4918b;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        @Nullable
        /* renamed from: c */
        public Bitmap mo14712c(BitmapFactory.Options options) {
            return NBSBitmapFactoryInstrumentation.decodeStream(m14714e(), (Rect) null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: a */
        public void mo14710a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.resource.bitmap.c0$d */
    public static final class d implements InterfaceC4982c0 {

        /* renamed from: a */
        public final C4904k f14511a;

        /* renamed from: b */
        public final InterfaceC4918b f14512b;

        /* renamed from: c */
        public final List<ImageHeaderParser> f14513c;

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: a */
        public void mo14710a() {
            this.f14511a.m14385c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: b */
        public int mo14711b() throws IOException {
            return C4892a.m14342b(this.f14513c, this.f14511a.mo14352a(), this.f14512b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        @Nullable
        /* renamed from: c */
        public Bitmap mo14712c(BitmapFactory.Options options) throws IOException {
            return NBSBitmapFactoryInstrumentation.decodeStream(this.f14511a.mo14352a(), (Rect) null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo14713d() throws IOException {
            return C4892a.m14346f(this.f14513c, this.f14511a.mo14352a(), this.f14512b);
        }

        public d(InputStream inputStream, List<ImageHeaderParser> list, InterfaceC4918b interfaceC4918b) {
            this.f14512b = (InterfaceC4918b) C2669l.m2151d(interfaceC4918b);
            this.f14513c = (List) C2669l.m2151d(list);
            this.f14511a = new C4904k(inputStream, interfaceC4918b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    @RequiresApi(21)
    /* renamed from: com.bumptech.glide.load.resource.bitmap.c0$e */
    public static final class e implements InterfaceC4982c0 {

        /* renamed from: a */
        public final InterfaceC4918b f14514a;

        /* renamed from: b */
        public final List<ImageHeaderParser> f14515b;

        /* renamed from: c */
        public final ParcelFileDescriptorRewinder f14516c;

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: b */
        public int mo14711b() throws IOException {
            return C4892a.m14341a(this.f14515b, this.f14516c, this.f14514a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        @Nullable
        /* renamed from: c */
        public Bitmap mo14712c(BitmapFactory.Options options) throws IOException {
            return NBSBitmapFactoryInstrumentation.decodeFileDescriptor(this.f14516c.mo14352a().getFileDescriptor(), (Rect) null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo14713d() throws IOException {
            return C4892a.m14345e(this.f14515b, this.f14516c, this.f14514a);
        }

        public e(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, InterfaceC4918b interfaceC4918b) {
            this.f14514a = (InterfaceC4918b) C2669l.m2151d(interfaceC4918b);
            this.f14515b = (List) C2669l.m2151d(list);
            this.f14516c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: a */
        public void mo14710a() {
        }
    }

    /* renamed from: a */
    void mo14710a();

    /* renamed from: b */
    int mo14711b() throws IOException;

    @Nullable
    /* renamed from: c */
    Bitmap mo14712c(BitmapFactory.Options options) throws IOException;

    /* renamed from: d */
    ImageHeaderParser.ImageType mo14713d() throws IOException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.resource.bitmap.c0$c */
    public static final class c implements InterfaceC4982c0 {

        /* renamed from: a */
        public final File f14508a;

        /* renamed from: b */
        public final List<ImageHeaderParser> f14509b;

        /* renamed from: c */
        public final InterfaceC4918b f14510c;

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: b */
        public int mo14711b() throws Throwable {
            RecyclableBufferedInputStream recyclableBufferedInputStream;
            Throwable th;
            try {
                recyclableBufferedInputStream = new RecyclableBufferedInputStream(new FileInputStream(this.f14508a), this.f14510c);
                try {
                    int iM14342b = C4892a.m14342b(this.f14509b, recyclableBufferedInputStream, this.f14510c);
                    try {
                        recyclableBufferedInputStream.close();
                    } catch (IOException unused) {
                    }
                    return iM14342b;
                } catch (Throwable th2) {
                    th = th2;
                    if (recyclableBufferedInputStream != null) {
                        try {
                            recyclableBufferedInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                recyclableBufferedInputStream = null;
                th = th3;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        @Nullable
        /* renamed from: c */
        public Bitmap mo14712c(BitmapFactory.Options options) throws Throwable {
            RecyclableBufferedInputStream recyclableBufferedInputStream = null;
            try {
                RecyclableBufferedInputStream recyclableBufferedInputStream2 = new RecyclableBufferedInputStream(new FileInputStream(this.f14508a), this.f14510c);
                try {
                    Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(recyclableBufferedInputStream2, (Rect) null, options);
                    try {
                        recyclableBufferedInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return bitmapDecodeStream;
                } catch (Throwable th) {
                    th = th;
                    recyclableBufferedInputStream = recyclableBufferedInputStream2;
                    if (recyclableBufferedInputStream != null) {
                        try {
                            recyclableBufferedInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo14713d() throws Throwable {
            RecyclableBufferedInputStream recyclableBufferedInputStream;
            Throwable th;
            try {
                recyclableBufferedInputStream = new RecyclableBufferedInputStream(new FileInputStream(this.f14508a), this.f14510c);
                try {
                    ImageHeaderParser.ImageType imageTypeM14346f = C4892a.m14346f(this.f14509b, recyclableBufferedInputStream, this.f14510c);
                    try {
                        recyclableBufferedInputStream.close();
                    } catch (IOException unused) {
                    }
                    return imageTypeM14346f;
                } catch (Throwable th2) {
                    th = th2;
                    if (recyclableBufferedInputStream != null) {
                        try {
                            recyclableBufferedInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                recyclableBufferedInputStream = null;
                th = th3;
            }
        }

        public c(File file, List<ImageHeaderParser> list, InterfaceC4918b interfaceC4918b) {
            this.f14508a = file;
            this.f14509b = list;
            this.f14510c = interfaceC4918b;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0
        /* renamed from: a */
        public void mo14710a() {
        }
    }
}
