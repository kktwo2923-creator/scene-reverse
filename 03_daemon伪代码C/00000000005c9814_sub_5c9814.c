// sub_5c9814 at 0x5c9814, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c9814(int64_t x1, int64_t x2)
{
    stack_90 = 0;
    stack_b0[0] = x28; stack_b0[1] = x27;
    stack_c0[0] = x26; stack_c0[1] = x25;
    stack_d0[0] = x24; stack_d0[1] = x23;
    stack_e0[0] = x22; stack_e0[1] = x21;
    stack_f0[0] = x20; stack_f0[1] = x19;
    var_8 = x2;
    if (w1 >= 1) {
        x8 = sp + 8;
        x20 = x0;
        x25 = x8 + 16;
        x23 = xzr;
        w24 = w1;
        w28 = 0x18;
        0 = *(uint64_t*)0xf2060;
        x27 += 0x350;
        while (true) {
label_5c988c:
            w8 = *(void*)(x26 + 0x348);
            w21 = *(void*)(x20 + (x23 << 2));
            if (w8 < 1) {
label_5c9948:
                __asm("movi v0.2d, #0x0");
                w8 = 1;
                *(void*)(x25 + 0x70) = xzr;
                *(void*)(x25 + 16)[0] = 0; *(void*)(x25 + 16)[1] = 0;
                *(void*)(x25 + 0x30)[0] = 0; *(void*)(x25 + 0x30)[1] = 0;
                *(void*)(x25 + 0x50)[0] = 0; *(void*)(x25 + 0x50)[1] = 0;
                *(void*)(x25) = 0;
                stack_8 = 0;
                stack_10 = x8;
                stack_30 = x8;
                x0 = sub_5cb220(0xf1, sp + 8, w21, -1, -1, xzr);
                x22 = x0;
                if (((w22 >> 31) & 1) != 0) {
label_5c9874:
                    x8 = xzr;
                } else {
                    sub_5cb260(w22, 0x2400, wzr);
                    x19 = *(void*)(x26 + 0x348);
                    __asm("smaddl x8, w19, w28, x27");
                    w9 = w19 + 1;
                    *(void*)(x26 + 0x348) = w9;
                    *(void*)(x8)[0] = w21; *(void*)(x8)[1] = w22;
                    *(void*)(x8 + 8)[0] = xzr; *(void*)(x8 + 8)[1] = xzr;
                    if (((w19 >> 31) & 1) != 0) {
                        goto label_5c9874;
                    } else {
label_5c99c4:
                        __asm("umaddl x9, w19, w28, x27");
                        stack_8 = xzr;
                        x8 = *(uint64_t*)0x6e54d0;
                        x8 += 1;
                        *(uint64_t*)0x6e54d0 = x8;
                        *(void*)(x9 + 16) = x8;
                        x0 = sub_5cb2b0(*(void*)(x9 + 4), sp + 8, 8);
                        x8 = xzr;
                        if (x0 == 8) {
                            w8 = w19;
                            x10 = stack_8;
                            __asm("umaddl x9, w8, w28, x27");
                            x8 = *(void*)(x9 + 8);
                            *(void*)(x9 + 8) = x10;
                            x8 = x10 - x8;
                            __asm("csel x8, xzr, x8, lo");
                        }
                    }
                }
            } else {
                x19 = xzr;
                x9 = x27;
                while (true) {
                    w10 = *(void*)(x9);
                    if (w10 == w21) {
                        goto label_5c98c4;
                    } else {
                        x19 += 1;
                        x9 += 0x18;
                        if (x8 != x19) {
                            continue;
                        } else {
                            goto label_5c98c0;
                        }
                        break;
                    }
                    break;
                }
            }
        }
    }
label_5c9a20:
    x20 = stack_f0[0]; x19 = stack_f0[1];
    x22 = stack_e0[0]; x21 = stack_e0[1];
    x24 = stack_d0[0]; x23 = stack_d0[1];
    x26 = stack_c0[0]; x25 = stack_c0[1];
    x28 = stack_b0[0]; x27 = stack_b0[1];
    0 = stack_90;
    return x0;
label_5c9878:
    x9 = var_8;
    *(void*)(x9 + (x23 << 3)) = x8;
    x23 += 1;
    if (x23 != x24) {
        goto label_5c988c;
    }
    goto label_5c9a20;
label_5c98cc:
    if (w8 >= 16) {
        w22 = wzr;
        x9 += 0x378;
        w10 = 1;
        while (true) {
            __asm("smaddl x11, w22, w28, x27");
            x12 = *(void*)(x9);
            x11 = *(void*)(x11 + 16);
            __asm("csel w22, w10, w22, lo");
            x10 += 1;
            if (x8 == x10) break;
        }
        __asm("smaddl x9, w22, w28, x27");
        w0 = *(void*)(x9 + 4);
        if (w0 > 0) {
            sub_5cb270();
            w8 = *(void*)(x26 + 0x348);
        }
        __asm("sxtw x8, w8");
        __asm("sxtw x10, w22");
        x8 -= 1;
        __asm("smaddl x10, w10, w28, x27");
        x9 = x8 * x28;
        *(void*)(x26 + 0x348) = w8;
        x11 = *(void*)(x9 + 16);
        0 = *(void*)(x9);
        *(void*)(x10 + 16) = x11;
        *(void*)(x10) = 0;
    }
    goto label_5c9948;
label_5c98c4:
    if (((w19 >> 31) & 1) != 0) {
        goto label_5c98cc;
    } else {
        goto label_5c99c4;
    }
    goto label_5c9878;
}

