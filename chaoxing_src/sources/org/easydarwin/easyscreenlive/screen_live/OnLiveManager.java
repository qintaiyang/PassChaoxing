package org.easydarwin.easyscreenlive.screen_live;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.google.gson.Gson;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.easydarwin.easyscreenlive.screen_live.utils.OnLiveInfo;
import org.easydarwin.easyscreenlive.screen_live.utils.Util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class OnLiveManager {
    public static List<OnLiveInfo> onLiveInfoList = new ArrayList();
    private final String TAG = "OnLiveManager";
    private int broadcastPort = 8765;
    private Context mContext;
    private ReceiveOnlineBroadcastThread receiveOnlineBroadcastThread;
    private SendOnlineBroadcastThread sendOnlineBroadcastThread;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ReceiveOnlineBroadcastThread extends Thread {
        public ReceiveOnlineBroadcastThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            try {
                DatagramPacket datagramPacket = new DatagramPacket(new byte[1024], 1024);
                DatagramSocket datagramSocket = new DatagramSocket(OnLiveManager.this.broadcastPort);
                while (OnLiveManager.this.receiveOnlineBroadcastThread != null) {
                    datagramSocket.receive(datagramPacket);
                    OnLiveManager.this.OnBroadcastCmd((OnLiveInfo) new Gson().m107935r(new String(Arrays.copyOfRange(datagramPacket.getData(), 0, datagramPacket.getLength())), OnLiveInfo.class));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SendOnlineBroadcastThread extends Thread {
        public SendOnlineBroadcastThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, IOException {
            while (OnLiveManager.this.sendOnlineBroadcastThread != null) {
                OnLiveManager.this.sendOnlineBroadcast();
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendOnlineBroadcast() throws IOException {
        try {
            InetAddress byName = InetAddress.getByName("255.255.255.255");
            DatagramSocket datagramSocket = new DatagramSocket();
            Gson gson = new Gson();
            OnLiveInfo onLiveInfo = new OnLiveInfo();
            onLiveInfo.setSrcIP(EasyScreenLiveAPI.liveRtspConfig.localIp);
            if (EasyScreenLiveAPI.liveRtspConfig.isRunning) {
                onLiveInfo.setCmd(2);
                onLiveInfo.setPushType(EasyScreenLiveAPI.liveRtspConfig.enableMulticast);
                onLiveInfo.setURL(EasyScreenLiveAPI.liveRtspConfig.URL);
            } else {
                onLiveInfo.setCmd(1);
                onLiveInfo.setPushType(0);
                onLiveInfo.setURL("");
            }
            byte[] bytes = gson.m107913D(onLiveInfo).getBytes();
            datagramSocket.send(new DatagramPacket(bytes, bytes.length, byName, this.broadcastPort));
            datagramSocket.close();
        } catch (IOException e11) {
            C6335d.m22919d().mo22909i("OnLiveManager", "sendOnlineBroadcast fail:");
            e11.printStackTrace();
        }
    }

    public void create() {
        EasyScreenLiveAPI.liveRtspConfig.localIp = Util.getLocalIpAddress(this.mContext);
        SendOnlineBroadcastThread sendOnlineBroadcastThread = new SendOnlineBroadcastThread();
        this.sendOnlineBroadcastThread = sendOnlineBroadcastThread;
        sendOnlineBroadcastThread.start();
        ReceiveOnlineBroadcastThread receiveOnlineBroadcastThread = new ReceiveOnlineBroadcastThread();
        this.receiveOnlineBroadcastThread = receiveOnlineBroadcastThread;
        receiveOnlineBroadcastThread.start();
    }

    public void destory() throws InterruptedException {
        SendOnlineBroadcastThread sendOnlineBroadcastThread = this.sendOnlineBroadcastThread;
        if (sendOnlineBroadcastThread != null) {
            this.sendOnlineBroadcastThread = null;
            try {
                sendOnlineBroadcastThread.join();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        ReceiveOnlineBroadcastThread receiveOnlineBroadcastThread = this.receiveOnlineBroadcastThread;
        if (receiveOnlineBroadcastThread != null) {
            this.receiveOnlineBroadcastThread = null;
            try {
                receiveOnlineBroadcastThread.join();
            } catch (InterruptedException e12) {
                e12.printStackTrace();
            }
        }
    }

    public OnLiveManager(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnBroadcastCmd(OnLiveInfo onLiveInfo) {
        int cmd = onLiveInfo.getCmd();
        boolean z11 = true;
        if ((cmd == 1 || cmd == 2) && onLiveInfo.getSrcIP() != null && !onLiveInfo.getSrcIP().equals("")) {
            boolean z12 = true;
            boolean z13 = false;
            for (int i11 = 0; i11 < onLiveInfoList.size(); i11++) {
                if (onLiveInfoList.get(i11).getSrcIP().equals(onLiveInfo.getSrcIP())) {
                    if (onLiveInfoList.get(i11).getCmd() != onLiveInfo.getCmd()) {
                        onLiveInfoList.set(i11, onLiveInfo);
                        z13 = true;
                    }
                    onLiveInfoList.get(i11).setDelTime(System.currentTimeMillis() + 5000);
                    z12 = false;
                }
            }
            if (z12) {
                onLiveInfo.setDelTime(System.currentTimeMillis() + 5000);
                onLiveInfoList.add(onLiveInfo);
            } else {
                z11 = z13;
            }
            if (z11) {
                updateOnliveListView();
            }
        }
    }

    private void updateOnliveListView() {
        C6335d.m22919d().mo22907e("OnLiveManager", "========updateOnliveListView");
    }

    public void onTimerUpdateOnliveListView() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int size = onLiveInfoList.size();
        int i11 = 0;
        boolean z11 = false;
        while (i11 < size) {
            if (onLiveInfoList.get(i11).getDelTime() < jCurrentTimeMillis) {
                onLiveInfoList.remove(i11);
                size--;
                i11--;
                z11 = true;
            }
            i11++;
        }
        if (z11) {
            updateOnliveListView();
        }
    }
}
