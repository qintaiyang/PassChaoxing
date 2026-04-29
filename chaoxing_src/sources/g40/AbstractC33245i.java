package g40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.regex.Pattern;
import org.commonmark.internal.Bracket;
import org.commonmark.internal.Delimiter;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC33245i {

    /* renamed from: a */
    public InterfaceC33247k f127665a;

    /* renamed from: b */
    public Node f127666b;

    /* renamed from: c */
    public String f127667c;

    /* renamed from: d */
    public int f127668d;

    /* renamed from: e */
    public boolean f127669e;

    /* renamed from: f */
    public boolean f127670f;

    @Nullable
    /* renamed from: e */
    public abstract Node mo134917e();

    /* renamed from: o */
    public abstract char mo134918o();

    /* renamed from: a */
    public void m134923a(Bracket bracket) {
        this.f127665a.mo134951d(bracket);
    }

    /* renamed from: b */
    public Bracket m134924b() {
        return this.f127665a.mo134952e();
    }

    /* renamed from: c */
    public Delimiter m134925c() {
        return this.f127665a.mo134957j();
    }

    @Nullable
    /* renamed from: d */
    public String m134926d(@NonNull Pattern pattern) {
        this.f127665a.setIndex(this.f127668d);
        String strMo134949b = this.f127665a.mo134949b(pattern);
        this.f127668d = this.f127665a.index();
        return strMo134949b;
    }

    @Nullable
    /* renamed from: f */
    public Node m134927f(@NonNull InterfaceC33247k interfaceC33247k) {
        this.f127665a = interfaceC33247k;
        this.f127666b = interfaceC33247k.block();
        this.f127667c = interfaceC33247k.mo134955h();
        this.f127668d = interfaceC33247k.index();
        Node nodeMo134917e = mo134917e();
        interfaceC33247k.setIndex(this.f127668d);
        return nodeMo134917e;
    }

    @Nullable
    /* renamed from: g */
    public String m134928g() {
        this.f127665a.setIndex(this.f127668d);
        String strMo134954g = this.f127665a.mo134954g();
        this.f127668d = this.f127665a.index();
        return strMo134954g;
    }

    /* renamed from: h */
    public int m134929h() {
        this.f127665a.setIndex(this.f127668d);
        int iMo134956i = this.f127665a.mo134956i();
        this.f127668d = this.f127665a.index();
        return iMo134956i;
    }

    @Nullable
    /* renamed from: i */
    public String m134930i() {
        this.f127665a.setIndex(this.f127668d);
        String strMo134953f = this.f127665a.mo134953f();
        this.f127668d = this.f127665a.index();
        return strMo134953f;
    }

    /* renamed from: j */
    public char m134931j() {
        this.f127665a.setIndex(this.f127668d);
        return this.f127665a.peek();
    }

    /* renamed from: k */
    public void m134932k(Delimiter delimiter) {
        this.f127665a.setIndex(this.f127668d);
        this.f127665a.mo134948a(delimiter);
        this.f127668d = this.f127665a.index();
    }

    /* renamed from: l */
    public void m134933l() {
        this.f127665a.mo134958k();
    }

    /* renamed from: m */
    public void m134934m(boolean z11) {
        this.f127670f = z11;
    }

    /* renamed from: n */
    public void m134935n(boolean z11) {
        this.f127669e = z11;
    }

    /* renamed from: p */
    public void m134936p() {
        this.f127665a.setIndex(this.f127668d);
        this.f127665a.mo134950c();
        this.f127668d = this.f127665a.index();
    }

    @NonNull
    /* renamed from: q */
    public Text m134937q(@NonNull String str) {
        return this.f127665a.text(str);
    }

    @NonNull
    /* renamed from: r */
    public Text m134938r(@NonNull String str, int i11, int i12) {
        return this.f127665a.mo134959l(str, i11, i12);
    }
}
