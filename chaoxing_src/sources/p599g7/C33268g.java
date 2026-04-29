package p599g7;

import android.content.Context;
import androidx.annotation.NonNull;
import com.chaoxing.aivoiceui.markdown.util.C5980a;
import io.noties.markwon.AbstractC34190a;
import io.noties.markwon.C34216g;
import java.util.Collections;
import org.commonmark.ext.gfm.tables.TablesExtension;
import org.commonmark.parser.Parser;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g7.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33268g extends AbstractC34190a {

    /* renamed from: a */
    public Context f127723a;

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: g */
    public void mo289g(@NonNull C34216g.b bVar) {
        bVar.m137621l(new C33266e());
    }

    public C33268g(Context context) {
        this.f127723a = context;
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: f */
    public void mo134977f(@NonNull Parser.Builder builder) {
        builder.extensions(Collections.singleton(TablesExtension.create()));
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: h */
    public void mo135046h(@NonNull C41116a.a aVar) {
        aVar.m166276R(-16737793);
        aVar.m166280x((int) C5980a.m20511a(this.f127723a, 14.0f));
        aVar.m166262D(-1644826);
        aVar.m166264F(0);
        aVar.m166263E(-328707);
        aVar.m166266H((int) C5980a.m20511a(this.f127723a, 14.0f));
        aVar.m166273O(new float[]{1.2f, 1.07f, 1.0f, 1.0f, 1.0f, 1.0f});
        aVar.m166272N(0);
        aVar.m166279U((int) C5980a.m20511a(this.f127723a, 1.0f));
        aVar.m166278T(-1315861);
        aVar.m166261C((int) C5980a.m20511a(this.f127723a, 5.0f));
        aVar.m166260B((int) C5980a.m20511a(this.f127723a, 1.0f));
    }
}
