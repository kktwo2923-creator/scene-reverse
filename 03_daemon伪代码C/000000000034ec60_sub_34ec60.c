// sub_34ec60 at 0x34ec60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34ec60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x3 = *(void*)(x0 + 0x140);
    if (x3 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_48 = x0;
        stack_50 = x1;
        stack_58 = x2;
        x4 = xzr;
        while (true) {
            if (x3 == 0) {
                break;
            } else {
                x5 = *(void*)(x3 + 0x60);
                if (x5 != x4) {
                    x27 = *(void*)(x5);
                    sub_30b8d0(x5 + 0x68, x1, x2, x3);
                    x0 = stack_48;
                    x1 = stack_50;
                    x2 = stack_58;
                    x3 = stack_30;
                }
                x4 = *(void*)(x3 + 0x60);
                x3 = *(void*)(x3 + 0x48);
                continue;
            }
            break;
        }
        sub_34ebf0(x0, x2);
        x2 = stack_58;
        x3 = *(void*)(x2 + 0x18);
        if (x3 != 0) {
            x4 = *(void*)(x2 + 8)[0]; x5 = *(void*)(x2 + 8)[1];
            x6 = stack_50;
            x1 = x4 - x6;
            x3 += x6;
            x2 = x3 - x4;
            sub_36c0b0(x5 + x1, x1, x2);
            x0 = stack_20;
        } else {
            x0 = xzr;
        }
        stack_20 = x0;
        x1 = stack_48;
        x1 = *(void*)(x1 + 0x140);
        x2 = xzr;
        while (true) {
            if (x1 == 0) {
                break;
            } else {
                x3 = *(void*)(x1 + 0x60);
                if (x3 != x2) {
                    x27 = *(void*)(x3);
                    sub_30bda0(x3 + 0x68, x1);
                    x0 = stack_20;
                    x1 = stack_28;
                }
                x2 = *(void*)(x1 + 0x60);
                x1 = *(void*)(x1 + 0x48);
                continue;
            }
            break;
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

