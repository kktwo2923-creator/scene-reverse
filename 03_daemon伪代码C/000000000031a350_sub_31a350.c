// sub_31a350 at 0x31a350, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31a350()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31a53c:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            x2 = stack_18;
            continue;
        }
    }
label_31a3e4:
    w0 = *(uint64_t*)0x6e65b0;
    if (((w0 >> 0) & 1) == 0) {
        x0 += 0xe30;
        while (true) {
            __asm("ldaxr x1, [x0]");
            x1 += x2;
            __asm("stlxr w27, x1, [x0]");
            if (x27 == 0) break;
        }
    } else {
        x0 += 0xe30;
        __asm("ldaddal x2, x1, [x0]");
        x1 += x2;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    while (true) {
label_31a368:
        __asm("ubfx x3, x1, #0x0, #0x8");
        x4 = *(void*)(x0);
        __asm("lsr x5, x4, #0x3d");
        __asm("ubfx x5, x5, #0x0, #0x8");
        if (w5 != w3) {
            goto label_31a528;
        }
    }
label_31a3c0:
    x5 = x2 & -0x2000000000000000;
    x4 &= 0x1fffffffffffffff;
    x4 = x5 | x4;
    x5 = x2 - x4;
    __asm("csel x2, x5, xzr, ge");
    if (x2 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (w3 != 1) {
            x4 = x1 - 2;
            __asm("ubfx x4, x4, #0x0, #0x8");
            if (w4 > 1 /* unsigned */) {
                if (w3 != 4) {
                    sub_365130("", 0x33);
label_31a528:
                    sub_365130("", 0x3e);
                    goto label_31a53c;
                } else {
                    w0 = *(uint64_t*)0x6e65b0;
                    if (((w0 >> 0) & 1) == 0) {
                        x0 += 0xbf8;
                        while (true) {
                            __asm("ldaxr x1, [x0]");
                            x1 += x2;
                            __asm("stlxr w27, x1, [x0]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x0 += 0xbf8;
                        __asm("ldaddal x2, x1, [x0]");
                        x1 += x2;
                    }
                    w0 = *(uint64_t*)0x6e65b0;
                    if (((w0 >> 0) & 1) == 0) {
                        x0 += 0xe30;
                        while (true) {
                            __asm("ldaxr x1, [x0]");
                            x1 += x2;
                            __asm("stlxr w27, x1, [x0]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x0 += 0xe30;
                        __asm("ldaddal x2, x1, [x0]");
                        x1 += x2;
                    }
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
                w0 = *(uint64_t*)0x6e65b0;
                if (((w0 >> 0) & 1) == 0) {
                    x0 += 0xe20;
                    while (true) {
                        __asm("ldaxr x1, [x0]");
                        x1 += x2;
                        __asm("stlxr w27, x1, [x0]");
                        if (x27 == 0) break;
                    }
                } else {
                    x0 += 0xe20;
                    __asm("ldaddal x2, x1, [x0]");
                    x1 += x2;
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        } else {
            goto label_31a3e4;
        }
    }
    w5 = *(uint64_t*)0x6e65b0;
    if (((w5 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x27, [x0]");
            if (x27 != x4) {
                break;
            } else {
                __asm("stlxr w27, xzr, [x0]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x5, eq");
    } else {
        x27 = x4;
        __asm("casal x27, xzr, [x0]");
        __asm("cset x5, eq");
    }
    if (((w5 >> 0) & 1) == 0) {
        goto label_31a368;
    }
    goto label_31a3c0;
}

