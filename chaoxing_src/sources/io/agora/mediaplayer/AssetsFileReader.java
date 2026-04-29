package io.agora.mediaplayer;

import android.content.res.AssetFileDescriptor;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.ContextUtils;
import io.agora.rtc2.internal.Logging;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AssetsFileReader {
    public static final String PREFIX_ASSETS = "/assets/";
    private FileInputStream fileInputStream = null;
    private FileChannel fileChannel = null;
    private AssetFileDescriptor afd = null;
    private long startOffset_ = 0;
    private long length_ = 0;

    @CalledByNative
    public void closeFile() throws IOException {
        FileChannel fileChannel = this.fileChannel;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException e11) {
                e11.printStackTrace();
                Logging.m137356e("AssetsFileReader closeFile Step1 error: " + e11.getMessage());
            }
            this.fileChannel = null;
        }
        FileInputStream fileInputStream = this.fileInputStream;
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e12) {
                e12.printStackTrace();
                Logging.m137356e("AssetsFileReader closeFile Step2 error: " + e12.getMessage());
            }
            this.fileInputStream = null;
        }
        AssetFileDescriptor assetFileDescriptor = this.afd;
        if (assetFileDescriptor != null) {
            try {
                assetFileDescriptor.close();
            } catch (IOException e13) {
                e13.printStackTrace();
                Logging.m137356e("AssetsFileReader closeFile Step3 error: " + e13.getMessage());
            }
            this.afd = null;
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
        if (this.fileChannel == null) {
            return -2L;
        }
        try {
            return this.length_;
        } catch (Exception e11) {
            e11.printStackTrace();
            Logging.m137356e("AssetsFileReader getFileSize error:" + e11.getMessage());
            return -2L;
        }
    }

    @CalledByNative
    public int open(String assetFilePath) throws IOException {
        if (this.fileInputStream != null) {
            Logging.m137356e("AssetsFileReader has opened file ");
            return -2;
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = ContextUtils.getApplicationContext().getAssets().openFd(assetFilePath.substring(assetFilePath.indexOf("/assets/") + 8));
            this.afd = assetFileDescriptorOpenFd;
            this.startOffset_ = assetFileDescriptorOpenFd.getStartOffset();
            this.length_ = this.afd.getLength();
            FileInputStream fileInputStreamCreateInputStream = this.afd.createInputStream();
            this.fileInputStream = fileInputStreamCreateInputStream;
            this.fileChannel = fileInputStreamCreateInputStream.getChannel();
            return 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            Logging.m137356e("AssetsFileReader open error:" + e11.getMessage());
            closeFile();
            return -3;
        }
    }

    @CalledByNative
    public int read(ByteBuffer readByteBuffer) throws IOException {
        if (this.fileChannel == null) {
            return -2;
        }
        readByteBuffer.clear();
        try {
            long jPosition = this.fileChannel.position();
            if (jPosition - this.startOffset_ > this.length_) {
                return -1;
            }
            long j11 = this.fileChannel.read(readByteBuffer);
            long j12 = (jPosition + j11) - this.startOffset_;
            long j13 = this.length_;
            if (j12 > j13) {
                j11 -= j12 - j13;
            }
            return (int) j11;
        } catch (IOException e11) {
            e11.printStackTrace();
            Logging.m137356e("AssetsFileReader read error: " + e11.getMessage());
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
            fileChannel.position(this.startOffset_ + pos);
            return pos;
        } catch (Exception e11) {
            e11.printStackTrace();
            Logging.m137356e("AssetsFileReader seek error: " + e11.getMessage());
            return -2L;
        }
    }

    @CalledByNative
    public AssetsFileReader() {
    }
}
