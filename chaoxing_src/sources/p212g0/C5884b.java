package p212g0;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import anet.channel.request.Request;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: g0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5884b implements InterfaceC5887e {
    @Override // p212g0.InterfaceC5887e
    @NonNull
    /* renamed from: a */
    public InterfaceC5885c mo19875a(@NonNull String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
        httpURLConnection.setRequestMethod(Request.Method.GET);
        httpURLConnection.connect();
        return new C5883a(httpURLConnection);
    }
}
