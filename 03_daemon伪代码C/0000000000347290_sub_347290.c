// sub_347290 at 0x347290, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_347290()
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
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x1 = sp + 0x20;
    *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
    *(void*)(x1 + 16)[0] = xzr; *(void*)(x1 + 16)[1] = xzr;
    x1 = xzr;
    while (true) {
        if (x1 < 4) {
            x0 = sub_347150(x0, x1);
            x1 = stack_40;
            x2 = sp + 0x20;
            *(void*)(x2 + (x1 << 3)) = x0;
            x1 += 1;
            x0 = stack_58;
            continue;
        } else {
            break;
        }
        break;
    }
    sub_347210();
    x0 = stack_20[0]; x1 = stack_20[1];
    x2 = stack_30[0]; x3 = stack_30[1];
    x4 = stack_58;
    x5 = x4 + 0x638;
    x6 = x4 + 0x538;
    x27 = x4 + 0x638;
    *(void*)(x27)[0] = x0; *(void*)(x27)[1] = x1;
    x27 = x4 + 0x648;
    *(void*)(x27)[0] = x2; *(void*)(x27)[1] = x3;
    sub_302f50(x5, x6, xzr);
    x0 = stack_58;
    *(void*)(x0 + 0x660) = wzr;
    x1 = 0x2000000000;
    x0 = sub_365c40(x0, x1);
    x1 = stack_58;
    *(void*)(x1 + 0x668) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

