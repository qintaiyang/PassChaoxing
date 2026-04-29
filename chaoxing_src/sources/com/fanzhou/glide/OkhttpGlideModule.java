package com.fanzhou.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.Registry;
import com.fanzhou.glide.C25831g;
import de.C32534r;
import java.io.InputStream;
import okhttp3.OkHttpClient;
import p1072x3.AbstractC41286a;
import p644i3.InterfaceC33822c;
import p849p3.C38883g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33822c
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OkhttpGlideModule extends AbstractC41286a {

    /* renamed from: a */
    public final OkHttpClient f98851a = C32534r.m132426a().m133385a(new C25832h()).m133386b();

    @Override // p1072x3.AbstractC41289d, p1072x3.InterfaceC41291f
    /* renamed from: b */
    public void mo17318b(@NonNull Context context, @NonNull ComponentCallbacks2C5403c glide, @NonNull Registry registry) {
        registry.m17345y(C38883g.class, InputStream.class, new C25831g.a(this.f98851a));
    }
}
