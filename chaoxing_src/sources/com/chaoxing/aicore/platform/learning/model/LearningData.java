package com.chaoxing.aicore.platform.learning.model;

import java.io.Serializable;
import java.util.List;
import p1101xw.InterfaceC41491c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningData implements Serializable {
    public List<LearningClazz> clazzList;
    public List<DataSource> dataSource;
    public List<LearningDislike> dislikelist;
    public int mode;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DataSource implements Serializable {

        @InterfaceC41491c("common-question")
        public List<LearningSource> commonQuestions;
        public int dataversion;
        public String description;
        public List<LearningSource> learningDataSource;
        public List<LearningSource> specialDataDataSource;
    }
}
