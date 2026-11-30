// sub_323b40 at 0x323b40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_323b40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_323c0c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_323b60:
    x27 = *(void*)(x1);
    x2 = x1 + 0x58;
    w3 = *(void*)(x2);
    w4 = *(void*)(x0);
    x5 = x4 - 2;
    if (w3 != w5) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = x4 - 1;
        w4 = *(uint64_t*)0x6e55b0;
        if (((w4 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr w27, [x2]");
                if (w27 != w5) {
                    break;
                } else {
                    __asm("stlxr w27, w3, [x2]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x4, eq");
        } else {
            __asm("sxtw x27, w5");
            __asm("casal w27, w3, [x2]");
            __asm("cset x4, eq");
        }
        if (((w4 >> 0) & 1) == 0) {
            x0 = xzr;
            x1 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 = x1;
            x1 = 1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0 + 4);
    if (((w2 >> 0) & 1) == 0) {
        sub_365130("", 0x1a);
        goto label_323c0c;
    }
    goto label_323b60;
}

