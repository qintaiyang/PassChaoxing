package er;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.io.File;
import p639hz.AbstractC33723a;
import p667iz.C34992a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: er.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32881c extends AbstractC33723a {

    /* renamed from: b */
    public String f126712b;

    /* renamed from: c */
    public String f126713c;

    /* renamed from: d */
    public String f126714d;

    /* renamed from: e */
    public InterfaceC32880b f126715e;

    @Override // p667iz.C34992a.a
    /* renamed from: a */
    public void mo85607a(@NonNull C28854g task, @NonNull EndCause cause, @Nullable Exception realCause, @NonNull C34992a.b model) {
        if (cause != EndCause.COMPLETED) {
            if (realCause != null) {
                this.f126715e.onError(realCause.getMessage());
            }
        } else {
            File file = new File(this.f126712b, this.f126714d);
            if (file.exists()) {
                File file2 = new File(this.f126712b, this.f126713c);
                file.renameTo(file2);
                this.f126715e.mo133685b(file2);
            }
        }
    }

    public C32881c(String downloadPath, String downloadName, InterfaceC32880b callback) {
        this.f126712b = downloadPath;
        this.f126713c = downloadName;
        this.f126714d = downloadName + ".temp";
        this.f126715e = callback;
    }

    @Override // p667iz.C34992a.a
    /* renamed from: c */
    public void mo85609c(@NonNull C28854g task, @NonNull ResumeFailedCause cause) {
    }

    @Override // p667iz.C34992a.a
    /* renamed from: e */
    public void mo85610e(@NonNull C28854g task, @NonNull C34992a.b model) {
    }

    @Override // p667iz.C34992a.a
    /* renamed from: f */
    public void mo85611f(@NonNull C28854g task, long currentOffset, long totalLength) {
    }

    @Override // p667iz.C34992a.a
    /* renamed from: b */
    public void mo85608b(@NonNull C28854g task, int blockCount, long currentOffset, long totalLength) {
    }
}
