package com.landicorp.android.band.openmobileapi;

import android.os.RemoteException;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceReader;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession;
import com.landicorp.android.band.openmobileapi.service.SmartcardError;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Reader {
    private final Object mLock = new Object();
    private final String mName;
    private ISmartcardServiceReader mReader;
    private final SEService mService;

    public void closeSessions() {
        SEService sEService = this.mService;
        if (sEService == null || !sEService.isConnected()) {
            throw new IllegalStateException("service is not connected");
        }
        synchronized (this.mLock) {
            try {
                try {
                    this.mReader.closeSessions(new SmartcardError());
                } catch (RemoteException e11) {
                    throw new IllegalStateException(e11.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String getName() {
        return this.mName;
    }

    public SEService getSEService() {
        return this.mService;
    }

    public boolean isSecureElementPresent() {
        SEService sEService = this.mService;
        if (sEService == null || !sEService.isConnected()) {
            throw new IllegalStateException("service is not connected");
        }
        try {
            return this.mReader.isSecureElementPresent();
        } catch (RemoteException e11) {
            throw new IllegalStateException(e11.getMessage());
        }
    }

    public Session openSession() throws IOException {
        Session session;
        SEService sEService = this.mService;
        if (sEService == null || !sEService.isConnected()) {
            throw new IllegalStateException("service is not connected");
        }
        synchronized (this.mLock) {
            try {
                try {
                    SmartcardError smartcardError = new SmartcardError();
                    ISmartcardServiceSession iSmartcardServiceSessionOpenSession = this.mReader.openSession(smartcardError);
                    if (smartcardError.isSet()) {
                        smartcardError.throwException();
                    }
                    session = new Session(iSmartcardServiceSessionOpenSession, this);
                } catch (RemoteException e11) {
                    throw new IOException(e11.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return session;
    }

    public Reader(SEService sEService, ISmartcardServiceReader iSmartcardServiceReader, String str) {
        this.mName = str;
        this.mService = sEService;
        this.mReader = iSmartcardServiceReader;
    }
}
