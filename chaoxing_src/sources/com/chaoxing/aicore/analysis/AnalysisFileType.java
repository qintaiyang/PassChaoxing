package com.chaoxing.aicore.analysis;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum AnalysisFileType {
    image,
    file,
    cloud_file;

    public boolean same(AnalysisFileType type) {
        if (type == this) {
            return true;
        }
        AnalysisFileType analysisFileType = file;
        return type == analysisFileType ? this == cloud_file : type == cloud_file && this == analysisFileType;
    }

    public static AnalysisFileType value(int index) {
        AnalysisFileType[] analysisFileTypeArrValues = values();
        if (index >= 0 && index < analysisFileTypeArrValues.length) {
            return analysisFileTypeArrValues[index];
        }
        return null;
    }
}
