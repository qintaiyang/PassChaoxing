package com.chaoxing.mobile.exam.upload;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.chaoxing.mobile.exam.collect.C12183g;
import com.chaoxing.mobile.exam.upload.C12216b;
import com.chaoxing.mobile.exam.upload.UploadTask;
import com.chaoxing.mobile.webapp.bean.CollectData;
import com.fanzhou.loader.Result;
import ie.C33960f;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScreenMonitorUploadDispatcher implements Handler.Callback {

    /* renamed from: f */
    public static final int f42032f = 1;

    /* renamed from: g */
    public static final int f42033g = 2;

    /* renamed from: h */
    public static final int f42034h = 3;

    /* renamed from: i */
    public static final int f42035i = 5;

    /* renamed from: c */
    public Handler f42038c;

    /* renamed from: d */
    public AtomicInteger f42039d = new AtomicInteger(0);

    /* renamed from: e */
    public List<UploadTask> f42040e = new ArrayList();

    /* renamed from: b */
    public C12217c f42037b = new C12217c(3);

    /* renamed from: a */
    public UploadQueue f42036a = new UploadQueue(5);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.upload.ScreenMonitorUploadDispatcher$a */
    public class C12207a implements UploadTask.InterfaceC12214g {

        /* renamed from: a */
        public final /* synthetic */ UploadTask f42041a;

        public C12207a(final UploadTask val$uploadTask) {
            this.f42041a = val$uploadTask;
        }

        @Override // com.chaoxing.mobile.exam.upload.UploadTask.InterfaceC12214g
        /* renamed from: a */
        public void mo47150a(Result<List<CollectData>> data) {
            if (data.getStatus() == 1) {
                ScreenMonitorUploadDispatcher.this.f42036a.remove(this.f42041a);
                ScreenMonitorUploadDispatcher.this.m47157g(data.getData());
                ScreenMonitorUploadDispatcher.this.m47159i(data);
            }
            this.f42041a.setUploadCallback(null);
            ScreenMonitorUploadDispatcher.this.f42039d.decrementAndGet();
            ScreenMonitorUploadDispatcher.this.f42038c.sendEmptyMessage(2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class UploadQueue extends ArrayDeque<UploadTask> {
        private int maxCount;

        public boolean enqueue(UploadTask uploadTask) {
            if (uploadTask == null) {
                return false;
            }
            if (size() >= this.maxCount) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                arrayList.addAll(this);
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    UploadTask uploadTask2 = (UploadTask) arrayList.get(i11);
                    if (i11 % 2 == 0) {
                        arrayList2.add(uploadTask2);
                    }
                }
                clear();
                addAll(arrayList2);
            }
            return offer(uploadTask);
        }

        public UploadQueue(int maxCount) {
            this.maxCount = maxCount;
        }

        public UploadTask dequeue() {
            return peekLast();
        }

        public UploadTask getUploadTask(String uniqueId) {
            Iterator<UploadTask> it = iterator();
            while (it.hasNext()) {
                UploadTask next = it.next();
                if (Objects.equals(uniqueId, next.getUniqueId())) {
                    return next;
                }
            }
            return null;
        }

        public void resetTaskStatus() {
            Iterator<UploadTask> it = iterator();
            while (it.hasNext()) {
                it.next().resetStatus();
            }
        }
    }

    /* renamed from: f */
    public UploadTask m47156f(String uploadConfig, String uploadParams, String faceUploadParams, List<CollectData> data) {
        UploadTask uploadTask = new UploadTask(uploadConfig, uploadParams, faceUploadParams, data);
        m47158h(uploadTask);
        return uploadTask;
    }

    /* renamed from: h */
    public void m47158h(UploadTask task) {
        if (task != null) {
            this.f42038c.sendMessage(this.f42038c.obtainMessage(1, task));
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        int i11 = msg.what;
        if (i11 == 1) {
            UploadTask uploadTask = (UploadTask) msg.obj;
            if (uploadTask != null) {
                UploadTask uploadTask2 = this.f42036a.getUploadTask(uploadTask.getUniqueId());
                if (uploadTask2 != null) {
                    uploadTask.setTask(uploadTask2);
                }
                if (this.f42039d.get() < 3) {
                    m47160j(uploadTask, true);
                } else {
                    this.f42036a.enqueue(uploadTask);
                }
            }
        } else if (i11 == 2) {
            Iterator<UploadTask> it = this.f42036a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                UploadTask next = it.next();
                if (next != null && next.needLoad()) {
                    if (next.getErrorUploadCount() <= 2) {
                        m47160j(next, false);
                        break;
                    }
                    it.remove();
                }
            }
        }
        return false;
    }

    /* renamed from: j */
    public final void m47160j(UploadTask uploadTask, boolean needRetry) {
        if (needRetry) {
            this.f42036a.resetTaskStatus();
        }
        uploadTask.setUploadCallback(new C12207a(uploadTask));
        if (this.f42037b.m47178a(uploadTask)) {
            this.f42039d.incrementAndGet();
        }
    }

    public ScreenMonitorUploadDispatcher() {
        HandlerThread handlerThread = new HandlerThread("exam_upload_handler");
        handlerThread.start();
        this.f42038c = new Handler(handlerThread.getLooper(), this);
    }

    /* renamed from: g */
    public final void m47157g(List<CollectData> data) {
        for (CollectData collectData : data) {
            if (C33960f.m137137m(collectData.getLocalPath())) {
                File file = new File(collectData.getLocalPath());
                if (file.exists() && file.isFile()) {
                    C12183g.m46987b(file);
                }
            }
        }
    }

    /* renamed from: i */
    public final void m47159i(Result<List<CollectData>> data) {
        C12216b.a aVarM47175e = C12216b.m47170f().m47175e();
        if (aVarM47175e != null) {
            aVarM47175e.mo47177a(data);
        }
    }
}
