package p716kf;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.QuestionInfo;
import com.chaoxing.mobile.clouddisk.bean.CloudApplyRecordResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudCommonListResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudCopyRightResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudCreateFolderResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudCreateShareResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDetailsResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudDownloadAuditResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudFolderShareResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudListResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudShareResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudThirdDataResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudUserAuthResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudUserListResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudZipResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.mobile.clouddisk.bean.MoocFileCrcResponse;
import com.chaoxing.mobile.clouddisk.bean.PPTClassResponseResult;
import com.chaoxing.mobile.clouddisk.bean.ScreenCastStatusResponseResult;
import com.chaoxing.mobile.clouddisk.bean.SharePersonListResponse;
import com.chaoxing.mobile.clouddisk.bean.SubscribeStatusResponse;
import com.chaoxing.mobile.clouddisk.bean.UnitCloudSaveResponse;
import com.chaoxing.mobile.clouddisk.bean.UserToken;
import com.chaoxing.mobile.group.dao.C14163y;
import com.fanzhou.loader.Result;
import de.C32518b;
import et.C32902c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import p678j9.C35109t;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kf.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC35306b {
    @InterfaceC40242f("api/getDirs")
    /* renamed from: A */
    LiveData<C32518b<CloudListResponse>> m140495A(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("page") int page, @InterfaceC40256t("size") int size);

    @InterfaceC40242f("apis/toScreen/toScreenSwitchStatus")
    /* renamed from: A0 */
    InterfaceC39530d<C32518b<ScreenCastStatusResponseResult>> m140496A0();

    @InterfaceC40242f("api/belonger")
    /* renamed from: B */
    LiveData<C32518b<CloudCopyRightResponse>> m140497B(@InterfaceC40256t("objectid") String objectid);

    @InterfaceC40242f("api/sarepan/move")
    /* renamed from: B0 */
    LiveData<C32518b<CloudListResponse>> m140498B0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("resids") String resids, @InterfaceC40256t("fid") String fid);

    @InterfaceC40242f("api/share/updateincode")
    /* renamed from: C */
    LiveData<C32518b<CloudDiskFile1>> m140499C(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("shareid") String shareid);

    @InterfaceC40242f("api/getMyDirAndFiles")
    /* renamed from: C0 */
    LiveData<C32518b<CloudListResponse>> m140500C0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("page") int page, @InterfaceC40256t("size") int size, @InterfaceC40256t("addrec") int addrec, @InterfaceC40256t("showCollect") int showCollect);

    @InterfaceC40242f("api/sharepan/downloadAudit")
    /* renamed from: D */
    LiveData<C32518b<CloudDownloadAuditResponse>> m140501D(@InterfaceC40256t("fid") String fid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("resid") String resid, @InterfaceC40256t("size") int size);

    @InterfaceC40251o("api/newfle")
    @InterfaceC40241e
    /* renamed from: D0 */
    InterfaceC39530d<CloudUploadResponse> m140502D0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fs") long length, @InterfaceC40239c("fndest") String fndest, @InterfaceC40239c("fnorigin") String name, @InterfaceC40239c("date") long date, @InterfaceC40239c("crc") String dataCrc, @InterfaceC40239c("fldid") String fldid);

    @InterfaceC40251o("api/newExtinfoFile")
    @InterfaceC40241e
    /* renamed from: E */
    InterfaceC39530d<CloudBaseResponse> m140503E(@InterfaceC40239c("fldid") String fldid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("type") String type, @InterfaceC40239c("name") String name, @InterfaceC40239c("extinfo") String extinfo, @InterfaceC40239c("favoriteType") int favoriteType);

    @InterfaceC40251o("api/batchSaveRes")
    @InterfaceC40241e
    /* renamed from: E0 */
    LiveData<C32518b<CloudBaseResponse>> m140504E0(@InterfaceC40240d HashMap<String, Object> map);

    @InterfaceC40242f("api/token/uservalid")
    /* renamed from: F */
    LiveData<C32518b<UserToken>> m140505F();

    @InterfaceC40251o("api/share/saveShare2Share")
    @InterfaceC40241e
    /* renamed from: F0 */
    LiveData<C32518b<CloudBaseResponse>> m140506F0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fldid") String fldid, @InterfaceC40239c("shareid") String shareid, @InterfaceC40239c("fromshareid") String fromshareid, @InterfaceC40239c("resids") String resids);

    @InterfaceC40251o("api/sharepan/getAuditRecord")
    @InterfaceC40241e
    /* renamed from: G */
    LiveData<C32518b<CloudApplyRecordResponse>> m140507G(@InterfaceC40239c("fid") String fid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("auditType") int auditType);

    @InterfaceC40251o("api/setupTopSort")
    @InterfaceC40241e
    /* renamed from: G0 */
    LiveData<C32518b<CloudBaseResponse>> m140508G0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c(C14163y.f48657h) String parentId, @InterfaceC40239c("fileinfoIds") String resIds, @InterfaceC40239c("topsorts") String sorts);

    @InterfaceC40251o("api/newfle")
    @InterfaceC40241e
    /* renamed from: H */
    InterfaceC39530d<CloudUploadResponse> m140509H(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fs") String fs2, @InterfaceC40239c("fnorigin") String fnorigin, @InterfaceC40239c("crc") String crc, @InterfaceC40239c("destPathArr") String destPathArr);

    @InterfaceC40242f("api/sarepan/getUserAuth")
    /* renamed from: H0 */
    LiveData<C32518b<CloudUserAuthResponse>> m140510H0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("folderId") String folderId);

    @InterfaceC40251o(C32902c.c.f126783a)
    /* renamed from: I */
    InterfaceC39530d<String> m140511I(@InterfaceC40237a MultipartBody build);

    @InterfaceC40242f("api/share/CopyshareToshare")
    /* renamed from: I0 */
    LiveData<C32518b<CloudListResponse>> m140512I0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("resid") String resid, @InterfaceC40256t("fromshareid") String fromshareid, @InterfaceC40256t("targetshareid") String targetshareid, @InterfaceC40256t("frompuid") String frompuid, @InterfaceC40256t("targetpuid") String targetpuid, @InterfaceC40256t("targetFldid") String targetFldid);

    @InterfaceC40242f("api/share/downloadUrl")
    /* renamed from: J */
    LiveData<C32518b<CloudDetailsResponse>> m140513J(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("sarepuid") String sarepuid, @InterfaceC40256t("objectid") String objectid, @InterfaceC40256t("fleid") String fleid);

    @InterfaceC40251o("api/share/save2share")
    @InterfaceC40241e
    /* renamed from: J0 */
    LiveData<C32518b<CloudBaseResponse>> m140514J0(@InterfaceC40240d HashMap<String, Object> map);

    @InterfaceC40242f("api/share/getDirs")
    /* renamed from: K */
    LiveData<C32518b<CloudListResponse>> m140515K(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("shareid") String shareid, @InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("page") int page, @InterfaceC40256t("size") int size);

    @InterfaceC40251o("api/share/newfld")
    @InterfaceC40241e
    /* renamed from: K0 */
    LiveData<C32518b<CloudCreateFolderResponse>> m140516K0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("name") String name, @InterfaceC40239c("fldid") String fldid, @InterfaceC40239c("shareid") String shareid);

    @InterfaceC40242f("")
    /* renamed from: L */
    LiveData<C32518b<CloudDiskFile1>> m140517L(@InterfaceC40261y String url);

    @InterfaceC40242f("api/sarepan/delete")
    /* renamed from: L0 */
    LiveData<C32518b<CloudBaseResponse>> m140518L0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("resids") String resids, @InterfaceC40256t("fid") String fid);

    @InterfaceC40251o("api/sarepan/newfle")
    @InterfaceC40241e
    /* renamed from: M */
    LiveData<C32518b<CloudUploadResponse>> m140519M(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("type") String sarep_public, @InterfaceC40239c("fs") long length, @InterfaceC40239c("name") String name, @InterfaceC40239c("date") long date, @InterfaceC40239c("crc") String dataCrc, @InterfaceC40239c("fldid") String fldid, @InterfaceC40239c("fid") String fid);

    @InterfaceC40251o(C32902c.c.f126783a)
    /* renamed from: M0 */
    InterfaceC39530d<String> m140520M0(@InterfaceC40257u Map<String, String> map, @InterfaceC40237a MultipartBody build);

    @InterfaceC40242f("api/v2/getResourceDetailUrl")
    /* renamed from: N */
    LiveData<C35109t<CloudShareResponse>> m140521N(@InterfaceC40257u Map<String, String> map);

    @InterfaceC40242f("api/unZipAndRar")
    /* renamed from: N0 */
    LiveData<C32518b<CloudZipResponse>> m140522N0(@InterfaceC40256t("resid") String resid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("frompuid") String frompuid, @InterfaceC40256t("parentid") String fldid, @InterfaceC40256t("visibility") boolean visibility);

    @InterfaceC40251o(C32902c.c.f126783a)
    /* renamed from: O */
    InterfaceC39530d<String> m140523O(@InterfaceC40237a MultipartBody build, @InterfaceC40257u Map<String, String> map);

    @InterfaceC40251o("api/sharepan/saveFolderMemberAuth")
    @InterfaceC40241e
    /* renamed from: O0 */
    LiveData<C32518b<CloudBaseResponse>> m140524O0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fid") String fid, @InterfaceC40239c("folderId") String folderId, @InterfaceC40239c("memberAuthArray") String memberAuthArray);

    @InterfaceC40251o("api/share/newExtinfoFile")
    @InterfaceC40241e
    /* renamed from: P */
    InterfaceC39530d<CloudBaseResponse> m140525P(@InterfaceC40239c("fldid") String fldid, @InterfaceC40239c("shareid") String shareid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("type") String type, @InterfaceC40239c("name") String name, @InterfaceC40239c("extinfo") String extinfo, @InterfaceC40239c("favoriteType") int favoriteType);

    @InterfaceC40242f("api/share/removeJoinedShares")
    /* renamed from: P0 */
    LiveData<C32518b<CloudBaseResponse>> m140526P0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("shareids") String shareids);

    @InterfaceC40242f
    /* renamed from: Q */
    LiveData<C32518b<CloudListResponse>> m140527Q(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o("api/sharepan/deleteFolderAuthMembers")
    @InterfaceC40241e
    /* renamed from: Q0 */
    LiveData<C32518b<CloudBaseResponse>> m140528Q0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fid") String fid, @InterfaceC40239c("folderId") String folderId, @InterfaceC40239c("ids") String id2);

    @InterfaceC40251o("api/rename")
    @InterfaceC40241e
    /* renamed from: R */
    LiveData<C32518b<CloudCreateFolderResponse>> m140529R(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("name") String name, @InterfaceC40239c("resid") String resid);

    @InterfaceC40242f("api/share/userslist")
    /* renamed from: R0 */
    LiveData<C32518b<SharePersonListResponse>> m140530R0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("shareid") String shareid, @InterfaceC40256t("page") int page, @InterfaceC40256t("size") int size, @InterfaceC40256t("showCreator") int showCreator);

    @InterfaceC40242f
    /* renamed from: S */
    LiveData<C32518b<CloudListResponse>> m140531S(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o("api/share/newfle")
    @InterfaceC40241e
    /* renamed from: S0 */
    InterfaceC39530d<CloudUploadResponse> m140532S0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("shareid") String shareid, @InterfaceC40239c("crc") String dataCrc, @InterfaceC40239c("fs") long length, @InterfaceC40239c("fn") String fndest, @InterfaceC40239c("fldid") String fldid);

    @InterfaceC40242f("api/sarepan/list?showCollect=1")
    /* renamed from: T */
    LiveData<C32518b<CloudListResponse>> m140533T(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("page") int page, @InterfaceC40256t("size") int size, @InterfaceC40256t("fid") String fid);

    @InterfaceC40251o("api/sharepan/addFolderAuthMembers")
    @InterfaceC40241e
    /* renamed from: T0 */
    LiveData<C32518b<CloudBaseResponse>> m140534T0(@InterfaceC40240d Map<String, String> requestMap);

    @InterfaceC40251o("upload/sarepan")
    /* renamed from: U */
    InterfaceC39530d<String> m140535U(@InterfaceC40237a MultipartBody build);

    @InterfaceC40251o("api/favorite/getUserFavoriteStatus")
    @InterfaceC40241e
    /* renamed from: U0 */
    LiveData<C32518b<SubscribeStatusResponse>> m140536U0(@InterfaceC40240d Map<String, String> requestMap);

    @InterfaceC40242f("api/extfilesInfo")
    /* renamed from: V */
    LiveData<C32518b<CloudObject>> m140537V(@InterfaceC40256t("resids") String resids, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("objectId") String objectId);

    @InterfaceC40251o("api/share/rename")
    @InterfaceC40241e
    /* renamed from: V0 */
    LiveData<C32518b<CloudCreateFolderResponse>> m140538V0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("name") String name, @InterfaceC40239c("resid") String resid, @InterfaceC40239c("shareid") String shareid);

    @InterfaceC40251o("api/crc2fle")
    @InterfaceC40241e
    /* renamed from: W */
    InterfaceC39530d<CloudUploadResponse> m140539W(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fs") long length, @InterfaceC40239c("fnorigin") String name, @InterfaceC40239c("date") long date, @InterfaceC40239c("crc") String dataCrc);

    @InterfaceC40251o("")
    /* renamed from: W0 */
    InterfaceC39530d<String> m140540W0(@InterfaceC40261y String url, @InterfaceC40257u Map<String, String> map, @InterfaceC40237a MultipartBody build);

    @InterfaceC40242f("apis/user/getUserByPuid")
    /* renamed from: X */
    LiveData<C32518b<SharePersonListResponse>> m140541X(@InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("api/delete")
    /* renamed from: X0 */
    LiveData<C32518b<CloudBaseResponse>> m140542X0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("resids") String resids);

    @InterfaceC40251o("api/share/cancel")
    @InterfaceC40241e
    /* renamed from: Y */
    LiveData<C32518b<CloudBaseResponse>> m140543Y(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("shareids") String resid);

    @InterfaceC40251o("api/share/save")
    @InterfaceC40241e
    /* renamed from: Y0 */
    InterfaceC39530d<CloudBaseResponse> m140544Y0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("shareid") String shareid, @InterfaceC40239c("target") String target, @InterfaceC40239c("resids") String resids);

    @InterfaceC40251o("api/crc2fle")
    @InterfaceC40241e
    /* renamed from: Z */
    LiveData<C32518b<CloudUploadResponse>> m140545Z(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fs") long length, @InterfaceC40239c("fnorigin") String name, @InterfaceC40239c("date") long date, @InterfaceC40239c("crc") String dataCrc);

    @InterfaceC40242f("api/crcStorageStatus")
    /* renamed from: Z0 */
    LiveData<C32518b<FileCrcResponse>> m140546Z0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("crc") String crc);

    @InterfaceC40242f("api/token/uservalid")
    /* renamed from: a */
    InterfaceC39530d<UserToken> m140547a();

    @InterfaceC40242f("api/crcstatus")
    /* renamed from: a0 */
    InterfaceC39530d<FileCrcResponse> m140548a0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("crc") String crc);

    @InterfaceC40251o("api/share/newfle")
    @InterfaceC40241e
    /* renamed from: a1 */
    LiveData<C32518b<CloudUploadResponse>> m140549a1(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fs") long fs2, @InterfaceC40239c("fn") String fn2, @InterfaceC40239c("shareid") String shareid, @InterfaceC40239c("crc") String crc, @InterfaceC40239c("fldid") String fldid);

    @InterfaceC40251o("upload/uploadfile")
    /* renamed from: b */
    InterfaceC39530d<String> m140550b(@InterfaceC40237a MultipartBody multipartBody);

    @InterfaceC40242f("api/media/info")
    /* renamed from: b0 */
    InterfaceC39530d<CloudMediaResponse> m140551b0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fleid") String resId, @InterfaceC40256t("objectid") String objectId);

    @InterfaceC40242f("")
    /* renamed from: b1 */
    LiveData<C32518b<MoocFileCrcResponse>> m140552b1(@InterfaceC40261y String url, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("crc") String crc);

    @InterfaceC40251o("")
    /* renamed from: c */
    InterfaceC39530d<CloudUploadResponse> m140553c(@InterfaceC40261y String url, @InterfaceC40257u Map<String, String> map, @InterfaceC40237a MultipartBody build);

    @InterfaceC40251o(C32902c.c.f126783a)
    /* renamed from: c0 */
    InterfaceC39530d<CloudUploadResponse> m140554c0(@InterfaceC40257u Map<String, String> map, @InterfaceC40237a MultipartBody build);

    @InterfaceC40251o("api/favorite/delUserFavorite")
    @InterfaceC40241e
    /* renamed from: c1 */
    LiveData<C32518b<CloudBaseResponse>> m140555c1(@InterfaceC40240d Map<String, String> requestMap);

    @InterfaceC40242f("api/checkAndCreateShare")
    /* renamed from: d */
    LiveData<C32518b<CloudFolderShareResponse>> m140556d(@InterfaceC40256t("resid") String resid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("frompuid") String frompuid, @InterfaceC40256t("resids") String resids, @InterfaceC40256t("type") String type, @InterfaceC40256t("vt") String vt2, @InterfaceC40256t("pantype") String pantype);

    @InterfaceC40242f("api/share/create")
    /* renamed from: d0 */
    LiveData<C32518b<CloudFolderShareResponse>> m140557d0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("resids") String resids, @InterfaceC40256t("type") String type, @InterfaceC40256t("vt") String vt2, @InterfaceC40256t("pantype") String pantype);

    @InterfaceC40242f("api/getDownloadUrl")
    /* renamed from: d1 */
    LiveData<C32518b<CloudDetailsResponse>> m140558d1(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fleid") String fleid);

    @InterfaceC40251o("api/share/save")
    @InterfaceC40241e
    /* renamed from: e */
    LiveData<C32518b<CloudBaseResponse>> m140559e(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("shareid") String shareid, @InterfaceC40239c("target") String target, @InterfaceC40239c("resids") String resids);

    @InterfaceC40242f("")
    /* renamed from: e0 */
    InterfaceC39530d<MoocFileCrcResponse> m140560e0(@InterfaceC40261y String url, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("crc") String crc);

    @InterfaceC40251o("api/newfld")
    @InterfaceC40241e
    /* renamed from: e1 */
    LiveData<C32518b<CloudCreateFolderResponse>> m140561e1(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("name") String name, @InterfaceC40239c("pntid") String pntid);

    @InterfaceC40242f("api/extfilesInfo")
    /* renamed from: f */
    LiveData<C32518b<Result>> m140562f(@InterfaceC40256t("resids") String resids, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("objectId") String objectId);

    @InterfaceC40251o("api/share/JoinShareFolder")
    @InterfaceC40241e
    /* renamed from: f0 */
    LiveData<C32518b<CloudBaseResponse>> m140563f0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("shareId") String shareId, @InterfaceC40239c("puidRoleArray") String puidRoleArray);

    @InterfaceC40251o("api/userFileSort")
    @InterfaceC40241e
    /* renamed from: f1 */
    LiveData<C32518b<CloudBaseResponse>> m140564f1(@InterfaceC40239c("puid") String puid, @InterfaceC40239c(C14163y.f48657h) String parentId, @InterfaceC40239c("fileinfoIds") String resIds, @InterfaceC40239c("sorts") String sorts);

    @InterfaceC40251o("api/share/savefrom")
    @InterfaceC40241e
    /* renamed from: g */
    LiveData<C32518b<CloudBaseResponse>> m140565g(@InterfaceC40240d HashMap<String, Object> map);

    @InterfaceC40251o("api/recyclebin/empty")
    @InterfaceC40241e
    /* renamed from: g0 */
    LiveData<C32518b<CloudBaseResponse>> m140566g0(@InterfaceC40239c("puid") String puid);

    @InterfaceC40242f("")
    /* renamed from: g1 */
    LiveData<C32518b<DataModel<QuestionInfo>>> m140567g1(@InterfaceC40261y String url, @InterfaceC40256t("uid") String puid, @InterfaceC40256t("resId") String resId, @InterfaceC40256t("objectId") String objectId);

    @InterfaceC40242f("api/share/move")
    /* renamed from: h */
    LiveData<C32518b<CloudListResponse>> m140568h(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("shareid") String shareid, @InterfaceC40256t("resids") String resids);

    @InterfaceC40242f("api/getSharedDirAndFiles")
    /* renamed from: h0 */
    LiveData<C32518b<CloudListResponse>> m140569h0(@InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40251o("api/checkFiles")
    @InterfaceC40241e
    /* renamed from: h1 */
    InterfaceC39530d<String> m140570h1(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fid") String fid, @InterfaceC40239c("fileArray") String fileArray);

    @InterfaceC40242f("api/extfilesInfo")
    /* renamed from: i */
    LiveData<C32518b<CloudDiskFile1>> m140571i(@InterfaceC40256t("resids") String resids, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("objectId") String objectId);

    @InterfaceC40251o("api/convert/getMediaDurations")
    @InterfaceC40241e
    /* renamed from: i0 */
    LiveData<C32518b<CloudListResponse>> m140572i0(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("api/share/delete")
    /* renamed from: i1 */
    LiveData<C32518b<CloudBaseResponse>> m140573i1(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("shareid") String shareids, @InterfaceC40256t("resids") String resids);

    @InterfaceC40251o("api/sarepan/rename")
    @InterfaceC40241e
    /* renamed from: j */
    LiveData<C32518b<CloudCreateFolderResponse>> m140574j(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("name") String name, @InterfaceC40239c("resid") String resid, @InterfaceC40239c("fid") String fid);

    @InterfaceC40242f
    /* renamed from: j0 */
    InterfaceC39530d<Result> m140575j0(@InterfaceC40261y String url);

    @InterfaceC40251o("widget/teachingPlan/cloudPptBeginClass")
    @InterfaceC40241e
    /* renamed from: j1 */
    LiveData<C32518b<PPTClassResponseResult>> m140576j1(@InterfaceC40239c("pptData") String pptData);

    @InterfaceC40251o("upload/uploadfile")
    /* renamed from: k */
    InterfaceC39530d<CloudBaseResponse> m140577k(@InterfaceC40237a MultipartBody multipartBody);

    @InterfaceC40251o("api/getFldResWithName")
    @InterfaceC40241e
    /* renamed from: k0 */
    InterfaceC39530d<CloudListResponse> m140578k0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("name") String name, @InterfaceC40239c("restype") String resType, @InterfaceC40239c("autoCreate") int autoCreate, @InterfaceC40239c("destPathArr") String destPathArr);

    @InterfaceC40242f
    /* renamed from: k1 */
    InterfaceC39530d<C32518b<String>> m140579k1(@InterfaceC40261y String url);

    @InterfaceC40242f("api/getDownloadUrl")
    /* renamed from: l */
    InterfaceC39530d<CloudDetailsResponse> m140580l(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fleid") String fleid);

    @InterfaceC40251o("api/sarepan/newfld")
    @InterfaceC40241e
    /* renamed from: l0 */
    LiveData<C32518b<CloudCreateFolderResponse>> m140581l0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("name") String name, @InterfaceC40239c("fldid") String fldid, @InterfaceC40239c("fid") String fid);

    @InterfaceC40251o("api/share/editShareFolderInfo")
    @InterfaceC40241e
    /* renamed from: l1 */
    LiveData<C32518b<CloudBaseResponse>> m140582l1(@InterfaceC40240d HashMap<String, Object> map);

    @InterfaceC40251o("upload/saveUrlResource")
    @InterfaceC40241e
    /* renamed from: m */
    InterfaceC39530d<CloudBaseResponse> m140583m(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("resourcePath") String resourcePath, @InterfaceC40239c("resourceName") String resourceName, @InterfaceC40239c("resourcetype") String resourcetype, @InterfaceC40239c("fldid") String fldid, @InterfaceC40239c("topuid") String topuid);

    @InterfaceC40251o("api/recyclebin/restore")
    @InterfaceC40241e
    /* renamed from: m0 */
    LiveData<C32518b<CloudBaseResponse>> m140584m0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("resids") String resids);

    @InterfaceC40251o("api/belonger/updateSelf")
    @InterfaceC40241e
    /* renamed from: m1 */
    LiveData<C32518b<CloudBaseResponse>> m140585m1(@InterfaceC40239c("objectid") String objectid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("intro") String intro);

    @InterfaceC40242f("api/sarepan/save")
    /* renamed from: n */
    LiveData<C32518b<UnitCloudSaveResponse>> m140586n(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("resids") String resids, @InterfaceC40256t("frompuid") String frompuid, @InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("fid") String fid);

    @InterfaceC40251o("api/newShareFld")
    @InterfaceC40241e
    /* renamed from: n0 */
    LiveData<C32518b<CloudCreateFolderResponse>> m140587n0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("name") String name, @InterfaceC40239c("pntid") String pntid, @InterfaceC40239c("shareType") String shareType, @InterfaceC40239c("vt") String vt2, @InterfaceC40239c("puidRoleArray") String puidRoleArray);

    @InterfaceC40242f("api/share/getShareFolderUserRole")
    /* renamed from: n1 */
    LiveData<C32518b<CloudUserAuthResponse>> m140588n1(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("shareId") String shareId);

    @InterfaceC40242f("api/objectid2DownloadUrl")
    /* renamed from: o */
    LiveData<C32518b<CloudDetailsResponse>> m140589o(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("objectid") String objectid);

    @InterfaceC40242f("api/setupTop")
    /* renamed from: o0 */
    LiveData<C32518b<CloudBaseResponse>> m140590o0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fileinfoId") String fileinfoId, @InterfaceC40256t(C14163y.f48657h) String parentId);

    @InterfaceC40242f("api/recyclebin/list")
    /* renamed from: o1 */
    LiveData<C32518b<CloudCommonListResponse>> m140591o1(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("page") int page, @InterfaceC40256t("size") int size);

    @InterfaceC40251o("upload/share")
    /* renamed from: p */
    InterfaceC39530d<String> m140592p(@InterfaceC40237a MultipartBody multipartBody);

    @InterfaceC40251o("api/newfle")
    @InterfaceC40241e
    /* renamed from: p0 */
    LiveData<C32518b<CloudUploadResponse>> m140593p0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fs") long length, @InterfaceC40239c("fndest") String fndest, @InterfaceC40239c("fnorigin") String name, @InterfaceC40239c("date") long date, @InterfaceC40239c("crc") String dataCrc, @InterfaceC40239c("fldid") String fldid);

    @InterfaceC40242f("api/share/delusers")
    /* renamed from: p1 */
    LiveData<C32518b<CloudBaseResponse>> m140594p1(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("shareid") String shareid, @InterfaceC40256t("users") String users);

    @InterfaceC40251o(C32902c.c.f126783a)
    /* renamed from: q */
    InterfaceC39530d<CloudUploadResponse> m140595q(@InterfaceC40237a MultipartBody build);

    @InterfaceC40251o("api/share/newfle")
    @InterfaceC40241e
    /* renamed from: q0 */
    LiveData<C32518b<CloudUploadResponse>> m140596q0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("shareid") String shareid, @InterfaceC40239c("crc") String dataCrc, @InterfaceC40239c("fs") long length, @InterfaceC40239c("fn") String fndest, @InterfaceC40239c("fldid") String fldid);

    @InterfaceC40251o("api/share/create")
    @InterfaceC40241e
    /* renamed from: r */
    LiveData<C32518b<CloudCreateShareResponse>> m140597r(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("resids") String resids, @InterfaceC40239c("type") String type, @InterfaceC40239c("vt") String vt2);

    @InterfaceC40251o("")
    /* renamed from: r0 */
    InterfaceC39530d<String> m140598r0(@InterfaceC40261y String url, @InterfaceC40257u Map<String, String> map, @InterfaceC40237a MultipartBody build);

    @InterfaceC40242f("api/share/content?showCollect=1")
    /* renamed from: s */
    LiveData<C32518b<CloudListResponse>> m140599s(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("shareid") String shareid, @InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("size") int size, @InterfaceC40256t("page") int page);

    @InterfaceC40251o("")
    /* renamed from: s0 */
    InterfaceC39530d<String> m140600s0(@InterfaceC40261y String url, @InterfaceC40237a MultipartBody build, @InterfaceC40257u Map<String, String> map);

    @InterfaceC40251o("api/recyclebin/delres")
    @InterfaceC40241e
    /* renamed from: t */
    LiveData<C32518b<CloudBaseResponse>> m140601t(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("resids") String resids);

    @InterfaceC40242f("api/extfilesInfo")
    /* renamed from: t0 */
    LiveData<C32518b<DataModel<List<CloudObject>>>> m140602t0(@InterfaceC40256t("resids") String resids, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("objectId") String objectId);

    @InterfaceC40242f("api/move")
    /* renamed from: u */
    LiveData<C32518b<CloudListResponse>> m140603u(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("resids") String resids);

    @InterfaceC40242f
    /* renamed from: u0 */
    LiveData<C32518b<Result>> m140604u0(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o("api/sharepan/getFolderAuthMembers")
    @InterfaceC40241e
    /* renamed from: v */
    LiveData<C32518b<CloudUserListResponse>> m140605v(@InterfaceC40239c("fid") String fid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("folderId") String folderId);

    @InterfaceC40242f("api/share/downloadUrl")
    /* renamed from: v0 */
    LiveData<C32518b<String>> m140606v0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("sarepuid") String sarepuid, @InterfaceC40256t("objectid") String objectid, @InterfaceC40256t("fleid") String fleid);

    @InterfaceC40242f("api/crcstatus")
    /* renamed from: w */
    LiveData<C32518b<FileCrcResponse>> m140607w(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("crc") String crc);

    @InterfaceC40242f("api/cancalTop")
    /* renamed from: w0 */
    LiveData<C32518b<CloudBaseResponse>> m140608w0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fileinfoId") String fileinfoId, @InterfaceC40256t(C14163y.f48657h) String parentId);

    @InterfaceC40242f("api/share/copyUserRes2Share")
    /* renamed from: x */
    LiveData<C32518b<CloudListResponse>> m140609x(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("shareid") String shareid, @InterfaceC40256t("resids") String resids);

    @InterfaceC40242f("api/media/info")
    /* renamed from: x0 */
    LiveData<C32518b<CloudMediaResponse>> m140610x0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fleid") String resId, @InterfaceC40256t("objectid") String objectId);

    @InterfaceC40242f("api/sarepan/dirlist")
    /* renamed from: y */
    LiveData<C32518b<CloudListResponse>> m140611y(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("page") int page, @InterfaceC40256t("size") int size, @InterfaceC40256t("fid") String fid);

    @InterfaceC40242f("api/getShareDirs")
    /* renamed from: y0 */
    LiveData<C32518b<CloudListResponse>> m140612y0(@InterfaceC40256t("fldid") String fldid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40251o
    @InterfaceC40241e
    /* renamed from: z */
    LiveData<C32518b<CloudThirdDataResponse>> m140613z(@InterfaceC40261y String url, @InterfaceC40239c("name") String name);

    @InterfaceC40242f("api/crcStorageStatus")
    /* renamed from: z0 */
    InterfaceC39530d<FileCrcResponse> m140614z0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("crc") String crc);
}
