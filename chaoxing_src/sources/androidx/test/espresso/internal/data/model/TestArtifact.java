package androidx.test.espresso.internal.data.model;

import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TestArtifact {
    private final String contentType;
    private final String filepath;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TestArtifact)) {
            return false;
        }
        TestArtifact testArtifact = (TestArtifact) obj;
        return C35645f0.m144267g(this.filepath, testArtifact.filepath) && C35645f0.m144267g(this.contentType, testArtifact.contentType);
    }

    public TestArtifact(String filepath, String contentType) {
        C35645f0.m144276p(filepath, "filepath");
        C35645f0.m144276p(contentType, "contentType");
        this.filepath = filepath;
        this.contentType = contentType;
    }

    public static /* synthetic */ TestArtifact copy$default(TestArtifact testArtifact, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = testArtifact.filepath;
        }
        if ((i11 & 2) != 0) {
            str2 = testArtifact.contentType;
        }
        return testArtifact.copy(str, str2);
    }

    public final String component1() {
        return this.filepath;
    }

    public final String component2() {
        return this.contentType;
    }

    public final TestArtifact copy(String filepath, String contentType) {
        C35645f0.m144276p(filepath, "filepath");
        C35645f0.m144276p(contentType, "contentType");
        return new TestArtifact(filepath, contentType);
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getFilepath() {
        return this.filepath;
    }

    public int hashCode() {
        return (this.filepath.hashCode() * 31) + this.contentType.hashCode();
    }

    public String toString() {
        return "TestArtifact(filepath=" + this.filepath + ", contentType=" + this.contentType + ")";
    }
}
