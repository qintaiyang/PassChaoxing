package junit.framework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: junit.framework.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35220j {
    protected List<C35218h> fFailures = new ArrayList();
    protected List<C35218h> fErrors = new ArrayList();
    protected List<InterfaceC35219i> fListeners = new ArrayList();
    protected int fRunTests = 0;
    private boolean fStop = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: junit.framework.j$a */
    public class a implements InterfaceC35215e {

        /* renamed from: a */
        public final /* synthetic */ AbstractC35217g f133059a;

        public a(AbstractC35217g abstractC35217g) {
            this.f133059a = abstractC35217g;
        }

        @Override // junit.framework.InterfaceC35215e
        /* renamed from: a */
        public void mo140043a() throws Throwable {
            this.f133059a.m140134P();
        }
    }

    /* renamed from: a */
    public final synchronized List<InterfaceC35219i> m140144a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.fListeners);
        return arrayList;
    }

    public synchronized void addError(InterfaceC35216f interfaceC35216f, Throwable th2) {
        this.fErrors.add(new C35218h(interfaceC35216f, th2));
        Iterator<InterfaceC35219i> it = m140144a().iterator();
        while (it.hasNext()) {
            it.next().addError(interfaceC35216f, th2);
        }
    }

    public synchronized void addFailure(InterfaceC35216f interfaceC35216f, AssertionFailedError assertionFailedError) {
        this.fFailures.add(new C35218h(interfaceC35216f, assertionFailedError));
        Iterator<InterfaceC35219i> it = m140144a().iterator();
        while (it.hasNext()) {
            it.next().addFailure(interfaceC35216f, assertionFailedError);
        }
    }

    public synchronized void addListener(InterfaceC35219i interfaceC35219i) {
        this.fListeners.add(interfaceC35219i);
    }

    public synchronized int errorCount() {
        return this.fErrors.size();
    }

    public synchronized Enumeration<C35218h> errors() {
        return Collections.enumeration(this.fErrors);
    }

    public synchronized int failureCount() {
        return this.fFailures.size();
    }

    public synchronized Enumeration<C35218h> failures() {
        return Collections.enumeration(this.fFailures);
    }

    public synchronized void removeListener(InterfaceC35219i interfaceC35219i) {
        this.fListeners.remove(interfaceC35219i);
    }

    public synchronized int runCount() {
        return this.fRunTests;
    }

    public synchronized boolean shouldStop() {
        return this.fStop;
    }

    public synchronized void stop() {
        this.fStop = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean wasSuccessful() {
        boolean z11;
        if (failureCount() == 0) {
            z11 = errorCount() == 0;
        }
        return z11;
    }

    public void endTest(InterfaceC35216f interfaceC35216f) {
        Iterator<InterfaceC35219i> it = m140144a().iterator();
        while (it.hasNext()) {
            it.next().endTest(interfaceC35216f);
        }
    }

    public void run(AbstractC35217g abstractC35217g) {
        startTest(abstractC35217g);
        runProtected(abstractC35217g, new a(abstractC35217g));
        endTest(abstractC35217g);
    }

    public void runProtected(InterfaceC35216f interfaceC35216f, InterfaceC35215e interfaceC35215e) {
        try {
            interfaceC35215e.mo140043a();
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (AssertionFailedError e12) {
            addFailure(interfaceC35216f, e12);
        } catch (Throwable th2) {
            addError(interfaceC35216f, th2);
        }
    }

    public void startTest(InterfaceC35216f interfaceC35216f) {
        int iCountTestCases = interfaceC35216f.countTestCases();
        synchronized (this) {
            this.fRunTests += iCountTestCases;
        }
        Iterator<InterfaceC35219i> it = m140144a().iterator();
        while (it.hasNext()) {
            it.next().startTest(interfaceC35216f);
        }
    }
}
