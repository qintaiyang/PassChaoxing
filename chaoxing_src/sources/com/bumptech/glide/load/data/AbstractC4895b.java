package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC4897d;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4895b<T> implements InterfaceC4897d<T> {

    /* renamed from: d */
    public static final String f14077d = "AssetPathFetcher";

    /* renamed from: a */
    public final String f14078a;

    /* renamed from: b */
    public final AssetManager f14079b;

    /* renamed from: c */
    public T f14080c;

    /* renamed from: d */
    public abstract void mo14365d(T t9) throws IOException;

    /* renamed from: e */
    public abstract T mo14366e(AssetManager assetManager, String str) throws IOException;

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    /* renamed from: b */
    public void mo14363b() {
        T t9 = this.f14080c;
        if (t9 == null) {
            return;
        }
        try {
            mo14365d(t9);
        } catch (IOException unused) {
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    /* renamed from: c */
    public void mo14364c(@NonNull Priority priority, @NonNull InterfaceC4897d.a<? super T> aVar) {
        try {
            T tMo14366e = mo14366e(this.f14079b, this.f14078a);
            this.f14080c = tMo14366e;
            aVar.mo14370d(tMo14366e);
        } catch (IOException e10) {
            if (Log.isLoggable(f14077d, 3)) {
                Log.d(f14077d, "Failed to load data from asset manager", e10);
            }
            aVar.mo14371e(e10);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    public AbstractC4895b(AssetManager assetManager, String str) {
        this.f14079b = assetManager;
        this.f14078a = str;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    public void cancel() {
    }
}
