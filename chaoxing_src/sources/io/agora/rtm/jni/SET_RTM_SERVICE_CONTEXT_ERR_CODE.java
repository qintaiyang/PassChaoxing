package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class SET_RTM_SERVICE_CONTEXT_ERR_CODE {
    public static final SET_RTM_SERVICE_CONTEXT_ERR_CODE SET_RTM_SERVICE_CONTEXT_ERR_FAILURE;
    public static final SET_RTM_SERVICE_CONTEXT_ERR_CODE SET_RTM_SERVICE_CONTEXT_ERR_OK;
    private static int swigNext;
    private static SET_RTM_SERVICE_CONTEXT_ERR_CODE[] swigValues;
    private final String swigName;
    private final int swigValue;

    private SET_RTM_SERVICE_CONTEXT_ERR_CODE(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        SET_RTM_SERVICE_CONTEXT_ERR_CODE set_rtm_service_context_err_code = new SET_RTM_SERVICE_CONTEXT_ERR_CODE("SET_RTM_SERVICE_CONTEXT_ERR_OK", 0);
        SET_RTM_SERVICE_CONTEXT_ERR_OK = set_rtm_service_context_err_code;
        SET_RTM_SERVICE_CONTEXT_ERR_CODE set_rtm_service_context_err_code2 = new SET_RTM_SERVICE_CONTEXT_ERR_CODE("SET_RTM_SERVICE_CONTEXT_ERR_FAILURE", 1);
        SET_RTM_SERVICE_CONTEXT_ERR_FAILURE = set_rtm_service_context_err_code2;
        swigValues = new SET_RTM_SERVICE_CONTEXT_ERR_CODE[]{set_rtm_service_context_err_code, set_rtm_service_context_err_code2};
        swigNext = 0;
    }

    public static SET_RTM_SERVICE_CONTEXT_ERR_CODE swigToEnum(int i11) {
        SET_RTM_SERVICE_CONTEXT_ERR_CODE[] set_rtm_service_context_err_codeArr = swigValues;
        if (i11 < set_rtm_service_context_err_codeArr.length && i11 >= 0) {
            SET_RTM_SERVICE_CONTEXT_ERR_CODE set_rtm_service_context_err_code = set_rtm_service_context_err_codeArr[i11];
            if (set_rtm_service_context_err_code.swigValue == i11) {
                return set_rtm_service_context_err_code;
            }
        }
        int i12 = 0;
        while (true) {
            SET_RTM_SERVICE_CONTEXT_ERR_CODE[] set_rtm_service_context_err_codeArr2 = swigValues;
            if (i12 >= set_rtm_service_context_err_codeArr2.length) {
                throw new IllegalArgumentException("No enum " + SET_RTM_SERVICE_CONTEXT_ERR_CODE.class + " with value " + i11);
            }
            SET_RTM_SERVICE_CONTEXT_ERR_CODE set_rtm_service_context_err_code2 = set_rtm_service_context_err_codeArr2[i12];
            if (set_rtm_service_context_err_code2.swigValue == i11) {
                return set_rtm_service_context_err_code2;
            }
            i12++;
        }
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }

    private SET_RTM_SERVICE_CONTEXT_ERR_CODE(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private SET_RTM_SERVICE_CONTEXT_ERR_CODE(String str, SET_RTM_SERVICE_CONTEXT_ERR_CODE set_rtm_service_context_err_code) {
        this.swigName = str;
        int i11 = set_rtm_service_context_err_code.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
