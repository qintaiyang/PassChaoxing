package bz;

import android.annotation.SuppressLint;
import android.content.Context;
import az.InterfaceC2826b;
import java.io.File;
import java.io.IOException;
import okhttp3.OkHttpClient;
import p902qy.InterfaceC39349b;
import p934ry.InterfaceC39951a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3035a {

    /* renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f3386a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    /* renamed from: bz.a$a */
    public interface a {
        /* renamed from: a */
        int m4778a(int i11, String str, String str2, long j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bz.a$b */
    public interface b {
        InterfaceC39349b create(String str) throws IOException;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    /* renamed from: bz.a$c */
    public interface c {
        /* renamed from: a */
        InterfaceC39951a m4779a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    /* renamed from: bz.a$d */
    public interface d {
        /* renamed from: a */
        int m4780a(String str, String str2, boolean z11);

        /* renamed from: b */
        int m4781b(int i11, String str, String str2, boolean z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bz.a$e */
    public interface e {
        /* renamed from: a */
        OkHttpClient mo4782a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bz.a$f */
    public interface f {
        /* renamed from: b */
        InterfaceC2826b m4783b(File file) throws IOException;

        /* renamed from: c */
        boolean m4784c();
    }

    /* renamed from: a */
    public static Context m4776a() {
        return f3386a;
    }

    /* renamed from: b */
    public static void m4777b(Context context) {
        f3386a = context;
    }
}
