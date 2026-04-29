package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.resource.bitmap.C5539v;
import java.io.IOException;
import java.io.InputStream;
import p058c4.C3106d;
import p058c4.C3112j;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5522j0 implements InterfaceC37616f<InputStream, Bitmap> {

    /* renamed from: a */
    public final C5539v f16266a;

    /* renamed from: b */
    public final InterfaceC5444b f16267b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.j0$a */
    public static class a implements C5539v.b {

        /* renamed from: a */
        public final RecyclableBufferedInputStream f16268a;

        /* renamed from: b */
        public final C3106d f16269b;

        @Override // com.bumptech.glide.load.resource.bitmap.C5539v.b
        /* renamed from: a */
        public void mo18019a() {
            this.f16268a.m17942g();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C5539v.b
        /* renamed from: b */
        public void mo18020b(InterfaceC5447e interfaceC5447e, Bitmap bitmap) throws IOException {
            IOException iOExceptionM5053h = this.f16269b.m5053h();
            if (iOExceptionM5053h != null) {
                if (bitmap == null) {
                    throw iOExceptionM5053h;
                }
                interfaceC5447e.mo17715d(bitmap);
                throw iOExceptionM5053h;
            }
        }

        public a(RecyclableBufferedInputStream recyclableBufferedInputStream, C3106d c3106d) {
            this.f16268a = recyclableBufferedInputStream;
            this.f16269b = c3106d;
        }
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC5482s<Bitmap> mo17955b(@NonNull InputStream inputStream, int i11, int i12, @NonNull C37615e c37615e) throws IOException {
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        boolean z11;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z11 = false;
        } else {
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.f16267b);
            z11 = true;
        }
        C3106d c3106dM5052i = C3106d.m5052i(recyclableBufferedInputStream);
        try {
            InterfaceC5482s<Bitmap> interfaceC5482sM18078g = this.f16266a.m18078g(new C3112j(c3106dM5052i), i11, i12, c37615e, new a(recyclableBufferedInputStream, c3106dM5052i));
            c3106dM5052i.m5054j();
            if (z11) {
                recyclableBufferedInputStream.m17943h();
            }
            return interfaceC5482sM18078g;
        } finally {
        }
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo17954a(@NonNull InputStream inputStream, @NonNull C37615e c37615e) {
        return this.f16266a.m18084s(inputStream);
    }

    public C5522j0(C5539v c5539v, InterfaceC5444b interfaceC5444b) {
        this.f16266a = c5539v;
        this.f16267b = interfaceC5444b;
    }
}
