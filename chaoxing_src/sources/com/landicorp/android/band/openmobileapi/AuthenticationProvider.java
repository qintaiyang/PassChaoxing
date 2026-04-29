package com.landicorp.android.band.openmobileapi;

import com.landicorp.android.band.openmobileapi.internal.ErrorStrings;
import com.landicorp.android.band.openmobileapi.util.CommandApdu;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.android.band.openmobileapi.util.ResponseApdu;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AuthenticationProvider extends Provider {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PinID {
        public static final int MAX_ID_VALUE = 31;
        public static final int MIN_ID_VALUE = 0;
        private int mId;
        private boolean mLocal;

        public PinID(int i11, boolean z11) throws IllegalArgumentException {
            if (i11 < 0 || i11 > 31) {
                throw new IllegalArgumentException(ErrorStrings.paramInvalidValue("id"));
            }
            this.mId = i11;
            this.mLocal = z11;
        }

        public final int getID() {
            return this.mId;
        }

        public final boolean isLocal() {
            return this.mLocal;
        }
    }

    public void activatePin(PinID pinID, byte[] bArr) throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, IllegalArgumentException {
        byte[] bArr2;
        CommandApdu commandApdu;
        if (pinID == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("pinID"));
        }
        if (bArr != null && (bArr.length == 0 || bArr.length > 65535)) {
            throw new IllegalArgumentException(ErrorStrings.paramInvalidArrayLength("pin"));
        }
        byte id2 = (byte) pinID.getID();
        if (pinID.isLocal()) {
            id2 = (byte) (id2 | 128);
        }
        byte b11 = id2;
        if (bArr == null) {
            bArr2 = bArr;
            commandApdu = new CommandApdu((byte) 0, (byte) 40, (byte) 1, b11);
        } else {
            if (bArr.length > 255) {
                throw new IllegalArgumentException("PIN too long");
            }
            bArr2 = bArr;
            commandApdu = new CommandApdu((byte) 0, (byte) 40, (byte) 0, b11, bArr2);
        }
        int swValue = new ResponseApdu(getChannel().transmit(commandApdu.toByteArray())).getSwValue();
        if (swValue == 25344) {
            throw new SecurityException(ErrorStrings.PIN_WRONG);
        }
        if (swValue == 27265) {
            throw new UnsupportedOperationException(ErrorStrings.OPERATION_NOT_SUPORTED);
        }
        if (swValue == 27270) {
            if (bArr2 == null) {
                throw new IllegalArgumentException("Either pinID is wrong, or this pin does not support activation with pin = null.");
            }
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27272) {
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27392) {
            if (bArr2 == null) {
                throw new IllegalArgumentException("Either pinID is wrong, or this pin does not support activation with pin = null.");
            }
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27904) {
            throw new UnsupportedOperationException(ErrorStrings.OPERATION_NOT_SUPORTED);
        }
        if (swValue != 36864) {
            if (swValue == 27010) {
                throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
            }
            if (swValue == 27011) {
                throw new SecurityException(ErrorStrings.AUTH_METHOD_BLOCKED);
            }
            if (25536 <= swValue && swValue <= 25551) {
                throw new SecurityException(ErrorStrings.PIN_WRONG);
            }
            throw new IOException(ErrorStrings.unexpectedStatusWord(swValue));
        }
    }

    public void changePin(PinID pinID, byte[] bArr, byte[] bArr2) throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, IllegalArgumentException {
        if (pinID == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("pinID"));
        }
        if (bArr == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("oldPin"));
        }
        if (bArr2 == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("newPin"));
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException(ErrorStrings.paramInvalidArrayLength("oldPin"));
        }
        if (bArr2.length == 0) {
            throw new IllegalArgumentException(ErrorStrings.paramInvalidArrayLength("newPin"));
        }
        byte id2 = (byte) pinID.getID();
        if (pinID.isLocal()) {
            id2 = (byte) (id2 | 128);
        }
        byte b11 = id2;
        int length = bArr.length + bArr2.length;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        if (length > 255) {
            throw new IllegalArgumentException("PIN too long");
        }
        int swValue = new ResponseApdu(getChannel().transmit(new CommandApdu((byte) 0, ISO7816.INS_CHANGE_REF_DATA, (byte) 0, b11, bArr3).toByteArray())).getSwValue();
        if (swValue == 25344) {
            throw new SecurityException(ErrorStrings.PIN_WRONG);
        }
        if (swValue == 27265) {
            throw new UnsupportedOperationException();
        }
        if (swValue == 27270) {
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27392) {
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27904) {
            throw new UnsupportedOperationException();
        }
        if (swValue != 36864) {
            switch (swValue) {
                case 27010:
                    throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
                case 27011:
                    throw new SecurityException(ErrorStrings.PIN_BLOCKED);
                case 27012:
                    throw new SecurityException(ErrorStrings.PIN_BLOCKED);
                default:
                    if (25536 <= swValue && swValue <= 25551) {
                        throw new SecurityException(ErrorStrings.PIN_WRONG);
                    }
                    throw new IOException(ErrorStrings.unexpectedStatusWord(swValue));
            }
        }
    }

    public void deactivatePin(PinID pinID, byte[] bArr) throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, IllegalArgumentException {
        CommandApdu commandApdu;
        if (pinID == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("pinID"));
        }
        if (bArr != null && (bArr.length == 0 || bArr.length > 65535)) {
            throw new IllegalArgumentException(ErrorStrings.paramInvalidArrayLength("pin"));
        }
        byte id2 = (byte) pinID.getID();
        if (pinID.isLocal()) {
            id2 = (byte) (id2 | 128);
        }
        byte b11 = id2;
        if (bArr == null) {
            commandApdu = new CommandApdu((byte) 0, ISO7816.INS_DISABLE_VERIF_REQ, (byte) 1, b11);
        } else {
            if (bArr.length > 255) {
                throw new IllegalArgumentException("PIN too long");
            }
            commandApdu = new CommandApdu((byte) 0, ISO7816.INS_DISABLE_VERIF_REQ, (byte) 0, b11, bArr);
        }
        int swValue = new ResponseApdu(getChannel().transmit(commandApdu.toByteArray())).getSwValue();
        if (swValue == 25344) {
            throw new SecurityException(ErrorStrings.PIN_WRONG);
        }
        if (swValue == 27265) {
            throw new UnsupportedOperationException();
        }
        if (swValue == 27270) {
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27392) {
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27904) {
            throw new UnsupportedOperationException();
        }
        if (swValue != 36864) {
            switch (swValue) {
                case 27010:
                    throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
                case 27011:
                    throw new SecurityException(ErrorStrings.PIN_BLOCKED);
                case 27012:
                    throw new SecurityException(ErrorStrings.PIN_BLOCKED);
                default:
                    if (25536 <= swValue && swValue <= 25551) {
                        throw new SecurityException(ErrorStrings.PIN_WRONG);
                    }
                    throw new IOException(ErrorStrings.unexpectedStatusWord(swValue));
            }
        }
    }

    public int getRetryCounter(PinID pinID) throws IllegalStateException, UnsupportedOperationException, IOException, IllegalArgumentException {
        if (pinID == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("pinID"));
        }
        byte id2 = (byte) pinID.getID();
        if (pinID.isLocal()) {
            id2 = (byte) (id2 | 128);
        }
        int swValue = new ResponseApdu(getChannel().transmit(new CommandApdu((byte) 0, ISO7816.INS_VERIFY_20, (byte) 0, id2).toByteArray())).getSwValue();
        if (swValue == 25344) {
            throw new SecurityException(ErrorStrings.PIN_WRONG);
        }
        if (swValue == 27265) {
            throw new UnsupportedOperationException();
        }
        if (swValue == 27270) {
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27392) {
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27904) {
            throw new UnsupportedOperationException();
        }
        if (swValue == 36864) {
            throw new UnsupportedOperationException();
        }
        if (swValue == 27011) {
            throw new SecurityException(ErrorStrings.PIN_BLOCKED);
        }
        if (swValue == 27012) {
            throw new SecurityException(ErrorStrings.PIN_BLOCKED);
        }
        if (25536 > swValue || swValue > 25551) {
            throw new IOException(ErrorStrings.unexpectedStatusWord(swValue));
        }
        return swValue & 15;
    }

    public void resetPin(PinID pinID, byte[] bArr, byte[] bArr2) throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, IllegalArgumentException {
        if (pinID == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("pinID"));
        }
        if (bArr == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("resetPin"));
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException(ErrorStrings.paramInvalidArrayLength("resetPin"));
        }
        if (bArr2 != null && bArr2.length == 0) {
            throw new IllegalArgumentException(ErrorStrings.paramInvalidArrayLength("newPin"));
        }
        byte b11 = bArr2 != null ? (byte) 0 : (byte) 1;
        byte id2 = (byte) pinID.getID();
        if (pinID.isLocal()) {
            id2 = (byte) (id2 | 128);
        }
        byte b12 = id2;
        byte[] bArr3 = bArr2 != null ? new byte[bArr.length + bArr2.length] : new byte[bArr.length];
        if (bArr3.length > 255) {
            throw new IllegalArgumentException("PIN too long");
        }
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        if (bArr2 != null) {
            System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        }
        int swValue = new ResponseApdu(getChannel().transmit(new CommandApdu((byte) 0, ISO7816.INS_RESET_RETRY_CTR, b11, b12, bArr3).toByteArray())).getSwValue();
        if (swValue == 25344) {
            throw new SecurityException(ErrorStrings.PIN_WRONG);
        }
        if (swValue == 27265) {
            throw new UnsupportedOperationException();
        }
        if (swValue == 27270) {
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27392) {
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27904) {
            throw new UnsupportedOperationException();
        }
        if (swValue != 36864) {
            switch (swValue) {
                case 27010:
                    throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
                case 27011:
                    throw new SecurityException(ErrorStrings.PIN_BLOCKED);
                case 27012:
                    throw new SecurityException(ErrorStrings.PIN_BLOCKED);
                default:
                    if (25536 <= swValue && swValue <= 25551) {
                        throw new SecurityException(ErrorStrings.PIN_WRONG);
                    }
                    throw new IOException(ErrorStrings.unexpectedStatusWord(swValue));
            }
        }
    }

    public boolean verifyPin(PinID pinID, byte[] bArr) throws IllegalStateException, UnsupportedOperationException, IOException, IllegalArgumentException {
        if (pinID == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("pinID"));
        }
        if (bArr == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("pin"));
        }
        if (bArr.length == 0 || bArr.length > 65535) {
            throw new IllegalArgumentException(ErrorStrings.paramInvalidArrayLength("pin"));
        }
        byte id2 = (byte) pinID.getID();
        if (pinID.isLocal()) {
            id2 = (byte) (id2 | 128);
        }
        byte b11 = id2;
        if (bArr.length > 255) {
            throw new IllegalArgumentException("PIN too long");
        }
        int swValue = new ResponseApdu(getChannel().transmit(new CommandApdu((byte) 0, ISO7816.INS_VERIFY_20, (byte) 0, b11, bArr).toByteArray())).getSwValue();
        if (swValue == 25344 || swValue == 26368) {
            return false;
        }
        if (swValue == 27265) {
            throw new UnsupportedOperationException();
        }
        if (swValue == 27270) {
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27272) {
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27392) {
            throw new IllegalArgumentException(ErrorStrings.PIN_REF_NOT_FOUND);
        }
        if (swValue == 27904) {
            throw new UnsupportedOperationException();
        }
        if (swValue == 36864) {
            return true;
        }
        if (swValue == 27011 || swValue == 27012) {
            return false;
        }
        if (25536 > swValue || swValue > 25551) {
            throw new IOException(ErrorStrings.unexpectedStatusWord(swValue));
        }
        return false;
    }

    public AuthenticationProvider(Channel channel) throws IllegalStateException {
        super(channel);
    }
}
