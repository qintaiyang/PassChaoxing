package p599g7;

import a40.C0080e;
import android.content.Context;
import android.net.Uri;
import android.text.Spanned;
import android.util.Size;
import android.widget.TextView;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5660e;
import com.chaoxing.aivoiceui.markdown.util.C5980a;
import g40.C33248l;
import io.noties.markwon.AbstractC34197e;
import io.noties.markwon.ext.custom.ref.RefPlugin;
import io.noties.markwon.ext.latex.C34212j;
import io.noties.markwon.syntax.C34321b;
import java.util.List;
import je.C35139a;
import org.commonmark.node.Node;
import p617h7.AbstractC33592e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g7.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33265d {

    /* renamed from: a */
    public static AbstractC34197e f127717a;

    /* renamed from: b */
    public static a f127718b = new C33269h();

    /* renamed from: c */
    public static final C33262a f127719c = new C33262a();

    /* renamed from: d */
    public static final C33267f f127720d = new C33267f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g7.d$a */
    public interface a {
        /* renamed from: a */
        void mo4007a(String str, Uri uri, Size size);

        /* renamed from: b */
        void mo4008b(Context context, Uri uri);
    }

    /* renamed from: a */
    public static /* synthetic */ void m135029a(C34212j.c cVar) {
        cVar.m137542l(true);
        cVar.m137538h(true);
        cVar.m137537g(true);
    }

    /* renamed from: b */
    public static /* synthetic */ void m135030b(RefPlugin.C34200c c34200c) {
        c34200c.m137498e(true);
        c34200c.m137494a(-1772289);
        c34200c.m137501h(-16737793);
        c34200c.m137499f(new C33270i());
    }

    /* renamed from: c */
    public static a m135031c() {
        return f127718b;
    }

    /* renamed from: d */
    public static C33262a m135032d() {
        return f127719c;
    }

    /* renamed from: e */
    public static void m135033e(Context context) {
        C33262a c33262a = f127719c;
        c33262a.m135023w((int) C5659d.m18810a(context, 50.0f));
        Size sizeM18815b = C5660e.m18815b(C5660e.m18818e(context));
        c33262a.m135021u((int) (sizeM18815b.getWidth() - C5659d.m18810a(context, 92.0f)));
        c33262a.m135022v((int) C5659d.m18810a(context, 50.0f));
        c33262a.m135020t((int) (sizeM18815b.getHeight() * 1.5d));
        c33262a.m135019s(15.0f);
        c33262a.m135017q((int) C5659d.m18810a(context, 24.0f));
        c33262a.m135016p(C5659d.m18810a(context, 4.0f));
        c33262a.m135000B(13.0f);
        c33262a.m135026z((int) C5659d.m18810a(context, 19.0f));
        c33262a.m135025y(C5659d.m18810a(context, 2.5f));
    }

    /* renamed from: f */
    public static AbstractC34197e m135034f() {
        return f127717a;
    }

    /* renamed from: g */
    public static List<AbstractC33592e> m135035g(String str) {
        return f127720d.m135044d(str);
    }

    /* renamed from: h */
    public static Spanned m135036h(Node node, C35139a c35139a) {
        return f127717a.mo137478i(node, c35139a);
    }

    /* renamed from: i */
    public static void m135037i(a aVar) {
        f127718b = aVar;
    }

    /* renamed from: j */
    public static void m135038j(TextView textView, Spanned spanned) {
        f127717a.mo137481l(textView, spanned);
    }

    /* renamed from: k */
    public static void m135039k(Context context) {
        m135033e(context);
        float fM20511a = C5980a.m20511a(context, 15.0f);
        C34321b.m137799i(-14999770, -1644826);
        f127717a = AbstractC34197e.m137470a(context).mo137487e(true).mo137483a(C33248l.m134973l()).mo137483a(C0080e.m286o()).mo137483a(RefPlugin.m137491o(context, new RefPlugin.InterfaceC34201d() { // from class: g7.b
            @Override // io.noties.markwon.ext.custom.ref.RefPlugin.InterfaceC34201d
            /* renamed from: a */
            public final void mo135027a(RefPlugin.C34200c c34200c) {
                C33265d.m135030b(c34200c);
            }
        })).mo137483a(C34212j.m137524v(fM20511a, new C34212j.d() { // from class: g7.c
            @Override // io.noties.markwon.ext.latex.C34212j.d
            /* renamed from: a */
            public final void mo135028a(C34212j.c cVar) {
                C33265d.m135029a(cVar);
            }
        })).mo137483a(new C33268g(context)).build();
    }
}
