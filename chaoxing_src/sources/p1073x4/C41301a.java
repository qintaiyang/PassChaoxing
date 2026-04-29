package p1073x4;

import com.chaoxing.aicommon.provider.columns.MediaColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41301a implements InterfaceC41304d {

    /* renamed from: a */
    public InterfaceC41304d[] f150023a;

    @Override // p1073x4.InterfaceC41304d
    /* renamed from: a */
    public boolean mo167090a(MediaColumns columns) {
        InterfaceC41304d[] interfaceC41304dArr = this.f150023a;
        if (interfaceC41304dArr != null && interfaceC41304dArr.length != 0) {
            for (InterfaceC41304d interfaceC41304d : interfaceC41304dArr) {
                if (!interfaceC41304d.mo167090a(columns)) {
                    return false;
                }
            }
        }
        return true;
    }

    public C41301a(InterfaceC41304d... filters) {
        this.f150023a = filters;
    }
}
