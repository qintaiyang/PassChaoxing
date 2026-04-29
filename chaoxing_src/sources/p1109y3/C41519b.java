package p1109y3;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41519b {

    /* renamed from: a */
    public final List<ImageHeaderParser> f150859a = new ArrayList();

    /* renamed from: a */
    public synchronized void m167993a(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f150859a.add(imageHeaderParser);
    }

    @NonNull
    /* renamed from: b */
    public synchronized List<ImageHeaderParser> m167994b() {
        return this.f150859a;
    }
}
