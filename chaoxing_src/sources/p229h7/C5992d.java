package p229h7;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h7.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5992d extends AbstractC5993e {
    public C5992d(Node node) {
        this.f18688a = node;
    }

    @Override // p229h7.AbstractC5993e
    /* renamed from: d */
    public boolean mo20169d(@NonNull AbstractC5993e abstractC5993e) {
        if (TextUtils.equals(getClass().getSimpleName(), abstractC5993e.getClass().getSimpleName()) && TextUtils.equals(this.f18688a.getClass().getSimpleName(), abstractC5993e.f18688a.getClass().getSimpleName())) {
            return true;
        }
        return false;
    }
}
