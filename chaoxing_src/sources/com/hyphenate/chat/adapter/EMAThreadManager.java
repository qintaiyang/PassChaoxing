package com.hyphenate.chat.adapter;

import com.hyphenate.chat.EMCursorResult;
import com.hyphenate.chat.adapter.message.EMAMessage;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAThreadManager extends EMABase {
    public EMCursorResult<EMAThreadInfo> getJoinedThreadsFromServer(int i11, String str, EMAError eMAError) {
        return nativeGetJoinedThreadsFromServer(i11, str, eMAError);
    }

    public native void nativeAddListener(EMAThreadManagerListener eMAThreadManagerListener);

    public native void nativeChangeThreadName(String str, String str2, EMAError eMAError);

    public native EMAThreadInfo nativeCreateThread(String str, String str2, String str3, EMAError eMAError);

    public native void nativeDestroyThread(String str, EMAError eMAError);

    public native EMCursorResult<String> nativeFetchThreadMembers(String str, int i11, String str2, EMAError eMAError);

    public native EMCursorResult<EMAThreadInfo> nativeGetJoinedThreadsFromServer(int i11, String str, EMAError eMAError);

    public native EMCursorResult<EMAThreadInfo> nativeGetJoinedThreadsFromServer(String str, int i11, String str2, EMAError eMAError);

    public native EMAThreadInfo nativeGetThreadFromServer(String str, EMAError eMAError);

    public native EMCursorResult<EMAThreadInfo> nativeGetThreadsFromServer(String str, int i11, String str2, EMAError eMAError);

    public native Map<String, EMAMessage> nativeGetThreadsLatestMessage(List<String> list, EMAError eMAError);

    public native EMAThreadInfo nativeJoinThread(String str, EMAError eMAError);

    public native void nativeLeaveThread(String str, EMAError eMAError);

    public native void nativeRemoveListener(EMAThreadManagerListener eMAThreadManagerListener);

    public native void nativeRemoveMemberFromThread(String str, String str2, EMAError eMAError);

    public native void nativeRemoveMembersFromThread(String str, List<String> list, EMAError eMAError);

    public EMCursorResult<EMAThreadInfo> getJoinedThreadsFromServer(String str, int i11, String str2, EMAError eMAError) {
        return nativeGetJoinedThreadsFromServer(str, i11, str2, eMAError);
    }

    public void addListener(EMAThreadManagerListener eMAThreadManagerListener) {
        nativeAddListener(eMAThreadManagerListener);
    }

    public EMAThreadInfo createThread(String str, String str2, String str3, EMAError eMAError) {
        return nativeCreateThread(str, str2, str3, eMAError);
    }

    public void destroyThread(String str, EMAError eMAError) {
        nativeDestroyThread(str, eMAError);
    }

    public EMCursorResult<String> fetchThreadMembers(String str, int i11, String str2, EMAError eMAError) {
        return nativeFetchThreadMembers(str, i11, str2, eMAError);
    }

    public EMAThreadInfo getThreadFromServer(String str, EMAError eMAError) {
        return nativeGetThreadFromServer(str, eMAError);
    }

    public EMCursorResult<EMAThreadInfo> getThreadsFromServer(String str, int i11, String str2, EMAError eMAError) {
        return nativeGetThreadsFromServer(str, i11, str2, eMAError);
    }

    public Map<String, EMAMessage> getThreadsLatestMessage(List<String> list, EMAError eMAError) {
        return nativeGetThreadsLatestMessage(list, eMAError);
    }

    public EMAThreadInfo joinThread(String str, EMAError eMAError) {
        return nativeJoinThread(str, eMAError);
    }

    public void leaveThread(String str, EMAError eMAError) {
        nativeLeaveThread(str, eMAError);
    }

    public void removeListener(EMAThreadManagerListener eMAThreadManagerListener) {
        nativeRemoveListener(eMAThreadManagerListener);
    }

    public void removeMemberFromThread(String str, String str2, EMAError eMAError) {
        nativeRemoveMemberFromThread(str, str2, eMAError);
    }

    public void removeMembersFromThread(String str, List<String> list, EMAError eMAError) {
        nativeRemoveMembersFromThread(str, list, eMAError);
    }

    public void updateChatThreadName(String str, String str2, EMAError eMAError) {
        nativeChangeThreadName(str, str2, eMAError);
    }
}
