package d90;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d90.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC32470a0<E> extends AbstractC32479f<E> {

    /* renamed from: x */
    public static final Integer f125572x = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* renamed from: w */
    public final int f125573w;

    public AbstractC32470a0(int i11) {
        super(i11);
        this.f125573w = Math.min(i11 / 4, f125572x.intValue());
    }
}
