// sub_3418b0 at 0x3418b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3418b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_80 = x30;
    stack_8 = x29;
    stack_18[0] = xzr; stack_18[1] = xzr;
    stack_28 = wzr;
    stack_60[0] = xzr; stack_60[1] = xzr;
    stack_70 = wzr;
    while (true) {
        x1 = *(void*)(x0 + 0x9a0);
        if (x1 == 0) {
            break;
        } else {
            if (x1 != 0) {
                x2 = *(void*)(x1 + 0xa0);
                *(void*)(x0 + 0x9a0) = x2;
                x2 = *(void*)(x0 + 0x9a8);
                x2 -= 1;
                *(void*)(x0 + 0x9a8) = w2;
            }
            x2 = *(void*)(x1);
            if (x2 != 0) {
                x2 = stack_18;
                *(void*)(x1 + 0xa0) = x2;
                x2 = x1;
                stack_18 = x1;
                x1 = stack_20;
                if (x1 == 0) {
                    stack_20 = x2;
                }
                x1 = stack_28;
                x1 += 1;
                stack_28 = w1;
                continue;
            } else {
                x2 = stack_60;
                *(void*)(x1 + 0xa0) = x2;
                x2 = x1;
                stack_60 = x1;
                x1 = stack_68;
                if (x1 == 0) {
                    stack_68 = x2;
                }
                x1 = stack_70;
                x1 += 1;
                stack_70 = w1;
                continue;
            }
        }
        break;
    }
    x0 += 0x638;
    sub_30b8d0();
    x1 = stack_70;
    x2 = stack_60[0]; x3 = stack_60[1];
    stack_48[0] = x2; stack_48[1] = x3;
    stack_58 = w1;
    if (x2 != 0) {
        x1 = *(uint64_t*)0x6bd650;
        *(void*)(x3 + 0xa0) = x1;
        x1 = stack_48;
        *(uint64_t*)0x6bd650 = x1;
        x1 = *(uint64_t*)0x6bd658;
        x2 = stack_58;
        x1 = x2 + x1;
        *(uint64_t*)0x6bd658 = w1;
    }
    x1 = stack_28;
    x2 = stack_18[0]; x3 = stack_18[1];
    stack_30[0] = x2; stack_30[1] = x3;
    stack_40 = w1;
    if (x2 != 0) {
        x1 = *(uint64_t*)0x6bd640;
        *(void*)(x3 + 0xa0) = x1;
        x1 = stack_30;
        *(uint64_t*)0x6bd640 = x1;
        x1 = *(uint64_t*)0x6bd648;
        x2 = stack_40;
        x1 = x2 + x1;
        *(uint64_t*)0x6bd648 = w1;
    }
    x0 += 0x638;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

