package com.networkbench.agent.impl.session.screen;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.networkbench.agent.impl.floatbtnmanager.C29357e;
import com.networkbench.agent.impl.p412j.C29468b;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSBitmapBeans {
    private static final String TAG = "NBSAgent.NBSGestureDetectorNBSBitmapBeans";
    private static NBSReplayManager replayManager = new NBSReplayManager();
    private final CopyOnWriteArrayList<NBSBitmapBean> bitmapBeans = new CopyOnWriteArrayList<>();
    long end_time;
    int header_size;
    long screenHeight;
    long screenWidth;
    String session_ID;
    long start_time;
    String video_ID;

    private void deleteDirectory(File[] fileArr) {
        if (fileArr.length == 0) {
            return;
        }
        for (File file : fileArr) {
            if (!file.isFile()) {
                deleteDirectory(file.listFiles());
            }
            file.delete();
        }
    }

    public static byte[] asBytes(UUID uuid) {
        return ByteBuffer.wrap(new byte[16]).order(ByteOrder.BIG_ENDIAN).putLong(uuid.getMostSignificantBits()).putLong(uuid.getLeastSignificantBits()).array();
    }

    private void clearAll() {
        this.bitmapBeans.clear();
        deleteDirectory(new File(C29357e.m118161a(C29705p.m119822v().m119833K()) + File.separator + "tingyunScreen").listFiles());
    }

    private void clearOneself() {
        this.bitmapBeans.clear();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C29357e.m118161a(C29705p.m119822v().m119833K()));
        String str = File.separator;
        sb2.append(str);
        sb2.append("tingyunScreen");
        sb2.append(str);
        sb2.append(this.session_ID);
        deleteDirectory(new File(sb2.toString()).listFiles());
    }

    public void addBitmapBean(NBSBitmapBean nBSBitmapBean) {
        if (nBSBitmapBean != null) {
            this.bitmapBeans.add(nBSBitmapBean);
        }
    }

    public ByteArrayOutputStream getOutputStream() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        int i11;
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            if (this.bitmapBeans.size() <= 0) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            byte[] bArrAsBytes = asBytes(UUID.fromString(this.session_ID));
            byte[] bArrAsBytes2 = asBytes(UUID.fromString(this.video_ID));
            byte[] bArrM118623a = C29468b.m118623a(C29705p.m119822v().m119916e(this.start_time));
            byte[] bArrM118623a2 = C29468b.m118623a(C29705p.m119822v().m119916e(this.end_time));
            byte[] bArrM118623a3 = C29468b.m118623a(this.screenWidth);
            byte[] bArrM118623a4 = C29468b.m118623a(this.screenHeight);
            int length = bArrAsBytes.length + bArrAsBytes2.length + bArrM118623a.length + bArrM118623a2.length + bArrM118623a3.length + bArrM118623a4.length;
            byteArrayOutputStream3.write(C29468b.m118622a(length));
            Logger.debug(TAG, "getOutputStream   bitmapBean   frame_header_size   headLength: " + length);
            byteArrayOutputStream3.write(bArrAsBytes);
            byteArrayOutputStream3.write(bArrAsBytes2);
            byteArrayOutputStream3.write(bArrM118623a);
            byteArrayOutputStream3.write(bArrM118623a2);
            byteArrayOutputStream3.write(bArrM118623a3);
            byteArrayOutputStream3.write(bArrM118623a4);
            char c11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (i12 < this.bitmapBeans.size()) {
                NBSBitmapBean nBSBitmapBean = this.bitmapBeans.get(i12);
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(nBSBitmapBean.bitMapPath);
                if (bitmapDecodeFile == null) {
                    Logger.debug(TAG, "NBSBitmapBean  getNBSScreenActionData  bitmap == null , : " + nBSBitmapBean.bitMapPath);
                } else {
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        bitmapDecodeFile.compress(Bitmap.CompressFormat.WEBP, 100, byteArrayOutputStream4);
                        byteArray = byteArrayOutputStream4.toByteArray();
                    } catch (Throwable th2) {
                        byteArrayOutputStream = byteArrayOutputStream2;
                        i11 = i12;
                        Logger.debug(TAG, "NBSBitmapBean  getNBSScreenActionData  error ;" + th2.getMessage());
                        i13++;
                    }
                    if (byteArray.length < 1024) {
                        Logger.debug(TAG, "NBSBitmapBean  getNBSScreenActionData  continue;   because bitmap size: " + byteArray.length);
                    } else {
                        byte[] bArrAsBytes3 = asBytes(UUID.fromString(nBSBitmapBean.frame_ID));
                        byte[] bArrM118623a5 = C29468b.m118623a(C29705p.m119822v().m119916e(nBSBitmapBean.frame_time));
                        byte[] bArr = new byte[1];
                        bArr[c11] = 1;
                        byte[] bArrM118623a6 = C29468b.m118623a(nBSBitmapBean.frame_width);
                        i11 = i12;
                        byte[] bArrM118623a7 = C29468b.m118623a(nBSBitmapBean.frame_height);
                        byteArrayOutputStream = byteArrayOutputStream2;
                        try {
                            int length2 = bArrAsBytes3.length + bArrM118623a5.length + 1 + bArrM118623a6.length + bArrM118623a7.length;
                            Logger.debug(TAG, "getOutputStream   bitmapBean   frame_header_size   length: " + length2);
                            byteArrayOutputStream3.write(C29468b.m118622a(length2));
                            byteArrayOutputStream3.write(bArrAsBytes3);
                            byteArrayOutputStream3.write(bArrM118623a5);
                            byteArrayOutputStream3.write(bArr);
                            byteArrayOutputStream3.write(bArrM118623a6);
                            byteArrayOutputStream3.write(bArrM118623a7);
                            byteArrayOutputStream3.write(C29468b.m118622a(byteArray.length));
                            byteArrayOutputStream3.write(byteArray);
                            byte[] bytes = nBSBitmapBean.getNBSScreenActionData().getBytes("utf-8");
                            byteArrayOutputStream3.write(C29468b.m118622a(bytes.length));
                            byteArrayOutputStream3.write(bytes);
                            byte[] bArrWebviewItemsToByte = nBSBitmapBean.webviewItemsToByte();
                            byteArrayOutputStream3.write(C29468b.m118622a(bArrWebviewItemsToByte.length));
                            byteArrayOutputStream3.write(bArrWebviewItemsToByte);
                            byteArrayOutputStream4.close();
                            i12 = i11 + 1;
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            c11 = 0;
                        } catch (IOException e11) {
                            e = e11;
                            Logger.debug(TAG, "getOutputStream  ex: " + e.getMessage());
                            return byteArrayOutputStream;
                        }
                    }
                }
                i13++;
                byteArrayOutputStream = byteArrayOutputStream2;
                i11 = i12;
                i12 = i11 + 1;
                byteArrayOutputStream2 = byteArrayOutputStream;
                c11 = 0;
            }
            byteArrayOutputStream = byteArrayOutputStream2;
            if (i13 == this.bitmapBeans.size()) {
                return byteArrayOutputStream;
            }
            byteArrayOutputStream3.close();
            return byteArrayOutputStream3;
        } catch (IOException e12) {
            e = e12;
            byteArrayOutputStream = byteArrayOutputStream2;
        }
    }

    public String getVideoId() {
        return this.video_ID;
    }

    public boolean isReplayCanCollecion() {
        return replayManager.canShotBitmap();
    }

    public void pauseVideo() {
        replayManager.pauseVideo();
    }

    public void resumeVideo() {
        replayManager.resumeVideo();
    }

    public void startVideo() {
        replayManager.startVideo();
    }

    public void stopVideo() {
        replayManager.stopVideo();
    }

    public NBSBitmapBeans(int i11, int i12, String str, String str2) {
        this.screenWidth = i11;
        this.screenHeight = i12;
        this.session_ID = str;
        this.video_ID = str2;
    }

    public byte[] getSendData(boolean z11) {
        UUID uuid;
        ByteArrayOutputStream outputStream;
        if (!C29705p.m119822v().m119954m() || this.bitmapBeans.size() <= 0) {
            return null;
        }
        try {
            NBSBitmapBean nBSBitmapBean = this.bitmapBeans.get(0);
            if (nBSBitmapBean != null) {
                this.start_time = nBSBitmapBean.frame_time;
                this.end_time = this.bitmapBeans.get(r0.size() - 1).frame_time;
            }
            outputStream = getOutputStream();
            if (z11) {
                clearOneself();
            } else {
                clearAll();
            }
        } catch (Throwable unused) {
            uuid = new UUID(C29682ag.m119599a().nextLong(), C29682ag.m119599a().nextLong());
        }
        if (outputStream != null) {
            byte[] byteArray = outputStream.toByteArray();
            this.video_ID = new UUID(C29682ag.m119599a().nextLong(), C29682ag.m119599a().nextLong()).toString();
            return byteArray;
        }
        uuid = new UUID(C29682ag.m119599a().nextLong(), C29682ag.m119599a().nextLong());
        this.video_ID = uuid.toString();
        return null;
    }
}
