package com.landicorp.android.band.openmobileapi;

import android.util.Log;
import com.landicorp.android.band.openmobileapi.internal.ErrorStrings;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SEDiscovery {
    private static final String LOG_TAG = "SEDiscovery";
    private int mCounter;
    private Reader[] mReaders;
    private SERecognizer mRecognizer;
    private SEService mService;

    public Reader getFirstMatch() throws IllegalStateException, NullPointerException {
        Reader[] readers = this.mService.getReaders();
        this.mReaders = readers;
        if (readers == null || readers.length < 1) {
            this.mCounter = -1;
            return null;
        }
        this.mCounter = 0;
        try {
            return getNextMatch();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public Reader getNextMatch() throws IllegalStateException {
        if (this.mCounter == -1) {
            throw new IllegalStateException("getFirstMatch needs to be called before getNextMatch()");
        }
        while (true) {
            int i11 = this.mCounter;
            Reader[] readerArr = this.mReaders;
            if (i11 >= readerArr.length) {
                this.mCounter = -1;
                return null;
            }
            Reader reader = readerArr[i11];
            if (reader.isSecureElementPresent()) {
                try {
                    Session sessionOpenSession = reader.openSession();
                    if (this.mRecognizer.isMatching(sessionOpenSession)) {
                        sessionOpenSession.close();
                        this.mCounter++;
                        return reader;
                    }
                    sessionOpenSession.close();
                } catch (IOException e11) {
                    Log.e(LOG_TAG, "Session could not be opened, assume it is not matching", e11);
                } catch (IllegalArgumentException e12) {
                    Log.e(LOG_TAG, "If session is null, assume it is not matching", e12);
                }
            }
            this.mCounter++;
        }
    }

    public SEDiscovery(SEService sEService, SERecognizer sERecognizer) throws IllegalArgumentException {
        if (sEService != null) {
            if (sERecognizer != null) {
                this.mService = sEService;
                this.mRecognizer = sERecognizer;
                this.mCounter = -1;
                return;
            }
            throw new IllegalArgumentException(ErrorStrings.paramNull("recognizer"));
        }
        throw new IllegalArgumentException(ErrorStrings.paramNull("service"));
    }
}
