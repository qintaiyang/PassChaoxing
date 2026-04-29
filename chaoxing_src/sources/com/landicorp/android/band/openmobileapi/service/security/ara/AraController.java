package com.landicorp.android.band.openmobileapi.service.security.ara;

import com.landicorp.android.band.openmobileapi.service.Channel;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceCallback;
import com.landicorp.android.band.openmobileapi.service.OpenLogicalChannelResponse;
import com.landicorp.android.band.openmobileapi.service.Terminal;
import com.landicorp.android.band.openmobileapi.service.security.AccessControlEnforcer;
import com.landicorp.android.band.openmobileapi.service.security.AccessRuleCache;
import com.landicorp.android.band.openmobileapi.service.security.ChannelAccess;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.ParserException;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.REF_AR_DO;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.Response_ALL_AR_DO;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.Response_DO_Factory;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.MissingResourceException;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AraController {
    public static final byte[] ARA_M_AID = {ISO7816.INS_SEARCH_BINARY_A0, 0, 0, 1, ASN1.TAG_ApplPath, 65, 67, 76, 0};
    private AccessRuleCache mAccessRuleCache;
    private AccessControlEnforcer mMaster;
    private Terminal mTerminal;
    private AccessRuleApplet mApplet = null;
    private boolean mNoSuchElement = false;
    private String ACCESS_CONTROL_ENFORCER_TAG = "ACE ARA";

    private Channel openChannel(Terminal terminal, byte[] bArr, ISmartcardServiceCallback iSmartcardServiceCallback) throws Exception {
        OpenLogicalChannelResponse openLogicalChannelResponseInternalOpenLogicalChannel = terminal.internalOpenLogicalChannel(bArr, (byte) 0);
        if (openLogicalChannelResponseInternalOpenLogicalChannel == null) {
            return null;
        }
        Channel channel = new Channel(null, openLogicalChannelResponseInternalOpenLogicalChannel.getChannel(), bArr, openLogicalChannelResponseInternalOpenLogicalChannel.getSelectResponse(), iSmartcardServiceCallback);
        ChannelAccess channelAccess = new ChannelAccess();
        ChannelAccess.ACCESS access = ChannelAccess.ACCESS.ALLOWED;
        channelAccess.setAccess(access, this.ACCESS_CONTROL_ENFORCER_TAG);
        channelAccess.setApduAccess(access);
        channel.setChannelAccess(channelAccess);
        return channel;
    }

    public synchronized boolean initialize(boolean z11, ISmartcardServiceCallback iSmartcardServiceCallback) {
        Channel channelHandleOpenChannel;
        try {
            channelHandleOpenChannel = handleOpenChannel(iSmartcardServiceCallback);
        } catch (MissingResourceException unused) {
            channelHandleOpenChannel = null;
        }
        try {
            if (channelHandleOpenChannel == null) {
                throw new SecurityException("could not open channel");
            }
            try {
                AccessRuleApplet accessRuleApplet = new AccessRuleApplet(this.mTerminal, channelHandleOpenChannel);
                this.mApplet = accessRuleApplet;
                byte[] refreshTag = accessRuleApplet.readRefreshTag();
                if (this.mAccessRuleCache.isRefreshTagEqual(refreshTag)) {
                    return false;
                }
                this.mAccessRuleCache.setRefreshTag(refreshTag);
                this.mAccessRuleCache.clearCache();
                if (z11) {
                    readAllAccessRules();
                }
                return true;
            } catch (Exception e11) {
                throw new SecurityException(e11.getLocalizedMessage());
            }
        } finally {
            closeChannel(channelHandleOpenChannel);
        }
    }

    private void closeChannel(Channel channel) {
        if (channel == null || channel.getChannelNumber() == 0) {
            return;
        }
        try {
            this.mTerminal.internalCloseLogicalChannel(channel.getChannelNumber());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static byte[] getAraMAid() {
        return ARA_M_AID;
    }

    private Channel handleOpenChannel(ISmartcardServiceCallback iSmartcardServiceCallback) {
        try {
            return openChannel(this.mTerminal, getAraMAid(), iSmartcardServiceCallback);
        } catch (Exception e11) {
            String str = " ARA-M couldn't be selected: " + e11.toString();
            if (e11 instanceof NoSuchElementException) {
                this.mNoSuchElement = true;
                throw new SecurityException(" No Access because ARA-M is not available");
            }
            if (e11 instanceof MissingResourceException) {
                throw ((MissingResourceException) e11);
            }
            this.mNoSuchElement = true;
            throw new SecurityException(str);
        }
    }

    private boolean readAllAccessRules() throws SecurityException {
        try {
            byte[] allAccessRules = this.mApplet.readAllAccessRules();
            if (allAccessRules == null) {
                return false;
            }
            BerTlv berTlvCreateDO = Response_DO_Factory.createDO(allAccessRules);
            if (berTlvCreateDO == null) {
                throw new SecurityException("No valid data object found");
            }
            if (!(berTlvCreateDO instanceof Response_ALL_AR_DO)) {
                throw new SecurityException("Applet returned invalid or wrong data object!");
            }
            ArrayList<REF_AR_DO> refArDos = ((Response_ALL_AR_DO) berTlvCreateDO).getRefArDos();
            if (refArDos != null && refArDos.size() != 0) {
                Iterator<REF_AR_DO> it = refArDos.iterator();
                while (it.hasNext()) {
                    REF_AR_DO next = it.next();
                    this.mAccessRuleCache.putWithMerge(next.getRefDo(), next.getArDo());
                }
                return true;
            }
            return false;
        } catch (ParserException e11) {
            throw new SecurityException("Parsing Data Object Exception: " + e11.getMessage());
        }
    }

    public boolean isNoSuchElement() {
        return this.mNoSuchElement;
    }

    public AraController(AccessControlEnforcer accessControlEnforcer) {
        this.mAccessRuleCache = null;
        this.mTerminal = null;
        this.mMaster = accessControlEnforcer;
        this.mAccessRuleCache = accessControlEnforcer.getAccessRuleCache();
        this.mTerminal = this.mMaster.getTerminal();
    }
}
