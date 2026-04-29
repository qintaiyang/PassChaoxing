package se;

import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import ne.InterfaceC37924t;
import pe.InterfaceC38986g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: se.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40051e implements InterfaceC37924t {

    /* renamed from: a */
    public InterfaceC38986g f145992a;

    /* renamed from: a */
    public InterfaceC38986g m162787a() {
        return this.f145992a;
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: e0 */
    public void mo29573e0(UploadAttachment attachment) {
        InterfaceC38986g interfaceC38986g = this.f145992a;
        if (interfaceC38986g != null) {
            interfaceC38986g.mo32042e0(attachment);
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: l0 */
    public void mo29602l0(UploadAttachment attachment, int upload, int total) {
        InterfaceC38986g interfaceC38986g = this.f145992a;
        if (interfaceC38986g != null) {
            interfaceC38986g.mo32043l0(attachment, upload, total);
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: n1 */
    public void mo29611n1(UploadAttachment attachment) {
        InterfaceC38986g interfaceC38986g = this.f145992a;
        if (interfaceC38986g != null) {
            interfaceC38986g.mo32044n1(attachment);
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: t1 */
    public void mo29639t1(UploadAttachment attachment) {
        InterfaceC38986g interfaceC38986g = this.f145992a;
        if (interfaceC38986g != null) {
            interfaceC38986g.mo32045t1(attachment);
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: v1 */
    public void mo29650v1(UploadAttachment attachment) {
        InterfaceC38986g interfaceC38986g = this.f145992a;
        if (interfaceC38986g != null) {
            interfaceC38986g.mo32046v1(attachment);
        }
    }

    public C40051e(InterfaceC38986g listener) {
        this.f145992a = listener;
    }
}
