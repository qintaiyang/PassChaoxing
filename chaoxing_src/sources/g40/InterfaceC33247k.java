package g40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.regex.Pattern;
import org.commonmark.internal.Bracket;
import org.commonmark.internal.Delimiter;
import org.commonmark.node.LinkReferenceDefinition;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC33247k {
    /* renamed from: a */
    void mo134948a(Delimiter delimiter);

    @Nullable
    /* renamed from: b */
    String mo134949b(@NonNull Pattern pattern);

    @NonNull
    Node block();

    /* renamed from: c */
    void mo134950c();

    /* renamed from: d */
    void mo134951d(Bracket bracket);

    /* renamed from: e */
    Bracket mo134952e();

    @Nullable
    /* renamed from: f */
    String mo134953f();

    @Nullable
    /* renamed from: g */
    String mo134954g();

    @Nullable
    LinkReferenceDefinition getLinkReferenceDefinition(String str);

    @NonNull
    /* renamed from: h */
    String mo134955h();

    /* renamed from: i */
    int mo134956i();

    int index();

    /* renamed from: j */
    Delimiter mo134957j();

    /* renamed from: k */
    void mo134958k();

    @NonNull
    /* renamed from: l */
    Text mo134959l(@NonNull String str, int i11, int i12);

    char peek();

    void setIndex(int i11);

    @NonNull
    Text text(@NonNull String str);
}
