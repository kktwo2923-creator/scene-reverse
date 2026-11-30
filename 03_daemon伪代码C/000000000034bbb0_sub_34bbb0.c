// sub_34bbb0 at 0x34bbb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34bbb0(int64_t x0, int64_t x1, int64_t x2)
{
    stack_80 = x30;
    stack_8 = x29;
    stack_90 = x1;
    stack_98 = x2;
    stack_88 = w0;
    x3 = sp + 0x88;
    stack_30 = x3;
    x4 = *(void*)(x1 + 0x48);
    x5 = *(void*)(x4);
    if (x3 < x5 /* unsigned */) {
label_34bbfc:
        x0 = sp + 0x50;
        *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
        *(void*)(x0 + 16) = xzr;
        stack_8[0] = xzr; stack_8[1] = x0;
        sub_36ccc0();
        x0 = stack_58;
        if (((w0 >> 1) & 1) != 0) {
            x1 = stack_30;
label_34bce0:
            x2 = stack_90;
            x4 = *(void*)(x2);
            x5 = *(void*)(x4);
            if (x1 < x5 /* unsigned */) {
label_34bdc8:
                w4 = stack_88;
                x26 = *(uint64_t*)0x6a58a8;
                __asm("cset x3, ne");
                (*x5)(x4, x1, x2, x3, x4, *(void*)(x26));
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x5 = *(void*)(x4 + 8);
                if (x1 >= x5 /* unsigned */) {
                    goto label_34bdc8;
                } else {
                    x1 = *(void*)(x4)[0]; x3 = *(void*)(x4)[1];
                    x4 = sp + 0x38;
                    *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
                    *(void*)(x4 + 16) = xzr;
                    x1 = x3 - x1;
                    stack_48 = x1;
                    x1 = *(void*)(x2);
                    x1 = *(void*)(x1);
                    stack_38 = x1;
                    stack_68 = x28;
                    x0 = stack_98;
                    if (x0 != 0) {
                        x1 = *(void*)(x28 + 0x30);
                        x1 = *(void*)(x1 + 0x48);
                        x1 = *(void*)(x1)[0]; x2 = *(void*)(x1)[1];
                        *(void*)(x0)[0] = x1; *(void*)(x0)[1] = x2;
                        x1 = *(void*)(x28 + 0x30);
                        x1 = *(void*)(x1 + 0x48);
                        x1 = *(void*)(x1 + 16);
                        *(void*)(x0 + 16) = x1;
                        x1 = *(void*)(x28 + 0x30);
                        x1 = *(void*)(x1 + 0x48);
                        x1 = *(void*)(x1 + 0x18);
                        *(void*)(x0 + 0x18) = x1;
                        x1 = *(void*)(x28 + 0x30);
                        x1 = *(void*)(x1 + 0x48);
                        x1 = *(void*)(x1 + 0x80);
                        *(void*)(x0 + 0x20) = x1;
                    }
                    x1 = stack_38;
                    x2 = stack_68;
                    x3 = *(void*)(x2 + 0x30);
                    x3 = *(void*)(x3 + 0x48);
                    *(void*)(x3) = x1;
                    x3 = *(void*)(x2 + 0x30);
                    x3 = *(void*)(x3 + 0x48);
                    x4 = stack_48;
                    x4 += x1;
                    *(void*)(x3 + 8) = x4;
                    x3 = *(void*)(x2 + 0x30);
                    x3 = *(void*)(x3 + 0x48);
                    x1 += 0x3a0;
                    *(void*)(x3 + 16) = x1;
                    x2 = *(void*)(x2 + 0x30);
                    x2 = *(void*)(x2 + 0x48);
                    *(void*)(x2 + 0x18) = x1;
                    x0 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        } else {
            x4 = stack_50;
            x1 = stack_30;
            if (x4 > x1 /* unsigned */) {
                goto label_34bce0;
            } else {
                x5 = stack_60;
                x4 = x5 + x4;
                if (x1 >= x4 /* unsigned */) {
                    goto label_34bce0;
                } else {
                    stack_70 = x28;
                    x0 = stack_98;
                    if (x0 != 0) {
                        x1 = *(void*)(x28 + 0x30);
                        x1 = *(void*)(x1 + 0x48);
                        x1 = *(void*)(x1)[0]; x2 = *(void*)(x1)[1];
                        *(void*)(x0)[0] = x1; *(void*)(x0)[1] = x2;
                        x1 = *(void*)(x28 + 0x30);
                        x1 = *(void*)(x1 + 0x48);
                        x1 = *(void*)(x1 + 16);
                        *(void*)(x0 + 16) = x1;
                        x1 = *(void*)(x28 + 0x30);
                        x1 = *(void*)(x1 + 0x48);
                        x1 = *(void*)(x1 + 0x18);
                        *(void*)(x0 + 0x18) = x1;
                        x1 = *(void*)(x28 + 0x30);
                        x1 = *(void*)(x1 + 0x48);
                        x1 = *(void*)(x1 + 0x80);
                        *(void*)(x0 + 0x20) = x1;
                    }
                    x1 = stack_50;
                    x2 = stack_70;
                    x3 = *(void*)(x2 + 0x30);
                    x3 = *(void*)(x3 + 0x48);
                    *(void*)(x3) = x1;
                    x3 = *(void*)(x2 + 0x30);
                    x3 = *(void*)(x3 + 0x48);
                    x4 = stack_60;
                    x4 += x1;
                    *(void*)(x3 + 8) = x4;
                    x3 = *(void*)(x2 + 0x30);
                    x3 = *(void*)(x3 + 0x48);
                    x1 += 0x3a0;
                    *(void*)(x3 + 16) = x1;
                    x2 = *(void*)(x2 + 0x30);
                    x2 = *(void*)(x2 + 0x48);
                    *(void*)(x2 + 0x18) = x1;
                    x0 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    } else {
        x4 = *(void*)(x4 + 8);
        if (x3 >= x4 /* unsigned */) {
            goto label_34bbfc;
        } else {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

