package com.landicorp.android.band.openmobileapi.service.security.ara;

import com.landicorp.android.band.openmobileapi.internal.Util;
import com.landicorp.android.band.openmobileapi.service.Channel;
import com.landicorp.android.band.openmobileapi.service.Terminal;
import com.landicorp.android.band.openmobileapi.service.security.CommandApdu;
import com.landicorp.android.band.openmobileapi.service.security.ResponseApdu;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.ParserException;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.Response_DO_Factory;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.Response_RefreshTag_DO;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AccessRuleApplet {
    private static final String ACCESS_RULE_APPLET_TAG = "AccessRuleApplet";
    private static final int _MAX_LEN = 240;
    private Channel mChannel;
    private Terminal mTerminal;
    private static final CommandApdu mGetAll = new CommandApdu(128, 202, 255, 64, 240);
    private static final CommandApdu mGetSpecific = new CommandApdu(128, 202, 255, 80, 240);
    private static final CommandApdu mGetNext = new CommandApdu(128, 202, 255, 96, 240);
    private static final CommandApdu mGetRefreshTag = new CommandApdu(128, 202, 223, 32, 240);

    public byte[] readAllAccessRules() throws SecurityException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ResponseApdu responseApduSend = send(mGetAll.m170485clone());
            if (!responseApduSend.isStatus(36864)) {
                if (responseApduSend.isStatus(ISO7816.SW_REF_NOT_FOUND)) {
                    return null;
                }
                throw new SecurityException("GET DATA (all) not successfull. SW1SW2=" + responseApduSend.getSW1SW2());
            }
            try {
                BerTlv berTlvDecode = BerTlv.decode(responseApduSend.getData(), 0, false);
                int valueLength = berTlvDecode.getValueLength() + berTlvDecode.getValueIndex();
                try {
                    byteArrayOutputStream.write(responseApduSend.getData());
                    while (byteArrayOutputStream.size() < valueLength) {
                        int size = valueLength - byteArrayOutputStream.size();
                        if (size > 240) {
                            size = 240;
                        }
                        CommandApdu commandApduM170485clone = mGetNext.m170485clone();
                        commandApduM170485clone.setLe(size);
                        try {
                            ResponseApdu responseApduSend2 = send(commandApduM170485clone);
                            if (!responseApduSend2.isStatus(36864)) {
                                throw new SecurityException("GET DATA (next) not successfull, . SW1SW2=" + responseApduSend2.getSW1SW2());
                            }
                            try {
                                byteArrayOutputStream.write(responseApduSend2.getData());
                            } catch (IOException e11) {
                                throw new SecurityException("GET DATA (next) IO problem. " + e11.getMessage());
                            }
                        } catch (Exception unused) {
                            throw new SecurityException("Error sending APDU");
                        }
                    }
                    return byteArrayOutputStream.toByteArray();
                } catch (IOException e12) {
                    throw new SecurityException("GET DATA (all) IO problem. " + e12.getMessage());
                }
            } catch (ParserException unused2) {
                throw new SecurityException("GET DATA (all) not successfull. Tlv encoding wrong.");
            }
        } catch (Exception unused3) {
            throw new SecurityException("Error sending APDU");
        }
    }

    public byte[] readRefreshTag() throws SecurityException {
        try {
            ResponseApdu responseApduSend = send(mGetRefreshTag.m170485clone());
            if (!responseApduSend.isStatus(36864)) {
                throw new SecurityException("GET REFRESH TAG not successfull.");
            }
            try {
                BerTlv berTlvCreateDO = Response_DO_Factory.createDO(responseApduSend.getData());
                if (berTlvCreateDO instanceof Response_RefreshTag_DO) {
                    return ((Response_RefreshTag_DO) berTlvCreateDO).getRefreshTagArray();
                }
                throw new SecurityException("GET REFRESH TAG returned invalid Tlv.");
            } catch (ParserException unused) {
                throw new SecurityException("GET REFRESH TAG not successfull. Tlv encoding wrong.");
            }
        } catch (Exception unused2) {
            throw new SecurityException("Error sending APDU");
        }
    }

    public byte[] readSpecificAccessRule(byte[] bArr) throws IOException, SecurityException {
        if (bArr == null) {
            throw new SecurityException("GET DATA (specific): Reference data object must not be null.");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        CommandApdu commandApduM170485clone = mGetSpecific.m170485clone();
        commandApduM170485clone.setData(bArr);
        try {
            ResponseApdu responseApduSend = send(commandApduM170485clone);
            if (!responseApduSend.isStatus(36864)) {
                if (responseApduSend.isStatus(ISO7816.SW_REF_NOT_FOUND)) {
                    return null;
                }
                throw new SecurityException("GET DATA (specific) not successfull. SW1SW2=" + responseApduSend.getSW1SW2());
            }
            try {
                BerTlv berTlvDecode = BerTlv.decode(responseApduSend.getData(), 0, false);
                int valueLength = berTlvDecode.getValueLength() + berTlvDecode.getValueIndex();
                try {
                    byteArrayOutputStream.write(responseApduSend.getData());
                    while (byteArrayOutputStream.size() < valueLength) {
                        int size = valueLength - byteArrayOutputStream.size();
                        if (size > 240) {
                            size = 240;
                        }
                        CommandApdu commandApduM170485clone2 = mGetNext.m170485clone();
                        commandApduM170485clone2.setLe(size);
                        try {
                            ResponseApdu responseApduSend2 = send(commandApduM170485clone2);
                            if (!responseApduSend2.isStatus(36864)) {
                                throw new SecurityException("GET DATA (next) not successfull, . SW1SW2=" + responseApduSend2.getSW1SW2());
                            }
                            try {
                                byteArrayOutputStream.write(responseApduSend2.getData());
                            } catch (IOException e11) {
                                throw new SecurityException("GET DATA (next) IO problem. " + e11.getMessage());
                            }
                        } catch (Exception unused) {
                            throw new SecurityException("Error sending APDU");
                        }
                    }
                    return byteArrayOutputStream.toByteArray();
                } catch (IOException e12) {
                    throw new SecurityException("GET DATA (specific) IO problem. " + e12.getMessage());
                }
            } catch (ParserException unused2) {
                throw new SecurityException("GET DATA (specific) not successfull. Tlv encoding wrong.");
            }
        } catch (Exception unused3) {
            throw new SecurityException("Error sending APDU");
        }
    }

    public AccessRuleApplet(Terminal terminal, Channel channel) {
        this.mTerminal = terminal;
        this.mChannel = channel;
    }

    private ResponseApdu send(CommandApdu commandApdu) throws Exception {
        byte[] bytes = commandApdu.toBytes();
        this.mTerminal.getAccessControlEnforcer().checkCommand(this.mChannel, bytes);
        bytes[0] = Util.setChannelToClassByte(bytes[0], this.mChannel.getChannelNumber());
        return new ResponseApdu(this.mTerminal.transmit(bytes, 2, 0, 0, null));
    }
}
