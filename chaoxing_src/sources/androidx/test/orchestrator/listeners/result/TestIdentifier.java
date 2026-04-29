package androidx.test.orchestrator.listeners.result;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class TestIdentifier {
    private final String className;
    private final String testName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TestIdentifier testIdentifier = (TestIdentifier) obj;
        String str = this.className;
        if (str == null) {
            if (testIdentifier.className != null) {
                return false;
            }
        } else if (!str.equals(testIdentifier.className)) {
            return false;
        }
        String str2 = this.testName;
        if (str2 == null) {
            if (testIdentifier.testName != null) {
                return false;
            }
        } else if (!str2.equals(testIdentifier.testName)) {
            return false;
        }
        return true;
    }

    public String getClassName() {
        return this.className;
    }

    public String getTestName() {
        return this.testName;
    }

    public int hashCode() {
        String str = this.className;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.testName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public TestIdentifier(String className, String testName) {
        if (className != null && testName != null) {
            this.className = className;
            this.testName = testName;
            return;
        }
        throw new IllegalArgumentException("className and testName must be non-null");
    }

    public String toString() {
        return String.format("%s#%s", getClassName(), getTestName());
    }
}
