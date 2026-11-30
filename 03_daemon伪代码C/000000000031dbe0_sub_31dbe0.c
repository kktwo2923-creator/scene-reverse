// sub_31dbe0 at 0x31dbe0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31dbe0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_70 = x30;
    stack_8 = x29;
    x27 += 0x6d0;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    stack_50 = x3;
    stack_60 = x2;
    x0 = xzr;
    while (true) {
        if (x0 >= x3) {
            break;
        } else {
            x4 = *(void*)(x2 + (x0 << 3));
            x5 = *(void*)(x4 + 0x38);
            if (x5 != 0) {
                x6 = *(void*)(x5 + 0x18);
                if (x6 != 0) {
                    stack_48 = x0;
                    x2 = 0x1258;
                    x1 = x4 + x2;
                    x0 = sub_31ded0(x6, x1, x2, x3, x4, x5);
                    if (((w0 >> 0) & 1) == 0) {
                        x3 = stack_40;
                        sub_363970(*(void*)(x3 + 0x18), xzr, xzr);
                        x3 = stack_40;
                        sub_31d5d0(*(void*)(x3 + 0x18), xzr, xzr, x1, stack_58, x2);
                    }
                    x0 = stack_48;
                    x2 = stack_60;
                    x3 = stack_50;
                }
            }
            x0 += 1;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

