package kotlinx.coroutines;

import j50.InterfaceC35063f;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.InterfaceC36762y0;
import kotlinx.coroutines.internal.C37069s0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37120q0 {

    /* renamed from: a */
    @NotNull
    public static final String f137318a = "kotlinx.coroutines.debug";

    /* renamed from: b */
    @NotNull
    public static final String f137319b = "kotlinx.coroutines.stacktrace.recovery";

    /* renamed from: c */
    @NotNull
    public static final String f137320c = "auto";

    /* renamed from: d */
    @NotNull
    public static final String f137321d = "on";

    /* renamed from: e */
    @NotNull
    public static final String f137322e = "off";

    /* renamed from: f */
    public static final boolean f137323f = false;

    /* renamed from: g */
    public static final boolean f137324g;

    /* renamed from: h */
    public static final boolean f137325h;

    /* renamed from: i */
    @NotNull
    public static final AtomicLong f137326i;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        if (r0.equals(kotlinx.coroutines.C37120q0.f137321d) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
    
        if (r0.equals("") != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        r0 = true;
     */
    static {
        boolean z11;
        String strM152568d = C37069s0.m152568d(f137318a);
        if (strM152568d == null) {
            z11 = false;
        } else {
            int iHashCode = strM152568d.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 3551) {
                    if (iHashCode == 109935) {
                    }
                }
                throw new IllegalStateException(("System property 'kotlinx.coroutines.debug' has unrecognized value '" + strM152568d + '\'').toString());
            }
        }
        f137324g = z11;
        f137325h = z11 && C37069s0.m152570f(f137319b, true);
        f137326i = new AtomicLong(0L);
    }

    /* renamed from: b */
    public static final boolean m152733b() {
        return f137323f;
    }

    @NotNull
    /* renamed from: c */
    public static final AtomicLong m152734c() {
        return f137326i;
    }

    /* renamed from: d */
    public static final boolean m152735d() {
        return f137324g;
    }

    /* renamed from: e */
    public static final boolean m152736e() {
        return f137325h;
    }

    /* renamed from: g */
    public static final void m152738g() {
        f137326i.set(0L);
    }

    @InterfaceC36762y0
    /* renamed from: f */
    public static /* synthetic */ void m152737f() {
    }

    @InterfaceC35063f
    /* renamed from: a */
    public static final void m152732a(InterfaceC39199a<Boolean> interfaceC39199a) {
    }
}
