package a40;

import a40.AbstractC0082g;
import a40.AbstractC0083h;
import a40.InterfaceC0081f;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import c40.C3118a;
import c40.C3119b;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.tencent.open.SocialConstants;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import io.noties.markwon.html.jsoup.parser.C34293a;
import io.noties.markwon.html.jsoup.parser.C34295c;
import io.noties.markwon.html.jsoup.parser.ParseErrorList;
import io.noties.markwon.html.jsoup.parser.Token;
import io.noties.markwon.image.C34306j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p502d2.C32378c;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a40.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0084i extends AbstractC0083h {

    /* renamed from: g */
    @VisibleForTesting
    public static final Set<String> f265g = Collections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", BrightRemindSetting.BRIGHT_REMIND, "button", "cite", "code", "dfn", C34306j.f129811b, "i", SocialConstants.PARAM_IMG_URL, "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, "var")));

    /* renamed from: h */
    public static final Set<String> f266h = Collections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", BrightRemindSetting.BRIGHT_REMIND, "col", "embed", "hr", SocialConstants.PARAM_IMG_URL, "input", "keygen", "link", "meta", RemoteMessageConst.MessageBody.PARAM, "source", "track", "wbr")));

    /* renamed from: i */
    public static final Set<String> f267i = Collections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", SocializeProtocolConstants.PROTOCOL_KEY_DT, "fieldset", "figcaption", "figure", "footer", C32378c.f125360c, "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", C40111a.f146203m, "section", "table", "tfoot", "ul", "video")));

    /* renamed from: j */
    public static final String f268j = "p";

    /* renamed from: k */
    public static final String f269k = "li";

    /* renamed from: a */
    public final C0079d f270a;

    /* renamed from: b */
    public final AbstractC0090o f271b;

    /* renamed from: c */
    public final List<AbstractC0082g.b> f272c = new ArrayList(0);

    /* renamed from: d */
    public AbstractC0082g.a f273d = AbstractC0082g.a.m310j();

    /* renamed from: e */
    public boolean f274e;

    /* renamed from: f */
    public boolean f275f;

    /* renamed from: i */
    public static <T extends Appendable & CharSequence> void m318i(@NonNull T t11) throws IOException {
        T t12 = t11;
        int length = t12.length();
        if (length <= 0 || '\n' == t12.charAt(length - 1)) {
            return;
        }
        AbstractC0076a.m269a(t11, '\n');
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a40.i$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f276a;

        static {
            int[] iArr = new int[Token.TokenType.values().length];
            f276a = iArr;
            try {
                iArr[Token.TokenType.StartTag.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f276a[Token.TokenType.EndTag.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f276a[Token.TokenType.Character.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @NonNull
    /* renamed from: h */
    public static C0084i m317h(@NonNull C0079d c0079d) {
        return new C0084i(c0079d, AbstractC0090o.m349b());
    }

    @NonNull
    /* renamed from: k */
    public static Map<String, String> m319k(@NonNull Token.C34224g c34224g) {
        C3119b c3119b = c34224g.f129743j;
        int size = c3119b.size();
        if (size <= 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(size);
        Iterator<C3118a> it = c3119b.iterator();
        while (it.hasNext()) {
            C3118a next = it.next();
            map.put(next.getKey().toLowerCase(Locale.US), next.getValue());
        }
        return Collections.unmodifiableMap(map);
    }

    /* renamed from: n */
    public static boolean m320n(@NonNull String str) {
        return f267i.contains(str);
    }

    /* renamed from: o */
    public static <T extends Appendable & CharSequence> boolean m321o(@NonNull T t11, @NonNull AbstractC0082g abstractC0082g) {
        return abstractC0082g.f260c == t11.length();
    }

    /* renamed from: p */
    public static boolean m322p(@NonNull String str) {
        return f265g.contains(str);
    }

    /* renamed from: q */
    public static boolean m323q(@NonNull String str) {
        return f266h.contains(str);
    }

    @Override // a40.AbstractC0083h
    /* renamed from: a */
    public void mo311a(int i11, @NonNull AbstractC0083h.a<InterfaceC0081f.a> aVar) {
        AbstractC0082g.a aVar2 = this.f273d;
        while (true) {
            AbstractC0082g.a aVar3 = aVar2.f263f;
            if (aVar3 == null) {
                break;
            } else {
                aVar2 = aVar3;
            }
        }
        if (i11 > -1) {
            aVar2.mo308h(i11);
        }
        List<InterfaceC0081f.a> listMo305b = aVar2.mo305b();
        if (listMo305b.size() > 0) {
            aVar.mo315a(listMo305b);
        } else {
            aVar.mo315a(Collections.EMPTY_LIST);
        }
        this.f273d = AbstractC0082g.a.m310j();
    }

    @Override // a40.AbstractC0083h
    /* renamed from: b */
    public void mo312b(int i11, @NonNull AbstractC0083h.a<InterfaceC0081f.b> aVar) {
        if (this.f272c.size() <= 0) {
            aVar.mo315a(Collections.EMPTY_LIST);
            return;
        }
        if (i11 > -1) {
            Iterator<AbstractC0082g.b> it = this.f272c.iterator();
            while (it.hasNext()) {
                it.next().mo308h(i11);
            }
        }
        aVar.mo315a(Collections.unmodifiableList(this.f272c));
        this.f272c.clear();
    }

    @Override // a40.AbstractC0083h
    /* renamed from: c */
    public <T extends Appendable & CharSequence> void mo313c(@NonNull T t11, @NonNull String str) throws IOException {
        C34295c c34295c = new C34295c(new C34293a(str), ParseErrorList.noTracking());
        while (true) {
            Token tokenM137713w = c34295c.m137713w();
            Token.TokenType tokenType = tokenM137713w.f129726a;
            if (Token.TokenType.EOF == tokenType) {
                return;
            }
            int i11 = a.f276a[tokenType.ordinal()];
            if (i11 == 1) {
                Token.C34224g c34224g = (Token.C34224g) tokenM137713w;
                if (m322p(c34224g.f129736c)) {
                    m333v(t11, c34224g);
                } else {
                    m330s(t11, c34224g);
                }
            } else if (i11 == 2) {
                Token.C34223f c34223f = (Token.C34223f) tokenM137713w;
                if (m322p(c34223f.f129736c)) {
                    m332u(t11, c34223f);
                } else {
                    m329r(t11, c34223f);
                }
            } else if (i11 == 3) {
                m331t(t11, (Token.C34219b) tokenM137713w);
            }
            tokenM137713w.mo137625a();
        }
    }

    @Override // a40.AbstractC0083h
    /* renamed from: d */
    public void mo314d() {
        this.f272c.clear();
        this.f273d = AbstractC0082g.a.m310j();
    }

    /* renamed from: e */
    public void m324e(@NonNull AbstractC0082g.a aVar, @NonNull AbstractC0082g.a aVar2) {
        List arrayList = aVar.f264g;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            aVar.f264g = arrayList;
        }
        arrayList.add(aVar2);
    }

    /* renamed from: f */
    public <T extends Appendable & CharSequence> void m325f(@NonNull T t11, @NonNull AbstractC0082g abstractC0082g) throws IOException {
        String strM284b = this.f270a.m284b(abstractC0082g);
        if (strM284b != null) {
            AbstractC0076a.m270b(t11, strM284b);
        }
    }

    /* renamed from: j */
    public <T extends Appendable & CharSequence> void m326j(@NonNull T t11) throws IOException {
        if (this.f275f) {
            m318i(t11);
            this.f275f = false;
        }
    }

    @Nullable
    /* renamed from: l */
    public AbstractC0082g.a m327l(@NonNull String str) {
        AbstractC0082g.a aVar = this.f273d;
        while (aVar != null && !str.equals(aVar.f259b) && !aVar.isClosed()) {
            aVar = aVar.f263f;
        }
        return aVar;
    }

    @Nullable
    /* renamed from: m */
    public AbstractC0082g.b m328m(@NonNull String str) {
        int size = this.f272c.size();
        while (true) {
            size--;
            if (size <= -1) {
                return null;
            }
            AbstractC0082g.b bVar = this.f272c.get(size);
            if (str.equals(bVar.f259b) && bVar.f262e < 0) {
                return bVar;
            }
        }
    }

    /* renamed from: r */
    public <T extends Appendable & CharSequence> void m329r(@NonNull T t11, @NonNull Token.C34223f c34223f) throws IOException {
        String str = c34223f.f129736c;
        AbstractC0082g.a aVarM327l = m327l(str);
        if (aVarM327l != null) {
            if (C40111a.f146203m.equals(str)) {
                this.f274e = false;
            }
            if (m321o(t11, aVarM327l)) {
                m325f(t11, aVarM327l);
            }
            aVarM327l.mo308h(t11.length());
            if (!aVarM327l.isEmpty()) {
                this.f275f = m320n(aVarM327l.f259b);
            }
            if ("p".equals(str)) {
                AbstractC0076a.m269a(t11, '\n');
            }
            this.f273d = aVarM327l.f263f;
        }
    }

    /* renamed from: s */
    public <T extends Appendable & CharSequence> void m330s(@NonNull T t11, @NonNull Token.C34224g c34224g) throws IOException {
        String str = c34224g.f129736c;
        if ("p".equals(this.f273d.f259b)) {
            this.f273d.mo308h(t11.length());
            AbstractC0076a.m269a(t11, '\n');
            this.f273d = this.f273d.f263f;
        } else if ("li".equals(str) && "li".equals(this.f273d.f259b)) {
            this.f273d.mo308h(t11.length());
            this.f273d = this.f273d.f263f;
        }
        if (m320n(str)) {
            this.f274e = C40111a.f146203m.equals(str);
            m318i(t11);
        } else {
            m326j(t11);
        }
        T t12 = t11;
        AbstractC0082g.a aVarM309i = AbstractC0082g.a.m309i(str, t12.length(), m319k(c34224g), this.f273d);
        boolean z11 = m323q(str) || c34224g.f129742i;
        if (z11) {
            String strM284b = this.f270a.m284b(aVarM309i);
            if (strM284b != null && strM284b.length() > 0) {
                AbstractC0076a.m270b(t11, strM284b);
            }
            aVarM309i.mo308h(t12.length());
        }
        m324e(aVarM309i.f263f, aVarM309i);
        if (z11) {
            return;
        }
        this.f273d = aVarM309i;
    }

    /* renamed from: t */
    public <T extends Appendable & CharSequence> void m331t(@NonNull T t11, @NonNull Token.C34219b c34219b) throws IOException {
        if (this.f274e) {
            AbstractC0076a.m270b(t11, c34219b.m137627d());
        } else {
            m326j(t11);
            this.f271b.mo350a(t11, c34219b.m137627d());
        }
    }

    /* renamed from: u */
    public <T extends Appendable & CharSequence> void m332u(@NonNull T t11, @NonNull Token.C34223f c34223f) throws IOException {
        AbstractC0082g.b bVarM328m = m328m(c34223f.f129736c);
        if (bVarM328m != null) {
            if (m321o(t11, bVarM328m)) {
                m325f(t11, bVarM328m);
            }
            bVarM328m.mo308h(t11.length());
        }
    }

    /* renamed from: v */
    public <T extends Appendable & CharSequence> void m333v(@NonNull T t11, @NonNull Token.C34224g c34224g) throws IOException {
        String str = c34224g.f129736c;
        T t12 = t11;
        AbstractC0082g.b bVar = new AbstractC0082g.b(str, t12.length(), m319k(c34224g));
        m326j(t11);
        if (m323q(str) || c34224g.f129742i) {
            String strM284b = this.f270a.m284b(bVar);
            if (strM284b != null && strM284b.length() > 0) {
                AbstractC0076a.m270b(t11, strM284b);
            }
            bVar.mo308h(t12.length());
        }
        this.f272c.add(bVar);
    }

    public C0084i(@NonNull C0079d c0079d, @NonNull AbstractC0090o abstractC0090o) {
        this.f270a = c0079d;
        this.f271b = abstractC0090o;
    }

    @NonNull
    /* renamed from: g */
    public static C0084i m316g() {
        return m317h(C0079d.m283a());
    }
}
