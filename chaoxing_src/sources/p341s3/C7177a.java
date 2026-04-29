package p341s3;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.InterfaceC4898e;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7177a implements InterfaceC4898e<ByteBuffer> {

    /* renamed from: a */
    public final ByteBuffer f22512a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s3.a$a */
    public static class a implements InterfaceC4898e.a<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.InterfaceC4898e.a
        @NonNull
        /* renamed from: a */
        public Class<ByteBuffer> mo14355a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4898e.a
        @NonNull
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC4898e<ByteBuffer> mo14356b(ByteBuffer byteBuffer) {
            return new C7177a(byteBuffer);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4898e
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ByteBuffer mo14352a() {
        this.f22512a.position(0);
        return this.f22512a;
    }

    public C7177a(ByteBuffer byteBuffer) {
        this.f22512a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4898e
    /* renamed from: b */
    public void mo14353b() {
    }
}
