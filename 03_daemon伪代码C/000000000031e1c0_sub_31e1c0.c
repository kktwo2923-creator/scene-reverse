// sub_31e1c0 at 0x31e1c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31e1c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31e2f8:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_31e28c:
    x1 += (x4 << 2);
    __asm("mvn x2, x3");
    w3 = *(uint64_t*)0x6e65b0;
    if (((w3 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr w4, [x1]");
            x3 = x4 & x2;
            __asm("stlxr w27, w3, [x1]");
            if (x27 == 0) break;
        }
    } else {
        __asm("mvn x27, x2");
        __asm("ldclral w27, w3, [x1]");
    }
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0 + 0x18)[0]; w3 = *(void*)(x0 + 0x18)[1];
    if (w2 != w3) {
        x3 = x0 + 0x20;
        x4 = x2 & 0xff;
        x2 += 1;
        x3 = *(void*)(x3 + (x4 << 3));
        *(void*)(x0 + 0x18) = w2;
    } else {
        x3 = xzr;
    }
    if (x3 != 0) {
        x0 = x3;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_28 = x0;
        x1 = x0 + 0x18;
        x0 = sub_31e670(x1);
        if (x0 != 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x27 += 0x9d8;
            x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
            x3 = stack_28;
            x4 = *(void*)(x3);
            x5 = x4 & 0x1f;
            __asm("ubfx x4, x4, #0x5, #0x1b");
            x6 = 1;
            __asm("lsl x5, x6, x5");
            if (x2 <= x4 /* unsigned */) {
label_31e2f0:
                sub_36bea0();
                goto label_31e2f8;
            } else {
                x1 += (x4 << 2);
                w1 = *(void*)(x1);
                if ((w1 & w5) == 0) {
                    x0 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x27 += 0x9d8;
                    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                    x3 = *(void*)(x3);
                    __asm("sbfx x4, x3, #0x1f, #0x1");
                    x4 = x3 + ((uint64_t)x4 >> 27);
                    __asm("sbfx x5, x4, #0x5, #0x1b");
                    x3 -= (x5 << 5);
                    if (((w3 >> 31) & 1) != 0) {
label_31e2ec:
                        sub_3331a0();
                        goto label_31e2f0;
                    } else {
                        __asm("sbfx x4, x4, #0x5, #0x1b");
                        __asm("lsl x3, x6, x3");
                        if (x2 <= x4 /* unsigned */) {
                            sub_36bea0();
                            goto label_31e2ec;
                        } else {
                            goto label_31e28c;
                        }
                    }
                }
            }
        }
    }
}

