package p219g7;

import android.content.Context;
import androidx.annotation.NonNull;
import com.chaoxing.aivoiceui.markdown.util.C5454a;
import io.noties.markwon.a;
import io.noties.markwon.g;
import java.util.Collections;
import org.commonmark.ext.gfm.tables.TablesExtension;
import org.commonmark.parser.Parser;
import w30.a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g7.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5918g extends a {

    /* renamed from: a */
    public Context f18546a;

    /* renamed from: g */
    public void m19968g(@NonNull g.b bVar) {
        bVar.l(new C5916e());
    }

    public C5918g(Context context) {
        this.f18546a = context;
    }

    /* renamed from: f */
    public void m19967f(@NonNull Parser.Builder builder) {
        builder.extensions(Collections.singleton(TablesExtension.create()));
    }

    /* renamed from: h */
    public void m19969h(@NonNull a.a aVar) {
        aVar.R(-16737793);
        aVar.x((int) C5454a.m17252a(this.f18546a, 14.0f));
        aVar.D(-1644826);
        aVar.F(0);
        aVar.E(-328707);
        aVar.H((int) C5454a.m17252a(this.f18546a, 14.0f));
        aVar.O(new float[]{1.2f, 1.07f, 1.0f, 1.0f, 1.0f, 1.0f});
        aVar.N(0);
        aVar.U((int) C5454a.m17252a(this.f18546a, 1.0f));
        aVar.T(-1315861);
        aVar.C((int) C5454a.m17252a(this.f18546a, 5.0f));
        aVar.B((int) C5454a.m17252a(this.f18546a, 1.0f));
    }
}
