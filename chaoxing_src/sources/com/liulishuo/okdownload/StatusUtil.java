package com.liulishuo.okdownload;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.dispatcher.C28834b;
import java.io.File;
import p559ez.C32918c;
import p559ez.InterfaceC32922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class StatusUtil {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        PENDING,
        RUNNING,
        COMPLETED,
        IDLE,
        UNKNOWN
    }

    @NonNull
    /* renamed from: a */
    public static C28854g m114976a(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        return new C28854g.a(str, str2, str3).m115306b();
    }

    @Nullable
    /* renamed from: b */
    public static C32918c m114977b(@NonNull C28854g c28854g) {
        InterfaceC32922g interfaceC32922gM115326a = C28856i.m115325l().m115326a();
        C32918c c32918c = interfaceC32922gM115326a.get(interfaceC32922gM115326a.mo115057k(c28854g));
        if (c32918c == null) {
            return null;
        }
        return c32918c.m133872b();
    }

    @Nullable
    /* renamed from: c */
    public static C32918c m114978c(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        return m114977b(m114976a(str, str2, str3));
    }

    /* renamed from: d */
    public static Status m114979d(@NonNull C28854g c28854g) {
        Status statusM114983h = m114983h(c28854g);
        Status status = Status.COMPLETED;
        if (statusM114983h == status) {
            return status;
        }
        C28834b c28834bM115330e = C28856i.m115325l().m115330e();
        if (c28834bM115330e.m115154y(c28854g)) {
            return Status.PENDING;
        }
        if (c28834bM115330e.m115155z(c28854g)) {
            return Status.RUNNING;
        }
        return statusM114983h;
    }

    /* renamed from: e */
    public static Status m114980e(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        return m114979d(m114976a(str, str2, str3));
    }

    /* renamed from: f */
    public static boolean m114981f(@NonNull C28854g c28854g) {
        if (m114983h(c28854g) == Status.COMPLETED) {
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m114982g(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        return m114981f(m114976a(str, str2, str3));
    }

    /* renamed from: h */
    public static Status m114983h(@NonNull C28854g c28854g) {
        InterfaceC32922g interfaceC32922gM115326a = C28856i.m115325l().m115326a();
        C32918c c32918c = interfaceC32922gM115326a.get(c28854g.mo115043c());
        String strMo115042b = c28854g.mo115042b();
        File fileMo115044d = c28854g.mo115044d();
        File fileM115298t = c28854g.m115298t();
        if (c32918c != null) {
            if (!c32918c.m133885o() && c32918c.m133882l() <= 0) {
                return Status.UNKNOWN;
            }
            if (fileM115298t != null && fileM115298t.equals(c32918c.m133878h()) && fileM115298t.exists() && c32918c.m133883m() == c32918c.m133882l()) {
                return Status.COMPLETED;
            }
            if (strMo115042b == null && c32918c.m133878h() != null && c32918c.m133878h().exists()) {
                return Status.IDLE;
            }
            if (fileM115298t != null && fileM115298t.equals(c32918c.m133878h()) && fileM115298t.exists()) {
                return Status.IDLE;
            }
        } else if (!interfaceC32922gM115326a.mo115053g() && !interfaceC32922gM115326a.mo115056j(c28854g.mo115043c())) {
            if (fileM115298t != null && fileM115298t.exists()) {
                return Status.COMPLETED;
            }
            String strMo115050d = interfaceC32922gM115326a.mo115050d(c28854g.mo115046h());
            if (strMo115050d != null && new File(fileMo115044d, strMo115050d).exists()) {
                return Status.COMPLETED;
            }
        } else {
            return Status.UNKNOWN;
        }
        return Status.UNKNOWN;
    }

    /* renamed from: i */
    public static boolean m114984i(@NonNull C28854g c28854g) {
        if (C28856i.m115325l().m115330e().m115143n(c28854g) != null) {
            return true;
        }
        return false;
    }
}
