package p310p3;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.C4901h;
import com.bumptech.glide.load.data.C4906m;
import com.bumptech.glide.load.data.InterfaceC4897d;
import java.io.InputStream;
import p017b4.C2599e;
import p275m3.C6226e;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6586a<Data> implements InterfaceC6599n<Uri, Data> {

    /* renamed from: c */
    public static final String f19881c = "android_asset";

    /* renamed from: d */
    public static final String f19882d = "file:///android_asset/";

    /* renamed from: e */
    public static final int f19883e = 22;

    /* renamed from: a */
    public final AssetManager f19884a;

    /* renamed from: b */
    public final a<Data> f19885b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.a$a */
    public interface a<Data> {
        /* renamed from: a */
        InterfaceC4897d<Data> mo21649a(AssetManager assetManager, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.a$b */
    public static class b implements InterfaceC6600o<Uri, AssetFileDescriptor>, a<AssetFileDescriptor> {

        /* renamed from: a */
        public final AssetManager f19886a;

        @Override // p310p3.C6586a.a
        /* renamed from: a */
        public InterfaceC4897d<AssetFileDescriptor> mo21649a(AssetManager assetManager, String str) {
            return new C4901h(assetManager, str);
        }

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<Uri, AssetFileDescriptor> mo21650b(C6603r c6603r) {
            return new C6586a(this.f19886a, this);
        }

        public b(AssetManager assetManager) {
            this.f19886a = assetManager;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.a$c */
    public static class c implements InterfaceC6600o<Uri, InputStream>, a<InputStream> {

        /* renamed from: a */
        public final AssetManager f19887a;

        @Override // p310p3.C6586a.a
        /* renamed from: a */
        public InterfaceC4897d<InputStream> mo21649a(AssetManager assetManager, String str) {
            return new C4906m(assetManager, str);
        }

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<Uri, InputStream> mo21650b(C6603r c6603r) {
            return new C6586a(this.f19887a, this);
        }

        public c(AssetManager assetManager) {
            this.f19887a = assetManager;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && f19881c.equals(uri.getPathSegments().get(0));
    }

    public C6586a(AssetManager assetManager, a<Data> aVar) {
        this.f19884a = assetManager;
        this.f19885b = aVar;
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<Data> mo21645a(@NonNull Uri uri, int i9, int i10, @NonNull C6226e c6226e) {
        return new InterfaceC6599n.a<>(new C2599e(uri), this.f19885b.mo21649a(this.f19884a, uri.toString().substring(f19883e)));
    }
}
