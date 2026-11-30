// sub_2fd2d0 at 0x2fd2d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fd2d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = w3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            w3 = stack_20;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x4 = *(void*)(x0 + 16);
    stack_30 = x4;
    x5 = *(void*)(x4);
    x2 &= 0x7f;
    x6 = 0x101010101010101;
    x7 = x6 * x2;
    x8 = x5 ^ x7;
    x6 = x8 - x6;
    __asm("eon x7, x5, x7");
    x6 = x7 & x6;
    x6 &= -0x7f7f7f7f7f7f7f80;
    while (true) {
        if (x6 == 0) {
            goto label_2fd37c;
        } else {
            x7 = *(void*)(x1 + 0x58);
            __asm("rbit x8, x6");
            __asm("clz x8, x8");
            __asm("lsr x8, x8, #0x3");
            x7 *= x8;
            x8 = x7 + 8;
            w8 = *(void*)(x4 + x8);
            if (w3 != w8) {
                x7 = x6 - 1;
                x6 &= x7;
                continue;
            } else {
                break;
            }
        }
    }
    x1 = *(void*)(x1 + 0x60);
    x1 += x7;
    x1 += 8;
    x0 = x4 + x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fd37c:
    x4 = x5 & -0x7f7f7f7f7f7f7f80;
    if (x4 == 0) {
        stack_48 = x0;
        stack_50 = x1;
        sub_365030("", 0x35, x2, w3, x4);
        x0 = stack_48;
        x1 = stack_50;
        x2 = stack_20;
        w3 = stack_60;
        x4 = stack_28;
    }
    x5 = *(void*)(x1 + 0x58);
    x6 = stack_30;
    __asm("rbit x4, x4");
    __asm("clz x4, x4");
    __asm("lsr x7, x4, #0x3");
    x5 *= x7;
    x5 += 8;
    *(void*)(x6 + x5) = w3;
    x1 = *(void*)(x1 + 0x58)[0]; x3 = *(void*)(x1 + 0x58)[1];
    x1 = x7 * x1;
    x3 = stack_30;
    x1 += 8;
    x1 += x3;
    x3 += ((uint64_t)x4 >> 3);
    *(void*)(x3) = w2;
    x2 = *(void*)(x0);
    x2 += 1;
    *(void*)(x0) = x2;
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

