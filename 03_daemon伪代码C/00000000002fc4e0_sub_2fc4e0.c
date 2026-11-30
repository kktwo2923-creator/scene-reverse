// sub_2fc4e0 at 0x2fc4e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fc4e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    stack_50 = x1;
    stack_60 = x3;
    x4 = *(void*)(x0 + 16);
    stack_30 = x4;
    x4 = *(void*)(x4);
    x5 = x2 & 0x7f;
    x6 = 0x101010101010101;
    x5 = x6 * x5;
    x7 = x4 ^ x5;
    x6 = x7 - x6;
    __asm("eon x4, x4, x5");
    x4 &= x6;
    x4 &= -0x7f7f7f7f7f7f7f80;
    while (true) {
        if (x4 == 0) {
            goto label_2fc5f4;
        } else {
            stack_20 = x4;
            x2 = *(void*)(x1 + 0x58);
            x5 = stack_30;
            __asm("rbit x6, x4");
            __asm("clz x6, x6");
            __asm("lsr x6, x6, #0x3");
            stack_18 = x6;
            x2 *= x6;
            x2 += 8;
            x7 = x2 + x5;
            w8 = *(void*)(x1 + 0x68);
            if (((w8 >> 2) & 1) != 0) {
                x7 = *(void*)(x5 + x2);
            }
            stack_28 = x7;
            x2 = *(void*)(x1 + 0x30);
            x26 = *(void*)(x2 + 0x18);
            x0 = (*x2)(x3, x7, *(void*)(x26));
            if (((w0 >> 0) & 1) == 0) {
                x5 = stack_20;
                x6 = x5 - 1;
                x4 = x5 & x6;
                x1 = stack_50;
                x3 = stack_60;
                continue;
            } else {
                break;
            }
        }
    }
    x3 = stack_50;
    x4 = *(void*)(x3 + 0x58)[0]; x5 = *(void*)(x3 + 0x58)[1];
    x6 = stack_18;
    x4 = x6 * x4;
    x5 = stack_30;
    x4 += 8;
    x6 = x4 + x5;
    w3 = *(void*)(x3 + 0x68);
    if (((w3 >> 3) & 1) != 0) {
        x6 = *(void*)(x5 + x4);
    }
    x0 = stack_28;
    x1 = x6;
    x2 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fc5f4:
    x0 = xzr;
    x1 = xzr;
    x2 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

