// sub_354a30 at 0x354a30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_354a30()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_354c60:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_354aac:
    x6 = *(void*)(x28 + 0x30);
    x6 = *(void*)(x6 + 0xd0);
    x27 = *(void*)(x6);
    x7 = 0x3568;
    x6 += x7;
    if (x0 != x6) {
        x5 = xzr;
    } else {
        __asm("sxtw x5, w5");
        x6 = x0 + 0x20;
        w6 = *(void*)(x6);
        __asm("ubfx x6, x6, #0x2, #0x1e");
        __asm("cset x5, gt");
    }
    stack_40 = x4;
    stack_38 = x1;
    if (x1 >= x3) {
label_354b14:
        sub_30b8d0();
        x0 = stack_58;
        x1 = *(void*)(x0 + 16);
        if (x1 != 0) {
            sub_354740(x0, stack_38, xzr);
            x0 = xzr;
            while (true) {
                stack_27 = w0;
                x3 = stack_58;
                x4 = *(void*)(x3 + 16);
                if (x4 == 0) {
                    goto label_354ba8;
                } else {
                    x0 = sub_354c80(x3, stack_38, stack_68);
                    if (x0 == 0) {
                        x0 = 1;
                        continue;
                    } else {
                        goto label_354b90;
                    }
                    break;
                }
                break;
            }
label_354bac:
            x4 = *(void*)(x28 + 0x30);
            x4 = *(void*)(x4 + 0xd0);
            x27 = *(void*)(x4);
            x5 = 0x3568;
            x4 += x5;
            if (x3 == x4) {
                x4 = x3 + 0x20;
                x5 = stack_40;
                w5 = *(void*)(x5);
                __asm("sxtw x5, w5");
                w4 = *(void*)(x4);
                __asm("ubfx x4, x4, #0x2, #0x1e");
                if (x5 > x4) {
                    stack_30 = x1;
                    sub_354740(x3, stack_38, 1);
                    w0 = stack_27;
                    x1 = stack_30;
                    x3 = stack_58;
                }
            }
            x0 = x3;
            w2 = stack_27;
        } else {
            x1 = xzr;
            x2 = xzr;
        }
        stack_27 = w2;
        stack_30 = x1;
        x1 = *(void*)(x0 + 16);
        x2 = x0 + 0x20;
        sub_30bda0(x0, w1);
        x0 = stack_38;
        x1 = stack_30;
        w2 = stack_27;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (((w5 >> 0) & 1) != 0) {
            goto label_354b14;
        } else {
            x0 = x1;
            x1 = x3;
            x2 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
    stack_50 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x3 = x0 + 0x38;
    x4 = x0 + 0x30;
    x3 = *(void*)(x3);
    x4 = *(void*)(x4);
    if (x4 != 0) {
        if (x3 == 0) {
label_354a70:
            x3 = x4;
        } else {
            if (x4 <= x3) {
                goto label_354a70;
            }
        }
    }
    if (x3 == 0) {
        x0 = x1;
        x1 = xzr;
        x2 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_58 = x0;
        stack_68 = x2;
        if (x1 == 0) {
            sub_36c7b0(x0, x1, x2, x3);
            x1 = stack_8;
            x0 = stack_58;
            x2 = stack_68;
            x3 = stack_28;
        }
        x4 = x0 + 0x24;
        w5 = *(void*)(x4);
        if (((w5 >> 31) & 1) != 0) {
            sub_365130("", 0x15);
            goto label_354c60;
        } else {
            goto label_354aac;
        }
    }
label_354b90:
    __asm("csel x3, x0, xzr, gt");
    w0 = stack_27;
    x1 = x3;
    x3 = stack_58;
    goto label_354bac;
label_354ba8:
    x1 = xzr;
    goto label_354bac;
}

