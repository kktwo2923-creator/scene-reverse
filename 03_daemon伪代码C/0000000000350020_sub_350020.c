// sub_350020 at 0x350020, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_350020()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3500f8:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_350078:
    w1 = *(uint64_t*)0x64ff34;
    if (((w1 >> 4) & 1) != 0) {
        stack_20 = x0;
        x0 += 0xf20;
        x0 = sub_35d100();
        x1 = x0;
        x0 = stack_20;
    } else {
        x1 += 0x3d8;
    }
    x0 = *(void*)(x0 + 0x138);
    x2 = -0x188;
    *(uint64_t*)0x6e6a90 = w2;
    x2 = 0x18000000188;
    x27 += 0xa94;
    *(uint64_t*)0x6e6a94 = x2;
    x0 = x1 - x0;
    *(uint64_t*)0x6e6a9c = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 += 0xa90;
    x0 += 0xe0;
    while (true) {
        if (x0 == 0) {
            goto label_350070;
        } else {
            x3 = *(void*)(x0 + 0xf0);
            if (x2 < x3 /* unsigned */) {
label_35004c:
                x0 = *(void*)(x0 + 0x248);
                continue;
            } else {
                x3 = *(void*)(x0 + 0xf8);
                if (x2 >= x3 /* unsigned */) {
                    goto label_35004c;
                } else {
                    goto label_35006c;
                }
                break;
            }
            break;
        }
        break;
    }
label_350074:
    if (x0 == 0) {
        sub_365130("ernal error: invalid method index清理 160MHz 热点并恢复系统状态...\n传输中断: %w(已下载的文件会保留)context: internal error: missing cancel error...", 0x2b);
        goto label_3500f8;
    }
    goto label_350078;
label_35006c:
    goto label_350074;
label_350070:
    x0 = xzr;
    goto label_350074;
}

