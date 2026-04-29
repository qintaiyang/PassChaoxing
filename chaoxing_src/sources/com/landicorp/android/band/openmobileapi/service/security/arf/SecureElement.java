package com.landicorp.android.band.openmobileapi.service.security.arf;

import android.util.Log;
import com.landicorp.android.band.openmobileapi.internal.Util;
import com.landicorp.android.band.openmobileapi.service.Channel;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceCallback;
import com.landicorp.android.band.openmobileapi.service.OpenLogicalChannelResponse;
import com.landicorp.android.band.openmobileapi.service.Terminal;
import com.landicorp.android.band.openmobileapi.service.security.ChannelAccess;
import com.landicorp.android.band.openmobileapi.service.security.arf.PKCS15.C28498EF;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.AID_REF_DO;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.Hash_REF_DO;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.REF_DO;
import java.util.MissingResourceException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SecureElement {
    public static final short SIM_ALLIANCE = 0;
    public static final short SIM_IO = 1;
    public static final String TAG = "SmartcardServiceACEARF";
    private ArfController mArfHandler;
    private Terminal mTerminalHandle;
    private Channel mArfChannel = null;
    private final ISmartcardServiceCallback mCallback = new ISmartcardServiceCallback.Stub() { // from class: com.landicorp.android.band.openmobileapi.service.security.arf.SecureElement.1
    };
    private short mSEInterface = 0;

    public Channel openLogicalArfChannel(byte[] bArr) {
        try {
            OpenLogicalChannelResponse openLogicalChannelResponseInternalOpenLogicalChannel = this.mTerminalHandle.internalOpenLogicalChannel(bArr, (byte) 0);
            if (openLogicalChannelResponseInternalOpenLogicalChannel == null) {
                return null;
            }
            Channel channel = new Channel(null, openLogicalChannelResponseInternalOpenLogicalChannel.getChannel(), bArr, openLogicalChannelResponseInternalOpenLogicalChannel.getSelectResponse(), this.mCallback);
            this.mArfChannel = channel;
            setUpChannelAccess(channel);
            return this.mArfChannel;
        } catch (Exception e11) {
            if (e11 instanceof MissingResourceException) {
                Log.d("SmartcardServiceACEARF", "no channels left to access ARF: " + e11.getMessage());
                throw ((MissingResourceException) e11);
            }
            Log.e("SmartcardServiceACEARF", "Error opening logical channel " + e11.getLocalizedMessage());
            this.mArfChannel = null;
            return null;
        }
    }

    private void setUpChannelAccess(Channel channel) {
        ChannelAccess channelAccess = new ChannelAccess();
        ChannelAccess.ACCESS access = ChannelAccess.ACCESS.ALLOWED;
        channelAccess.setAccess(access, "");
        channelAccess.setApduAccess(access);
        channel.setChannelAccess(channelAccess);
    }

    public void clearAccessRuleCache() {
        this.mArfHandler.getAccessRuleCache().clearCache();
    }

    public void closeArfChannel() {
        try {
            Channel channel = this.mArfChannel;
            if (channel != null) {
                this.mTerminalHandle.internalCloseLogicalChannel(channel.getChannelNumber());
                this.mArfChannel = null;
            }
        } catch (Exception e11) {
            Log.e("SmartcardServiceACEARF", "Error closing channel " + e11.getLocalizedMessage());
        }
    }

    public byte[] exchangeAPDU(C28498EF c28498ef, byte[] bArr) throws SecureElementException {
        try {
            if (this.mSEInterface == 1) {
                return this.mTerminalHandle.simIOExchange(c28498ef.getFileId(), c28498ef.getFilePath(), bArr);
            }
            this.mTerminalHandle.getAccessControlEnforcer().checkCommand(this.mArfChannel, bArr);
            bArr[0] = Util.setChannelToClassByte(bArr[0], this.mArfChannel.getChannelNumber());
            return this.mTerminalHandle.transmit(bArr, 2, 0, 0, null);
        } catch (Exception e11) {
            throw new SecureElementException("Secure Element access error " + e11.getLocalizedMessage());
        }
    }

    public byte[] getRefreshTag() {
        ArfController arfController = this.mArfHandler;
        if (arfController != null) {
            return arfController.getAccessRuleCache().getRefreshTag();
        }
        return null;
    }

    public short getSeInterface() {
        return this.mSEInterface;
    }

    public void putAccessRule(AID_REF_DO aid_ref_do, Hash_REF_DO hash_REF_DO, ChannelAccess channelAccess) {
        this.mArfHandler.getAccessRuleCache().putWithMerge(new REF_DO(aid_ref_do, hash_REF_DO), channelAccess);
    }

    public void resetAccessRules() {
        this.mArfHandler.getAccessRuleCache().reset();
    }

    public void setRefreshTag(byte[] bArr) {
        ArfController arfController = this.mArfHandler;
        if (arfController != null) {
            arfController.getAccessRuleCache().setRefreshTag(bArr);
        }
    }

    public void setSeInterface(short s11) {
        this.mSEInterface = s11;
    }

    public SecureElement(ArfController arfController, Terminal terminal) {
        this.mTerminalHandle = null;
        this.mArfHandler = null;
        this.mTerminalHandle = terminal;
        this.mArfHandler = arfController;
    }
}
