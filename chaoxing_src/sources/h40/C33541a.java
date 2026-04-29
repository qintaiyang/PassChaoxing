package h40;

import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.AbstractC34190a;
import io.noties.markwon.InterfaceC34296i;
import io.noties.markwon.core.C34195a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33541a extends AbstractC34190a {

    /* renamed from: a */
    @Nullable
    public final MovementMethod f128364a;

    @NonNull
    /* renamed from: m */
    public static C33541a m135768m(@NonNull MovementMethod movementMethod) {
        return new C33541a(movementMethod);
    }

    @NonNull
    /* renamed from: o */
    public static C33541a m135770o() {
        return new C33541a(null);
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: a */
    public void mo135771a(@NonNull InterfaceC34296i.b bVar) {
        ((C34195a) bVar.mo137716a(C34195a.class)).m137452y(true);
    }

    public C33541a(@Nullable MovementMethod movementMethod) {
        this.f128364a = movementMethod;
    }

    @NonNull
    @Deprecated
    /* renamed from: l */
    public static C33541a m135767l() {
        return m135768m(LinkMovementMethod.getInstance());
    }

    @NonNull
    /* renamed from: n */
    public static C33541a m135769n() {
        return m135768m(LinkMovementMethod.getInstance());
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: k */
    public void mo135772k(@NonNull TextView textView, @NonNull Spanned spanned) {
        MovementMethod movementMethod = textView.getMovementMethod();
        MovementMethod movementMethod2 = this.f128364a;
        if (movementMethod != movementMethod2) {
            textView.setMovementMethod(movementMethod2);
        }
    }
}
