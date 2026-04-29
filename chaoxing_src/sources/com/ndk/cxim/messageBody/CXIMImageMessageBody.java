package com.ndk.cxim.messageBody;

import android.graphics.BitmapFactory;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMImageMessageBody extends CXIMMessageBody {
    public CXIMImageMessageBody() {
        super(1);
        this.messageBodyObj = CreateImgMessageBodyObj();
    }

    private native long CreateImgMessageBodyObj();

    private native String GetPathJni(long obj, int type);

    private native int GetPicWithHeightJni(long obj, int type);

    private native void SetPicLocalPathObj(long obj, String fileLocalPath);

    private native void SetPicWithHeightJni(long obj, int value, int type);

    public int getPicHeight() {
        return GetPicWithHeightJni(this.messageBodyObj, 2);
    }

    public String getPicLocalPath() {
        return GetPathJni(this.messageBodyObj, 1);
    }

    public String getPicUrl() {
        return GetPathJni(this.messageBodyObj, 2);
    }

    public int getPicWith() {
        return GetPicWithHeightJni(this.messageBodyObj, 1);
    }

    public int getThumbnailPicHeight() {
        return GetPicWithHeightJni(this.messageBodyObj, 4);
    }

    public String getThumbnailPicLocalPath() {
        return GetPathJni(this.messageBodyObj, 3);
    }

    public String getThumbnailPicUrl() {
        return GetPathJni(this.messageBodyObj, 4);
    }

    public int getThumbnailPicWith() {
        return GetPicWithHeightJni(this.messageBodyObj, 3);
    }

    public void setPicHeight(int height) {
        SetPicWithHeightJni(this.messageBodyObj, height, 2);
    }

    public void setPicWidth(int width) {
        SetPicWithHeightJni(this.messageBodyObj, width, 1);
    }

    public CXIMImageMessageBody(String imgFilePath) {
        super(1);
        this.messageBodyObj = CreateImgMessageBodyObj();
        setPicLocalPath(imgFilePath);
    }

    public void setPicLocalPath(String fileLocalPath) {
        String strSaveAs = SaveAs(fileLocalPath);
        C6335d.m22919d().mo22909i("cxim", "=====setPicLocalPath : " + strSaveAs);
        SetPicLocalPathObj(this.messageBodyObj, strSaveAs);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(fileLocalPath, options);
        setPicWidth(options.outWidth);
        setPicHeight(options.outHeight);
    }
}
