package ie;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ie.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33968n {
    /* renamed from: a */
    public static <E> E m137220a(E defaultValue, InterfaceC33966l<E> block) {
        if (block != null) {
            try {
                return block.run();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return defaultValue;
    }

    /* renamed from: b */
    public static void m137221b(InterfaceC33958d block) {
        if (block != null) {
            try {
                block.run();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
