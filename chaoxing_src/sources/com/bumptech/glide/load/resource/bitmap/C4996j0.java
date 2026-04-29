package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.load.resource.bitmap.C5013v;
import java.io.IOException;
import java.io.InputStream;
import p028c4.C2661d;
import p028c4.C2667j;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4996j0 implements InterfaceC6227f<InputStream, Bitmap> {

    /* renamed from: a */
    public final C5013v f14539a;

    /* renamed from: b */
    public final InterfaceC4918b f14540b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.j0$a */
    public static class a implements C5013v.b {

        /* renamed from: a */
        public final RecyclableBufferedInputStream f14541a;

        /* renamed from: b */
        public final C2661d f14542b;

        @Override // com.bumptech.glide.load.resource.bitmap.C5013v.b
        /* renamed from: a */
        public void mo14749a() {
            this.f14541a.m14672g();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C5013v.b
        /* renamed from: b */
        public void mo14750b(InterfaceC4921e interfaceC4921e, Bitmap bitmap) throws IOException {
            IOException iOExceptionM2122h = this.f14542b.m2122h();
            if (iOExceptionM2122h != null) {
                if (bitmap == null) {
                    throw iOExceptionM2122h;
                }
                interfaceC4921e.mo14445d(bitmap);
                throw iOExceptionM2122h;
            }
        }

        public a(RecyclableBufferedInputStream recyclableBufferedInputStream, C2661d c2661d) {
            this.f14541a = recyclableBufferedInputStream;
            this.f14542b = c2661d;
        }
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC4956s<Bitmap> mo14685b(@NonNull InputStream inputStream, int i9, int i10, @NonNull C6226e c6226e) throws IOException {
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        boolean z9;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z9 = false;
        } else {
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.f14540b);
            z9 = true;
        }
        C2661d c2661dM2121i = C2661d.m2121i(recyclableBufferedInputStream);
        try {
            InterfaceC4956s<Bitmap> interfaceC4956sM14808g = this.f14539a.m14808g(new C2667j(c2661dM2121i), i9, i10, c6226e, new a(recyclableBufferedInputStream, c2661dM2121i));
            c2661dM2121i.m2123j();
            if (z9) {
                recyclableBufferedInputStream.m14673h();
            }
            return interfaceC4956sM14808g;
        } finally {
        }
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14684a(@NonNull InputStream inputStream, @NonNull C6226e c6226e) {
        return this.f14539a.m14814s(inputStream);
    }

    public C4996j0(C5013v c5013v, InterfaceC4918b interfaceC4918b) {
        this.f14539a = c5013v;
        this.f14540b = interfaceC4918b;
    }
}
