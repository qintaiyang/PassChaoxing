package com.panoramagl.interpreters;

import com.panoramagl.PLObjectBase;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLTokenInfo extends PLObjectBase implements PLITokenInfo {
    private String mName;
    private List<Object> mValues;

    public PLTokenInfo() {
    }

    public void finalize() throws Throwable {
        this.mName = null;
        this.mValues = null;
        super.finalize();
    }

    @Override // com.panoramagl.PLObjectBase
    public void initializeValues() {
        this.mName = null;
        this.mValues = new ArrayList(5);
    }

    public PLTokenInfo(String str) {
        this.mName = str;
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public boolean addValue(Object obj) {
        if (obj == null) {
            return false;
        }
        this.mValues.add(obj);
        return true;
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public boolean getBoolean(int i11) {
        return Boolean.parseBoolean(this.mValues.get(i11).toString());
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public double getDouble(int i11) {
        return Double.parseDouble(this.mValues.get(i11).toString());
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public float getFloat(int i11) {
        return Float.parseFloat(this.mValues.get(i11).toString());
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public int getInt(int i11) {
        return Integer.parseInt(this.mValues.get(i11).toString());
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public String getName() {
        return this.mName;
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public String getString(int i11) {
        return this.mValues.get(i11).toString();
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public PLITokenInfo getTokenInfo(int i11) {
        return (PLITokenInfo) this.mValues.get(i11);
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public Object getValue(int i11) {
        return this.mValues.get(i11);
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public List<Object> getValues() {
        return this.mValues;
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public boolean hasValue(int i11) {
        return i11 >= 0 && i11 < this.mValues.size();
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public boolean insertValue(Object obj, int i11) {
        if (obj == null || i11 < 0 || i11 > this.mValues.size()) {
            return false;
        }
        this.mValues.add(i11, obj);
        return true;
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public boolean removeAllValues() {
        if (this.mValues.size() <= 0) {
            return false;
        }
        this.mValues.clear();
        return true;
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public boolean removeValue(Object obj) {
        if (obj == null || !this.mValues.contains(obj)) {
            return false;
        }
        this.mValues.remove(obj);
        return true;
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public Object removeValueAtIndex(int i11) {
        if (i11 < 0 || i11 >= this.mValues.size()) {
            return null;
        }
        return this.mValues.remove(i11);
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public void setName(String str) {
        this.mName = str;
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public void setValues(List<Object> list) {
        if (list != null) {
            this.mValues.clear();
            this.mValues.addAll(list);
        }
    }

    @Override // com.panoramagl.interpreters.PLITokenInfo
    public int valuesLength() {
        return this.mValues.size();
    }

    public PLTokenInfo(String str, List<Object> list) {
        this.mName = str;
        this.mValues.addAll(list);
    }
}
