package p310p3;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.C4894a;
import com.bumptech.glide.load.data.C4902i;
import com.bumptech.glide.load.data.C4907n;
import com.bumptech.glide.load.data.InterfaceC4897d;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p017b4.C2599e;
import p275m3.C6226e;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6608w<Data> implements InterfaceC6599n<Uri, Data> {

    /* renamed from: b */
    public static final Set<String> f19979b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* renamed from: a */
    public final c<Data> f19980a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.w$a */
    public static final class a implements InterfaceC6600o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a */
        public final ContentResolver f19981a;

        @Override // p310p3.C6608w.c
        /* renamed from: a */
        public InterfaceC4897d<AssetFileDescriptor> mo21742a(Uri uri) {
            return new C4894a(this.f19981a, uri);
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: b */
        public InterfaceC6599n<Uri, AssetFileDescriptor> mo21650b(C6603r c6603r) {
            return new C6608w(this);
        }

        public a(ContentResolver contentResolver) {
            this.f19981a = contentResolver;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.w$b */
    public static class b implements InterfaceC6600o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a */
        public final ContentResolver f19982a;

        @Override // p310p3.C6608w.c
        /* renamed from: a */
        public InterfaceC4897d<ParcelFileDescriptor> mo21742a(Uri uri) {
            return new C4902i(this.f19982a, uri);
        }

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<Uri, ParcelFileDescriptor> mo21650b(C6603r c6603r) {
            return new C6608w(this);
        }

        public b(ContentResolver contentResolver) {
            this.f19982a = contentResolver;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.w$c */
    public interface c<Data> {
        /* renamed from: a */
        InterfaceC4897d<Data> mo21742a(Uri uri);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.w$d */
    public static class d implements InterfaceC6600o<Uri, InputStream>, c<InputStream> {

        /* renamed from: a */
        public final ContentResolver f19983a;

        @Override // p310p3.C6608w.c
        /* renamed from: a */
        public InterfaceC4897d<InputStream> mo21742a(Uri uri) {
            return new C4907n(this.f19983a, uri);
        }

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<Uri, InputStream> mo21650b(C6603r c6603r) {
            return new C6608w(this);
        }

        public d(ContentResolver contentResolver) {
            this.f19983a = contentResolver;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<Data> mo21645a(@NonNull Uri uri, int i9, int i10, @NonNull C6226e c6226e) {
        return new InterfaceC6599n.a<>(new C2599e(uri), this.f19980a.mo21742a(uri));
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull Uri uri) {
        return f19979b.contains(uri.getScheme());
    }

    public C6608w(c<Data> cVar) {
        this.f19980a = cVar;
    }
}
