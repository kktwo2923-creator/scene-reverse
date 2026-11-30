// sub_2f2070 at 0x2f2070, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f2070()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2f2114:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    if (x0 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = xzr;
        x2 = xzr;
        while (true) {
            __asm("lsl x3, x1, #0x3");
            x4 = x1 + 1;
            w4 = *(void*)(x0 + x4);
            x3 -= x1;
            if (((x3 >> 63) & 1) != 0) {
                goto label_2f210c;
            } else {
                x5 = x4 & 0x7f;
                __asm("lsl x5, x5, x3");
                __asm("csel x3, x5, xzr, lo");
                x2 = x3 + x2;
                if (((w4 >> 7) & 1) != 0) {
                    x1 += 1;
                    continue;
                } else {
                    break;
                }
            }
        }
        if (x2 != 1) {
            x1 = xzr;
        } else {
            w1 = *(void*)(x0 + 2);
            __asm("cset x1, eq");
        }
        x0 = x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_2f210c:
    sub_3331a0();
    goto label_2f2114;
}

