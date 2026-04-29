package p849p3;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.InputStream;
import p758m3.C37615e;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38897u<Data> implements InterfaceC38890n<String, Data> {

    /* renamed from: a */
    public final InterfaceC38890n<Uri, Data> f141875a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.u$a */
    public static final class a implements InterfaceC38891o<String, AssetFileDescriptor> {
        @Override // p849p3.InterfaceC38891o
        /* renamed from: b */
        public InterfaceC38890n<String, AssetFileDescriptor> mo105584b(@NonNull C38894r c38894r) {
            return new C38897u(c38894r.m158826d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.u$b */
    public static class b implements InterfaceC38891o<String, ParcelFileDescriptor> {
        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<String, ParcelFileDescriptor> mo105584b(@NonNull C38894r c38894r) {
            return new C38897u(c38894r.m158826d(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.u$c */
    public static class c implements InterfaceC38891o<String, InputStream> {
        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<String, InputStream> mo105584b(@NonNull C38894r c38894r) {
            return new C38897u(c38894r.m158826d(Uri.class, InputStream.class));
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull String str) {
        return true;
    }

    /* renamed from: f */
    public static Uri m158841f(String str) {
        return Uri.fromFile(new File(str));
    }

    public C38897u(InterfaceC38890n<Uri, Data> interfaceC38890n) {
        this.f141875a = interfaceC38890n;
    }

    @Nullable
    /* renamed from: e */
    public static Uri m158840e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return m158841f(str);
        }
        Uri uri = Uri.parse(str);
        if (uri.getScheme() == null) {
            return m158841f(str);
        }
        return uri;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<Data> mo105579a(@NonNull String str, int i11, int i12, @NonNull C37615e c37615e) {
        Uri uriM158840e = m158840e(str);
        if (uriM158840e != null && this.f141875a.mo105580b(uriM158840e)) {
            return this.f141875a.mo105579a(uriM158840e, i11, i12, c37615e);
        }
        return null;
    }
}
