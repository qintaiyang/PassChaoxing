package io.agora.mediaplayer;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.ContextUtils;
import io.agora.rtc2.internal.Logging;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ContentFileReader {
    private FileInputStream fileInputStream = null;
    private FileChannel fileChannel = null;
    private ParcelFileDescriptor pfd = null;

    private void getRealPath(Uri uri, ContentResolver resolver) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = resolver.query(uri, null, null, null, null);
                if (cursorQuery != null) {
                    cursorQuery.moveToFirst();
                    String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                    Log.v("ContentFileReader", "filename: " + string);
                    Logging.m137359i("ContentFileReader filename: " + string);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                Log.e("ContentFileReader", "ContentFileReader getRealPath error:" + e11.getMessage());
                Logging.m137356e("ContentFileReader getRealPath error:" + e11.getMessage());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } finally {
        }
    }

    @CalledByNative
    public void closeFile() throws IOException {
        FileChannel fileChannel = this.fileChannel;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException e11) {
                e11.printStackTrace();
                Logging.m137356e("ContentFileReader closeFile Step1 error: " + e11.getMessage());
            }
            this.fileChannel = null;
        }
        FileInputStream fileInputStream = this.fileInputStream;
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e12) {
                e12.printStackTrace();
                Logging.m137356e("ContentFileReader closeFile Step2 error: " + e12.getMessage());
            }
            this.fileInputStream = null;
        }
        ParcelFileDescriptor parcelFileDescriptor = this.pfd;
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException e13) {
                e13.printStackTrace();
                Logging.m137356e("ContentFileReader closeFile Step3 error: " + e13.getMessage());
            }
            this.pfd = null;
        }
    }

    @CalledByNative
    public long getCurrentPosition() {
        FileChannel fileChannel = this.fileChannel;
        if (fileChannel == null) {
            return -2L;
        }
        try {
            return fileChannel.position();
        } catch (Exception e11) {
            e11.printStackTrace();
            Logging.m137356e("AssetsFileReader read error: " + e11.getMessage());
            return -2L;
        }
    }

    @CalledByNative
    public long getFileSize() {
        FileChannel fileChannel = this.fileChannel;
        if (fileChannel == null) {
            return -2L;
        }
        try {
            return fileChannel.size();
        } catch (Exception e11) {
            e11.printStackTrace();
            Logging.m137356e("ContentFileReader getFileSize error:" + e11.getMessage());
            return -2L;
        }
    }

    @CalledByNative
    public int read(ByteBuffer readByteBuffer) {
        if (this.fileChannel == null) {
            return -2;
        }
        readByteBuffer.clear();
        try {
            return this.fileChannel.read(readByteBuffer);
        } catch (IOException e11) {
            e11.printStackTrace();
            Logging.m137356e("ContentFileReader read error: " + e11.getMessage());
            return -2;
        }
    }

    @CalledByNative
    public long seek(long pos) throws IOException {
        FileChannel fileChannel = this.fileChannel;
        if (fileChannel == null) {
            return -2L;
        }
        try {
            fileChannel.position(pos);
            return pos;
        } catch (Exception e11) {
            e11.printStackTrace();
            Logging.m137356e("ContentFileReader seek error: " + e11.getMessage());
            return -2L;
        }
    }

    @CalledByNative
    public ContentFileReader() {
    }

    @CalledByNative
    public int open(String url) throws IOException {
        Uri uri = Uri.parse(url);
        if (this.fileInputStream != null) {
            Log.e("ContentFileReader", "ContentFileReader has opened file ");
            Logging.m137356e("ContentFileReader has opened file ");
            return -2;
        }
        ContentResolver contentResolver = ContextUtils.getApplicationContext().getContentResolver();
        try {
            this.pfd = contentResolver.openFileDescriptor(uri, "r");
            FileInputStream fileInputStream = new FileInputStream(this.pfd.getFileDescriptor());
            this.fileInputStream = fileInputStream;
            this.fileChannel = fileInputStream.getChannel();
            getRealPath(uri, contentResolver);
            return 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            Log.e("ContentFileReader", "ContentFileReader open error:" + e11.getMessage());
            Logging.m137356e("ContentFileReader open error:" + e11.getMessage());
            closeFile();
            return -3;
        }
    }
}
