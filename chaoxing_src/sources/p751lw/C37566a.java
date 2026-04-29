package p751lw;

import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.upload.entity.UploadFileInfo;
import et.C32900a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C37566a implements InterfaceC6842a {

    /* renamed from: e */
    public static String f138572e = "com.superlib.uploadSuccess";

    /* renamed from: a */
    public Context f138573a;

    /* renamed from: b */
    public C32900a f138574b;

    /* renamed from: c */
    public UploadFileInfo f138575c;

    /* renamed from: d */
    public String f138576d = C37566a.class.getName();

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: i */
    public boolean mo23744i(String id2, Context context, long existLength, long totalLength) {
        return false;
    }

    public int hashCode() {
        return this.f138575c.hashCode();
    }

    public C37566a(Context context, UploadFileInfo book, C32900a uploadingDao) {
        this.f138573a = context;
        this.f138575c = book;
        this.f138574b = uploadingDao;
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: b */
    public void mo23738b(String id2) {
        C6335d.m22919d().mo22909i(this.f138576d, "onCancel" + id2);
        this.f138574b.m133729b(id2);
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: d */
    public void mo23739d(String id2) {
        C6335d.m22919d().mo22909i(this.f138576d, id2 + "onCompleted");
        UploadFileInfo uploadFileInfo = this.f138575c;
        if (uploadFileInfo != null && uploadFileInfo.getUpid() == id2) {
            if (this.f138575c.getFileType() == UploadFileInfo.bookType) {
                C6518a.m23606k(this.f138573a, "恭喜,图书上传成功了!").m23623s();
            } else if (this.f138575c.getFileType() == UploadFileInfo.audioType) {
                C6518a.m23606k(this.f138573a, "恭喜,有声读物上传成功了!").m23623s();
            }
            Intent intent = new Intent(f138572e);
            intent.putExtra("uploadFile", this.f138575c);
            LocalBroadcastManager.getInstance(this.f138573a).sendBroadcast(intent);
        }
        this.f138574b.m133729b(id2);
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: e */
    public void mo23740e(String id2) {
        C6335d.m22919d().mo22909i(this.f138576d, "onStart" + id2);
        if (!this.f138574b.m133731d(this.f138575c.getUpid())) {
            this.f138574b.m133736j(this.f138575c);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: f */
    public void mo23741f(String id2) {
        mo23740e(id2);
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: j */
    public void mo23745j(String id2, Throwable error) {
        C6335d.m22919d().mo22909i(this.f138576d, id2 + "onError");
        UploadFileInfo uploadFileInfo = this.f138575c;
        if (uploadFileInfo != null && uploadFileInfo.getUpid() == id2) {
            if (this.f138575c.getFileType() == UploadFileInfo.bookType) {
                C6518a.m23606k(this.f138573a, "图书上传出错!").m23623s();
            } else if (this.f138575c.getFileType() == UploadFileInfo.audioType) {
                C6518a.m23606k(this.f138573a, "有声读物上传出错!").m23623s();
            }
        }
        mo23738b(id2);
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: h */
    public void mo23743h() {
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: g */
    public void mo23742g(String id2, long existLength, long totalLength, long speed) {
    }
}
