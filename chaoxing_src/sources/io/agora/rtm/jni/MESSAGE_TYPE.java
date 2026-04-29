package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class MESSAGE_TYPE {
    public static final MESSAGE_TYPE MESSAGE_TYPE_FILE;
    public static final MESSAGE_TYPE MESSAGE_TYPE_IMAGE;
    public static final MESSAGE_TYPE MESSAGE_TYPE_RAW;
    public static final MESSAGE_TYPE MESSAGE_TYPE_TEXT;
    public static final MESSAGE_TYPE MESSAGE_TYPE_UNDEFINED;
    private static int swigNext;
    private static MESSAGE_TYPE[] swigValues;
    private final String swigName;
    private final int swigValue;

    private MESSAGE_TYPE(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        MESSAGE_TYPE message_type = new MESSAGE_TYPE("MESSAGE_TYPE_UNDEFINED", 0);
        MESSAGE_TYPE_UNDEFINED = message_type;
        MESSAGE_TYPE message_type2 = new MESSAGE_TYPE("MESSAGE_TYPE_TEXT", 1);
        MESSAGE_TYPE_TEXT = message_type2;
        MESSAGE_TYPE message_type3 = new MESSAGE_TYPE("MESSAGE_TYPE_RAW", 2);
        MESSAGE_TYPE_RAW = message_type3;
        MESSAGE_TYPE message_type4 = new MESSAGE_TYPE("MESSAGE_TYPE_FILE", 3);
        MESSAGE_TYPE_FILE = message_type4;
        MESSAGE_TYPE message_type5 = new MESSAGE_TYPE("MESSAGE_TYPE_IMAGE", 4);
        MESSAGE_TYPE_IMAGE = message_type5;
        swigValues = new MESSAGE_TYPE[]{message_type, message_type2, message_type3, message_type4, message_type5};
        swigNext = 0;
    }

    public static MESSAGE_TYPE swigToEnum(int i11) {
        MESSAGE_TYPE[] message_typeArr = swigValues;
        if (i11 < message_typeArr.length && i11 >= 0) {
            MESSAGE_TYPE message_type = message_typeArr[i11];
            if (message_type.swigValue == i11) {
                return message_type;
            }
        }
        int i12 = 0;
        while (true) {
            MESSAGE_TYPE[] message_typeArr2 = swigValues;
            if (i12 >= message_typeArr2.length) {
                throw new IllegalArgumentException("No enum " + MESSAGE_TYPE.class + " with value " + i11);
            }
            MESSAGE_TYPE message_type2 = message_typeArr2[i12];
            if (message_type2.swigValue == i11) {
                return message_type2;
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

    private MESSAGE_TYPE(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private MESSAGE_TYPE(String str, MESSAGE_TYPE message_type) {
        this.swigName = str;
        int i11 = message_type.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
