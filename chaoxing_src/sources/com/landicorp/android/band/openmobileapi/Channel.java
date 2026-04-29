package com.landicorp.android.band.openmobileapi;

import android.os.RemoteException;
import android.util.Log;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceChannel;
import com.landicorp.android.band.openmobileapi.service.SmartcardError;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Channel {
    private final ISmartcardServiceChannel mChannel;
    private final Object mLock = new Object();
    private Session mSession;

    public void close() {
        SmartcardError smartcardError;
        if (this.mSession.getReader().getSEService() == null || !this.mSession.getReader().getSEService().isConnected()) {
            throw new IllegalStateException("service not connected to system");
        }
        if (this.mChannel == null) {
            throw new IllegalStateException("channel must not be null");
        }
        if (isClosed()) {
            return;
        }
        synchronized (this.mLock) {
            try {
                smartcardError = new SmartcardError();
                this.mChannel.close(smartcardError);
            } catch (Exception e11) {
                Log.w(getClass().getSimpleName(), "Error closing channel", e11);
            }
            if (smartcardError.isSet()) {
                smartcardError.throwException();
            }
        }
    }

    public byte[] getSelectResponse() {
        if (this.mSession.getReader().getSEService() == null || !this.mSession.getReader().getSEService().isConnected()) {
            throw new IllegalStateException("service not connected to system");
        }
        ISmartcardServiceChannel iSmartcardServiceChannel = this.mChannel;
        if (iSmartcardServiceChannel == null) {
            throw new IllegalStateException("channel must not be null");
        }
        try {
            return iSmartcardServiceChannel.getSelectResponse();
        } catch (RemoteException e11) {
            throw new IllegalStateException(e11.getMessage());
        }
    }

    public Session getSession() {
        return this.mSession;
    }

    public boolean isBasicChannel() {
        if (this.mSession.getReader().getSEService() == null || !this.mSession.getReader().getSEService().isConnected()) {
            throw new IllegalStateException("service not connected to system");
        }
        ISmartcardServiceChannel iSmartcardServiceChannel = this.mChannel;
        if (iSmartcardServiceChannel == null) {
            throw new IllegalStateException("channel must not be null");
        }
        try {
            return iSmartcardServiceChannel.isBasicChannel();
        } catch (RemoteException e11) {
            throw new IllegalStateException(e11.getMessage());
        }
    }

    public boolean isClosed() {
        if (this.mSession.getReader().getSEService() == null || !this.mSession.getReader().getSEService().isConnected()) {
            throw new IllegalStateException("service not connected to system");
        }
        ISmartcardServiceChannel iSmartcardServiceChannel = this.mChannel;
        if (iSmartcardServiceChannel == null) {
            throw new IllegalStateException("channel must not be null");
        }
        try {
            return iSmartcardServiceChannel.isClosed();
        } catch (RemoteException e11) {
            throw new IllegalStateException(e11.getMessage());
        }
    }

    public boolean selectNext() throws IllegalStateException, UnsupportedOperationException, IOException {
        boolean zSelectNext;
        if (this.mSession.getReader().getSEService() == null || !this.mSession.getReader().getSEService().isConnected()) {
            throw new IllegalStateException("service not connected to system");
        }
        ISmartcardServiceChannel iSmartcardServiceChannel = this.mChannel;
        if (iSmartcardServiceChannel == null) {
            throw new IllegalStateException("channel must not be null");
        }
        try {
            if (iSmartcardServiceChannel.isClosed()) {
                throw new IllegalStateException("channel is closed");
            }
            synchronized (this.mLock) {
                try {
                    SmartcardError smartcardError = new SmartcardError();
                    zSelectNext = this.mChannel.selectNext(smartcardError);
                    if (smartcardError.isSet()) {
                        smartcardError.throwException();
                    }
                } catch (RemoteException e11) {
                    throw new IllegalStateException(e11.getMessage());
                }
            }
            return zSelectNext;
        } catch (RemoteException e12) {
            throw new IllegalStateException(e12.getMessage());
        }
    }

    public byte[] transmit(byte[] bArr) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException, NullPointerException {
        byte[] bArrTransmit;
        if (this.mSession.getReader().getSEService() == null || !this.mSession.getReader().getSEService().isConnected()) {
            throw new IllegalStateException("service not connected to system");
        }
        if (this.mChannel == null) {
            throw new IllegalStateException("channel must not be null");
        }
        synchronized (this.mLock) {
            try {
                SmartcardError smartcardError = new SmartcardError();
                bArrTransmit = this.mChannel.transmit(bArr, smartcardError);
                if (smartcardError.isSet()) {
                    smartcardError.throwException();
                }
            } catch (RemoteException e11) {
                throw new IllegalStateException(e11.getMessage());
            }
        }
        return bArrTransmit;
    }

    public Channel(Session session, ISmartcardServiceChannel iSmartcardServiceChannel) {
        this.mSession = session;
        this.mChannel = iSmartcardServiceChannel;
    }
}
