package p617h7;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h7.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33591d extends AbstractC33592e {
    public C33591d(Node node) {
        this.f128386a = node;
    }

    @Override // p617h7.AbstractC33592e
    /* renamed from: d */
    public boolean mo135887d(@NonNull AbstractC33592e abstractC33592e) {
        if (TextUtils.equals(getClass().getSimpleName(), abstractC33592e.getClass().getSimpleName()) && TextUtils.equals(this.f128386a.getClass().getSimpleName(), abstractC33592e.f128386a.getClass().getSimpleName())) {
            return true;
        }
        return false;
    }
}
