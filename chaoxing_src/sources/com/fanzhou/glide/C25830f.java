package com.fanzhou.glide;

import android.os.Build;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.InterfaceC5423d;
import com.chaoxing.android.log.C6335d;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.http.protocol.HTTP;
import p058c4.C3104b;
import p058c4.C3114l;
import p849p3.C38883g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.glide.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25830f implements InterfaceC5423d<InputStream>, Callback {

    /* renamed from: g */
    public static final String f98858g = "OkHttpFetcher";

    /* renamed from: a */
    public final Call.Factory f98859a;

    /* renamed from: b */
    public final C38883g f98860b;

    /* renamed from: c */
    public InputStream f98861c;

    /* renamed from: d */
    public ResponseBody f98862d;

    /* renamed from: e */
    public InterfaceC5423d.a<? super InputStream> f98863e;

    /* renamed from: f */
    public volatile Call f98864f;

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo17628a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    /* renamed from: b */
    public void mo17633b() throws IOException {
        try {
            InputStream inputStream = this.f98861c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f98862d;
        if (responseBody != null) {
            responseBody.close();
        }
        this.f98863e = null;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    /* renamed from: c */
    public void mo17634c(@NonNull Priority priority, @NonNull final InterfaceC5423d.a<? super InputStream> callback) {
        Request.Builder builderUrl = new Request.Builder().url(this.f98860b.m158783h());
        for (Map.Entry<String, String> entry : this.f98860b.m158780e().entrySet()) {
            builderUrl.addHeader(entry.getKey(), entry.getValue());
        }
        builderUrl.addHeader("Accept-Encoding", HTTP.IDENTITY_CODING);
        Request requestBuild = builderUrl.build();
        this.f98863e = callback;
        this.f98864f = this.f98859a.newCall(requestBuild);
        if (Build.VERSION.SDK_INT != 26) {
            this.f98864f.enqueue(this);
            return;
        }
        try {
            onResponse(this.f98864f, this.f98864f.execute());
        } catch (IOException e11) {
            e11.printStackTrace();
            onFailure(this.f98864f, e11);
        } catch (Exception e12) {
            e12.printStackTrace();
            onFailure(this.f98864f, new IOException("Workaround for framework bug on O", e12));
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    public void cancel() {
        Call call = this.f98864f;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    public C25830f(Call.Factory client, C38883g url) {
        this.f98859a = client;
        this.f98860b = url;
    }

    @Override // okhttp3.Callback
    public void onFailure(@NonNull Call call, @NonNull IOException e11) {
        C6335d.m22919d().mo22906d(f98858g, "OkHttp failed to obtain result", e11);
        this.f98863e.mo17641e(e11);
    }

    @Override // okhttp3.Callback
    public void onResponse(@NonNull Call call, @NonNull Response response) {
        this.f98862d = response.body();
        if (response.isSuccessful()) {
            InputStream inputStreamM5042b = C3104b.m5042b(this.f98862d.byteStream(), ((ResponseBody) C3114l.m5082d(this.f98862d)).contentLength());
            this.f98861c = inputStreamM5042b;
            this.f98863e.mo17640d(inputStreamM5042b);
            return;
        }
        this.f98863e.mo17641e(new HttpException(response.message(), response.code()));
    }
}
