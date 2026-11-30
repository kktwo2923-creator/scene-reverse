// sub_34edb0 at 0x34edb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34edb0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x80;
        if (x17 <= x16 /* unsigned */) {
label_34f158:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_34ede0:
    stack_108 = x0;
    stack_f0 = x3;
    stack_e8 = x2;
    x4 = *(void*)(x0 + 0x38);
    stack_e0 = x4;
    x5 = *(void*)(x28 + 0x30);
    x5 = *(void*)(x5 + 0xd0);
    x6 = x1 + x2;
    x7 = x3 - x4;
    stack_40 = x7;
    x6 -= x3;
    x8 = x3 - x2;
    stack_d8 = x8;
    if (x5 == 0) {
        w5 = *(uint64_t*)0x6e55b0;
        if (((w5 >> 0) & 1) == 0) {
            x5 += 0x9e8;
            while (true) {
                __asm("ldaxr x9, [x5]");
                x9 += x6;
                __asm("stlxr w27, x9, [x5]");
                if (x27 == 0) break;
            }
        } else {
            x5 += 0x9e8;
            __asm("ldaddal x6, x9, [x5]");
            x9 += x6;
        }
    } else {
        x9 = *(void*)(x5 + 0x35b8);
        x6 = x9 + x6;
        *(void*)(x5 + 0x35b8) = x6;
        x9 = 0x1fff;
        x9 += x6;
        x10 = 0x3fff;
        if (x9 >= x10 /* unsigned */) {
            w9 = *(uint64_t*)0x6e55b0;
            if (((w9 >> 0) & 1) == 0) {
                x9 += 0x9e8;
                while (true) {
                    __asm("ldaxr x10, [x9]");
                    x10 += x6;
                    __asm("stlxr w27, x10, [x9]");
                    if (x27 == 0) break;
                }
            } else {
                x9 += 0x9e8;
                __asm("ldaddal x6, x10, [x9]");
                x10 += x6;
            }
            *(void*)(x5 + 0x35b8) = xzr;
        }
    }
    stack_110 = x1;
    sub_34dfe0(x1);
    x2 = *(uint64_t*)0x6e58a0;
    if (x2 != 0) {
        x2 = x0;
        while (true) {
            if (x1 > x0 /* unsigned */) {
                x3 = x0;
                x4 = -3;
                *(void*)(x0) = w4;
                x0 = x3 + 1;
                continue;
            } else {
                break;
            }
            break;
        }
        x0 = x2;
    }
    stack_d0 = x1;
    stack_c8 = x0;
    stack_c0 = xzr;
    x3 = stack_e8;
    stack_a8 = x3;
    x4 = stack_f0;
    x5 = x1 - x4;
    stack_b0[0] = x4; stack_b0[1] = x5;
    x5 = stack_108;
    w6 = *(void*)(x5 + 0xb8);
    if (((w6 >> 0) & 1) == 0) {
        x2 = stack_110;
        x6 = stack_d8;
        if (x2 >= x6 /* unsigned */) {
label_34ef34:
            sub_34ebf0(x5, sp + 0xa8);
            x0 = stack_40;
        } else {
            x2 = x5 + 0xb9;
            w2 = *(void*)(x2);
            __asm("ubfx x2, x2, #0x0, #0x8");
            if (w2 != 0) {
                sub_365130("", 0x2f);
label_34f0ac:
                x6 = *(void*)(x6 + 0x48);
                x2 = x7;
label_34f0b4:
                if (x6 != 0) {
                    x7 = *(void*)(x6 + 0x20);
                    x8 = *(void*)(x6 + 0x60);
                    w8 = *(void*)(x8 + 0x18);
                    x7 = x8 + x7;
                    if (x3 > x7 /* unsigned */) {
label_34f0e4:
                        x7 = x2;
                    } else {
                        if (x4 <= x7 /* unsigned */) {
                            goto label_34f0e4;
                        } else {
                            if (x2 >= x7 /* unsigned */) {
                                goto label_34f0e4;
                            }
                        }
                    }
                    goto label_34f0ac;
                }
                stack_c0 = x2;
                x0 = sub_34ec60(x5, stack_40, sp + 0xa8);
                x3 = stack_e0;
                x4 = x0 + x3;
                x5 = stack_f0;
                x0 = x5 - x4;
            } else {
                goto label_34ef34;
            }
        }
    } else {
        x6 = *(void*)(x5 + 0x140);
        x2 = xzr;
        goto label_34f0b4;
    }
    x3 = stack_d0;
    x3 -= x0;
    x4 = stack_f0;
    sub_36c0b0(x3, x4 - x0, x0);
    sub_34ea80(stack_108, sp + 0xa8);
    sub_34eb20(stack_108, sp + 0xa8);
    x4 = stack_108;
    x3 = *(void*)(x4 + 0x20);
    x5 = stack_a8;
    if (x5 <= x3 /* unsigned */) {
        x6 = stack_b0;
        if (x6 > x3 /* unsigned */) {
            x6 = stack_b8;
            x6 += x3;
            *(void*)(x4 + 0x20) = x6;
        }
    }
    x6 = stack_c0;
    if (x6 != 0) {
        x7 = stack_b8;
        x6 += x7;
        stack_c0 = x6;
    }
    x6 = stack_c8;
    *(void*)(x4) = x6;
    x6 += 0x3a0;
    x7 = stack_d0;
    *(void*)(x4 + 8)[0] = x7; *(void*)(x4 + 8)[1] = x6;
    x6 = stack_e0;
    x6 = x7 + x6;
    x7 = stack_f0;
    x6 -= x7;
    *(void*)(x4 + 0x38) = x6;
    x6 = *(void*)(x4 + 0x80);
    x7 = stack_b8;
    x6 += x7;
    x0 = sp + 0x48;
    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
    *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
    *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
    *(void*)(x0 + 0x30)[0] = xzr; *(void*)(x0 + 0x30)[1] = xzr;
    *(void*)(x0 + 0x40)[0] = xzr; *(void*)(x0 + 0x40)[1] = xzr;
    *(void*)(x0 + 0x50)[0] = xzr; *(void*)(x0 + 0x50)[1] = xzr;
    x1 = -1;
    sub_356850(x0, x1, x1, x1, x4, xzr, x6);
    while (true) {
        x2 = stack_58;
        if (x2 != 0) {
            sub_34e800(sp + 0x48, sp + 0xa8);
            sub_356da0(sp + 0x48);
            continue;
        } else {
            break;
        }
        break;
    }
    x2 = *(uint64_t*)0x6e68a0;
    if (x2 != 0) {
        x1 = stack_f0;
        x2 = stack_e8;
        x0 = x2;
        while (true) {
            if (x2 < x1 /* unsigned */) {
                x3 = x2;
                x4 = -4;
                *(void*)(x2) = w4;
                x2 = x3 + 1;
                continue;
            } else {
                break;
            }
            break;
        }
    }
    sub_34e350(stack_e8, stack_f0);
    return x0;
    x20 = sp - 0x100;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x2 = *(void*)(x0 + 0x68);
    if (x2 != 0) {
label_34f144:
        sub_365130("", 0x27);
        goto label_34f158;
    }
    x2 = *(void*)(x0)[0]; x3 = *(void*)(x0)[1];
    if (x2 == 0) {
        sub_365130("", 13);
        goto label_34f144;
    }
    goto label_34ede0;
}

