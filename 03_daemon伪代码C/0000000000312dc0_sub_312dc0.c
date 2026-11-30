// sub_312dc0 at 0x312dc0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_312dc0()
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
    stack_50 = x30;
    stack_8 = x29;
    stack_70 = x3;
    stack_60 = x1;
    stack_68 = x2;
    x1 = x2 + x1;
    x0 = sub_3133d0(x0, x1, x3, x4);
    x4 = x0;
    if (x4 == 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = stack_68;
        x3 = x2 - 1;
        if ((x3 & x4) == 0) {
            x1 = stack_30;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x3 = stack_60;
            x5 = x4 + x3;
            x5 = x2 + x5;
            stack_40 = x5;
            x5 = x4 + x2;
            x5 -= 1;
            x2 = xzr - x2;
            x2 &= x5;
            stack_28 = x2;
            x3 = x2 + x3;
            sub_304180(x0, x2 - x4, x2, x3);
            x2 = stack_40;
            x0 = stack_38;
            x1 = x2 - x0;
            if (x1 != 0) {
                sub_304180();
            }
            x0 = stack_28;
            x1 = stack_60;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

