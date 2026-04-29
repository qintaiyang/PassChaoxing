package uk;

import android.content.Context;
import com.chaoxing.video.document.VideoPlayRecordInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ht.C33694i;
import java.util.Iterator;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: uk.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40545d extends MyAsyncTask<String, VideoPlayRecordInfo, C35200b> {

    /* renamed from: h */
    public InterfaceC26057a f147915h;

    /* renamed from: i */
    public C33694i f147916i;

    /* renamed from: j */
    public int f147917j;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f147915h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f147915h = asyncTaskListener;
    }

    /* renamed from: x */
    public void m164952x(int currentPage) {
        this.f147917j = currentPage;
    }

    public C40545d(Context context) {
        this.f147916i = C33694i.m136407g(context);
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ C35200b mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C35200b c35200bM164949u = m164949u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c35200bM164949u;
    }

    /* renamed from: u */
    public C35200b m164949u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (params.length > 0) {
            this.f147916i.m136410c(params[0]);
        } else {
            Iterator<VideoPlayRecordInfo> it = this.f147916i.m136415i(10, this.f147917j).iterator();
            while (it.hasNext()) {
                mo889q(it.next());
            }
        }
        C35200b c35200b = new C35200b();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c35200b;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(C35200b result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f147915h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(VideoPlayRecordInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f147915h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
