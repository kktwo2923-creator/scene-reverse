// sub_31f340 at 0x31f340, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31f340()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31f4a8:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_31f414:
    stack_48 = x2;
    stack_50 = x3;
    x0 = xzr;
    while (true) {
        if (x0 >= x2) {
            break;
        } else {
            x4 = *(void*)(x3 + (x0 << 3));
            x4 = *(void*)(x4);
            if (x4 != 0) {
                stack_40 = x0;
                stack_38 = x4;
                x0 = sub_31ded0(x4);
                if (((w0 >> 0) & 1) == 0) {
                    x0 = sub_363970(stack_38, xzr, xzr);
                    if (x0 != 0) {
                        sub_31d5d0(x0, xzr, xzr, x1, stack_80, x2);
                    }
                }
                x0 = stack_40;
                x1 = stack_80;
                x2 = stack_48;
                x3 = stack_50;
            }
            x0 += 1;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    stack_70 = x1;
    stack_80 = x3;
    x4 = 0x1f80;
    x4 += x0;
    x5 = 0x1f00;
    x5 += x0;
    x6 = x2 - 16;
    __asm("csel x4, x5, x4, ls");
    x0 = sub_31f760(x4, x0, x1, x2);
    x1 = stack_80;
    x4 = *(void*)(x1 + 0x848);
    __asm("clz x5, x0");
    x6 = 0x40;
    x5 = x6 - x5;
    x4 += (x5 << 3);
    *(void*)(x1 + 0x848) = x4;
    __asm("fmov d0, x0");
    __asm("cnt v0.8b, v0.8b");
    __asm("uaddlv h0, v0.8b");
    __asm("fmov x4, d0");
    x5 = stack_70;
    x2 = xzr;
    while (true) {
        if (x2 < x4) {
            __asm("rbit x3, x0");
            __asm("clz x3, x3");
            x6 = 1;
            __asm("lsl x7, x6, x3");
            x8 = x5 + (x3 << 3);
            __asm("prfm pldl1keep, [x8]");
            x9 = *(void*)(x1 + 0x838);
            x27 = *(void*)(x9);
            *(void*)(x9 + (x2 << 3)) = x8;
            x2 += 1;
            __asm("csel x3, x7, xzr, lo");
            __asm("bic x0, x0, x3");
            continue;
        } else {
            break;
        }
        break;
    }
    x3 = *(void*)(x1 + 0x838);
    x27 = *(void*)(x3);
    if (x2 > 0x400 /* unsigned */) {
        sub_36bea0(0x400);
        goto label_31f4a8;
    }
    goto label_31f414;
}

