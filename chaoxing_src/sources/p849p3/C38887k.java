package p849p3;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import java.io.File;
import java.io.FileNotFoundException;
import p040b4.C2867e;
import p758m3.C37615e;
import p775n3.C37860b;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C38887k implements InterfaceC38890n<Uri, File> {

    /* renamed from: a */
    public final Context f141829a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.k$a */
    public static final class a implements InterfaceC38891o<Uri, File> {

        /* renamed from: a */
        public final Context f141830a;

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Uri, File> mo105584b(C38894r c38894r) {
            return new C38887k(this.f141830a);
        }

        public a(Context context) {
            this.f141830a = context;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.k$b */
    public static class b implements InterfaceC5423d<File> {

        /* renamed from: c */
        public static final String[] f141831c = {"_data"};

        /* renamed from: a */
        public final Context f141832a;

        /* renamed from: b */
        public final Uri f141833b;

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        /* renamed from: a */
        public Class<File> mo17628a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: c */
        public void mo17634c(@NonNull Priority priority, @NonNull InterfaceC5423d.a<? super File> aVar) {
            Cursor cursorQuery = this.f141832a.getContentResolver().query(this.f141833b, f141831c, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th2) {
                    cursorQuery.close();
                    throw th2;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.mo17640d(new File(string));
                return;
            }
            aVar.mo17641e(new FileNotFoundException("Failed to find file path for: " + this.f141833b));
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public b(Context context, Uri uri) {
            this.f141832a = context;
            this.f141833b = uri;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: b */
        public void mo17633b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        public void cancel() {
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<File> mo105579a(@NonNull Uri uri, int i11, int i12, @NonNull C37615e c37615e) {
        return new InterfaceC38890n.a<>(new C2867e(uri), new b(this.f141829a, uri));
    }

    public C38887k(Context context) {
        this.f141829a = context;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull Uri uri) {
        return C37860b.m155817b(uri);
    }
}
