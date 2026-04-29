package com.landicorp.android.band.openmobileapi;

import android.os.RemoteException;
import android.util.Log;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceChannel;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession;
import com.landicorp.android.band.openmobileapi.service.SmartcardError;
import java.io.IOException;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Session {
    private final Object mLock = new Object();
    private final Reader mReader;
    private final ISmartcardServiceSession mSession;

    public Channel openBasicChannel(byte[] bArr, byte b11) throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, IllegalArgumentException, NoSuchElementException {
        if (this.mReader.getSEService() == null || !this.mReader.getSEService().isConnected()) {
            throw new IllegalStateException("service not connected to system");
        }
        if (this.mSession == null) {
            throw new IllegalStateException("service session is null");
        }
        if (getReader() == null) {
            throw new IllegalStateException("reader must not be null");
        }
        synchronized (this.mLock) {
            try {
                SmartcardError smartcardError = new SmartcardError();
                ISmartcardServiceChannel iSmartcardServiceChannelOpenBasicChannel = this.mSession.openBasicChannel(bArr, b11, this.mReader.getSEService().getCallback(), smartcardError);
                if (smartcardError.isSet()) {
                    smartcardError.throwException();
                }
                if (iSmartcardServiceChannelOpenBasicChannel == null) {
                    return null;
                }
                return new Channel(this, iSmartcardServiceChannelOpenBasicChannel);
            } catch (RemoteException e11) {
                throw new IllegalStateException(e11.getMessage());
            }
        }
    }

    public Channel openLogicalChannel(byte[] bArr, byte b11) throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, IllegalArgumentException, NoSuchElementException {
        if (this.mReader.getSEService() == null || !this.mReader.getSEService().isConnected()) {
            throw new IllegalStateException("service not connected to system");
        }
        if (this.mSession == null) {
            throw new IllegalStateException("service session is null");
        }
        if (getReader() == null) {
            throw new IllegalStateException("reader must not be null");
        }
        synchronized (this.mLock) {
            try {
                SmartcardError smartcardError = new SmartcardError();
                ISmartcardServiceChannel iSmartcardServiceChannelOpenLogicalChannel = this.mSession.openLogicalChannel(bArr, b11, this.mReader.getSEService().getCallback(), smartcardError);
                if (smartcardError.isSet()) {
                    smartcardError.throwException();
                }
                if (iSmartcardServiceChannelOpenLogicalChannel == null) {
                    return null;
                }
                return new Channel(this, iSmartcardServiceChannelOpenLogicalChannel);
            } catch (RemoteException e11) {
                throw new IllegalStateException(e11.getMessage());
            }
        }
    }

    public void close() {
        SmartcardError smartcardError;
        if (this.mReader.getSEService() == null || !this.mReader.getSEService().isConnected()) {
            throw new IllegalStateException("service not connected to system");
        }
        if (this.mSession != null) {
            synchronized (this.mLock) {
                try {
                    smartcardError = new SmartcardError();
                    this.mSession.close(smartcardError);
                } catch (Exception e11) {
                    Log.e(getClass().getSimpleName(), "Error closing session", e11);
                }
                if (smartcardError.isSet()) {
                    smartcardError.throwException();
                }
            }
        }
    }

    public void closeChannels() {
        SmartcardError smartcardError;
        if (this.mReader.getSEService() == null || !this.mReader.getSEService().isConnected()) {
            throw new IllegalStateException("service not connected to system");
        }
        if (this.mSession != null) {
            synchronized (this.mLock) {
                try {
                    smartcardError = new SmartcardError();
                    this.mSession.closeChannels(smartcardError);
                } catch (Exception e11) {
                    Log.e(getClass().getSimpleName(), "Error closing channels", e11);
                }
                if (smartcardError.isSet()) {
                    smartcardError.throwException();
                }
            }
        }
    }

    public byte[] getATR() {
        if (this.mReader.getSEService() == null || !this.mReader.getSEService().isConnected()) {
            throw new IllegalStateException("service not connected to system");
        }
        ISmartcardServiceSession iSmartcardServiceSession = this.mSession;
        if (iSmartcardServiceSession == null) {
            throw new IllegalStateException("service session is null");
        }
        try {
            return iSmartcardServiceSession.getAtr();
        } catch (RemoteException e11) {
            throw new IllegalStateException(e11.getMessage());
        }
    }

    public Reader getReader() {
        return this.mReader;
    }

    public boolean isClosed() {
        try {
            ISmartcardServiceSession iSmartcardServiceSession = this.mSession;
            if (iSmartcardServiceSession != null) {
                return iSmartcardServiceSession.isClosed();
            }
            return true;
        } catch (RemoteException e11) {
            throw new IllegalStateException(e11.getMessage());
        }
    }

    public Session(ISmartcardServiceSession iSmartcardServiceSession, Reader reader) {
        this.mReader = reader;
        this.mSession = iSmartcardServiceSession;
    }

    public Channel openBasicChannel(byte[] bArr) throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, IllegalArgumentException, NoSuchElementException {
        return openBasicChannel(bArr, (byte) 0);
    }

    public Channel openLogicalChannel(byte[] bArr) throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, IllegalArgumentException, NoSuchElementException {
        return openLogicalChannel(bArr, (byte) 0);
    }
}
