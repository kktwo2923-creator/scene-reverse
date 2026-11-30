// sub_2fc970 at 0x2fc970, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fc970()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    stack_70 = x1;
    x0 = sub_2fdc20(x1, 16, xzr, xzr);
    stack_38 = x0;
    x4 = stack_68;
    x5 = *(void*)(x4 + 16);
    stack_48 = x5;
    x1 = xzr;
    while (true) {
        if (x1 >= 8 /* unsigned */) {
            break;
        } else {
            x3 = stack_48;
            w5 = *(void*)(x3 + x1);
            if (((w5 >> 7) & 1) == 0) {
                x2 = stack_70;
                x5 = *(void*)(x2 + 0x58);
                x5 = x1 * x5;
                x6 = x5 + 8;
                x7 = x6 + x3;
                w8 = *(void*)(x2 + 0x68);
                if (((w8 >> 2) & 1) != 0) {
                    x7 = *(void*)(x3 + x6);
                }
                stack_30 = x1;
                x6 = *(void*)(x2 + 0x60);
                x5 += x6;
                x5 += 8;
                x6 = x5 + x3;
                if (((w8 >> 3) & 1) != 0) {
                    x6 = *(void*)(x3 + x5);
                }
                stack_40 = x7;
                x26 = *(void*)(x2 + 0x48);
                x0 = (*x2)(x7, *(void*)(x4 + 8), *(void*)(x26), x3, x4, x5, x6);
                sub_2fdff0(stack_38, stack_70, x0, stack_40, stack_50);
                x0 = stack_38;
                x1 = stack_30;
                x4 = stack_68;
            }
            x1 += 1;
            continue;
        }
        break;
    }
    x0 += 0xd00;
    x1 = 1;
    sub_366de0(x0, x1, x1);
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        x2 = stack_68;
        x0 = sub_36bbf0(x0, *(void*)(x0), x2, *(void*)(x2 + 16));
        x4 = stack_38;
        *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x1;
        *(void*)(x25 + 16)[0] = x0; *(void*)(x25 + 16)[1] = x3;
    } else {
        x2 = stack_68;
        x4 = stack_38;
    }
    *(void*)(x0) = x4;
    *(void*)(x2 + 16) = x0;
    x0 = 1;
    *(void*)(x2 + 0x18) = x0;
    *(void*)(x2 + 0x20) = wzr;
    x0 = 0x40;
    *(void*)(x2 + 0x21) = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

