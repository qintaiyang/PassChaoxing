package com.panoramagl.interpreters;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLITokenInfo {
    boolean addValue(Object obj);

    boolean getBoolean(int i11);

    double getDouble(int i11);

    float getFloat(int i11);

    int getInt(int i11);

    String getName();

    String getString(int i11);

    PLITokenInfo getTokenInfo(int i11);

    Object getValue(int i11);

    List<Object> getValues();

    boolean hasValue(int i11);

    boolean insertValue(Object obj, int i11);

    boolean removeAllValues();

    boolean removeValue(Object obj);

    Object removeValueAtIndex(int i11);

    void setName(String str);

    void setValues(List<Object> list);

    int valuesLength();
}
