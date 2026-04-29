package p872q3;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import java.io.InputStream;
import p040b4.C2867e;
import p758m3.C37615e;
import p775n3.C37860b;
import p775n3.C37861c;
import p849p3.C38894r;
import p849p3.InterfaceC38890n;
import p849p3.InterfaceC38891o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39179e implements InterfaceC38890n<Uri, InputStream> {

    /* renamed from: a */
    public final Context f142456a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q3.e$a */
    public static class a implements InterfaceC38891o<Uri, InputStream> {

        /* renamed from: a */
        public final Context f142457a;

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Uri, InputStream> mo105584b(C38894r c38894r) {
            return new C39179e(this.f142457a);
        }

        public a(Context context) {
            this.f142457a = context;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    /* renamed from: e */
    public final boolean m159591e(C37615e c37615e) {
        Long l11 = (Long) c37615e.m154617c(VideoDecoder.f16189g);
        return l11 != null && l11.longValue() == -1;
    }

    public C39179e(Context context) {
        this.f142456a = context.getApplicationContext();
    }

    @Override // p849p3.InterfaceC38890n
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<InputStream> mo105579a(@NonNull Uri uri, int i11, int i12, @NonNull C37615e c37615e) {
        if (C37860b.m155819d(i11, i12) && m159591e(c37615e)) {
            return new InterfaceC38890n.a<>(new C2867e(uri), C37861c.m155823f(this.f142456a, uri));
        }
        return null;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull Uri uri) {
        return C37860b.m155818c(uri);
    }
}
