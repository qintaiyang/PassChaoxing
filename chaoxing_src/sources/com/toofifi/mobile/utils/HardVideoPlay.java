package com.toofifi.mobile.utils;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import t20.C40140k;
import u20.C40428h;
import u20.C40430j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HardVideoPlay extends AbstractC30700p {

    /* renamed from: l */
    public static ReentrantReadWriteLock f117330l = new ReentrantReadWriteLock();

    /* renamed from: e */
    public EnumMediaCodecStatus f117331e;

    /* renamed from: f */
    public MediaCodec f117332f;

    /* renamed from: g */
    public MediaFormat f117333g;

    /* renamed from: h */
    public int f117334h;

    /* renamed from: i */
    public C30684a f117335i;

    /* renamed from: j */
    public int f117336j;

    /* renamed from: k */
    public BlockingQueue<C40140k> f117337k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EnumMediaCodecStatus {
        stoped,
        stoping,
        started,
        starting
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.utils.HardVideoPlay$a */
    public class C30684a extends Thread {
        public C30684a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws MediaCodec.CryptoException, InterruptedException {
            while (1 == HardVideoPlay.this.f117336j) {
                try {
                    C40140k c40140kTake = HardVideoPlay.this.f117337k.take();
                    if (c40140kTake == null) {
                        continue;
                    } else {
                        if (1 == c40140kTake.f146324e) {
                            C40430j.m164345h(c40140kTake);
                            return;
                        }
                        if (C40428h.f147574U != 0) {
                            HardVideoPlay.this.m124428g(c40140kTake);
                            HardVideoPlay.m124423i(HardVideoPlay.this);
                        }
                        C40430j.m164345h(c40140kTake);
                    }
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    public HardVideoPlay(int i11, String str, int i12) {
        super(i11, i12, 0);
        this.f117331e = EnumMediaCodecStatus.stoped;
        new MediaCodec.BufferInfo();
        this.f117334h = -1;
        this.f117336j = 1;
        this.f117337k = new ArrayBlockingQueue(16);
        Log.e(str, str + ", VideoPlay()");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m124423i(HardVideoPlay hardVideoPlay) {
        int iDequeueOutputBuffer;
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        hardVideoPlay.getClass();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int i11 = 0;
        try {
            iDequeueOutputBuffer = hardVideoPlay.f117332f.dequeueOutputBuffer(bufferInfo, 10000L);
        } catch (IllegalStateException e11) {
            e = e11;
            if (e instanceof MediaCodec.CodecException) {
                e = (MediaCodec.CodecException) e;
                sb2 = new StringBuilder();
                str = "renderFrameToScreen() 1313 call mDecoder.dequeueOutputBuffer() caurht MediaCodec.CodecException,ex.name=";
            } else {
                sb2 = new StringBuilder();
                str = "renderFrameToScreen() 1414 call mDecoder.dequeueOutputBuffer() caurht IllegalStateException,ex.name=";
            }
            sb2.append(str);
            sb2.append(e.toString());
            sb2.append(",ex_Message=");
            sb2.append(e.getMessage());
            Log.e("HardVideoPlay", sb2.toString());
            e.printStackTrace();
            iDequeueOutputBuffer = -1;
            while (iDequeueOutputBuffer >= 0) {
            }
            return i11;
        } catch (Exception e12) {
            e = e12;
            Log.d("HardVideoPlay", "renderFrameToScreen() 1616 call mDecoder.dequeueOutputBuffer caught Exception,ex.name=" + e.toString() + ",ex_Message=" + e.getMessage());
            e.printStackTrace();
            iDequeueOutputBuffer = -1;
            while (iDequeueOutputBuffer >= 0) {
            }
            return i11;
        }
        while (iDequeueOutputBuffer >= 0) {
            try {
                hardVideoPlay.f117332f.releaseOutputBuffer(iDequeueOutputBuffer, true);
            } catch (IllegalStateException e13) {
                e = e13;
                if (e instanceof MediaCodec.CodecException) {
                    e = (MediaCodec.CodecException) e;
                    sb3 = new StringBuilder();
                    str2 = "renderFrameToScreen() 1717 call mDecoder.releaseOutputBuffer() caught MediaCodec.CodecException,ex.name=";
                } else {
                    sb3 = new StringBuilder();
                    str2 = "renderFrameToScreen() 1818 call mDecoder.releaseOutputBuffer() caught IllegalStateException,ex.name=";
                }
            } catch (Exception e14) {
                e = e14;
                sb3 = new StringBuilder();
                str2 = "renderFrameToScreen() 2020 call mDecoder.releaseOutputBuffer() caught Exception,ex.name=";
            }
            try {
                iDequeueOutputBuffer = hardVideoPlay.f117332f.dequeueOutputBuffer(bufferInfo, 10000L);
                i11 = 1;
            } catch (IllegalStateException e15) {
                e = e15;
                if (e instanceof MediaCodec.CodecException) {
                    MediaCodec.CodecException codecException = (MediaCodec.CodecException) e;
                    Log.e("HardVideoPlay", "renderFrameToScreen() 2121 call mDecoder.dequeueOutputBuffer() caught MediaCodec.CodecException,ex.name=" + codecException.toString() + ",ex_Message=" + codecException.getMessage());
                    codecException.printStackTrace();
                } else {
                    Log.e("HardVideoPlay", "renderFrameToScreen() 2323 call mDecoder.dequeueOutputBuffer() caught IllegalStateException,ex.name=" + e.toString() + ",ex_Message=" + e.getMessage());
                    e.printStackTrace();
                }
                sb3 = new StringBuilder();
                str2 = "renderFrameToScreen() 2525 call mDecoder.dequeueOutputBuffer() caught IllegalStateException,ex.name=";
                i11 = 1;
                sb3.append(str2);
                sb3.append(e.toString());
                sb3.append(",ex_Message=");
                sb3.append(e.getMessage());
                Log.e("HardVideoPlay", sb3.toString());
                e.printStackTrace();
                return i11;
            } catch (Exception e16) {
                Log.e("HardVideoPlay", "renderFrameToScreen() 2626 call mDecoder.dequeueOutputBuffer() caught Exception,ex.name=" + e16.toString() + ",ex_Message=" + e16.getMessage());
                e16.printStackTrace();
                return 1;
            }
        }
        return i11;
    }

    /* renamed from: a */
    public int m124424a() {
        Log.e("ScreenPicThread", "HardVideoPlay.init() enter.");
        C30684a c30684a = new C30684a();
        this.f117335i = c30684a;
        c30684a.start();
        Log.e("ScreenPicThread", "ScreenPicThread, startThread ...");
        return 0;
    }

    /* renamed from: b */
    public int m124425b(SurfaceView surfaceView, int i11, int i12, int i13) {
        Log.e("ScreenPicThread", "start procPlayMirrorCmd() : senderWidth=" + i11 + ", senderHeight=" + i12);
        this.f117374c.lock();
        this.f117374c.unlock();
        Log.e("ScreenPicThread", "====procPlay():before MediaCodec_lock.writeLock.lock()====");
        f117330l.writeLock().lock();
        Log.e("ScreenPicThread", "====procPlay():after MediaCodec_lock.writeLock.lock()====");
        this.f117375d = surfaceView.getHolder().getSurface();
        Log.e("ScreenPicThread", "====procPlay():before MediaCodec_lock.writeLock.unlock()====");
        f117330l.writeLock().unlock();
        Log.e("ScreenPicThread", "====procPlay():after MediaCodec_lock.writeLock.unlock()====");
        String str = C40428h.f147602n;
        if (this.f117331e != EnumMediaCodecStatus.stoped) {
            m124427e(1);
        }
        if (!m124429h(i11, i12, 0)) {
            Log.e("ScreenPicThread", "procPlay() call startDecoder() failed, rstCode=2");
            Log.e("ScreenPicThread", "ScreenPicThread procPlayMirrorCmd() call procPlay(context) failed, rstCode=2");
            return 2;
        }
        Log.e("ScreenPicThread", "procPlay() before call setIsFirstInvalidate()");
        this.f117372a.lock();
        this.f117372a.unlock();
        Log.e("ScreenPicThread", "procPlay() before call setPre_data_time()");
        Log.e("ScreenPicThread", "procPlay() after call setPre_data_time(),m_pre_data_time = " + SystemClock.uptimeMillis());
        this.f117373b.lock();
        this.f117373b.unlock();
        Log.e("ScreenPicThread", "procPlay() exit");
        return 0;
    }

    /* renamed from: d */
    public void m124426d() {
        C40140k c40140kPoll;
        Log.e("ScreenPicThread", "HardVideoPlay.exit() enter.");
        this.f117336j = 0;
        loop0: while (true) {
            c40140kPoll = null;
            while (this.f117337k.size() > 0) {
                c40140kPoll = this.f117337k.poll();
                if (c40140kPoll != null) {
                    break;
                }
            }
            C40430j.m164345h(c40140kPoll);
        }
        if (c40140kPoll != null) {
            C40430j.m164345h(c40140kPoll);
        }
        m124427e(0);
        Log.e("ScreenPicThread", "HardVideoPlay.exit() exit.");
    }

    /* renamed from: e */
    public void m124427e(int i11) {
        ReentrantReadWriteLock reentrantReadWriteLock;
        String str = "====stopDecoder():MediaCodec_lock.writeLock().unlock()====";
        Log.e("ScreenPicThread", "====stopDecoder():enter====");
        try {
            Log.e("ScreenPicThread", "====stopDecoder():tryLock(2, TimeUnit.SECONDS)====");
            if (f117330l.writeLock().tryLock(2L, TimeUnit.SECONDS)) {
                try {
                    try {
                        Log.e("ScreenPicThread", "====stopDecoder():before call_1 stopDecoder_v2()====");
                        m124430j(i11);
                        Log.e("ScreenPicThread", "====stopDecoder():after call_1 stopDecoder_v2()====");
                        reentrantReadWriteLock = f117330l;
                    } catch (Exception e11) {
                        Log.e("ScreenPicThread", "====stopDecoder():stopDecoder_v2 exception,e=" + e11.toString());
                        e11.printStackTrace();
                        reentrantReadWriteLock = f117330l;
                    }
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th2) {
                    f117330l.writeLock().unlock();
                    Log.e("ScreenPicThread", "====stopDecoder():MediaCodec_lock.writeLock().unlock()====");
                    throw th2;
                }
            } else {
                Log.e("ScreenPicThread", "====stopDecoder():before call_2 stopDecoder_v2()====");
                m124430j(i11);
                str = "====stopDecoder():after call_2 stopDecoder_v2()====";
            }
            Log.e("ScreenPicThread", str);
        } catch (InterruptedException e12) {
            Log.e("ScreenPicThread", "====stopDecoder():before call_3 stopDecoder_v2()====,e=" + e12.toString());
            m124430j(i11);
            Log.e("ScreenPicThread", "====stopDecoder():after call_3 stopDecoder_v2()====");
        } catch (Exception e13) {
            Log.e("ScreenPicThread", "====stopDecoder():e=" + e13.toString());
            e13.printStackTrace();
        }
        Log.e("ScreenPicThread", "====stopDecoder():exit====");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m124428g(C40140k c40140k) throws MediaCodec.CryptoException {
        StringBuilder sb2;
        String str;
        int iDequeueInputBuffer;
        Exception exc;
        StringBuilder sb3;
        String str2;
        StringBuilder sb4;
        String str3;
        f117330l.readLock().lock();
        try {
            iDequeueInputBuffer = this.f117332f.dequeueInputBuffer(-1L);
        } catch (IllegalStateException e11) {
            e = e11;
            if (e instanceof MediaCodec.CodecException) {
                e = (MediaCodec.CodecException) e;
                Log.e("ScreenPicThread", "setFrameToDeode() 1111 call mDecoder.dequeueInputBuffer(-1) caught MediaCodec.CodecException,ex.name=" + e.toString() + ",ex_Message=" + e.getMessage() + "; inIndex=-1");
                e.printStackTrace();
                iDequeueInputBuffer = -1;
                if (iDequeueInputBuffer >= 0) {
                }
                f117330l.readLock().unlock();
            }
            sb2 = new StringBuilder();
            str = "setFrameToDeode() 2222 call mDecoder.dequeueInputBuffer(-1) caught IllegalStateException,ex.name=";
            sb2.append(str);
            sb2.append(e.toString());
            sb2.append(",ex_Message=");
            sb2.append(e.getMessage());
            sb2.append("; inIndex=");
            sb2.append(-1);
            Log.d("ScreenPicThread", sb2.toString());
            e.printStackTrace();
            iDequeueInputBuffer = -1;
            if (iDequeueInputBuffer >= 0) {
            }
            f117330l.readLock().unlock();
        } catch (Exception e12) {
            e = e12;
            sb2 = new StringBuilder();
            str = "setFrameToDeode() 3333 call mDecoder.dequeueInputBuffer(-1) caught Exception,ex.name=";
            sb2.append(str);
            sb2.append(e.toString());
            sb2.append(",ex_Message=");
            sb2.append(e.getMessage());
            sb2.append("; inIndex=");
            sb2.append(-1);
            Log.d("ScreenPicThread", sb2.toString());
            e.printStackTrace();
            iDequeueInputBuffer = -1;
            if (iDequeueInputBuffer >= 0) {
            }
            f117330l.readLock().unlock();
        }
        if (iDequeueInputBuffer >= 0) {
            try {
                ByteBuffer inputBuffer = this.f117332f.getInputBuffer(iDequeueInputBuffer);
                inputBuffer.clear();
                inputBuffer.put(c40140k.f146323d.array(), c40140k.f146325f, c40140k.f146326g);
                this.f117332f.queueInputBuffer(iDequeueInputBuffer, c40140k.f146325f, c40140k.f146326g, 0L, 0);
            } catch (MediaCodec.CryptoException e13) {
                exc = e13;
                sb3 = new StringBuilder();
                str2 = "setFrameToDeode() 1010 caurht MediaCodec.CryptoException,ex.name=";
                sb3.append(str2);
                sb3.append(exc.toString());
                sb3.append(",ex_Message=");
                sb3.append(exc.getMessage());
                Log.e("ScreenPicThread", sb3.toString());
                exc.printStackTrace();
                f117330l.readLock().unlock();
            } catch (IllegalStateException e14) {
                exc = e14;
                if (exc instanceof MediaCodec.CodecException) {
                    exc = (MediaCodec.CodecException) exc;
                    sb4 = new StringBuilder();
                    str3 = "setFrameToDeode() 4444 caught MediaCodec.CodecException,ex.name=";
                } else {
                    sb4 = new StringBuilder();
                    str3 = "setFrameToDeode() 5555 caught IllegalStateException,ex.name=";
                }
                sb4.append(str3);
                sb4.append(exc.toString());
                sb4.append(",ex_Message=");
                sb4.append(exc.getMessage());
                Log.d("ScreenPicThread", sb4.toString());
                exc.printStackTrace();
                f117330l.readLock().unlock();
            } catch (IndexOutOfBoundsException e15) {
                exc = e15;
                sb3 = new StringBuilder();
                str2 = "setFrameToDeode() 8888 caught IndexOutOfBoundsException,ex.name=";
                sb3.append(str2);
                sb3.append(exc.toString());
                sb3.append(",ex_Message=");
                sb3.append(exc.getMessage());
                Log.e("ScreenPicThread", sb3.toString());
                exc.printStackTrace();
                f117330l.readLock().unlock();
            } catch (BufferOverflowException e16) {
                exc = e16;
                sb3 = new StringBuilder();
                str2 = "setFrameToDeode() 7777 caught BufferOverflowException,ex.name=";
                sb3.append(str2);
                sb3.append(exc.toString());
                sb3.append(",ex_Message=");
                sb3.append(exc.getMessage());
                Log.e("ScreenPicThread", sb3.toString());
                exc.printStackTrace();
                f117330l.readLock().unlock();
            } catch (ReadOnlyBufferException e17) {
                exc = e17;
                sb3 = new StringBuilder();
                str2 = "setFrameToDeode() 9999 caught ReadOnlyBufferException,ex.name=";
                sb3.append(str2);
                sb3.append(exc.toString());
                sb3.append(",ex_Message=");
                sb3.append(exc.getMessage());
                Log.e("ScreenPicThread", sb3.toString());
                exc.printStackTrace();
                f117330l.readLock().unlock();
            } catch (Exception e18) {
                exc = e18;
                sb3 = new StringBuilder();
                str2 = "setFrameToDeode() 1212 caurht Exception,ex.name=";
                sb3.append(str2);
                sb3.append(exc.toString());
                sb3.append(",ex_Message=");
                sb3.append(exc.getMessage());
                Log.e("ScreenPicThread", sb3.toString());
                exc.printStackTrace();
                f117330l.readLock().unlock();
            }
        }
        f117330l.readLock().unlock();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x018d  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m124429h(int i11, int i12, int i13) {
        String str;
        String str2;
        f117330l.writeLock().lock();
        Log.e("ScreenPicThread", "====startDecoder():after MediaCodec_lock.writeLock.lock()====");
        boolean z11 = false;
        if (i11 == 0 || i12 == 0) {
            Log.e("ScreenPicThread", "startDecoder() failed, width=" + i11 + ",height=" + i12);
            Log.e("ScreenPicThread", "====startDecoder():before MediaCodec_lock.writeLock.unlock()====1");
            f117330l.writeLock().unlock();
            str = "====startDecoder():after MediaCodec_lock.writeLock.unlock()====1";
        } else if (this.f117331e != EnumMediaCodecStatus.stoped) {
            str = "====startDecoder():before MediaCodec_lock.writeLock.unlock()====2";
            Log.e("ScreenPicThread", "====startDecoder():before MediaCodec_lock.writeLock.unlock()====2");
            f117330l.writeLock().unlock();
        } else {
            Surface surface = this.f117375d;
            if (surface != null) {
                try {
                    if (surface.isValid()) {
                        try {
                            try {
                                Log.e("ScreenPicThread", "startDecoder()-->tag_MediaCodec_status=" + this.f117331e);
                                if (this.f117332f == null) {
                                    this.f117332f = MediaCodec.createDecoderByType("video/avc");
                                }
                                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i11, i12);
                                this.f117333g = mediaFormatCreateVideoFormat;
                                mediaFormatCreateVideoFormat.setInteger("lowlatency", 1);
                                Log.e("ScreenPicThread", "startDecoder() call mDecoder.configure() mSurface=" + this.f117375d);
                                this.f117332f.configure(this.f117333g, this.f117375d, (MediaCrypto) null, 0);
                                this.f117332f.setVideoScalingMode(1);
                                Log.e("ScreenPicThread", "====startDecoder() call mDecoder.start()");
                                this.f117332f.start();
                                this.f117331e = EnumMediaCodecStatus.started;
                                SystemClock.uptimeMillis();
                                if (i13 == 0) {
                                    int i14 = this.f117334h + 1;
                                    this.f117334h = i14;
                                    if (10000 < i14) {
                                        this.f117334h = 0;
                                    }
                                }
                                Log.e("ScreenPicThread", "====startDecoder():ok====");
                                Log.e("ScreenPicThread", "====startDecoder():before MediaCodec_lock.writeLock.unlock()====5");
                                f117330l.writeLock().unlock();
                                Log.e("ScreenPicThread", "====startDecoder():after MediaCodec_lock.writeLock.unlock()====5");
                                z11 = true;
                            } catch (IllegalArgumentException e11) {
                                e = e11;
                                str2 = "startDecoder() caught IllegalArgumentException:" + e;
                                Log.e("ScreenPicThread", str2);
                                e.printStackTrace();
                                Log.e("ScreenPicThread", "====startDecoder():before MediaCodec_lock.writeLock.unlock()====5");
                                f117330l.writeLock().unlock();
                                Log.e("ScreenPicThread", "====startDecoder():after MediaCodec_lock.writeLock.unlock()====5");
                                str = "====startDecoder():exit====";
                                Log.e("ScreenPicThread", str);
                                return z11;
                            } catch (Exception e12) {
                                e = e12;
                                str2 = "startDecoder() caught Exception:" + e;
                                Log.e("ScreenPicThread", str2);
                                e.printStackTrace();
                                Log.e("ScreenPicThread", "====startDecoder():before MediaCodec_lock.writeLock.unlock()====5");
                                f117330l.writeLock().unlock();
                                Log.e("ScreenPicThread", "====startDecoder():after MediaCodec_lock.writeLock.unlock()====5");
                                str = "====startDecoder():exit====";
                                Log.e("ScreenPicThread", str);
                                return z11;
                            }
                        } catch (IOException e13) {
                            e = e13;
                            str2 = "startDecoder() caught IOException:" + e;
                            Log.e("ScreenPicThread", str2);
                            e.printStackTrace();
                            Log.e("ScreenPicThread", "====startDecoder():before MediaCodec_lock.writeLock.unlock()====5");
                            f117330l.writeLock().unlock();
                            Log.e("ScreenPicThread", "====startDecoder():after MediaCodec_lock.writeLock.unlock()====5");
                            str = "====startDecoder():exit====";
                            Log.e("ScreenPicThread", str);
                            return z11;
                        } catch (IllegalStateException e14) {
                            e = e14;
                            if (e instanceof MediaCodec.CodecException) {
                                MediaCodec.CodecException codecException = (MediaCodec.CodecException) e;
                                Log.e("ScreenPicThread", "startDecoder() caught MediaCodec.CodecException:" + codecException);
                                codecException.printStackTrace();
                            }
                            str2 = "startDecoder() caught IllegalStateException:" + e;
                            Log.e("ScreenPicThread", str2);
                            e.printStackTrace();
                            Log.e("ScreenPicThread", "====startDecoder():before MediaCodec_lock.writeLock.unlock()====5");
                            f117330l.writeLock().unlock();
                            Log.e("ScreenPicThread", "====startDecoder():after MediaCodec_lock.writeLock.unlock()====5");
                            str = "====startDecoder():exit====";
                            Log.e("ScreenPicThread", str);
                            return z11;
                        } catch (NullPointerException e15) {
                            e = e15;
                            str2 = "startDecoder() caught NullPointerException:" + e;
                            Log.e("ScreenPicThread", str2);
                            e.printStackTrace();
                            Log.e("ScreenPicThread", "====startDecoder():before MediaCodec_lock.writeLock.unlock()====5");
                            f117330l.writeLock().unlock();
                            Log.e("ScreenPicThread", "====startDecoder():after MediaCodec_lock.writeLock.unlock()====5");
                            str = "====startDecoder():exit====";
                            Log.e("ScreenPicThread", str);
                            return z11;
                        }
                        str = "====startDecoder():exit====";
                    } else {
                        Log.e("ScreenPicThread", "startDecoder() error -->(mSurface == null || !mSurface.isValid()), mSurface = " + this.f117375d);
                        Log.e("ScreenPicThread", "====startDecoder():before MediaCodec_lock.writeLock.unlock()====3");
                        f117330l.writeLock().unlock();
                        str = "====startDecoder():after MediaCodec_lock.writeLock.unlock()====3";
                    }
                } catch (Throwable th2) {
                    Log.e("ScreenPicThread", "====startDecoder():before MediaCodec_lock.writeLock.unlock()====5");
                    f117330l.writeLock().unlock();
                    Log.e("ScreenPicThread", "====startDecoder():after MediaCodec_lock.writeLock.unlock()====5");
                    throw th2;
                }
            }
        }
        Log.e("ScreenPicThread", str);
        return z11;
    }

    /* renamed from: j */
    public void m124430j(int i11) {
        String str;
        EnumMediaCodecStatus enumMediaCodecStatus;
        String str2;
        Log.e("ScreenPicThread", "====stopDecoder_v2():enter====");
        if (i11 == 0) {
            this.f117374c.lock();
            this.f117374c.unlock();
            this.f117375d = null;
        }
        if (this.f117332f == null) {
            str2 = "====stopDecoder_v2():(mDecoder == null)";
        } else {
            try {
                if (this.f117331e != EnumMediaCodecStatus.started) {
                    str2 = "====stopDecoder_v2():tag_MediaCodec_status != EnumMediaCodecStatus.started,tag_MediaCodec_status=" + this.f117331e;
                } else {
                    try {
                        Log.e("ScreenPicThread", "stopDecoder_v2()-->tag_MediaCodec_status=" + this.f117331e);
                        Log.e("ScreenPicThread", "stopDecoder_v2()-->call mDecoder.stop()");
                        this.f117332f.stop();
                        enumMediaCodecStatus = EnumMediaCodecStatus.stoped;
                        this.f117331e = enumMediaCodecStatus;
                        Log.e("ScreenPicThread", "====stopDecoder_v2() ok====");
                        this.f117332f.release();
                        this.f117332f = null;
                    } catch (IllegalStateException e11) {
                        e = e11;
                        str = "stopDecoder_v2() call mDecoder.stop() caught IllegalStateException,ex.name=" + e.toString() + ",ex_Message=" + e.getMessage();
                        Log.e("ScreenPicThread", str);
                        e.printStackTrace();
                        this.f117332f.release();
                        this.f117332f = null;
                        enumMediaCodecStatus = EnumMediaCodecStatus.stoped;
                        this.f117331e = enumMediaCodecStatus;
                        str2 = "====stopDecoder_v2():exit====";
                        Log.e("ScreenPicThread", str2);
                    } catch (Exception e12) {
                        e = e12;
                        str = "stopDecoder_v2() mDecoder.stop() caught Exception,ex.name=" + e.toString() + ",ex_Message=" + e.getMessage();
                        Log.e("ScreenPicThread", str);
                        e.printStackTrace();
                        this.f117332f.release();
                        this.f117332f = null;
                        enumMediaCodecStatus = EnumMediaCodecStatus.stoped;
                        this.f117331e = enumMediaCodecStatus;
                        str2 = "====stopDecoder_v2():exit====";
                        Log.e("ScreenPicThread", str2);
                    }
                    this.f117331e = enumMediaCodecStatus;
                    str2 = "====stopDecoder_v2():exit====";
                }
            } catch (Throwable th2) {
                this.f117332f.release();
                this.f117332f = null;
                this.f117331e = EnumMediaCodecStatus.stoped;
                throw th2;
            }
        }
        Log.e("ScreenPicThread", str2);
    }
}
