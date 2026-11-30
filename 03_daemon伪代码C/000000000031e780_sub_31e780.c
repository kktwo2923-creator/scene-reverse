// sub_31e780 at 0x31e780, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31e780()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31e8c0:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    while (true) {
label_31e7a4:
        x27 = *(void*)(x1);
        x2 = x1 + 0x20;
        x3 = x1 + 0x24;
        w4 = *(void*)(x2);
        w3 = *(void*)(x3);
        x5 = x3 - x4;
        __asm("ubfx x5, x5, #0x1, #0x1f");
        x5 += x4;
        x3 -= x5;
        if (w3 == 0) {
            goto label_31e870;
        } else {
            w5 = *(void*)(x1 + 0x28);
            if (w5 >= w3 /* unsigned */) {
                x5 = 0x80;
                __asm("csel x3, x5, x3, hi");
                x6 = xzr;
                while (true) {
                    if (w6 < w3 /* unsigned */) {
                        x7 = x0 + 8;
                        w8 = w6;
                        x9 = x6 + x4;
                        w10 = *(void*)(x1 + 0x28);
                        x10 -= 1;
                        x9 = x10 & x9;
                        x10 = *(void*)(x1 + 0x30);
                        x9 = *(void*)(x10 + (x9 << 3));
                        *(void*)(x7 + (x8 << 3)) = x9;
                        x6 += 1;
                        continue;
                    } else {
                        break;
                    }
                    break;
                }
                x6 = x3 + x4;
                w7 = *(uint64_t*)0x6e55b0;
                if (((w7 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr w27, [x2]");
                        if (w27 != w4) {
                            break;
                        } else {
                            __asm("stlxr w27, w6, [x2]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x7, eq");
                } else {
                    __asm("sxtw x27, w4");
                    __asm("casal w27, w6, [x2]");
                    __asm("cset x7, eq");
                }
                if (((w7 >> 0) & 1) != 0) break;
                continue;
            } else {
                x5 = 0x80;
                continue;
            }
        }
    }
    *(void*)(x0)[0] = wzr; *(void*)(x0)[1] = w3;
    if (w3 != 0) {
        x1 = *(void*)(x0 + 8);
        x2 = 1;
        *(void*)(x0) = w2;
    } else {
        x1 = xzr;
    }
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0)[0]; w3 = *(void*)(x0)[1];
    if (w2 != w3) {
        sub_365130("", 0x1f);
        goto label_31e8c0;
    }
    goto label_31e7a4;
label_31e870:
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

