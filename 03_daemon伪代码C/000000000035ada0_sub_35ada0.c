// sub_35ada0 at 0x35ada0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35ada0()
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
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x1 = x0 + 0x320;
    stack_10 = x1;
    x2 = 1;
    x1 = &sub_35ae20;
    stack_18[0] = x1; stack_18[1] = x0;
    x0 = sp + 0x18;
    sub_3699f0(x0, x1, w2);
    x0 = stack_10;
    *(void*)(x0) = wzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

