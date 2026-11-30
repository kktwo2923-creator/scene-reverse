// sub_2fd9c0 at 0x2fd9c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fd9c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    stack_80 = x1;
    stack_98 = x4;
    stack_90 = x3;
    x5 = *(void*)(x0 + 16);
    stack_60 = x5;
    stack_58 = x5;
    x6 = *(void*)(x5);
    stack_38 = x6;
    x7 = x2 & 0x7f;
    stack_28 = x7;
    x8 = 0x101010101010101;
    x9 = x8 * x7;
    x10 = x6 ^ x9;
    x8 = x10 - x8;
    __asm("eon x9, x6, x9");
    x8 = x9 & x8;
    x8 &= -0x7f7f7f7f7f7f7f80;
    while (true) {
        if (x8 == 0) {
            goto label_2fdb28;
        } else {
            x9 = *(void*)(x1 + 0x58);
            __asm("rbit x10, x8");
            __asm("clz x10, x10");
            __asm("lsr x10, x10, #0x3");
            x9 *= x10;
            x9 += 8;
            x11 = x5 + x9;
            x12 = *(void*)(x11 + 8);
            x13 = *(void*)(x5 + x9);
            if (x4 != x12) {
label_2fda28:
                x9 = x8 - 1;
                x8 &= x9;
                continue;
            } else {
                stack_30 = x8;
                stack_20 = x10;
                stack_50 = x11;
                stack_48 = x9;
                x0 = sub_2f3790(x3, x13, x4);
                if (((w0 >> 0) & 1) != 0) {
                    break;
                } else {
                    x0 = stack_78;
                    x1 = stack_80;
                    x3 = stack_90;
                    x4 = stack_98;
                    x5 = stack_60;
                    x6 = stack_38;
                    x7 = stack_28;
                    x8 = stack_30;
                    goto label_2fda28;
                }
            }
        }
    }
    x1 = stack_98;
    x2 = stack_50;
    *(void*)(x2 + 8) = x1;
    w1 = *(uint64_t*)0x6e5aa0;
    if (w1 != 0) {
        x1 = stack_48;
        x2 = stack_60;
        sub_36bbd0(x0, x1, x2, *(void*)(x2 + x1));
        x4 = stack_90;
        *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x3;
    } else {
        x1 = stack_48;
        x2 = stack_60;
        x4 = stack_90;
    }
    *(void*)(x2 + x1) = x4;
    x1 = stack_80;
    x1 = *(void*)(x1 + 0x58)[0]; x2 = *(void*)(x1 + 0x58)[1];
    x3 = stack_20;
    x1 = x3 * x1;
    x2 = stack_58;
    x1 += 8;
    x0 = x2 + x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fdb28:
    x2 = x6 & -0x7f7f7f7f7f7f7f80;
    if (x2 == 0) {
        sub_365030("", 0x35, x2);
        x0 = stack_78;
        x1 = stack_80;
        x2 = stack_40;
        x3 = stack_90;
        x4 = stack_98;
        x7 = stack_28;
    }
    x5 = *(void*)(x1 + 0x58);
    x6 = stack_58;
    __asm("rbit x2, x2");
    __asm("clz x2, x2");
    __asm("lsr x8, x2, #0x3");
    x5 *= x8;
    x5 += 8;
    x9 = x6 + x5;
    *(void*)(x9 + 8) = x4;
    w4 = *(uint64_t*)0x6e5aa0;
    if (w4 != 0) {
        sub_36bbd0(x0, x1, x2, x3, *(void*)(x6 + x5));
        *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x4;
    }
    *(void*)(x6 + x5) = x3;
    x1 = *(void*)(x1 + 0x58)[0]; x3 = *(void*)(x1 + 0x58)[1];
    x1 = x8 * x1;
    x3 = stack_58;
    x1 += 8;
    x1 = x3 + x1;
    x2 = x3 + ((uint64_t)x2 >> 3);
    *(void*)(x2) = w7;
    x2 = *(void*)(x0);
    x2 += 1;
    *(void*)(x0) = x2;
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

