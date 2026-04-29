package e40;

import a40.AbstractC0077b;
import a40.InterfaceC0081f;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.tencent.open.SocialConstants;
import io.noties.markwon.C34216g;
import io.noties.markwon.InterfaceC34191a0;
import io.noties.markwon.InterfaceC34326x;
import io.noties.markwon.image.AbstractC34303g;
import io.noties.markwon.image.C34304h;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import org.commonmark.node.Image;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e40.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32716d extends AbstractC32720h {

    /* renamed from: a */
    public final a f126299a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e40.d$a */
    public interface a {
        @Nullable
        /* renamed from: a */
        C34304h mo133093a(@NonNull Map<String, String> map);
    }

    @NonNull
    /* renamed from: e */
    public static C32716d m133092e() {
        return new C32716d(new C32717e(AbstractC0077b.m272a()));
    }

    @Override // e40.AbstractC32720h, a40.AbstractC0088m
    @NonNull
    /* renamed from: b */
    public Collection<String> mo346b() {
        return Collections.singleton(SocialConstants.PARAM_IMG_URL);
    }

    public C32716d(@NonNull a aVar) {
        this.f126299a = aVar;
    }

    @Override // e40.AbstractC32720h
    @Nullable
    /* renamed from: d */
    public Object mo133091d(@NonNull C34216g c34216g, @NonNull InterfaceC34326x interfaceC34326x, @NonNull InterfaceC0081f interfaceC0081f) {
        InterfaceC34191a0 interfaceC34191a0Mo137761b;
        String str = interfaceC0081f.mo302c().get(MapBundleKey.MapObjKey.OBJ_SRC);
        if (TextUtils.isEmpty(str) || (interfaceC34191a0Mo137761b = c34216g.m137607f().mo137761b(Image.class)) == null) {
            return null;
        }
        String strMo134002b = c34216g.m137604c().mo134002b(str);
        C34304h c34304hMo133093a = this.f126299a.mo133093a(interfaceC0081f.mo302c());
        AbstractC34303g.f129803a.m137813h(interfaceC34326x, strMo134002b);
        AbstractC34303g.f129805c.m137813h(interfaceC34326x, c34304hMo133093a);
        AbstractC34303g.f129804b.m137813h(interfaceC34326x, Boolean.FALSE);
        return interfaceC34191a0Mo137761b.mo137403a(c34216g, interfaceC34326x);
    }
}
