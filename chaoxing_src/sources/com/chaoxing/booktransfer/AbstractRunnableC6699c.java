package com.chaoxing.booktransfer;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import p584ft.C33161u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.booktransfer.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractRunnableC6699c implements Runnable {
    private static final String TAG = "FileSend";
    private BroadcastReceiver bcr;
    protected DataInputStream dis;
    protected DataOutputStream dos;
    protected Book mBook;
    protected Context mContext;
    protected File mFile;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: nm */
    protected NotificationManager f20904nm;
    private ProgressInfo pInfo;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.booktransfer.c$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            C6335d.m22919d().mo22905d(AbstractRunnableC6699c.TAG, "action:" + action);
            if (InterfaceC6698b.f20883c.equals(action)) {
                Bundle extras = intent.getExtras();
                int i11 = extras.getInt("op", -1);
                if (AbstractRunnableC6699c.this.mBook.ssid.equals(extras.getString("ssid")) && i11 == 11) {
                    AbstractRunnableC6699c.this.cancelSend();
                }
            }
        }
    }

    public AbstractRunnableC6699c(Book book, Context context) {
        this.mContext = context;
        this.mBook = book;
        String str = book.bookPath;
        if (str == null || "".equals(str.trim())) {
            book.bookPath = C33161u.m134739t(context, book).getAbsolutePath();
        }
        ProgressInfo progressInfo = new ProgressInfo();
        this.pInfo = progressInfo;
        progressInfo.setSsid(this.mBook.ssid);
        this.pInfo.setBookTitle(this.mBook.title);
        this.pInfo.setTransfer_direction(0);
        this.f20904nm = (NotificationManager) context.getSystemService("notification");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(InterfaceC6698b.f20883c);
        this.bcr = new a();
        LocalBroadcastManager.getInstance(this.mContext).registerReceiver(this.bcr, intentFilter);
    }

    public abstract void closeSocket();

    public abstract void createConn() throws Exception;

    private void notifySending() {
        Intent intent = new Intent();
        intent.setAction("com.chaoxing.booktransfer.TransferProgressActivity");
        this.f20904nm.notify(this.mBook.hashCode(), new NotificationCompat.Builder(this.mContext, NotificationChannelInfo.CHANNEL_DEFAULT.getChannelId()).setSmallIcon(C25727R.drawable.bookicon).setTicker(this.mContext.getString(C25727R.string.click_show_send_progress, this.mBook.title)).setContentTitle(this.mContext.getString(C25727R.string.book_send)).setContentText(this.mContext.getString(C25727R.string.click_show_send_progress, this.mBook.title)).setContentIntent(PendingIntent.getActivity(this.mContext, this.mBook.hashCode(), intent, 134217728)).setOngoing(false).setDefaults(-1).setAutoCancel(true).build());
    }

    public void closeConn() throws IOException {
        DataInputStream dataInputStream = this.dis;
        if (dataInputStream != null) {
            try {
                dataInputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        DataOutputStream dataOutputStream = this.dos;
        if (dataOutputStream != null) {
            try {
                dataOutputStream.close();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
    }

    public void notifyFail() {
        this.f20904nm.notify(this.mBook.hashCode(), new NotificationCompat.Builder(this.mContext, NotificationChannelInfo.CHANNEL_DEFAULT.getChannelId()).setSmallIcon(C25727R.drawable.bookicon).setTicker(this.mContext.getString(C25727R.string.file_send_fail, this.mBook.title)).setContentTitle(this.mContext.getString(C25727R.string.send_fail)).setContentText(this.mContext.getString(C25727R.string.file_send_fail, this.mBook.title)).setContentIntent(PendingIntent.getActivity(this.mContext, this.mBook.hashCode(), new Intent(), 134217728)).setOngoing(false).setDefaults(-1).setAutoCancel(true).build());
        Intent intent = new Intent();
        intent.setAction(InterfaceC6698b.f20881a);
        Bundle bundle = new Bundle();
        bundle.putSerializable("pInfo", this.pInfo);
        bundle.putInt("op", 14);
        intent.putExtras(bundle);
        LocalBroadcastManager.getInstance(this.mContext).sendBroadcast(intent);
    }

    public void notifyOver() {
        this.f20904nm.notify(this.mBook.hashCode(), new NotificationCompat.Builder(this.mContext, NotificationChannelInfo.CHANNEL_DEFAULT.getChannelId()).setSmallIcon(C25727R.drawable.bookicon).setTicker(this.mContext.getString(C25727R.string.file_send_over, this.mBook.title)).setContentTitle(this.mContext.getString(C25727R.string.send_over)).setContentText(this.mContext.getString(C25727R.string.file_send_over, this.mBook.title)).setContentIntent(PendingIntent.getActivity(this.mContext, this.mBook.hashCode(), new Intent(), 134217728)).setOngoing(false).setDefaults(-1).setAutoCancel(true).build());
        Intent intent = new Intent();
        intent.setAction(InterfaceC6698b.f20881a);
        Bundle bundle = new Bundle();
        bundle.putSerializable("pInfo", this.pInfo);
        bundle.putInt("op", 12);
        intent.putExtras(bundle);
        LocalBroadcastManager.getInstance(this.mContext).sendBroadcast(intent);
    }

    public boolean sendBook() throws Exception {
        this.dos.writeInt(2);
        this.dos.writeUTF(C6697a.m24504d(this.mBook));
        int i11 = this.dis.readInt();
        if (i11 == 1) {
            File file = new File(this.mBook.bookPath);
            this.mFile = file;
            long length = file.length();
            this.dos.writeLong(length);
            this.pInfo.setBookSize((int) length);
            byte[] bArr = new byte[1000];
            FileInputStream fileInputStream = new FileInputStream(this.mFile);
            notifySending();
            Intent intent = new Intent();
            intent.setAction(InterfaceC6698b.f20881a);
            Bundle bundle = new Bundle();
            bundle.putInt("op", 13);
            bundle.putSerializable("pInfo", this.pInfo);
            long j11 = 0;
            int i12 = 0;
            while (true) {
                int i13 = fileInputStream.read(bArr);
                if (i13 == -1) {
                    break;
                }
                this.dos.write(bArr, 0, i13);
                j11 += i13;
                if (i12 % 12 == 0) {
                    this.pInfo.setCurProgress((int) j11);
                    intent.putExtras(bundle);
                    LocalBroadcastManager.getInstance(this.mContext).sendBroadcast(intent);
                }
                i12++;
            }
            fileInputStream.close();
            if (this.dis.readInt() != 12) {
                throw new Exception("accept fail!");
            }
            C6335d.m22919d().mo22905d(TAG, "sendFileOver...");
        } else if (i11 == 2) {
            notifyFail();
            closeSocket();
            return false;
        }
        closeSocket();
        return true;
    }

    public void sendCover() throws IOException {
        File file = new File(this.mFile.getParentFile(), "Cover.jpg");
        if (file.isFile()) {
            this.dos.writeInt(3);
            this.dos.writeUTF(this.mBook.ssid);
            FileInputStream fileInputStream = new FileInputStream(file);
            long length = file.length();
            C6335d.m22919d().mo22905d(TAG, "coverSize:" + length);
            byte[] bArr = new byte[1000];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 == -1) {
                    break;
                } else {
                    this.dos.write(bArr, 0, i11);
                }
            }
            fileInputStream.close();
        } else {
            this.dos.writeInt(4);
            this.dos.writeUTF(this.mBook.ssid);
        }
        sendOver();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelSend() {
        closeSocket();
        try {
            Thread.sleep(500L);
            createConn();
            this.dos.writeInt(5);
            this.dos.writeUTF(this.mBook.ssid);
        } catch (Exception e11) {
            e11.printStackTrace();
        } finally {
            closeSocket();
        }
    }

    private void sendEnd() {
        C6335d.m22919d().mo22905d(TAG, "sendEnd......");
        if (this.bcr != null) {
            try {
                LocalBroadcastManager.getInstance(this.mContext).unregisterReceiver(this.bcr);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        closeSocket();
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        NBSRunnableInstrumentation.preRunMethod(this);
        C6335d.m22919d().mo22905d(TAG, "run......");
        if (this.dis != null && this.dos != null) {
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
                notifyFail();
                sendEnd();
            }
            if (!sendBook()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            Thread.sleep(1000L);
            createConn();
            sendCover();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public void sendOver() {
        notifyOver();
        sendEnd();
    }

    public AbstractRunnableC6699c() {
    }
}
