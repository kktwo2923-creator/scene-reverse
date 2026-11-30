// sub_319d10 at 0x319d10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_319d10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_319df4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = 1;
        while (true) {
            __asm("ldaxr w27, [x0]");
            if (w27 != wzr) {
                break;
            } else {
                __asm("stlxr w27, w2, [x0]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x3, eq");
    } else {
        x2 = 1;
        w27 = wzr;
        __asm("casal w27, w2, [x0]");
        __asm("cset x3, eq");
    }
    if (((w3 >> 0) & 1) == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w2 = *(void*)(x0 + 6);
        if (((w2 >> 0) & 1) != 0) {
label_319de0:
            sub_365130("", 0x18);
            goto label_319df4;
        } else {
            sub_319e10(x0);
            w2 = *(uint64_t*)0x6e55b0;
            if (((w2 >> 0) & 1) == 0) {
                x2 = stack_28;
                while (true) {
                    __asm("ldaxr w3, [x2]");
                    __asm("stlxr w27, wzr, [x2]");
                    if (x27 == 0) break;
                }
            } else {
                x2 = stack_28;
                __asm("swpal wzr, w3, [x2]");
            }
            if (w3 != 1) {
                sub_365130("", 13);
                goto label_319de0;
            } else {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

