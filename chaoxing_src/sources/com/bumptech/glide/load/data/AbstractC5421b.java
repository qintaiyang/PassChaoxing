package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5421b<T> implements InterfaceC5423d<T> {

    /* renamed from: d */
    public static final String f15804d = "AssetPathFetcher";

    /* renamed from: a */
    public final String f15805a;

    /* renamed from: b */
    public final AssetManager f15806b;

    /* renamed from: c */
    public T f15807c;

    /* renamed from: d */
    public abstract void mo17635d(T t11) throws IOException;

    /* renamed from: e */
    public abstract T mo17636e(AssetManager assetManager, String str) throws IOException;

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    /* renamed from: b */
    public void mo17633b() {
        T t11 = this.f15807c;
        if (t11 == null) {
            return;
        }
        try {
            mo17635d(t11);
        } catch (IOException unused) {
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    /* renamed from: c */
    public void mo17634c(@NonNull Priority priority, @NonNull InterfaceC5423d.a<? super T> aVar) {
        try {
            T tMo17636e = mo17636e(this.f15806b, this.f15805a);
            this.f15807c = tMo17636e;
            aVar.mo17640d(tMo17636e);
        } catch (IOException e11) {
            if (Log.isLoggable(f15804d, 3)) {
                Log.d(f15804d, "Failed to load data from asset manager", e11);
            }
            aVar.mo17641e(e11);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    public AbstractC5421b(AssetManager assetManager, String str) {
        this.f15806b = assetManager;
        this.f15805a = str;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    public void cancel() {
    }
}
