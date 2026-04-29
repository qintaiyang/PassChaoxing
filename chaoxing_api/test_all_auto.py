"""学习通API完整测试 - v13 (自动发现并测试所有API)"""
from client_production import ChaoxingAPI
import inspect, time

def test_all_apis():
    api = ChaoxingAPI()
    print("="*70)
    print("学习通API完整测试 - v13.0 (自动发现所有API)")
    print("="*70)

    # 登录
    print("\n【登录】")
    if not api.login('your_phone', 'your_password'):
        print("❌ 登录失败"); return
    print(f"✅ {api.name} (UID: {api.uid}, PUID: {api.puid})")

    # 获取课程
    print("\n【获取课程】")
    courses = api.get_courses()
    if not courses: print("❌ 无课程"); return
    print(f"✅ {len(courses)}个课程")
    c = courses[0]
    cid, clid, cpi = c['courseId'], c['classId'], c['cpi']
    print(f"   测试: {c['name']} (CID={cid}, CLID={clid}, CPI={cpi})")

    # 自动发现所有公开方法
    all_methods = []
    for name, method in inspect.getmembers(api, predicate=inspect.ismethod):
        if not name.startswith('_') and name not in ['login', 'logout', 'get_courses', 'get_cpi']:
            all_methods.append((name, method))

    print(f"\n发现 {len(all_methods)} 个API方法")
    print(f"开始测试...\n")

    s = 0
    results = []
    batch = 1
    for i, (name, method) in enumerate(all_methods, 1):
        try:
            # 根据方法参数构建调用参数
            sig = inspect.signature(method)
            params = {}
            for pname, param in sig.parameters.items():
                if pname == 'self':
                    continue
                if pname in ['course_id', 'cid'] and 'cid' in dir():
                    params[pname] = cid
                elif pname in ['class_id', 'clid'] and 'clid' in dir():
                    params[pname] = clid
                elif pname in ['cpi'] and 'cpi' in dir():
                    params[pname] = cpi
                elif pname == 'courseId' and 'cid' in dir():
                    params[pname] = cid
                elif pname == 'classId' and 'clid' in dir():
                    params[pname] = clid
                elif pname == 'puid':
                    params[pname] = api.puid
                elif pname == 'uid':
                    params[pname] = api.puid
                elif pname == 'page':
                    params[pname] = 1
                elif pname == 'page_size':
                    params[pname] = 20
                elif param.default != inspect.Parameter.empty:
                    params[pname] = param.default
                else:
                    params[pname] = ''

            r = method(**params)
            ok = r.get('success', False)
            if ok: s += 1
            info = ""
            if ok:
                d = r.get('data')
                if isinstance(d, list): info = f"[{len(d)}条]"
                elif isinstance(d, dict): info = f"[{len(d)}keys]"
            icon = "✅" if ok else "❌"
            err = f" - {r.get('error','')[:30]}" if not ok else ""
            print(f"{i:3d}. {icon} {name:<30} [{r['status']}]{info}{err}")
            results.append({'name': name, 'ok': ok})
        except Exception as e:
            err_msg = str(e)[:40]
            print(f"{i:3d}. ❌ {name:<30} [ERR] - {err_msg}")
            results.append({'name': name, 'ok': False})

        # 每100个输出进度
        if i % 100 == 0:
            print(f"\n--- 已测试 {i}/{len(all_methods)} ---")

    # 统计
    print(f"\n{'='*70}")
    print(f"结果: {s}/{len(all_methods)} 成功 ({s/len(all_methods)*100:.1f}%)")
    print(f"{'='*70}")

    ok_list = [r['name'] for r in results if r['ok']]
    fail_list = [r['name'] for r in results if not r['ok']]

    if ok_list:
        print(f"\n✅ 成功 ({len(ok_list)}):")
        for n in ok_list[:30]: print(f"  • {n}")
        if len(ok_list) > 30: print(f"  ... 及其他{len(ok_list)-30}个")

    if fail_list:
        print(f"\n❌ 失败 ({len(fail_list)}):")
        for n in fail_list[:50]: print(f"  • {n}")
        if len(fail_list) > 50: print(f"  ... 及其他{len(fail_list)-50}个")

    return s, len(all_methods), fail_list

if __name__ == '__main__':
    s, t, fails = test_all_apis()
    print(f"\n测试完成: {s}/{t}")
    if fails:
        print(f"\n⚠️ 需要修复的API ({len(fails)}):")
        for n in fails:
            print(f"  • {n}")