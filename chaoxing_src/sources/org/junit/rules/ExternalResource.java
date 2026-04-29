package org.junit.rules;

import java.util.ArrayList;
import org.junit.runner.Description;
import org.junit.runners.model.MultipleFailureException;
import org.junit.runners.model.Statement;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class ExternalResource implements TestRule {
    private Statement statement(final Statement statement) {
        return new Statement() { // from class: org.junit.rules.ExternalResource.1
            @Override // org.junit.runners.model.Statement
            public void evaluate() throws Exception {
                ExternalResource externalResource;
                ExternalResource.this.before();
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        statement.evaluate();
                        externalResource = ExternalResource.this;
                    } catch (Throwable th2) {
                        try {
                            arrayList.add(th2);
                            externalResource = ExternalResource.this;
                        } catch (Throwable th3) {
                            try {
                                ExternalResource.this.after();
                            } catch (Throwable th4) {
                                arrayList.add(th4);
                            }
                            throw th3;
                        }
                    }
                    externalResource.after();
                } catch (Throwable th5) {
                    arrayList.add(th5);
                }
                MultipleFailureException.assertEmpty(arrayList);
            }
        };
    }

    @Override // org.junit.rules.TestRule
    public Statement apply(Statement statement, Description description) {
        return statement(statement);
    }

    public void after() {
    }

    public void before() throws Throwable {
    }
}
