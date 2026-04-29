package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.C5418a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C5430k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p058c4.C3103a;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5508c0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.resource.bitmap.c0$a */
    public static final class a implements InterfaceC5508c0 {

        /* renamed from: a */
        public final byte[] f16229a;

        /* renamed from: b */
        public final List<ImageHeaderParser> f16230b;

        /* renamed from: c */
        public final InterfaceC5444b f16231c;

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: b */
        public int mo17981b() throws IOException {
            return C5418a.m17613c(this.f16230b, ByteBuffer.wrap(this.f16229a), this.f16231c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        @Nullable
        /* renamed from: c */
        public Bitmap mo17982c(BitmapFactory.Options options) {
            byte[] bArr = this.f16229a;
            return NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo17983d() throws IOException {
            return C5418a.m17617g(this.f16230b, ByteBuffer.wrap(this.f16229a));
        }

        public a(byte[] bArr, List<ImageHeaderParser> list, InterfaceC5444b interfaceC5444b) {
            this.f16229a = bArr;
            this.f16230b = list;
            this.f16231c = interfaceC5444b;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: a */
        public void mo17980a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.resource.bitmap.c0$b */
    public static final class b implements InterfaceC5508c0 {

        /* renamed from: a */
        public final ByteBuffer f16232a;

        /* renamed from: b */
        public final List<ImageHeaderParser> f16233b;

        /* renamed from: c */
        public final InterfaceC5444b f16234c;

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: b */
        public int mo17981b() throws IOException {
            return C5418a.m17613c(this.f16233b, C3103a.m5037d(this.f16232a), this.f16234c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo17983d() throws IOException {
            return C5418a.m17617g(this.f16233b, C3103a.m5037d(this.f16232a));
        }

        /* renamed from: e */
        public final InputStream m17984e() {
            return C3103a.m5040g(C3103a.m5037d(this.f16232a));
        }

        public b(ByteBuffer byteBuffer, List<ImageHeaderParser> list, InterfaceC5444b interfaceC5444b) {
            this.f16232a = byteBuffer;
            this.f16233b = list;
            this.f16234c = interfaceC5444b;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        @Nullable
        /* renamed from: c */
        public Bitmap mo17982c(BitmapFactory.Options options) {
            return NBSBitmapFactoryInstrumentation.decodeStream(m17984e(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: a */
        public void mo17980a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.resource.bitmap.c0$d */
    public static final class d implements InterfaceC5508c0 {

        /* renamed from: a */
        public final C5430k f16238a;

        /* renamed from: b */
        public final InterfaceC5444b f16239b;

        /* renamed from: c */
        public final List<ImageHeaderParser> f16240c;

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: a */
        public void mo17980a() {
            this.f16238a.m17655c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: b */
        public int mo17981b() throws IOException {
            return C5418a.m17612b(this.f16240c, this.f16238a.mo17622a(), this.f16239b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        @Nullable
        /* renamed from: c */
        public Bitmap mo17982c(BitmapFactory.Options options) throws IOException {
            return NBSBitmapFactoryInstrumentation.decodeStream(this.f16238a.mo17622a(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo17983d() throws IOException {
            return C5418a.m17616f(this.f16240c, this.f16238a.mo17622a(), this.f16239b);
        }

        public d(InputStream inputStream, List<ImageHeaderParser> list, InterfaceC5444b interfaceC5444b) {
            this.f16239b = (InterfaceC5444b) C3114l.m5082d(interfaceC5444b);
            this.f16240c = (List) C3114l.m5082d(list);
            this.f16238a = new C5430k(inputStream, interfaceC5444b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    @RequiresApi(21)
    /* renamed from: com.bumptech.glide.load.resource.bitmap.c0$e */
    public static final class e implements InterfaceC5508c0 {

        /* renamed from: a */
        public final InterfaceC5444b f16241a;

        /* renamed from: b */
        public final List<ImageHeaderParser> f16242b;

        /* renamed from: c */
        public final ParcelFileDescriptorRewinder f16243c;

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: b */
        public int mo17981b() throws IOException {
            return C5418a.m17611a(this.f16242b, this.f16243c, this.f16241a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        @Nullable
        /* renamed from: c */
        public Bitmap mo17982c(BitmapFactory.Options options) throws IOException {
            return NBSBitmapFactoryInstrumentation.decodeFileDescriptor(this.f16243c.mo17622a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo17983d() throws IOException {
            return C5418a.m17615e(this.f16242b, this.f16243c, this.f16241a);
        }

        public e(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, InterfaceC5444b interfaceC5444b) {
            this.f16241a = (InterfaceC5444b) C3114l.m5082d(interfaceC5444b);
            this.f16242b = (List) C3114l.m5082d(list);
            this.f16243c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: a */
        public void mo17980a() {
        }
    }

    /* renamed from: a */
    void mo17980a();

    /* renamed from: b */
    int mo17981b() throws IOException;

    @Nullable
    /* renamed from: c */
    Bitmap mo17982c(BitmapFactory.Options options) throws IOException;

    /* renamed from: d */
    ImageHeaderParser.ImageType mo17983d() throws IOException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.resource.bitmap.c0$c */
    public static final class c implements InterfaceC5508c0 {

        /* renamed from: a */
        public final File f16235a;

        /* renamed from: b */
        public final List<ImageHeaderParser> f16236b;

        /* renamed from: c */
        public final InterfaceC5444b f16237c;

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: b */
        public int mo17981b() throws Throwable {
            RecyclableBufferedInputStream recyclableBufferedInputStream;
            Throwable th2;
            try {
                recyclableBufferedInputStream = new RecyclableBufferedInputStream(new FileInputStream(this.f16235a), this.f16237c);
                try {
                    int iM17612b = C5418a.m17612b(this.f16236b, recyclableBufferedInputStream, this.f16237c);
                    try {
                        recyclableBufferedInputStream.close();
                    } catch (IOException unused) {
                    }
                    return iM17612b;
                } catch (Throwable th3) {
                    th2 = th3;
                    if (recyclableBufferedInputStream != null) {
                        try {
                            recyclableBufferedInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                recyclableBufferedInputStream = null;
                th2 = th4;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        @Nullable
        /* renamed from: c */
        public Bitmap mo17982c(BitmapFactory.Options options) throws Throwable {
            RecyclableBufferedInputStream recyclableBufferedInputStream = null;
            try {
                RecyclableBufferedInputStream recyclableBufferedInputStream2 = new RecyclableBufferedInputStream(new FileInputStream(this.f16235a), this.f16237c);
                try {
                    Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(recyclableBufferedInputStream2, null, options);
                    try {
                        recyclableBufferedInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return bitmapDecodeStream;
                } catch (Throwable th2) {
                    th = th2;
                    recyclableBufferedInputStream = recyclableBufferedInputStream2;
                    if (recyclableBufferedInputStream != null) {
                        try {
                            recyclableBufferedInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo17983d() throws Throwable {
            RecyclableBufferedInputStream recyclableBufferedInputStream;
            Throwable th2;
            try {
                recyclableBufferedInputStream = new RecyclableBufferedInputStream(new FileInputStream(this.f16235a), this.f16237c);
                try {
                    ImageHeaderParser.ImageType imageTypeM17616f = C5418a.m17616f(this.f16236b, recyclableBufferedInputStream, this.f16237c);
                    try {
                        recyclableBufferedInputStream.close();
                    } catch (IOException unused) {
                    }
                    return imageTypeM17616f;
                } catch (Throwable th3) {
                    th2 = th3;
                    if (recyclableBufferedInputStream != null) {
                        try {
                            recyclableBufferedInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                recyclableBufferedInputStream = null;
                th2 = th4;
            }
        }

        public c(File file, List<ImageHeaderParser> list, InterfaceC5444b interfaceC5444b) {
            this.f16235a = file;
            this.f16236b = list;
            this.f16237c = interfaceC5444b;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0
        /* renamed from: a */
        public void mo17980a() {
        }
    }
}
