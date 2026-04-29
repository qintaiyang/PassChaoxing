package mk;

import androidx.lifecycle.LiveData;
import com.fanzhou.p294to.TData;
import de.C32518b;
import okhttp3.RequestBody;
import t80.InterfaceC40237a;
import t80.InterfaceC40247k;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC37763a {

    /* renamed from: a */
    public static final String f139328a = "https://appcd.chaoxing.com/pdf-convert/";

    @InterfaceC40247k({"Content-type:application/json"})
    @InterfaceC40251o("api/finished/convert/APP_SCAN_IMG2CLOUD")
    /* renamed from: a */
    LiveData<C32518b<TData>> m155296a(@InterfaceC40237a RequestBody body, @InterfaceC40256t("time") long time, @InterfaceC40256t("enc") String enc);

    @InterfaceC40247k({"Content-type:application/json"})
    @InterfaceC40251o("api/IMG2WORD")
    /* renamed from: b */
    LiveData<C32518b<TData>> m155297b(@InterfaceC40237a RequestBody body, @InterfaceC40256t("time") long time, @InterfaceC40256t("enc") String enc);

    @InterfaceC40247k({"Content-type:application/json"})
    @InterfaceC40251o("api/finished/convert/APP_SCAN_IMG2LOCAL")
    /* renamed from: c */
    LiveData<C32518b<TData>> m155298c(@InterfaceC40237a RequestBody body, @InterfaceC40256t("time") long time, @InterfaceC40256t("enc") String enc);

    @InterfaceC40247k({"Content-type:application/json"})
    @InterfaceC40251o("api/IMG2PDF")
    /* renamed from: d */
    LiveData<C32518b<TData>> m155299d(@InterfaceC40237a RequestBody body, @InterfaceC40256t("time") long time, @InterfaceC40256t("enc") String enc);

    @InterfaceC40247k({"Content-type:application/json"})
    @InterfaceC40251o("api/finished/convert/APP_SCAN_IMG2NOTE")
    /* renamed from: e */
    LiveData<C32518b<TData>> m155300e(@InterfaceC40237a RequestBody body, @InterfaceC40256t("time") long time, @InterfaceC40256t("enc") String enc);
}
