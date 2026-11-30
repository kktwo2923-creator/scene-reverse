// sub_34d240 at 0x34d240, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34d240()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34d374:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_34d280:
    x4 = x2 * x4;
label_34d294:
    stack_70 = x3;
    stack_38 = x4;
    x6 = *(void*)(x0 + 8);
    if (x6 == 0) {
        stack_30 = x5;
        sub_362fc0(x5, xzr, xzr);
        x3 = stack_30;
        x2 = stack_38;
        if (x3 > x2 /* unsigned */) {
            stack_40 = x0;
            x0 += x2;
            sub_36bf00(x0, x3 - x2);
            x0 = stack_40;
            x2 = stack_38;
        }
        x1 = x2;
    } else {
        stack_58 = x0;
        sub_362fc0(x5, x0, 1);
        x1 = stack_38;
        if (x1 != 0) {
            w4 = *(uint64_t*)0x6e6aa0;
            if (((w4 >> 0) & 1) != 0) {
                stack_40 = x0;
                x4 = x0;
                x5 = stack_70;
                sub_30f310(x4, x5, x1, stack_58);
                x0 = stack_40;
                x1 = stack_38;
            }
        }
    }
    sub_36c0b0(x0, stack_70, x1);
    x0 = stack_40;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    if (x2 >= x1 /* unsigned */) {
        x6 = *(void*)(x0);
        x5 = x1 * x6;
        x4 = x5;
    } else {
        x4 = *(void*)(x0);
        x5 = x1 * x4;
        __asm("umulh x6, x4, x1");
        if (x6 != 0) {
label_34d358:
            x0 += 0xec0;
            x1 += 0x500;
            sub_364d90();
            goto label_34d374;
        } else {
            x6 = 0x1000000000000;
            if (x5 > x6 /* unsigned */) {
                goto label_34d358;
            } else {
                if (((x1 >> 63) & 1) != 0) {
                    goto label_34d358;
                } else {
                    goto label_34d280;
                }
            }
        }
    }
    goto label_34d294;
}

