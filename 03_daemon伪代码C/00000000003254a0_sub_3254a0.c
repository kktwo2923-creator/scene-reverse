// sub_3254a0 at 0x3254a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3254a0()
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
    stack_10 = x30;
    stack_8 = x29;
    x0 = sub_325c40(x0);
    x1 = stack_18;
    x0 = sub_325f40(x0);
    if (x0 == 0) {
        sub_325c40();
    }
    x1 = stack_18;
    *(void*)(x1 + 16) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

