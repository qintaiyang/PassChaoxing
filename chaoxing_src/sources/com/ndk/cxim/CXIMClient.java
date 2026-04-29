package com.ndk.cxim;

import com.ndk.cxim.group.CXIMGroupManager;
import com.ndk.cxim.room.CXIMChatRoomManager;
import java.io.Serializable;
import p753lz.InterfaceC37576b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMClient implements Serializable {
    private static volatile CXIMClient client;
    public CXIMChatManager chatManager;
    public CXIMChatRoomManager chatRoomManager;
    public CXIMConfig config;
    public CXIMGroupManager groupManager;
    public InterfaceC37576b delegate = null;
    private long clientObj = CreateClient();

    private native long CreateClient();

    private native void DeleteClient(long obj);

    private native void InitObj(long obj, CXIMConfig config);

    private native boolean LoginObj(long obj, String strUid);

    private native boolean LogoutObj(long obj);

    private native void SetIsAutoLoginObj(long obj, boolean isAuto);

    private native boolean isConnectObj(long obj);

    private native String versionjni();

    static {
        System.out.println("开始加载类库cxim。。。");
        System.loadLibrary("curl");
        System.loadLibrary("cxim");
        System.out.println("结束加载类库cxim。。。");
    }

    private void DisConnectState(int state) {
        InterfaceC37576b interfaceC37576b = this.delegate;
        if (interfaceC37576b != null) {
            interfaceC37576b.mo32980a(state);
        }
    }

    private void LostConnect() {
        InterfaceC37576b interfaceC37576b = this.delegate;
        if (interfaceC37576b != null) {
            interfaceC37576b.mo32981b();
        }
    }

    private void OnConnectState(int state) {
        InterfaceC37576b interfaceC37576b = this.delegate;
        if (interfaceC37576b != null) {
            interfaceC37576b.mo32982c(state);
        }
    }

    public static CXIMClient getInstance() {
        if (client == null) {
            synchronized (CXIMClient.class) {
                try {
                    if (client == null) {
                        client = new CXIMClient();
                    }
                } finally {
                }
            }
        }
        return client;
    }

    public void init(CXIMConfig config) {
        InitObj(this.clientObj, config);
        this.chatManager = new CXIMChatManager(this);
        this.chatRoomManager = new CXIMChatRoomManager(this);
        if (config.fileDir.substring(r0.length() - 2, config.fileDir.length() - 1) != "/") {
            config.fileDir += "/";
        }
        this.config = config;
    }

    public boolean isConnect() {
        return isConnectObj(this.clientObj);
    }

    public boolean login(String strUid) {
        return LoginObj(this.clientObj, strUid);
    }

    public boolean logout() {
        return LogoutObj(this.clientObj);
    }

    public void setIsAutoLoginObj(boolean isAuto) {
        SetIsAutoLoginObj(this.clientObj, isAuto);
    }

    private CXIMClient() {
    }

    public String version() {
        return versionjni();
    }
}
