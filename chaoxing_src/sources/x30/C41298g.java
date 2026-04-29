package x30;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.utils.C3734b;
import io.noties.markwon.C34216g;
import io.noties.markwon.InterfaceC34191a0;
import io.noties.markwon.InterfaceC34326x;
import io.noties.markwon.core.CoreProps;
import kotlin.text.C36700v0;
import y30.C41525b;
import y30.C41533j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x30.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41298g implements InterfaceC34191a0 {
    @Override // io.noties.markwon.InterfaceC34191a0
    @Nullable
    /* renamed from: a */
    public Object mo137403a(@NonNull C34216g c34216g, @NonNull InterfaceC34326x interfaceC34326x) {
        if (CoreProps.ListItemType.BULLET == CoreProps.f129592a.m137812g(interfaceC34326x)) {
            return new C41525b(c34216g.m137609h(), CoreProps.f129593b.m137812g(interfaceC34326x).intValue());
        }
        return new C41533j(c34216g.m137609h(), String.valueOf(CoreProps.f129594c.m137812g(interfaceC34326x)) + C3734b.f7400h + C36700v0.f136563g);
    }
}
