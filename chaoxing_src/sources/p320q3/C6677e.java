package p320q3;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import java.io.InputStream;
import p017b4.C2599e;
import p275m3.C6226e;
import p285n3.C6280b;
import p285n3.C6281c;
import p310p3.C6603r;
import p310p3.InterfaceC6599n;
import p310p3.InterfaceC6600o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6677e implements InterfaceC6599n<Uri, InputStream> {

    /* renamed from: a */
    public final Context f20141a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q3.e$a */
    public static class a implements InterfaceC6600o<Uri, InputStream> {

        /* renamed from: a */
        public final Context f20142a;

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<Uri, InputStream> mo21650b(C6603r c6603r) {
            return new C6677e(this.f20142a);
        }

        public a(Context context) {
            this.f20142a = context;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    /* renamed from: e */
    public final boolean m22053e(C6226e c6226e) {
        Long l9 = (Long) c6226e.m20708c(VideoDecoder.f14462g);
        return l9 != null && l9.longValue() == -1;
    }

    public C6677e(Context context) {
        this.f20141a = context.getApplicationContext();
    }

    @Override // p310p3.InterfaceC6599n
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<InputStream> mo21645a(@NonNull Uri uri, int i9, int i10, @NonNull C6226e c6226e) {
        if (C6280b.m20977d(i9, i10) && m22053e(c6226e)) {
            return new InterfaceC6599n.a<>(new C2599e(uri), C6281c.m20981f(this.f20141a, uri));
        }
        return null;
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull Uri uri) {
        return C6280b.m20976c(uri);
    }
}
