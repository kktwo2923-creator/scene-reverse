// sub_332a70 at 0x332a70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332a70()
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
    stack_20 = x30;
    stack_8 = x29;
    sub_34cbf0();
    sub_36c5c0();
    x0 = *(void*)(x28 + 0x30);
    w1 = stack_8;
    *(void*)(x0 + 0x40) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

