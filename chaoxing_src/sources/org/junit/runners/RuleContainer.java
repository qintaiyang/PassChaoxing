package org.junit.runners;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import org.junit.rules.MethodRule;
import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.Statement;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class RuleContainer {
    static final Comparator<RuleEntry> ENTRY_COMPARATOR = new Comparator<RuleEntry>() { // from class: org.junit.runners.RuleContainer.1
        private int compareInt(int i11, int i12) {
            if (i11 < i12) {
                return 1;
            }
            return i11 == i12 ? 0 : -1;
        }

        @Override // java.util.Comparator
        public int compare(RuleEntry ruleEntry, RuleEntry ruleEntry2) {
            int iCompareInt = compareInt(ruleEntry.order, ruleEntry2.order);
            return iCompareInt != 0 ? iCompareInt : ruleEntry.type - ruleEntry2.type;
        }
    };
    private final IdentityHashMap<Object, Integer> orderValues = new IdentityHashMap<>();
    private final List<TestRule> testRules = new ArrayList();
    private final List<MethodRule> methodRules = new ArrayList();

    public void add(MethodRule methodRule) {
        this.methodRules.add(methodRule);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RuleEntry {
        static final int TYPE_METHOD_RULE = 0;
        static final int TYPE_TEST_RULE = 1;
        final int order;
        final Object rule;
        final int type;

        public RuleEntry(Object obj, int i11, Integer num) {
            int iIntValue;
            this.rule = obj;
            this.type = i11;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            this.order = iIntValue;
        }
    }

    private List<RuleEntry> getSortedEntries() {
        ArrayList arrayList = new ArrayList(this.methodRules.size() + this.testRules.size());
        for (MethodRule methodRule : this.methodRules) {
            arrayList.add(new RuleEntry(methodRule, 0, this.orderValues.get(methodRule)));
        }
        for (TestRule testRule : this.testRules) {
            arrayList.add(new RuleEntry(testRule, 1, this.orderValues.get(testRule)));
        }
        Collections.sort(arrayList, ENTRY_COMPARATOR);
        return arrayList;
    }

    public void add(TestRule testRule) {
        this.testRules.add(testRule);
    }

    public Statement apply(FrameworkMethod frameworkMethod, Description description, Object obj, Statement statement) {
        if (this.methodRules.isEmpty() && this.testRules.isEmpty()) {
            return statement;
        }
        for (RuleEntry ruleEntry : getSortedEntries()) {
            statement = ruleEntry.type == 1 ? ((TestRule) ruleEntry.rule).apply(statement, description) : ((MethodRule) ruleEntry.rule).apply(statement, frameworkMethod, obj);
        }
        return statement;
    }

    public List<Object> getSortedRules() {
        ArrayList arrayList = new ArrayList();
        Iterator<RuleEntry> it = getSortedEntries().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().rule);
        }
        return arrayList;
    }

    public void setOrder(Object obj, int i11) {
        this.orderValues.put(obj, Integer.valueOf(i11));
    }
}
