package p584ft;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceRunnableC33151k extends Runnable {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ft.k$a */
    public static abstract class a implements InterfaceRunnableC33151k {
        @Override // p584ft.InterfaceRunnableC33151k
        public int getPriority() {
            return 5;
        }

        @Override // p584ft.InterfaceRunnableC33151k
        public boolean isDaemon() {
            return false;
        }
    }

    int getPriority();

    boolean isDaemon();
}
