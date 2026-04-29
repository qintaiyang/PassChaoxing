package junit.framework;

import java.util.Iterator;
import java.util.List;
import org.junit.Ignore;
import org.junit.runner.Describable;
import org.junit.runner.Description;
import org.junit.runner.Request;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.Filterable;
import org.junit.runner.manipulation.InvalidOrderingException;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.manipulation.Orderable;
import org.junit.runner.manipulation.Orderer;
import org.junit.runner.manipulation.Sorter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: junit.framework.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35213c implements InterfaceC35216f, Filterable, Orderable, Describable {

    /* renamed from: a */
    public final Class<?> f133052a;

    /* renamed from: b */
    public final Runner f133053b;

    /* renamed from: c */
    public final JUnit4TestAdapterCache f133054c;

    public C35213c(Class<?> cls) {
        this(cls, JUnit4TestAdapterCache.getDefault());
    }

    public C35213c(Class<?> cls, JUnit4TestAdapterCache jUnit4TestAdapterCache) {
        this.f133054c = jUnit4TestAdapterCache;
        this.f133052a = cls;
        this.f133053b = Request.classWithoutSuiteMethod(cls).getRunner();
    }

    /* renamed from: a */
    public Class<?> m140089a() {
        return this.f133052a;
    }

    /* renamed from: b */
    public List<InterfaceC35216f> m140090b() {
        return this.f133054c.asTestList(getDescription());
    }

    /* renamed from: c */
    public final boolean m140091c(Description description) {
        return description.getAnnotation(Ignore.class) != null;
    }

    @Override // junit.framework.InterfaceC35216f
    public int countTestCases() {
        return this.f133053b.testCount();
    }

    @Override // org.junit.runner.manipulation.Filterable
    public void filter(Filter filter) throws NoTestsRemainException {
        filter.apply(this.f133053b);
    }

    @Override // org.junit.runner.Describable
    public Description getDescription() {
        return m140092d(this.f133053b.getDescription());
    }

    @Override // org.junit.runner.manipulation.Orderable
    public void order(Orderer orderer) throws InvalidOrderingException {
        orderer.apply(this.f133053b);
    }

    @Override // junit.framework.InterfaceC35216f
    public void run(C35220j c35220j) {
        this.f133053b.run(this.f133054c.getNotifier(c35220j, this));
    }

    @Override // org.junit.runner.manipulation.Sortable
    public void sort(Sorter sorter) {
        sorter.apply(this.f133053b);
    }

    public String toString() {
        return this.f133052a.getName();
    }

    /* renamed from: d */
    public final Description m140092d(Description description) {
        if (m140091c(description)) {
            return Description.EMPTY;
        }
        Description descriptionChildlessCopy = description.childlessCopy();
        Iterator<Description> it = description.getChildren().iterator();
        while (it.hasNext()) {
            Description descriptionM140092d = m140092d(it.next());
            if (!descriptionM140092d.isEmpty()) {
                descriptionChildlessCopy.addChild(descriptionM140092d);
            }
        }
        return descriptionChildlessCopy;
    }
}
