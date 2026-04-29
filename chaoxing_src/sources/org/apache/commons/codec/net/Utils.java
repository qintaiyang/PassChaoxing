package org.apache.commons.codec.net;

import org.apache.commons.codec.DecoderException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class Utils {
    public static int digit16(byte b11) throws DecoderException {
        int iDigit = Character.digit((char) b11, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new DecoderException("Invalid URL encoding: not a valid digit (radix 16): " + ((int) b11));
    }
}
