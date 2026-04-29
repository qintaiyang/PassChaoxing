package com.chaoxing.mobile.intelligentclassroomfeitu.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.intelligentclassroomfeitu.service.ScreenService;
import com.heytap.mcssdk.C27099a;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScreenService extends Service {

    /* renamed from: a */
    public final ExecutorService f58344a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    public final Handler f58345b = new Handler();

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        this.f58344a.execute(new Runnable() { // from class: ui.a
            @Override // java.lang.Runnable
            public final void run() {
                ScreenService.m63081a(this.f147886a);
            }
        });
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m63081a(final ScreenService screenService) {
        DatagramSocket datagramSocket;
        screenService.getClass();
        DatagramPacket datagramPacket = null;
        try {
            byte[] bArr = new byte[256];
            datagramSocket = new DatagramSocket(7005);
            try {
                datagramPacket = new DatagramPacket(bArr, 256);
            } catch (SocketException e11) {
                e = e11;
                e.printStackTrace();
                while (!screenService.f58344a.isShutdown()) {
                    try {
                    } finally {
                        if (datagramSocket != null) {
                            datagramSocket.disconnect();
                            datagramSocket.close();
                        }
                    }
                }
            }
        } catch (SocketException e12) {
            e = e12;
            datagramSocket = null;
        }
        while (!screenService.f58344a.isShutdown()) {
            if (datagramSocket != null) {
                try {
                    datagramSocket.setSoTimeout(C27099a.f101999e);
                    datagramSocket.receive(datagramPacket);
                    final String str = new String(datagramPacket.getData(), 0, datagramPacket.getLength());
                    screenService.f58345b.post(new Runnable() { // from class: ui.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            ScreenService.m63082b(this.f147887a, str);
                        }
                    });
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m63082b(ScreenService screenService, String str) {
        screenService.getClass();
        Intent intent = new Intent();
        intent.setAction("screen_receiver");
        intent.putExtra("screen_info", str);
        screenService.sendBroadcast(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f58344a.shutdown();
    }
}
