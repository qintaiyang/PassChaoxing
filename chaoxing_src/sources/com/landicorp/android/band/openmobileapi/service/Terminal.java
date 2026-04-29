package com.landicorp.android.band.openmobileapi.service;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.RemoteException;
import android.util.Log;
import com.landicorp.android.band.openmobileapi.LDBTOMATerminal;
import com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService;
import com.landicorp.android.band.openmobileapi.internal.Util;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceCallback;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceReader;
import com.landicorp.android.band.openmobileapi.service.Session;
import com.landicorp.android.band.openmobileapi.service.security.AccessControlEnforcer;
import com.landicorp.android.band.openmobileapi.service.security.ChannelAccess;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.io.PrintWriter;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Terminal {
    private AccessControlEnforcer mAccessControlEnforcer;
    private CallBack mCallBack;
    private Context mContext;
    InitialiseTask mInitialiseTask;
    private final String mName;
    private ILDTerminalService mTerminalService;
    private final ArrayList<Session> mSessions = new ArrayList<>();
    private final Object mLock = new Object();
    private boolean mIsDefaultApplicationSelectedOnBasicChannel = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CallBack {
        void terminalConnectFailed();

        void terminalConnectSuccess();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class InitialiseTask extends AsyncTask<Void, Void, Void> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private InitialiseTask() {
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Void doInBackground(Void... voidArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidDoInBackground2 = doInBackground2(voidArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidDoInBackground2;
        }

        public /* synthetic */ InitialiseTask(Terminal terminal, InitialiseTask initialiseTask) {
            this();
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Void doInBackground2(Void... voidArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Terminal.this.initializeAccessControl(false);
            } catch (Exception unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Void r22) {
            super.onPostExecute((InitialiseTask) r22);
            Terminal.this.mInitialiseTask = null;
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SmartcardServiceReader extends ISmartcardServiceReader.Stub {
        private SmartcardServiceReader() {
        }

        public /* synthetic */ SmartcardServiceReader(Terminal terminal, SmartcardServiceReader smartcardServiceReader) {
            this();
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceReader
        public void closeSessions(SmartcardError smartcardError) throws RemoteException, IllegalArgumentException {
            try {
                Terminal.this.closeSessions();
            } catch (Exception e11) {
                Log.e("SmartcardService", "Error during closeSessions()", e11);
                smartcardError.set(e11);
            }
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceReader
        public boolean isSecureElementPresent() throws RemoteException {
            return Terminal.this.isCardPresent();
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceReader
        public ISmartcardServiceSession openSession(SmartcardError smartcardError) throws RemoteException, IllegalArgumentException {
            try {
                return Terminal.this.openSession();
            } catch (Exception e11) {
                Log.e("SmartcardService", "Error during openSession()", e11);
                smartcardError.set(e11);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void closeSessions() throws Exception {
        while (this.mSessions.size() > 0) {
            this.mSessions.get(0).close();
        }
    }

    private boolean isSelectOnBasicChannel(byte[] bArr) {
        return (bArr[0] & 3) == 0 && (bArr[1] & 255) == 164 && (bArr[2] & 255) == 4;
    }

    private synchronized void resetAccessControl() {
        AccessControlEnforcer accessControlEnforcer = this.mAccessControlEnforcer;
        if (accessControlEnforcer != null) {
            accessControlEnforcer.reset();
        }
    }

    public synchronized boolean initializeAccessControl(boolean z11) {
        boolean zIsCardPresent;
        Log.i("SmartcardService", "Initializing Access Control");
        try {
            zIsCardPresent = isCardPresent();
        } catch (Exception unused) {
            zIsCardPresent = false;
        }
        if (!zIsCardPresent) {
            Log.i("SmartcardService", "NOT initializing Access Control for " + getName() + ": SE not present.");
            return true;
        }
        Log.i("SmartcardService", "Initializing Access Control for " + getName());
        if (z11) {
            resetAccessControl();
        }
        if (this.mAccessControlEnforcer == null) {
            this.mAccessControlEnforcer = new AccessControlEnforcer(this);
        }
        return this.mAccessControlEnforcer.initialize(true, new ISmartcardServiceCallback.Stub() { // from class: com.landicorp.android.band.openmobileapi.service.Terminal.2
        });
    }

    @Deprecated
    public synchronized byte[] transmit(byte[] bArr, int i11, int i12, int i13, String str) throws Exception {
        byte[] bArrInternalTransmit;
        try {
            bArrInternalTransmit = internalTransmit(bArr);
            if (bArrInternalTransmit.length >= 2) {
                int i14 = bArrInternalTransmit[bArrInternalTransmit.length - 2] & 255;
                if (i14 == 108) {
                    bArr[bArr.length - 1] = bArrInternalTransmit[bArrInternalTransmit.length - 1];
                    bArrInternalTransmit = internalTransmit(bArr);
                } else if (i14 == 97) {
                    byte[] bArr2 = new byte[5];
                    bArr2[0] = bArr[0];
                    bArr2[1] = -64;
                    byte[] bArrAppendResponse = new byte[bArrInternalTransmit.length - 2];
                    System.arraycopy(bArrInternalTransmit, 0, bArrAppendResponse, 0, bArrInternalTransmit.length - 2);
                    while (true) {
                        bArr2[4] = bArrInternalTransmit[bArrInternalTransmit.length - 1];
                        bArrInternalTransmit = internalTransmit(bArr2);
                        if (bArrInternalTransmit.length < 2 || bArrInternalTransmit[bArrInternalTransmit.length - 2] != 97) {
                            break;
                        }
                        bArrAppendResponse = Util.appendResponse(bArrAppendResponse, bArrInternalTransmit, bArrInternalTransmit.length - 2);
                    }
                    bArrInternalTransmit = Util.appendResponse(bArrAppendResponse, bArrInternalTransmit, bArrInternalTransmit.length);
                }
            }
            if (i11 > 0 && (bArrInternalTransmit == null || bArrInternalTransmit.length < i11)) {
                throw new IllegalStateException(Util.createMessage(str, "response too small"));
            }
            if (i13 != 0) {
                if (bArrInternalTransmit == null || bArrInternalTransmit.length < 2) {
                    throw new IllegalArgumentException(Util.createMessage(str, "SW1/2 not available"));
                }
                int i15 = ((bArrInternalTransmit[bArrInternalTransmit.length - 2] & 255) << 8) | (bArrInternalTransmit[bArrInternalTransmit.length - 1] & 255);
                if ((i15 & i13) != (i12 & i13)) {
                    throw new IllegalArgumentException(Util.createMessage(str, i15));
                }
            }
            if ("SELECT ON BASIC CHANNEL".equalsIgnoreCase(str)) {
                this.mIsDefaultApplicationSelectedOnBasicChannel = false;
            }
        } finally {
        }
        return bArrInternalTransmit;
    }

    public void dump(PrintWriter printWriter, String str) {
        printWriter.println(String.valueOf(str) + "SMARTCARD SERVICE TERMINAL: " + getName());
        printWriter.println();
        String str2 = String.valueOf(str) + "  ";
        StringBuilder sb2 = new StringBuilder(String.valueOf(str2));
        sb2.append("mIsConnected:");
        sb2.append(this.mTerminalService != null);
        printWriter.println(sb2.toString());
        printWriter.println();
        printWriter.println(String.valueOf(str2) + "List of open channels:");
        Iterator<Session> it = this.mSessions.iterator();
        while (it.hasNext()) {
            Session next = it.next();
            if (next != null && !next.isClosed()) {
                next.dump(printWriter, str2);
            }
        }
        printWriter.println();
        AccessControlEnforcer accessControlEnforcer = this.mAccessControlEnforcer;
        if (accessControlEnforcer != null) {
            accessControlEnforcer.dump(printWriter, str2);
        }
    }

    public AccessControlEnforcer getAccessControlEnforcer() {
        return this.mAccessControlEnforcer;
    }

    public byte[] getAtr() {
        ILDTerminalService iLDTerminalService = this.mTerminalService;
        return iLDTerminalService == null ? new byte[0] : iLDTerminalService.getAtr();
    }

    public Channel getBasicChannel() {
        Iterator<Session> it = this.mSessions.iterator();
        while (it.hasNext()) {
            Channel basicChannel = it.next().getBasicChannel();
            if (basicChannel != null) {
                return basicChannel;
            }
        }
        return null;
    }

    public SmartcardServiceReader getBinder() {
        return new SmartcardServiceReader(this, null);
    }

    public String getName() {
        return this.mName;
    }

    public void initSE() {
        ILDTerminalService iLDTerminalService = this.mTerminalService;
        if (iLDTerminalService == null) {
            return;
        }
        iLDTerminalService.initSE();
    }

    public void internalCloseLogicalChannel(int i11) throws Exception {
        if (i11 == 0) {
            try {
                transmit(new byte[]{0, -92, 4, 0, 0});
            } catch (Exception e11) {
                try {
                    Log.v("SmartcardService", "Close basic channel - Exception : " + e11.getLocalizedMessage());
                    if (getAccessControlEnforcer() != null) {
                        byte[] defaultAccessControlAid = AccessControlEnforcer.getDefaultAccessControlAid();
                        byte[] bArr = new byte[defaultAccessControlAid.length + 6];
                        bArr[0] = 0;
                        bArr[1] = -92;
                        bArr[2] = 4;
                        bArr[3] = 0;
                        bArr[4] = (byte) defaultAccessControlAid.length;
                        System.arraycopy(defaultAccessControlAid, 0, bArr, 5, defaultAccessControlAid.length);
                        transmit(bArr);
                    }
                } catch (NoSuchElementException unused) {
                }
            }
        }
        SmartcardError smartcardError = new SmartcardError();
        ILDTerminalService iLDTerminalService = this.mTerminalService;
        if (iLDTerminalService == null) {
            return;
        }
        iLDTerminalService.internalCloseLogicalChannel(i11, smartcardError);
        if (smartcardError.isSet()) {
            smartcardError.throwException();
        }
    }

    public OpenLogicalChannelResponse internalOpenLogicalChannel(byte[] bArr, byte b11) throws Exception {
        SmartcardError smartcardError = new SmartcardError();
        OpenLogicalChannelResponse openLogicalChannelResponseInternalOpenLogicalChannel = this.mTerminalService.internalOpenLogicalChannel(bArr, b11, smartcardError);
        if (smartcardError.isSet()) {
            smartcardError.throwException();
        }
        return openLogicalChannelResponseInternalOpenLogicalChannel;
    }

    public byte[] internalTransmit(byte[] bArr) throws Exception {
        SmartcardError smartcardError = new SmartcardError();
        ILDTerminalService iLDTerminalService = this.mTerminalService;
        if (iLDTerminalService == null) {
            return new byte[0];
        }
        byte[] bArrInternalTransmit = iLDTerminalService.internalTransmit(bArr, smartcardError);
        if (smartcardError.isSet()) {
            smartcardError.throwException();
        }
        return bArrInternalTransmit;
    }

    public boolean isCardPresent() {
        ILDTerminalService iLDTerminalService = this.mTerminalService;
        if (iLDTerminalService == null) {
            return false;
        }
        return iLDTerminalService.isCardPresent();
    }

    public boolean isDefaultApplicationSelectedOnBasicChannel() {
        return this.mIsDefaultApplicationSelectedOnBasicChannel;
    }

    public void sessionClosed(Session session) {
        this.mSessions.remove(session);
        if (this.mTerminalService != null && this.mSessions.size() == 0) {
            this.mTerminalService.uninitSE();
        }
    }

    public ChannelAccess setUpChannelAccess(PackageManager packageManager, byte[] bArr, String str) {
        AccessControlEnforcer accessControlEnforcer = this.mAccessControlEnforcer;
        if (accessControlEnforcer == null) {
            throw new AccessControlException("Access Control Enforcer not properly set up");
        }
        accessControlEnforcer.setPackageManager(packageManager);
        return this.mAccessControlEnforcer.setUpChannelAccess(bArr, str);
    }

    public byte[] simIOExchange(int i11, String str, byte[] bArr) throws Exception {
        SmartcardError smartcardError = new SmartcardError();
        ILDTerminalService iLDTerminalService = this.mTerminalService;
        return iLDTerminalService == null ? new byte[0] : iLDTerminalService.simIOExchange(i11, str, bArr, smartcardError);
    }

    public Terminal(Context context, String str, Class<?> cls, CallBack callBack) {
        this.mContext = context;
        this.mName = str;
        this.mCallBack = callBack;
        LDBTOMATerminal lDBTOMATerminal = new LDBTOMATerminal(this.mContext, new LDBTOMATerminal.CallBack() { // from class: com.landicorp.android.band.openmobileapi.service.Terminal.1
            @Override // com.landicorp.android.band.openmobileapi.LDBTOMATerminal.CallBack
            public void terminalConnectFailed() {
                Terminal.this.mCallBack.terminalConnectFailed();
                Terminal.this.mTerminalService = null;
                InitialiseTask initialiseTask = Terminal.this.mInitialiseTask;
                if (initialiseTask != null) {
                    initialiseTask.cancel(true);
                }
            }

            @Override // com.landicorp.android.band.openmobileapi.LDBTOMATerminal.CallBack
            public void terminalConnectSuccess(ILDTerminalService iLDTerminalService) {
                Terminal.this.mCallBack.terminalConnectSuccess();
                Terminal.this.mInitialiseTask = new InitialiseTask(Terminal.this, null);
                Terminal.this.mInitialiseTask.execute(new Void[0]);
            }
        });
        this.mTerminalService = lDBTOMATerminal;
        lDBTOMATerminal.connect();
    }

    public void onSmartcardServiceShutdown() {
        try {
            closeSessions();
        } catch (Exception e11) {
            Log.w("SmartcardService", "Error during closeSessions()", e11);
        }
        InitialiseTask initialiseTask = this.mInitialiseTask;
        if (initialiseTask != null) {
            initialiseTask.cancel(true);
        }
        ILDTerminalService iLDTerminalService = this.mTerminalService;
        if (iLDTerminalService == null) {
            return;
        }
        iLDTerminalService.disconnect();
    }

    public ISmartcardServiceSession openSession() throws Exception {
        Session.SmartcardServiceSession binder;
        if (isCardPresent()) {
            synchronized (this.mLock) {
                try {
                    AccessControlEnforcer accessControlEnforcer = this.mAccessControlEnforcer;
                    if (accessControlEnforcer == null || !accessControlEnforcer.isInitialized()) {
                        initializeAccessControl(false);
                    }
                    if (this.mTerminalService != null && this.mSessions.size() == 0) {
                        this.mTerminalService.initSE();
                    }
                    Session session = new Session(this, this.mContext);
                    this.mSessions.add(session);
                    binder = session.getBinder();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return binder;
        }
        throw new IOException("Secure Element is not presented.");
    }

    public synchronized byte[] transmit(byte[] bArr) throws Exception {
        byte[] bArrInternalTransmit;
        try {
            bArrInternalTransmit = internalTransmit(bArr);
            if (bArrInternalTransmit != null && bArrInternalTransmit.length >= 2) {
                int i11 = bArrInternalTransmit[bArrInternalTransmit.length - 2] & 255;
                int i12 = bArrInternalTransmit[bArrInternalTransmit.length - 1] & 255;
                if (i11 == 108) {
                    bArr[bArr.length - 1] = bArrInternalTransmit[bArrInternalTransmit.length - 1];
                    bArrInternalTransmit = internalTransmit(bArr);
                } else if (i11 == 97) {
                    do {
                        byte[] bArrInternalTransmit2 = internalTransmit(new byte[]{bArr[0], -64, 0, 0, (byte) i12});
                        int length = bArrInternalTransmit.length + bArrInternalTransmit2.length;
                        byte[] bArr2 = new byte[length - 2];
                        System.arraycopy(bArrInternalTransmit, 0, bArr2, 0, bArrInternalTransmit.length - 2);
                        System.arraycopy(bArrInternalTransmit2, 0, bArr2, bArrInternalTransmit.length - 2, bArrInternalTransmit2.length);
                        i11 = bArr2[length - 4] & 255;
                        i12 = bArr2[length - 3] & 255;
                        bArrInternalTransmit = bArr2;
                    } while (i11 == 97);
                }
                if (isSelectOnBasicChannel(bArr) && ((i11 == 144 && i12 == 0) || i11 == 98 || i11 == 99)) {
                    Log.d("SmartcardService", "Select on basic channel succeeded on reader " + getName());
                    this.mIsDefaultApplicationSelectedOnBasicChannel = false;
                }
            } else {
                throw new IOException("Unexpected response length");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return bArrInternalTransmit;
    }
}
