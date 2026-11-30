// sub_363220 at 0x363220, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_363220()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3632b4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    sub_362fc0(x4, x0, 1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    if (x1 == 1) {
        x3 = *(void*)(x0);
        sub_362fc0(x3, x0, 1);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = *(void*)(x0);
        x4 = x3 * x1;
        __asm("umulh x3, x3, x1");
        if (x3 != 0) {
label_36329c:
            x0 += 0xf20;
            x1 += 0x410;
            sub_364d90();
            goto label_3632b4;
        } else {
            x3 = 0x1000000000000;
            if (x4 > x3 /* unsigned */) {
                goto label_36329c;
            } else {
                if (((x1 >> 63) & 1) != 0) {
                    goto label_36329c;
                } else {
                    sub_362fc0(x4, x0, 1);
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    }
}

