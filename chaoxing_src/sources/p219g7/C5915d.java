package p219g7;

import android.content.Context;
import android.net.Uri;
import android.text.Spanned;
import android.util.Size;
import android.widget.TextView;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicommon.utils.C5134e;
import com.chaoxing.aivoiceui.markdown.util.C5454a;
import g40.l;
import io.noties.markwon.e;
import io.noties.markwon.ext.custom.ref.RefPlugin;
import io.noties.markwon.ext.latex.j;
import io.noties.markwon.syntax.b;
import java.util.List;
import org.commonmark.node.Node;
import p229h7.AbstractC5993e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g7.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5915d {

    /* renamed from: a */
    public static e f18540a;

    /* renamed from: b */
    public static a f18541b = new C5919h();

    /* renamed from: c */
    public static final C5912a f18542c = new C5912a();

    /* renamed from: d */
    public static final C5917f f18543d = new C5917f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g7.d$a */
    public interface a {
        /* renamed from: a */
        void mo1970a(String str, Uri uri, Size size);

        /* renamed from: b */
        void mo1971b(Context context, Uri uri);
    }

    /* renamed from: a */
    public static /* synthetic */ void m19950a(j.c cVar) {
        cVar.l(true);
        cVar.h(true);
        cVar.g(true);
    }

    /* renamed from: b */
    public static /* synthetic */ void m19951b(RefPlugin.c cVar) {
        cVar.e(true);
        cVar.a(-1772289);
        cVar.h(-16737793);
        cVar.f(new C5920i());
    }

    /* renamed from: c */
    public static a m19952c() {
        return f18541b;
    }

    /* renamed from: d */
    public static C5912a m19953d() {
        return f18542c;
    }

    /* renamed from: e */
    public static void m19954e(Context context) {
        C5912a c5912a = f18542c;
        c5912a.m19944w((int) C5133d.m15540a(context, 50.0f));
        Size sizeM15545b = C5134e.m15545b(C5134e.m15548e(context));
        c5912a.m19942u((int) (sizeM15545b.getWidth() - C5133d.m15540a(context, 92.0f)));
        c5912a.m19943v((int) C5133d.m15540a(context, 50.0f));
        c5912a.m19941t((int) (sizeM15545b.getHeight() * 1.5d));
        c5912a.m19940s(15.0f);
        c5912a.m19938q((int) C5133d.m15540a(context, 24.0f));
        c5912a.m19937p(C5133d.m15540a(context, 4.0f));
        c5912a.m19921B(13.0f);
        c5912a.m19947z((int) C5133d.m15540a(context, 19.0f));
        c5912a.m19946y(C5133d.m15540a(context, 2.5f));
    }

    /* renamed from: f */
    public static e m19955f() {
        return f18540a;
    }

    /* renamed from: g */
    public static List<AbstractC5993e> m19956g(String str) {
        return f18543d.m19965d(str);
    }

    /* renamed from: h */
    public static Spanned m19957h(Node node, je.a aVar) {
        return f18540a.i(node, aVar);
    }

    /* renamed from: i */
    public static void m19958i(a aVar) {
        f18541b = aVar;
    }

    /* renamed from: j */
    public static void m19959j(TextView textView, Spanned spanned) {
        f18540a.l(textView, spanned);
    }

    /* renamed from: k */
    public static void m19960k(Context context) {
        m19954e(context);
        float fM17252a = C5454a.m17252a(context, 15.0f);
        b.i(-14999770, -1644826);
        f18540a = e.a(context).e(true).a(l.l()).a(a40.e.o()).a(RefPlugin.o(context, new RefPlugin.d() { // from class: g7.b
            /* renamed from: a */
            public final void m19948a(RefPlugin.c cVar) {
                C5915d.m19951b(cVar);
            }
        })).a(j.v(fM17252a, new j.d() { // from class: g7.c
            /* renamed from: a */
            public final void m19949a(j.c cVar) {
                C5915d.m19950a(cVar);
            }
        })).a(new C5918g(context)).build();
    }
}
