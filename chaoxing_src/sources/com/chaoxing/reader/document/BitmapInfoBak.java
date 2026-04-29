package com.chaoxing.reader.document;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BitmapInfoBak {
    public static boolean BITMAP_USE_BYTE = true;
    private Bitmap bmp;
    private byte[] datas;
    private String endRecord;
    private String footer;
    private String header;
    private int height;
    private int index;
    private String mSaveDir;
    private PageWordInfo pwi;
    private int type;
    private int width;

    public BitmapInfoBak() {
        this.bmp = null;
        this.pwi = null;
        this.endRecord = "";
        this.mSaveDir = "";
        this.index = 0;
        this.type = 6;
        this.width = 0;
        this.height = 0;
    }

    public void recycle() {
        this.datas = null;
        Bitmap bitmap = this.bmp;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.bmp.recycle();
            this.bmp = null;
        }
        if (this.pwi != null) {
            this.pwi = null;
        }
        this.index = 0;
        System.gc();
    }

    private Bitmap decodeBitmapByArray(byte[] imgData, Bitmap.Config cfg) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int length = imgData.length;
        options.inJustDecodeBounds = false;
        options.inDither = false;
        options.inPurgeable = true;
        if (cfg == null) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        } else {
            options.inPreferredConfig = cfg;
        }
        return NBSBitmapFactoryInstrumentation.decodeByteArray(imgData, 0, length, options);
    }

    private Bitmap loadFile(String fileName) {
        File file = new File(fileName);
        FileInputStream fileInputStream = null;
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileName);
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        }
        return NBSBitmapFactoryInstrumentation.decodeStream(fileInputStream);
    }

    private void saveBitmap(Bitmap srcBitmap, String fileName) throws IOException {
        FileOutputStream fileOutputStream;
        File file = new File(fileName);
        file.createNewFile();
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            fileOutputStream = null;
        }
        srcBitmap.compress(Bitmap.CompressFormat.PNG, 80, fileOutputStream);
        if (fileOutputStream != null) {
            try {
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (IOException e12) {
                fileOutputStream.close();
                e12.printStackTrace();
            }
        }
    }

    public boolean deleteFile(String fileName) {
        File file = new File(fileName);
        if (file.exists() && file.isFile()) {
            return file.delete();
        }
        return true;
    }

    public String endRecord() {
        return this.endRecord;
    }

    public Bitmap getBitmap() {
        return BITMAP_USE_BYTE ? decodeBitmapByArray(this.datas, Bitmap.Config.RGB_565) : this.bmp;
    }

    public Bitmap getBitmapFile() {
        if (TextUtils.isEmpty(this.mSaveDir)) {
            return null;
        }
        return loadFile(this.mSaveDir);
    }

    public byte[] getByte() throws IOException {
        if (BITMAP_USE_BYTE) {
            return this.datas;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.bmp.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e11) {
            e11.printStackTrace();
            return byteArray;
        }
    }

    public byte[] getByteArray() {
        return this.datas;
    }

    public int getFileId() {
        return this.type;
    }

    public String getFooter() {
        return this.footer;
    }

    public String getHeader() {
        return this.header;
    }

    public int getHeight() {
        return this.height;
    }

    public int getIndex() {
        return this.index;
    }

    public int getPageType() {
        return this.type;
    }

    public PageWordInfo getPageWordInfo() {
        return this.pwi;
    }

    public String getSaveDirectory() {
        return this.mSaveDir;
    }

    public int getWidth() {
        return this.width;
    }

    public void setBitmapInfo(BitmapInfoBak bi2) {
        if (bi2 == null) {
            this.bmp = null;
            this.pwi = null;
            this.index = 0;
            this.type = 6;
            return;
        }
        this.bmp = bi2.bmp;
        this.pwi = bi2.pwi;
        this.index = bi2.index;
        this.type = bi2.type;
        this.datas = bi2.datas;
    }

    public void setBmp(Bitmap curBmp) throws IOException {
        if (curBmp != null) {
            this.width = curBmp.getWidth();
            this.height = curBmp.getHeight();
            if (!BITMAP_USE_BYTE) {
                this.bmp = curBmp;
                return;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            curBmp.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
            curBmp.recycle();
            this.datas = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (IOException e11) {
                C6335d.m22919d().mo22908e("BitmapInfo", "OutputStream close error:", e11);
            }
        }
    }

    public void setByteArray(byte[] barray) {
        this.datas = barray;
    }

    public void setEndRecord(String record) {
        this.endRecord = record;
    }

    public void setFileId(int id2) {
        this.type = id2;
    }

    public void setFooter(String footer) {
        this.footer = footer;
    }

    public void setHeader(String header) {
        this.header = header;
    }

    public void setIndex(int idx) {
        this.index = idx;
    }

    public void setPageType(int pType) {
        this.type = pType;
    }

    public void setPageWordInfo(PageWordInfo id2) {
        this.pwi = id2;
    }

    public String startRecord() {
        PageWordInfo pageWordInfo = this.pwi;
        return pageWordInfo == null ? "" : pageWordInfo.getFirstWordRecord();
    }

    public BitmapInfoBak(Bitmap curBmp, PageWordInfo curPwi, int curIndex) throws IOException {
        this.bmp = null;
        this.endRecord = "";
        this.mSaveDir = "";
        this.type = 6;
        this.width = 0;
        this.height = 0;
        this.pwi = curPwi;
        this.index = curIndex;
        setBmp(curBmp);
    }
}
