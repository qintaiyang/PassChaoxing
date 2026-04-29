package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5431l<T> implements InterfaceC5423d<T> {

    /* renamed from: d */
    public static final String f15835d = "LocalUriFetcher";

    /* renamed from: a */
    public final Uri f15836a;

    /* renamed from: b */
    public final ContentResolver f15837b;

    /* renamed from: c */
    public T f15838c;

    /* renamed from: d */
    public abstract void mo17629d(T t11) throws IOException;

    /* renamed from: e */
    public abstract T mo17630e(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    /* renamed from: b */
    public void mo17633b() {
        T t11 = this.f15838c;
        if (t11 != null) {
            try {
                mo17629d(t11);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    /* renamed from: c */
    public final void mo17634c(@NonNull Priority priority, @NonNull InterfaceC5423d.a<? super T> aVar) {
        try {
            T tMo17630e = mo17630e(this.f15836a, this.f15837b);
            this.f15838c = tMo17630e;
            aVar.mo17640d(tMo17630e);
        } catch (FileNotFoundException e11) {
            if (Log.isLoggable(f15835d, 3)) {
                Log.d(f15835d, "Failed to open Uri", e11);
            }
            aVar.mo17641e(e11);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    public AbstractC5431l(ContentResolver contentResolver, Uri uri) {
        this.f15837b = contentResolver;
        this.f15836a = uri;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    public void cancel() {
    }
}
