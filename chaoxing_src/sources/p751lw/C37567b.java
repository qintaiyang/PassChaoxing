package p751lw;

import android.content.ComponentName;
import android.os.IBinder;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.download.book.AbstractServiceConnectionC6847a;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.chaoxing.upload.service.UploadService;
import et.C32900a;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lw.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C37567b extends AbstractServiceConnectionC6847a {

    /* renamed from: g */
    public UploadService.BinderC24881a f138577g;

    @Override // com.chaoxing.download.book.AbstractServiceConnectionC6847a
    /* renamed from: e */
    public String mo25043e() {
        return C0112b.m560a() + ".SsreaderBookUploadManager";
    }

    /* renamed from: g */
    public void m154466g(String taskId, InterfaceC6842a listener) {
        this.f138577g.m101703a(taskId, listener);
    }

    /* renamed from: h */
    public void m154467h(C32900a uploadingDao, UploadFileInfo fileInfo, InterfaceC6842a listener) {
        this.f138577g.m101704b(fileInfo, new C37566a(this.f21444b, fileInfo, uploadingDao), listener);
    }

    /* renamed from: i */
    public void m154468i(String taskId) {
        this.f138577g.m101705c(taskId);
    }

    /* renamed from: j */
    public void m154469j(String taskId) {
        this.f138577g.m101706d(taskId);
    }

    /* renamed from: k */
    public boolean m154470k(String taskId) {
        return this.f138577g.m101707e(taskId);
    }

    /* renamed from: l */
    public void m154471l(String taskId, InterfaceC6842a listener) {
        this.f138577g.m101708f(taskId, listener);
    }

    @Override // com.chaoxing.download.book.AbstractServiceConnectionC6847a, android.content.ServiceConnection
    public void onServiceConnected(ComponentName className, IBinder service) {
        super.onServiceConnected(className, service);
        this.f138577g = (UploadService.BinderC24881a) service;
    }
}
