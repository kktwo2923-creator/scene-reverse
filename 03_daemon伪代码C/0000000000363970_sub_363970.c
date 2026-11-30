// sub_363970 at 0x363970, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_363970(int64_t x0)
{
    stack_40 = x30;
    stack_8 = x29;
    __asm("lsr x4, x0, #0x1a");
    if (x4 < 0x400000 /* unsigned */) {
        x5 = *(uint64_t*)0x6d8f78;
        x27 = *(void*)(x5);
        x4 = *(void*)(x5 + (x4 << 3));
        if (x4 == 0) {
            x4 = xzr;
        } else {
            __asm("lsr x5, x0, #0xa");
            x5 &= 0xfff8;
            x4 = *(void*)(x4 + x5);
        }
    } else {
        x4 = xzr;
    }
    if (x4 == 0) {
        x4 = 0x2152215221522153;
        xzr = x0 + x4;
        if (xzr == 0) {
            x4 = *(uint64_t*)0x6e60d0;
            if (w4 != 0) {
                sub_30fab0(xzr, -0x2152215221522153, x1, x2);
            }
        }
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x5 = x4 + 0x63;
        w5 = *(void*)(x5);
        __asm("ubfx x5, x5, #0x0, #0x8");
        if (w5 != 1) {
label_3639f0:
            if (w5 == 2) {
                x0 = xzr;
                x1 = x4;
                x2 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x5 = *(uint64_t*)0x6e60d0;
                if (w5 != 0) {
                    stack_30 = x4;
                    sub_30fab0(x4, x0, x1, x2);
                    x4 = stack_30;
                }
                x0 = xzr;
                x1 = x4;
                x2 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        } else {
            x6 = *(void*)(x4 + 0x18);
            if (x0 < x6 /* unsigned */) {
                goto label_3639f0;
            } else {
                x7 = *(void*)(x4 + 0x70);
                if (x0 < x7 /* unsigned */) {
                    x3 = *(void*)(x4 + 0x68);
                    x5 = x0 - x6;
                    w7 = *(void*)(x4 + 0x5c);
                    x5 *= x7;
                    __asm("lsr x2, x5, #0x20");
                    x0 = x3 * x2;
                    x1 = x4;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    goto label_3639f0;
                }
            }
        }
    }
}

