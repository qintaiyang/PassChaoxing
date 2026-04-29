package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p028c4.C2658a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4892a {

    /* renamed from: a */
    public static final int f14064a = 5242880;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$a */
    public class a implements h {

        /* renamed from: a */
        public final /* synthetic */ InputStream f14065a;

        public a(InputStream inputStream) {
            this.f14065a = inputStream;
        }

        @Override // com.bumptech.glide.load.C4892a.h
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo14349a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo14338b(this.f14065a);
            } finally {
                this.f14065a.reset();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$b */
    public class b implements h {

        /* renamed from: a */
        public final /* synthetic */ ByteBuffer f14066a;

        public b(ByteBuffer byteBuffer) {
            this.f14066a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.C4892a.h
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo14349a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo14340d(this.f14066a);
            } finally {
                C2658a.m2106d(this.f14066a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$c */
    public class c implements h {

        /* renamed from: a */
        public final /* synthetic */ ParcelFileDescriptorRewinder f14067a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4918b f14068b;

        @Override // com.bumptech.glide.load.C4892a.h
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo14349a(ImageHeaderParser imageHeaderParser) throws Throwable {
            RecyclableBufferedInputStream recyclableBufferedInputStream = null;
            try {
                RecyclableBufferedInputStream recyclableBufferedInputStream2 = new RecyclableBufferedInputStream(new FileInputStream(this.f14067a.mo14352a().getFileDescriptor()), this.f14068b);
                try {
                    ImageHeaderParser.ImageType imageTypeMo14338b = imageHeaderParser.mo14338b(recyclableBufferedInputStream2);
                    recyclableBufferedInputStream2.m14673h();
                    this.f14067a.mo14352a();
                    return imageTypeMo14338b;
                } catch (Throwable th) {
                    th = th;
                    recyclableBufferedInputStream = recyclableBufferedInputStream2;
                    if (recyclableBufferedInputStream != null) {
                        recyclableBufferedInputStream.m14673h();
                    }
                    this.f14067a.mo14352a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC4918b interfaceC4918b) {
            this.f14067a = parcelFileDescriptorRewinder;
            this.f14068b = interfaceC4918b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$d */
    public class d implements g {

        /* renamed from: a */
        public final /* synthetic */ ByteBuffer f14069a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4918b f14070b;

        public d(ByteBuffer byteBuffer, InterfaceC4918b interfaceC4918b) {
            this.f14069a = byteBuffer;
            this.f14070b = interfaceC4918b;
        }

        @Override // com.bumptech.glide.load.C4892a.g
        /* renamed from: a */
        public int mo14350a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo14337a(this.f14069a, this.f14070b);
            } finally {
                C2658a.m2106d(this.f14069a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$e */
    public class e implements g {

        /* renamed from: a */
        public final /* synthetic */ InputStream f14071a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4918b f14072b;

        public e(InputStream inputStream, InterfaceC4918b interfaceC4918b) {
            this.f14071a = inputStream;
            this.f14072b = interfaceC4918b;
        }

        @Override // com.bumptech.glide.load.C4892a.g
        /* renamed from: a */
        public int mo14350a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo14339c(this.f14071a, this.f14072b);
            } finally {
                this.f14071a.reset();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$f */
    public class f implements g {

        /* renamed from: a */
        public final /* synthetic */ ParcelFileDescriptorRewinder f14073a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4918b f14074b;

        @Override // com.bumptech.glide.load.C4892a.g
        /* renamed from: a */
        public int mo14350a(ImageHeaderParser imageHeaderParser) throws Throwable {
            RecyclableBufferedInputStream recyclableBufferedInputStream = null;
            try {
                RecyclableBufferedInputStream recyclableBufferedInputStream2 = new RecyclableBufferedInputStream(new FileInputStream(this.f14073a.mo14352a().getFileDescriptor()), this.f14074b);
                try {
                    int iMo14339c = imageHeaderParser.mo14339c(recyclableBufferedInputStream2, this.f14074b);
                    recyclableBufferedInputStream2.m14673h();
                    this.f14073a.mo14352a();
                    return iMo14339c;
                } catch (Throwable th) {
                    th = th;
                    recyclableBufferedInputStream = recyclableBufferedInputStream2;
                    if (recyclableBufferedInputStream != null) {
                        recyclableBufferedInputStream.m14673h();
                    }
                    this.f14073a.mo14352a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC4918b interfaceC4918b) {
            this.f14073a = parcelFileDescriptorRewinder;
            this.f14074b = interfaceC4918b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$g */
    public interface g {
        /* renamed from: a */
        int mo14350a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.a$h */
    public interface h {
        /* renamed from: a */
        ImageHeaderParser.ImageType mo14349a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    @RequiresApi(21)
    /* renamed from: a */
    public static int m14341a(@NonNull List<ImageHeaderParser> list, @NonNull ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @NonNull InterfaceC4918b interfaceC4918b) throws IOException {
        return m14344d(list, new f(parcelFileDescriptorRewinder, interfaceC4918b));
    }

    /* renamed from: b */
    public static int m14342b(@NonNull List<ImageHeaderParser> list, @Nullable InputStream inputStream, @NonNull InterfaceC4918b interfaceC4918b) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, interfaceC4918b);
        }
        inputStream.mark(5242880);
        return m14344d(list, new e(inputStream, interfaceC4918b));
    }

    /* renamed from: c */
    public static int m14343c(@NonNull List<ImageHeaderParser> list, @Nullable ByteBuffer byteBuffer, @NonNull InterfaceC4918b interfaceC4918b) throws IOException {
        if (byteBuffer == null) {
            return -1;
        }
        return m14344d(list, new d(byteBuffer, interfaceC4918b));
    }

    @NonNull
    @RequiresApi(21)
    /* renamed from: e */
    public static ImageHeaderParser.ImageType m14345e(@NonNull List<ImageHeaderParser> list, @NonNull ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @NonNull InterfaceC4918b interfaceC4918b) throws IOException {
        return m14348h(list, new c(parcelFileDescriptorRewinder, interfaceC4918b));
    }

    @NonNull
    /* renamed from: f */
    public static ImageHeaderParser.ImageType m14346f(@NonNull List<ImageHeaderParser> list, @Nullable InputStream inputStream, @NonNull InterfaceC4918b interfaceC4918b) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, interfaceC4918b);
        }
        inputStream.mark(5242880);
        return m14348h(list, new a(inputStream));
    }

    @NonNull
    /* renamed from: g */
    public static ImageHeaderParser.ImageType m14347g(@NonNull List<ImageHeaderParser> list, @Nullable ByteBuffer byteBuffer) throws IOException {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : m14348h(list, new b(byteBuffer));
    }

    /* renamed from: d */
    public static int m14344d(@NonNull List<ImageHeaderParser> list, g gVar) throws IOException {
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            int iMo14350a = gVar.mo14350a(list.get(i9));
            if (iMo14350a != -1) {
                return iMo14350a;
            }
        }
        return -1;
    }

    @NonNull
    /* renamed from: h */
    public static ImageHeaderParser.ImageType m14348h(@NonNull List<ImageHeaderParser> list, h hVar) throws IOException {
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            ImageHeaderParser.ImageType imageTypeMo14349a = hVar.mo14349a(list.get(i9));
            if (imageTypeMo14349a != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeMo14349a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
