package d90;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d90.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC5735a0<E> extends AbstractC5744f<E> {

    /* renamed from: x */
    public static final Integer f17797x = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* renamed from: w */
    public final int f17798w;

    public AbstractC5735a0(int i9) {
        super(i9);
        this.f17798w = Math.min(i9 / 4, f17797x.intValue());
    }
}
