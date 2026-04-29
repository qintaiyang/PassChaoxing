package p517di;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.fanzhou.util.C26107m;
import de.C32522f;
import org.apache.http.HttpHeaders;
import p678j9.AbstractC35099j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: di.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32596d extends AbstractC35099j {
    @Override // p678j9.AbstractC35099j
    @NonNull
    /* renamed from: b */
    public Pair<String, String>[] mo132530b() {
        return new Pair[]{new Pair<>("User-Agent", C26107m.f100226a), new Pair<>(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132394a())};
    }
}
