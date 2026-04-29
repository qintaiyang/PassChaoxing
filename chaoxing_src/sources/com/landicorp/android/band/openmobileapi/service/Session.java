package com.landicorp.android.band.openmobileapi.service;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;
import com.landicorp.android.band.openmobileapi.internal.Util;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession;
import com.landicorp.android.band.openmobileapi.service.security.ChannelAccess;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Session {
    private Context mContext;
    private final Terminal mReader;
    private final List<Channel> mChannels = new ArrayList();
    private final Object mLock = new Object();
    private boolean mIsClosed = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SmartcardServiceSession extends ISmartcardServiceSession.Stub {
        private SmartcardServiceSession() {
        }

        public /* synthetic */ SmartcardServiceSession(Session session, SmartcardServiceSession smartcardServiceSession) {
            this();
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession
        public void close(SmartcardError smartcardError) throws RemoteException, IllegalArgumentException {
            try {
                Session.this.close();
            } catch (Exception e11) {
                Log.e("SmartcardService", "Error during close()", e11);
                smartcardError.set(e11);
            }
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession
        public void closeChannels(SmartcardError smartcardError) throws RemoteException, IllegalArgumentException {
            try {
                Session.this.closeChannels();
            } catch (Exception e11) {
                Log.e("SmartcardService", "Error during closeChannel()", e11);
                smartcardError.set(e11);
            }
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession
        public byte[] getAtr() throws RemoteException {
            return Session.this.getAtr();
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession
        public boolean isClosed() throws RemoteException {
            return Session.this.isClosed();
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession
        public ISmartcardServiceChannel openBasicChannel(byte[] bArr, byte b11, ISmartcardServiceCallback iSmartcardServiceCallback, SmartcardError smartcardError) throws RemoteException, IllegalArgumentException {
            try {
                return Session.this.openBasicChannel(bArr, b11, iSmartcardServiceCallback);
            } catch (Exception e11) {
                Log.e("SmartcardService", "Error during openBasicChannel()", e11);
                smartcardError.set(e11);
                return null;
            }
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession
        public ISmartcardServiceChannel openLogicalChannel(byte[] bArr, byte b11, ISmartcardServiceCallback iSmartcardServiceCallback, SmartcardError smartcardError) throws RemoteException, IllegalArgumentException {
            try {
                return Session.this.openLogicalChannel(bArr, b11, iSmartcardServiceCallback);
            } catch (Exception e11) {
                Log.e("SmartcardService", "Error during openLogicalChannel()", e11);
                smartcardError.set(e11);
                return null;
            }
        }
    }

    public synchronized void close() {
        if (isClosed()) {
            return;
        }
        closeChannels();
        this.mIsClosed = true;
        this.mReader.sessionClosed(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeChannels() {
        synchronized (this.mLock) {
            while (this.mChannels.size() > 0) {
                try {
                    this.mChannels.get(0).close();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void channelClosed(Channel channel) {
        this.mChannels.remove(channel);
    }

    public void dump(PrintWriter printWriter, String str) {
        for (Channel channel : this.mChannels) {
            printWriter.println(String.valueOf(str) + "  channel " + channel.getChannelNumber() + ": ");
            StringBuilder sb2 = new StringBuilder(String.valueOf(str));
            sb2.append("    package      : ");
            sb2.append(channel.getChannelAccess().getPackageName());
            printWriter.println(sb2.toString());
            printWriter.println(String.valueOf(str) + "    pid          : " + channel.getChannelAccess().getCallingPid());
            printWriter.println(String.valueOf(str) + "    basic channel: " + channel.isBasicChannel());
        }
    }

    public byte[] getAtr() throws RemoteException {
        return this.mReader.getAtr();
    }

    public Channel getBasicChannel() {
        for (Channel channel : this.mChannels) {
            if (channel.getChannelNumber() == 0) {
                return channel;
            }
        }
        return null;
    }

    public SmartcardServiceSession getBinder() {
        return new SmartcardServiceSession(this, null);
    }

    public Terminal getReader() {
        return this.mReader;
    }

    public boolean isClosed() {
        return this.mIsClosed;
    }

    public Session(Terminal terminal, Context context) {
        this.mReader = terminal;
        this.mContext = context;
    }

    public ISmartcardServiceChannel openBasicChannel(byte[] bArr, byte b11, ISmartcardServiceCallback iSmartcardServiceCallback) throws Exception {
        byte[] bArr2;
        Channel channel;
        if (!isClosed()) {
            if (iSmartcardServiceCallback != null) {
                if (this.mReader != null) {
                    if (bArr != null && bArr.length != 0) {
                        if (bArr.length >= 5 && bArr.length <= 16) {
                            bArr2 = bArr;
                        } else {
                            throw new IllegalArgumentException("AID out of range");
                        }
                    } else {
                        bArr2 = null;
                    }
                    String packageNameFromCallingUid = Util.getPackageNameFromCallingUid(this.mContext, Binder.getCallingUid());
                    Log.v("SmartcardService", "Enable access control on basic channel for " + packageNameFromCallingUid);
                    ChannelAccess upChannelAccess = this.mReader.setUpChannelAccess(this.mContext.getPackageManager(), bArr2, packageNameFromCallingUid);
                    Log.v("SmartcardService", "Access control successfully enabled.");
                    upChannelAccess.setCallingPid(Binder.getCallingPid());
                    Log.v("SmartcardService", "OpenBasicChannel(AID)");
                    if (this.mReader.getBasicChannel() != null) {
                        return this.mReader.getBasicChannel().getBinder();
                    }
                    this.mReader.initSE();
                    if (bArr2 == null) {
                        if (!this.mReader.isDefaultApplicationSelectedOnBasicChannel()) {
                            return null;
                        }
                        channel = new Channel(this, 0, null, null, iSmartcardServiceCallback);
                    } else {
                        byte[] bArr3 = new byte[bArr2.length + 6];
                        bArr3[0] = 0;
                        bArr3[1] = -92;
                        bArr3[2] = 4;
                        bArr3[3] = b11;
                        bArr3[4] = (byte) bArr2.length;
                        System.arraycopy(bArr2, 0, bArr3, 5, bArr2.length);
                        try {
                            channel = new Channel(this, 0, bArr2, this.mReader.transmit(bArr3), iSmartcardServiceCallback);
                        } catch (Exception e11) {
                            throw new NoSuchElementException(e11.getMessage());
                        }
                    }
                    channel.setChannelAccess(upChannelAccess);
                    Log.v("SmartcardService", "Open basic channel success. Channel: " + channel.getChannelNumber());
                    this.mChannels.add(channel);
                    return channel.getBinder();
                }
                throw new IllegalStateException("Reader must not be null");
            }
            throw new IllegalStateException("Callback must not be null");
        }
        throw new IllegalStateException("Session is closed");
    }

    public ISmartcardServiceChannel openLogicalChannel(byte[] bArr, byte b11, ISmartcardServiceCallback iSmartcardServiceCallback) throws Exception {
        byte[] bArr2;
        OpenLogicalChannelResponse openLogicalChannelResponseInternalOpenLogicalChannel;
        if (!isClosed()) {
            if (iSmartcardServiceCallback != null) {
                Terminal terminal = this.mReader;
                if (terminal != null) {
                    if (bArr != null && bArr.length != 0) {
                        if (bArr.length >= 5 && bArr.length <= 16) {
                            bArr2 = bArr;
                        } else {
                            throw new IllegalArgumentException("AID out of range");
                        }
                    } else {
                        bArr2 = null;
                    }
                    terminal.initSE();
                    String packageNameFromCallingUid = Util.getPackageNameFromCallingUid(this.mContext, Binder.getCallingUid());
                    Log.v("SmartcardService", "Enable access control on logical channel for " + packageNameFromCallingUid);
                    ChannelAccess upChannelAccess = this.mReader.setUpChannelAccess(this.mContext.getPackageManager(), bArr2, packageNameFromCallingUid);
                    Log.v("SmartcardService", "Access control successfully enabled.");
                    upChannelAccess.setCallingPid(Binder.getCallingPid());
                    Log.v("SmartcardService", "OpenLogicalChannel");
                    synchronized (this) {
                        try {
                            openLogicalChannelResponseInternalOpenLogicalChannel = this.mReader.internalOpenLogicalChannel(bArr2, b11);
                        } catch (Throwable th2) {
                            th = th2;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        }
                    }
                    if (openLogicalChannelResponseInternalOpenLogicalChannel == null) {
                        return null;
                    }
                    Channel channel = new Channel(this, openLogicalChannelResponseInternalOpenLogicalChannel.getChannel(), bArr2, openLogicalChannelResponseInternalOpenLogicalChannel.getSelectResponse(), iSmartcardServiceCallback);
                    channel.setChannelAccess(upChannelAccess);
                    Log.v("SmartcardService", "Open logical channel successfull. Channel: " + channel.getChannelNumber());
                    this.mChannels.add(channel);
                    return channel.getBinder();
                }
                throw new IllegalStateException("Reader must not be null");
            }
            throw new IllegalStateException("Callback must not be null");
        }
        throw new IllegalStateException("Session is closed");
    }
}
