package p1126yl;

import com.chaoxing.mobile.rss.NPChannelInfo;
import com.chaoxing.mobile.rss.NPSiteInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssCloudSubscriptionInfo;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.chaoxing.mobile.rss.RssNewsDetailInfo;
import com.chaoxing.mobile.rss.RssSiteInfo;
import com.chaoxing.video.document.AudioChannelInfo;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.util.C26117w;
import p654ig.C33972c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yl.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41651g {
    /* renamed from: h */
    public static RssChannelItemInfo m168669h(RssFavoriteInfo favoriteInfo) {
        if (favoriteInfo == null) {
            return null;
        }
        RssChannelItemInfo rssChannelItemInfo = new RssChannelItemInfo();
        rssChannelItemInfo.setAdrCover(favoriteInfo.getCover());
        rssChannelItemInfo.setCataId(favoriteInfo.getCataId());
        rssChannelItemInfo.setChnlUuid(favoriteInfo.getChnlUuid());
        rssChannelItemInfo.setDescription(favoriteInfo.getAbstracts());
        rssChannelItemInfo.setId(favoriteInfo.getNewsId());
        rssChannelItemInfo.setInsertTime(favoriteInfo.getInsertTime());
        rssChannelItemInfo.setIphCover(favoriteInfo.getCover());
        rssChannelItemInfo.setLink(null);
        rssChannelItemInfo.setPubDate(favoriteInfo.getPubData());
        rssChannelItemInfo.setResourceType(favoriteInfo.getResourceType());
        rssChannelItemInfo.setTitle(favoriteInfo.getTitle());
        rssChannelItemInfo.setArticle(favoriteInfo.getArticle());
        rssChannelItemInfo.setAuthor(favoriteInfo.getAuthor());
        rssChannelItemInfo.setIsbn(favoriteInfo.getIsbn());
        rssChannelItemInfo.setDeatilUrl(favoriteInfo.getDetailUrl());
        rssChannelItemInfo.setSource(favoriteInfo.getSource());
        rssChannelItemInfo.setSourceUrl(favoriteInfo.getSourceUrl());
        rssChannelItemInfo.setVersion(favoriteInfo.getVersion());
        return rssChannelItemInfo;
    }

    /* renamed from: i */
    public static RssNewsDetailInfo m168670i(RssFavoriteInfo favoriteInfo) {
        if (favoriteInfo == null) {
            return null;
        }
        RssNewsDetailInfo rssNewsDetailInfo = new RssNewsDetailInfo();
        rssNewsDetailInfo.setAdrCover(favoriteInfo.getCover());
        rssNewsDetailInfo.setChnlUuid(null);
        rssNewsDetailInfo.setDescription(favoriteInfo.getAbstracts());
        rssNewsDetailInfo.setId(favoriteInfo.getNewsId());
        rssNewsDetailInfo.setInsertTime(favoriteInfo.getInsertTime());
        rssNewsDetailInfo.setIphCover(favoriteInfo.getCover());
        rssNewsDetailInfo.setLink(favoriteInfo.getDetailUrl());
        rssNewsDetailInfo.setPubDate(favoriteInfo.getPubData());
        rssNewsDetailInfo.setTitle(favoriteInfo.getTitle());
        rssNewsDetailInfo.setArticle(favoriteInfo.getArticle());
        rssNewsDetailInfo.setSource(favoriteInfo.getSource());
        rssNewsDetailInfo.setSourceUrl(favoriteInfo.getSourceUrl());
        rssNewsDetailInfo.setVersion(favoriteInfo.getVersion());
        return rssNewsDetailInfo;
    }

    /* renamed from: l */
    public static RssChannelItemInfo m168673l(RssSiteInfo siteInfo) {
        if (siteInfo == null) {
            return null;
        }
        RssChannelItemInfo rssChannelItemInfo = new RssChannelItemInfo();
        rssChannelItemInfo.setAdrCover(siteInfo.getCover());
        rssChannelItemInfo.setChnlUuid(null);
        rssChannelItemInfo.setArticle(siteInfo.getArticle());
        rssChannelItemInfo.setDescription(siteInfo.getAbstracts());
        rssChannelItemInfo.setId(siteInfo.getId());
        rssChannelItemInfo.setInsertTime(siteInfo.getInsertTime());
        rssChannelItemInfo.setIphCover(siteInfo.getCover());
        rssChannelItemInfo.setLink(siteInfo.getArticleLink());
        rssChannelItemInfo.setResourceType(siteInfo.getResourceType());
        rssChannelItemInfo.setPubDate(siteInfo.getPubData());
        rssChannelItemInfo.setTitle(siteInfo.getTitle());
        rssChannelItemInfo.setSource(siteInfo.getSource());
        rssChannelItemInfo.setSourceUrl(siteInfo.getSourceUrl());
        rssChannelItemInfo.setReVersion(siteInfo.getReversion());
        rssChannelItemInfo.setVersion(siteInfo.getVersion());
        return rssChannelItemInfo;
    }

    /* renamed from: m */
    public static RssNewsDetailInfo m168674m(RssSiteInfo siteInfo) {
        if (siteInfo == null) {
            return null;
        }
        RssNewsDetailInfo rssNewsDetailInfo = new RssNewsDetailInfo();
        rssNewsDetailInfo.setAdrCover(siteInfo.getCover());
        rssNewsDetailInfo.setChnlUuid(null);
        rssNewsDetailInfo.setDescription(siteInfo.getAbstracts());
        rssNewsDetailInfo.setId(siteInfo.getId());
        rssNewsDetailInfo.setInsertTime(siteInfo.getInsertTime());
        rssNewsDetailInfo.setIphCover(siteInfo.getCover());
        rssNewsDetailInfo.setLink(siteInfo.getArticleLink());
        rssNewsDetailInfo.setPubDate(siteInfo.getPubData());
        rssNewsDetailInfo.setTitle(siteInfo.getTitle());
        rssNewsDetailInfo.setArticle(siteInfo.getArticle());
        rssNewsDetailInfo.setSource(siteInfo.getSource());
        rssNewsDetailInfo.setSourceUrl(siteInfo.getSourceUrl());
        rssNewsDetailInfo.setVersion(siteInfo.getVersion());
        return rssNewsDetailInfo;
    }

    /* renamed from: a */
    public static RssChannelInfo m168662a(AudioChannelInfo audioChannelInfo) {
        if (audioChannelInfo == null) {
            return null;
        }
        RssChannelInfo rssChannelInfo = new RssChannelInfo();
        rssChannelInfo.setCataName(audioChannelInfo.getCataid());
        rssChannelInfo.setChannel(audioChannelInfo.getName());
        rssChannelInfo.setUuid(audioChannelInfo.getDxid());
        rssChannelInfo.setResourceType(4);
        rssChannelInfo.setVideoOwner(audioChannelInfo.getAuthor());
        rssChannelInfo.setEpisode(audioChannelInfo.getItemCount());
        rssChannelInfo.setJsonStr(audioChannelInfo.getJsonStr());
        return rssChannelInfo;
    }

    /* renamed from: b */
    public static RssChannelInfo m168663b(NPChannelInfo npChannelInfo) {
        if (npChannelInfo == null) {
            return null;
        }
        RssChannelInfo rssChannelInfo = new RssChannelInfo();
        rssChannelInfo.setCataName("报纸");
        rssChannelInfo.setChannel(npChannelInfo.getNpName());
        rssChannelInfo.setUuid(npChannelInfo.getDxid());
        rssChannelInfo.setImgUrl(npChannelInfo.getCover());
        rssChannelInfo.setSorder(npChannelInfo.getSorder());
        rssChannelInfo.setResourceType(2);
        rssChannelInfo.setJsonStr(npChannelInfo.getJsonStr());
        return rssChannelInfo;
    }

    /* renamed from: c */
    public static NPSiteInfo m168664c(RssChannelItemInfo channelItem) {
        if (channelItem == null) {
            return null;
        }
        NPSiteInfo nPSiteInfo = new NPSiteInfo();
        nPSiteInfo.setId(channelItem.getId());
        nPSiteInfo.setTitle(channelItem.getTitle());
        nPSiteInfo.setCover(channelItem.getIphCover());
        nPSiteInfo.setInsertTime(channelItem.getInsertTime());
        nPSiteInfo.setPubData(channelItem.getPubDate());
        nPSiteInfo.setResourceType(channelItem.getResourceType());
        nPSiteInfo.setAbstracts(channelItem.getDescription());
        nPSiteInfo.setArticleLink(channelItem.getLink());
        nPSiteInfo.setSource(channelItem.getSource());
        nPSiteInfo.setSourceUrl(channelItem.getSourceUrl());
        nPSiteInfo.setVersion(channelItem.getVersion());
        nPSiteInfo.setReversion(channelItem.getReVersion());
        return nPSiteInfo;
    }

    /* renamed from: d */
    public static RssSiteInfo m168665d(RssChannelItemInfo channelItem) {
        if (channelItem == null) {
            return null;
        }
        RssSiteInfo rssSiteInfo = new RssSiteInfo();
        rssSiteInfo.setId(channelItem.getId());
        rssSiteInfo.setTitle(channelItem.getTitle());
        rssSiteInfo.setCover(channelItem.getIphCover());
        rssSiteInfo.setInsertTime(channelItem.getInsertTime());
        rssSiteInfo.setPubData(channelItem.getPubDate());
        rssSiteInfo.setAbstracts(channelItem.getDescription());
        rssSiteInfo.setResourceType(channelItem.getResourceType());
        rssSiteInfo.setSource(channelItem.getSource());
        rssSiteInfo.setSourceUrl(channelItem.getSourceUrl());
        rssSiteInfo.setVersion(channelItem.getVersion());
        return rssSiteInfo;
    }

    /* renamed from: e */
    public static SearchResultInfo m168666e(RssChannelItemInfo channelItemInfo) {
        if (channelItemInfo == null) {
            return null;
        }
        SearchResultInfo searchResultInfo = new SearchResultInfo();
        searchResultInfo.setDxid(channelItemInfo.getId());
        searchResultInfo.setTitle(channelItemInfo.getTitle());
        searchResultInfo.setAuthor(channelItemInfo.getAuthor());
        searchResultInfo.setKname(channelItemInfo.getAuthor());
        searchResultInfo.setIsbn(channelItemInfo.getIsbn());
        searchResultInfo.setYear(channelItemInfo.getPubDate());
        searchResultInfo.setDetailUrl(channelItemInfo.getDeatilUrl());
        searchResultInfo.setIntroduce(channelItemInfo.getDescription());
        searchResultInfo.setCoverUrl(channelItemInfo.getAdrCover());
        searchResultInfo.setImgLink(channelItemInfo.getAdrCover());
        return searchResultInfo;
    }

    /* renamed from: f */
    public static RssCollectionsInfo m168667f(RssCloudSubscriptionInfo cloudSubscription) {
        if (cloudSubscription == null) {
            return null;
        }
        RssCollectionsInfo rssCollectionsInfo = new RssCollectionsInfo();
        rssCollectionsInfo.setLogoUrl(cloudSubscription.getLinkUrl());
        if (cloudSubscription.getScribeType() == 5) {
            rssCollectionsInfo.setLogoUrl(cloudSubscription.getCover());
        } else {
            rssCollectionsInfo.setCover(cloudSubscription.getCover());
        }
        rssCollectionsInfo.setLastUpdate(0L);
        rssCollectionsInfo.setOrder(0);
        rssCollectionsInfo.setReadOffline(0);
        rssCollectionsInfo.setResourceType(cloudSubscription.getScribeType());
        if (!C26117w.m106865q(cloudSubscription.getUuid())) {
            rssCollectionsInfo.setSiteId(cloudSubscription.getUuid());
        } else if (!C26117w.m106865q(cloudSubscription.getDxid())) {
            rssCollectionsInfo.setSiteId(cloudSubscription.getDxid());
        }
        rssCollectionsInfo.setSiteName(cloudSubscription.getName());
        rssCollectionsInfo.setAudioEpisode(cloudSubscription.getItemCount());
        return rssCollectionsInfo;
    }

    /* renamed from: g */
    public static RssChannelInfo m168668g(RssCollectionsInfo collection) {
        if (collection == null) {
            return null;
        }
        RssChannelInfo rssChannelInfo = new RssChannelInfo();
        rssChannelInfo.setUuid(collection.getSiteId());
        rssChannelInfo.setChannel(collection.getSiteName());
        rssChannelInfo.setImgUrl(collection.getCover());
        rssChannelInfo.setResourceType(collection.getResourceType());
        rssChannelInfo.setCataName(collection.getCateId());
        rssChannelInfo.setLogoUrl(collection.getLogoUrl());
        rssChannelInfo.setSorder(collection.getOrder());
        rssChannelInfo.setEpisode(collection.getAudioEpisode());
        rssChannelInfo.setMsg(collection.getMsg());
        return rssChannelInfo;
    }

    /* renamed from: j */
    public static RssFavoriteInfo m168671j(RssNewsDetailInfo newsDetail) {
        if (newsDetail == null) {
            return null;
        }
        RssFavoriteInfo rssFavoriteInfo = new RssFavoriteInfo();
        rssFavoriteInfo.setAbstracts(newsDetail.getDescription());
        rssFavoriteInfo.setArticle(newsDetail.getArticle());
        rssFavoriteInfo.setCover(newsDetail.getAdrCover());
        rssFavoriteInfo.setInsertTime(newsDetail.getInsertTime());
        rssFavoriteInfo.setNewsId(newsDetail.getId());
        rssFavoriteInfo.setPubData(newsDetail.getPubDate());
        rssFavoriteInfo.setTitle(newsDetail.getTitle());
        rssFavoriteInfo.setResourceType(newsDetail.getResourceType());
        rssFavoriteInfo.setSource(newsDetail.getSource());
        rssFavoriteInfo.setSourceUrl(newsDetail.getSourceUrl());
        rssFavoriteInfo.setChnlUuid(newsDetail.getChnlUuid());
        rssFavoriteInfo.setCataId(newsDetail.getCataId());
        rssFavoriteInfo.setVersion(newsDetail.getVersion());
        return rssFavoriteInfo;
    }

    /* renamed from: k */
    public static RssSiteInfo m168672k(RssNewsDetailInfo newsDetailInfo) {
        if (newsDetailInfo == null) {
            return null;
        }
        RssSiteInfo rssSiteInfo = new RssSiteInfo();
        rssSiteInfo.setId(newsDetailInfo.getId());
        rssSiteInfo.setTitle(newsDetailInfo.getTitle());
        rssSiteInfo.setCover(newsDetailInfo.getIphCover());
        rssSiteInfo.setInsertTime(newsDetailInfo.getInsertTime());
        rssSiteInfo.setPubData(newsDetailInfo.getPubDate());
        rssSiteInfo.setAbstracts(newsDetailInfo.getDescription());
        rssSiteInfo.setArticle(newsDetailInfo.getArticle());
        rssSiteInfo.setArticleLink(newsDetailInfo.getLink());
        rssSiteInfo.setSource(newsDetailInfo.getSource());
        rssSiteInfo.setSourceUrl(newsDetailInfo.getSourceUrl());
        rssSiteInfo.setVersion(newsDetailInfo.getVersion());
        return rssSiteInfo;
    }

    /* renamed from: n */
    public static RssChannelInfo m168675n(C33972c videoChannelInfo) {
        if (videoChannelInfo == null) {
            return null;
        }
        RssChannelInfo rssChannelInfo = new RssChannelInfo();
        rssChannelInfo.setCataName(videoChannelInfo.m137237g());
        rssChannelInfo.setChannel(videoChannelInfo.m137238h());
        rssChannelInfo.setImgUrl(videoChannelInfo.m137232b());
        rssChannelInfo.setUuid(videoChannelInfo.m137233c());
        rssChannelInfo.setResourceType(3);
        rssChannelInfo.setVideoOwner(videoChannelInfo.m137231a());
        rssChannelInfo.setJsonStr(videoChannelInfo.m137235e());
        return rssChannelInfo;
    }
}
