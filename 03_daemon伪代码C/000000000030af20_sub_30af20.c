// sub_30af20 at 0x30af20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30af20()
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
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    stack_30 = x1;
    x2 = *(void*)(x1 + 8);
    x2 += 1;
    *(void*)(x1 + 8) = x2;
    x2 &= 0xffffff;
    sub_3534d0(x1, x2);
    x2 = stack_28;
    x3 = stack_30;
    while (true) {
label_30af68:
        x1 = *(void*)(x2);
        *(void*)(x3) = x1;
        w4 = *(uint64_t*)0x6e55b0;
        if (((w4 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr x27, [x2]");
                if (x27 != x1) {
                    break;
                } else {
                    __asm("stlxr w27, x0, [x2]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x4, eq");
        } else {
            x27 = x1;
            __asm("casal x27, x0, [x2]");
            __asm("cset x4, eq");
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    if (((w4 >> 0) & 1) == 0) {
        goto label_30af68;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

