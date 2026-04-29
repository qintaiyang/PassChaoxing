package androidx.test.internal.events.client;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import org.junit.runner.Description;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class JUnitDescriptionParser {
    public static List<Description> getAllTestCaseDescriptions(Description origin) {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(origin);
        while (!arrayDeque.isEmpty()) {
            Description description = (Description) arrayDeque.pop();
            arrayDeque.addAll(description.getChildren());
            if (description.isTest()) {
                arrayList.add(description);
            }
        }
        return arrayList;
    }

    private JUnitDescriptionParser() {
    }
}
