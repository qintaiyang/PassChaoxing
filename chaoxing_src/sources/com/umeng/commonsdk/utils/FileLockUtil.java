package com.umeng.commonsdk.utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FileLockUtil {
    private final Object lockObject = new Object();

    /* JADX WARN: Removed duplicated region for block: B:22:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static FileLock getFileLock(String str) throws IOException {
        FileChannel channel;
        try {
            channel = new RandomAccessFile(str, "rw").getChannel();
            try {
                return channel.lock();
            } catch (FileNotFoundException e11) {
                e = e11;
                e.printStackTrace();
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
                return null;
            } catch (IOException e13) {
                e = e13;
                e.printStackTrace();
                if (channel != null) {
                }
                return null;
            }
        } catch (FileNotFoundException e14) {
            e = e14;
            channel = null;
        } catch (IOException e15) {
            e = e15;
            channel = null;
        }
    }

    public void doFileOperateion(File file, FileLockCallback fileLockCallback, Object obj) {
        FileChannel fileChannelChannel;
        if (file.exists()) {
            synchronized (this.lockObject) {
                FileLock fileLock = getFileLock(file.getAbsolutePath());
                try {
                    if (fileLock != null) {
                        try {
                            try {
                                fileLockCallback.onFileLock(file.getName(), obj);
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            }
                            fileChannelChannel.close();
                        } finally {
                        }
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    public void doFileOperateion(File file, FileLockCallback fileLockCallback, int i11) {
        FileChannel fileChannelChannel;
        if (file.exists()) {
            synchronized (this.lockObject) {
                FileLock fileLock = getFileLock(file.getAbsolutePath());
                try {
                    if (fileLock != null) {
                        try {
                            try {
                                fileLockCallback.onFileLock(file, i11);
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            }
                            fileChannelChannel.close();
                        } finally {
                        }
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
    }

    public void doFileOperateion(File file, FileLockCallback fileLockCallback) {
        FileChannel fileChannelChannel;
        if (file.exists()) {
            synchronized (this.lockObject) {
                FileLock fileLock = getFileLock(file.getAbsolutePath());
                try {
                    if (fileLock != null) {
                        try {
                            try {
                                fileLockCallback.onFileLock(file.getName());
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            }
                            fileChannelChannel.close();
                        } finally {
                        }
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    public void doFileOperateion(String str, FileLockCallback fileLockCallback) {
        FileChannel fileChannelChannel;
        File file = new File(str);
        if (file.exists()) {
            synchronized (this.lockObject) {
                FileLock fileLock = getFileLock(str);
                try {
                    if (fileLock != null) {
                        try {
                            try {
                                fileLockCallback.onFileLock(file.getName());
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            }
                            fileChannelChannel.close();
                        } finally {
                        }
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
        }
    }
}
