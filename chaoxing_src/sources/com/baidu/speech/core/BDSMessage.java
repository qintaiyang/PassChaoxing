package com.baidu.speech.core;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.speech.core.BDSParamBase;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BDSMessage {
    public long m_dataOffset;
    public byte[] m_messageData;
    public String m_messageName;
    public HashMap<String, BDSParamBase> m_messageParams;

    public String toString() {
        StringBuilder sb2;
        String str = this.m_messageName;
        Set<Map.Entry<String, BDSParamBase>> setEntrySet = this.m_messageParams.entrySet();
        String string = str + " messageParamsCount=" + this.m_messageParams.size() + " messageParams:{  ";
        for (Map.Entry<String, BDSParamBase> entry : setEntrySet) {
            String key = entry.getKey();
            if (key.endsWith("int")) {
                sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(" (");
                sb2.append(entry.getKey());
                sb2.append(" , ");
                sb2.append(((BDSParamBase.BDSIntParam) entry.getValue()).iValue);
            } else if (key.endsWith(TypedValues.Custom.S_STRING)) {
                sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(" (");
                sb2.append(entry.getKey());
                sb2.append(" , ");
                sb2.append(((BDSParamBase.BDSObjectParam) entry.getValue()).iValue);
            } else if (key.endsWith(TypedValues.Custom.S_FLOAT)) {
                sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(" (");
                sb2.append(entry.getKey());
                sb2.append(" , ");
                sb2.append(((BDSParamBase.BDSFloatParam) entry.getValue()).iValue);
            } else if (key.endsWith("bool")) {
                sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(" (");
                sb2.append(entry.getKey());
                sb2.append(" , ");
                sb2.append(((BDSParamBase.BDSBooleanParam) entry.getValue()).iValue);
            }
            sb2.append(") ");
            string = sb2.toString();
        }
        return string + "  } ";
    }
}
