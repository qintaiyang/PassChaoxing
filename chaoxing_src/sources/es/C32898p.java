package es;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.secrets.Keys;
import okhttp3.OkHttpClient;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: es.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32898p {

    /* renamed from: a */
    public static final Pair<String, String> f126770a = new Pair<>(Keys.INF_ENC_TOKEN_5b002b42, Keys.INF_ENC_KEY_5b002b42);

    /* renamed from: b */
    public static final Pair<String, String> f126771b = new Pair<>(Keys.INF_ENC_TOKEN_2b0b9247, Keys.INF_ENC_KEY_2b0b9247);

    /* renamed from: c */
    public static final Pair<String, String> f126772c = new Pair<>(Keys.INF_ENC_TOKEN_5db9b1d3, Keys.INF_ENC_KEY_5db9b1d3);

    /* renamed from: d */
    public static OkHttpClient m133722d() {
        return C32889g.m133709c(f126770a).mo132527a();
    }

    /* renamed from: f */
    public static OkHttpClient m133724f() {
        return C32891i.m133712c(f126770a).mo132527a();
    }

    /* renamed from: a */
    public static OkHttpClient m133719a() {
        return C35095f.m139226h();
    }

    /* renamed from: b */
    public static OkHttpClient m133720b() {
        return C32888f.m133707c(C32883a.m133697d()).mo132527a();
    }

    /* renamed from: c */
    public static OkHttpClient m133721c() {
        return C32886d.m133702c().mo132527a();
    }

    /* renamed from: e */
    public static OkHttpClient m133723e(@NonNull Pair<String, String> pair) {
        return C32889g.m133709c(pair).mo132527a();
    }
}
