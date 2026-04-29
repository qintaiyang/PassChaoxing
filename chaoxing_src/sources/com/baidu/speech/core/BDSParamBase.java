package com.baidu.speech.core;

import androidx.constraintlayout.core.motion.utils.TypedValues;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BDSParamBase {
    public String iParamType;

    public static class BDSBooleanParam extends BDSParamBase {
        public boolean iValue;

        public BDSBooleanParam(boolean z11) {
            this.iParamType = TypedValues.Custom.S_BOOLEAN;
            this.iValue = z11;
        }
    }

    public static class BDSFloatParam extends BDSParamBase {
        public float iValue;

        public BDSFloatParam(float f11) {
            this.iParamType = TypedValues.Custom.S_FLOAT;
            this.iValue = f11;
        }
    }

    public static class BDSIntParam extends BDSParamBase {
        public int iValue;

        public BDSIntParam(int i11) {
            this.iParamType = "int";
            this.iValue = i11;
        }
    }

    public static class BDSObjectParam extends BDSParamBase {
        public Object iValue;

        public BDSObjectParam(Object obj) {
            this.iParamType = "object";
            this.iValue = obj;
        }
    }

    public static BDSBooleanParam boolParam(boolean z11) {
        return new BDSBooleanParam(z11);
    }

    public static BDSFloatParam floatParam(float f11) {
        return new BDSFloatParam(f11);
    }

    public static BDSIntParam intParam(int i11) {
        return new BDSIntParam(i11);
    }

    public static BDSObjectParam objectParam(Object obj, String str) {
        BDSObjectParam bDSObjectParam = new BDSObjectParam(obj);
        if (str.length() > 0) {
            bDSObjectParam.iParamType = str;
        }
        return bDSObjectParam;
    }
}
