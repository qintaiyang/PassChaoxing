package p872q3;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;
import p040b4.C2867e;
import p758m3.C37615e;
import p775n3.C37860b;
import p775n3.C37861c;
import p849p3.C38894r;
import p849p3.InterfaceC38890n;
import p849p3.InterfaceC38891o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39178d implements InterfaceC38890n<Uri, InputStream> {

    /* renamed from: a */
    public final Context f142454a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q3.d$a */
    public static class a implements InterfaceC38891o<Uri, InputStream> {

        /* renamed from: a */
        public final Context f142455a;

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Uri, InputStream> mo105584b(C38894r c38894r) {
            return new C39178d(this.f142455a);
        }

        public a(Context context) {
            this.f142455a = context;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    public C39178d(Context context) {
        this.f142454a = context.getApplicationContext();
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<InputStream> mo105579a(@NonNull Uri uri, int i11, int i12, @NonNull C37615e c37615e) {
        if (C37860b.m155819d(i11, i12)) {
            return new InterfaceC38890n.a<>(new C2867e(uri), C37861c.m155822e(this.f142454a, uri));
        }
        return null;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull Uri uri) {
        return C37860b.m155816a(uri);
    }
}
