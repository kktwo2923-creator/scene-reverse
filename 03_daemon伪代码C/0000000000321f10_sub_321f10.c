// sub_321f10 at 0x321f10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_321f10()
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
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    stack_70 = x1;
    stack_78 = x2;
    stack_80 = w3;
    stack_20 = xzr;
    while (true) {
        x4 = stack_20;
        if (x1 <= x4 /* unsigned */) {
            break;
        } else {
            x27 = *(void*)(x0);
            x2 = 0x100b8;
            x0 += x2;
            x0 = sub_322970(x0, x3);
            if (x0 == 0) {
                break;
            } else {
                x2 = &sub_322000;
                x3 = sp + 0x20;
                stack_28[0] = x2; stack_28[1] = x3;
                x2 = stack_68;
                stack_38[0] = x2; stack_38[1] = x0;
                x0 = stack_70;
                stack_48[0] = x1; stack_48[1] = x0;
                x0 = sp + 0x28;
                sub_3699f0(x0);
                x0 = stack_78;
                if (x0 != 0) {
                    x26 = x0;
                    x0 = (*x1)(x0, *(void*)(x0));
                    x1 = x0;
                    x0 = stack_78;
                } else {
                    x1 = xzr;
                }
                if (((w1 >> 0) & 1) == 0) {
                    x0 = stack_68;
                    x1 = stack_70;
                    x2 = stack_78;
                    w3 = stack_80;
                    continue;
                } else {
                    break;
                }
                break;
            }
            break;
        }
        break;
    }
    x0 = stack_20;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

