package p849p3;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.C5420a;
import com.bumptech.glide.load.data.C5428i;
import com.bumptech.glide.load.data.C5433n;
import com.bumptech.glide.load.data.InterfaceC5423d;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p040b4.C2867e;
import p758m3.C37615e;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38899w<Data> implements InterfaceC38890n<Uri, Data> {

    /* renamed from: b */
    public static final Set<String> f141879b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* renamed from: a */
    public final c<Data> f141880a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.w$a */
    public static final class a implements InterfaceC38891o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a */
        public final ContentResolver f141881a;

        @Override // p849p3.C38899w.c
        /* renamed from: a */
        public InterfaceC5423d<AssetFileDescriptor> mo158848a(Uri uri) {
            return new C5420a(this.f141881a, uri);
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: b */
        public InterfaceC38890n<Uri, AssetFileDescriptor> mo105584b(C38894r c38894r) {
            return new C38899w(this);
        }

        public a(ContentResolver contentResolver) {
            this.f141881a = contentResolver;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.w$b */
    public static class b implements InterfaceC38891o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a */
        public final ContentResolver f141882a;

        @Override // p849p3.C38899w.c
        /* renamed from: a */
        public InterfaceC5423d<ParcelFileDescriptor> mo158848a(Uri uri) {
            return new C5428i(this.f141882a, uri);
        }

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Uri, ParcelFileDescriptor> mo105584b(C38894r c38894r) {
            return new C38899w(this);
        }

        public b(ContentResolver contentResolver) {
            this.f141882a = contentResolver;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.w$c */
    public interface c<Data> {
        /* renamed from: a */
        InterfaceC5423d<Data> mo158848a(Uri uri);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.w$d */
    public static class d implements InterfaceC38891o<Uri, InputStream>, c<InputStream> {

        /* renamed from: a */
        public final ContentResolver f141883a;

        @Override // p849p3.C38899w.c
        /* renamed from: a */
        public InterfaceC5423d<InputStream> mo158848a(Uri uri) {
            return new C5433n(this.f141883a, uri);
        }

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Uri, InputStream> mo105584b(C38894r c38894r) {
            return new C38899w(this);
        }

        public d(ContentResolver contentResolver) {
            this.f141883a = contentResolver;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<Data> mo105579a(@NonNull Uri uri, int i11, int i12, @NonNull C37615e c37615e) {
        return new InterfaceC38890n.a<>(new C2867e(uri), this.f141880a.mo158848a(uri));
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull Uri uri) {
        return f141879b.contains(uri.getScheme());
    }

    public C38899w(c<Data> cVar) {
        this.f141880a = cVar;
    }
}
