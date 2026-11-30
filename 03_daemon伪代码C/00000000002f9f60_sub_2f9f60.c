// sub_2f9f60 at 0x2f9f60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f9f60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x30;
        if (x17 <= x16 /* unsigned */) {
label_2fa144:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_2fa028:
    stack_98 = x0;
    sub_3508e0(sp + 0x5d, stack_b8, stack_90);
    sub_2f58b0(x0, x1, 10, 0x40);
    if (x1 != 0) {
        x27 += 0xa80;
        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        __asm("fmov d0, xzr");
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_80 = x0;
        sub_3508e0(sp + 0x3d, stack_a0, stack_98);
        sub_2f58b0(x0, x1, 10, 0x40);
        if (x1 == 0) {
            x3 = stack_80;
            __asm("scvtf d1, x3");
            __asm("scvtf d2, x0");
            __asm("fdiv d0, d1, d2");
            x0 = 1;
            x1 = xzr;
            x2 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x27 += 0xa80;
            x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
            __asm("fmov d0, xzr");
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
    stack_b0 = x30;
    stack_8 = x29;
    x0 = sub_2f3af0(x0, x1, x2, 0x20);
    if (((x0 >> 63) & 1) != 0) {
        x27 += 0xa80;
        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        __asm("fmov d0, xzr");
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = stack_c8;
        if (x0 > x2 /* unsigned */) {
label_2fa13c:
            sub_36bea0();
            goto label_2fa144;
        } else {
            stack_90 = x0;
            x6 = 0x616d;
            stack_7d = w6;
            x6 = 0x78;
            x4 = 3;
            x0 = sub_2f3680(stack_b8, x0, x2, sp + 0x7d, x4, x4, w6);
            if (x0 == 0) {
                __asm("fmov d0, xzr");
                x0 = xzr;
                x1 = xzr;
                x2 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x4 = stack_90;
                x5 = x4 + 1;
                x6 = stack_c0;
                if (x6 < x5 /* unsigned */) {
label_2fa138:
                    sub_36bea0();
                    goto label_2fa13c;
                } else {
                    x7 = stack_c8;
                    x7 -= x4;
                    x4 = x6 - x4;
                    x2 = x7 - 1;
                    stack_88 = x2;
                    x6 = xzr - x2;
                    x5 &= ((int64_t)x6 >> 63);
                    x6 = stack_b8;
                    x0 = x6 + x5;
                    x0 = sub_2f3af0(x0, x4 - 1, x2, 10);
                    if (((x0 >> 63) & 1) != 0) {
                        x27 += 0xa80;
                        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                        __asm("fmov d0, xzr");
                        x0 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x3 = stack_88;
                        if (x0 > x3 /* unsigned */) {
                            sub_36bea0();
                            goto label_2fa138;
                        } else {
                            goto label_2fa028;
                        }
                    }
                }
            }
        }
    }
}

