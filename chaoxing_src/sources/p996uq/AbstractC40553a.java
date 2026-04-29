package p996uq;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.pathserver.PathResponse;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.pdz.download.DownloadOverflowStrategy;
import com.chaoxing.router.reader.bean.CBookOnline;
import er.C32879a;
import er.C32882d;
import er.InterfaceC32880b;
import gr.C33382b;
import gr.C33386f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import p637hx.C33715o;
import p929rq.C39597e;
import p929rq.C39599g;
import p949sq.AbstractC40082a;
import p949sq.C40085d;
import p949sq.C40086e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC40553a extends AbstractC40082a implements InterfaceC40555c {

    /* renamed from: e */
    public C32882d f147937e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uq.a$a */
    public class a implements InterfaceC32880b {

        /* renamed from: a */
        public final /* synthetic */ C39597e f147938a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f147939b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: uq.a$a$a, reason: collision with other inner class name */
        public class C42323a implements Observer<C40086e<C39597e>> {
            public C42323a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable C40086e<C39597e> resource) {
                a.this.f147939b.setValue(resource);
            }
        }

        public a(final C39597e val$pageInfo, final MediatorLiveData val$pageLiveData) {
            this.f147938a = val$pageInfo;
            this.f147939b = val$pageLiveData;
        }

        @Override // er.InterfaceC32880b
        /* renamed from: b */
        public void mo133685b(File downFile) {
            if (downFile == null || !downFile.exists()) {
                this.f147939b.postValue(C40086e.m162956b(this.f147938a));
            } else {
                this.f147938a.m160683p(downFile.getAbsolutePath());
                this.f147939b.addSource(AbstractC40553a.this.mo164967g(this.f147938a), new C42323a());
            }
        }

        @Override // er.InterfaceC32880b
        public void onCancel() {
            this.f147939b.postValue(C40086e.m162955a(this.f147938a));
        }

        @Override // er.InterfaceC32880b
        public void onError(String msg) {
            this.f147939b.postValue(C40086e.m162956b(this.f147938a));
        }
    }

    /* renamed from: g */
    public abstract LiveData<C40086e<C39597e>> mo164967g(C39597e pageInfo);

    @Override // p996uq.InterfaceC40555c
    /* renamed from: a */
    public LiveData<C40086e<C39597e>> mo164963a(C39597e pageInfo) {
        return this.f146078a.m160741w() ? m164968h(pageInfo) : mo164967g(pageInfo);
    }

    /* renamed from: d */
    public final Map<String, String> m164964d(String pageUrl) {
        String sSAuth;
        HashMap map = new HashMap();
        CBookOnline cBookOnlineM160725g = this.f146078a.m160725g();
        map.put(PathResponse.HTTP_HREAD_BOOKAUTH, cBookOnlineM160725g.getBookAuth());
        map.put(PathResponse.HTTP_HREAD_SERVERAUTH, cBookOnlineM160725g.getServerAuth());
        int iM160738t = this.f146078a.m160738t();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(iM160738t);
        String str = "";
        sb2.append("");
        map.put(PathResponse.HTTP_HREAD_HDDINFO, sb2.toString());
        URI uriM164965e = m164965e(pageUrl);
        if (this.f146078a.m160723e() == 50) {
            sSAuth = C40085d.m162949a().m162952d().getSSAuth(uriM164965e == null ? "" : uriM164965e.getPath(), cBookOnlineM160725g.getUserAccount(), iM160738t);
        } else if (this.f146078a.m160723e() == 51) {
            sSAuth = C40085d.m162949a().m162951c().getSSAuth(uriM164965e == null ? "" : uriM164965e.getPath(), cBookOnlineM160725g.getUserAccount(), iM160738t);
        } else {
            sSAuth = "";
        }
        map.put(PathResponse.HTTP_HREAD_SSAUTH, sSAuth);
        map.put(PathResponse.HTTP_HREAD_SSRANDOM, cBookOnlineM160725g.getSsRand());
        map.put(PathResponse.HTTP_HREAD_SSCT, cBookOnlineM160725g.getSsct());
        map.put("SSOIAC", "");
        String strReplaceAll = C33382b.m135264i().replaceAll(" ", "");
        try {
            str = new String(CReader.get().getCallback().getCReaderCurUserName().getBytes(C33715o.f129071g), "ISO-8859-1");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        map.put("User-Agent", strReplaceAll + " " + str);
        return map;
    }

    /* renamed from: e */
    public final URI m164965e(String pdgUrl) {
        try {
            return new URI(pdgUrl);
        } catch (URISyntaxException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public final String m164966f() {
        File file = new File(this.f146078a.m160722d());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: h */
    public final LiveData<C40086e<C39597e>> m164968h(C39597e pageInfo) {
        String pdgFileName;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (this.f146078a.m160723e() == 50) {
            pdgFileName = C33386f.m135290d(pageInfo.m160674g(), pageInfo.m160673f(), 0);
        } else {
            if (this.f146078a.m160730l() == null) {
                mediatorLiveData.setValue(C40086e.m162957c("缺少infoRule.dat"));
                return mediatorLiveData;
            }
            pdgFileName = C40085d.m162949a().m162951c().getPdgFileName(this.f146078a.m160730l().getAbsolutePath(), pageInfo.m160674g(), pageInfo.m160673f());
        }
        File file = new File(m164966f() + File.separator + pdgFileName);
        if (file.exists()) {
            pageInfo.m160683p(file.getAbsolutePath());
            return mo164967g(pageInfo);
        }
        String bookUrl = this.f146078a.m160725g().getBookUrl();
        String str = String.format("%s%s", bookUrl.substring(0, bookUrl.lastIndexOf("/") + 1), pdgFileName);
        try {
            this.f147937e.m133688c(new C32879a(str, pdgFileName, m164964d(str)), new a(pageInfo, mediatorLiveData));
            return mediatorLiveData;
        } catch (Exception unused) {
            mediatorLiveData.setValue(C40086e.m162956b(pageInfo));
            return mediatorLiveData;
        }
    }

    public AbstractC40553a(C39599g bookStorage) {
        super(bookStorage);
        this.f147937e = new C32882d.b().m133692d(3).m133690b(m164966f()).m133693e(DownloadOverflowStrategy.DropBefore).m133689a();
    }
}
