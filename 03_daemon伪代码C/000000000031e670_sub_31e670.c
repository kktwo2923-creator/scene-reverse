// sub_31e670 at 0x31e670, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31e670()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x27 = *(void*)(x1);
    x2 = x1 + 0x818;
    x3 = *(void*)(x2);
    if (x3 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_48 = x0;
        stack_30 = x2;
        while (true) {
            stack_20 = x3;
            x27 = *(void*)(x3);
            x2 = x3 + 0x18;
            x2 = *(void*)(x2);
            x0 = sub_31e780(x0, x3, x2);
            if (x0 != 0) {
                goto label_31e754;
            } else {
                x0 = stack_28;
                if (x0 == 0) {
                    break;
                } else {
                    w2 = *(uint64_t*)0x6e55b0;
                    if (((w2 >> 0) & 1) == 0) {
                        x2 = stack_20;
                        x3 = stack_30;
                        while (true) {
                            __asm("ldaxr x27, [x3]");
                            if (x27 != x2) {
                                break;
                            } else {
                                __asm("stlxr w27, x0, [x3]");
                                if (x27 == 0) break;
                                continue;
                            }
                            break;
                        }
                        __asm("cset x4, eq");
                    } else {
                        x2 = stack_20;
                        x3 = stack_30;
                        x27 = x2;
                        __asm("casal x27, x0, [x3]");
                        __asm("cset x4, eq");
                    }
                    if (((w4 >> 0) & 1) != 0) {
                        x2 += 16;
                        x4 = 1;
                        *(void*)(x2) = w4;
                    }
                    x0 = stack_48;
                    x3 = stack_28;
                    continue;
                }
            }
        }
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_31e754:
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

