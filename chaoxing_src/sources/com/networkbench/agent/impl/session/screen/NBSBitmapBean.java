package com.networkbench.agent.impl.session.screen;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.networkbench.agent.impl.p403h.p404a.C29392h;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonArray;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSBitmapBean {
    private static final String TAG = "NBSAgent.NBSBitmapBean";
    public String bitMapPath;
    public volatile int count;
    public boolean drawPath;
    public boolean firstBean;
    String frame_ID;
    boolean frame_format;
    int frame_header_size;
    long frame_height;
    int frame_size;
    long frame_time;
    long frame_width;
    long height;
    Bitmap image_data;
    String sessionId;
    int userOperationSize;
    NBSScreenActionData user_operation_data;
    private List<NBSWebViewItem> webviewItems;
    long width;

    private NBSBitmapBean() {
        this.count = 0;
        this.firstBean = false;
        this.drawPath = false;
    }

    public boolean checkoutBitmap(NBSBitmapBean nBSBitmapBean) {
        return nBSBitmapBean == null || this.frame_time - nBSBitmapBean.frame_time > 750;
    }

    public void deletBitMap() {
        this.image_data = null;
    }

    public void setWidthAndHeight(int i11, int i12) {
        this.width = i11;
        this.height = i12;
    }

    public void addWebViewItem(NBSWebViewItem nBSWebViewItem) {
        if (nBSWebViewItem != null) {
            this.webviewItems.add(nBSWebViewItem);
        }
    }

    public NBSBitmapBean copyNBSBitmapBean() {
        NBSBitmapBean nBSBitmapBean = new NBSBitmapBean();
        nBSBitmapBean.firstBean = this.firstBean;
        nBSBitmapBean.frame_ID = this.frame_ID;
        nBSBitmapBean.frame_height = this.frame_height;
        nBSBitmapBean.frame_width = this.frame_width;
        nBSBitmapBean.sessionId = this.sessionId;
        nBSBitmapBean.frame_format = this.frame_format;
        nBSBitmapBean.frame_time = System.currentTimeMillis();
        nBSBitmapBean.frame_size = this.frame_size;
        nBSBitmapBean.bitMapPath = this.bitMapPath;
        nBSBitmapBean.userOperationSize = this.userOperationSize;
        nBSBitmapBean.user_operation_data = this.user_operation_data;
        nBSBitmapBean.webviewItems = this.webviewItems;
        return nBSBitmapBean;
    }

    public String getBitMapPath() {
        return this.bitMapPath;
    }

    public String getFrame_ID() {
        return this.frame_ID;
    }

    public Bitmap getImage_data() {
        return this.image_data;
    }

    public String getNBSScreenActionData() {
        NBSScreenActionData nBSScreenActionData = this.user_operation_data;
        nBSScreenActionData.scale = this.frame_width / this.width;
        return nBSScreenActionData.asJsonArray().toString();
    }

    public void setBitMapPath(String str) {
        this.bitMapPath = str;
    }

    public String toString() {
        return "NBSBitmapBean{frame_header_size=" + this.frame_header_size + ", frame_ID='" + this.frame_ID + "', frame_time=" + this.frame_time + ", frame_format=" + this.frame_format + ", frame_size=" + this.frame_size + ", frame_width=" + this.frame_width + ", frame_height=" + this.frame_height + ", image_data=" + this.image_data + ", bitMapPath='" + this.bitMapPath + "', userOperationSize=" + this.userOperationSize + ", user_operation_data=" + this.user_operation_data + '}';
    }

    public byte[] webviewItemsToByte() {
        JsonArray jsonArray = new JsonArray();
        Iterator<NBSWebViewItem> it = this.webviewItems.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJson());
        }
        if (jsonArray.size() == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[0];
        try {
            return jsonArray.toString().getBytes("utf-8");
        } catch (Throwable th2) {
            Logger.error(TAG, "error webviewItemsToByte", th2);
            return bArr;
        }
    }

    private String strToBinstr(String str) {
        String str2 = "";
        for (char c11 : str.toCharArray()) {
            str2 = str2 + Integer.toBinaryString(c11);
        }
        return str2;
    }

    public void setSessionID(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.sessionId = str;
        this.firstBean = true;
    }

    public NBSBitmapBean(long j11, C29392h c29392h) {
        this.count = 0;
        this.firstBean = false;
        this.drawPath = false;
        this.frame_time = j11;
        this.frame_format = true;
        String string = UUID.randomUUID().toString();
        this.frame_ID = string;
        this.user_operation_data = new NBSScreenActionData(string, c29392h);
        this.webviewItems = new CopyOnWriteArrayList();
    }
}
