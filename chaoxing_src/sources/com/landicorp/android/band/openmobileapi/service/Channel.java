package com.landicorp.android.band.openmobileapi.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.landicorp.android.band.openmobileapi.internal.Util;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceChannel;
import com.landicorp.android.band.openmobileapi.service.security.ChannelAccess;
import com.landicorp.android.band.openmobileapi.util.CommandApdu;
import com.landicorp.util.ByteUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Channel implements IBinder.DeathRecipient {
    private byte[] mAid;
    private final IBinder mBinder;
    private ISmartcardServiceCallback mCallback;
    private ChannelAccess mChannelAccess;
    private final int mChannelNumber;
    private boolean mIsClosed;
    private byte[] mSelectResponse;
    private Session mSession;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SmartcardServiceChannel extends ISmartcardServiceChannel.Stub {
        private SmartcardServiceChannel() {
        }

        public /* synthetic */ SmartcardServiceChannel(Channel channel, SmartcardServiceChannel smartcardServiceChannel) {
            this();
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceChannel
        public void close(SmartcardError smartcardError) throws RemoteException, IllegalArgumentException {
            try {
                Channel.this.close();
            } catch (Exception e11) {
                Log.e("SmartcardService", "Error during close()", e11);
                smartcardError.set(e11);
            }
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceChannel
        public byte[] getSelectResponse() throws RemoteException {
            return Channel.this.getSelectResponse();
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceChannel
        public boolean isBasicChannel() throws RemoteException {
            return Channel.this.isBasicChannel();
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceChannel
        public boolean isClosed() throws RemoteException {
            return Channel.this.isClosed();
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceChannel
        public boolean selectNext(SmartcardError smartcardError) throws RemoteException, IllegalArgumentException {
            try {
                return Channel.this.selectNext();
            } catch (Exception e11) {
                Log.e("SmartcardService", "Error during selectNext()", e11);
                smartcardError.set(e11);
                return false;
            }
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceChannel
        public byte[] transmit(byte[] bArr, SmartcardError smartcardError) throws RemoteException, IllegalArgumentException {
            try {
                return Channel.this.transmit(bArr);
            } catch (Exception e11) {
                Log.e("SmartcardService", "Error during transmit()", e11);
                smartcardError.set(e11);
                return null;
            }
        }
    }

    public synchronized void close() {
        if (this.mChannelNumber > 0 || hasSelectedAid()) {
            try {
                this.mSession.getReader().internalCloseLogicalChannel(this.mChannelNumber);
            } catch (Exception e11) {
                Log.e("SmartcardService", "Error while closing channel", e11);
            }
            this.mIsClosed = true;
            this.mBinder.unlinkToDeath(this, 0);
            this.mSession.channelClosed(this);
        } else {
            this.mIsClosed = true;
            this.mBinder.unlinkToDeath(this, 0);
            this.mSession.channelClosed(this);
        }
    }

    private void checkCommand(byte[] bArr) {
        if (this.mSession.getReader().getAccessControlEnforcer() != null) {
            this.mSession.getReader().getAccessControlEnforcer().checkCommand(this, bArr);
        } else {
            throw new SecurityException("FATAL: Access Controller Enforcer not set for Terminal: " + this.mSession.getReader().getName());
        }
    }

    private boolean hasSelectedAid() {
        return this.mAid != null;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        try {
            Log.e("SmartcardService", String.valueOf(Thread.currentThread().getName()) + " Client " + this.mBinder.toString() + " died");
            close();
        } catch (Exception unused) {
        }
    }

    public SmartcardServiceChannel getBinder() {
        return new SmartcardServiceChannel(this, null);
    }

    public ISmartcardServiceCallback getCallback() {
        return this.mCallback;
    }

    public ChannelAccess getChannelAccess() {
        return this.mChannelAccess;
    }

    public int getChannelNumber() {
        return this.mChannelNumber;
    }

    public byte[] getSelectResponse() {
        return this.mSelectResponse;
    }

    public boolean isBasicChannel() {
        return this.mChannelNumber == 0;
    }

    public boolean isClosed() {
        return this.mIsClosed;
    }

    public void setChannelAccess(ChannelAccess channelAccess) {
        this.mChannelAccess = channelAccess;
    }

    public Channel(Session session, int i11, byte[] bArr, byte[] bArr2, ISmartcardServiceCallback iSmartcardServiceCallback) throws RemoteException {
        this.mSession = session;
        this.mChannelNumber = i11;
        this.mAid = bArr;
        this.mSelectResponse = bArr2;
        this.mCallback = iSmartcardServiceCallback;
        IBinder iBinderAsBinder = iSmartcardServiceCallback.asBinder();
        this.mBinder = iBinderAsBinder;
        this.mIsClosed = false;
        this.mChannelAccess = null;
        try {
            iBinderAsBinder.linkToDeath(this, 0);
        } catch (RemoteException unused) {
            Log.e("SmartcardService", "Failed to register client callback");
        }
    }

    public boolean selectNext() throws Exception {
        int i11;
        if (!isClosed()) {
            ChannelAccess channelAccess = this.mChannelAccess;
            if (channelAccess != null) {
                if (channelAccess.getCallingPid() == Binder.getCallingPid()) {
                    byte[] bArr = this.mAid;
                    if (bArr != null && bArr.length != 0) {
                        byte[] bArr2 = new byte[bArr.length + 5];
                        bArr2[0] = 0;
                        bArr2[1] = -92;
                        bArr2[2] = 4;
                        bArr2[3] = 2;
                        bArr2[4] = (byte) bArr.length;
                        System.arraycopy(bArr, 0, bArr2, 5, bArr.length);
                        bArr2[0] = Util.setChannelToClassByte(bArr2[0], this.mChannelNumber);
                        byte[] bArrTransmit = this.mSession.getReader().transmit(bArr2);
                        int i12 = ((bArrTransmit[bArrTransmit.length - 2] & 255) << 8) | (bArrTransmit[bArrTransmit.length - 1] & 255);
                        if ((61440 & i12) != 36864 && (i11 = 65280 & i12) != 25088 && i11 != 25344) {
                            if (i12 == 27266) {
                                return false;
                            }
                            throw new UnsupportedOperationException("Unsupported operation");
                        }
                        this.mSelectResponse = bArrTransmit;
                        return true;
                    }
                    throw new IllegalArgumentException("No AID given");
                }
                throw new SecurityException(" Wrong Caller PID. ");
            }
            throw new SecurityException("Channel access not set.");
        }
        throw new IllegalStateException("Channel is closed");
    }

    public byte[] transmit(byte[] bArr) throws Exception {
        if (!isClosed()) {
            if (bArr != null) {
                new CommandApdu(bArr);
                ChannelAccess channelAccess = this.mChannelAccess;
                if (channelAccess != null) {
                    if (channelAccess.getCallingPid() == Binder.getCallingPid()) {
                        if (!"c4fb000200".equals(ByteUtils.byteArray2HexString(bArr)) && !"c4fe000000".equals(ByteUtils.byteArray2HexString(bArr))) {
                            bArr[0] = Util.setChannelToClassByte(bArr[0], this.mChannelNumber);
                        }
                        checkCommand(bArr);
                        return this.mSession.getReader().transmit(bArr);
                    }
                    throw new SecurityException("Wrong Caller PID.");
                }
                throw new SecurityException("Channel access not set.");
            }
            throw new NullPointerException("Command must not be null");
        }
        throw new IllegalStateException("Channel is closed");
    }
}
