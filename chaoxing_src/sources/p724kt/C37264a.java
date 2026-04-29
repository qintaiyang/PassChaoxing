package p724kt;

import android.graphics.Bitmap;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import okhttp3.Response;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: kt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37264a {

    /* renamed from: b */
    public String f137593b;

    /* renamed from: c */
    public String f137594c;

    /* renamed from: d */
    public Bitmap f137595d = null;

    /* renamed from: a */
    public int f137592a = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kt.a$a */
    public interface a {
        /* renamed from: a */
        void m153227a(Bitmap photo);
    }

    /* renamed from: a */
    public List<Bitmap> m153219a(a listener) throws IOException {
        List listAsList = Arrays.asList(this.f137594c);
        ArrayList arrayList = new ArrayList();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            try {
                InputStream inputStreamM139172b = C35095f.m139230l((String) it.next()).m139277n().m139172b();
                try {
                    Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(inputStreamM139172b);
                    listener.m153227a(bitmapDecodeStream);
                    arrayList.add(bitmapDecodeStream);
                    if (inputStreamM139172b != null) {
                        inputStreamM139172b.close();
                    }
                } catch (Throwable th2) {
                    if (inputStreamM139172b != null) {
                        try {
                            inputStreamM139172b.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public Bitmap m153220b() {
        return this.f137595d;
    }

    /* renamed from: c */
    public void m153221c() {
        try {
            Response responseExecute = C35095f.m139230l(this.f137594c).m139277n().execute();
            try {
                this.f137592a = responseExecute.code();
                if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                    this.f137595d = NBSBitmapFactoryInstrumentation.decodeStream(responseExecute.body().byteStream());
                }
                responseExecute.close();
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f137592a = 1;
        }
    }

    /* renamed from: e */
    public void m153223e() {
        try {
            Response responseExecute = C35095f.m139230l(this.f137594c).m139277n().execute();
            try {
                this.f137592a = responseExecute.code();
                if (responseExecute.body() != null) {
                    this.f137593b = responseExecute.body().string();
                }
                responseExecute.close();
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f137592a = 1;
        }
    }

    /* renamed from: f */
    public int m153224f() {
        return this.f137592a;
    }

    /* renamed from: g */
    public String m153225g() {
        return this.f137593b;
    }

    /* renamed from: h */
    public void m153226h(String url) {
        this.f137594c = url;
    }

    /* renamed from: d */
    public Bitmap m153222d(String surl) {
        try {
            Response responseExecute = C35095f.m139230l(surl).m139277n().execute();
            try {
                this.f137592a = responseExecute.code();
                if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                    Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(responseExecute.body().byteStream());
                    responseExecute.close();
                    return bitmapDecodeStream;
                }
                responseExecute.close();
                return null;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f137592a = 1;
            return null;
        }
    }
}
