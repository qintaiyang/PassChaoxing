# 超星学习通API完整文档

> **项目**: 超星学习通逆向工程\
> **版本**: v28.0\
> **API总数**: 516个\
> **测试通过率**: 51.5% (262/509)\
> **Base URL域名**: 41个\
> **生成日期**: 2026-04-29

***

## 目录

1. [快速开始](#快速开始)
2. [Base URL域名参考](#base-url域名参考)
3. [通用返回格式](#通用返回格式)
4. [API分类索引](#api分类索引)

***

## 快速开始

### 安装

```Shell
pip install requests
```

### 基本用法

```python
from client_production import ChaoxingAPI

# 1. 创建API实例
api = ChaoxingAPI()

# 2. 登录
if api.login('13800138000', 'your_password'):
    print(f"登录成功: {api.name}")

# 3. 获取课程列表
courses = api.get_courses()
for c in courses:
    print(f"课程: {c['name']} (ID: {c['courseId']})")

# 4. 使用第一个课程测试API
course = api.get_first_course()
cid = course['courseId']      # 课程ID
clid = course['classId']      # 班级ID
cpi = course['cpi']           # 课程个人标识(自动获取)

# 5. 获取课程章节
chapters = api.get_course_chapters(cid)
if chapters['success']:
    for ch in chapters.get('data', []):
        print(f"  章节: {ch.get('name')}")

# 6. 获取作业列表
homework = api.get_homework_list(cid, clid)
if homework['success']:
    print(f"作业数: {len(homework.get('data', []))}")

# 7. 获取学生统计
stats = api.get_student_stats(cid, clid)
if stats['success']:
    print(f"学生统计: {stats.get('data')}")

# 8. 获取通知列表
notices = api.get_course_notices(cid)
if notices['success']:
    for n in notices.get('data', []):
        print(f"  通知: {n.get('title')}")

# 9. 获取考试列表
exams = api.get_exam_list(cid, clid)
if exams['success']:
    print(f"考试数: {len(exams.get('data', []))}")

# 10. 退出登录
api.logout()
```

### 关键概念

| 参数          | 说明     | 示例            | 获取方式                                             |
| ----------- | ------ | ------------- | ------------------------------------------------ |
| `course_id` | 课程ID   | `'231234567'` | `get_courses()` 返回的 `courseId`                   |
| `class_id`  | 班级ID   | `'12345678'`  | `get_courses()` 返回的 `classId`                    |
| `cpi`       | 课程个人标识 | `'abc123...'` | `get_courses()` 自动获取，或 `self.get_cpi(course_id)` |
| `puid`      | 平台用户ID | `'123456789'` | 登录后自动设置 `self.puid`                              |
| `uid`       | 用户ID   | `'123456789'` | 登录后自动设置 `self.uid`                               |
| `enc`       | 加密签名   | `'a1b2c3...'` | `calc_enc()` 计算                                  |

### 会话管理

```python
# 登录后session自动保持
api.login('phone', 'password')

# 获取当前状态
print(f"UID: {api.uid}")
print(f"PUID: {api.puid}")
print(f"Name: {api.name}")
print(f"Courses: {len(api.courses_data)}")

# 请求间隔建议
import time
time.sleep(1)  # 建议每次请求间隔1-2秒
```

***

## Base URL域名参考

| 常量                 | 域名                                 | 用途      | API数量  |
| ------------------ | ---------------------------------- | ------- | ------ |
| `BASE_MOBILELEARN` | <https://mobilelearn.chaoxing.com> | 148个API | <br /> |
| `BASE_MOOC`        | <https://mooc1-api.chaoxing.com>   | 129个API | <br /> |
| `BASE_STRUCTUREYD` | <https://structureyd.chaoxing.com> | 51个API  | <br /> |
| `BASE_IM`          | <https://im.chaoxing.com>          | 49个API  | <br /> |
| `BASE_GROUPYD`     | <https://groupyd.chaoxing.com>     | 41个API  | <br /> |
| `BASE_PAN_YZ`      | <https://pan-yz.chaoxing.com>      | 29个API  | <br /> |
| `BASE_MOOC2`       | <https://mooc2-ans.chaoxing.com>   | 21个API  | <br /> |
| `BASE_CVP`         | <https://cv-p.chaoxing.com>        | 15个API  | <br /> |
| `BASE_APPSWH`      | <https://appswh.chaoxing.com>      | 14个API  | <br /> |
| `BASE_PASSPORT`    | <https://passport2.chaoxing.com>   | 13个API  | <br /> |
| `BASE_DETECT`      | <https://detect.chaoxing.com>      | 11个API  | <br /> |
| `BASE_USERYD`      | <https://useryd.chaoxing.com>      | 11个API  | <br /> |
| `BASE_LEARN`       | <https://learn.chaoxing.com>       | 8个API   | <br /> |
| `BASE_MOOC_ORIG`   | <https://mooc.chaoxing.com>        | 7个API   | <br /> |
| `BASE_TODO`        | <https://todo.chaoxing.com>        | 7个API   | <br /> |
| `BASE_NOTEYD`      | <https://noteyd.chaoxing.com>      | 6个API   | <br /> |
| `BASE_UNKNOWN`     | ?                                  | 4个API   | <br /> |
| `BASE_STATISTICYD` | <https://statisticyd.chaoxing.com> | 4个API   | <br /> |
| `BASE_X`           | <https://x.chaoxing.com>           | 2个API   | <br /> |
| `BASE_STUDY_API`   | ?                                  | 1个API   | <br /> |
| `BASE_REC2`        | <https://rec2.chaoxing.com>        | 1个API   | <br /> |

> **注意**: API内部自动处理base URL路由，开发者无需手动指定域名。

***

## 加密算法参考

学习通App使用了多种加密算法保护数据。以下是从反编译源码提取的全部算法及Python实现。

### 算法总览

| # | 算法                       | 密钥                 | 用途             |
| - | ------------------------ | ------------------ | -------------- |
| 1 | **MD5**                  | `P$M$rjqrtBq&#bM!` | 签到签名(enc)      |
| 2 | **MD5**                  | `2024!@#$qwePOi~`  | 课程认证签名(enc)    |
| 3 | **AES/ECB/PKCS5Padding** | UTF-8密码字节          | WebView通信/SP存储 |
| 4 | **DES**                  | UTF-8密码            | 聊天消息解密         |
| 5 | **RSA/ECB/PKCS1Padding** | X.509公钥(Base64)    | 日志上传加密         |
| 6 | **Hex编码**                | N/A                | 存储编码           |
| 7 | **JNI原生(libencrypt.so)** | 原生密钥               | DES变体解密        |

> 源码依据: [C20077a2.java](../chaoxing_src/readable/crypto/EncSignGenerator.java), [Encrypt.java](../chaoxing_src/readable/crypto/AESDESCrypto.java), [C26104j.java](../chaoxing_src/readable/crypto/MD5Util.java), [C32950d.java](../chaoxing_src/readable/crypto/RSAUtil.java), [C11582i0.java](../chaoxing_src/readable/course/CourseEncAuth.java)

***

### 1. MD5 签到签名 (`enc` 参数)

**源码**: `com/chaoxing/mobile/office/utils/C20077a2.java`

```Python
public static final String SIGN_KEY = "P$M$rjqrtBq&#bM!";

public static String sign(Object obj, String time) {
    return md5("[" + obj + "][" + SIGN_KEY + "][" + time + "]");
}
```

**公式**: `MD5([数据][P$M$rjqrtBq&#bM!][yyyyMMddHHmmss])`

**验证逻辑**: 服务器检查 `computed_md5 == enc`，且时间差 ≤ 1小时。

**Python实现**:

```python
import hashlib
from datetime import datetime

SIGN_KEY = "P$M$rjqrtBq&#bM!"

def sign_enc(data: str, t: str = None) -> str:
    """生成签到enc签名"""
    t = t or datetime.now().strftime("%Y%m%d%H%M%S")
    return hashlib.md5(f"[{data}][{SIGN_KEY}][{t}]".encode()).hexdigest()
```

**适用API**: `submit_sign`, `submit_location_sign`, `submit_qrcode_sign`, `submit_punch`

***

### 2. MD5 课程认证签名

**源码**: `com/chaoxing/mobile/course/persistence/C11582i0.java`

```java
String ts = System.currentTimeMillis() + "";
String enc = md5(courseId + "&" + isStudent + "&" + ts + "2024!@#$qwePOi~");
```

**公式**: `MD5(courseId&isStudent&timestamp&2024!@#$qwePOi~)`

**Python实现**:

```python
import time

COZEA_KEY = "2024!@#$qwePOi~"

def coze_enc(course_id: str, is_student: str = "1") -> str:
    ts = str(int(time.time() * 1000))
    return hashlib.md5(f"{course_id}&{is_student}&{ts}{COZEA_KEY}".encode()).hexdigest()
```

***

### 3. AES/ECB/PKCS5Padding

**源码**: `com/chaoxing/libencrypt/Encrypt.java`

```java
public static byte[] dec(String key, byte[] ciphertext) throws Exception {
    Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
    cipher.init(2, new SecretKeySpec(key.getBytes("UTF-8"), "AES"));
    return cipher.doFinal(ciphertext);
}
```

**特点**: 密钥直接来自UTF-8字符串(非标准KDF)，必须16/24/32字节。密文为Base64编码。

**Python实现**:

```python
from Crypto.Cipher import AES
import base64

def aes_ecb_decrypt(key: str, ciphertext_b64: str) -> str:
    cipher = AES.new(key.encode('utf-8'), AES.MODE_ECB)
    data = cipher.decrypt(base64.b64decode(ciphertext_b64))
    return data[:-data[-1]].decode('utf-8')  # 移除PKCS5填充

def aes_ecb_encrypt(key: str, plaintext: str) -> str:
    cipher = AES.new(key.encode('utf-8'), AES.MODE_ECB)
    data = plaintext.encode('utf-8')
    pad = 16 - len(data) % 16
    data += bytes([pad] * pad)
    return base64.b64encode(cipher.encrypt(data)).decode()
```

**适用场景**: WebView通信、SharedPreferences本地存储

***

### 4. DES 聊天消息解密

**源码**: `com/chaoxing/mobile/chat/util/C10021j.java`

```java
public static final String DES = "DES";
// Encrypt.java:
public static byte[] desDecrypt(String key, byte[] data) throws Exception {
    SecretKey k = SecretKeyFactory.getInstance("DES")
        .generateSecret(new DESKeySpec(key.getBytes("UTF-8")));
    Cipher cipher = Cipher.getInstance("DES");
    cipher.init(2, k);
    return cipher.doFinal(data);
}
```

**Python实现**:

```python
from Crypto.Cipher import DES
import binascii

def des_decrypt(key: str, hex_ciphertext: str) -> str:
    cipher = DES.new(key.encode('utf-8')[:8], DES.MODE_ECB)
    data = cipher.decrypt(binascii.unhexlify(hex_ciphertext))
    return data[:-data[-1]].decode('utf-8', errors='ignore')
```

**适用**: IM聊天消息解密

***

### 5. RSA/ECB/PKCS1Padding

**源码**: `p563f2/C32950d.java`

```java
public static byte[] encrypt(String data, String publicKeyB64) throws Throwable {
    PublicKey pk = KeyFactory.getInstance("RSA")
        .generatePublic(new X509EncodedKeySpec(Base64.decode(publicKeyB64)));
    Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
    cipher.init(1, pk);
    // 分块加密(每块最大117字节 for 2048-bit RSA)
    ...
}
```

**Python实现**:

```python
from Crypto.Cipher import PKCS1_v1_5
from Crypto.PublicKey import RSA
import base64

def rsa_encrypt_large(data: str, public_key_b64: str) -> bytes:
    key = RSA.import_key(base64.b64decode(public_key_b64))
    cipher = PKCS1_v1_5.new(key)
    raw = data.encode('utf-8')
    result = b''
    for i in range(0, len(raw), 117):
        result += cipher.encrypt(raw[i:i+117])
    return result
```

**适用**: 日志上传到服务器

***

### 6. Hex编解码

```python
def bytes_to_hex(data: bytes) -> str:
    return data.hex().upper()

def hex_to_bytes(hex_str: str) -> bytes:
    return bytes.fromhex(hex_str)
```

***

### 7. cpi参数 (非加密)

`cpi` 代表 "course person id"，是明文标识符：

```python
# 从 get_courses() 自动获取，无需加密
cpi = course['cpi']
```

***

### 加密使用场景速查

| 场景                | 算法       | 密钥来源               | 方向      |
| ----------------- | -------- | ------------------ | ------- |
| 签到提交              | MD5      | `P$M$rjqrtBq&#bM!` | 客户端→服务端 |
| 课程认证              | MD5      | `2024!@#$qwePOi~`  | 客户端→服务端 |
| WebView通信         | AES-ECB  | HTTP响应动态密码         | 服务端→客户端 |
| SharedPreferences | AES-ECB  | ContentProvider密钥  | 客户端本地   |
| 聊天消息              | DES      | 动态密码               | 服务端→客户端 |
| 日志上传              | RSA-2048 | 服务端公钥              | 客户端→服务端 |
| 存储编码              | Hex      | N/A                | 客户端本地   |

---

### 8. Native层 (SO库) 加密 — 完整分析

学习通包含 **5个原生SO库**，从ARM64反编译还原。以下是各库的加密与安全功能分析。

**源码目录**: `e:\data\nixiang\chaoxing_native/`

**反编译工具**: Capstone 5.0.7 (ARM64 → C)
**目标架构**: ARM64 (aarch64)

| SO库 | 文件 | 功能 |
|------|------|------|
| `libencrypt.so` | `libencrypt.c` (644KB) | DES加解密(Java层→JNI) |
| `libsecuritylib.so` | `libsecuritylib.c` (249KB) | MD5/Base64/RSA/设备指纹/签名 |
| `libRiskStub.so` | `libRiskStub.c` (300KB) | Frida检测/反调试/Hook检测 |
| `libDexHelper.so` | — | 梆梆加固核心库 |
| `libxhook.so` | — | Hook拦截库 |

---

#### 8.1 libencrypt.so — DES解密引擎

**JNI入口** (ARM64地址 `0x16010`):

```c
// Java_com_chaoxing_libencrypt_Encrypt_desDecrypt
// 参数: JNIEnv*, jclass, jint type, jstring data
// 返回: jstring (解密后的明文)
void Java_com_chaoxing_libencrypt_Encrypt_desDecrypt(void) {
    // compare w2, #1          — 检查 type 参数
    // if(!=) goto #0x160f0    — type≠1 则走另一分支
    // ldrb w8, [x8, #0xa20]   — 加载静态密钥标志
    // blr x8                  — 调用JNI回调获取密钥
    // blr x8                  — 调用JNI NewStringUTF
    // call #0x32e30           — 调用内部DES解密函数
}
```

**算法特点**:
- 使用**动态密钥**：密钥通过JNI回调从Java层获取（`CallStaticObjectMethod`）
- 支持**多种DES模式**：通过`type`整数参数切换
- 返回解密后的Java String

**Java层调用** (`Encrypt.java`):

```java
static { System.loadLibrary("encrypt"); }
public static native String desDecrypt(int type, String data);
public static native void native_init(Context context);
```

**native_init** (地址 `0x161a4`, 386条指令):
- 初始化加密上下文
- 通过`CallObjectMethod`回调Java层获取配置参数
- 设置静态密钥标志位

**Python等效实现**（模拟JNI回调模式）:

```python
from Crypto.Cipher import DES
import binascii

# type=1: 标准DES ECB模式
# type≠1: 另一种DES变体（密钥来源于Java层回调）

def native_des_decrypt(type_val: int, encrypted_hex: str, 
                       java_key: str = None) -> str:
    """模拟 libencrypt.so 的 desDecrypt
    type=1: 标准DES解密
    type≠1: 留给Java层回调获取密钥
    """
    if type_val == 1:
        # 标准DES - 密钥来自Java层
        key = java_key or "chaoxing"  # 示例密钥
        cipher = DES.new(key.encode()[:8], DES.MODE_ECB)
        data = cipher.decrypt(binascii.unhexlify(encrypted_hex))
        return data[:-data[-1]].decode('utf-8', errors='ignore')
    else:
        # 变体模式 - 密钥通过JNI回调获取
        # 需要实际密钥（通过逆向libencrypt.so内部逻辑获得）
        raise NotImplementedError("需要JNI回调密钥")
```

---

#### 8.2 libsecuritylib.so — MD5/Base64/RSA/签名引擎

**JNI入口函数** (共5个):

| JNI方法 | 地址 | 功能 | 指令数 |
|---------|------|------|--------|
| `CxDevice_getDeviceInfo` | `0x78754` | 生成设备指纹 | 752 |
| `CxDevice_decryptDeviceInfo` | `0x79314` | 解密设备信息 | 216 |
| `SecurityLib_cryptUserAgent` | `0x7a9ec` | 加密UserAgent | 316 |
| `SecurityLib_verifyJsSign` | `0x7aedc` | 验证JS签名 | 124 |
| `SecurityLib_webRequestSign` | `0x7b0cc` | Web请求签名 | 604 |

**内部加密模块**:

##### MD5 类 (地址 `0x76d88`)

```cpp
class MD5 {
public:
    MD5();                          // 构造函数 - 初始化IV (0x76d88)
    void reset();                   // 重置状态 (0x76da0)
    void update(const uint8_t*, size_t);  // 更新数据 (0x76dd0)
    void digest();                  // 计算最终哈希 (0x77184)
    void encode(uint32_t*, uint8_t*, size_t);  // 编码结果 (0x77b94)
    void decode(uint8_t*, uint32_t*, size_t);  // 解码输入 (0x77bd8)
    void bytesToHexString(uint8_t*, size_t);   // 字节转十六进制 (0x77bf8)
};
```

**标准MD5初始化向量** (地址 `0x50000+0xfd0`):
```
A = 0x67452301, B = 0xEFCDAB89
C = 0x98BADCFE, D = 0x10325476
```

##### Base64 类 (地址 `0x77d68`)

```cpp
void base64_encode(const uint8_t* data, size_t len, bool padding);  // (0x77d68)
void base64_decode(const string& data, bool url_safe);              // (0x77ef8)
void base64_encode_pem(const string& data);                         // (0x77b10)
void base64_encode_mime(const string& data);                        // (0x77bc0)
```

##### RSA 工具 (地址 `0x7d06c`)

```cpp
void rsa_util::public_key_verify(string& key, uint8_t* hash, 
                                  uint8_t* sig, int sig_len);       // (0x7d06c)
```

**Python等效实现**:

```python
import hashlib, base64
from Crypto.PublicKey import RSA
from Crypto.Signature import pkcs1_15
from Crypto.Hash import SHA256

class NativeMD5:
    """模拟 libsecuritylib.so 的MD5类"""
    def __init__(self):
        self.md5 = hashlib.md5()
    
    def update(self, data: bytes):
        self.md5.update(data)
    
    def digest(self) -> bytes:
        return self.md5.digest()
    
    def bytes_to_hex(self, data: bytes) -> str:
        return data.hex().upper()

def native_base64_encode(data: bytes, padding: bool = True) -> str:
    """模拟 libsecuritylib.so 的base64_encode"""
    if padding:
        return base64.b64encode(data).decode()
    return base64.b64encode(data).decode().rstrip('=')

def native_base64_decode(data: str, url_safe: bool = False) -> bytes:
    """模拟 libsecuritylib.so 的base64_decode"""
    if url_safe:
        data = data.replace('-', '+').replace('_', '/')
    return base64.b64decode(data)

def native_rsa_verify(public_key_pem: str, data: bytes, 
                      signature: bytes) -> bool:
    """模拟 libsecuritylib.so 的RSA验签"""
    key = RSA.import_key(public_key_pem)
    h = SHA256.new(data)
    try:
        pkcs1_15.new(key).verify(h, signature)
        return True
    except (ValueError, TypeError):
        return False
```

---

#### 8.3 libRiskStub.so — 反篡改/反调试检测

**Hook检测函数** (ARM64):

| 函数 | 地址 | 功能 | 指令数 |
|------|------|------|--------|
| `hook_checker_get_proc_maps` | `0x2f42c` | 检测/proc/self/maps中的Hook | 222 |
| `hook_checker_get_got_by_name` | `0x2f7a4` | 检测GOT表Hook | 98 |
| `hook_checker_get_addr_by_elf` | `0x2f92c` | ELF文件完整性检测 | 121 |
| `acceleration_check` | `0x2f278` | 加速度传感器检测(模拟器) | 109 |

**检测原理**:

```c
// hook_checker_get_proc_maps - 读取 /proc/self/maps
// 检查是否有未授权的SO库注入（如frida-agent*.so）
// 检查内存映射中的可疑路径

// hook_checker_get_got_by_name - GOT表Hook检测  
// 遍历GOT(Global Offset Table)
// 比较函数实际地址与预期地址
// 如果地址不在原始SO文件范围内 → 检测到Hook

// acceleration_check - 模拟器检测
// 读取加速度传感器数据
// 真实设备有微小的自然抖动
// 模拟器通常返回固定值或零值 → 检测到模拟器
```

**检测目标**:
- **Frida**: `frida-agent*.so` 注入检测
- **Xposed**: 修改的Zygote进程检测
- **IDA/GDB**: ptrace调试器检测
- **模拟器**: 传感器数据异常检测
- **内存篡改**: GOT/PLT表完整性校验

**Python模拟检测逻辑**:

```python
import os

def simulate_hook_check():
    """模拟libRiskStub.so的Hook检测"""
    # 1. 检查 /proc/self/maps
    suspicious_libs = ['frida', 'substrate', 'xposed', 'libriru']
    try:
        with open('/proc/self/maps', 'r') as f:
            maps = f.read()
        for lib in suspicious_libs:
            if lib in maps:
                return f"检测到Hook: {lib}"
    except:
        pass
    
    # 2. ptrace检测 (只能被一个调试器attach)
    try:
        with open('/proc/self/status', 'r') as f:
            status = f.read()
        for line in status.split('\n'):
            if line.startswith('TracerPid:'):
                pid = int(line.split(':')[1].strip())
                if pid > 0:
                    return f"检测到调试器: PID={pid}"
    except:
        pass
    
    return "安全"
```

---

#### 8.4 libDexHelper.so — 梆梆加固核心

- **来源**: 梆梆(Bangcle)加固方案
- **功能**: DEX加密/解密、类加载器Hook、反动态加载检测
- **特点**: 商用加固方案，代码经过高度混淆
- **注意**: 此为第三方商业库，逆向限制较大

---

#### 8.5 libxhook.so — Hook拦截库

- **来源**: 爱奇艺 xHook (PLT Hook框架)
- **功能**: 运行时Hook拦截、函数重定向、调用链追踪
- **开源项目**: `github.com/iqiyi/xHook`
- **用途**: 用于监控网络请求和加密函数调用

---

#### Native层加密速查表

| SO库 | 函数 | 算法 | 用途 |
|------|------|------|------|
| `libencrypt.so` | `desDecrypt` | DES + JNI回调密钥 | 聊天消息解密 |
| `libencrypt.so` | `native_init` | 密钥初始化 | 加密环境配置 |
| `libsecuritylib.so` | `MD5::digest` | MD5 | 签名/校验 |
| `libsecuritylib.so` | `base64_encode/decode` | Base64 | 编解码 |
| `libsecuritylib.so` | `rsa_util::verify` | RSA-SHA256 | 签名验证 |
| `libsecuritylib.so` | `cryptUserAgent` | 自定义算法 | UA加密 |
| `libsecuritylib.so` | `webRequestSign` | 自定义签名 | Web请求签名 |
| `libsecuritylib.so` | `getDeviceInfo` | 设备指纹 | 设备标识 |
| `libRiskStub.so` | `hook_checker_*` | 完整性检测 | 反Hook/反调试 |
| `libRiskStub.so` | `acceleration_check` | 传感器检测 | 模拟器检测 |

> **源码位置**: [libencrypt.c](../chaoxing_native/libencrypt/libencrypt.c), [libsecuritylib.c](../chaoxing_native/libsecuritylib/libsecuritylib.c), [libRiskStub.c](../chaoxing_native/libriskstub/libRiskStub.c)

***

## 通用返回格式

所有API统一返回 `dict` 格式：

```python
{
    'success': True/False,   # 请求是否成功
    'data': {...},           # 响应数据(可能是dict/list/str)
    'status': 200,           # HTTP状态码
    'message': '操作成功',    # 提示消息
    'error': ''              # 错误信息(成功时为空)
}
```

### 成功示例

```python
>>> api.get_course_chapters(cid)
{
    'success': True,
    'data': [
        {'id': '1', 'name': '第一章', 'cards': [...]},
        {'id': '2', 'name': '第二章', 'cards': [...]}
    ],
    'status': 200,
    'message': '获取课程章节成功',
    'error': ''
}
```

### 失败示例

```python
>>> api.get_course_chapters('invalid_id')
{
    'success': False,
    'data': None,
    'status': 500,
    'message': '',
    'error': 'HTTP 500: <html>...'
}
```

***

## API分类索引

\| [认证登录](#认证登录) | 9个API |
\| [课程管理](#课程管理) | 24个API |
\| [班级管理](#班级管理) | 24个API |
\| [教学活动](#教学活动) | 21个API |
\| [签到考勤](#签到考勤) | 17个API |
\| [打卡](#打卡) | 17个API |
\| [投票问卷](#投票问卷) | 10个API |
\| [考试](#考试) | 5个API |
\| [作业](#作业) | 12个API |
\| [学习进度](#学习进度) | 11个API |
\| [聊天IM](#聊天im) | 15个API |
\| [课堂空间](#课堂空间) | 11个API |
\| [圈子](#圈子) | 9个API |
\| [话题](#话题) | 12个API |
\| [点赞](#点赞) | 3个API |
\| [标签](#标签) | 4个API |
\| [待办](#待办) | 4个API |
\| [收藏](#收藏) | 3个API |
\| [通知公告](#通知公告) | 15个API |
\| [云盘](#云盘) | 20个API |
\| [笔记](#笔记) | 6个API |
\| [推荐发现](#推荐发现) | 11个API |
\| [资源课件](#资源课件) | 16个API |
\| [教学计划](#教学计划) | 18个API |
\| [课程数据](#课程数据) | 10个API |
\| [搜索](#搜索) | 4个API |
\| [用户信息](#用户信息) | 10个API |
\| [直播](#直播) | 5个API |
\| [AI助手](#ai助手) | 6个API |
\| [课程单元](#课程单元) | 5个API |
\| [目录管理](#目录管理) | 6个API |
\| [BBS论坛](#bbs论坛) | 5个API |
\| [群公告](#群公告) | 2个API |
\| [部门IM](#部门im) | 4个API |
\| [机器人](#机器人) | 1个API |
\| [群聊检查](#群聊检查) | 3个API |
\| [工具](#工具) | 5个API |

***

## 认证登录

> **9个API** | Base URL: 自动路由

| API方法                      | 请求   | 路径                        | 说明         |
| -------------------------- | ---- | ------------------------- | ---------- |
| `login()`                  | POST | `xxt/loginregisternew`    | 登录学习通      |
| `check_crc()`              | GET  | `api/crcStorageStatus`    | 检查CRC      |
| `get_crc_status()`         | GET  | `api/crcstatus`           | 获取CRC状态    |
| `get_crc_storage_status()` | GET  | `api/crcStorageStatus`    | 获取CRC存储状态  |
| `change_faceid()`          | POST | `api/changefaceid`        | 更换FaceId   |
| `get_recover_login_info()` | GET  | `api/getRecoverLoginInfo` | 获取恢复登录信息   |
| `recover_login_info()`     | POST | `api/recoverLoginInfo`    | 恢复登录信息     |
| `remove_login_info()`      | POST | `api/removeLoginInfo`     | 移除登录信息     |
| `check_token_valid()`      | GET  | `api/token/uservalid`     | 检查Token有效性 |

### login()

**登录学习通**

- **请求方式**: `POST`
- **URL**: `https://passport2.chaoxing.com/xxt/loginregisternew`
- **参数**:
  - `phone: str`
  - `password: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 登录学习通
result = api.login("phone", "password")
if result['success']:
    print(result['data'])
```

### check\_crc()

**检查CRC**

- **请求方式**: `GET`
- **URL**: `https://passport2.chaoxing.com/api/crcStorageStatus`
- **参数**:
  - `puid: str`
  - `crc: str`
  - `token: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 检查CRC
result = api.check_crc("puid", "crc", "token")
if result['success']:
    print(result['data'])
```

### get\_crc\_status()

**获取CRC状态**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/crcstatus`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取CRC状态
result = api.get_crc_status()
if result['success']:
    print(result['data'])
```

### get\_crc\_storage\_status()

**获取CRC存储状态**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/crcStorageStatus`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取CRC存储状态
result = api.get_crc_storage_status()
if result['success']:
    print(result['data'])
```

### change\_faceid()

**更换FaceId**

- **请求方式**: `POST`
- **URL**: `https://passport2.chaoxing.com/api/changefaceid`
- **参数**:
  - `face_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更换FaceId
result = api.change_faceid("face_id")
if result['success']:
    print(result['data'])
```

### get\_recover\_login\_info()

**获取恢复登录信息**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/getRecoverLoginInfo`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取恢复登录信息
result = api.get_recover_login_info()
if result['success']:
    print(result['data'])
```

### recover\_login\_info()

**恢复登录信息**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/api/recoverLoginInfo`
- **参数**:
  - `user_name: str`
  - `password: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 恢复登录信息
result = api.recover_login_info("user_name", "password")
if result['success']:
    print(result['data'])
```

### remove\_login\_info()

**移除登录信息**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/api/removeLoginInfo`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 移除登录信息
result = api.remove_login_info()
if result['success']:
    print(result['data'])
```

### check\_token\_valid()

**检查Token有效性**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/token/uservalid`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 检查Token有效性
result = api.check_token_valid()
if result['success']:
    print(result['data'])
```

## 课程管理

> **24个API** | Base URL: 自动路由

| API方法                                | 请求   | 路径                                                      | 说明             |
| ------------------------------------ | ---- | ------------------------------------------------------- | -------------- |
| `get_course_chapters()`              | GET  | `gas/course`                                            | 获取课程章节/详情      |
| `get_course_setting()`               | GET  | `course/phone/get-course-setting`                       | 获取课程设置(含enc签名) |
| `get_course_data()`                  | GET  | `phone/data`                                            | 获取课程数据列表       |
| `course_manage_permission()`         | GET  | `teachingClassPhoneManage/phone/courseManage-permis...` | 课程管理权限设置       |
| `get_teaching_course_status()`       | GET  | `teaching/getCourseStatus`                              | 获取教学课程状态       |
| `edit_course()`                      | GET  | `teaching/courseEdit`                                   | 编辑课程           |
| `create_course()`                    | POST | `phone/coursecontroller/create`                         | 创建课程           |
| `start_course_again()`               | POST | `course/phone/start-again`                              | 重新开始课程         |
| `delete_xtt_course()`                | GET  | `api/xxt/delXXTCourse`                                  | 删除校通选课程        |
| `copy_course_single()`               | GET  | `course/coursecopysingle`                               | 复制单个课程         |
| `batch_move_course()`                | POST | `mycourse/batchMove`                                    | 批量移动课程         |
| `batch_delete_course()`              | POST | `mycourse/batchDelete`                                  | 批量删除课程         |
| `batch_reorder_course()`             | POST | `mycourse/batchReOrder`                                 | 批量排序课程         |
| `update_course_cover()`              | POST | `phone/coursecontroller/updateCourseCover_client`       | 更新课程封面         |
| `get_course_ware_list()`             | GET  | `v2/apis/activePlan/getCourseWareList`                  | 获取课件列表         |
| `get_course_manage_status()`         | GET  | `widget/courseClassConfig/getCourseManageStatus`        | 获取课程管理状态       |
| `set_course_manage_status()`         | GET  | `widget/courseClassConfig/setCourseManageStatus`        | 设置课程管理状态       |
| `create_course_by_note()`            | POST | `phone/coursecontroller/createbynote`                   | 通过笔记创建课程       |
| `get_course_use_times()`             | GET  | `courseapi/usetimes`                                    | 获取课程使用次数       |
| `get_course_bottom_panel()`          | GET  | `v2/apis/active/activePanelForClassSpace`               | 获取课程底面板        |
| `update_course_state()`              | GET  | `updatecoursestate`                                     | 更新课程状态         |
| `check_mooc_id()`                    | POST | `pub/fanya/checkMoocId`                                 | 检查MOOC ID      |
| `get_course_download_chapterlist()`  | GET  | `api/course/download/chapterList`                       | 获取课程下载章节列表     |
| `get_course_download_resourceinfo()` | GET  | `api/course/download/resourceInfo`                      | 获取课程下载资源信息     |

### get\_course\_chapters()

**获取课程章节/详情**

- **请求方式**: `GET`
- **URL**: `https://mooc.chaoxing.com/gas/course`
- **参数**:
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程章节/详情
result = api.get_course_chapters(cid)
if result['success']:
    print(result['data'])
```

### get\_course\_setting()

**获取课程设置(含enc签名)**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/course/phone/get-course-setting`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程设置(含enc签名)
result = api.get_course_setting(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_course\_data()

**获取课程数据列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/phone/data`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程数据列表
result = api.get_course_data(cid, clid)
if result['success']:
    print(result['data'])
```

### course\_manage\_permission()

**课程管理权限设置**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/courseManage-permissionSettings`
- **参数**:
  - `course_id: str`
  - `teacher_id: str`
  - `userid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 课程管理权限设置
result = api.course_manage_permission(cid, "teacher_id", "userid")
if result['success']:
    print(result['data'])
```

### get\_teaching\_course\_status()

**获取教学课程状态**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/teaching/getCourseStatus`
- **参数**:
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取教学课程状态
result = api.get_teaching_course_status(cid)
if result['success']:
    print(result['data'])
```

### edit\_course()

**编辑课程**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/teaching/courseEdit`
- **参数**:
  - `course_id: str`
  - `status: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 编辑课程
result = api.edit_course(cid, "status")
if result['success']:
    print(result['data'])
```

### create\_course()

**创建课程**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/phone/coursecontroller/create`
- **参数**:
  - `course_data: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建课程
result = api.create_course("course_data")
if result['success']:
    print(result['data'])
```

### start\_course\_again()

**重新开始课程**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/course/phone/start-again`
- **参数**:
  - `course_data: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 重新开始课程
result = api.start_course_again("course_data")
if result['success']:
    print(result['data'])
```

### delete\_xtt\_course()

**删除校通选课程**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/xxt/delXXTCourse`
- **参数**:
  - `course_id: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除校通选课程
result = api.delete_xtt_course(cid)
if result['success']:
    print(result['data'])
```

### copy\_course\_single()

**复制单个课程**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/course/coursecopysingle`
- **参数**:
  - `new_course_id: str`
  - `user_id: str`
  - `data_ids: str`
  - `enc: str`
  - `copy_type: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 复制单个课程
result = api.copy_course_single(
    "new_course_id", "user_id", "data_ids", "enc", "copy_type"
)
if result['success']:
    print(result['data'])
```

### batch\_move\_course()

**批量移动课程**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/mycourse/batchMove`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 批量移动课程
result = api.batch_move_course("params")
if result['success']:
    print(result['data'])
```

### batch\_delete\_course()

**批量删除课程**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/mycourse/batchDelete`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 批量删除课程
result = api.batch_delete_course("params")
if result['success']:
    print(result['data'])
```

### batch\_reorder\_course()

**批量排序课程**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/mycourse/batchReOrder`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 批量排序课程
result = api.batch_reorder_course("params")
if result['success']:
    print(result['data'])
```

### update\_course\_cover()

**更新课程封面**

- **请求方式**: `POST`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/coursecontroller/updateCourseCover_client`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新课程封面
result = api.update_course_cover("params")
if result['success']:
    print(result['data'])
```

### get\_course\_ware\_list()

**获取课件列表**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/v2/apis/activePlan/getCourseWareList`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
  - `parent_folder_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课件列表
result = api.get_course_ware_list(cid, clid, "parent_folder_id")
if result['success']:
    print(result['data'])
```

### get\_course\_manage\_status()

**获取课程管理状态**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/courseClassConfig/getCourseManageStatus`
- **参数**:
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程管理状态
result = api.get_course_manage_status(cid)
if result['success']:
    print(result['data'])
```

### set\_course\_manage\_status()

**设置课程管理状态**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/courseClassConfig/setCourseManageStatus`
- **参数**:
  - `course_id: str`
  - `status: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 设置课程管理状态
result = api.set_course_manage_status(cid, "status")
if result['success']:
    print(result['data'])
```

### create\_course\_by\_note()

**通过笔记创建课程**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/phone/coursecontroller/createbynote`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 通过笔记创建课程
result = api.create_course_by_note()
if result['success']:
    print(result['data'])
```

### get\_course\_use\_times()

**获取课程使用次数**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/courseapi/usetimes`
- **参数**:
  - `course_ids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程使用次数
result = api.get_course_use_times("course_ids")
if result['success']:
    print(result['data'])
```

### get\_course\_bottom\_panel()

**获取课程底面板**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/v2/apis/active/activePanelForClassSpace`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程底面板
result = api.get_course_bottom_panel(cid, clid)
if result['success']:
    print(result['data'])
```

### update\_course\_state()

**更新课程状态**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/updatecoursestate`
- **参数**:
  - `courseid: str`
  - `cpi: str`
  - `state: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新课程状态
result = api.update_course_state(cid, "cpi", "state")
if result['success']:
    print(result['data'])
```

### check\_mooc\_id()

**检查MOOC ID**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/pub/fanya/checkMoocId`
- **参数**:
  - `fid: str`
  - `course_id: str`
  - `cn: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 检查MOOC ID
result = api.check_mooc_id("fid", cid, "cn")
if result['success']:
    print(result['data'])
```

### get\_course\_download\_chapterlist()

**获取课程下载章节列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/course/download/chapterList`
- **参数**:
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程下载章节列表
result = api.get_course_download_chapterlist(cid)
if result['success']:
    print(result['data'])
```

### get\_course\_download\_resourceinfo()

**获取课程下载资源信息**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/course/download/resourceInfo`
- **参数**:
  - `resource_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程下载资源信息
result = api.get_course_download_resourceinfo("resource_id")
if result['success']:
    print(result['data'])
```

## 班级管理

> **24个API** | Base URL: 自动路由

| API方法                          | 请求   | 路径                                                      | 说明         |
| ------------------------------ | ---- | ------------------------------------------------------- | ---------- |
| `get_student_stats()`          | GET  | `phone/moocAnalysis/statistics-std`                     | 获取学生统计     |
| `get_class_students()`         | GET  | `teachingClassPhoneManage/phone/getclassperson`         | 获取班级学生列表   |
| `get_class_detail()`           | GET  | `teachingClassPhoneManage/phone/fetchClsDetail_clie...` | 获取班级详情     |
| `get_class_invite_code()`      | GET  | `teachingClassPhoneManage/phone/intoClassInvitecode`    | 获取班级邀请码    |
| `get_teachers()`               | GET  | `teachingClassPhoneManage/phone/getTeacher`             | 获取教师列表     |
| `get_student_in_clazz()`       | GET  | `teachingClassPhoneManage/phone/getclassperson`         | 获取班级学生(完整) |
| `update_class_filed()`         | POST | `teachingClassPhoneManage/phone/updateClassFiled`       | 更新班级归档     |
| `get_share_users_list()`       | GET  | `api/share/userslist`                                   | 获取分享用户列表   |
| `update_class_filed()`         | POST | `teachingClassManage/updateClassFiled`                  | 更新班级归档状态   |
| `create_teaching_class()`      | POST | `teachingClassPhoneManage/phone/createTeachingClass`    | 创建教学班      |
| `delete_student()`             | POST | `teachingClassPhoneManage/phone/deleteStu`              | 删除学生       |
| `create_inner_group()`         | POST | `teachingClassPhoneManage/phone/createClsInnerGroup`    | 创建班内分组     |
| `dismiss_inner_group()`        | POST | `teachingClassPhoneManage/phone/disMissClsInnerGrou...` | 解散班内分组     |
| `get_teacher_power()`          | GET  | `teachingClassPhoneManage/phone/getteacherpower`        | 获取教师权限     |
| `update_class_retire()`        | POST | `teachingClassManage/updateRetire`                      | 更新班级结课状态   |
| `update_class_state()`         | POST | `teachingClassManage/updateClassState`                  | 更新班级状态     |
| `add_cls_multi_member()`       | POST | `teachingClassPhoneManage/phone/addClsMultiMember`      | 批量添加班级成员   |
| `get_share_class()`            | GET  | `phone/data/get-share-class`                            | 获取共享班级     |
| `get_manage_clazz_data()`      | GET  | `teachingClassPhoneManage/phone/getclazzmanage`         | 获取管理班级数据   |
| `update_clazz_order()`         | POST | `teachingClassPhoneManage/phone/update-clazzorder`      | 更新班级排序     |
| `get_has_permission_teacher()` | GET  | `v2/apis/class/getHasPermissionTeacherAndType`          | 获取有权限的教师   |
| `create_vclass()`              | POST | `apis/vclass/createVClass`                              | 创建虚拟课堂     |
| `get_dept_structure()`         | GET  | `api/apps/punch/user/deptStructure`                     | 获取部门结构     |
| `get_share_user_role()`        | GET  | `api/share/getShareFolderUserRole`                      | 获取分享用户角色   |

### get\_student\_stats()

**获取学生统计**

- **请求方式**: `GET`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/moocAnalysis/statistics-std`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取学生统计
result = api.get_student_stats(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_class\_students()

**获取班级学生列表**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/getclassperson`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取班级学生列表
result = api.get_class_students(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_class\_detail()

**获取班级详情**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/fetchClsDetail_client`
- **参数**:
  - `class_id: str`
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取班级详情
result = api.get_class_detail(clid, cid)
if result['success']:
    print(result['data'])
```

### get\_class\_invite\_code()

**获取班级邀请码**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/intoClassInvitecode`
- **参数**:
  - `class_id: str`
  - `type: int` = `0`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取班级邀请码
result = api.get_class_invite_code(clid)
if result['success']:
    print(result['data'])
```

### get\_teachers()

**获取教师列表**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/getTeacher`
- **参数**:
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取教师列表
result = api.get_teachers(cid)
if result['success']:
    print(result['data'])
```

### get\_student\_in\_clazz()

**获取班级学生(完整)**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/getclassperson`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `page: int` = `1`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取班级学生(完整)
result = api.get_student_in_clazz(cid, clid)
if result['success']:
    print(result['data'])
```

### update\_class\_filed()

**更新班级归档**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/updateClassFiled`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `filed: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新班级归档
result = api.update_class_filed(cid, clid, "filed")
if result['success']:
    print(result['data'])
```

### get\_share\_users\_list()

**获取分享用户列表**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/share/userslist`
- **参数**:
  - `shareid: str`
  - `page: int` = `1`
  - `size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取分享用户列表
result = api.get_share_users_list("shareid")
if result['success']:
    print(result['data'])
```

### update\_class\_filed()

**更新班级归档状态**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/teachingClassManage/updateClassFiled`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `cpi: str`
  - `isfiled: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新班级归档状态
result = api.update_class_filed(cid, clid, "cpi", "isfiled")
if result['success']:
    print(result['data'])
```

### create\_teaching\_class()

**创建教学班**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/createTeachingClass`
- **参数**:
  - `course_id: str`
  - `class_name: str`
  - `only_one_cls: str` = `1`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建教学班
result = api.create_teaching_class(cid, "class_name")
if result['success']:
    print(result['data'])
```

### delete\_student()

**删除学生**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/deleteStu`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `person_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除学生
result = api.delete_student(cid, clid, "person_id")
if result['success']:
    print(result['data'])
```

### create\_inner\_group()

**创建班内分组**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/createClsInnerGroup`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `group_name: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建班内分组
result = api.create_inner_group(cid, clid, "group_name")
if result['success']:
    print(result['data'])
```

### dismiss\_inner\_group()

**解散班内分组**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/disMissClsInnerGroup`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `group_id: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 解散班内分组
result = api.dismiss_inner_group(cid, clid, "group_id")
if result['success']:
    print(result['data'])
```

### get\_teacher\_power()

**获取教师权限**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/getteacherpower`
- **参数**:
  - `course_id: str`
  - `person_id: str`
  - `cpi: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取教师权限
result = api.get_teacher_power(cid, "person_id", "cpi")
if result['success']:
    print(result['data'])
```

### update\_class\_retire()

**更新班级结课状态**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/teachingClassManage/updateRetire`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `retire: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新班级结课状态
result = api.update_class_retire(cid, clid, "retire")
if result['success']:
    print(result['data'])
```

### update\_class\_state()

**更新班级状态**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/teachingClassManage/updateClassState`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `isfiled: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新班级状态
result = api.update_class_state(cid, clid, "isfiled")
if result['success']:
    print(result['data'])
```

### add\_cls\_multi\_member()

**批量添加班级成员**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/addClsMultiMember`
- **参数**:
  - `class_id: str`
  - `course_id: str`
  - `member_type: str`
  - `member_info: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 批量添加班级成员
result = api.add_cls_multi_member(clid, cid, "member_type", "member_info")
if result['success']:
    print(result['data'])
```

### get\_share\_class()

**获取共享班级**

- **请求方式**: `GET`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/data/get-share-class`
- **参数**:
  - `data_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取共享班级
result = api.get_share_class("data_id")
if result['success']:
    print(result['data'])
```

### get\_manage\_clazz\_data()

**获取管理班级数据**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/getclazzmanage`
- **参数**:
  - `course_id: str`
  - `cpi: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
  - `is_filed: int` = `0`
  - `get_file_clazz: int` = `0`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取管理班级数据
result = api.get_manage_clazz_data(cid, "cpi")
if result['success']:
    print(result['data'])
```

### update\_clazz\_order()

**更新班级排序**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/update-clazzorder`
- **参数**:
  - `course_id: str`
  - `cpi: str`
  - `clazz_ids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新班级排序
result = api.update_clazz_order(cid, "cpi", "clazz_ids")
if result['success']:
    print(result['data'])
```

### get\_has\_permission\_teacher()

**获取有权限的教师**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/v2/apis/class/getHasPermissionTeacherAndType`
- **参数**:
  - `fid: str`
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取有权限的教师
result = api.get_has_permission_teacher("fid", cid)
if result['success']:
    print(result['data'])
```

### create\_vclass()

**创建虚拟课堂**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/apis/vclass/createVClass`
- **参数**:
  - `uuid: str`
  - `type: int`
  - `title: str`
  - `info_data: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建虚拟课堂
result = api.create_vclass("uuid", "type", "title", "info_data")
if result['success']:
    print(result['data'])
```

### get\_dept\_structure()

**获取部门结构**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/deptStructure`
- **参数**:
  - `dept_id: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取部门结构
result = api.get_dept_structure("dept_id", "datetime", "sign", "enc")
if result['success']:
    print(result['data'])
```

### get\_share\_user\_role()

**获取分享用户角色**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/share/getShareFolderUserRole`
- **参数**:
  - `share_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取分享用户角色
result = api.get_share_user_role("share_id")
if result['success']:
    print(result['data'])
```

## 教学活动

> **21个API** | Base URL: 自动路由

| API方法                        | 请求   | 路径                                                      | 说明                       |
| ---------------------------- | ---- | ------------------------------------------------------- | ------------------------ |
| `get_active_list()`          | GET  | `ppt/activeAPI/courseactivelist`                        | 获取活动列表                   |
| `get_active_score()`         | GET  | `teachingClassPhoneManage/phone/getclassperson_orde...` | 获取活动成绩排序                 |
| `get_simple_active()`        | GET  | `ppt/activeAPI/getSimpleActive`                         | 获取简单活动数据                 |
| `get_active_panel()`         | GET  | `v2/apis/active/activePanel`                            | 获取活动面板(新版) - mobilelearn |
| `get_task_group_list()`      | GET  | `v2/apis/active/group/list`                             | 获取任务分组列表 - mobilelearn   |
| `add_active()`               | POST | `apis/active/addActive`                                 | 添加活动                     |
| `get_active_by_id()`         | GET  | `ppt/renwuAPI/getActive`                                | 获取活动详情                   |
| `get_active_info()`          | GET  | `widget/active/getActiveInfo`                           | 获取活动信息                   |
| `restart_active()`           | GET  | `widget/active/restartActive`                           | 重启活动                     |
| `end_active()`               | GET  | `apis/active/common/endActive`                          | 结束活动                     |
| `save_active_by_batch()`     | POST | `apis/active/common/saveActiveByBatch`                  | 批量保存活动                   |
| `new_resource_active()`      | POST | `apis/active/resource/newResourceActive`                | 新建资源活动                   |
| `new_chapter_active()`       | POST | `apis/active/chapter/newChapterActive`                  | 新建章节活动                   |
| `change_active_score()`      | GET  | `apis/active/courseintegral/changeScore`                | 修改活动成绩                   |
| `rename_active()`            | POST | `v2/apis/active/reNameById`                             | 重命名活动                    |
| `move_active()`              | POST | `ppt/taskAPI/moveActive`                                | 移动活动                     |
| `move_active_sort()`         | POST | `ppt/taskAPI/moveActivesort`                            | 移动活动排序                   |
| `set_active_del()`           | GET  | `ppt/taskAPI/setdel`                                    | 设置活动删除状态                 |
| `batch_set_active_del()`     | GET  | `ppt/taskAPI/batchsetdel`                               | 批量设置活动删除状态               |
| `change_all_score()`         | POST | `widget/score/api/changeAllScore`                       | 批量修改成绩                   |
| `get_course_activity_list()` | GET  | `ppt/activeAPI/courseactivelist`                        | 获取课程活动列表                 |

### get\_active\_list()

**获取活动列表**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/ppt/activeAPI/courseactivelist`
- **参数**:
  - `status: str` = `0`
  - `page: str` = `1`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取活动列表
result = api.get_active_list()
if result['success']:
    print(result['data'])
```

### get\_active\_score()

**获取活动成绩排序**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/getclassperson_orderactiveScore`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `order: int` = `0`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取活动成绩排序
result = api.get_active_score(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_simple\_active()

**获取简单活动数据**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/ppt/activeAPI/getSimpleActive`
- **参数**:
  - `bsid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取简单活动数据
result = api.get_simple_active("bsid")
if result['success']:
    print(result['data'])
```

### get\_active\_panel()

**获取活动面板(新版) - mobilelearn**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/v2/apis/active/activePanel`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取活动面板(新版) - mobilelearn
result = api.get_active_panel(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_task\_group\_list()

**获取任务分组列表 - mobilelearn**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/v2/apis/active/group/list`
- **参数**:
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取任务分组列表 - mobilelearn
result = api.get_task_group_list(cid)
if result['success']:
    print(result['data'])
```

### add\_active()

**添加活动**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/apis/active/addActive`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `active_type: str`
  - `name: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加活动
result = api.add_active(cid, clid, "active_type", "name")
if result['success']:
    print(result['data'])
```

### get\_active\_by\_id()

**获取活动详情**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/ppt/renwuAPI/getActive`
- **参数**:
  - `active_id: str`
  - `is_clone: int` = `0`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取活动详情
result = api.get_active_by_id("active_id")
if result['success']:
    print(result['data'])
```

### get\_active\_info()

**获取活动信息**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/active/getActiveInfo`
- **参数**:
  - `active_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取活动信息
result = api.get_active_info("active_id")
if result['success']:
    print(result['data'])
```

### restart\_active()

**重启活动**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/active/restartActive`
- **参数**:
  - `active_primary_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 重启活动
result = api.restart_active("active_primary_id")
if result['success']:
    print(result['data'])
```

### end\_active()

**结束活动**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/apis/active/common/endActive`
- **参数**:
  - `active_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 结束活动
result = api.end_active("active_id")
if result['success']:
    print(result['data'])
```

### save\_active\_by\_batch()

**批量保存活动**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/apis/active/common/saveActiveByBatch`
- **参数**:
  - `active_ids: str`
  - `course_id: str`
  - `class_id: str`
  - `is_ppt_library: int` = `0`
  - `save_data: Dict` = `None`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 批量保存活动
result = api.save_active_by_batch("active_ids", cid, clid)
if result['success']:
    print(result['data'])
```

### new\_resource\_active()

**新建资源活动**

- **请求方式**: `POST`
- **URL**: `?/apis/active/resource/newResourceActive`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `resource_array: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 新建资源活动
result = api.new_resource_active(cid, clid, "resource_array")
if result['success']:
    print(result['data'])
```

### new\_chapter\_active()

**新建章节活动**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/apis/active/chapter/newChapterActive`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `chapter_data: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 新建章节活动
result = api.new_chapter_active(cid, clid, "chapter_data")
if result['success']:
    print(result['data'])
```

### change\_active\_score()

**修改活动成绩**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/apis/active/courseintegral/changeScore`
- **参数**:
  - `classid: str`
  - `fid: str`
  - `tid: str`
  - `uid: str`
  - `score: str`
  - `tag: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 修改活动成绩
result = api.change_active_score("classid", "fid", "tid", "uid", "score", "tag")
if result['success']:
    print(result['data'])
```

### rename\_active()

**重命名活动**

- **请求方式**: `POST`
- **URL**: `https://im.chaoxing.com/v2/apis/active/reNameById`
- **参数**:
  - `active_id: str`
  - `new_name: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 重命名活动
result = api.rename_active("active_id", "new_name")
if result['success']:
    print(result['data'])
```

### move\_active()

**移动活动**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/ppt/taskAPI/moveActive`
- **参数**:
  - `aids: str`
  - `plan_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 移动活动
result = api.move_active("aids", "plan_id")
if result['success']:
    print(result['data'])
```

### move\_active\_sort()

**移动活动排序**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/ppt/taskAPI/moveActivesort`
- **参数**:
  - `data: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 移动活动排序
result = api.move_active_sort("data")
if result['success']:
    print(result['data'])
```

### set\_active\_del()

**设置活动删除状态**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/ppt/taskAPI/setdel`
- **参数**:
  - `aid: str`
  - `status: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 设置活动删除状态
result = api.set_active_del("aid", "status")
if result['success']:
    print(result['data'])
```

### batch\_set\_active\_del()

**批量设置活动删除状态**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/ppt/taskAPI/batchsetdel`
- **参数**:
  - `aids: str`
  - `status: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 批量设置活动删除状态
result = api.batch_set_active_del("aids", "status")
if result['success']:
    print(result['data'])
```

### change\_all\_score()

**批量修改成绩**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/score/api/changeAllScore`
- **参数**:
  - `user_choosed: str`
  - `course_id: str`
  - `classid: str`
  - `score: str`
  - `tag: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 批量修改成绩
result = api.change_all_score("user_choosed", cid, "classid", "score", "tag")
if result['success']:
    print(result['data'])
```

### get\_course\_activity\_list()

**获取课程活动列表**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/ppt/activeAPI/courseactivelist`
- **参数**:
  - `chat_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程活动列表
result = api.get_course_activity_list("chat_id")
if result['success']:
    print(result['data'])
```

## 签到考勤

> **17个API** | Base URL: 自动路由

| API方法                    | 请求   | 路径                                       | 说明        |
| ------------------------ | ---- | ---------------------------------------- | --------- |
| `sign_pre()`             | GET  | `pptSign/preSign`                        | 签到预处理     |
| `sign_page()`            | GET  | `widget/renwu/newPublishSetting`         | 签到页面      |
| `get_sign_persons()`     | GET  | `widget/sign/api/findPuidsByActiveId`    | 获取签到人员    |
| `get_class_sign()`       | GET  | `widget/apis/sign/getClassSign`          | 获取课堂签到    |
| `get_class_select()`     | GET  | `widget/apis/rollCall/getClassRoll`      | 获取课堂选人    |
| `get_attendance_rules()` | GET  | `api/apps/punch/user/attend`             | 获取考勤规则    |
| `get_attendance_group()` | GET  | `api/apps/punch/user/attendGroup`        | 获取考勤组     |
| `get_wifi_list()`        | GET  | `api/apps/punch/user/wifiList`           | 获取WiFi列表  |
| `get_bluetooth_list()`   | GET  | `api/apps/punch/user/bluetoothList`      | 获取蓝牙列表    |
| `get_sign_detail()`      | GET  | `widget/apis/sign/getSignDetail`         | 获取签到详情    |
| `submit_sign()`          | POST | `widget/apis/sign/submitSign`            | 提交签到      |
| `get_location_sign()`    | GET  | `widget/apis/sign/getLocationSign`       | 获取位置签到信息  |
| `submit_location_sign()` | POST | `widget/apis/sign/submitLocationSign`    | 提交位置签到    |
| `get_qrcode_sign()`      | GET  | `widget/apis/sign/getQRCodeSign`         | 获取二维码签到信息 |
| `submit_qrcode_sign()`   | POST | `widget/apis/sign/submitQRCodeSign`      | 提交二维码签到   |
| `get_rollcall_list()`    | GET  | `widget/apis/rollCall/getRollCallList`   | 获取选人列表    |
| `get_rollcall_detail()`  | GET  | `widget/apis/rollCall/getRollCallDetail` | 获取选人详情    |

### sign\_pre()

**签到预处理**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/pptSign/preSign`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 签到预处理
result = api.sign_pre(cid, clid)
if result['success']:
    print(result['data'])
```

### sign\_page()

**签到页面**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/renwu/newPublishSetting`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 签到页面
result = api.sign_page(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_sign\_persons()

**获取签到人员**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/sign/api/findPuidsByActiveId`
- **参数**:
  - `sign_type: int`
  - `active_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取签到人员
result = api.get_sign_persons("sign_type", "active_id")
if result['success']:
    print(result['data'])
```

### get\_class\_sign()

**获取课堂签到**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/sign/getClassSign`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课堂签到
result = api.get_class_sign(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_class\_select()

**获取课堂选人**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/rollCall/getClassRoll`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课堂选人
result = api.get_class_select(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_attendance\_rules()

**获取考勤规则**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/attend`
- **参数**:
  - `dept_id: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取考勤规则
result = api.get_attendance_rules("dept_id", "datetime", "sign", "enc")
if result['success']:
    print(result['data'])
```

### get\_attendance\_group()

**获取考勤组**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/attendGroup`
- **参数**:
  - `dept_id: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取考勤组
result = api.get_attendance_group("dept_id", "datetime", "sign", "enc")
if result['success']:
    print(result['data'])
```

### get\_wifi\_list()

**获取WiFi列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/wifiList`
- **参数**:
  - `dept_id: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取WiFi列表
result = api.get_wifi_list("dept_id", "datetime", "sign", "enc")
if result['success']:
    print(result['data'])
```

### get\_bluetooth\_list()

**获取蓝牙列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/bluetoothList`
- **参数**:
  - `dept_id: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取蓝牙列表
result = api.get_bluetooth_list("dept_id", "datetime", "sign", "enc")
if result['success']:
    print(result['data'])
```

### get\_sign\_detail()

**获取签到详情**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/sign/getSignDetail`
- **参数**:
  - `active_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取签到详情
result = api.get_sign_detail("active_id")
if result['success']:
    print(result['data'])
```

### submit\_sign()

**提交签到**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/sign/submitSign`
- **参数**:
  - `active_id: str`
  - `course_id: str`
  - `class_id: str`
  - `sign_type: str` = `0`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 提交签到
result = api.submit_sign("active_id", cid, clid)
if result['success']:
    print(result['data'])
```

### get\_location\_sign()

**获取位置签到信息**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/sign/getLocationSign`
- **参数**:
  - `active_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取位置签到信息
result = api.get_location_sign("active_id")
if result['success']:
    print(result['data'])
```

### submit\_location\_sign()

**提交位置签到**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/sign/submitLocationSign`
- **参数**:
  - `active_id: str`
  - `address: str`
  - `lng: float`
  - `lat: float`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 提交位置签到
result = api.submit_location_sign("active_id", "address", "lng", "lat")
if result['success']:
    print(result['data'])
```

### get\_qrcode\_sign()

**获取二维码签到信息**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/sign/getQRCodeSign`
- **参数**:
  - `active_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取二维码签到信息
result = api.get_qrcode_sign("active_id")
if result['success']:
    print(result['data'])
```

### submit\_qrcode\_sign()

**提交二维码签到**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/sign/submitQRCodeSign`
- **参数**:
  - `active_id: str`
  - `sign_code: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 提交二维码签到
result = api.submit_qrcode_sign("active_id", "sign_code")
if result['success']:
    print(result['data'])
```

### get\_rollcall\_list()

**获取选人列表**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/rollCall/getRollCallList`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取选人列表
result = api.get_rollcall_list(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_rollcall\_detail()

**获取选人详情**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/rollCall/getRollCallDetail`
- **参数**:
  - `active_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取选人详情
result = api.get_rollcall_detail("active_id")
if result['success']:
    print(result['data'])
```

## 打卡

> **17个API** | Base URL: 自动路由

| API方法                               | 请求   | 路径                                       | 说明        |
| ----------------------------------- | ---- | ---------------------------------------- | --------- |
| `get_punch_count()`                 | GET  | `punch-api/api/punch/{class_id}/count`   | 获取打卡计数    |
| `get_punch_record()`                | GET  | `api/apps/punch/user/punchRecord`        | 获取打卡记录    |
| `get_monthly_count()`               | GET  | `api/apps/punch/user/monthlyCount`       | 获取月度统计    |
| `get_daily_count()`                 | GET  | `api/apps/punch/user/dailyCount`         | 获取每日统计    |
| `get_daily_details()`               | GET  | `api/apps/punch/user/dailyDetails`       | 获取每日详情    |
| `get_daily_unpunched()`             | GET  | `api/apps/punch/user/dailyUnPunched`     | 获取未打卡列表   |
| `get_leave_list()`                  | GET  | `api/apps/punch/user/leave`              | 获取请假列表    |
| `get_absent_list()`                 | GET  | `api/apps/punch/user/absent`             | 获取缺卡列表    |
| `get_late_early_list()`             | GET  | `api/apps/punch/user/lateEarly`          | 获取迟到早退列表  |
| `get_overtime_list()`               | GET  | `api/apps/punch/user/overtime`           | 获取加班列表    |
| `get_base_statistics()`             | GET  | `api/apps/punch/user/baseStatisticsData` | 获取基础统计    |
| `get_leave_type()`                  | GET  | `api/apps/punch/user/leaveType`          | 获取请假类型    |
| `get_punch_reminder()`              | GET  | `api/apps/punch/user/punchReminder`      | 获取打卡提醒    |
| `get_daily_work_hours()`            | GET  | `api/apps/punch/user/dailyWorkHours`     | 获取每日工时    |
| `submit_punch()`                    | POST | `api/apps/punch/user/punch`              | 提交打卡      |
| `get_punch_auto_attend()`           | GET  | `api/apps/punch/auto/user/attend`        | 获取自动打卡考勤  |
| `get_figure_attend_daily_unpunch()` | GET  | `api/figure/attend/daily/unpunch/counts` | 获取每日未打卡统计 |

### get\_punch\_count()

**获取打卡计数**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/punch-api/api/punch/{class_id}/count`
- **参数**:
  - `class_id: str`
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取打卡计数
result = api.get_punch_count(clid, cid)
if result['success']:
    print(result['data'])
```

### get\_punch\_record()

**获取打卡记录**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/punchRecord`
- **参数**:
  - `dept_id: int`
  - `clockin_date: str`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取打卡记录
result = api.get_punch_record(
    "dept_id", "clockin_date", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_monthly\_count()

**获取月度统计**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/monthlyCount`
- **参数**:
  - `dept_id: int`
  - `month: str`
  - `group_id: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取月度统计
result = api.get_monthly_count(
    "dept_id", "month", "group_id", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_daily\_count()

**获取每日统计**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/dailyCount`
- **参数**:
  - `dept_id: int`
  - `date: str`
  - `group_id: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取每日统计
result = api.get_daily_count(
    "dept_id", "date", "group_id", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_daily\_details()

**获取每日详情**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/dailyDetails`
- **参数**:
  - `dept_id: int`
  - `date: str`
  - `duty: int`
  - `seq: int`
  - `group_id: int`
  - `page: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取每日详情
result = api.get_daily_details(
    "dept_id", "date", "duty", "seq", "group_id", "page", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_daily\_unpunched()

**获取未打卡列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/dailyUnPunched`
- **参数**:
  - `dept_id: int`
  - `date: str`
  - `duty: int`
  - `seq: int`
  - `group_id: int`
  - `page: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取未打卡列表
result = api.get_daily_unpunched(
    "dept_id", "date", "duty", "seq", "group_id", "page", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_leave\_list()

**获取请假列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/leave`
- **参数**:
  - `dept_id: int`
  - `date: str`
  - `group_id: int`
  - `page: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取请假列表
result = api.get_leave_list(
    "dept_id", "date", "group_id", "page", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_absent\_list()

**获取缺卡列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/absent`
- **参数**:
  - `dept_id: int`
  - `date: str`
  - `group_id: int`
  - `page: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取缺卡列表
result = api.get_absent_list(
    "dept_id", "date", "group_id", "page", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_late\_early\_list()

**获取迟到早退列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/lateEarly`
- **参数**:
  - `dept_id: int`
  - `month: str`
  - `group_id: int`
  - `page: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取迟到早退列表
result = api.get_late_early_list(
    "dept_id", "month", "group_id", "page", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_overtime\_list()

**获取加班列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/overtime`
- **参数**:
  - `dept_id: int`
  - `date: str`
  - `group_id: int`
  - `page: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取加班列表
result = api.get_overtime_list(
    "dept_id", "date", "group_id", "page", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_base\_statistics()

**获取基础统计**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/baseStatisticsData`
- **参数**:
  - `dept_id: int`
  - `month: str`
  - `page: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取基础统计
result = api.get_base_statistics(
    "dept_id", "month", "page", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_leave\_type()

**获取请假类型**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/leaveType`
- **参数**:
  - `dept_id: int`
  - `date: str`
  - `group_id: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取请假类型
result = api.get_leave_type(
    "dept_id", "date", "group_id", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_punch\_reminder()

**获取打卡提醒**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/punchReminder`
- **参数**:
  - `fid: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取打卡提醒
result = api.get_punch_reminder("fid", "datetime", "sign", "enc")
if result['success']:
    print(result['data'])
```

### get\_daily\_work\_hours()

**获取每日工时**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/dailyWorkHours`
- **参数**:
  - `dept_id: int`
  - `date: str`
  - `group_id: int`
  - `page: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取每日工时
result = api.get_daily_work_hours(
    "dept_id", "date", "group_id", "page", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### submit\_punch()

**提交打卡**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/punch`
- **参数**:
  - `dept_id: int`
  - `duty: int`
  - `seq: int`
  - `address: str`
  - `lng_lat: str`
  - `wifi_name: str`
  - `wifi_mac: str`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 提交打卡
result = api.submit_punch(
    "dept_id", "duty", "seq", "address", "lng_lat", "wifi_name", "wifi_mac", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_punch\_auto\_attend()

**获取自动打卡考勤**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/auto/user/attend`
- **参数**:
  - `dept_id: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取自动打卡考勤
result = api.get_punch_auto_attend("dept_id", "datetime", "sign", "enc")
if result['success']:
    print(result['data'])
```

### get\_figure\_attend\_daily\_unpunch()

**获取每日未打卡统计**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/figure/attend/daily/unpunch/counts`
- **参数**:
  - `dept_id: int`
  - `date: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取每日未打卡统计
result = api.get_figure_attend_daily_unpunch("dept_id", "date")
if result['success']:
    print(result['data'])
```

## 投票问卷

> **10个API** | Base URL: 自动路由

| API方法                        | 请求   | 路径                                   | 说明     |
| ---------------------------- | ---- | ------------------------------------ | ------ |
| `submit_vote()`              | POST | `widget/quickvote/doQuestion`        | 提交投票   |
| `submit_questionnaire()`     | POST | `v2/apis/studentQuestion/doQuestion` | 提交问卷   |
| `get_class_vote()`           | GET  | `widget/apis/vote/getClassVote`      | 获取课堂投票 |
| `get_class_questionnaire()`  | GET  | `widget/apis/survey/getClassSurvey`  | 获取课堂问卷 |
| `get_vote_list()`            | GET  | `widget/apis/vote/getVoteList`       | 获取投票列表 |
| `get_vote_detail()`          | GET  | `widget/apis/vote/getVoteDetail`     | 获取投票详情 |
| `submit_vote()`              | POST | `widget/apis/vote/submitVote`        | 提交投票   |
| `get_questionnaire_list()`   | GET  | `widget/apis/survey/getSurveyList`   | 获取问卷列表 |
| `get_questionnaire_detail()` | GET  | `widget/apis/survey/getSurveyDetail` | 获取问卷详情 |
| `submit_questionnaire()`     | POST | `widget/apis/survey/submitSurvey`    | 提交问卷   |

### submit\_vote()

**提交投票**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/quickvote/doQuestion`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `active_id: str`
  - `question_id: str`
  - `option: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 提交投票
result = api.submit_vote(cid, clid, "active_id", "question_id", "option")
if result['success']:
    print(result['data'])
```

### submit\_questionnaire()

**提交问卷**

- **请求方式**: `POST`
- **URL**: `https://im.chaoxing.com/v2/apis/studentQuestion/doQuestion`
- **参数**:
  - `answers: List[Dict]`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 提交问卷
result = api.submit_questionnaire("answers")
if result['success']:
    print(result['data'])
```

### get\_class\_vote()

**获取课堂投票**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/vote/getClassVote`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课堂投票
result = api.get_class_vote(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_class\_questionnaire()

**获取课堂问卷**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/survey/getClassSurvey`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课堂问卷
result = api.get_class_questionnaire(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_vote\_list()

**获取投票列表**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/vote/getVoteList`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取投票列表
result = api.get_vote_list(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_vote\_detail()

**获取投票详情**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/vote/getVoteDetail`
- **参数**:
  - `active_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取投票详情
result = api.get_vote_detail("active_id")
if result['success']:
    print(result['data'])
```

### submit\_vote()

**提交投票**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/vote/submitVote`
- **参数**:
  - `active_id: str`
  - `option_ids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 提交投票
result = api.submit_vote("active_id", "option_ids")
if result['success']:
    print(result['data'])
```

### get\_questionnaire\_list()

**获取问卷列表**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/survey/getSurveyList`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取问卷列表
result = api.get_questionnaire_list(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_questionnaire\_detail()

**获取问卷详情**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/survey/getSurveyDetail`
- **参数**:
  - `active_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取问卷详情
result = api.get_questionnaire_detail("active_id")
if result['success']:
    print(result['data'])
```

### submit\_questionnaire()

**提交问卷**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/survey/submitSurvey`
- **参数**:
  - `active_id: str`
  - `answers: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 提交问卷
result = api.submit_questionnaire("active_id", "answers")
if result['success']:
    print(result['data'])
```

## 考试

> **5个API** | Base URL: 自动路由

| API方法                  | 请求   | 路径                            | 说明     |
| ---------------------- | ---- | ----------------------------- | ------ |
| `get_exam_stats()`     | GET  | `phone/moocAnalysis/examList` | 获取考试统计 |
| `get_exam_list()`      | GET  | `exam/phone/publish-list`     | 获取考试列表 |
| `get_exam_detail()`    | GET  | `examApi/examDetail`          | 获取考试详情 |
| `get_exam_paper()`     | GET  | `examApi/examPaper`           | 获取考试试卷 |
| `submit_exam_answer()` | POST | `examApi/submitExam`          | 提交考试答案 |

### get\_exam\_stats()

**获取考试统计**

- **请求方式**: `GET`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/moocAnalysis/examList`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取考试统计
result = api.get_exam_stats(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_exam\_list()

**获取考试列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/exam/phone/publish-list`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取考试列表
result = api.get_exam_list(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_exam\_detail()

**获取考试详情**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/examApi/examDetail`
- **参数**:
  - `exam_id: str`
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取考试详情
result = api.get_exam_detail("exam_id", cid, clid)
if result['success']:
    print(result['data'])
```

### get\_exam\_paper()

**获取考试试卷**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/examApi/examPaper`
- **参数**:
  - `exam_id: str`
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取考试试卷
result = api.get_exam_paper("exam_id", cid, clid)
if result['success']:
    print(result['data'])
```

### submit\_exam\_answer()

**提交考试答案**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/examApi/submitExam`
- **参数**:
  - `exam_id: str`
  - `course_id: str`
  - `class_id: str`
  - `answers: str`
  - `duration: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 提交考试答案
result = api.submit_exam_answer("exam_id", cid, clid, "answers", "duration")
if result['success']:
    print(result['data'])
```

## 作业

> **12个API** | Base URL: 自动路由

| API方法                        | 请求   | 路径                                     | 说明                     |
| ---------------------------- | ---- | -------------------------------------- | ---------------------- |
| `get_work_stats()`           | GET  | `phone/moocAnalysis/workList`          | 获取作业统计                 |
| `get_task_list()`            | GET  | `ppt/activeAPI/taskactivelist`         | 获取任务活动列表               |
| `get_homework_list()`        | GET  | `work/phone/publish-list`              | 获取作业列表                 |
| `get_job_nodes()`            | POST | `job/myjobsnodesmap`                   | 获取任务节点                 |
| `get_job_finished()`         | GET  | `api/phone/jobfinishedList`            | 获取已完成作业                |
| `get_task_status()`          | GET  | `ppt/taskAPI/getList`                  | 获取任务状态列表               |
| `get_task_group_list()`      | GET  | `v2/apis/active/group/list`            | 获取任务分组列表 - mobilelearn |
| `get_task_status()`          | GET  | `api/task-status`                      | 获取任务状态                 |
| `get_student_submit_renwu()` | GET  | `widget/apis/renwu/studentSubmitRenwu` | 获取学生提交任务               |
| `get_homework_detail()`      | GET  | `workApi/homeworkDetail`               | 获取作业详情                 |
| `submit_homework()`          | POST | `workApi/submitHomework`               | 提交作业                   |
| `get_homework_result()`      | GET  | `workApi/homeworkResult`               | 获取作业批阅结果               |

### get\_work\_stats()

**获取作业统计**

- **请求方式**: `GET`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/moocAnalysis/workList`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取作业统计
result = api.get_work_stats(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_task\_list()

**获取任务活动列表**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/ppt/activeAPI/taskactivelist`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取任务活动列表
result = api.get_task_list(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_homework\_list()

**获取作业列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/work/phone/publish-list`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `page: int` = `0`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取作业列表
result = api.get_homework_list(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_job\_nodes()

**获取任务节点**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/job/myjobsnodesmap`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取任务节点
result = api.get_job_nodes(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_job\_finished()

**获取已完成作业**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/phone/jobfinishedList`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `knowledge_id: str`
  - `job_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取已完成作业
result = api.get_job_finished(cid, clid, "knowledge_id", "job_id")
if result['success']:
    print(result['data'])
```

### get\_task\_status()

**获取任务状态列表**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/ppt/taskAPI/getList`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `status: str` = `0`
  - `type: str` = `0`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取任务状态列表
result = api.get_task_status(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_task\_group\_list()

**获取任务分组列表 - mobilelearn**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/v2/apis/active/group/list`
- **参数**:
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取任务分组列表 - mobilelearn
result = api.get_task_group_list(cid)
if result['success']:
    print(result['data'])
```

### get\_task\_status()

**获取任务状态**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/task-status`
- **参数**:
  - `class_id: str`
  - `qtype: str` = `work,exam`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取任务状态
result = api.get_task_status(clid)
if result['success']:
    print(result['data'])
```

### get\_student\_submit\_renwu()

**获取学生提交任务**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/renwu/studentSubmitRenwu`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取学生提交任务
result = api.get_student_submit_renwu()
if result['success']:
    print(result['data'])
```

### get\_homework\_detail()

**获取作业详情**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/workApi/homeworkDetail`
- **参数**:
  - `homework_id: str`
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取作业详情
result = api.get_homework_detail("homework_id", cid, clid)
if result['success']:
    print(result['data'])
```

### submit\_homework()

**提交作业**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/workApi/submitHomework`
- **参数**:
  - `homework_id: str`
  - `course_id: str`
  - `class_id: str`
  - `content: str`
  - `attachments: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 提交作业
result = api.submit_homework("homework_id", cid, clid, "content", "attachments")
if result['success']:
    print(result['data'])
```

### get\_homework\_result()

**获取作业批阅结果**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/workApi/homeworkResult`
- **参数**:
  - `homework_id: str`
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取作业批阅结果
result = api.get_homework_result("homework_id", cid, clid)
if result['success']:
    print(result['data'])
```

## 学习进度

> **11个API** | Base URL: 自动路由

| API方法                      | 请求   | 路径                                       | 说明         |
| -------------------------- | ---- | ---------------------------------------- | ---------- |
| `get_study_record()`       | GET  | `phone/moocAnalysis/stu/study-record-v3` | 获取学习记录     |
| `get_graph_knowledge()`    | GET  | `graph/knowledgetree`                    | 获取知识图谱     |
| `get_knowledge_pre_next()` | GET  | `study-knowledge/wk/preNext`             | 获取知识图谱前后节点 |
| `get_integral()`           | GET  | `v2/apis/integral/getIntegral`           | 获取积分       |
| `get_study_progress()`     | GET  | `study-knowledge/progress`               | 获取学习进度     |
| `get_study_rank()`         | GET  | `study-knowledge/rank`                   | 获取学习排名     |
| `get_knowledge_points()`   | GET  | `study-knowledge/points`                 | 获取知识点列表    |
| `get_knowledge_detail()`   | GET  | `study-knowledge/detail`                 | 获取知识点详情    |
| `get_study_statistics()`   | GET  | `study-knowledge/statistics`             | 获取学习统计     |
| `get_video_progress()`     | GET  | `study-knowledge/videoProgress`          | 获取视频进度     |
| `update_video_progress()`  | POST | `study-knowledge/updateVideoProgress`    | 更新视频进度     |

### get\_study\_record()

**获取学习记录**

- **请求方式**: `GET`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/moocAnalysis/stu/study-record-v3`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取学习记录
result = api.get_study_record(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_graph\_knowledge()

**获取知识图谱**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/graph/knowledgetree`
- **参数**:
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取知识图谱
result = api.get_graph_knowledge(cid)
if result['success']:
    print(result['data'])
```

### get\_knowledge\_pre\_next()

**获取知识图谱前后节点**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/study-knowledge/wk/preNext`
- **参数**:
  - `knowledge_id: str`
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取知识图谱前后节点
result = api.get_knowledge_pre_next("knowledge_id", cid)
if result['success']:
    print(result['data'])
```

### get\_integral()

**获取积分**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/v2/apis/integral/getIntegral`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `uids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取积分
result = api.get_integral(cid, clid, "uids")
if result['success']:
    print(result['data'])
```

### get\_study\_progress()

**获取学习进度**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/study-knowledge/progress`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取学习进度
result = api.get_study_progress(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_study\_rank()

**获取学习排名**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/study-knowledge/rank`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取学习排名
result = api.get_study_rank(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_knowledge\_points()

**获取知识点列表**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/study-knowledge/points`
- **参数**:
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取知识点列表
result = api.get_knowledge_points(cid)
if result['success']:
    print(result['data'])
```

### get\_knowledge\_detail()

**获取知识点详情**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/study-knowledge/detail`
- **参数**:
  - `knowledge_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取知识点详情
result = api.get_knowledge_detail("knowledge_id")
if result['success']:
    print(result['data'])
```

### get\_study\_statistics()

**获取学习统计**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/study-knowledge/statistics`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取学习统计
result = api.get_study_statistics(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_video\_progress()

**获取视频进度**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/study-knowledge/videoProgress`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取视频进度
result = api.get_video_progress(cid, clid)
if result['success']:
    print(result['data'])
```

### update\_video\_progress()

**更新视频进度**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/study-knowledge/updateVideoProgress`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `chapter_id: str`
  - `progress: int`
  - `duration: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新视频进度
result = api.update_video_progress(
    cid, clid, "chapter_id", "progress", "duration"
)
if result['success']:
    print(result['data'])
```

## 聊天IM

> **15个API** | Base URL: 自动路由

| API方法                      | 请求   | 路径                                                   | 说明       |
| -------------------------- | ---- | ---------------------------------------------------- | -------- |
| `update_message()`         | GET  | `api/phone/updateOneMsgStatus`                       | 更新消息状态   |
| `set_group_leader()`       | GET  | `teachingClassPhoneManage/phone/set-group-leader`    | 设置组长     |
| `remove_group_leader()`    | GET  | `teachingClassPhoneManage/phone/remove-group-leader` | 移除组长     |
| `update_shielding_user()`  | POST | `apis/user/updateShieldingUser`                      | 更新屏蔽用户   |
| `get_chat_room_history()`  | GET  | `apis/message/getChatRoomHistory`                    | 获取聊天室历史  |
| `get_session_top_list()`   | GET  | `apis/message/getSessionTopList`                     | 获取会话置顶列表 |
| `get_my_praise_list()`     | GET  | `apis/message/myPraiseListWithPoff`                  | 获取我的点赞列表 |
| `mute_chat_group()`        | POST | `apis/im/muteChatGroup`                              | 静音群聊     |
| `dissolve_chat_group()`    | POST | `apis/im/dissolveChatGroup`                          | 解散群聊     |
| `add_user_to_chatgroup()`  | POST | `apis/im/addUser2Chatgroup4C`                        | 添加用户到群聊  |
| `update_chat_group_info()` | POST | `apis/im/updatetChatGroupsInfo`                      | 更新群聊信息   |
| `update_chat_group_name()` | POST | `apis/im/updatetChatGroupName`                       | 更新群聊名称   |
| `get_msg_list()`           | GET  | `courseapi/msg-list`                                 | 获取课程消息列表 |
| `get_setting_permission()` | GET  | `api/class/c/setting/permission/su`                  | 获取设置权限   |
| `add_users_to_group()`     | POST | `apis/im/addUser2Chatgroup4C`                        | 添加用户到群聊  |

### update\_message()

**更新消息状态**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/phone/updateOneMsgStatus`
- **参数**:
  - `msg_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新消息状态
result = api.update_message("msg_id")
if result['success']:
    print(result['data'])
```

### set\_group\_leader()

**设置组长**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/set-group-leader`
- **参数**:
  - `group_id: str`
  - `person_id: str`
  - `class_id: str`
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 设置组长
result = api.set_group_leader("group_id", "person_id", clid, cid)
if result['success']:
    print(result['data'])
```

### remove\_group\_leader()

**移除组长**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/remove-group-leader`
- **参数**:
  - `group_id: str`
  - `person_id: str`
  - `class_id: str`
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 移除组长
result = api.remove_group_leader("group_id", "person_id", clid, cid)
if result['success']:
    print(result['data'])
```

### update\_shielding\_user()

**更新屏蔽用户**

- **请求方式**: `POST`
- **URL**: `https://useryd.chaoxing.com/apis/user/updateShieldingUser`
- **参数**:
  - `user_id: str`
  - `action: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新屏蔽用户
result = api.update_shielding_user("user_id", "action")
if result['success']:
    print(result['data'])
```

### get\_chat\_room\_history()

**获取聊天室历史**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/apis/message/getChatRoomHistory`
- **参数**:
  - `group_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取聊天室历史
result = api.get_chat_room_history("group_id")
if result['success']:
    print(result['data'])
```

### get\_session\_top\_list()

**获取会话置顶列表**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/apis/message/getSessionTopList`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取会话置顶列表
result = api.get_session_top_list()
if result['success']:
    print(result['data'])
```

### get\_my\_praise\_list()

**获取我的点赞列表**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/apis/message/myPraiseListWithPoff`
- **参数**:
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取我的点赞列表
result = api.get_my_praise_list()
if result['success']:
    print(result['data'])
```

### mute\_chat\_group()

**静音群聊**

- **请求方式**: `POST`
- **URL**: `https://im.chaoxing.com/apis/im/muteChatGroup`
- **参数**:
  - `group_id: str`
  - `mute: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 静音群聊
result = api.mute_chat_group("group_id", "mute")
if result['success']:
    print(result['data'])
```

### dissolve\_chat\_group()

**解散群聊**

- **请求方式**: `POST`
- **URL**: `https://learn.chaoxing.com/apis/im/dissolveChatGroup`
- **参数**:
  - `group_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 解散群聊
result = api.dissolve_chat_group("group_id")
if result['success']:
    print(result['data'])
```

### add\_user\_to\_chatgroup()

**添加用户到群聊**

- **请求方式**: `POST`
- **URL**: `https://im.chaoxing.com/apis/im/addUser2Chatgroup4C`
- **参数**:
  - `group_id: str`
  - `user_ids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加用户到群聊
result = api.add_user_to_chatgroup("group_id", "user_ids")
if result['success']:
    print(result['data'])
```

### update\_chat\_group\_info()

**更新群聊信息**

- **请求方式**: `POST`
- **URL**: `https://im.chaoxing.com/apis/im/updatetChatGroupsInfo`
- **参数**:
  - `group_id: str`
  - `name: str`
  - `notice: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新群聊信息
result = api.update_chat_group_info("group_id", "name", "notice")
if result['success']:
    print(result['data'])
```

### update\_chat\_group\_name()

**更新群聊名称**

- **请求方式**: `POST`
- **URL**: `https://im.chaoxing.com/apis/im/updatetChatGroupName`
- **参数**:
  - `group_id: str`
  - `name: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新群聊名称
result = api.update_chat_group_name("group_id", "name")
if result['success']:
    print(result['data'])
```

### get\_msg\_list()

**获取课程消息列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/courseapi/msg-list`
- **参数**:
  - `course_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程消息列表
result = api.get_msg_list(cid)
if result['success']:
    print(result['data'])
```

### get\_setting\_permission()

**获取设置权限**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/class/c/setting/permission/su`
- **参数**:
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取设置权限
result = api.get_setting_permission(cid)
if result['success']:
    print(result['data'])
```

### add\_users\_to\_group()

**添加用户到群聊**

- **请求方式**: `POST`
- **URL**: `https://im.chaoxing.com/apis/im/addUser2Chatgroup4C`
- **参数**:
  - `group_id: str`
  - `user_ids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加用户到群聊
result = api.add_users_to_group("group_id", "user_ids")
if result['success']:
    print(result['data'])
```

## 课堂空间

> **11个API** | Base URL: 自动路由

| API方法                    | 请求   | 路径                                   | 说明       |
| ------------------------ | ---- | ------------------------------------ | -------- |
| `add_sync_class()`       | GET  | `classSpace/addSyncClass`            | 添加同步课堂   |
| `del_sync_course()`      | GET  | `classSpace/delSyncCourse`           | 删除同步课程   |
| `get_sync_class()`       | GET  | `inter/classSpace/getSycnClass`      | 获取同步课堂   |
| `get_sync_course_list()` | GET  | `classSpace/getSyncClass`            | 获取同步课程列表 |
| `over_syn_classroom()`   | GET  | `apis/synclassroom/overSynClassroom` | 完成同步课堂   |
| `exit_class_space()`     | POST | `classSpace/exitClassSpace`          | 退出课堂空间   |
| `disable_class_space()`  | POST | `classSpace/disableClassSpace`       | 禁用课堂空间   |
| `get_exit_switch()`      | GET  | `classSpace/getExitSwitch`           | 获取退出开关   |
| `upd_exit_switch()`      | POST | `classSpace/updExitSwitch`           | 更新退出开关   |
| `chat_transfer()`        | POST | `classSpace/chatTransfer`            | 聊天转移     |
| `upd_chat_name()`        | POST | `classSpace/updChatName`             | 更新聊天名称   |

### add\_sync\_class()

**添加同步课堂**

- **请求方式**: `GET`
- **URL**: `https://cv-p.chaoxing.com/classSpace/addSyncClass`
- **参数**:
  - `chat_id: str`
  - `courseid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加同步课堂
result = api.add_sync_class("chat_id", cid)
if result['success']:
    print(result['data'])
```

### del\_sync\_course()

**删除同步课程**

- **请求方式**: `GET`
- **URL**: `https://cv-p.chaoxing.com/classSpace/delSyncCourse`
- **参数**:
  - `chat_id: str`
  - `courseid: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除同步课程
result = api.del_sync_course("chat_id", cid, "enc")
if result['success']:
    print(result['data'])
```

### get\_sync\_class()

**获取同步课堂**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/inter/classSpace/getSycnClass`
- **参数**:
  - `chat_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取同步课堂
result = api.get_sync_class("chat_id")
if result['success']:
    print(result['data'])
```

### get\_sync\_course\_list()

**获取同步课程列表**

- **请求方式**: `GET`
- **URL**: `https://cv-p.chaoxing.com/classSpace/getSyncClass`
- **参数**:
  - `chat_id: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取同步课程列表
result = api.get_sync_course_list("chat_id", "enc")
if result['success']:
    print(result['data'])
```

### over\_syn\_classroom()

**完成同步课堂**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/apis/synclassroom/overSynClassroom`
- **参数**:
  - `syn_classroom_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 完成同步课堂
result = api.over_syn_classroom("syn_classroom_id")
if result['success']:
    print(result['data'])
```

### exit\_class\_space()

**退出课堂空间**

- **请求方式**: `POST`
- **URL**: `https://cv-p.chaoxing.com/classSpace/exitClassSpace`
- **参数**:
  - `chat_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 退出课堂空间
result = api.exit_class_space("chat_id")
if result['success']:
    print(result['data'])
```

### disable\_class\_space()

**禁用课堂空间**

- **请求方式**: `POST`
- **URL**: `https://cv-p.chaoxing.com/classSpace/disableClassSpace`
- **参数**:
  - `chat_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 禁用课堂空间
result = api.disable_class_space("chat_id")
if result['success']:
    print(result['data'])
```

### get\_exit\_switch()

**获取退出开关**

- **请求方式**: `GET`
- **URL**: `https://cv-p.chaoxing.com/classSpace/getExitSwitch`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取退出开关
result = api.get_exit_switch()
if result['success']:
    print(result['data'])
```

### upd\_exit\_switch()

**更新退出开关**

- **请求方式**: `POST`
- **URL**: `https://cv-p.chaoxing.com/classSpace/updExitSwitch`
- **参数**:
  - `enable: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新退出开关
result = api.upd_exit_switch("enable")
if result['success']:
    print(result['data'])
```

### chat\_transfer()

**聊天转移**

- **请求方式**: `POST`
- **URL**: `https://cv-p.chaoxing.com/classSpace/chatTransfer`
- **参数**:
  - `from_chat_id: str`
  - `to_chat_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 聊天转移
result = api.chat_transfer("from_chat_id", "to_chat_id")
if result['success']:
    print(result['data'])
```

### upd\_chat\_name()

**更新聊天名称**

- **请求方式**: `POST`
- **URL**: `https://cv-p.chaoxing.com/classSpace/updChatName`
- **参数**:
  - `chat_id: str`
  - `name: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新聊天名称
result = api.upd_chat_name("chat_id", "name")
if result['success']:
    print(result['data'])
```

## 圈子

> **9个API** | Base URL: 自动路由

| API方法                         | 请求   | 路径                                    | 说明       |
| ----------------------------- | ---- | ------------------------------------- | -------- |
| `get_circle_topic_stats()`    | POST | `apis/circle/getUserCircleTopicStats` | 获取圈子主题统计 |
| `get_circle_topics()`         | GET  | `apis/circle/getCircle`               | 获取圈子话题   |
| `get_my_manage_circle()`      | GET  | `apis/circle/myManageCircle`          | 获取我管理的圈子 |
| `get_circle_members()`        | GET  | `apis/circle/circleMems2`             | 获取圈子成员   |
| `get_circles_by_group_chat()` | GET  | `apis/circle/getCirclesByGroupChat`   | 根据群聊获取圈子 |
| `get_circle_group_chat()`     | GET  | `apis/circle/circleGroupChat2`        | 获取圈子群聊   |
| `get_circle_list()`           | GET  | `apis/circle/getCircle`               | 获取圈子列表   |
| `get_circle_by_group()`       | GET  | `apis/circle/getCirclesByGroupChat`   | 根据群聊获取圈子 |
| `get_circle_groupchat()`      | GET  | `apis/circle/circleGroupChat2`        | 获取圈子群聊   |

### get\_circle\_topic\_stats()

**获取圈子主题统计**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/circle/getUserCircleTopicStats`
- **参数**:
  - `circle_id: str`
  - `bbs_id: str`
  - `tags: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取圈子主题统计
result = api.get_circle_topic_stats("circle_id", "bbs_id", "tags")
if result['success']:
    print(result['data'])
```

### get\_circle\_topics()

**获取圈子话题**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/circle/getCircle`
- **参数**:
  - `circle_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取圈子话题
result = api.get_circle_topics("circle_id")
if result['success']:
    print(result['data'])
```

### get\_my\_manage\_circle()

**获取我管理的圈子**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/circle/myManageCircle`
- **参数**:
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取我管理的圈子
result = api.get_my_manage_circle()
if result['success']:
    print(result['data'])
```

### get\_circle\_members()

**获取圈子成员**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/circle/circleMems2`
- **参数**:
  - `circle_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取圈子成员
result = api.get_circle_members("circle_id")
if result['success']:
    print(result['data'])
```

### get\_circles\_by\_group\_chat()

**根据群聊获取圈子**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/circle/getCirclesByGroupChat`
- **参数**:
  - `group_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 根据群聊获取圈子
result = api.get_circles_by_group_chat("group_id")
if result['success']:
    print(result['data'])
```

### get\_circle\_group\_chat()

**获取圈子群聊**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/circle/circleGroupChat2`
- **参数**:
  - `circle_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取圈子群聊
result = api.get_circle_group_chat("circle_id")
if result['success']:
    print(result['data'])
```

### get\_circle\_list()

**获取圈子列表**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/circle/getCircle`
- **参数**:
  - `circle_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取圈子列表
result = api.get_circle_list("circle_id")
if result['success']:
    print(result['data'])
```

### get\_circle\_by\_group()

**根据群聊获取圈子**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/circle/getCirclesByGroupChat`
- **参数**:
  - `group_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 根据群聊获取圈子
result = api.get_circle_by_group("group_id")
if result['success']:
    print(result['data'])
```

### get\_circle\_groupchat()

**获取圈子群聊**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/circle/circleGroupChat2`
- **参数**:
  - `circle_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取圈子群聊
result = api.get_circle_groupchat("circle_id")
if result['success']:
    print(result['data'])
```

## 话题

> **12个API** | Base URL: 自动路由

| API方法                 | 请求   | 路径                               | 说明     |
| --------------------- | ---- | -------------------------------- | ------ |
| `get_topic()`         | POST | `apis/topic/getTopic`            | 获取主题   |
| `get_topic_replies()` | POST | `apis/invitation/getReplys2`     | 获取回复   |
| `add_topic_reply()`   | POST | `apis/invitation/addReply`       | 添加回复   |
| `del_reply()`         | POST | `apis/invitation/delReply`       | 删除回复   |
| `get_topic_replies()` | GET  | `apis/invitation/getTopicReplys` | 获取话题回复 |
| `lock_topic_reply()`  | POST | `apis/topic/lockTopicRely`       | 锁定话题回复 |
| `get_topic_list()`    | GET  | `apis/topic/getTopicList`        | 获取话题列表 |
| `get_topic_detail()`  | GET  | `apis/topic/getTopicDetail`      | 获取话题详情 |
| `add_topic_reply()`   | POST | `apis/topic/addReply`            | 添加话题回复 |
| `delete_topic()`      | POST | `apis/topic/deleteTopic`         | 删除话题   |
| `set_topic_top()`     | POST | `apis/topic/setTopicTop`         | 设置话题置顶 |
| `get_topic_replys()`  | GET  | `apis/invitation/getTopicReplys` | 获取话题回复 |

### get\_topic()

**获取主题**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/topic/getTopic`
- **参数**:
  - `topic_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取主题
result = api.get_topic("topic_id")
if result['success']:
    print(result['data'])
```

### get\_topic\_replies()

**获取回复**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/invitation/getReplys2`
- **参数**:
  - `uuid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取回复
result = api.get_topic_replies("uuid")
if result['success']:
    print(result['data'])
```

### add\_topic\_reply()

**添加回复**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/invitation/addReply`
- **参数**:
  - `uuid: str`
  - `message: str`
  - `anonymous: bool` = `False`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加回复
result = api.add_topic_reply("uuid", "message")
if result['success']:
    print(result['data'])
```

### del\_reply()

**删除回复**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/invitation/delReply`
- **参数**:
  - `reply_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除回复
result = api.del_reply("reply_id")
if result['success']:
    print(result['data'])
```

### get\_topic\_replies()

**获取话题回复**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/invitation/getTopicReplys`
- **参数**:
  - `topic_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取话题回复
result = api.get_topic_replies("topic_id")
if result['success']:
    print(result['data'])
```

### lock\_topic\_reply()

**锁定话题回复**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/topic/lockTopicRely`
- **参数**:
  - `topic_id: str`
  - `lock: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 锁定话题回复
result = api.lock_topic_reply("topic_id", "lock")
if result['success']:
    print(result['data'])
```

### get\_topic\_list()

**获取话题列表**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/topic/getTopicList`
- **参数**:
  - `course_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取话题列表
result = api.get_topic_list(cid)
if result['success']:
    print(result['data'])
```

### get\_topic\_detail()

**获取话题详情**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/topic/getTopicDetail`
- **参数**:
  - `topic_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取话题详情
result = api.get_topic_detail("topic_id")
if result['success']:
    print(result['data'])
```

### add\_topic\_reply()

**添加话题回复**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/topic/addReply`
- **参数**:
  - `topic_id: str`
  - `content: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加话题回复
result = api.add_topic_reply("topic_id", "content")
if result['success']:
    print(result['data'])
```

### delete\_topic()

**删除话题**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/topic/deleteTopic`
- **参数**:
  - `topic_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除话题
result = api.delete_topic("topic_id")
if result['success']:
    print(result['data'])
```

### set\_topic\_top()

**设置话题置顶**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/topic/setTopicTop`
- **参数**:
  - `topic_id: str`
  - `top: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 设置话题置顶
result = api.set_topic_top("topic_id", "top")
if result['success']:
    print(result['data'])
```

### get\_topic\_replys()

**获取话题回复**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/invitation/getTopicReplys`
- **参数**:
  - `topic_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取话题回复
result = api.get_topic_replys("topic_id")
if result['success']:
    print(result['data'])
```

## 点赞

> **3个API** | Base URL: 自动路由

| API方法                  | 请求   | 路径                                  | 说明       |
| ---------------------- | ---- | ----------------------------------- | -------- |
| `add_praise()`         | POST | `apis/praise/addPraise`             | 添加点赞     |
| `cancel_praise()`      | POST | `apis/praise/cancelPraise`          | 取消点赞     |
| `get_my_praise_list()` | GET  | `apis/message/myPraiseListWithPoff` | 获取我的点赞列表 |

### add\_praise()

**添加点赞**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/praise/addPraise`
- **参数**:
  - `topic_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加点赞
result = api.add_praise("topic_id")
if result['success']:
    print(result['data'])
```

### cancel\_praise()

**取消点赞**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/praise/cancelPraise`
- **参数**:
  - `topic_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 取消点赞
result = api.cancel_praise("topic_id")
if result['success']:
    print(result['data'])
```

### get\_my\_praise\_list()

**获取我的点赞列表**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/apis/message/myPraiseListWithPoff`
- **参数**:
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取我的点赞列表
result = api.get_my_praise_list()
if result['success']:
    print(result['data'])
```

## 标签

> **4个API** | Base URL: 自动路由

| API方法              | 请求   | 路径                                | 说明     |
| ------------------ | ---- | --------------------------------- | ------ |
| `add_label()`      | POST | `interface/label/addlabel`        | 添加标签   |
| `delete_label()`   | POST | `interface/label/dellabel`        | 删除标签   |
| `push_label()`     | POST | `interface/synchrodata/pushlabel` | 推送标签   |
| `get_label_list()` | GET  | `apis/label/getLabelList`         | 获取标签列表 |

### add\_label()

**添加标签**

- **请求方式**: `POST`
- **URL**: `https://todo.chaoxing.com/interface/label/addlabel`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加标签
result = api.add_label("params")
if result['success']:
    print(result['data'])
```

### delete\_label()

**删除标签**

- **请求方式**: `POST`
- **URL**: `https://todo.chaoxing.com/interface/label/dellabel`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除标签
result = api.delete_label("params")
if result['success']:
    print(result['data'])
```

### push\_label()

**推送标签**

- **请求方式**: `POST`
- **URL**: `https://todo.chaoxing.com/interface/synchrodata/pushlabel`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 推送标签
result = api.push_label("params")
if result['success']:
    print(result['data'])
```

### get\_label\_list()

**获取标签列表**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/label/getLabelList`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取标签列表
result = api.get_label_list()
if result['success']:
    print(result['data'])
```

## 待办

> **4个API** | Base URL: 自动路由

| API方法           | 请求   | 路径                               | 说明   |
| --------------- | ---- | -------------------------------- | ---- |
| `add_todo()`    | POST | `interface/todo/addtodo`         | 添加待办 |
| `delete_todo()` | POST | `interface/todo/deltodo`         | 删除待办 |
| `edit_todo()`   | POST | `interface/todo/edittodo`        | 编辑待办 |
| `push_todo()`   | POST | `interface/synchrodata/pushtodo` | 推送待办 |

### add\_todo()

**添加待办**

- **请求方式**: `POST`
- **URL**: `https://todo.chaoxing.com/interface/todo/addtodo`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加待办
result = api.add_todo("params")
if result['success']:
    print(result['data'])
```

### delete\_todo()

**删除待办**

- **请求方式**: `POST`
- **URL**: `https://todo.chaoxing.com/interface/todo/deltodo`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除待办
result = api.delete_todo("params")
if result['success']:
    print(result['data'])
```

### edit\_todo()

**编辑待办**

- **请求方式**: `POST`
- **URL**: `https://todo.chaoxing.com/interface/todo/edittodo`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 编辑待办
result = api.edit_todo("params")
if result['success']:
    print(result['data'])
```

### push\_todo()

**推送待办**

- **请求方式**: `POST`
- **URL**: `https://todo.chaoxing.com/interface/synchrodata/pushtodo`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 推送待办
result = api.push_todo("params")
if result['success']:
    print(result['data'])
```

## 收藏

> **3个API** | Base URL: 自动路由

| API方法                   | 请求   | 路径                                  | 说明     |
| ----------------------- | ---- | ----------------------------------- | ------ |
| `get_collection_list()` | GET  | `apis/collection/getCollectionList` | 获取收藏列表 |
| `add_collection()`      | POST | `apis/collection/addCollection`     | 添加收藏   |
| `delete_collection()`   | POST | `apis/collection/deleteCollection`  | 删除收藏   |

### get\_collection\_list()

**获取收藏列表**

- **请求方式**: `GET`
- **URL**: `https://groupyd.chaoxing.com/apis/collection/getCollectionList`
- **参数**:
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取收藏列表
result = api.get_collection_list()
if result['success']:
    print(result['data'])
```

### add\_collection()

**添加收藏**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/collection/addCollection`
- **参数**:
  - `resource_id: str`
  - `resource_type: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加收藏
result = api.add_collection("resource_id", "resource_type")
if result['success']:
    print(result['data'])
```

### delete\_collection()

**删除收藏**

- **请求方式**: `POST`
- **URL**: `https://groupyd.chaoxing.com/apis/collection/deleteCollection`
- **参数**:
  - `collection_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除收藏
result = api.delete_collection("collection_id")
if result['success']:
    print(result['data'])
```

## 通知公告

> **15个API** | Base URL: 自动路由

| API方法                     | 请求   | 路径                                  | 说明                     |
| ------------------------- | ---- | ----------------------------------- | ---------------------- |
| `notice_page()`           | GET  | `noticeselection/produceview`       | 通知页面 (使用mobilelearn域名) |
| `get_course_notices()`    | GET  | `apis/notice/getNoticeList`         | 获取课程通知                 |
| `get_notice_detail()`     | GET  | `apis/notice/getNotice`             | 获取通知详情                 |
| `get_notice_folders()`    | GET  | `apis/notice/getFolders`            | 获取通知文件夹                |
| `get_notice_readers()`    | GET  | `apis/notice/getReaders_v2`         | 获取通知读者V2               |
| `get_notice_replies()`    | GET  | `apis/notice/getReplys_v2`          | 获取通知回复V2               |
| `add_notice_praise()`     | POST | `apis/notice/addOrCancelPraise`     | 添加/取消通知点赞              |
| `add_notice_collect()`    | POST | `apis/notice/addOrCancelCollect`    | 添加/取消通知收藏              |
| `recall_notice()`         | POST | `apis/notice/recallNotice`          | 撤回通知                   |
| `set_notice_top()`        | POST | `apis/notice/setNoticeTop`          | 设置通知置顶                 |
| `cancel_notice_top()`     | POST | `apis/notice/cancelNoticeTop`       | 取消通知置顶                 |
| `read_notice()`           | POST | `apis/notice/readNotice`            | 标记通知已读                 |
| `add_notice_to_folder()`  | POST | `apis/notice/addNoticeToFolder`     | 添加通知到文件夹               |
| `send_notice_remind()`    | POST | `apis/notice/sendNoticeRemind`      | 发送通知提醒                 |
| `get_notice_reply_page()` | GET  | `apis/notice/getReplyPageNumber_v2` | 获取通知回复页码               |

### notice\_page()

**通知页面 (使用mobilelearn域名)**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/noticeselection/produceview`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 通知页面 (使用mobilelearn域名)
result = api.notice_page(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_course\_notices()

**获取课程通知**

- **请求方式**: `GET`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/getNoticeList`
- **参数**:
  - `course_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程通知
result = api.get_course_notices(cid)
if result['success']:
    print(result['data'])
```

### get\_notice\_detail()

**获取通知详情**

- **请求方式**: `GET`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/getNotice`
- **参数**:
  - `notice_id: str`
  - `id_code: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取通知详情
result = api.get_notice_detail("notice_id", "id_code")
if result['success']:
    print(result['data'])
```

### get\_notice\_folders()

**获取通知文件夹**

- **请求方式**: `GET`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/getFolders`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取通知文件夹
result = api.get_notice_folders()
if result['success']:
    print(result['data'])
```

### get\_notice\_readers()

**获取通知读者V2**

- **请求方式**: `GET`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/getReaders_v2`
- **参数**:
  - `notice_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取通知读者V2
result = api.get_notice_readers("notice_id")
if result['success']:
    print(result['data'])
```

### get\_notice\_replies()

**获取通知回复V2**

- **请求方式**: `GET`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/getReplys_v2`
- **参数**:
  - `notice_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取通知回复V2
result = api.get_notice_replies("notice_id")
if result['success']:
    print(result['data'])
```

### add\_notice\_praise()

**添加/取消通知点赞**

- **请求方式**: `POST`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/addOrCancelPraise`
- **参数**:
  - `notice_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加/取消通知点赞
result = api.add_notice_praise("notice_id")
if result['success']:
    print(result['data'])
```

### add\_notice\_collect()

**添加/取消通知收藏**

- **请求方式**: `POST`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/addOrCancelCollect`
- **参数**:
  - `notice_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加/取消通知收藏
result = api.add_notice_collect("notice_id")
if result['success']:
    print(result['data'])
```

### recall\_notice()

**撤回通知**

- **请求方式**: `POST`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/recallNotice`
- **参数**:
  - `notice_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 撤回通知
result = api.recall_notice("notice_id")
if result['success']:
    print(result['data'])
```

### set\_notice\_top()

**设置通知置顶**

- **请求方式**: `POST`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/setNoticeTop`
- **参数**:
  - `notice_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 设置通知置顶
result = api.set_notice_top("notice_id")
if result['success']:
    print(result['data'])
```

### cancel\_notice\_top()

**取消通知置顶**

- **请求方式**: `POST`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/cancelNoticeTop`
- **参数**:
  - `notice_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 取消通知置顶
result = api.cancel_notice_top("notice_id")
if result['success']:
    print(result['data'])
```

### read\_notice()

**标记通知已读**

- **请求方式**: `POST`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/readNotice`
- **参数**:
  - `notice_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 标记通知已读
result = api.read_notice("notice_id")
if result['success']:
    print(result['data'])
```

### add\_notice\_to\_folder()

**添加通知到文件夹**

- **请求方式**: `POST`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/addNoticeToFolder`
- **参数**:
  - `notice_id: str`
  - `folder_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加通知到文件夹
result = api.add_notice_to_folder("notice_id", "folder_id")
if result['success']:
    print(result['data'])
```

### send\_notice\_remind()

**发送通知提醒**

- **请求方式**: `POST`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/sendNoticeRemind`
- **参数**:
  - `notice_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 发送通知提醒
result = api.send_notice_remind("notice_id")
if result['success']:
    print(result['data'])
```

### get\_notice\_reply\_page()

**获取通知回复页码**

- **请求方式**: `GET`
- **URL**: `https://structureyd.chaoxing.com/apis/notice/getReplyPageNumber_v2`
- **参数**:
  - `notice_id: str`
  - `page: int` = `1`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取通知回复页码
result = api.get_notice_reply_page("notice_id")
if result['success']:
    print(result['data'])
```

## 云盘

> **20个API** | Base URL: 自动路由

| API方法                            | 请求   | 路径                               | 说明                |
| -------------------------------- | ---- | -------------------------------- | ----------------- |
| `get_my_cloud_files()`           | GET  | `api/getMyDirAndFiles`           | 获取我的云盘文件          |
| `get_shared_cloud_files()`       | GET  | `api/getSharedDirAndFiles`       | 获取共享云盘文件          |
| `get_cloud_download_url()`       | GET  | `api/getDownloadUrl`             | 获取云盘下载URL         |
| `get_cloud_extfiles_info()`      | GET  | `api/extfilesInfo`               | 获取云盘扩展文件信息        |
| `create_cloud_share()`           | POST | `api/share/create`               | 创建云盘分享            |
| `get_cloud_share_dirs()`         | GET  | `api/share/getDirs`              | 获取云盘分享目录          |
| `get_cloud_share_content()`      | GET  | `api/share/content`              | 获取云盘分享内容          |
| `delete_cloud_files()`           | GET  | `api/delete`                     | 删除云盘文件            |
| `rename_cloud_file()`            | POST | `api/rename`                     | 重命名云盘文件           |
| `create_cloud_folder()`          | POST | `api/newfld`                     | 创建云盘文件夹           |
| `get_cloud_recyclebin()`         | GET  | `api/recyclebin/list`            | 获取云盘回收站           |
| `restore_cloud_files()`          | POST | `api/recyclebin/restore`         | 恢复云盘文件            |
| `empty_cloud_recyclebin()`       | POST | `api/recyclebin/empty`           | 清空云盘回收站           |
| `get_cloud_media_info()`         | GET  | `api/media/info`                 | 获取云盘媒体信息          |
| `save_to_cloud()`                | GET  | `api/sarepan/save`               | 保存到云盘             |
| `check_cloud_files()`            | POST | `api/checkFiles`                 | 检查云盘文件            |
| `unzip_cloud_file()`             | GET  | `api/unZipAndRar`                | 解压云盘文件            |
| `get_cloud_belonger()`           | GET  | `api/belonger`                   | 获取云盘归属            |
| `file_set_top()`                 | POST | `widget/teachingPlan/fileSetTop` | 文件置顶              |
| `get_objectid_to_download_url()` | GET  | `api/objectid2DownloadUrl`       | 根据ObjectID获取下载URL |

### get\_my\_cloud\_files()

**获取我的云盘文件**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/getMyDirAndFiles`
- **参数**:
  - `fldid: str`
  - `page: int` = `1`
  - `size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取我的云盘文件
result = api.get_my_cloud_files("fldid")
if result['success']:
    print(result['data'])
```

### get\_shared\_cloud\_files()

**获取共享云盘文件**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/getSharedDirAndFiles`
- **参数**:
  - `fldid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取共享云盘文件
result = api.get_shared_cloud_files("fldid")
if result['success']:
    print(result['data'])
```

### get\_cloud\_download\_url()

**获取云盘下载URL**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/getDownloadUrl`
- **参数**:
  - `fleid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取云盘下载URL
result = api.get_cloud_download_url("fleid")
if result['success']:
    print(result['data'])
```

### get\_cloud\_extfiles\_info()

**获取云盘扩展文件信息**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/extfilesInfo`
- **参数**:
  - `resids: str`
  - `object_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取云盘扩展文件信息
result = api.get_cloud_extfiles_info("resids", "object_id")
if result['success']:
    print(result['data'])
```

### create\_cloud\_share()

**创建云盘分享**

- **请求方式**: `POST`
- **URL**: `https://pan-yz.chaoxing.com/api/share/create`
- **参数**:
  - `resids: str`
  - `share_type: str` = `1`
  - `vt: str` = `1`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建云盘分享
result = api.create_cloud_share("resids")
if result['success']:
    print(result['data'])
```

### get\_cloud\_share\_dirs()

**获取云盘分享目录**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/share/getDirs`
- **参数**:
  - `shareid: str`
  - `fldid: str`
  - `page: int` = `1`
  - `size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取云盘分享目录
result = api.get_cloud_share_dirs("shareid", "fldid")
if result['success']:
    print(result['data'])
```

### get\_cloud\_share\_content()

**获取云盘分享内容**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/share/content`
- **参数**:
  - `shareid: str`
  - `fldid: str`
  - `page: int` = `1`
  - `size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取云盘分享内容
result = api.get_cloud_share_content("shareid", "fldid")
if result['success']:
    print(result['data'])
```

### delete\_cloud\_files()

**删除云盘文件**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/delete`
- **参数**:
  - `resids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除云盘文件
result = api.delete_cloud_files("resids")
if result['success']:
    print(result['data'])
```

### rename\_cloud\_file()

**重命名云盘文件**

- **请求方式**: `POST`
- **URL**: `https://pan-yz.chaoxing.com/api/rename`
- **参数**:
  - `resids: str`
  - `name: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 重命名云盘文件
result = api.rename_cloud_file("resids", "name")
if result['success']:
    print(result['data'])
```

### create\_cloud\_folder()

**创建云盘文件夹**

- **请求方式**: `POST`
- **URL**: `https://pan-yz.chaoxing.com/api/newfld`
- **参数**:
  - `name: str`
  - `pntid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建云盘文件夹
result = api.create_cloud_folder("name", "pntid")
if result['success']:
    print(result['data'])
```

### get\_cloud\_recyclebin()

**获取云盘回收站**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/recyclebin/list`
- **参数**:
  - `page: int` = `1`
  - `size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取云盘回收站
result = api.get_cloud_recyclebin()
if result['success']:
    print(result['data'])
```

### restore\_cloud\_files()

**恢复云盘文件**

- **请求方式**: `POST`
- **URL**: `https://pan-yz.chaoxing.com/api/recyclebin/restore`
- **参数**:
  - `resids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 恢复云盘文件
result = api.restore_cloud_files("resids")
if result['success']:
    print(result['data'])
```

### empty\_cloud\_recyclebin()

**清空云盘回收站**

- **请求方式**: `POST`
- **URL**: `https://pan-yz.chaoxing.com/api/recyclebin/empty`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 清空云盘回收站
result = api.empty_cloud_recyclebin()
if result['success']:
    print(result['data'])
```

### get\_cloud\_media\_info()

**获取云盘媒体信息**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/media/info`
- **参数**:
  - `fleid: str`
  - `objectid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取云盘媒体信息
result = api.get_cloud_media_info("fleid", "objectid")
if result['success']:
    print(result['data'])
```

### save\_to\_cloud()

**保存到云盘**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/sarepan/save`
- **参数**:
  - `resids: str`
  - `frompuid: str`
  - `fldid: str`
  - `fid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 保存到云盘
result = api.save_to_cloud("resids", "frompuid", "fldid", "fid")
if result['success']:
    print(result['data'])
```

### check\_cloud\_files()

**检查云盘文件**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/api/checkFiles`
- **参数**:
  - `fid: str`
  - `file_array: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 检查云盘文件
result = api.check_cloud_files("fid", "file_array")
if result['success']:
    print(result['data'])
```

### unzip\_cloud\_file()

**解压云盘文件**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/unZipAndRar`
- **参数**:
  - `resid: str`
  - `fldid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 解压云盘文件
result = api.unzip_cloud_file("resid", "fldid")
if result['success']:
    print(result['data'])
```

### get\_cloud\_belonger()

**获取云盘归属**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/belonger`
- **参数**:
  - `objectid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取云盘归属
result = api.get_cloud_belonger("objectid")
if result['success']:
    print(result['data'])
```

### file\_set\_top()

**文件置顶**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/teachingPlan/fileSetTop`
- **参数**:
  - `course_id: str`
  - `active_id: str`
  - `topsign: int`
  - `parent_folder_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 文件置顶
result = api.file_set_top(cid, "active_id", "topsign", "parent_folder_id")
if result['success']:
    print(result['data'])
```

### get\_objectid\_to\_download\_url()

**根据ObjectID获取下载URL**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/objectid2DownloadUrl`
- **参数**:
  - `object_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 根据ObjectID获取下载URL
result = api.get_objectid_to_download_url("object_id")
if result['success']:
    print(result['data'])
```

## 笔记

> **6个API** | Base URL: 自动路由

| API方法                 | 请求   | 路径                             | 说明     |
| --------------------- | ---- | ------------------------------ | ------ |
| `get_note_list()`     | GET  | `apis/note_note/getNoteList2`  | 获取笔记列表 |
| `add_note_resource()` | POST | `phone/data/addnoteresource`   | 添加笔记资源 |
| `get_note_detail()`   | GET  | `apis/note_note/getNoteDetail` | 获取笔记详情 |
| `add_note()`          | POST | `apis/note_note/addNote`       | 添加笔记   |
| `update_note()`       | POST | `apis/note_note/updateNote`    | 更新笔记   |
| `delete_note()`       | POST | `apis/note_note/deleteNote`    | 删除笔记   |

### get\_note\_list()

**获取笔记列表**

- **请求方式**: `GET`
- **URL**: `https://noteyd.chaoxing.com/apis/note_note/getNoteList2`
- **参数**:
  - `notebook_cid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取笔记列表
result = api.get_note_list("notebook_cid")
if result['success']:
    print(result['data'])
```

### add\_note\_resource()

**添加笔记资源**

- **请求方式**: `POST`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/data/addnoteresource`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加笔记资源
result = api.add_note_resource()
if result['success']:
    print(result['data'])
```

### get\_note\_detail()

**获取笔记详情**

- **请求方式**: `GET`
- **URL**: `https://noteyd.chaoxing.com/apis/note_note/getNoteDetail`
- **参数**:
  - `note_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取笔记详情
result = api.get_note_detail("note_id")
if result['success']:
    print(result['data'])
```

### add\_note()

**添加笔记**

- **请求方式**: `POST`
- **URL**: `https://noteyd.chaoxing.com/apis/note_note/addNote`
- **参数**:
  - `title: str`
  - `content: str`
  - `course_id: str`
  - `chapter_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加笔记
result = api.add_note("title", "content", cid, "chapter_id")
if result['success']:
    print(result['data'])
```

### update\_note()

**更新笔记**

- **请求方式**: `POST`
- **URL**: `https://noteyd.chaoxing.com/apis/note_note/updateNote`
- **参数**:
  - `note_id: str`
  - `title: str`
  - `content: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新笔记
result = api.update_note("note_id", "title", "content")
if result['success']:
    print(result['data'])
```

### delete\_note()

**删除笔记**

- **请求方式**: `POST`
- **URL**: `https://noteyd.chaoxing.com/apis/note_note/deleteNote`
- **参数**:
  - `note_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除笔记
result = api.delete_note("note_id")
if result['success']:
    print(result['data'])
```

## 推荐发现

> **11个API** | Base URL: 自动路由

| API方法                          | 请求   | 路径                                                 | 说明       |
| ------------------------------ | ---- | -------------------------------------------------- | -------- |
| `get_search_history()`         | GET  | `apis/search/getSearchHistory`                     | 获取搜索历史   |
| `clear_search_history()`       | POST | `apis/search/clearSearchHistory`                   | 清除搜索历史   |
| `get_recommend_home()`         | GET  | `api/v1/recommend/home`                            | 获取推荐首页   |
| `get_recommend_channel_tree()` | GET  | `api/v1/channel/treeDatas`                         | 获取推荐频道树  |
| `get_channel_resources()`      | GET  | `api/v1/channel/getResources`                      | 获取频道资源   |
| `get_recommend_related()`      | GET  | `analysis/recommend`                               | 获取相关推荐   |
| `get_recommend_history()`      | GET  | `api/v1/recommend/resource/history`                | 获取推荐历史   |
| `set_recommend_disinterest()`  | POST | `api/v1/recommend/disinterest`                     | 设置不感兴趣   |
| `get_recommend_timestamp()`    | GET  | `api/v1/recommend/timestamp`                       | 获取推荐时间戳  |
| `get_subject_recommend()`      | GET  | `api/subject/recommend2/{self.puid}`               | 获取科目推荐   |
| `set_subject_disinterest()`    | POST | `api/subject/recommend/disinterest/{resource_key}` | 设置科目不感兴趣 |

### get\_search\_history()

**获取搜索历史**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/apis/search/getSearchHistory`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取搜索历史
result = api.get_search_history()
if result['success']:
    print(result['data'])
```

### clear\_search\_history()

**清除搜索历史**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/apis/search/clearSearchHistory`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 清除搜索历史
result = api.clear_search_history()
if result['success']:
    print(result['data'])
```

### get\_recommend\_home()

**获取推荐首页**

- **请求方式**: `GET`
- **URL**: `https://appswh.chaoxing.com/api/v1/recommend/home`
- **参数**:
  - `source: str` = `android`
  - `channel: int` = `0`
  - `refresh: int` = `0`
  - `index: int` = `0`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取推荐首页
result = api.get_recommend_home()
if result['success']:
    print(result['data'])
```

### get\_recommend\_channel\_tree()

**获取推荐频道树**

- **请求方式**: `GET`
- **URL**: `https://appswh.chaoxing.com/api/v1/channel/treeDatas`
- **参数**:
  - `source: str` = `android`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取推荐频道树
result = api.get_recommend_channel_tree()
if result['success']:
    print(result['data'])
```

### get\_channel\_resources()

**获取频道资源**

- **请求方式**: `GET`
- **URL**: `https://appswh.chaoxing.com/api/v1/channel/getResources`
- **参数**:
  - `channel_id: int`
  - `page: int` = `1`
  - `page_size: int` = `20`
  - `sort: str` = `1`
  - `source: str` = `android`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取频道资源
result = api.get_channel_resources("channel_id")
if result['success']:
    print(result['data'])
```

### get\_recommend\_related()

**获取相关推荐**

- **请求方式**: `GET`
- **URL**: `https://appswh.chaoxing.com/analysis/recommend`
- **参数**:
  - `resource_key: str`
  - `tab: int` = `1`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取相关推荐
result = api.get_recommend_related("resource_key")
if result['success']:
    print(result['data'])
```

### get\_recommend\_history()

**获取推荐历史**

- **请求方式**: `GET`
- **URL**: `https://appswh.chaoxing.com/api/v1/recommend/resource/history`
- **参数**:
  - `source: str` = `android`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取推荐历史
result = api.get_recommend_history()
if result['success']:
    print(result['data'])
```

### set\_recommend\_disinterest()

**设置不感兴趣**

- **请求方式**: `POST`
- **URL**: `https://appswh.chaoxing.com/api/v1/recommend/disinterest`
- **参数**:
  - `id_type: int`
  - `id_value: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 设置不感兴趣
result = api.set_recommend_disinterest("id_type", "id_value")
if result['success']:
    print(result['data'])
```

### get\_recommend\_timestamp()

**获取推荐时间戳**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/v1/recommend/timestamp`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取推荐时间戳
result = api.get_recommend_timestamp()
if result['success']:
    print(result['data'])
```

### get\_subject\_recommend()

**获取科目推荐**

- **请求方式**: `GET`
- **URL**: `https://rec2.chaoxing.com/api/subject/recommend2/{self.puid}`
- **参数**:
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取科目推荐
result = api.get_subject_recommend()
if result['success']:
    print(result['data'])
```

### set\_subject\_disinterest()

**设置科目不感兴趣**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/api/subject/recommend/disinterest/{resource_key}`
- **参数**:
  - `resource_key: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 设置科目不感兴趣
result = api.set_subject_disinterest("resource_key")
if result['success']:
    print(result['data'])
```

## 资源课件

> **16个API** | Base URL: 自动路由

| API方法                         | 请求   | 路径                                          | 说明          |
| ----------------------------- | ---- | ------------------------------------------- | ----------- |
| `add_lib_resource()`          | POST | `phone/data/addlibresource`                 | 添加库资源       |
| `add_teach_resource()`        | POST | `apis/resource/teachAddResource`            | 添加教学资源      |
| `create_chapter_ppt()`        | POST | `widget/teachingPlan/createChapterPPT`      | 创建章节PPT     |
| `get_course_ware_list()`      | GET  | `v2/apis/activePlan/getCourseWareList`      | 获取课件列表      |
| `create_courseware()`         | POST | `v2/apis/activePlan/createCourseware`       | 创建课件        |
| `create_ppt()`                | POST | `widget/teachingPlan/createPPT`             | 创建PPT       |
| `create_ppt_folder()`         | POST | `widget/teachingPlan/createPPTFolder`       | 创建PPT文件夹    |
| `check_ppt_info()`            | POST | `widget/teachingPlan/checkPPTInfo`          | 检查PPT信息     |
| `update_ppt()`                | POST | `widget/teachingPlan/updatePPT`             | 更新PPT       |
| `update_ppt_folder_status()`  | POST | `widget/teachingPlan/updatePPTFolderStatus` | 更新PPT文件夹状态  |
| `copy_ppt_source()`           | POST | `widget/pptSource/copyPPTSource`            | 复制PPT来源     |
| `get_ppt_active_info()`       | GET  | `v2/apis/active/getPPTActiveInfo`           | 获取PPT活动信息   |
| `get_resource_detail_url()`   | GET  | `api/v2/getResourceDetailUrl`               | 获取资源详情URL   |
| `get_resource_barrage()`      | GET  | `api/resourceBarrage`                       | 获取资源弹幕      |
| `get_ppt_teachplan_content()` | GET  | `widget/apis/ppt/getTeachplanContent`       | 获取PPT教学计划内容 |
| `get_ppt_active_num()`        | GET  | `widget/apis/ppt/getPptActiveNum`           | 获取PPT活动数量   |

### add\_lib\_resource()

**添加库资源**

- **请求方式**: `POST`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/data/addlibresource`
- **参数**:
  - `course_id: str`
  - `resource_id: str`
  - `folder_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加库资源
result = api.add_lib_resource(cid, "resource_id", "folder_id")
if result['success']:
    print(result['data'])
```

### add\_teach\_resource()

**添加教学资源**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/apis/resource/teachAddResource`
- **参数**:
  - `title: str`
  - `content: str`
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加教学资源
result = api.add_teach_resource("title", "content", cid)
if result['success']:
    print(result['data'])
```

### create\_chapter\_ppt()

**创建章节PPT**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/teachingPlan/createChapterPPT`
- **参数**:
  - `chapter_id: str`
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建章节PPT
result = api.create_chapter_ppt("chapter_id", cid)
if result['success']:
    print(result['data'])
```

### get\_course\_ware\_list()

**获取课件列表**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/v2/apis/activePlan/getCourseWareList`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
  - `parent_folder_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课件列表
result = api.get_course_ware_list(cid, clid, "parent_folder_id")
if result['success']:
    print(result['data'])
```

### create\_courseware()

**创建课件**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/v2/apis/activePlan/createCourseware`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `ppt_data: str`
  - `fid: str`
  - `is_update: str` = `0`
  - `parent_folder_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建课件
result = api.create_courseware(cid, clid, "ppt_data", "fid", "parent_folder_id")
if result['success']:
    print(result['data'])
```

### create\_ppt()

**创建PPT**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/teachingPlan/createPPT`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `ppt_data: str`
  - `fid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建PPT
result = api.create_ppt(cid, clid, "ppt_data", "fid")
if result['success']:
    print(result['data'])
```

### create\_ppt\_folder()

**创建PPT文件夹**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/teachingPlan/createPPTFolder`
- **参数**:
  - `course_id: str`
  - `name: str`
  - `share_type: int` = `0`
  - `parent_folder_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建PPT文件夹
result = api.create_ppt_folder(cid, "name", "parent_folder_id")
if result['success']:
    print(result['data'])
```

### check\_ppt\_info()

**检查PPT信息**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/teachingPlan/checkPPTInfo`
- **参数**:
  - `active_id: str`
  - `ppt_data: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 检查PPT信息
result = api.check_ppt_info("active_id", "ppt_data")
if result['success']:
    print(result['data'])
```

### update\_ppt()

**更新PPT**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/teachingPlan/updatePPT`
- **参数**:
  - `active_id: str`
  - `ppt_data: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新PPT
result = api.update_ppt("active_id", "ppt_data")
if result['success']:
    print(result['data'])
```

### update\_ppt\_folder\_status()

**更新PPT文件夹状态**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/teachingPlan/updatePPTFolderStatus`
- **参数**:
  - `folder_id: str`
  - `share_type: int`
  - `parent_folder_id: str`
  - `name: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新PPT文件夹状态
result = api.update_ppt_folder_status(
    "folder_id", "share_type", "parent_folder_id", "name"
)
if result['success']:
    print(result['data'])
```

### copy\_ppt\_source()

**复制PPT来源**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/pptSource/copyPPTSource`
- **参数**:
  - `dcourse_id: str`
  - `ppt_ids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 复制PPT来源
result = api.copy_ppt_source("dcourse_id", "ppt_ids")
if result['success']:
    print(result['data'])
```

### get\_ppt\_active\_info()

**获取PPT活动信息**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/v2/apis/active/getPPTActiveInfo`
- **参数**:
  - `active_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取PPT活动信息
result = api.get_ppt_active_info("active_id")
if result['success']:
    print(result['data'])
```

### get\_resource\_detail\_url()

**获取资源详情URL**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/v2/getResourceDetailUrl`
- **参数**:
  - `object_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取资源详情URL
result = api.get_resource_detail_url("object_id")
if result['success']:
    print(result['data'])
```

### get\_resource\_barrage()

**获取资源弹幕**

- **请求方式**: `GET`
- **URL**: `https://appswh.chaoxing.com/api/resourceBarrage`
- **参数**:
  - `resource_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取资源弹幕
result = api.get_resource_barrage("resource_id")
if result['success']:
    print(result['data'])
```

### get\_ppt\_teachplan\_content()

**获取PPT教学计划内容**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/ppt/getTeachplanContent`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取PPT教学计划内容
result = api.get_ppt_teachplan_content(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_ppt\_active\_num()

**获取PPT活动数量**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/ppt/getPptActiveNum`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取PPT活动数量
result = api.get_ppt_active_num(cid, clid)
if result['success']:
    print(result['data'])
```

## 教学计划

> **18个API** | Base URL: 自动路由

| API方法                             | 请求   | 路径                                                      | 说明          |
| --------------------------------- | ---- | ------------------------------------------------------- | ----------- |
| `get_teaching_progress()`         | GET  | `basedata/phone/getTeachprogressNew`                    | 获取教学进度      |
| `delete_cware_plans()`            | GET  | `widget/CWareDataController/deleteCPlansById`           | 删除课件计划      |
| `sort_cware_plans()`              | POST | `widget/CWareDataController/sortCPlans`                 | 排序课件        |
| `get_group_plan()`                | GET  | `teachingClassPhoneManage/phone/getclazzgroupplan`      | 获取分组计划      |
| `create_group_plan()`             | GET  | `teachingClassPhoneManage/phone/creategourpplan`        | 创建分组计划      |
| `update_group_plan_name()`        | GET  | `teachingClassPhoneManage/phone/updategourpplanname`    | 更新分组计划名称    |
| `delete_group_plan()`             | GET  | `teachingClassPhoneManage/phone/deletelazzcgrouppla...` | 删除分组计划      |
| `copy_group_plan()`               | GET  | `teachingClassPhoneManage/phone/copygourpplan`          | 复制分组计划      |
| `get_teaching_plan_folder_list()` | GET  | `v2/apis/activePlan/getTeachingPlanFolderList`          | 获取教学计划文件夹列表 |
| `create_teaching_plan_folder()`   | POST | `v2/apis/activePlan/createTeachingPlanFolder`           | 创建教学计划文件夹   |
| `delete_cplans_by_id()`           | POST | `widget/CWareDataController/deleteCPlansById`           | 删除课件计划      |
| `sort_cplans()`                   | POST | `widget/CWareDataController/sortCPlans`                 | 排序课件        |
| `create_teach_plan_active()`      | POST | `v2/apis/active/createTeachPlanActive`                  | 创建教学计划活动    |
| `save_task_plan()`                | POST | `ppt/taskAPI/savetp`                                    | 保存任务计划      |
| `update_task_plan()`              | POST | `ppt/taskAPI/updatetp`                                  | 更新任务计划      |
| `delete_task_plan()`              | POST | `ppt/taskAPI/deltp`                                     | 删除任务计划      |
| `move_task_plan()`                | POST | `ppt/taskAPI/movetp`                                    | 移动任务计划      |
| `get_group_default_plan()`        | GET  | `teachingClassPhoneManage/phone/setgroupdefaultplan`    | 获取分组默认计划    |

### get\_teaching\_progress()

**获取教学进度**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/basedata/phone/getTeachprogressNew`
- **参数**:
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取教学进度
result = api.get_teaching_progress(cid)
if result['success']:
    print(result['data'])
```

### delete\_cware\_plans()

**删除课件计划**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/CWareDataController/deleteCPlansById`
- **参数**:
  - `plan_ids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除课件计划
result = api.delete_cware_plans("plan_ids")
if result['success']:
    print(result['data'])
```

### sort\_cware\_plans()

**排序课件**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/CWareDataController/sortCPlans`
- **参数**:
  - `plan_data: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 排序课件
result = api.sort_cware_plans("plan_data")
if result['success']:
    print(result['data'])
```

### get\_group\_plan()

**获取分组计划**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/getclazzgroupplan`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `cpi: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取分组计划
result = api.get_group_plan(cid, clid, "cpi")
if result['success']:
    print(result['data'])
```

### create\_group\_plan()

**创建分组计划**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/creategourpplan`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `cpi: str`
  - `plan_name: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建分组计划
result = api.create_group_plan(cid, clid, "cpi", "plan_name")
if result['success']:
    print(result['data'])
```

### update\_group\_plan\_name()

**更新分组计划名称**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/updategourpplanname`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `cpi: str`
  - `old_name: str`
  - `plan_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新分组计划名称
result = api.update_group_plan_name(cid, clid, "cpi", "old_name", "plan_id")
if result['success']:
    print(result['data'])
```

### delete\_group\_plan()

**删除分组计划**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/deletelazzcgroupplan`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `cpi: str`
  - `plan_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除分组计划
result = api.delete_group_plan(cid, clid, "cpi", "plan_id")
if result['success']:
    print(result['data'])
```

### copy\_group\_plan()

**复制分组计划**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/copygourpplan`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `cpi: str`
  - `new_name: str`
  - `plan_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 复制分组计划
result = api.copy_group_plan(cid, clid, "cpi", "new_name", "plan_id")
if result['success']:
    print(result['data'])
```

### get\_teaching\_plan\_folder\_list()

**获取教学计划文件夹列表**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/v2/apis/activePlan/getTeachingPlanFolderList`
- **参数**:
  - `course_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
  - `folder_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取教学计划文件夹列表
result = api.get_teaching_plan_folder_list(cid, "folder_id")
if result['success']:
    print(result['data'])
```

### create\_teaching\_plan\_folder()

**创建教学计划文件夹**

- **请求方式**: `POST`
- **URL**: `https://im.chaoxing.com/v2/apis/activePlan/createTeachingPlanFolder`
- **参数**:
  - `course_id: str`
  - `name: str`
  - `share_type: int` = `0`
  - `parent_folder_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建教学计划文件夹
result = api.create_teaching_plan_folder(cid, "name", "parent_folder_id")
if result['success']:
    print(result['data'])
```

### delete\_cplans\_by\_id()

**删除课件计划**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/CWareDataController/deleteCPlansById`
- **参数**:
  - `cplan_ids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除课件计划
result = api.delete_cplans_by_id("cplan_ids")
if result['success']:
    print(result['data'])
```

### sort\_cplans()

**排序课件**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/widget/CWareDataController/sortCPlans`
- **参数**:
  - `sortmax: str`
  - `sortmin: str`
  - `cplan_ids: str`
  - `parent_folder_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 排序课件
result = api.sort_cplans("sortmax", "sortmin", "cplan_ids", "parent_folder_id")
if result['success']:
    print(result['data'])
```

### create\_teach\_plan\_active()

**创建教学计划活动**

- **请求方式**: `POST`
- **URL**: `https://im.chaoxing.com/v2/apis/active/createTeachPlanActive`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `teach_plan_data: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建教学计划活动
result = api.create_teach_plan_active(cid, clid, "teach_plan_data")
if result['success']:
    print(result['data'])
```

### save\_task\_plan()

**保存任务计划**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/ppt/taskAPI/savetp`
- **参数**:
  - `name: str`
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 保存任务计划
result = api.save_task_plan("name", cid)
if result['success']:
    print(result['data'])
```

### update\_task\_plan()

**更新任务计划**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/ppt/taskAPI/updatetp`
- **参数**:
  - `tp_id: str`
  - `name: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新任务计划
result = api.update_task_plan("tp_id", "name")
if result['success']:
    print(result['data'])
```

### delete\_task\_plan()

**删除任务计划**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/ppt/taskAPI/deltp`
- **参数**:
  - `tp_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除任务计划
result = api.delete_task_plan("tp_id")
if result['success']:
    print(result['data'])
```

### move\_task\_plan()

**移动任务计划**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/ppt/taskAPI/movetp`
- **参数**:
  - `course_id: str`
  - `data: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 移动任务计划
result = api.move_task_plan(cid, "data")
if result['success']:
    print(result['data'])
```

### get\_group\_default\_plan()

**获取分组默认计划**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/setgroupdefaultplan`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `cpi: str`
  - `plan_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取分组默认计划
result = api.get_group_default_plan(cid, clid, "cpi", "plan_id")
if result['success']:
    print(result['data'])
```

## 课程数据

> **10个API** | Base URL: 自动路由

| API方法                        | 请求   | 路径                                            | 说明          |
| ---------------------------- | ---- | --------------------------------------------- | ----------- |
| `get_course_analysis()`      | GET  | `phone/moocAnalysis/coursedetails-std-client` | 获取课程分析      |
| `get_data_dashboard()`       | GET  | `teachingDataReport/index`                    | 获取数据看板      |
| `get_phone_factors()`        | GET  | `phone/coursecontroller/factors`              | 获取手机因素      |
| `add_zt_chapter()`           | POST | `phone/data/addztchapter`                     | 添加专题章节      |
| `import_zt_chapter()`        | POST | `phone/data/import-ztchapter-zt`              | 导入专题章节      |
| `get_analysis_tab()`         | GET  | `analysis/tab`                                | 获取分析标签      |
| `get_course_analysis_tab()`  | GET  | `analysis/course/tab`                         | 获取课程分析标签    |
| `mkdir_course_data()`        | GET  | `phone/data/mkdir-new`                        | 创建课程数据文件夹   |
| `rename_data()`              | POST | `phone/data/dataReNameNew`                    | 重命名数据       |
| `get_folder_team_datalist()` | GET  | `phone/data/folder-team-datalist`             | 获取文件夹团队数据列表 |

### get\_course\_analysis()

**获取课程分析**

- **请求方式**: `GET`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/moocAnalysis/coursedetails-std-client`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程分析
result = api.get_course_analysis(cid, clid)
if result['success']:
    print(result['data'])
```

### get\_data\_dashboard()

**获取数据看板**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/teachingDataReport/index`
- **参数**:
  - `course_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取数据看板
result = api.get_data_dashboard(cid)
if result['success']:
    print(result['data'])
```

### get\_phone\_factors()

**获取手机因素**

- **请求方式**: `GET`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/coursecontroller/factors`
- **参数**:
  - `type: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取手机因素
result = api.get_phone_factors("type")
if result['success']:
    print(result['data'])
```

### add\_zt\_chapter()

**添加专题章节**

- **请求方式**: `POST`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/data/addztchapter`
- **参数**:
  - `course_id: str`
  - `chapter_name: str`
  - `parent_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加专题章节
result = api.add_zt_chapter(cid, "chapter_name", "parent_id")
if result['success']:
    print(result['data'])
```

### import\_zt\_chapter()

**导入专题章节**

- **请求方式**: `POST`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/data/import-ztchapter-zt`
- **参数**:
  - `course_id: str`
  - `import_data: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 导入专题章节
result = api.import_zt_chapter(cid, "import_data")
if result['success']:
    print(result['data'])
```

### get\_analysis\_tab()

**获取分析标签**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/analysis/tab`
- **参数**:
  - `puid: str`
  - `sign: str`
  - `description: str`
  - `enc: str`
  - `personid: str`
  - `classid: str`
  - `courseid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取分析标签
result = api.get_analysis_tab(
    "puid", "sign", "description", "enc", "personid", "classid", cid
)
if result['success']:
    print(result['data'])
```

### get\_course\_analysis\_tab()

**获取课程分析标签**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/analysis/course/tab`
- **参数**:
  - `puid: str`
  - `sign: str`
  - `description: str`
  - `enc: str`
  - `personid: str`
  - `classid: str`
  - `courseid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程分析标签
result = api.get_course_analysis_tab(
    "puid", "sign", "description", "enc", "personid", "classid", cid
)
if result['success']:
    print(result['data'])
```

### mkdir\_course\_data()

**创建课程数据文件夹**

- **请求方式**: `GET`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/data/mkdir-new`
- **参数**:
  - `course_id: str`
  - `cpi: str`
  - `data_name: str`
  - `root_id: str`
  - `shared: bool` = `False`
  - `class_ids: str`
  - `person_ids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建课程数据文件夹
result = api.mkdir_course_data(
    cid, "cpi", "data_name", "root_id", "class_ids", "person_ids"
)
if result['success']:
    print(result['data'])
```

### rename\_data()

**重命名数据**

- **请求方式**: `POST`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/data/dataReNameNew`
- **参数**:
  - `course_id: str`
  - `cpi: str`
  - `data_name: str`
  - `data_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 重命名数据
result = api.rename_data(cid, "cpi", "data_name", "data_id")
if result['success']:
    print(result['data'])
```

### get\_folder\_team\_datalist()

**获取文件夹团队数据列表**

- **请求方式**: `GET`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/data/folder-team-datalist`
- **参数**:
  - `course_id: str`
  - `data_id: str`
  - `cpi: str`
  - `new_folder: bool` = `False`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取文件夹团队数据列表
result = api.get_folder_team_datalist(cid, "data_id", "cpi")
if result['success']:
    print(result['data'])
```

## 搜索

> **4个API** | Base URL: 自动路由

| API方法                    | 请求   | 路径                                    | 说明            |
| ------------------------ | ---- | ------------------------------------- | ------------- |
| `search_user_by_phone()` | POST | `apis/user/searchUserByPhoenOrIncode` | 根据手机号或邀请码搜索用户 |
| `search_course()`        | GET  | `apis/user/searchUserWithCnt`         | 搜索课程          |
| `search_resource()`      | GET  | `apis/user/searchUser`                | 搜索资源          |
| `search_user()`          | GET  | `apis/user/searchUser`                | 搜索用户          |

### search\_user\_by\_phone()

**根据手机号或邀请码搜索用户**

- **请求方式**: `POST`
- **URL**: `https://useryd.chaoxing.com/apis/user/searchUserByPhoenOrIncode`
- **参数**:
  - `phone_or_code: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 根据手机号或邀请码搜索用户
result = api.search_user_by_phone("phone_or_code")
if result['success']:
    print(result['data'])
```

### search\_course()

**搜索课程**

- **请求方式**: `GET`
- **URL**: `https://learn.chaoxing.com/apis/user/searchUserWithCnt`
- **参数**:
  - `keyword: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 搜索课程
result = api.search_course("keyword")
if result['success']:
    print(result['data'])
```

### search\_resource()

**搜索资源**

- **请求方式**: `GET`
- **URL**: `https://learn.chaoxing.com/apis/user/searchUser`
- **参数**:
  - `keyword: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 搜索资源
result = api.search_resource("keyword")
if result['success']:
    print(result['data'])
```

### search\_user()

**搜索用户**

- **请求方式**: `GET`
- **URL**: `https://learn.chaoxing.com/apis/user/searchUser`
- **参数**:
  - `keyword: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 搜索用户
result = api.search_user("keyword")
if result['success']:
    print(result['data'])
```

## 用户信息

> **10个API** | Base URL: 自动路由

| API方法                    | 请求   | 路径                                    | 说明         |
| ------------------------ | ---- | ------------------------------------- | ---------- |
| `get_user_info()`        | GET  | `api/getuserinfo`                     | 获取用户信息     |
| `get_user_oper_log()`    | GET  | `apis/log/getUserOperLogSection.jspx` | 获取用户操作日志   |
| `get_user_detail()`      | GET  | `apis/user/getUser`                   | 获取用户详情     |
| `get_user_statistic()`   | GET  | `apis/statistic/getUserStatistic`     | 获取用户统计     |
| `get_user_followers()`   | GET  | `v2apis/friend/getFollowers`          | 获取用户粉丝     |
| `get_role_by_two_uid()`  | GET  | `apis/getRoleByTwoUid`                | 获取两个用户间的角色 |
| `get_extend_user_info()` | GET  | `api/extenduserinfo`                  | 获取扩展用户信息   |
| `get_user_count()`       | GET  | `api/apps/punch/user/userCount`       | 获取用户统计     |
| `get_user_statistic()`   | GET  | `apis/stat/getUserStatistic`          | 获取用户统计     |
| `update_auth_user()`     | POST | `apis/user/updateAuthUser2`           | 更新授权用户     |

### get\_user\_info()

**获取用户信息**

- **请求方式**: `GET`
- **URL**: `https://passport2.chaoxing.com/api/getuserinfo`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取用户信息
result = api.get_user_info()
if result['success']:
    print(result['data'])
```

### get\_user\_oper\_log()

**获取用户操作日志**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/apis/log/getUserOperLogSection.jspx`
- **参数**:
  - `key: str`
  - `cataid: str` = `100000002`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取用户操作日志
result = api.get_user_oper_log("key")
if result['success']:
    print(result['data'])
```

### get\_user\_detail()

**获取用户详情**

- **请求方式**: `GET`
- **URL**: `https://useryd.chaoxing.com/apis/user/getUser`
- **参数**:
  - `puid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取用户详情
result = api.get_user_detail("puid")
if result['success']:
    print(result['data'])
```

### get\_user\_statistic()

**获取用户统计**

- **请求方式**: `GET`
- **URL**: `https://statisticyd.chaoxing.com/apis/statistic/getUserStatistic`
- **参数**:
  - `puid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取用户统计
result = api.get_user_statistic("puid")
if result['success']:
    print(result['data'])
```

### get\_user\_followers()

**获取用户粉丝**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/v2apis/friend/getFollowers`
- **参数**:
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取用户粉丝
result = api.get_user_followers()
if result['success']:
    print(result['data'])
```

### get\_role\_by\_two\_uid()

**获取两个用户间的角色**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/apis/getRoleByTwoUid`
- **参数**:
  - `target_uid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取两个用户间的角色
result = api.get_role_by_two_uid("target_uid")
if result['success']:
    print(result['data'])
```

### get\_extend\_user\_info()

**获取扩展用户信息**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/extenduserinfo`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取扩展用户信息
result = api.get_extend_user_info()
if result['success']:
    print(result['data'])
```

### get\_user\_count()

**获取用户统计**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/api/apps/punch/user/userCount`
- **参数**:
  - `dept_id: int`
  - `month: str`
  - `group_id: int`
  - `page: int`
  - `datetime: str`
  - `sign: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取用户统计
result = api.get_user_count(
    "dept_id", "month", "group_id", "page", "datetime", "sign", "enc"
)
if result['success']:
    print(result['data'])
```

### get\_user\_statistic()

**获取用户统计**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/apis/stat/getUserStatistic`
- **参数**:
  - `puid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取用户统计
result = api.get_user_statistic("puid")
if result['success']:
    print(result['data'])
```

### update\_auth\_user()

**更新授权用户**

- **请求方式**: `POST`
- **URL**: `https://useryd.chaoxing.com/apis/user/updateAuthUser2`
- **参数**:
  - `auth_uid: str`
  - `name: str`
  - `role: int`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新授权用户
result = api.update_auth_user("auth_uid", "name", "role")
if result['success']:
    print(result['data'])
```

## 直播

> **5个API** | Base URL: 自动路由

| API方法                             | 请求  | 路径                                                 | 说明           |
| --------------------------------- | --- | -------------------------------------------------- | ------------ |
| `get_unfinished_classroom_live()` | GET | `apis/synclassroom/getUserUnfinishedClassroomLive` | 获取未完成课堂直播    |
| `check_whether_exist_living()`    | GET | `apis/live/whetherExistNoClassRoomLiving`          | 检查是否存在直播     |
| `get_all_living_by_chat()`        | GET | `liveAPI/allLivingByChatId`                        | 根据聊天ID获取所有直播 |
| `get_live_status()`               | GET | `api/live/status`                                  | 获取直播状态       |
| `get_live_authorize()`            | GET | `api/live/authorize`                               | 获取直播授权       |

### get\_unfinished\_classroom\_live()

**获取未完成课堂直播**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/apis/synclassroom/getUserUnfinishedClassroomLive`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取未完成课堂直播
result = api.get_unfinished_classroom_live()
if result['success']:
    print(result['data'])
```

### check\_whether\_exist\_living()

**检查是否存在直播**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/apis/live/whetherExistNoClassRoomLiving`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 检查是否存在直播
result = api.check_whether_exist_living()
if result['success']:
    print(result['data'])
```

### get\_all\_living\_by\_chat()

**根据聊天ID获取所有直播**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/liveAPI/allLivingByChatId`
- **参数**:
  - `chat_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 根据聊天ID获取所有直播
result = api.get_all_living_by_chat("chat_id")
if result['success']:
    print(result['data'])
```

### get\_live\_status()

**获取直播状态**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/api/live/status`
- **参数**:
  - `live_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取直播状态
result = api.get_live_status("live_id")
if result['success']:
    print(result['data'])
```

### get\_live\_authorize()

**获取直播授权**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/api/live/authorize`
- **参数**:
  - `live_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取直播授权
result = api.get_live_authorize("live_id")
if result['success']:
    print(result['data'])
```

## AI助手

> **6个API** | Base URL: 自动路由

| API方法                       | 请求   | 路径                                             | 说明       |
| --------------------------- | ---- | ---------------------------------------------- | -------- |
| `get_ai_assistant_switch()` | GET  | `RestfulAPI/get-ai-assistant-switch`           | 获取AI助手开关 |
| `get_ai_dialog_list()`      | GET  | `RestfulAPI/getAiAssistantDialogList`          | 获取AI对话列表 |
| `send_ai_message()`         | POST | `RestfulAPI/getAiAssistantChat`                | 发送AI对话消息 |
| `delete_ai_dialog()`        | POST | `RestfulAPI/delAiAssistantDialogList`          | 删除AI对话   |
| `get_ai_check()`            | GET  | `v1/api/doorChat/learnComp/check`              | 获取AI检查   |
| `get_ai_mirror_check()`     | GET  | `v1/api/doorChat/learnComp/mirrorCourse/check` | 获取AI镜像检查 |

### get\_ai\_assistant\_switch()

**获取AI助手开关**

- **请求方式**: `GET`
- **URL**: `https://appswh.chaoxing.com/RestfulAPI/get-ai-assistant-switch`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取AI助手开关
result = api.get_ai_assistant_switch()
if result['success']:
    print(result['data'])
```

### get\_ai\_dialog\_list()

**获取AI对话列表**

- **请求方式**: `GET`
- **URL**: `https://appswh.chaoxing.com/RestfulAPI/getAiAssistantDialogList`
- **参数**:
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取AI对话列表
result = api.get_ai_dialog_list()
if result['success']:
    print(result['data'])
```

### send\_ai\_message()

**发送AI对话消息**

- **请求方式**: `POST`
- **URL**: `https://appswh.chaoxing.com/RestfulAPI/getAiAssistantChat`
- **参数**:
  - `dialog_id: str`
  - `message: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 发送AI对话消息
result = api.send_ai_message("dialog_id", "message")
if result['success']:
    print(result['data'])
```

### delete\_ai\_dialog()

**删除AI对话**

- **请求方式**: `POST`
- **URL**: `https://appswh.chaoxing.com/RestfulAPI/delAiAssistantDialogList`
- **参数**:
  - `dialog_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除AI对话
result = api.delete_ai_dialog("dialog_id")
if result['success']:
    print(result['data'])
```

### get\_ai\_check()

**获取AI检查**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/v1/api/doorChat/learnComp/check`
- **参数**:
  - `unit_id: str`
  - `course_id: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取AI检查
result = api.get_ai_check("unit_id", cid, "enc")
if result['success']:
    print(result['data'])
```

### get\_ai\_mirror\_check()

**获取AI镜像检查**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/v1/api/doorChat/learnComp/mirrorCourse/check`
- **参数**:
  - `unit_id: str`
  - `mirror_course_id: str`
  - `enc: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取AI镜像检查
result = api.get_ai_mirror_check("unit_id", "mirror_course_id", "enc")
if result['success']:
    print(result['data'])
```

## 课程单元

> **5个API** | Base URL: 自动路由

| API方法                  | 请求   | 路径                        | 说明      |
| ---------------------- | ---- | ------------------------- | ------- |
| `sort_chapter()`       | POST | `phone/edit/sortchapter`  | 排序章节    |
| `get_course_units()`   | GET  | `course/phone/chapter`    | 获取课程单元  |
| `create_course_unit()` | POST | `courseunit/new-unit`     | 创建课程单元  |
| `rename_course_unit()` | POST | `courseunit/rename-units` | 重命名课程单元 |
| `delete_course_unit()` | POST | `courseunit/delete-unit`  | 删除课程单元  |

### sort\_chapter()

**排序章节**

- **请求方式**: `POST`
- **URL**: `https://mooc2-ans.chaoxing.com/phone/edit/sortchapter`
- **参数**:
  - `course_id: str`
  - `chapter_data: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 排序章节
result = api.sort_chapter(cid, "chapter_data")
if result['success']:
    print(result['data'])
```

### get\_course\_units()

**获取课程单元**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/course/phone/chapter`
- **参数**:
  - `courseid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程单元
result = api.get_course_units(cid)
if result['success']:
    print(result['data'])
```

### create\_course\_unit()

**创建课程单元**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/courseunit/new-unit`
- **参数**:
  - `courseid: str`
  - `name: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建课程单元
result = api.create_course_unit(cid, "name")
if result['success']:
    print(result['data'])
```

### rename\_course\_unit()

**重命名课程单元**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/courseunit/rename-units`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 重命名课程单元
result = api.rename_course_unit("params")
if result['success']:
    print(result['data'])
```

### delete\_course\_unit()

**删除课程单元**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/courseunit/delete-unit`
- **参数**:
  - `courseid: str`
  - `unitid: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 删除课程单元
result = api.delete_course_unit(cid, "unitid")
if result['success']:
    print(result['data'])
```

## 目录管理

> **6个API** | Base URL: 自动路由

| API方法                          | 请求   | 路径                                     | 说明       |
| ------------------------------ | ---- | -------------------------------------- | -------- |
| `get_course_discussions()`     | GET  | `bbsapi/getMobileCourseTopicList`      | 获取课程讨论   |
| `get_course_bulletin_format()` | GET  | `edit/coursebulletFormat`              | 获取课程公告格式 |
| `create_catalog()`             | POST | `mycourse/createCataLog`               | 创建目录     |
| `rename_catalog()`             | POST | `mycourse/cataLogReName`               | 重命名目录    |
| `update_coufid_list()`         | GET  | `mycourse/phone/updatecoufidlist`      | 更新课程单元列表 |
| `get_discuss_status()`         | GET  | `widget/apis/discuss/getDiscussStatus` | 获取讨论状态   |

### get\_course\_discussions()

**获取课程讨论**

- **请求方式**: `GET`
- **URL**: `https://mooc.chaoxing.com/bbsapi/getMobileCourseTopicList`
- **参数**:
  - `course_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程讨论
result = api.get_course_discussions(cid)
if result['success']:
    print(result['data'])
```

### get\_course\_bulletin\_format()

**获取课程公告格式**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/edit/coursebulletFormat`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取课程公告格式
result = api.get_course_bulletin_format()
if result['success']:
    print(result['data'])
```

### create\_catalog()

**创建目录**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/mycourse/createCataLog`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建目录
result = api.create_catalog("params")
if result['success']:
    print(result['data'])
```

### rename\_catalog()

**重命名目录**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/mycourse/cataLogReName`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 重命名目录
result = api.rename_catalog("params")
if result['success']:
    print(result['data'])
```

### update\_coufid\_list()

**更新课程单元列表**

- **请求方式**: `GET`
- **URL**: `https://mooc1-api.chaoxing.com/mycourse/phone/updatecoufidlist`
- **参数**:
  - `params: Dict`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 更新课程单元列表
result = api.update_coufid_list("params")
if result['success']:
    print(result['data'])
```

### get\_discuss\_status()

**获取讨论状态**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/widget/apis/discuss/getDiscussStatus`
- **参数**:
  - `class_id: str`
  - `active_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取讨论状态
result = api.get_discuss_status(clid, "active_id")
if result['success']:
    print(result['data'])
```

## BBS论坛

> **5个API** | Base URL: 自动路由

| API方法                       | 请求   | 路径                            | 说明        |
| --------------------------- | ---- | ----------------------------- | --------- |
| `add_class_discuss_reply()` | POST | `bbsapi/addClassDiscussReply` | 添加班级讨论回复  |
| `add_discuss()`             | POST | `bbsapi/addDiscuss`           | 添加讨论      |
| `get_bbs_topic_list()`      | GET  | `bbsapi/getTopicList`         | 获取BBS话题列表 |
| `get_bbs_topic_detail()`    | GET  | `bbsapi/getTopicDetail`       | 获取BBS话题详情 |
| `add_bbs_reply()`           | POST | `bbsapi/addReply`             | 添加BBS回复   |

### add\_class\_discuss\_reply()

**添加班级讨论回复**

- **请求方式**: `POST`
- **URL**: `https://mooc.chaoxing.com/bbsapi/addClassDiscussReply`
- **参数**:
  - `class_id: str`
  - `content: str`
  - `discuss_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加班级讨论回复
result = api.add_class_discuss_reply(clid, "content", "discuss_id")
if result['success']:
    print(result['data'])
```

### add\_discuss()

**添加讨论**

- **请求方式**: `POST`
- **URL**: `https://mooc.chaoxing.com/bbsapi/addDiscuss`
- **参数**:
  - `school_id: str`
  - `content: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加讨论
result = api.add_discuss("school_id", "content")
if result['success']:
    print(result['data'])
```

### get\_bbs\_topic\_list()

**获取BBS话题列表**

- **请求方式**: `GET`
- **URL**: `https://mooc.chaoxing.com/bbsapi/getTopicList`
- **参数**:
  - `course_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取BBS话题列表
result = api.get_bbs_topic_list(cid)
if result['success']:
    print(result['data'])
```

### get\_bbs\_topic\_detail()

**获取BBS话题详情**

- **请求方式**: `GET`
- **URL**: `https://mooc.chaoxing.com/bbsapi/getTopicDetail`
- **参数**:
  - `topic_id: str`
  - `page: int` = `1`
  - `page_size: int` = `20`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取BBS话题详情
result = api.get_bbs_topic_detail("topic_id")
if result['success']:
    print(result['data'])
```

### add\_bbs\_reply()

**添加BBS回复**

- **请求方式**: `POST`
- **URL**: `https://mooc.chaoxing.com/bbsapi/addReply`
- **参数**:
  - `topic_id: str`
  - `content: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 添加BBS回复
result = api.add_bbs_reply("topic_id", "content")
if result['success']:
    print(result['data'])
```

## 群公告

> **2个API** | Base URL: 自动路由

| API方法                 | 请求  | 路径                                    | 说明      |
| --------------------- | --- | ------------------------------------- | ------- |
| `get_group_notice()`  | GET | `apis/groupnotice/getNewLastAnnounce` | 获取群最新公告 |
| `pull_group_notice()` | GET | `apis/groupnotice/pullLastAnnounce`   | 拉取群公告   |

### get\_group\_notice()

**获取群最新公告**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/apis/groupnotice/getNewLastAnnounce`
- **参数**:
  - `group_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取群最新公告
result = api.get_group_notice("group_id")
if result['success']:
    print(result['data'])
```

### pull\_group\_notice()

**拉取群公告**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/apis/groupnotice/pullLastAnnounce`
- **参数**:
  - `group_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 拉取群公告
result = api.pull_group_notice("group_id")
if result['success']:
    print(result['data'])
```

## 部门IM

> **4个API** | Base URL: 自动路由

| API方法                              | 请求   | 路径                                    | 说明        |
| ---------------------------------- | ---- | ------------------------------------- | --------- |
| `get_dept_info()`                  | GET  | `apis/dept/getDeptInfo`               | 获取部门信息    |
| `create_custom_dept_chat_groups()` | POST | `apis/dept/creatCustomDeptChatGroups` | 创建自定义部门群聊 |
| `create_unit_dept_chat()`          | POST | `apis/dept/creatUnitDeptChatGroups`   | 创建单位部门群聊  |
| `create_custom_dept_chat()`        | POST | `apis/dept/creatCustomDeptChatGroups` | 创建自定义部门群聊 |

### get\_dept\_info()

**获取部门信息**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/apis/dept/getDeptInfo`
- **参数**:
  - `dept_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取部门信息
result = api.get_dept_info("dept_id")
if result['success']:
    print(result['data'])
```

### create\_custom\_dept\_chat\_groups()

**创建自定义部门群聊**

- **请求方式**: `POST`
- **URL**: `https://im.chaoxing.com/apis/dept/creatCustomDeptChatGroups`
- **参数**:
  - `dept_name: str`
  - `user_ids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建自定义部门群聊
result = api.create_custom_dept_chat_groups("dept_name", "user_ids")
if result['success']:
    print(result['data'])
```

### create\_unit\_dept\_chat()

**创建单位部门群聊**

- **请求方式**: `POST`
- **URL**: `https://im.chaoxing.com/apis/dept/creatUnitDeptChatGroups`
- **参数**:
  - `unit_id: str`
  - `dept_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建单位部门群聊
result = api.create_unit_dept_chat("unit_id", "dept_id")
if result['success']:
    print(result['data'])
```

### create\_custom\_dept\_chat()

**创建自定义部门群聊**

- **请求方式**: `POST`
- **URL**: `https://im.chaoxing.com/apis/dept/creatCustomDeptChatGroups`
- **参数**:
  - `dept_name: str`
  - `user_ids: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建自定义部门群聊
result = api.create_custom_dept_chat("dept_name", "user_ids")
if result['success']:
    print(result['data'])
```

## 机器人

> **1个API** | Base URL: 自动路由

| API方法              | 请求  | 路径                         | 说明      |
| ------------------ | --- | -------------------------- | ------- |
| `get_robot_list()` | GET | `v1/api/robotQA/robotList` | 获取机器人列表 |

### get\_robot\_list()

**获取机器人列表**

- **请求方式**: `GET`
- **URL**: `https://im.chaoxing.com/v1/api/robotQA/robotList`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取机器人列表
result = api.get_robot_list()
if result['success']:
    print(result['data'])
```

## 群聊检查

> **3个API** | Base URL: 自动路由

| API方法                       | 请求   | 路径                                                      | 说明         |
| --------------------------- | ---- | ------------------------------------------------------- | ---------- |
| `check_clazz_chat()`        | GET  | `teachingClassPhoneManage/phone/check-clazz-chat`       | 检查班级群聊     |
| `create_clazz_chat()`       | POST | `teachingClassPhoneManage/phone/create-clazz-chat`      | 创建班级群聊     |
| `check_clazz_name_exists()` | POST | `teachingClassPhoneManage/phone/checkClazzNameExist...` | 检查班级名称是否存在 |

### check\_clazz\_chat()

**检查班级群聊**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/check-clazz-chat`
- **参数**:
  - `course_id: str`
  - `class_id: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 检查班级群聊
result = api.check_clazz_chat(cid, clid)
if result['success']:
    print(result['data'])
```

### create\_clazz\_chat()

**创建班级群聊**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/create-clazz-chat`
- **参数**:
  - `course_id: str`
  - `class_id: str`
  - `chat_name: str`
  - `cpi: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 创建班级群聊
result = api.create_clazz_chat(cid, clid, "chat_name", "cpi")
if result['success']:
    print(result['data'])
```

### check\_clazz\_name\_exists()

**检查班级名称是否存在**

- **请求方式**: `POST`
- **URL**: `https://mobilelearn.chaoxing.com/teachingClassPhoneManage/phone/checkClazzNameExists`
- **参数**:
  - `course_id: str`
  - `class_name: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 检查班级名称是否存在
result = api.check_clazz_name_exists(cid, "class_name")
if result['success']:
    print(result['data'])
```

## 工具

> **5个API** | Base URL: 自动路由

| API方法                        | 请求   | 路径                                 | 说明       |
| ---------------------------- | ---- | ---------------------------------- | -------- |
| `calc_enc()`                 | GET  | `?`                                | 计算enc签名  |
| `get_time_tip()`             | GET  | `v1/front/mobileLearnComp/timeTip` | 获取时间提示   |
| `get_timestamp()`            | GET  | `api/v1/recommend/timestamp`       | 获取时间戳    |
| `get_screen_shared_status()` | GET  | `?`                                | 获取屏幕共享状态 |
| `record_dev_number()`        | POST | `api/recordDevNumber`              | 记录设备号    |

### calc\_enc()

**计算enc签名**

- **请求方式**: `GET`
- **URL**: `?/?`
- **参数**:
  - `course_id: str`
  - `is_student: bool` = `True`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 计算enc签名
result = api.calc_enc(cid)
if result['success']:
    print(result['data'])
```

### get\_time\_tip()

**获取时间提示**

- **请求方式**: `GET`
- **URL**: `https://mobilelearn.chaoxing.com/v1/front/mobileLearnComp/timeTip`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取时间提示
result = api.get_time_tip()
if result['success']:
    print(result['data'])
```

### get\_timestamp()

**获取时间戳**

- **请求方式**: `GET`
- **URL**: `https://pan-yz.chaoxing.com/api/v1/recommend/timestamp`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取时间戳
result = api.get_timestamp()
if result['success']:
    print(result['data'])
```

### get\_screen\_shared\_status()

**获取屏幕共享状态**

- **请求方式**: `GET`
- **URL**: `?/?`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 获取屏幕共享状态
result = api.get_screen_shared_status()
if result['success']:
    print(result['data'])
```

### record\_dev\_number()

**记录设备号**

- **请求方式**: `POST`
- **URL**: `https://mooc1-api.chaoxing.com/api/recordDevNumber`
- **参数**:
  - `dev_number: str`
- **返回**: `dict` (统一格式)

**示例**:

```python
# 记录设备号
result = api.record_dev_number("dev_number")
if result['success']:
    print(result['data'])
```

***

## 其他

> **156个API**

| API方法                          | 请求   | 路径                                                   | 说明         |
| ------------------------------ | ---- | ---------------------------------------------------- | ---------- |
| `get_cpi()`                    | GET  | `?`                                                  | 获取课程CPI    |
| `get_wrong_collection()`       | GET  | `wrong-collection/type`                              | 获取错题集类型    |
| `get_job_unfinished()`         | GET  | `api/phone/jobunfinishedList`                        | 获取未完成作业    |
| `get_course_messages()`        | GET  | `courseapi/msg-list`                                 | 获取课程消息     |
| `delete_message()`             | GET  | `api/phone/deleteOneMsg`                             | 删除消息       |
| `get_task_count()`             | GET  | `ppt/activeAPI/classTaskCount`                       | 获取任务计数     |
| `get_task_sign()`              | GET  | `newsign/gotasksign`                                 | 任务签到入口     |
| `exam_pre()`                   | GET  | `testPaper/preAddQuestion`                           | 考试预添加      |
| `get_exam_standard()`          | GET  | `exam/test/isPassFinishStandard`                     | 获取考试通过标准   |
| `vote_page()`                  | GET  | `widget/quickvote/goQVote`                           | 投票页面       |
| `submit_score()`               | POST | `v2/apis/score/stuSubmitAnswer`                      | 提交评教       |
| `get_teacher_notice()`         | GET  | `mooc-ans/teachingClassPhoneManage/phone/getTeacher` | 获取教师通知     |
| `get_course_status()`          | GET  | `ppt/beginsAPI/isupCrouse`                           | 获取课程状态     |
| `get_monitor_version()`        | GET  | `api/monitor-version`                                | 监控版本       |
| `get_app_config()`             | GET  | `pwd/getpwdforapp`                                   | APP配置      |
| `get_invite_code()`            | GET  | `?`                                                  | 获取邀请码      |
| `get_upload_token()`           | GET  | `api/token/uservalid`                                | 获取上传Token  |
| `get_school_types()`           | GET  | `org/allcity`                                        | 学校类型       |
| `get_customer_service()`       | GET  | `v5/toCustomer`                                      | 客服         |
| `get_teacher_active_list()`    | GET  | `ppt/taskAPI/getTeacherActiveListV2`                 | 获取教师活动列表V2 |
| `get_study_info()`             | GET  | `widget/userStudyInfo/studyInfo`                     | 获取学习信息     |
| `get_task_answer_status()`     | GET  | `ppt/taskAPI/getTaskStatus`                          | 获取任务答题状态   |
| `get_integral_detail()`        | GET  | `integral/getIntegraldetail`                         | 获取积分详情     |
| `get_course_role()`            | GET  | `courseapi/courseRole`                               | 获取课程角色     |
| `get_active_library_count()`   | GET  | `ppt/taskAPI/getActiveLibraryCount`                  | 获取活动库计数    |
| `get_active_library_data()`    | GET  | `ppt/taskAPI/asyncActiveLibdata`                     | 获取活动库数据    |
| `get_active_page()`            | GET  | `ppt/taskAPI/asyncActivePage`                        | 获取活动页面     |
| `get_micro_course_node_info()` | GET  | `course/phone/micro-course-node-info`                | 获取微课节点信息   |
| `get_course_authority()`       | GET  | `course/phone/get-course-setting`                    | 获取课程权限     |
| `get_user_avatar()`            | GET  | `api/getuserheadimage`                               | 获取用户头像     |

***

## 错误处理

### 常见错误

| 错误类型    | 说明       | 处理方式                     |
| ------- | -------- | ------------------------ |
| `404`   | API路径不存在 | 检查base URL和路径是否正确        |
| `500`   | 服务端错误    | 检查参数完整性(cpi/enc/classId) |
| `ERR`   | 网络/代码错误  | 检查网络连接和参数格式              |
| `False` | 请求失败     | 查看`error`字段详细信息          |

### 错误处理示例

```python
result = api.get_course_chapters(course_id)
if result['success']:
    # 处理成功
    chapters = result['data']
else:
    # 处理失败
    error_msg = result.get('error', '未知错误')
    status = result.get('status', 0)
    if status == 404:
        print(f"API不存在: {error_msg}")
    elif status == 500:
        print(f"服务端错误: {error_msg}")
    else:
        print(f"其他错误: {error_msg}")
```

***

## 高级用法

### 批量操作

```python
# 批量获取课程章节
courses = api.get_courses()
for c in courses:
    cid = c['courseId']
    chapters = api.get_course_chapters(cid)
    if chapters['success']:
        print(f"{c['name']}: {len(chapters['data'])}章")
    time.sleep(1)  # 避免请求过快
```

### 自定义请求头

```python
# 添加自定义headers
api.session.headers.update({
    'User-Agent': 'Your Custom UA',
    'X-Custom-Header': 'value'
})
```

### 使用代理

```python
api.session.proxies = {
    'http': 'http://127.0.0.1:8080',
    'https': 'http://127.0.0.1:8080'
}
```

***

## 版本历史

| 版本  | 成功API | 成功率   | 关键修复                 |
| --- | ----- | ----- | -------------------- |
| v1  | 139   | 27.3% | 基础API                |
| v23 | 208   | 40.9% | classSpace→cv-p (+8) |
| v24 | 244   | 47.9% | 圈子/话题→groupyd (+36)  |
| v25 | 246   | 48.3% | 标签/待办→todo (+2)      |
| v26 | 252   | 49.5% | 笔记→noteyd (+6)       |
| v27 | 262   | 51.5% | 云盘→pan-yz (+10)      |

***

## 免责声明

本文档仅用于教育研究目的。请遵守学习通平台的使用条款，不得用于任何违法或侵犯他人权益的行为。
