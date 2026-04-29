package tv;

import android.content.Context;
import com.fanzhou.bookstore.document.OpdsLibraryInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26104j;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;
import p1000uv.C40573a;
import p1000uv.C40575c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: tv.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40359b extends MyAsyncTask<String, Map<String, C40573a>, OpdsLibraryInfo> {

    /* renamed from: j */
    public static final String f147119j = "dir";

    /* renamed from: k */
    public static final String f147120k = "data";

    /* renamed from: l */
    public static final String f147121l = "login";

    /* renamed from: m */
    public static final String f147122m = "logout";

    /* renamed from: n */
    public static final String f147123n = "register";

    /* renamed from: h */
    public InterfaceC26057a f147124h;

    /* renamed from: i */
    public C40575c f147125i;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f147124h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f147124h = asyncTaskListener;
    }

    /* renamed from: v */
    public C40575c m163968v() {
        return this.f147125i;
    }

    /* renamed from: x */
    public void m163970x(C40575c iReader) {
        this.f147125i = iReader;
    }

    public C40359b(Context context) {
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ OpdsLibraryInfo mo886e(String[] params) throws ParserConfigurationException, SAXException, IOException {
        NBSRunnableInstrumentation.preRunMethod(this);
        OpdsLibraryInfo opdsLibraryInfoM163967u = m163967u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return opdsLibraryInfoM163967u;
    }

    /* renamed from: u */
    public OpdsLibraryInfo m163967u(String... params) throws ParserConfigurationException, SAXException, IOException {
        NBSRunnableInstrumentation.preRunMethod(this);
        boolean z11 = false;
        String str = params[0];
        new ArrayList();
        C40575c c40575c = this.f147125i;
        if (c40575c == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        c40575c.m165083k(str);
        InputStream inputStreamM165093r = this.f147125i.m165093r(str);
        if (inputStreamM165093r == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        C40575c c40575c2 = this.f147125i;
        if (c40575c2.m165076d() == null) {
            z11 = true;
        }
        c40575c2.m165080h(inputStreamM165093r, z11);
        if (this.f147125i.m165073a().isEmpty()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        OpdsLibraryInfo opdsLibraryInfo = new OpdsLibraryInfo();
        opdsLibraryInfo.setMainUrl(str);
        opdsLibraryInfo.setUuid(C26104j.m106657c(str));
        if (this.f147125i.m165076d() != null) {
            opdsLibraryInfo.setSearchUrl(this.f147125i.m165076d());
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return opdsLibraryInfo;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo887o(OpdsLibraryInfo result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f147124h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f147124h = null;
    }
}
