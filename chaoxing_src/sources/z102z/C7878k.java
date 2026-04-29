package z102z;

import com.iflytek.cloud.msc.util.FileUtil;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7878k {

    /* renamed from: a */
    public HashMap<String, ConcurrentLinkedQueue<byte[]>> f24586a = new HashMap<>();

    /* renamed from: a */
    public void m26022a() {
        for (String str : this.f24586a.keySet()) {
            FileUtil.saveFile(this.f24586a.get(str), str);
        }
    }

    /* renamed from: b */
    public void m26023b(String str, byte[] bArr) {
        if (this.f24586a.containsKey(str)) {
            this.f24586a.get(str).add(bArr);
            return;
        }
        ConcurrentLinkedQueue<byte[]> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        concurrentLinkedQueue.add(bArr);
        this.f24586a.put(str, concurrentLinkedQueue);
    }
}
