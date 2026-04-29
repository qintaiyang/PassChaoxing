# Source Code Mapping

> 反编译源码中混淆类名与真实功能的映射关系
> Mapping between obfuscated class names and their actual functionality

## Quick Reference

| Obfuscated | Readable Name | Function |
|-----------|---------------|----------|
| `C40267b` | `BaseUrlConstants` | 22 base URL domain constants |
| `C2986a` | `DomainConstants` | pan-yz/noteyd/groupyd/notice domains |
| `InterfaceC41629a` | `IMChatApi` | 64 IM/chat/space API endpoints |
| `InterfaceC41941b` | `CircleApi` | Circle/topic/praise/label APIs |
| `InterfaceC41940a` | `CircleFolderApi` | Circle folder management APIs |
| `InterfaceC37479e` | `LabelTodoApi` | Label and Todo CRUD APIs |
| `InterfaceC37478d` | `CourseManageApi` | Course/ware/plan APIs |
| `InterfaceC37474b` | `CourseCreateApi` | Course creation APIs |
| `InterfaceC35144c` | `AiDoorApi` | AI door chat learning APIs |
| `InterfaceC35307c` | `CloudTokenApi` | Cloud storage token API |
| `InterfaceC19019a` | `NoticeApi` | Notice/announcement APIs |
| `C20077a2` | `EncSignGenerator` | Sign-in enc signature (MD5) |
| `C26104j` | `MD5Util` | MD5 hash utility |
| `C26117w` | `StringUtil` | String comparison utility |
| `C32950d` | `RSAUtil` | RSA encryption utility |
| `Encrypt` | `AESDESCrypto` | AES/DES encrypt/decrypt + JNI |
| `C40492a` | `ApiUrlRouter` | API path → base URL router |
| `C37463d` | `FaceDetectionApi` | Face detection Retrofit config |
| `C35095f` | `RetrofitClientBuilder` | Retrofit client builder |
| `C32535s` | `RetrofitServiceFactory` | Dynamic Retrofit service factory |
| `C11582i0` | `CourseEncAuth` | Course enc/CozeAuth generator |
| `C10021j` | `ChatDESConst` | Chat DES algorithm constants |

## Retrofit Annotation → Base URL

| Annotation | Maps To | Domain |
|-----------|---------|--------|
| `@InterfaceC40242f` | GET request | `mooc1-api.chaoxing.com` |
| `@InterfaceC40251o` | POST request | `mobilelearn.chaoxing.com` |
| `@InterfaceC40239c` | Field param | — |
| `@InterfaceC40256t` | Query param | — |
| `@InterfaceC40240d` | Body map | — |
| `@InterfaceC40241e` | Form-encoded | — |
| `@InterfaceC40237a` | Multipart | — |
| `@InterfaceC40259w` | Streaming | — |

## Full Directory Mapping

| Obfuscated Dir | Content Description |
|---------------|-------------------|
| `p963tb/` | Base URL constants (C40267b) |
| `p047bk/` | Domain constants (C2986a, C2987b) |
| `ye/` | IM/Chat/Space API (InterfaceC41629a) |
| `p1157zh/` | Circle/Topic API (InterfaceC41941a, C41940a) |
| `p746lm/` | Label/Todo/Course API (InterfaceC37479e, C37478d) |
| `p745ll/` | Course Create API (InterfaceC37474b) |
| `p684jg/` | AI Door API (InterfaceC35144c) |
| `p716kf/` | Cloud Token API (InterfaceC35307c) |
| `p983ub/` | API URL Router (C40492a) |
| `p743lh/` | Face Detection Config (C37463d) |
| `p678j9/` | Retrofit Builder (C35095f) |
| `de/` | Retrofit Factory (C32535s) |
| `t80/` | Retrofit Annotations (all @Interface*) |
| `p563f2/` | RSA Utility (C32950d, C32947a) |
| `mt/` | Obfuscated constants (C37811a) |
| `com/chaoxing/mobile/office/utils/` | Enc/签到签名 (C20077a2) |
| `com/chaoxing/libencrypt/` | AES/DES Crypto (Encrypt) |
| `com/fanzhou/util/` | MD5/String utils (C26104j, C26117w) |
| `com/chaoxing/mobile/course/persistence/` | Course enc auth (C11582i0) |
| `com/chaoxing/mobile/chat/util/` | Chat DES const (C10021j) |
| `com/chaoxing/mobile/notify/` | Notice API (InterfaceC19019a) |
| `com/chaoxing/fanya/common/model/` | Course/OpenClassInfo models |
