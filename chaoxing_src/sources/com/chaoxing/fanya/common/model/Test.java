package com.chaoxing.fanya.common.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Test implements Serializable {
    public boolean isPass;
    public List<TestItem> list = new ArrayList();
    public String passCount;
    public String passScore;
    public String personRank;
    public String questionCount;
    public String rightCount;
    public TestStatus status;
    public String studentCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TestItem implements Serializable {
        public String description;

        /* renamed from: id */
        public String f23572id;
        public int indexOrder;
        public boolean isRight;
        public boolean isSave;
        public String name;
        public ArrayList<C7427a> optionList = new ArrayList<>();
        public Set<String> personOptionname = new HashSet();
        public TestItemType type;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.fanya.common.model.Test$TestItem$a */
        public static class C7427a {

            /* renamed from: a */
            public String f23573a;

            /* renamed from: b */
            public String f23574b;

            /* renamed from: c */
            public String f23575c;

            /* renamed from: d */
            public boolean f23576d;
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum TestItemType {
            TestItemTypeSingle("单选题"),
            TestItemTypeMultiple("多选题");

            private String _value;

            TestItemType(String value) {
                this._value = value;
            }

            public static TestItemType newInstance(String value) {
                for (TestItemType testItemType : values()) {
                    if (testItemType._value.equals(value)) {
                        return testItemType;
                    }
                }
                return null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TestStatus {
        TestStatusBegin("开始"),
        TestStatusSubmit("提交");

        private String _value;

        TestStatus(String value) {
            this._value = value;
        }

        public static TestStatus newInstance(String value) {
            for (TestStatus testStatus : values()) {
                if (testStatus._value.equals(value)) {
                    return testStatus;
                }
            }
            return null;
        }
    }
}
