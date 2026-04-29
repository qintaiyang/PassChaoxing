package mq;

import de.C32534r;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.Request;
import p894qq.C39312c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37803b {
    /* renamed from: a */
    public static C37803b m155472a() {
        return new C37803b();
    }

    /* renamed from: b */
    public void m155473b(String url, Callback callback) {
        C32534r.m132427b(true).m133385a(new C39312c()).m133386b().newCall(new Request.Builder().get().url(url).build()).enqueue(callback);
    }

    /* renamed from: c */
    public void m155474c(String url, FormBody formBody, Callback callback) {
        C32534r.m132427b(true).m133385a(new C39312c()).m133386b().newCall(new Request.Builder().post(formBody).url(url).build()).enqueue(callback);
    }
}
