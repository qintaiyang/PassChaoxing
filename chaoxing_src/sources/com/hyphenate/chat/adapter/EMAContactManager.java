package com.hyphenate.chat.adapter;

import com.hyphenate.chat.EMCursorResult;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAContactManager extends EMABase {
    private Set<EMAContactListener> listeners = new HashSet();

    public EMAContactManager() {
    }

    public List<EMAContact> fetchAllContactsFromServer(EMAError eMAError) {
        return nativeFetchAllContactsFromServer(eMAError);
    }

    public native void nativeAcceptInvitation(String str, EMAError eMAError);

    public native void nativeAddToBlackList(String str, boolean z11, EMAError eMAError);

    public native void nativeDeclineInvitation(String str, EMAError eMAError);

    public native void nativeDeleteContact(String str, EMAError eMAError, boolean z11);

    public native List<EMAContact> nativeFetchAllContactsFromLocal(EMAError eMAError);

    public native List<EMAContact> nativeFetchAllContactsFromServer(EMAError eMAError);

    public native EMCursorResult<EMAContact> nativeFetchAllContactsFromServer_(int i11, String str, EMAError eMAError);

    public native EMAContact nativeFetchContactFromLocal(String str, EMAError eMAError);

    public native List<String> nativeGetBlackListFromDB(EMAError eMAError);

    public native List<String> nativeGetBlackListFromServer(EMAError eMAError);

    public native List<String> nativeGetContactsFromDB(EMAError eMAError);

    public native List<String> nativeGetContactsFromServer(EMAError eMAError);

    public native List<String> nativeGetSelfIdsOnOtherPlatform(EMAError eMAError);

    public native void nativeInit(EMAContactManager eMAContactManager);

    public native void nativeInviteContact(String str, String str2, EMAError eMAError);

    public native void nativeRegisterContactListener(EMAContactListener eMAContactListener);

    public native void nativeRemoveContactListener(EMAContactListener eMAContactListener);

    public native void nativeRemoveFromBlackList(String str, EMAError eMAError);

    public native void nativeSaveBlackList(List<String> list, EMAError eMAError);

    public native void nativeSetContactRemark(String str, String str2, EMAError eMAError);

    public native void nativeSetSupportRosterVersion(boolean z11);

    public EMCursorResult<EMAContact> fetchAllContactsFromServer(int i11, String str, EMAError eMAError) {
        return nativeFetchAllContactsFromServer_(i11, str, eMAError);
    }

    public void registerContactListener(EMAContactListener eMAContactListener) {
        this.listeners.add(eMAContactListener);
        nativeRegisterContactListener(eMAContactListener);
    }

    public void removeContactListener(EMAContactListener eMAContactListener) {
        this.listeners.remove(eMAContactListener);
        nativeRemoveContactListener(eMAContactListener);
    }

    public EMAContactManager(EMAContactManager eMAContactManager) {
        nativeInit(eMAContactManager);
    }

    public void acceptInvitation(String str, EMAError eMAError) {
        nativeAcceptInvitation(str, eMAError);
    }

    public void addToBlackList(String str, boolean z11, EMAError eMAError) {
        nativeAddToBlackList(str, z11, eMAError);
    }

    public void declineInvitation(String str, EMAError eMAError) {
        nativeDeclineInvitation(str, eMAError);
    }

    public void deleteContact(String str, EMAError eMAError, boolean z11) {
        nativeDeleteContact(str, eMAError, z11);
    }

    public List<EMAContact> fetchAllContactsFromLocal(EMAError eMAError) {
        return nativeFetchAllContactsFromLocal(eMAError);
    }

    public EMAContact fetchContactFromLocal(String str, EMAError eMAError) {
        return nativeFetchContactFromLocal(str, eMAError);
    }

    public List<String> getBlackListFromDB(EMAError eMAError) {
        return nativeGetBlackListFromDB(eMAError);
    }

    public List<String> getBlackListFromServer(EMAError eMAError) {
        return nativeGetBlackListFromServer(eMAError);
    }

    public List<String> getContactsFromDB(EMAError eMAError) {
        return nativeGetContactsFromDB(eMAError);
    }

    public List<String> getContactsFromServer(EMAError eMAError) {
        return nativeGetContactsFromServer(eMAError);
    }

    public List<String> getSelfIdsOnOtherPlatform(EMAError eMAError) {
        return nativeGetSelfIdsOnOtherPlatform(eMAError);
    }

    public void inviteContact(String str, String str2, EMAError eMAError) {
        nativeInviteContact(str, str2, eMAError);
    }

    public void removeFromBlackList(String str, EMAError eMAError) {
        nativeRemoveFromBlackList(str, eMAError);
    }

    public void saveBlackList(List<String> list, EMAError eMAError) {
        nativeSaveBlackList(list, eMAError);
    }

    public void setContactRemark(String str, String str2, EMAError eMAError) {
        nativeSetContactRemark(str, str2, eMAError);
    }

    public void setSupportRosterVersion(boolean z11) {
        nativeSetSupportRosterVersion(z11);
    }
}
