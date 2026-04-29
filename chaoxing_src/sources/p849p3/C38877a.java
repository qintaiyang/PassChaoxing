package p849p3;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.C5427h;
import com.bumptech.glide.load.data.C5432m;
import com.bumptech.glide.load.data.InterfaceC5423d;
import java.io.InputStream;
import p040b4.C2867e;
import p758m3.C37615e;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38877a<Data> implements InterfaceC38890n<Uri, Data> {

    /* renamed from: c */
    public static final String f141781c = "android_asset";

    /* renamed from: d */
    public static final String f141782d = "file:///android_asset/";

    /* renamed from: e */
    public static final int f141783e = 22;

    /* renamed from: a */
    public final AssetManager f141784a;

    /* renamed from: b */
    public final a<Data> f141785b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.a$a */
    public interface a<Data> {
        /* renamed from: a */
        InterfaceC5423d<Data> mo158757a(AssetManager assetManager, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.a$b */
    public static class b implements InterfaceC38891o<Uri, AssetFileDescriptor>, a<AssetFileDescriptor> {

        /* renamed from: a */
        public final AssetManager f141786a;

        @Override // p849p3.C38877a.a
        /* renamed from: a */
        public InterfaceC5423d<AssetFileDescriptor> mo158757a(AssetManager assetManager, String str) {
            return new C5427h(assetManager, str);
        }

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Uri, AssetFileDescriptor> mo105584b(C38894r c38894r) {
            return new C38877a(this.f141786a, this);
        }

        public b(AssetManager assetManager) {
            this.f141786a = assetManager;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.a$c */
    public static class c implements InterfaceC38891o<Uri, InputStream>, a<InputStream> {

        /* renamed from: a */
        public final AssetManager f141787a;

        @Override // p849p3.C38877a.a
        /* renamed from: a */
        public InterfaceC5423d<InputStream> mo158757a(AssetManager assetManager, String str) {
            return new C5432m(assetManager, str);
        }

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Uri, InputStream> mo105584b(C38894r c38894r) {
            return new C38877a(this.f141787a, this);
        }

        public c(AssetManager assetManager) {
            this.f141787a = assetManager;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && f141781c.equals(uri.getPathSegments().get(0));
    }

    public C38877a(AssetManager assetManager, a<Data> aVar) {
        this.f141784a = assetManager;
        this.f141785b = aVar;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<Data> mo105579a(@NonNull Uri uri, int i11, int i12, @NonNull C37615e c37615e) {
        return new InterfaceC38890n.a<>(new C2867e(uri), this.f141785b.mo158757a(this.f141784a, uri.toString().substring(f141783e)));
    }
}
