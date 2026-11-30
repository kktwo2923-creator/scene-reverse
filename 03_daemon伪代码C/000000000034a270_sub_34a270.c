// sub_34a270 at 0x34a270, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34a270()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34a4e0:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            x2 = stack_18;
            continue;
        }
    }
label_34a3e8:
    w1 = stack_60;
    if (((w1 >> 0) & 1) != 0) {
        x2 = stack_40;
        while (true) {
            w3 = *(void*)(x2);
            if (w3 == 0) {
                break;
            } else {
                x4 = x3 - 1;
                w5 = *(uint64_t*)0x6e65b0;
                if (((w5 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr w27, [x2]");
                        if (w27 != w3) {
                            break;
                        } else {
                            __asm("stlxr w27, w4, [x2]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x5, eq");
                } else {
                    __asm("sxtw x27, w3");
                    __asm("casal w27, w4, [x2]");
                    __asm("cset x5, eq");
                }
                if (((w5 >> 0) & 1) != 0) break;
                continue;
            }
            break;
        }
        if (w3 != 0) {
            x2 = 1;
            *(void*)(x0 + 0x38) = w2;
        }
    }
    x2 = stack_68;
    sub_349e30(x0, x2 + 5);
    x2 = stack_28;
    w2 = *(void*)(x2 + 0x38);
    if (w2 == 1) {
        x1 = *(void*)(x28 + 0x30);
        x2 = *(void*)(x1 + 0x108);
        if (w2 == 0) {
            x1 = *(void*)(x1);
            if (x28 != x1) {
                x0 += 0xd0;
                sub_369970();
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x3 = x0;
    __asm("lsr x4, x0, #0x3");
    x5 = 0x5197f7d73404147;
    __asm("umulh x5, x4, x5");
    x6 = x4 - x5;
    x5 += ((uint64_t)x6 >> 1);
    __asm("lsr x5, x5, #0x7");
    x6 = 0xfb;
    x4 = x6 * x5;
    x5 += 0xfe0;
    x0 = x5 + (x4 << 7);
    w4 = *(uint64_t*)0x6e65b0;
    if (((w4 >> 0) & 1) == 0) {
        x4 = 1;
        while (true) {
            __asm("ldaxr w5, [x3]");
            x5 += x4;
            __asm("stlxr w27, w5, [x3]");
            if (x27 == 0) break;
        }
    } else {
        x4 = 1;
        __asm("ldaddal w4, w5, [x3]");
        x5 += x4;
    }
    x4 = x0 + 16;
    w5 = *(void*)(x4);
    if (w5 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        sub_30b8d0(x0, w1, x2, x3, x4);
        x1 = stack_30;
        w2 = *(void*)(x1);
        if (w2 == 0) {
            sub_30bda0(stack_38);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 = sub_34a920(stack_38, stack_40);
            stack_28 = x0;
            stack_20 = x1;
            stack_18 = x2;
            if (x0 != 0) {
                w3 = *(uint64_t*)0x6e65b0;
                if (((w3 >> 0) & 1) == 0) {
                    x3 = -1;
                    x4 = stack_30;
                    while (true) {
                        __asm("ldaxr w5, [x4]");
                        x5 += x3;
                        __asm("stlxr w27, w5, [x4]");
                        if (x27 == 0) break;
                    }
                } else {
                    x3 = -1;
                    x4 = stack_30;
                    __asm("ldaddal w3, w5, [x4]");
                    x5 += x3;
                }
            }
            sub_30bda0(stack_38);
            x0 = stack_28;
            if (x0 == 0) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x2 = *(void*)(x0 + 0x28);
                if (x2 != 0) {
                    w3 = *(void*)(x0 + 0x3e);
                    x4 = stack_20;
                    x2 = x4 - x2;
                    x5 = x3;
                    if (w5 != 0) {
                        x5 = stack_18;
                        x4 -= x5;
                        x4 += x2;
                        x4 += ((uint64_t)x4 >> 63);
                        __asm("asr x4, x4, #0x1");
                        x2 = x3 * x4;
                    }
                    x3 = stack_68;
                    sub_3640a0(x2, x3 + 3);
                    x0 = stack_28;
                }
                w2 = *(void*)(x0 + 0x38);
                if (w2 != 0) {
                    sub_365130("", 0x1a);
                    goto label_34a4e0;
                } else {
                    goto label_34a3e8;
                }
            }
        }
    }
}

