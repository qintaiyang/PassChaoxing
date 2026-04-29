package com.landicorp.android.band.openmobileapi.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import com.landicorp.android.band.openmobileapi.LDBTOMATerminal;
import com.landicorp.android.band.openmobileapi.service.ISmartcardService;
import com.landicorp.android.band.openmobileapi.service.Terminal;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class SmartcardService extends Service {
    public static final String LOG_TAG = "SmartcardService";
    private static final String TERMINAL_TYPE = "Landi USIM:SecureBT";
    private Map<String, Terminal> mTerminals = new TreeMap();
    final RemoteCallbackList<IRemoteTerminalConnectCallback> mCallbacks = new RemoteCallbackList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SmartcardServiceBinder extends ISmartcardService.Stub {
        private SmartcardServiceBinder() {
        }

        public /* synthetic */ SmartcardServiceBinder(SmartcardService smartcardService, SmartcardServiceBinder smartcardServiceBinder) {
            this();
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardService
        public void connectTerminal() throws RemoteException {
            SmartcardService.this.connectTerminal(new Terminal.CallBack() { // from class: com.landicorp.android.band.openmobileapi.service.SmartcardService.SmartcardServiceBinder.1
                @Override // com.landicorp.android.band.openmobileapi.service.Terminal.CallBack
                public void terminalConnectFailed() {
                    Log.v("SmartcardService", String.valueOf(Thread.currentThread().getName()) + " createTerminalsFailed");
                    int iBeginBroadcast = SmartcardService.this.mCallbacks.beginBroadcast();
                    for (int i11 = 0; i11 < iBeginBroadcast; i11++) {
                        try {
                            ((IRemoteTerminalConnectCallback) SmartcardService.this.mCallbacks.getBroadcastItem(i11)).remoteTerminalConnectFailed();
                        } catch (RemoteException unused) {
                        }
                    }
                    SmartcardService.this.mCallbacks.finishBroadcast();
                }

                @Override // com.landicorp.android.band.openmobileapi.service.Terminal.CallBack
                public void terminalConnectSuccess() {
                    Log.v("SmartcardService", String.valueOf(Thread.currentThread().getName()) + " createTerminalsSuccess");
                    int iBeginBroadcast = SmartcardService.this.mCallbacks.beginBroadcast();
                    for (int i11 = 0; i11 < iBeginBroadcast; i11++) {
                        try {
                            ((IRemoteTerminalConnectCallback) SmartcardService.this.mCallbacks.getBroadcastItem(i11)).remoteTerminalConnectSuccess();
                        } catch (RemoteException unused) {
                        }
                    }
                    SmartcardService.this.mCallbacks.finishBroadcast();
                }
            });
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardService
        public ISmartcardServiceReader getReader(String str, SmartcardError smartcardError) throws RemoteException, IllegalArgumentException {
            try {
                return SmartcardService.this.getReader(str);
            } catch (Exception e11) {
                Log.e("SmartcardService", "Error during getReader()", e11);
                smartcardError.set(e11);
                return null;
            }
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardService
        public String[] getReaders() throws RemoteException {
            return SmartcardService.this.createTerminalNamesList();
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardService
        public void registerTerminalConnectCallback(IRemoteTerminalConnectCallback iRemoteTerminalConnectCallback) throws RemoteException {
            if (iRemoteTerminalConnectCallback != null) {
                SmartcardService.this.mCallbacks.register(iRemoteTerminalConnectCallback);
            }
        }

        @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardService
        public void unregisterCallback(IRemoteTerminalConnectCallback iRemoteTerminalConnectCallback) throws RemoteException {
            if (iRemoteTerminalConnectCallback != null) {
                SmartcardService.this.mCallbacks.unregister(iRemoteTerminalConnectCallback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectTerminal(Terminal.CallBack callBack) {
        Map<String, Terminal> map = this.mTerminals;
        if (map == null || map.get(TERMINAL_TYPE) == null) {
            createTerminals(callBack);
        } else {
            callBack.terminalConnectSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] createTerminalNamesList() {
        ArrayList arrayList = new ArrayList(this.mTerminals.keySet());
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private void createTerminals(Terminal.CallBack callBack) {
        Log.v("SmartcardService", String.valueOf(Thread.currentThread().getName()) + " createTerminals");
        this.mTerminals.put(TERMINAL_TYPE, new Terminal(this, TERMINAL_TYPE, LDBTOMATerminal.class, callBack));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ISmartcardServiceReader getReader(String str) {
        if (str == null) {
            throw new NullPointerException("Reader must not be null");
        }
        Terminal terminal = this.mTerminals.get(str);
        if (terminal != null) {
            return terminal.getBinder();
        }
        throw new IllegalArgumentException("Unknown reader");
    }

    private Terminal[] getTerminalsOfType(String str) {
        ArrayList arrayList = new ArrayList();
        String str2 = String.valueOf(str) + 1;
        int i11 = 1;
        while (this.mTerminals.containsKey(str2)) {
            arrayList.add(this.mTerminals.get(str2));
            i11++;
            str2 = String.valueOf(str) + i11;
        }
        return (Terminal[]) arrayList.toArray(new Terminal[arrayList.size()]);
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("SMARTCARD SERVICE (dumpsys activity service org.simalliance.openmobileapi)");
        printWriter.println();
        printWriter.println("  List of terminals:");
        Iterator<Terminal> it = this.mTerminals.values().iterator();
        while (it.hasNext()) {
            printWriter.println("    " + it.next().getName());
        }
        printWriter.println();
        Iterator<Terminal> it2 = this.mTerminals.values().iterator();
        while (it2.hasNext()) {
            it2.next().dump(printWriter, "  ");
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Log.v("SmartcardService", String.valueOf(Thread.currentThread().getName()) + " smartcard service onBind");
        return new SmartcardServiceBinder(this, null);
    }

    @Override // android.app.Service
    public void onCreate() {
        Log.v("SmartcardService", String.valueOf(Thread.currentThread().getName()) + " smartcard service onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.v("SmartcardService", " smartcard service onDestroy ...");
        Iterator<Terminal> it = this.mTerminals.values().iterator();
        while (it.hasNext()) {
            it.next().onSmartcardServiceShutdown();
        }
        this.mCallbacks.kill();
        Log.v("SmartcardService", String.valueOf(Thread.currentThread().getName()) + " ... smartcard service onDestroy");
    }

    private int getIndexForTerminal(String str) {
        return getTerminalsOfType(str).length + 1;
    }
}
