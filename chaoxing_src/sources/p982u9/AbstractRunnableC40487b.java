package p982u9;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: u9.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractRunnableC40487b implements Runnable {
    public final String guide;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public AbstractRunnableC40487b(String guide) {
        this.guide = guide;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return Objects.equals(this.guide, ((AbstractRunnableC40487b) o11).guide);
    }

    public int hashCode() {
        return Objects.hash(this.guide);
    }
}
