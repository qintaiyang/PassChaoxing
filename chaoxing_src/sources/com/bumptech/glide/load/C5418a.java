package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p058c4.C3103a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5418a {

    /* renamed from: a */
    public static final int f15791a = 5242880;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$a */
    public class a implements h {

        /* renamed from: a */
        public final /* synthetic */ InputStream f15792a;

        public a(InputStream inputStream) {
            this.f15792a = inputStream;
        }

        @Override // com.bumptech.glide.load.C5418a.h
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo17619a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo17608b(this.f15792a);
            } finally {
                this.f15792a.reset();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$b */
    public class b implements h {

        /* renamed from: a */
        public final /* synthetic */ ByteBuffer f15793a;

        public b(ByteBuffer byteBuffer) {
            this.f15793a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.C5418a.h
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo17619a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo17610d(this.f15793a);
            } finally {
                C3103a.m5037d(this.f15793a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$c */
    public class c implements h {

        /* renamed from: a */
        public final /* synthetic */ ParcelFileDescriptorRewinder f15794a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC5444b f15795b;

        @Override // com.bumptech.glide.load.C5418a.h
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo17619a(ImageHeaderParser imageHeaderParser) throws Throwable {
            RecyclableBufferedInputStream recyclableBufferedInputStream = null;
            try {
                RecyclableBufferedInputStream recyclableBufferedInputStream2 = new RecyclableBufferedInputStream(new FileInputStream(this.f15794a.mo17622a().getFileDescriptor()), this.f15795b);
                try {
                    ImageHeaderParser.ImageType imageTypeMo17608b = imageHeaderParser.mo17608b(recyclableBufferedInputStream2);
                    recyclableBufferedInputStream2.m17943h();
                    this.f15794a.mo17622a();
                    return imageTypeMo17608b;
                } catch (Throwable th2) {
                    th = th2;
                    recyclableBufferedInputStream = recyclableBufferedInputStream2;
                    if (recyclableBufferedInputStream != null) {
                        recyclableBufferedInputStream.m17943h();
                    }
                    this.f15794a.mo17622a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        public c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC5444b interfaceC5444b) {
            this.f15794a = parcelFileDescriptorRewinder;
            this.f15795b = interfaceC5444b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$d */
    public class d implements g {

        /* renamed from: a */
        public final /* synthetic */ ByteBuffer f15796a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC5444b f15797b;

        public d(ByteBuffer byteBuffer, InterfaceC5444b interfaceC5444b) {
            this.f15796a = byteBuffer;
            this.f15797b = interfaceC5444b;
        }

        @Override // com.bumptech.glide.load.C5418a.g
        /* renamed from: a */
        public int mo17620a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo17607a(this.f15796a, this.f15797b);
            } finally {
                C3103a.m5037d(this.f15796a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$e */
    public class e implements g {

        /* renamed from: a */
        public final /* synthetic */ InputStream f15798a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC5444b f15799b;

        public e(InputStream inputStream, InterfaceC5444b interfaceC5444b) {
            this.f15798a = inputStream;
            this.f15799b = interfaceC5444b;
        }

        @Override // com.bumptech.glide.load.C5418a.g
        /* renamed from: a */
        public int mo17620a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo17609c(this.f15798a, this.f15799b);
            } finally {
                this.f15798a.reset();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$f */
    public class f implements g {

        /* renamed from: a */
        public final /* synthetic */ ParcelFileDescriptorRewinder f15800a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC5444b f15801b;

        @Override // com.bumptech.glide.load.C5418a.g
        /* renamed from: a */
        public int mo17620a(ImageHeaderParser imageHeaderParser) throws Throwable {
            RecyclableBufferedInputStream recyclableBufferedInputStream = null;
            try {
                RecyclableBufferedInputStream recyclableBufferedInputStream2 = new RecyclableBufferedInputStream(new FileInputStream(this.f15800a.mo17622a().getFileDescriptor()), this.f15801b);
                try {
                    int iMo17609c = imageHeaderParser.mo17609c(recyclableBufferedInputStream2, this.f15801b);
                    recyclableBufferedInputStream2.m17943h();
                    this.f15800a.mo17622a();
                    return iMo17609c;
                } catch (Throwable th2) {
                    th = th2;
                    recyclableBufferedInputStream = recyclableBufferedInputStream2;
                    if (recyclableBufferedInputStream != null) {
                        recyclableBufferedInputStream.m17943h();
                    }
                    this.f15800a.mo17622a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        public f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC5444b interfaceC5444b) {
            this.f15800a = parcelFileDescriptorRewinder;
            this.f15801b = interfaceC5444b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$g */
    public interface g {
        /* renamed from: a */
        int mo17620a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$h */
    public interface h {
        /* renamed from: a */
        ImageHeaderParser.ImageType mo17619a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    @RequiresApi(21)
    /* renamed from: a */
    public static int m17611a(@NonNull List<ImageHeaderParser> list, @NonNull ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @NonNull InterfaceC5444b interfaceC5444b) throws IOException {
        return m17614d(list, new f(parcelFileDescriptorRewinder, interfaceC5444b));
    }

    /* renamed from: b */
    public static int m17612b(@NonNull List<ImageHeaderParser> list, @Nullable InputStream inputStream, @NonNull InterfaceC5444b interfaceC5444b) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, interfaceC5444b);
        }
        inputStream.mark(5242880);
        return m17614d(list, new e(inputStream, interfaceC5444b));
    }

    /* renamed from: c */
    public static int m17613c(@NonNull List<ImageHeaderParser> list, @Nullable ByteBuffer byteBuffer, @NonNull InterfaceC5444b interfaceC5444b) throws IOException {
        if (byteBuffer == null) {
            return -1;
        }
        return m17614d(list, new d(byteBuffer, interfaceC5444b));
    }

    @NonNull
    @RequiresApi(21)
    /* renamed from: e */
    public static ImageHeaderParser.ImageType m17615e(@NonNull List<ImageHeaderParser> list, @NonNull ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @NonNull InterfaceC5444b interfaceC5444b) throws IOException {
        return m17618h(list, new c(parcelFileDescriptorRewinder, interfaceC5444b));
    }

    @NonNull
    /* renamed from: f */
    public static ImageHeaderParser.ImageType m17616f(@NonNull List<ImageHeaderParser> list, @Nullable InputStream inputStream, @NonNull InterfaceC5444b interfaceC5444b) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, interfaceC5444b);
        }
        inputStream.mark(5242880);
        return m17618h(list, new a(inputStream));
    }

    @NonNull
    /* renamed from: g */
    public static ImageHeaderParser.ImageType m17617g(@NonNull List<ImageHeaderParser> list, @Nullable ByteBuffer byteBuffer) throws IOException {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : m17618h(list, new b(byteBuffer));
    }

    /* renamed from: d */
    public static int m17614d(@NonNull List<ImageHeaderParser> list, g gVar) throws IOException {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            int iMo17620a = gVar.mo17620a(list.get(i11));
            if (iMo17620a != -1) {
                return iMo17620a;
            }
        }
        return -1;
    }

    @NonNull
    /* renamed from: h */
    public static ImageHeaderParser.ImageType m17618h(@NonNull List<ImageHeaderParser> list, h hVar) throws IOException {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ImageHeaderParser.ImageType imageTypeMo17619a = hVar.mo17619a(list.get(i11));
            if (imageTypeMo17619a != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeMo17619a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
