package nf;

import ae.C0133a;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.bookshelf.InterfaceC6664q;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.IOException;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nf.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37946c implements InterfaceC6664q {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nf.c$a */
    public class a extends AbstractC33340c<String> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String mo879a(ResponseBody responseBody) throws IOException {
            return C37946c.this.m156292d(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nf.c$b */
    public class b implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f140189a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f140190b;

        public b(final MediatorLiveData val$liveData, final LiveData val$apiResponseLiveData) {
            this.f140189a = val$liveData;
            this.f140190b = val$apiResponseLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132376g()) {
                this.f140189a.removeSource(this.f140190b);
                this.f140189a.postValue(response.f125855c);
            } else if (response.m132373d()) {
                this.f140189a.removeSource(this.f140190b);
                this.f140189a.postValue("");
            }
        }
    }

    /* renamed from: c */
    public final LiveData<String> m156291c(CloudDiskFile1 cloudDisk) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<String>> liveDataM140606v0 = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(cloudDisk.getFid(), cloudDisk.getIsMirror(), cloudDisk.getMirrorConfig())).m135176k(new a()).m135168c(C2987b.m4497r(cloudDisk.getFid(), cloudDisk.getIsMirror(), cloudDisk.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140606v0(AccountManager.m97946E().m97969F().getPuid(), cloudDisk.getPuid(), cloudDisk.getObjectId(), cloudDisk.getResid());
        mediatorLiveData.addSource(liveDataM140606v0, new b(mediatorLiveData, liveDataM140606v0));
        return mediatorLiveData;
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6664q
    /* renamed from: a */
    public LiveData<String> mo24307a(Book book) {
        String extras = book.getExtras();
        if (C33960f.m137127c(extras)) {
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.postValue("");
            return mediatorLiveData;
        }
        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C0133a.m637b(extras, CloudDiskFile1.class);
        if (cloudDiskFile1 != null) {
            if (!C33960f.m137137m(cloudDiskFile1.getResid()) && !C33960f.m137137m(cloudDiskFile1.getObjectId())) {
                MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
                mediatorLiveData2.postValue("");
                return mediatorLiveData2;
            }
            return m156291c(cloudDiskFile1);
        }
        MediatorLiveData mediatorLiveData3 = new MediatorLiveData();
        mediatorLiveData3.postValue("");
        return mediatorLiveData3;
    }

    /* renamed from: d */
    public final String m156292d(String raw) {
        if (C26117w.m106865q(raw)) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(raw);
            if (jSONObject.optBoolean("result")) {
                return jSONObject.optString("url");
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return "";
    }
}
