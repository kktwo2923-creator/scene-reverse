// sub_323240 at 0x323240, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_323240()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32334c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_3232f8:
    x5 += 0x20;
    x0 = *(void*)(x5 + (x2 << 3));
    __asm("cset x1, eq");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    stack_30[0] = xzr; stack_30[1] = xzr;
    x27 = *(void*)(x0);
    x2 = x0 + 0x18;
    x3 = x0 + 0x28;
    stack_40 = x3;
    stack_30[0] = x2; stack_30[1] = x3;
    x1 = xzr;
    while (true) {
        if (x1 >= 2) {
            goto label_323314;
        } else {
            x2 = sp + 0x30;
            x4 = *(void*)(x2 + (x1 << 3));
            x5 = *(void*)(x4);
            if (x5 == 0) {
label_32327c:
                x1 += 1;
                continue;
            } else {
                x6 = *(void*)(x5 + 16);
                if (x6 != 0) {
                    break;
                } else {
                    x6 = *(void*)(x0 + 0x20);
                    if (x6 != 0) {
                        sub_325e60(x6, x1, x2, x3, x4, x5);
                        x0 = stack_58;
                        x1 = stack_20;
                        x2 = sp + 0x30;
                        x3 = stack_40;
                        x4 = stack_28;
                        x5 = stack_18;
                    }
                    *(void*)(x0 + 0x20) = x5;
                    x5 = *(void*)(x5 + 0x18);
                    *(void*)(x4) = x5;
                    if (x5 == 0) {
                        goto label_32327c;
                    } else {
                        break;
                    }
                }
            }
        }
    }
    x2 = *(void*)(x5 + 16);
    x2 -= 1;
    *(void*)(x5 + 16) = x2;
    if (x2 >= 0xfc /* unsigned */) {
        sub_36bea0(0xfc);
        goto label_32334c;
    } else {
        goto label_3232f8;
    }
label_323314:
    x2 = *(void*)(x0 + 0x20);
    if (x2 != 0) {
        sub_325e60(x2);
        x1 = stack_58;
        *(void*)(x1 + 0x20) = xzr;
    }
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

