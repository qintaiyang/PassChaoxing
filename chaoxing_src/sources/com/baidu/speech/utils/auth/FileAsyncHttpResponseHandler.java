package com.baidu.speech.utils.auth;

import android.content.Context;
import com.alibaba.android.arouter.utils.C3734b;
import com.baidu.speech.utils.LogUtil;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class FileAsyncHttpResponseHandler extends ResponseHandler {
    protected static final int BUFFER_SIZE = 4096;
    private static final String LOG_TAG = "FileAsyncHttpRH";
    protected final boolean append;
    protected final File file;
    protected File frontendFile;
    protected final boolean renameIfExists;

    public FileAsyncHttpResponseHandler(Context context) {
        this.file = getTemporaryFile(context);
        this.append = false;
        this.renameIfExists = false;
    }

    @Override // com.baidu.speech.utils.auth.ResponseHandler
    public void onFailure(int i11, Map<String, List<String>> map, String str, byte[] bArr, Throwable th2) {
        onFailure(i11, map, th2, getTargetFile());
    }

    public abstract void onFailure(int i11, Map<String, List<String>> map, Throwable th2, File file);

    public abstract void onSuccess(int i11, Map<String, List<String>> map, File file);

    @Override // com.baidu.speech.utils.auth.ResponseHandler
    public void onSuccess(int i11, Map<String, List<String>> map, String str, byte[] bArr) {
        onSuccess(i11, map, getTargetFile());
    }

    public FileAsyncHttpResponseHandler(File file) {
        this(file, false);
    }

    public File getOriginalFile() {
        CommonUtility.asserts(this.file != null, "Target file is null, fatal!");
        return this.file;
    }

    public File getTargetFile() {
        if (this.frontendFile == null) {
            this.frontendFile = getOriginalFile().isDirectory() ? getTargetFileByParsingURL() : getOriginalFile();
        }
        return this.frontendFile;
    }

    public File getTemporaryFile(Context context) {
        CommonUtility.asserts(context != null, "Tried creating temporary file without having Context");
        try {
            return File.createTempFile("temp_", "_handled", context.getCacheDir());
        } catch (IOException unused) {
            LogUtil.m16924e(LOG_TAG, "Cannot create temporary file");
            return null;
        }
    }

    public FileAsyncHttpResponseHandler(File file, boolean z11) {
        this(file, z11, false);
    }

    public boolean deleteTargetFile() {
        if (getTargetFile() != null && getTargetFile().delete()) {
            return true;
        }
        return false;
    }

    public File getTargetFileByParsingURL() {
        boolean z11;
        StringBuilder sb2;
        CommonUtility.asserts(getOriginalFile().isDirectory(), "Target file is not a directory, cannot proceed");
        if (getRequestURI() != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        CommonUtility.asserts(z11, "RequestURI is null, cannot proceed");
        String string = getRequestURI().toString();
        String strSubstring = string.substring(string.lastIndexOf(47) + 1, string.length());
        File file = new File(getOriginalFile(), strSubstring);
        if (file.exists() && this.renameIfExists) {
            if (!strSubstring.contains(C3734b.f7400h)) {
                sb2 = new StringBuilder();
                sb2.append(strSubstring);
                sb2.append(" (%d)");
            } else {
                sb2 = new StringBuilder();
                sb2.append(strSubstring.substring(0, strSubstring.lastIndexOf(46)));
                sb2.append(" (%d)");
                sb2.append(strSubstring.substring(strSubstring.lastIndexOf(46), strSubstring.length()));
            }
            String string2 = sb2.toString();
            int i11 = 0;
            while (true) {
                File file2 = new File(getOriginalFile(), String.format(string2, Integer.valueOf(i11)));
                if (!file2.exists()) {
                    return file2;
                }
                i11++;
            }
        } else {
            return file;
        }
    }

    public FileAsyncHttpResponseHandler(File file, boolean z11, boolean z12) {
        CommonUtility.asserts(file != null, "File passed into FileAsyncHttpResponseHandler constructor must not be null");
        if (!file.isDirectory() && !file.getParentFile().isDirectory()) {
            CommonUtility.asserts(file.getParentFile().mkdirs(), "Cannot create parent directories for requested File location");
        }
        if (file.isDirectory() && !file.mkdirs()) {
            LogUtil.m16921d(LOG_TAG, "Cannot create directories for requested Directory location, might not be a problem");
        }
        this.file = file;
        this.append = z11;
        this.renameIfExists = z12;
    }

    public void onProgress(long j11, long j12) {
    }
}
