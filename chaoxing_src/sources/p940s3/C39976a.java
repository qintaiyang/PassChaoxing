package p940s3;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.InterfaceC5424e;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39976a implements InterfaceC5424e<ByteBuffer> {

    /* renamed from: a */
    public final ByteBuffer f145783a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s3.a$a */
    public static class a implements InterfaceC5424e.a<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.InterfaceC5424e.a
        @NonNull
        /* renamed from: a */
        public Class<ByteBuffer> mo17625a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5424e.a
        @NonNull
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC5424e<ByteBuffer> mo17626b(ByteBuffer byteBuffer) {
            return new C39976a(byteBuffer);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5424e
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ByteBuffer mo17622a() {
        this.f145783a.position(0);
        return this.f145783a;
    }

    public C39976a(ByteBuffer byteBuffer) {
        this.f145783a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5424e
    /* renamed from: b */
    public void mo17623b() {
    }
}
