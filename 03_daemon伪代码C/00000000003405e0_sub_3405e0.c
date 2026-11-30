// sub_3405e0 at 0x3405e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3405e0()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    if (x0 == 0) {
label_340608:
        x1 = *(uint64_t*)0x6be5e8;
        if (x1 == 0) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 += 0x5a0;
            sub_30b8d0();
            x0 = sub_345240(xzr);
            stack_38 = x0;
            if (x0 != 0) {
                x1 += 0x698;
                w2 = *(uint64_t*)0x6be698;
                __asm("ubfx x2, x2, #0x0, #0x8");
                if (w2 != 0) {
                    *(void*)(x1) = wzr;
                    x0 += 0x6a0;
                    sub_30b390();
                }
            }
            x0 += 0x5a0;
            sub_30bda0();
            x0 = stack_38;
            if (x0 == 0) {
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x1 = *(void*)(x28 + 0x30);
                w1 = *(void*)(x1 + 0x11a);
                if (((w1 >> 0) & 1) == 0) {
                    w1 = *(uint64_t*)0x6e55b0;
                    if (((w1 >> 0) & 1) == 0) {
                        x1 = -1;
                        x2 += 0x5e4;
                        while (true) {
                            __asm("ldaxr w3, [x2]");
                            x3 += x1;
                            __asm("stlxr w27, w3, [x2]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x1 = -1;
                        x2 += 0x5e4;
                        __asm("ldaddal w1, w3, [x2]");
                        x3 += x1;
                    }
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    } else {
        sub_344330(x0);
        if (((w4 >> 0) & 1) != 0) {
            sub_344550(x0, x1, x2, w3, xzr);
            x5 = *(void*)(x28 + 0x30);
            w5 = *(void*)(x5 + 0x11a);
            if (((w5 >> 0) & 1) == 0) {
                w3 = *(uint64_t*)0x6e55b0;
                if (((w3 >> 0) & 1) == 0) {
                    x3 = -1;
                    x4 += 0x5e4;
                    while (true) {
                        __asm("ldaxr w5, [x4]");
                        x5 += x3;
                        __asm("stlxr w27, w5, [x4]");
                        if (x27 == 0) break;
                    }
                } else {
                    x3 = -1;
                    x4 += 0x5e4;
                    __asm("ldaddal w3, w5, [x4]");
                    x5 += x3;
                }
            }
            w2 = stack_34;
            sub_338e20(stack_40, x2 | 0x1000);
            x0 = stack_58;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            goto label_340608;
        }
    }
}

