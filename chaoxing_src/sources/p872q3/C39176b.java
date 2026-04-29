package p872q3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.volley.DefaultRetryPolicy;
import com.bumptech.glide.load.data.C5429j;
import java.io.InputStream;
import p758m3.C37614d;
import p758m3.C37615e;
import p849p3.C38883g;
import p849p3.C38889m;
import p849p3.C38894r;
import p849p3.InterfaceC38890n;
import p849p3.InterfaceC38891o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39176b implements InterfaceC38890n<C38883g, InputStream> {

    /* renamed from: b */
    public static final C37614d<Integer> f142451b = C37614d.m154612g("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", Integer.valueOf(DefaultRetryPolicy.DEFAULT_TIMEOUT_MS));

    /* renamed from: a */
    @Nullable
    public final C38889m<C38883g, C38883g> f142452a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q3.b$a */
    public static class a implements InterfaceC38891o<C38883g, InputStream> {

        /* renamed from: a */
        public final C38889m<C38883g, C38883g> f142453a = new C38889m<>(500);

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<C38883g, InputStream> mo105584b(C38894r c38894r) {
            return new C39176b(this.f142453a);
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    public C39176b() {
        this(null);
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull C38883g c38883g) {
        return true;
    }

    public C39176b(@Nullable C38889m<C38883g, C38883g> c38889m) {
        this.f142452a = c38889m;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<InputStream> mo105579a(@NonNull C38883g c38883g, int i11, int i12, @NonNull C37615e c37615e) {
        C38889m<C38883g, C38883g> c38889m = this.f142452a;
        if (c38889m != null) {
            C38883g c38883gM158802b = c38889m.m158802b(c38883g, 0, 0);
            if (c38883gM158802b == null) {
                this.f142452a.m158803c(c38883g, 0, 0, c38883g);
            } else {
                c38883g = c38883gM158802b;
            }
        }
        return new InterfaceC38890n.a<>(c38883g, new C5429j(c38883g, ((Integer) c37615e.m154617c(f142451b)).intValue()));
    }
}
