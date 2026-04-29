package p313p6;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.core.os.ConfigurationCompat;
import p310p3.C6595j;
import p352t4.AbstractC7262i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6617a extends AbstractC7262i {

    /* renamed from: a */
    public final String f20000a;

    @Override // p352t4.AbstractC7262i
    @NonNull
    /* renamed from: b */
    public Pair<String, String>[] mo21769b() {
        return new Pair[]{new Pair<>(C6595j.a.f19922d, TextUtils.isEmpty(this.f20000a) ? System.getProperty("http.agent", "") : this.f20000a), new Pair<>("Accept-Language", m21768c())};
    }

    public C6617a(String userAgent) {
        this.f20000a = userAgent;
    }

    /* renamed from: c */
    public static String m21768c() {
        return ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration()).get(0).toString();
    }
}
