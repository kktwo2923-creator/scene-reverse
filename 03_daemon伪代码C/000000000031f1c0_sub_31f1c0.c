// sub_31f1c0 at 0x31f1c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31f1c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31f314:
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
    x0 = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    x4 = *(uint64_t*)0x6d9f78;
    x27 = *(void*)(x4);
    __asm("lsr x5, x0, #0x1a");
    if (x5 >= 0x400000 /* unsigned */) {
label_31f308:
        sub_36bea0(0x400000);
        goto label_31f314;
    }
    x4 = *(void*)(x4 + (x5 << 3));
    x27 = *(void*)(x4);
    x5 = 0x10400;
    x4 += x5;
    __asm("ubfx x5, x0, #0x10, #0xa");
    w6 = *(void*)(x4 + x5);
    __asm("ubfx x7, x0, #0xd, #0x3");
    x8 = 1;
    __asm("lsl x7, x8, x7");
    x6 &= x7;
    x4 += x5;
    __asm("ubfx x5, x6, #0x0, #0x8");
    if (w5 == 0) {
        w5 = *(uint64_t*)0x6e65b0;
        if (((w5 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxrb w6, [x4]");
                x5 = x6 | x7;
                __asm("stlxrb w27, w5, [x4]");
                if (x27 == 0) break;
            }
        } else {
            __asm("ldsetalb w7, w5, [x4]");
        }
    }
    x27 = *(void*)(x2);
    __asm("ubfx x1, x1, #0x0, #0x10");
    x4 = x2 + 0x40;
    x1 += 7;
    x0 = xzr;
    x5 = xzr;
    while (true) {
        if (x0 >= ((uint64_t)x1 >> 3) /* unsigned */) {
            break;
        } else {
            __asm("lsr x6, x0, #0x3");
            if (x6 >= 16 /* unsigned */) {
                goto label_31f304;
            } else {
                x7 = x2 + (x6 << 3);
                x8 = *(void*)(x7);
                x27 = *(void*)(x3);
                x9 = *(void*)(x4 + (x6 << 3));
                x10 = x8 & 0xffffffffffffff;
                x11 = x9 & 0xffffffffffffff;
                __asm("csel x9, x11, x9, eq");
                __asm("csel x8, x10, x8, eq");
                __asm("bic x8, x9, x8");
                *(void*)(x3 + (x6 << 3)) = x8;
                if (x8 != 0) {
                    w6 = *(uint64_t*)0x6e65b0;
                    if (((w6 >> 0) & 1) == 0) {
                        while (true) {
                            __asm("ldaxr x9, [x7]");
                            x6 = x9 | x8;
                            __asm("stlxr w27, x6, [x7]");
                            if (x27 == 0) break;
                        }
                    } else {
                        __asm("ldsetal x8, x6, [x7]");
                    }
                }
                __asm("fmov d0, x8");
                __asm("cnt v0.8b, v0.8b");
                __asm("uaddlv h0, v0.8b");
                __asm("fmov x6, d0");
                x5 += x6;
                x0 += 8;
                continue;
            }
        }
        break;
    }
    x0 = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_31f304:
    sub_36bea0();
    goto label_31f308;
}

