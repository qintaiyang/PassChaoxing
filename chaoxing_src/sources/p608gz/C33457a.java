package p608gz;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import com.liulishuo.okdownload.core.download.RunnableC28840f;
import java.io.IOException;
import p590fz.InterfaceC33193c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33457a implements InterfaceC33193c.a {
    @Override // p590fz.InterfaceC33193c.a
    @NonNull
    /* renamed from: b */
    public InterfaceC28831a.a mo134825b(RunnableC28840f runnableC28840f) throws IOException {
        C28856i.m115325l().m115331f().m115212g(runnableC28840f.getTask());
        C28856i.m115325l().m115331f().m115211f();
        return runnableC28840f.getConnectionOrCreate().execute();
    }
}
