// sub_3302e0 at 0x3302e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3302e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    x1 = 0x80;
    while (true) {
label_330300:
        x27 = *(void*)(x0);
        x2 = x0 + 0x20;
        x3 = *(void*)(x2);
        __asm("lsr x4, x3, #0x20");
        if (w3 <= w4 /* unsigned */) {
            goto label_3303fc;
        } else {
            x5 = x0 + 16;
            x5 = *(void*)(x5);
            if (x5 <= ((uint64_t)x3 >> 41) /* unsigned */) {
                break;
            } else {
                stack_30 = x2;
                stack_28 = x4;
                x5 = x4;
                x6 = x3;
                while (true) {
                    if (w4 != w5) {
                        break;
                    } else {
                        x7 = x5 + 1;
                        x6 |= (x7 << 32);
                        w7 = *(uint64_t*)0x6e65b0;
                        if (((w7 >> 0) & 1) == 0) {
                            while (true) {
                                __asm("ldaxr x27, [x2]");
                                if (x27 != x3) {
                                    break;
                                } else {
                                    __asm("stlxr w27, x6, [x2]");
                                    if (x27 == 0) break;
                                    continue;
                                }
                                break;
                            }
                            __asm("cset x7, eq");
                        } else {
                            x27 = x3;
                            __asm("casal x27, x6, [x2]");
                            __asm("cset x7, eq");
                        }
                        if (((w7 >> 0) & 1) != 0) {
                            goto label_33040c;
                        } else {
                            if (w1 != 0) {
                                stack_1c = w1;
                                sub_36b8d0(x0, w1);
                                x0 = stack_48;
                                w1 = stack_1c;
                                x2 = stack_30;
                                x5 = stack_28;
                            }
                            w7 = w1;
                            x1 += ((uint64_t)x7 >> 1);
                            x6 = *(void*)(x2);
                            __asm("lsr x4, x6, #0x20");
                            x3 = x6;
                            continue;
                        }
                    }
                }
                goto label_330300;
            }
        }
    }
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3303fc:
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_33040c:
    __asm("ubfx x2, x4, #0x9, #0x17");
    x3 = x4 & 0x1ff;
    x4 = x0 + 8;
    x4 = *(void*)(x4);
    x2 = x4 + (x2 << 3);
    x1 = *(void*)(x2);
    x27 = *(void*)(x1);
    x4 = x1 + 0x200;
    x3 = x4 + (x3 << 3);
    x4 = *(void*)(x3);
    while (true) {
        if (x4 == 0) {
            x4 = *(void*)(x3);
            continue;
        } else {
            break;
        }
        break;
    }
    *(void*)(x3) = xzr;
    x3 = x1 + 16;
    w5 = *(uint64_t*)0x6e65b0;
    if (((w5 >> 0) & 1) == 0) {
        x5 = 1;
        while (true) {
            __asm("ldaxr w6, [x3]");
            x6 += x5;
            __asm("stlxr w27, w6, [x3]");
            if (x27 == 0) break;
        }
    } else {
        x5 = 1;
        __asm("ldaddal w5, w6, [x3]");
        x6 += x5;
    }
    if (w6 == 0x200) {
        *(void*)(x2) = xzr;
        *(void*)(x3) = wzr;
        x0 += 0x7e0;
        sub_30af20(x0, x1, x2, x3, x4);
        x4 = stack_20;
    }
    x0 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

