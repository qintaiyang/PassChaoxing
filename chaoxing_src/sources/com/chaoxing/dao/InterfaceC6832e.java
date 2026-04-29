package com.chaoxing.dao;

import com.chaoxing.document.Classify;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.dao.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC6832e {
    boolean delete(String uuid);

    Classify get(String uuid);

    List<Classify> getCatalogs();

    List<Classify> getCatalogs(int type);

    String getUUID(String name);

    String getUUID(String name, int type);

    boolean insert(Classify classify);

    boolean insertIfNotExist(Classify classify);

    boolean isExist(Classify classify);

    boolean isExist(String name);

    boolean update(String uuid, String name);
}
