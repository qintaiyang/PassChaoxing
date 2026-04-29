package p852p6;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.core.os.ConfigurationCompat;
import org.apache.http.HttpHeaders;
import p956t4.AbstractC40166i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38940a extends AbstractC40166i {

    /* renamed from: a */
    public final String f141907a;

    @Override // p956t4.AbstractC40166i
    @NonNull
    /* renamed from: b */
    public Pair<String, String>[] mo158888b() {
        return new Pair[]{new Pair<>("User-Agent", TextUtils.isEmpty(this.f141907a) ? System.getProperty("http.agent", "") : this.f141907a), new Pair<>(HttpHeaders.ACCEPT_LANGUAGE, m158887c())};
    }

    public C38940a(String userAgent) {
        this.f141907a = userAgent;
    }

    /* renamed from: c */
    public static String m158887c() {
        return ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration()).get(0).toString();
    }
}
