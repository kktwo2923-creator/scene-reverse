// sub_3652d0 at 0x3652d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3652d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_365488:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x1 += 0x5f4;
    w2 = *(uint64_t*)0x6be5f4;
    if (w2 != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w2 = *(uint64_t*)0x6e65b0;
        if (((w2 >> 0) & 1) == 0) {
            x2 = 1;
            while (true) {
                __asm("ldaxr w27, [x1]");
                if (w27 != wzr) {
                    break;
                } else {
                    __asm("stlxr w27, w2, [x1]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x3, eq");
        } else {
            x2 = 1;
            w27 = wzr;
            __asm("casal w27, w2, [x1]");
            __asm("cset x3, eq");
        }
        if (((w3 >> 0) & 1) != 0) {
            x1 = *(void*)(x28 + 0x30);
            x2 = *(void*)(x1 + 0x108);
            x2 += 1;
            x1 = *(void*)(x28 + 0x30);
            x0 += 0x5a0;
            sub_30b8d0(x0, x1, w2);
            x0 = sub_345400(xzr);
            if (x0 != 0) {
                stack_20 = x0;
                x0 += 0x5a0;
                sub_30bda0();
                sub_33be00(stack_20, 1, xzr);
                x1 = stack_18;
                x2 = *(void*)(x1 + 0x108);
                x3 = x2 - 1;
                *(void*)(x1 + 0x108) = w3;
                if (w2 == 1) {
                    w0 = *(void*)(x28 + 0xb1);
                    if (((w0 >> 0) & 1) != 0) {
                        x0 = -0x522;
                        *(void*)(x28 + 16) = x0;
                    }
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                w2 = *(uint64_t*)0x6e65b0;
                if (((w2 >> 0) & 1) == 0) {
                    x2 = -1;
                    x3 += 0x5f4;
                    while (true) {
                        __asm("ldaxr w4, [x3]");
                        x4 += x2;
                        __asm("stlxr w27, w4, [x3]");
                        if (x27 == 0) break;
                    }
                } else {
                    x2 = -1;
                    x3 += 0x5f4;
                    __asm("ldaddal w2, w4, [x3]");
                    x4 += x2;
                }
                if (((w4 >> 31) & 1) != 0) {
                    sub_365130("", 0x1a);
                    goto label_365488;
                } else {
                    x0 += 0x5a0;
                    sub_30bda0();
                    x1 = stack_18;
                    x2 = *(void*)(x1 + 0x108);
                    x3 = x2 - 1;
                    *(void*)(x1 + 0x108) = w3;
                    if (w2 == 1) {
                        w0 = *(void*)(x28 + 0xb1);
                        if (((w0 >> 0) & 1) != 0) {
                            x0 = -0x522;
                            *(void*)(x28 + 16) = x0;
                        }
                    }
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        } else {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

